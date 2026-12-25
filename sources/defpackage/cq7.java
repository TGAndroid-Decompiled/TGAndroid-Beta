package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.app.Activity;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.LongSparseArray;
import android.util.LruCache;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import j$.util.Collection;
import j$.util.DesugarArrays;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.stream.Collectors;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.ChatsWidgetProvider;
import org.telegram.messenger.ContactsWidgetProvider;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.messenger.voip.VoIPDebugToSend;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_account_getContentSettings;
import org.telegram.tlgen.TLMethod_account_installTheme;
import org.telegram.tlgen.TLMethod_account_installWallPaper;
import org.telegram.tlgen.TLMethod_account_registerDevice;
import org.telegram.tlgen.TLMethod_account_reportPeer;
import org.telegram.tlgen.TLMethod_account_saveTheme;
import org.telegram.tlgen.TLMethod_account_setContentSettings;
import org.telegram.tlgen.TLMethod_account_toggleSponsoredMessages;
import org.telegram.tlgen.TLMethod_account_toggleWebBrowserSettingsException;
import org.telegram.tlgen.TLMethod_account_unregisterDevice;
import org.telegram.tlgen.TLMethod_account_updateEmojiStatus;
import org.telegram.tlgen.TLMethod_account_updateStatus;
import org.telegram.tlgen.TLMethod_account_updateWebBrowserSettings;
import org.telegram.tlgen.TLMethod_account_uploadTheme;
import org.telegram.tlgen.TLMethod_account_uploadWallPaper;
import org.telegram.tlgen.TLMethod_auth_logOut;
import org.telegram.tlgen.TLMethod_bots_getBotRecommendations;
import org.telegram.tlgen.TLMethod_channels_convertToGigagroup;
import org.telegram.tlgen.TLMethod_channels_createChannel;
import org.telegram.tlgen.TLMethod_channels_deleteChannel;
import org.telegram.tlgen.TLMethod_channels_deleteMessages;
import org.telegram.tlgen.TLMethod_channels_deleteParticipantHistory;
import org.telegram.tlgen.TLMethod_channels_editAdmin;
import org.telegram.tlgen.TLMethod_channels_editBanned;
import org.telegram.tlgen.TLMethod_channels_editPhoto;
import org.telegram.tlgen.TLMethod_channels_editTitle;
import org.telegram.tlgen.TLMethod_channels_getChannelRecommendations;
import org.telegram.tlgen.TLMethod_channels_getMessages;
import org.telegram.tlgen.TLMethod_channels_getParticipant;
import org.telegram.tlgen.TLMethod_channels_getParticipants;
import org.telegram.tlgen.TLMethod_channels_getSendAs;
import org.telegram.tlgen.TLMethod_channels_inviteToChannel;
import org.telegram.tlgen.TLMethod_channels_joinChannel;
import org.telegram.tlgen.TLMethod_channels_leaveChannel;
import org.telegram.tlgen.TLMethod_channels_readHistory;
import org.telegram.tlgen.TLMethod_channels_readMessageContents;
import org.telegram.tlgen.TLMethod_channels_setBoostsToUnblockRestrictions;
import org.telegram.tlgen.TLMethod_channels_toggleForum;
import org.telegram.tlgen.TLMethod_channels_toggleJoinRequest;
import org.telegram.tlgen.TLMethod_channels_togglePreHistoryHidden;
import org.telegram.tlgen.TLMethod_channels_updateEmojiStatus;
import org.telegram.tlgen.TLMethod_chatlists_getChatlistUpdates;
import org.telegram.tlgen.TLMethod_communities_toggleCommunityCollapsedInDialogs;
import org.telegram.tlgen.TLMethod_communities_toggleParticipantBanned;
import org.telegram.tlgen.TLMethod_communities_togglePeerLink;
import org.telegram.tlgen.TLMethod_contacts_block;
import org.telegram.tlgen.TLMethod_contacts_getBlocked;
import org.telegram.tlgen.TLMethod_contacts_unblock;
import org.telegram.tlgen.TLMethod_ephemeral_deleteMessage;
import org.telegram.tlgen.TLMethod_ephemeral_getWelcomeMessages;
import org.telegram.tlgen.TLMethod_help_dismissSuggestion;
import org.telegram.tlgen.TLMethod_help_getPeerColors;
import org.telegram.tlgen.TLMethod_help_getPeerProfileColors;
import org.telegram.tlgen.TLMethod_help_getPromoData;
import org.telegram.tlgen.TLMethod_help_getTermsOfServiceUpdate;
import org.telegram.tlgen.TLMethod_help_hidePromoData;
import org.telegram.tlgen.TLMethod_messages_addChatUser;
import org.telegram.tlgen.TLMethod_messages_createChat;
import org.telegram.tlgen.TLMethod_messages_deleteChat;
import org.telegram.tlgen.TLMethod_messages_deleteChatUser;
import org.telegram.tlgen.TLMethod_messages_deleteHistory;
import org.telegram.tlgen.TLMethod_messages_deleteMessages;
import org.telegram.tlgen.TLMethod_messages_deleteParticipantReaction;
import org.telegram.tlgen.TLMethod_messages_deleteParticipantReactions;
import org.telegram.tlgen.TLMethod_messages_deleteQuickReplyMessages;
import org.telegram.tlgen.TLMethod_messages_deleteScheduledMessages;
import org.telegram.tlgen.TLMethod_messages_editChatAdmin;
import org.telegram.tlgen.TLMethod_messages_editChatDefaultBannedRights;
import org.telegram.tlgen.TLMethod_messages_editChatPhoto;
import org.telegram.tlgen.TLMethod_messages_editChatTitle;
import org.telegram.tlgen.TLMethod_messages_getDialogFilters;
import org.telegram.tlgen.TLMethod_messages_getDialogs;
import org.telegram.tlgen.TLMethod_messages_getHistory;
import org.telegram.tlgen.TLMethod_messages_getMessages;
import org.telegram.tlgen.TLMethod_messages_getMessagesViews;
import org.telegram.tlgen.TLMethod_messages_getOnlines;
import org.telegram.tlgen.TLMethod_messages_getPaidReactionPrivacy;
import org.telegram.tlgen.TLMethod_messages_getPeerDialogs;
import org.telegram.tlgen.TLMethod_messages_getPeerSettings;
import org.telegram.tlgen.TLMethod_messages_getPinnedDialogs;
import org.telegram.tlgen.TLMethod_messages_getQuickReplyMessages;
import org.telegram.tlgen.TLMethod_messages_getReplies;
import org.telegram.tlgen.TLMethod_messages_getSavedHistory;
import org.telegram.tlgen.TLMethod_messages_getScheduledHistory;
import org.telegram.tlgen.TLMethod_messages_getSponsoredMessages;
import org.telegram.tlgen.TLMethod_messages_getSuggestedDialogFilters;
import org.telegram.tlgen.TLMethod_messages_getUnreadMentions;
import org.telegram.tlgen.TLMethod_messages_getWebPagePreview;
import org.telegram.tlgen.TLMethod_messages_hidePeerSettingsBar;
import org.telegram.tlgen.TLMethod_messages_markDialogUnread;
import org.telegram.tlgen.TLMethod_messages_migrateChat;
import org.telegram.tlgen.TLMethod_messages_readDiscussion;
import org.telegram.tlgen.TLMethod_messages_readEncryptedHistory;
import org.telegram.tlgen.TLMethod_messages_readHistory;
import org.telegram.tlgen.TLMethod_messages_readMentions;
import org.telegram.tlgen.TLMethod_messages_readMessageContents;
import org.telegram.tlgen.TLMethod_messages_readPollVotes;
import org.telegram.tlgen.TLMethod_messages_readReactions;
import org.telegram.tlgen.TLMethod_messages_readSavedHistory;
import org.telegram.tlgen.TLMethod_messages_reorderPinnedDialogs;
import org.telegram.tlgen.TLMethod_messages_reportEncryptedSpam;
import org.telegram.tlgen.TLMethod_messages_reportSpam;
import org.telegram.tlgen.TLMethod_messages_saveGif;
import org.telegram.tlgen.TLMethod_messages_setChatAvailableReactions;
import org.telegram.tlgen.TLMethod_messages_setHistoryTTL;
import org.telegram.tlgen.TLMethod_messages_startBot;
import org.telegram.tlgen.TLMethod_messages_toggleDialogPin;
import org.telegram.tlgen.TLMethod_messages_toggleNoForwards;
import org.telegram.tlgen.TLMethod_messages_toggleSuggestedPostApproval;
import org.telegram.tlgen.TLMethod_messages_updatePinnedMessage;
import org.telegram.tlgen.TLMethod_messages_updateSavedReactionTag;
import org.telegram.tlgen.TLMethod_phone_getGroupCall;
import org.telegram.tlgen.TLMethod_photos_deletePhotos;
import org.telegram.tlgen.TLMethod_photos_updateProfilePhoto;
import org.telegram.tlgen.TLMethod_photos_uploadProfilePhoto;
import org.telegram.tlgen.TLMethod_updates_getDifference;
import org.telegram.tlgen.TLMethod_updates_getState;
import org.telegram.tlgen.TLMethod_users_getFullUser;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class cq7 extends li0 implements r28 {
    public static final int A5 = 1050111;
    public static final int B5 = 31;
    public static volatile cq7[] C5 = new cq7[4];
    public static final Object[] D5 = new Object[4];
    public static volatile long y5;
    public static volatile long z5;
    public final jv6 A0;
    public final jv6 A1;
    public String A2;
    public Set A3;
    public final pm7 A4;
    public boolean B0;
    public final HashMap B1;
    public String B2;
    public Set B3;
    public final gm6 B4;
    public final LongSparseIntArray C0;
    public final jv6 C1;
    public boolean C2;
    public TLRPC.TL_pendingSuggestion C3;
    public j91 C4;
    public int D0;
    public final HashMap D1;
    public int D2;
    public ArrayList D3;
    public int D4;
    public boolean E0;
    public final jv6 E1;
    public int E2;
    public HashSet E3;
    public int E4;
    public final jv6 F0;
    public final HashMap F1;
    public final sy6 F2;
    public String F3;
    public final ml7 F4;
    public final jv6 G0;
    public final jv6 G1;
    public final ml7 G2;
    public HashMap G3;
    public final ml7 G4;
    public final ArrayList H;
    public int H0;
    public final jv6 H1;
    public long H2;
    public HashMap H3;
    public final jv6 H4;
    public final ArrayList I;
    public long I0;
    public final jv6 I1;
    public int I2;
    public boolean I3;
    public final jv6 I4;
    public final ArrayList J;
    public final SparseIntArray J0;
    public final jv6 J1;
    public byte J2;
    public boolean J3;
    public long J4;
    public final ArrayList K;
    public final SparseIntArray K0;
    public final jv6 K1;
    public boolean K2;
    public tp7 K3;
    public final Set K4;
    public final ArrayList L;
    public ArrayList L0;
    public final jv6 L1;
    public String L2;
    public tp7 L3;
    public final boolean L4;
    public final ArrayList M;
    public ArrayList M0;
    public final jv6 M1;
    public final jv6 M2;
    public int M3;
    public final byte M4;
    public final ArrayList N;
    public final ArrayList N0;
    public final ArrayList N1;
    public final HashMap N2;
    public int N3;
    public final byte N4;
    public final ArrayList O;
    public final SparseArray O0;
    public final jv6 O1;
    public String O2;
    public int O3;
    public ArrayList O4;
    public final ArrayList P;
    public boolean P0;
    public final ArrayList P1;
    public y6c P2;
    public Set P3;
    public final LongSparseIntArray P4;
    public final ip7[] Q;
    public boolean Q0;
    public final HashMap Q1;
    public kvc Q2;
    public Set Q3;
    public final LongSparseIntArray Q4;
    public int R;
    public final ArrayList R0;
    public boolean R1;
    public final zo7 R2;
    public long R3;
    public final LongSparseIntArray R4;
    public boolean S;
    public final jv6 S0;
    public int S1;
    public String S2;
    public Set S3;
    public final jv6 S4;
    public final SparseArray T;
    public final LongSparseLongArray T0;
    public jv6 T1;
    public int T2;
    public long T3;
    public final HashSet T4;
    public final ConcurrentHashMap U;
    public final LongSparseIntArray U0;
    public jv6 U1;
    public final byte U2;
    public Long U3;
    public boolean U4;
    public final ConcurrentHashMap V;
    public final jv6 V0;
    public on7 V1;
    public int V2;
    public boolean V3;
    public TLRPC.TL_exportedContactToken V4;
    public final jv6 W;
    public final jv6 W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public HashMap W4;
    public final jv6 X;
    public final jv6 X0;
    public final SparseIntArray X1;
    public int X2;
    public String X3;
    public HashSet X4;
    public final jv6 Y;
    public final jv6 Y0;
    public final SparseBooleanArray Y1;
    public int Y2;
    public HashSet Y3;
    public jv6 Y4;
    public final LongSparseIntArray Z;
    public final jv6 Z0;
    public final SparseBooleanArray Z1;
    public int Z2;
    public int[] Z3;
    public boolean Z4;
    public int a;
    public final SparseArray a0;
    public final ArrayList a1;
    public final SparseBooleanArray a2;
    public boolean a3;
    public long[] a4;
    public boolean a5;
    public final ConcurrentHashMap b;
    public final ConcurrentHashMap b0;
    public final ArrayList b1;
    public boolean b2;
    public int b3;
    public int[][] b4;
    public final jv6 b5;
    public final ConcurrentHashMap c;
    public jv6 c0;
    public final ArrayList c1;
    public boolean c2;
    public final int c3;
    public final SharedPreferences c4;
    public final HashSet c5;
    public final ConcurrentHashMap d;
    public jv6 d0;
    public long d1;
    public boolean d2;
    public final int d3;
    public final SharedPreferences d4;
    public final ml7 d5;
    public final ConcurrentHashMap e;
    public final jv6[] e0;
    public long e1;
    public boolean e2;
    public int e3;
    public final SharedPreferences e4;
    public boolean e5;
    public final ConcurrentHashMap f;
    public final ConcurrentHashMap f0;
    public long f1;
    public boolean f2;
    public int f3;
    public volatile boolean f4;
    public TLRPC.messages_AvailableEffects f5;
    public final LongSparseIntArray g0;
    public final jv6 g1;
    public boolean g2;
    public int g3;
    public int g4;
    public final bp7 g5;
    public final HashMap h;
    public int h0;
    public final jv6 h1;
    public boolean h2;
    public int h3;
    public cz2 h4;
    public boolean h5;
    public final SparseArray i0;
    public final jv6 i1;
    public long i2;
    public final int i3;
    public long i4;
    public ArrayList i5;
    public uob j0;
    public final jv6 j1;
    public boolean j2;
    public final int j3;
    public long j4;
    public long j5;
    public qaa k0;
    public VoIPDebugToSend k1;
    public TLRPC.TL_messages_peerDialogs k2;
    public int k3;
    public ml7 k4;
    public TL_account.contentSettings k5;
    public rsc l0;
    public final jv6 l1;
    public TLRPC.messages_Dialogs l2;
    public int l3;
    public final ConcurrentHashMap l4;
    public boolean l5;
    public boolean m0;
    public final HashSet m1;
    public final SparseIntArray m2;
    public int m3;
    public final gic m4;
    public final HashSet m5;
    public final ArrayList n;
    public zj1 n0;
    public final LongSparseLongArray n1;
    public ArrayList n2;
    public String n3;
    public final x81 n4;
    public final HashSet n5;
    public boolean o0;
    public final ConcurrentHashMap o1;
    public TLRPC.WebPage o2;
    public int o3;
    public final yoc o4;
    public final ml7 o5;
    public final jv6 p0;
    public final int p1;
    public int p2;
    public int p3;
    public vd p4;
    public final LongSparseArray p5;
    public final ArrayList q0;
    public final HashSet q1;
    public boolean q2;
    public boolean q3;
    public qc q4;
    public final HashMap q5;
    public final jv6 r;
    public final ArrayList r0;
    public final HashSet r1;
    public int r2;
    public boolean r3;
    public final ht r4;
    public wp7 r5;
    public final ArrayList s;
    public final ArrayList s0;
    public final HashSet s1;
    public boolean s2;
    public boolean s3;
    public boolean s4;
    public boolean s5;
    public final ArrayList t0;
    public final HashSet t1;
    public int t2;
    public volatile boolean t3;
    public final SparseArray t4;
    public ArrayList t5;
    public final ArrayList u0;
    public final LongSparseLongArray u1;
    public int u2;
    public String u3;
    public final HashSet u4;
    public TLRPC.EmojiGameInfo u5;
    public final LongSparseIntArray v0;
    public final jv6 v1;
    public TLRPC.Dialog v2;
    public String v3;
    public final HashMap v4;
    public final ml7 v5;
    public final SparseArray w;
    public final jv6 w0;
    public final LongSparseIntArray w1;
    public boolean w2;
    public String w3;
    public final ArrayList w4;
    public TL_account.TL_webBrowserSettings w5;
    public final jv6 x;
    public final LongSparseIntArray x0;
    public final SparseIntArray x1;
    public long x2;
    public int x3;
    public ip7 x4;
    public final cp7 x5;
    public final ArrayList y;
    public final jv6 y0;
    public final jv6 y1;
    public int y2;
    public String y3;
    public final pm7 y4;
    public final jv6 z0;
    public final jv6 z1;
    public String z2;
    public String z3;
    public final pm7 z4;

    static {
        for (int i = 0; i < 4; i++) {
            D5[i] = new Object();
        }
    }

    public cq7(int i) {
        super(i);
        SharedPreferences l;
        boolean z;
        int[] a;
        int i2;
        this.b = new ConcurrentHashMap(100, 1.0f, 2);
        this.c = new ConcurrentHashMap(10, 1.0f, 2);
        this.d = new ConcurrentHashMap(100, 1.0f, 3);
        this.e = new ConcurrentHashMap(100, 1.0f, 2);
        this.f = new ConcurrentHashMap(3, 1.0f, 2);
        this.h = new HashMap();
        this.n = new ArrayList();
        this.r = new jv6();
        this.s = new ArrayList();
        this.w = new SparseArray();
        this.x = new jv6();
        this.y = new ArrayList();
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ip7[2];
        this.R = Integer.MAX_VALUE;
        this.T = new SparseArray();
        this.U = new ConcurrentHashMap(100, 1.0f, 2);
        this.V = new ConcurrentHashMap(100, 1.0f, 2);
        this.W = new jv6();
        this.X = new jv6();
        this.Y = new jv6();
        this.Z = new LongSparseIntArray();
        this.a0 = new SparseArray();
        this.b0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.c0 = new jv6();
        this.d0 = new jv6();
        this.e0 = new jv6[12];
        this.f0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.g0 = new LongSparseIntArray();
        this.i0 = new SparseArray();
        this.p0 = new jv6();
        this.q0 = new ArrayList();
        this.r0 = new ArrayList();
        this.s0 = new ArrayList();
        this.t0 = new ArrayList();
        this.u0 = new ArrayList();
        this.v0 = new LongSparseIntArray();
        this.w0 = new jv6();
        this.x0 = new LongSparseIntArray();
        this.y0 = new jv6();
        this.z0 = new jv6();
        this.A0 = new jv6();
        this.B0 = false;
        this.C0 = new LongSparseIntArray();
        this.D0 = -1;
        this.F0 = new jv6();
        this.G0 = new jv6();
        this.J0 = new SparseIntArray();
        this.K0 = new SparseIntArray();
        this.L0 = new ArrayList();
        this.M0 = null;
        this.N0 = new ArrayList();
        this.O0 = new SparseArray();
        this.R0 = new ArrayList();
        this.S0 = new jv6();
        this.T0 = new LongSparseLongArray();
        this.U0 = new LongSparseIntArray();
        this.V0 = new jv6();
        this.W0 = new jv6();
        this.X0 = new jv6();
        this.Y0 = new jv6();
        this.Z0 = new jv6();
        this.a1 = new ArrayList();
        this.b1 = new ArrayList();
        this.c1 = new ArrayList();
        this.g1 = new jv6();
        this.h1 = new jv6();
        this.i1 = new jv6();
        this.j1 = new jv6();
        this.l1 = new jv6();
        this.m1 = new HashSet();
        this.n1 = new LongSparseLongArray();
        this.o1 = new ConcurrentHashMap();
        this.p1 = ConnectionsManager.generateClassGuid();
        this.q1 = new HashSet();
        this.r1 = new HashSet();
        this.s1 = new HashSet();
        this.t1 = new HashSet();
        this.u1 = new LongSparseLongArray();
        this.v1 = new jv6();
        this.w1 = new LongSparseIntArray();
        this.x1 = new SparseIntArray();
        this.y1 = new jv6();
        this.z1 = new jv6();
        this.A1 = new jv6();
        this.B1 = new HashMap();
        this.C1 = new jv6();
        this.D1 = new HashMap();
        this.E1 = new jv6();
        this.F1 = new HashMap();
        this.G1 = new jv6();
        this.H1 = new jv6();
        this.I1 = new jv6();
        this.J1 = new jv6();
        this.K1 = new jv6();
        this.L1 = new jv6();
        this.M1 = new jv6();
        this.N1 = new ArrayList();
        this.O1 = new jv6();
        this.P1 = new ArrayList();
        this.Q1 = new HashMap();
        this.X1 = new SparseIntArray();
        this.Y1 = new SparseBooleanArray();
        this.Z1 = new SparseBooleanArray();
        this.a2 = new SparseBooleanArray();
        this.e2 = true;
        this.m2 = new SparseIntArray();
        this.n2 = new ArrayList();
        this.F2 = new sy6((byte) 3);
        this.G2 = new ml7(this, (byte) 12);
        this.M2 = new jv6();
        this.N2 = new HashMap();
        this.R2 = new zo7(this);
        this.U2 = (byte) 100;
        this.t3 = true;
        this.D3 = new ArrayList();
        this.G3 = new HashMap();
        this.H3 = new HashMap();
        this.S3 = new HashSet();
        this.l4 = new ConcurrentHashMap();
        this.r4 = new ht(this.currentAccount);
        this.t4 = new SparseArray();
        HashSet hashSet = new HashSet();
        this.u4 = hashSet;
        this.v4 = new HashMap();
        this.w4 = new ArrayList();
        this.y4 = new pm7(this, (byte) 0);
        this.z4 = new pm7(this, (byte) 1);
        this.A4 = new pm7(this, (byte) 2);
        this.B4 = new gm6(this, (byte) 19);
        this.F4 = new ml7(this, (byte) 15);
        this.G4 = new ml7(this, (byte) 22);
        this.H4 = new jv6();
        this.I4 = new jv6();
        this.K4 = DesugarCollections.synchronizedSet(new HashSet());
        this.L4 = true;
        this.M4 = (byte) 2;
        this.N4 = (byte) 3;
        this.O4 = new ArrayList();
        this.P4 = new LongSparseIntArray();
        this.Q4 = new LongSparseIntArray();
        this.R4 = new LongSparseIntArray();
        this.S4 = new jv6();
        this.T4 = new HashSet();
        this.b5 = new jv6();
        this.c5 = new HashSet();
        this.d5 = new ml7(this, (byte) 25);
        this.g5 = new bp7(this);
        this.m5 = new HashSet();
        this.n5 = new HashSet();
        this.o5 = new ml7(this, (byte) 26);
        this.p5 = new LongSparseArray();
        this.q5 = new HashMap();
        this.v5 = new ml7(this, (byte) 7);
        this.x5 = new cp7(this);
        sz5.z();
        getMessagesStorage();
        getLocationController();
        cn.g3(new ml7(this, (byte) 8));
        h();
        if (this.currentAccount == 0) {
            this.c4 = a.b.getSharedPreferences("Notifications", 0);
            l = a.b.getSharedPreferences("mainconfig", 0);
            this.d4 = l;
            this.e4 = a.b.getSharedPreferences("emoji", 0);
        } else {
            this.c4 = bs1.l(new StringBuilder("Notifications"), this.currentAccount, a.b, 0);
            l = bs1.l(new StringBuilder("mainconfig"), this.currentAccount, a.b, 0);
            this.d4 = l;
            this.e4 = bs1.l(new StringBuilder("emoji"), this.currentAccount, a.b, 0);
        }
        System.currentTimeMillis();
        this.I3 = l.getBoolean("remoteConfigLoaded", false);
        this.J3 = l.getBoolean("fpnvAllowed", false);
        this.E2 = l.getInt("secretWebpage2", 2);
        this.T2 = l.getInt("maxGroupCount", 200);
        this.V2 = l.getInt("maxMegagroupCount", 10000);
        this.d3 = l.getInt("maxRecentGifsCount", 200);
        this.b3 = l.getInt("maxRecentStickersCount", 30);
        this.c3 = l.getInt("maxFaveStickersCount", 5);
        this.W2 = l.getInt("maxEditTime", 3600);
        this.X2 = l.getInt("ratingDecay", 2419200);
        this.S2 = l.getString("linkPrefix", "t.me");
        hashSet.clear();
        String string = l.getString("unreadOnlyFilters", null);
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split(",")) {
                try {
                    hashSet.add(Integer.valueOf(Integer.parseInt(str)));
                } catch (NumberFormatException unused) {
                }
            }
        }
        this.e3 = this.d4.getInt("callReceiveTimeout", 20000);
        this.f3 = this.d4.getInt("callRingTimeout", 90000);
        this.g3 = this.d4.getInt("callConnectTimeout", 30000);
        this.h3 = this.d4.getInt("callPacketTimeout", 10000);
        this.m3 = this.d4.getInt("updateCheckDelay", 86400);
        this.i3 = this.d4.getInt("maxFolderPinnedDialogsCountDefault", 100);
        this.j3 = this.d4.getInt("maxFolderPinnedDialogsCountPremium", 100);
        this.o3 = this.d4.getInt("maxMessageLength", 4096);
        this.p3 = this.d4.getInt("maxCaptionLength", 1024);
        this.k3 = this.d4.getInt("mapProvider", 0);
        this.l3 = this.d4.getInt("availableMapProviders", 3);
        this.n3 = this.d4.getString("pk", null);
        this.z3 = this.d4.getString("installReferer", null);
        this.Y2 = this.d4.getInt("revokeTimeLimit", Integer.MAX_VALUE);
        this.Z2 = this.d4.getInt("revokeTimePmLimit", Integer.MAX_VALUE);
        this.a3 = this.d4.getBoolean("canRevokePmInbox", this.a3);
        this.r3 = this.d4.getBoolean("preloadFeaturedStickers", false);
        this.x2 = this.d4.getLong("proxy_dialog", 0L);
        this.r2 = this.d4.getInt("nextPromoInfoCheckTime", 0);
        this.y2 = this.d4.getInt("promo_dialog_type", 0);
        this.z2 = this.d4.getString("promo_psa_message", null);
        this.A2 = this.d4.getString("promo_psa_type", null);
        this.B2 = this.d4.getString("proxyDialogAddress", null);
        this.u3 = this.d4.getString("gifSearchBot", "gif");
        this.v3 = this.d4.getString("imageSearchBot", "pic");
        this.q3 = this.d4.getBoolean("blockedCountry", false);
        this.y3 = this.d4.getString("suggestedLangCode", "en");
        this.s3 = this.d4.getBoolean("showFiltersTooltip", false);
        this.t3 = this.d4.getBoolean("databaseMigrationEnabled", true);
        this.A3 = this.d4.getStringSet("pendingSuggestions", null);
        this.B3 = this.d4.getStringSet("dismissedSuggestions", null);
        this.g4 = this.d4.getInt("transcribeButtonPressed", 0);
        this.R3 = this.d4.getLong("telegramAntispamUserId", -1L);
        if (ConnectionsManager.native_isTestBackend(this.currentAccount) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.Y3 = (HashSet) Collection.EL.stream(this.d4.getStringSet("whitelistedBots", new HashSet())).map(new m20((byte) 11)).collect(Collectors.toCollection(new zo1((byte) 1)));
        String string2 = this.d4.getString("starsGroupcallMessageLimits", null);
        if (string2 != null && string2.length() != 0) {
            try {
                a = DesugarArrays.stream(string2.split(",")).mapToInt(new jo((byte) 8)).toArray();
            } catch (Exception e) {
                rk4.g(e, true);
                a = ls5.a();
            }
        } else {
            a = ls5.a();
        }
        this.Z3 = a;
        this.X3 = this.d4.getString("storiesPosting", "enabled");
        this.K3 = tp7.b(0, this.d4.getString("peerColors", ""));
        this.L3 = tp7.b(1, this.d4.getString("profilePeerColors", ""));
        SharedPreferences sharedPreferences = this.d4;
        boolean z2 = e41.a;
        int i3 = sharedPreferences.getInt("transcribeAudioTrialWeeklyNumber", 0);
        this.M3 = i3;
        this.O3 = this.d4.getInt("transcribeAudioTrialCurrentNumber", i3);
        this.N3 = this.d4.getInt("transcribeAudioTrialCooldownUntil", 0);
        this.W3 = this.d4.getBoolean("storyQualityFull", true);
        this.V3 = this.d4.getBoolean("savedViewAsChats", false);
        this.s4 = this.d4.getBoolean("folderTags", false);
        this.P3 = this.d4.getStringSet("webAppAllowedProtocols", new HashSet(Arrays.asList("http", "https")));
        this.Q3 = this.d4.getStringSet("ignoreRestrictionReasons", new HashSet(Arrays.asList(new String[0])));
        this.S3 = this.d4.getStringSet("starrefStartParamPrefixes", new HashSet(Arrays.asList("_tgr_")));
        this.T3 = this.d4.getLong("paidReactionsAnonymousTime", 0L);
        this.a4 = DesugarArrays.stream(this.d4.getString("tonStakediceStakeSuggestedAmounts", "100000000,1000000000,2000000000,5000000000,10000000000,20000000000").split(",")).mapToLong(new aj((byte) 1)).toArray();
        this.b4 = (int[][]) DesugarArrays.stream(this.d4.getString("stargiftsCraftAttributesPermilles", "90,,80,200,,70,190,460,,60,180,450,1000").split(",,")).map(new m20((byte) 12)).toArray(new hl7((byte) 0));
        ht htVar = this.r4;
        SharedPreferences sharedPreferences2 = this.d4;
        htVar.getClass();
        String[] strArr = ht.V3;
        SharedPreferences.Editor editor = null;
        for (int i4 = 0; i4 < 4; i4++) {
            String str2 = strArr[i4];
            if (sharedPreferences2.contains(str2)) {
                editor = editor == null ? sharedPreferences2.edit() : editor;
                editor.remove(str2);
            }
        }
        if (editor != null) {
            editor.apply();
        }
        for (vw2 vw2Var : htVar.a.a.values()) {
            vw2Var.d(sharedPreferences2);
        }
        this.r4.Q0.a(new ml7(this, (byte) 0));
        this.r4.I1.a(new ml7(this, (byte) 1));
        ml7 ml7Var = new ml7(this, (byte) 11);
        this.r4.N3.a(ml7Var);
        this.r4.O3.a(ml7Var);
        this.r4.P3.a(new sy6((byte) 4));
        this.r4.H0.a(new ml7(this, (byte) 14));
        System.currentTimeMillis();
        this.U3 = null;
        if (System.currentTimeMillis() - this.T3 < 7200000) {
            boolean contains = this.d4.contains("paidReactionsDialogId");
            SharedPreferences sharedPreferences3 = this.d4;
            if (contains) {
                this.U3 = Long.valueOf(sharedPreferences3.getLong("paidReactionsDialogId", 0L));
            } else {
                this.U3 = Long.valueOf(sharedPreferences3.getBoolean("paidReactionsAnonymous", false) ? 2666000L : 0L);
            }
        }
        cn.g3(new ml7(this, (byte) 9));
        e41.h = this.d4.getString("googleAuthClientId", e41.h);
        if (this.d4.contains("dcDomainName2")) {
            this.w3 = this.d4.getString("dcDomainName2", "apv3.stel.com");
        } else {
            this.w3 = z ? "tapv3.stel.com" : "apv3.stel.com";
        }
        if (this.d4.contains("webFileDatacenterId")) {
            this.x3 = this.d4.getInt("webFileDatacenterId", 4);
        } else {
            if (z) {
                i2 = 2;
            } else {
                i2 = 4;
            }
            this.x3 = i2;
        }
        SparseIntArray sparseIntArray = this.J0;
        String string3 = this.d4.getString("premiumFeaturesTypesToPosition", null);
        sparseIntArray.clear();
        if (string3 != null) {
            String[] split = string3.split("_");
            for (int i5 = 0; i5 < split.length; i5++) {
                sparseIntArray.put(Integer.parseInt(split[i5]), i5);
            }
        }
        SparseIntArray sparseIntArray2 = this.K0;
        String string4 = this.d4.getString("businessFeaturesTypesToPosition", null);
        sparseIntArray2.clear();
        if (string4 != null) {
            String[] split2 = string4.split("_");
            for (int i6 = 0; i6 < split2.length; i6++) {
                sparseIntArray2.put(Integer.parseInt(split2[i6]), i6);
            }
        }
        if (this.A3 != null) {
            this.A3 = new HashSet(this.A3);
        } else {
            this.A3 = new HashSet();
        }
        if (this.B3 != null) {
            this.B3 = new HashSet(this.B3);
        } else {
            this.B3 = new HashSet();
        }
        this.F3 = this.d4.getString("autologinToken", null);
        Set<String> stringSet = this.d4.getStringSet("diceEmojies", null);
        if (stringSet == null) {
            HashSet hashSet2 = new HashSet();
            this.E3 = hashSet2;
            hashSet2.add("🎲");
            this.E3.add("🎯");
        } else {
            this.E3 = new HashSet(stringSet);
        }
        String string5 = this.d4.getString("diceSuccess", null);
        if (string5 == null) {
            this.G3.put("🎯", new mp7(62, 6));
        } else {
            try {
                byte[] decode = Base64.decode(string5, 0);
                if (decode != null) {
                    SerializedData serializedData = new SerializedData(decode);
                    int readInt32 = serializedData.readInt32(true);
                    for (int i7 = 0; i7 < readInt32; i7++) {
                        this.G3.put(serializedData.readString(true), new mp7(serializedData.readInt32(true), serializedData.readInt32(true)));
                    }
                    serializedData.cleanup();
                }
            } catch (Exception e2) {
                rk4.g(e2, true);
            }
        }
        String string6 = this.d4.getString("emojiSounds", null);
        if (string6 != null) {
            try {
                byte[] decode2 = Base64.decode(string6, 0);
                if (decode2 != null) {
                    SerializedData serializedData2 = new SerializedData(decode2);
                    int readInt322 = serializedData2.readInt32(true);
                    for (int i8 = 0; i8 < readInt322; i8++) {
                        HashMap hashMap = this.H3;
                        String readString = serializedData2.readString(true);
                        long readInt64 = serializedData2.readInt64(true);
                        long readInt642 = serializedData2.readInt64(true);
                        byte[] readByteArray = serializedData2.readByteArray(true);
                        ?? obj = new Object();
                        obj.a = readInt64;
                        obj.b = readInt642;
                        obj.c = readByteArray;
                        hashMap.put(readString, obj);
                    }
                    serializedData2.cleanup();
                }
            } catch (Exception e3) {
                rk4.g(e3, true);
            }
        }
        String string7 = this.d4.getString("gifSearchEmojies", null);
        if (string7 == null) {
            this.D3.add("👍");
            this.D3.add("👎");
            this.D3.add("😍");
            this.D3.add("😂");
            this.D3.add("😮");
            this.D3.add("🙄");
            this.D3.add("😥");
            this.D3.add("😡");
            this.D3.add("🥳");
            this.D3.add("😎");
        } else {
            try {
                byte[] decode3 = Base64.decode(string7, 0);
                if (decode3 != null) {
                    SerializedData serializedData3 = new SerializedData(decode3);
                    int readInt323 = serializedData3.readInt32(true);
                    for (int i9 = 0; i9 < readInt323; i9++) {
                        this.D3.add(serializedData3.readString(true));
                    }
                    serializedData3.cleanup();
                }
            } catch (Exception e4) {
                rk4.g(e4, true);
            }
        }
        cn.h3(new ml7(this, (byte) 15), 2000L);
        cn.h3(new ml7(this, (byte) 7), 2000L);
        cn.h3(new ml7(this, (byte) 16), 400L);
        ?? li0Var = new li0(i);
        li0Var.a = new jv6();
        li0Var.b = new jv6();
        li0Var.c = new LongSparseIntArray();
        li0Var.d = new LongSparseIntArray();
        li0Var.e = new jv6();
        li0Var.f = new jv6();
        li0Var.h = new LongSparseLongArray();
        li0Var.n = new LongSparseIntArray();
        new LongSparseIntArray();
        li0Var.r = new LongSparseIntArray();
        li0Var.s = new jv6();
        this.m4 = li0Var;
        this.n4 = new x81(i);
        this.o4 = new yoc(this);
        Utilities.e.b(new ml7(this, (byte) 17));
    }

    public static ArrayList A0(TLRPC.Updates updates, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (updates != null) {
            if (cls.isInstance(updates.update)) {
                TLRPC.Update update = updates.update;
                updates.update = null;
                arrayList.add((TLRPC.Update) cls.cast(update));
            }
            if (updates.updates != null) {
                int i = 0;
                while (i < updates.updates.size()) {
                    if (cls.isInstance(updates.updates.get(i))) {
                        arrayList.add((TLRPC.Update) cls.cast(updates.updates.remove(i)));
                        i--;
                    }
                    i++;
                }
            }
        }
        return arrayList;
    }

    public static SharedPreferences A1(int i) {
        return w1(i).c4;
    }

    public static boolean J2(TLRPC.User user) {
        if (user != null && user.premium && !O2(user)) {
            return true;
        }
        return false;
    }

    public static int J3(ArrayList arrayList) {
        TLRPC.Message message;
        int i;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; arrayList != null && i3 < arrayList.size(); i3++) {
            qh7 qh7Var = (qh7) arrayList.get(i3);
            if (qh7Var != null && (message = qh7Var.k) != null && (i = message.date) > i2) {
                i2 = i;
            }
        }
        return i2;
    }

    public static boolean O2(TLRPC.User user) {
        if (user != null) {
            if (!user.support) {
                long j = user.id;
                if (j == 777000 || j == 333000 || j == 4240000 || j == 4244000 || j == 4245000 || j == 4246000 || j == 410000 || j == 420000 || j == 431000 || j == 431415000 || j == 434000 || j == 4243000 || j == 439000 || j == 449000 || j == 450000 || j == 452000 || j == 454000 || j == 4254000 || j == 455000 || j == 460000 || j == 470000 || j == 479000 || j == 796000 || j == 482000 || j == 490000 || j == 496000 || j == 497000 || j == 498000 || j == 4298000) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static long T1(TLRPC.Reaction reaction) {
        int i;
        if (reaction == null) {
            return 0L;
        }
        long j = reaction.tag_long_id;
        if (j != 0) {
            return j;
        }
        if (reaction instanceof TLRPC.TL_reactionEmoji) {
            int i2 = 0;
            String substring = Utilities.a(((TLRPC.TL_reactionEmoji) reaction).emoticon).substring(0, 16);
            int length = substring.length();
            if (length != 0) {
                if (substring.charAt(0) == '+' && length > 1) {
                    i2 = 1;
                }
                long j2 = 0;
                while (i2 < length) {
                    int digit = Character.digit(substring.charAt(i2), 16);
                    if (digit != -1) {
                        if (j2 >= 0 && j2 <= 1152921504606846975L && (i != 0 || digit <= 15)) {
                            j2 = (j2 << 4) + digit;
                            i2++;
                        } else {
                            throw new NumberFormatException("Too large for unsigned long: ".concat(substring.toString()));
                        }
                    } else {
                        throw new NumberFormatException(substring.toString());
                    }
                }
                reaction.tag_long_id = j2;
                return j2;
            }
            throw new NumberFormatException("empty string");
        } else if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji)) {
            return 0L;
        } else {
            long j3 = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            reaction.tag_long_id = j3;
            return j3;
        }
    }

    public static boolean U2(TLRPC.UserFull userFull) {
        if (userFull != null) {
            if (!userFull.noforwards_peer_enabled && !userFull.noforwards_my_enabled) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static long W1(TLRPC.Update update) {
        if (update instanceof TL_update.TL_updateNewChannelMessage) {
            return ((TL_update.TL_updateNewChannelMessage) update).message.peer_id.channel_id;
        }
        if (update instanceof TL_update.TL_updateEditChannelMessage) {
            return ((TL_update.TL_updateEditChannelMessage) update).message.peer_id.channel_id;
        }
        if (update instanceof TL_update.TL_updateReadChannelOutbox) {
            return ((TL_update.TL_updateReadChannelOutbox) update).channel_id;
        }
        if (update instanceof TL_update.TL_updateChannelMessageViews) {
            return ((TL_update.TL_updateChannelMessageViews) update).channel_id;
        }
        if (update instanceof TL_update.TL_updateChannelMessageForwards) {
            return ((TL_update.TL_updateChannelMessageForwards) update).channel_id;
        }
        if (update instanceof TL_update.TL_updateChannelTooLong) {
            return ((TL_update.TL_updateChannelTooLong) update).channel_id;
        }
        if (update instanceof TL_update.TL_updateChannelReadMessagesContents) {
            return ((TL_update.TL_updateChannelReadMessagesContents) update).channel_id;
        }
        if (update instanceof TL_update.TL_updateChannelAvailableMessages) {
            return ((TL_update.TL_updateChannelAvailableMessages) update).channel_id;
        }
        if (update instanceof TL_update.TL_updateChannel) {
            return ((TL_update.TL_updateChannel) update).channel_id;
        }
        if (update instanceof TL_update.TL_updateChannelWebPage) {
            return ((TL_update.TL_updateChannelWebPage) update).channel_id;
        }
        if (update instanceof TL_update.TL_updateDeleteChannelMessages) {
            return ((TL_update.TL_updateDeleteChannelMessages) update).channel_id;
        }
        if (update instanceof TL_update.TL_updateDeleteMessagesUpTo) {
            return ((TL_update.TL_updateDeleteMessagesUpTo) update).peer.channel_id;
        }
        if (update instanceof TL_update.TL_updateReadChannelInbox) {
            return ((TL_update.TL_updateReadChannelInbox) update).channel_id;
        }
        if (update instanceof TL_update.TL_updatePinnedForumTopic) {
            return ((TL_update.TL_updatePinnedForumTopic) update).peer.channel_id;
        }
        if (update instanceof TL_update.TL_updatePinnedForumTopics) {
            return ((TL_update.TL_updatePinnedForumTopics) update).peer.channel_id;
        }
        if (update instanceof TL_update.TL_updateReadChannelDiscussionInbox) {
            return ((TL_update.TL_updateReadChannelDiscussionInbox) update).channel_id;
        }
        if (update instanceof TL_update.TL_updateReadChannelDiscussionOutbox) {
            return ((TL_update.TL_updateReadChannelDiscussionOutbox) update).channel_id;
        }
        if (update instanceof TL_update.TL_updateChannelUserTyping) {
            return ((TL_update.TL_updateChannelUserTyping) update).channel_id;
        }
        if (update instanceof TL_update.TL_updatePinnedChannelMessages) {
            return ((TL_update.TL_updatePinnedChannelMessages) update).channel_id;
        }
        if (update instanceof TL_update.TL_updateChannelViewForumAsMessages) {
            return ((TL_update.TL_updateChannelViewForumAsMessages) update).channel_id;
        }
        if (e41.a) {
            rk4.d("trying to get unknown update channel_id for " + update);
            return 0L;
        }
        return 0L;
    }

    public static int X1(TLRPC.Update update) {
        if (update instanceof TL_update.TL_updateDeleteMessages) {
            return ((TL_update.TL_updateDeleteMessages) update).pts;
        }
        if (update instanceof TL_update.TL_updateDeleteMessagesUpTo) {
            return ((TL_update.TL_updateDeleteMessagesUpTo) update).pts;
        }
        if (update instanceof TL_update.TL_updateNewChannelMessage) {
            return ((TL_update.TL_updateNewChannelMessage) update).pts;
        }
        if (update instanceof TL_update.TL_updateReadHistoryOutbox) {
            return ((TL_update.TL_updateReadHistoryOutbox) update).pts;
        }
        if (update instanceof TL_update.TL_updateNewMessage) {
            return ((TL_update.TL_updateNewMessage) update).pts;
        }
        if (update instanceof TL_update.TL_updateEditMessage) {
            return ((TL_update.TL_updateEditMessage) update).pts;
        }
        if (update instanceof TL_update.TL_updateWebPage) {
            return ((TL_update.TL_updateWebPage) update).pts;
        }
        if (update instanceof TL_update.TL_updateReadHistoryInbox) {
            return ((TL_update.TL_updateReadHistoryInbox) update).pts;
        }
        if (update instanceof TL_update.TL_updateChannelWebPage) {
            return ((TL_update.TL_updateChannelWebPage) update).pts;
        }
        if (update instanceof TL_update.TL_updateDeleteChannelMessages) {
            return ((TL_update.TL_updateDeleteChannelMessages) update).pts;
        }
        if (update instanceof TL_update.TL_updateEditChannelMessage) {
            return ((TL_update.TL_updateEditChannelMessage) update).pts;
        }
        if (update instanceof TL_update.TL_updateReadMessagesContents) {
            return ((TL_update.TL_updateReadMessagesContents) update).pts;
        }
        if (update instanceof TL_update.TL_updateChannelTooLong) {
            return ((TL_update.TL_updateChannelTooLong) update).pts;
        }
        if (update instanceof TL_update.TL_updateFolderPeers) {
            return ((TL_update.TL_updateFolderPeers) update).pts;
        }
        if (update instanceof TL_update.TL_updatePinnedChannelMessages) {
            return ((TL_update.TL_updatePinnedChannelMessages) update).pts;
        }
        if (update instanceof TL_update.TL_updatePinnedMessages) {
            return ((TL_update.TL_updatePinnedMessages) update).pts;
        }
        if (update instanceof TL_update.TL_updateMessageWidgetData) {
            return ((TL_update.TL_updateMessageWidgetData) update).pts;
        }
        return 0;
    }

    public static int Y1(TLRPC.Update update) {
        if (update instanceof TL_update.TL_updateDeleteMessages) {
            return ((TL_update.TL_updateDeleteMessages) update).pts_count;
        }
        if (update instanceof TL_update.TL_updateDeleteMessagesUpTo) {
            return ((TL_update.TL_updateDeleteMessagesUpTo) update).pts_count;
        }
        if (update instanceof TL_update.TL_updateNewChannelMessage) {
            return ((TL_update.TL_updateNewChannelMessage) update).pts_count;
        }
        if (update instanceof TL_update.TL_updateReadHistoryOutbox) {
            return ((TL_update.TL_updateReadHistoryOutbox) update).pts_count;
        }
        if (update instanceof TL_update.TL_updateNewMessage) {
            return ((TL_update.TL_updateNewMessage) update).pts_count;
        }
        if (update instanceof TL_update.TL_updateEditMessage) {
            return ((TL_update.TL_updateEditMessage) update).pts_count;
        }
        if (update instanceof TL_update.TL_updateWebPage) {
            return ((TL_update.TL_updateWebPage) update).pts_count;
        }
        if (update instanceof TL_update.TL_updateReadHistoryInbox) {
            return ((TL_update.TL_updateReadHistoryInbox) update).pts_count;
        }
        if (update instanceof TL_update.TL_updateChannelWebPage) {
            return ((TL_update.TL_updateChannelWebPage) update).pts_count;
        }
        if (update instanceof TL_update.TL_updateDeleteChannelMessages) {
            return ((TL_update.TL_updateDeleteChannelMessages) update).pts_count;
        }
        if (update instanceof TL_update.TL_updateEditChannelMessage) {
            return ((TL_update.TL_updateEditChannelMessage) update).pts_count;
        }
        if (update instanceof TL_update.TL_updateReadMessagesContents) {
            return ((TL_update.TL_updateReadMessagesContents) update).pts_count;
        }
        if (update instanceof TL_update.TL_updateFolderPeers) {
            return ((TL_update.TL_updateFolderPeers) update).pts_count;
        }
        if (update instanceof TL_update.TL_updatePinnedChannelMessages) {
            return ((TL_update.TL_updatePinnedChannelMessages) update).pts_count;
        }
        if (update instanceof TL_update.TL_updatePinnedMessages) {
            return ((TL_update.TL_updatePinnedMessages) update).pts_count;
        }
        if (update instanceof TL_update.TL_updateMessageWidgetData) {
            return ((TL_update.TL_updateMessageWidgetData) update).pts_count;
        }
        return 0;
    }

    public static int Z1(TLRPC.Update update) {
        if ((update instanceof TL_update.TL_updateNewMessage) || (update instanceof TL_update.TL_updateReadMessagesContents) || (update instanceof TL_update.TL_updateReadHistoryInbox) || (update instanceof TL_update.TL_updateReadHistoryOutbox) || (update instanceof TL_update.TL_updateDeleteMessages) || (update instanceof TL_update.TL_updateWebPage) || (update instanceof TL_update.TL_updateEditMessage) || (update instanceof TL_update.TL_updateFolderPeers) || (update instanceof TL_update.TL_updatePinnedMessages) || (update instanceof TL_update.TL_updateMessageWidgetData)) {
            return 0;
        }
        if (update instanceof TL_update.TL_updateNewEncryptedMessage) {
            return 1;
        }
        if ((update instanceof TL_update.TL_updateNewChannelMessage) || (update instanceof TL_update.TL_updateDeleteChannelMessages) || (update instanceof TL_update.TL_updateEditChannelMessage) || (update instanceof TL_update.TL_updateChannelWebPage) || (update instanceof TL_update.TL_updatePinnedChannelMessages)) {
            return 2;
        }
        if (update instanceof TL_update.TL_updateDeleteMessagesUpTo) {
            if (!(((TL_update.TL_updateDeleteMessagesUpTo) update).peer instanceof TLRPC.TL_peerChannel)) {
                return 0;
            }
            return 2;
        }
        return 3;
    }

    public static String Z2(int[] iArr) {
        return (String) DesugarArrays.stream(iArr).mapToObj(new hl7((byte) 1)).collect(Collectors.joining(","));
    }

    public static String d2(TLRPC.User user) {
        String str = user.first_name;
        if (str != null && str.length() > 0) {
            return cn.E2(user.first_name);
        }
        String str2 = user.last_name;
        if (str2 != null && str2.length() > 0) {
            return cn.E2(user.last_name);
        }
        return "";
    }

    public static SharedPreferences f1() {
        return w1(0).e4;
    }

    public static SharedPreferences g1() {
        return w1(0).d4;
    }

    public static SharedPreferences h1() {
        return w1(0).c4;
    }

    public static TLRPC.TL_wallPaperSettings h2(y6c y6cVar) {
        TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
        tL_wallPaperSettings.blur = y6cVar.i;
        tL_wallPaperSettings.motion = y6cVar.j;
        int i = y6cVar.d;
        if (i != 0) {
            tL_wallPaperSettings.background_color = i & 16777215;
            int i2 = tL_wallPaperSettings.flags;
            tL_wallPaperSettings.intensity = (int) (y6cVar.k * 100.0f);
            tL_wallPaperSettings.flags = i2 | 9;
        } else {
            float f = y6cVar.k;
            if (f > 0.0f) {
                tL_wallPaperSettings.intensity = (int) (f * 100.0f);
                tL_wallPaperSettings.flags |= 8;
            }
        }
        int i3 = y6cVar.e;
        if (i3 != 0) {
            tL_wallPaperSettings.second_background_color = i3 & 16777215;
            tL_wallPaperSettings.rotation = cn.u1(y6cVar.h, true);
            tL_wallPaperSettings.flags |= 16;
        }
        int i4 = y6cVar.f;
        if (i4 != 0) {
            tL_wallPaperSettings.third_background_color = i4 & 16777215;
            tL_wallPaperSettings.flags |= 32;
        }
        int i5 = y6cVar.g;
        if (i5 != 0) {
            tL_wallPaperSettings.fourth_background_color = i5 & 16777215;
            tL_wallPaperSettings.flags |= 64;
        }
        return tL_wallPaperSettings;
    }

    public static boolean i2(String str, ArrayList arrayList) {
        String lowerCase = str.toLowerCase();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            String lowerCase2 = ((TL_account.WebDomainException) arrayList.get(i)).domain.toLowerCase();
            if (!TextUtils.equals(lowerCase2, lowerCase)) {
                if (lowerCase.endsWith("." + lowerCase2)) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static TLRPC.InputChannel k1(TLRPC.Chat chat) {
        if (fh2.T(chat)) {
            if (chat.access_hash == 0 && chat.fromMessageDialogId != 0 && chat.fromMessageId != 0) {
                TLRPC.TL_inputChannelFromMessage tL_inputChannelFromMessage = new TLRPC.TL_inputChannelFromMessage();
                tL_inputChannelFromMessage.channel_id = chat.id;
                tL_inputChannelFromMessage.peer = w1(yuc.w0).n1(chat.fromMessageDialogId);
                tL_inputChannelFromMessage.msg_id = chat.fromMessageId;
                return tL_inputChannelFromMessage;
            }
            TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
            tL_inputChannel.channel_id = chat.id;
            tL_inputChannel.access_hash = chat.access_hash;
            return tL_inputChannel;
        }
        return new TLRPC.TL_inputChannelEmpty();
    }

    public static void l0(ArrayList arrayList, TL_account.WebDomainException webDomainException) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            if (TL_account.WebDomainException.equalsByDomain((TL_account.WebDomainException) arrayList.get(i), webDomainException)) {
                arrayList.remove(i);
                i--;
                size--;
            }
            i++;
        }
    }

    public static TLRPC.TL_inputMessageID l1(int i) {
        TLRPC.TL_inputMessageID tL_inputMessageID = new TLRPC.TL_inputMessageID();
        tL_inputMessageID.id = i;
        return tL_inputMessageID;
    }

    public static void l5(String str, e eVar) {
        if (eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getParentActivity());
            String M0 = uo6.M0(2131751377, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            HashMap hashMap = new HashMap();
            int i = d7c.F5;
            hashMap.put("info1", Integer.valueOf(eVar.getThemedColor(i)));
            hashMap.put("info2", Integer.valueOf(eVar.getThemedColor(i)));
            alertDialog$Builder.l(2131624128, 52, eVar.getThemedColor(i), hashMap);
            efVar.a0 = true;
            alertDialog$Builder.j(uo6.M0(2131751964, null), null);
            efVar.X = str;
            eVar.showDialog(efVar);
        }
    }

    public static ArrayList m1(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(l1(((Integer) arrayList.get(i)).intValue()));
        }
        return arrayList2;
    }

    public static TLRPC.InputPeer o1(TLObject tLObject) {
        if (tLObject instanceof TLRPC.User) {
            return r1((TLRPC.User) tLObject);
        }
        if (tLObject instanceof TLRPC.Chat) {
            return p1((TLRPC.Chat) tLObject);
        }
        return null;
    }

    public static TLRPC.InputPeer p1(TLRPC.Chat chat) {
        if (fh2.T(chat)) {
            if (chat != null && chat.access_hash == 0 && chat.fromMessageDialogId != 0 && chat.fromMessageId != 0) {
                TLRPC.TL_inputPeerChannelFromMessage tL_inputPeerChannelFromMessage = new TLRPC.TL_inputPeerChannelFromMessage();
                tL_inputPeerChannelFromMessage.channel_id = chat.id;
                tL_inputPeerChannelFromMessage.peer = w1(yuc.w0).n1(chat.fromMessageDialogId);
                tL_inputPeerChannelFromMessage.msg_id = chat.fromMessageId;
                return tL_inputPeerChannelFromMessage;
            }
            TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
            tL_inputPeerChannel.channel_id = chat.id;
            tL_inputPeerChannel.access_hash = chat.access_hash;
            return tL_inputPeerChannel;
        }
        TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
        tL_inputPeerChat.chat_id = chat.id;
        return tL_inputPeerChat;
    }

    public static TLRPC.TL_emojiStatusCollectible q0(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = new TLRPC.TL_emojiStatusCollectible();
        tL_emojiStatusCollectible.collectible_id = tL_starGiftUnique.id;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        tL_emojiStatusCollectible.title = tL_starGiftUnique.title + " #" + tL_starGiftUnique.num;
        if (stargiftattributemodel != null) {
            tL_emojiStatusCollectible.document_id = stargiftattributemodel.document.id;
        }
        if (stargiftattributepattern != null) {
            tL_emojiStatusCollectible.pattern_document_id = stargiftattributepattern.document.id;
        }
        if (stargiftattributebackdrop != null) {
            tL_emojiStatusCollectible.center_color = stargiftattributebackdrop.center_color;
            tL_emojiStatusCollectible.edge_color = stargiftattributebackdrop.edge_color;
            tL_emojiStatusCollectible.text_color = stargiftattributebackdrop.text_color;
            tL_emojiStatusCollectible.pattern_color = stargiftattributebackdrop.pattern_color;
        }
        return tL_emojiStatusCollectible;
    }

    public static TLRPC.InputPeer r1(TLRPC.User user) {
        if (user != null && user.access_hash == 0 && user.fromMessageDialogId != 0 && user.fromMessageId != 0) {
            TLRPC.TL_inputPeerUserFromMessage tL_inputPeerUserFromMessage = new TLRPC.TL_inputPeerUserFromMessage();
            tL_inputPeerUserFromMessage.user_id = user.id;
            tL_inputPeerUserFromMessage.peer = w1(yuc.w0).n1(user.fromMessageDialogId);
            tL_inputPeerUserFromMessage.msg_id = user.fromMessageId;
            return tL_inputPeerUserFromMessage;
        }
        TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
        tL_inputPeerUser.user_id = user.id;
        tL_inputPeerUser.access_hash = user.access_hash;
        return tL_inputPeerUser;
    }

    public static boolean t0(TLRPC.MessageMedia messageMedia, TLRPC.MessageMedia messageMedia2) {
        if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            if ((messageMedia2 instanceof TLRPC.TL_messageMediaDocument) && messageMedia.document.id == messageMedia2.document.id) {
                return true;
            }
            return false;
        } else if ((messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo.id == messageMedia2.photo.id) {
            return true;
        } else {
            return false;
        }
    }

    public static TLRPC.InputMedia t5(TLRPC.MessageMedia messageMedia) {
        if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputMediaDocument.id = tL_inputDocument;
            TLRPC.Document document = messageMedia.document;
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            return tL_inputMediaDocument;
        } else if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
            TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
            tL_inputMediaPhoto.id = tL_inputPhoto;
            TLRPC.Photo photo = messageMedia.photo;
            tL_inputPhoto.id = photo.id;
            tL_inputPhoto.access_hash = photo.access_hash;
            tL_inputPhoto.file_reference = photo.file_reference;
            return tL_inputMediaPhoto;
        } else {
            return null;
        }
    }

    public static void u0(long j, TLObject tLObject, ArrayList arrayList) {
        int i = 0;
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            if (user.access_hash == 0 && user.fromMessageDialogId == 0 && arrayList != null) {
                while (i < arrayList.size()) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                    if (im3.n(message.from_id) == user.id) {
                        user.fromMessageDialogId = j;
                        user.fromMessageId = message.id;
                        return;
                    }
                    i++;
                }
            }
        } else if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            if (chat.access_hash == 0 && chat.fromMessageDialogId == 0 && arrayList != null) {
                while (i < arrayList.size()) {
                    TLRPC.Message message2 = (TLRPC.Message) arrayList.get(i);
                    if (im3.n(message2.from_id) == (-chat.id)) {
                        chat.fromMessageDialogId = j;
                        chat.fromMessageId = message2.id;
                        return;
                    }
                    i++;
                }
            }
        }
    }

    public static TLRPC.InputWallPaper v1(y6c y6cVar) {
        if (y6cVar.l > 0) {
            TLRPC.TL_inputWallPaper tL_inputWallPaper = new TLRPC.TL_inputWallPaper();
            tL_inputWallPaper.id = y6cVar.l;
            tL_inputWallPaper.access_hash = y6cVar.m;
            return tL_inputWallPaper;
        }
        TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
        tL_inputWallPaperSlug.slug = y6cVar.c;
        return tL_inputWallPaperSlug;
    }

    public static cq7 w1(int i) {
        cq7 cq7Var;
        cq7 cq7Var2 = C5[i];
        if (cq7Var2 == null) {
            synchronized (D5[i]) {
                cq7Var = C5[i];
                if (cq7Var == null) {
                    cq7[] cq7VarArr = C5;
                    cq7 cq7Var3 = new cq7(i);
                    cq7VarArr[i] = cq7Var3;
                    cq7Var = cq7Var3;
                }
            }
            return cq7Var;
        }
        return cq7Var2;
    }

    public static ArrayList z0(TLRPC.Updates updates, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (updates != null) {
            if (cls.isInstance(updates.update)) {
                arrayList.add((TLRPC.Update) cls.cast(updates.update));
            }
            if (updates.updates != null) {
                for (int i = 0; i < updates.updates.size(); i++) {
                    TLRPC.Update update = updates.updates.get(i);
                    if (cls.isInstance(update)) {
                        arrayList.add((TLRPC.Update) cls.cast(update));
                    }
                }
            }
        }
        return arrayList;
    }

    public final void A(long j, String str, js2 js2Var) {
        TLMethod_messages_editChatTitle tLMethod_messages_editChatTitle;
        if (fh2.S(this.currentAccount, j)) {
            TLMethod_channels_editTitle tLMethod_channels_editTitle = new TLMethod_channels_editTitle();
            tLMethod_channels_editTitle.channel = j1(j);
            tLMethod_channels_editTitle.title = str;
            tLMethod_messages_editChatTitle = tLMethod_channels_editTitle;
        } else {
            TLMethod_messages_editChatTitle tLMethod_messages_editChatTitle2 = new TLMethod_messages_editChatTitle();
            tLMethod_messages_editChatTitle2.chat_id = j;
            tLMethod_messages_editChatTitle2.title = str;
            tLMethod_messages_editChatTitle = tLMethod_messages_editChatTitle2;
        }
        getConnectionsManager().sendRequest(tLMethod_messages_editChatTitle, new ao7(this, js2Var, (byte) 0), 64);
    }

    public final boolean A2(qh7 qh7Var) {
        if (qh7Var != null && z2(qh7.E0(qh7Var.k))) {
            return true;
        }
        return false;
    }

    public final void A3(long j, int i, long j2) {
        qs7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new ir7(messagesStorage, i, -j, j2, (byte) 0));
        if (j != 0) {
            TLMethod_channels_readMessageContents tLMethod_channels_readMessageContents = new TLMethod_channels_readMessageContents();
            tLMethod_channels_readMessageContents.channel = j1(j);
            tLMethod_channels_readMessageContents.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(tLMethod_channels_readMessageContents, new jj2((byte) 0));
            return;
        }
        TLMethod_messages_readMessageContents tLMethod_messages_readMessageContents = new TLMethod_messages_readMessageContents();
        tLMethod_messages_readMessageContents.id.add(Integer.valueOf(i));
        getConnectionsManager().sendRequest(tLMethod_messages_readMessageContents, new kk7(this, (byte) 14));
    }

    public final void A4() {
        TLRPC.Dialog dialog = this.v2;
        if (dialog == null) {
            return;
        }
        long j = dialog.id;
        if (j < 0) {
            TLRPC.Chat O0 = O0(Long.valueOf(-j));
            if (fh2.r0(O0) || O0.restricted) {
                w4(this.v2);
            }
        } else {
            w4(dialog);
        }
        this.v2 = null;
        n5(null);
        getNotificationCenter().k(v28.r, new Object[0]);
    }

    public final void A5(long j, TLRPC.EmojiStatus emojiStatus, TL_stars.TL_starGiftUnique tL_starGiftUnique, t18 t18Var) {
        boolean z;
        TLRPC.EmojiStatus emojiStatus2;
        TLMethod_channels_updateEmojiStatus tLMethod_channels_updateEmojiStatus;
        if (j != 0 && j != getUserConfig().e()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            this.D4++;
            this.E4++;
        }
        if ((emojiStatus instanceof TLRPC.TL_inputEmojiStatusCollectible) && k09.B(tL_starGiftUnique)) {
            emojiStatus2 = q0(tL_starGiftUnique);
        } else {
            emojiStatus2 = emojiStatus;
        }
        if (z) {
            TLMethod_account_updateEmojiStatus tLMethod_account_updateEmojiStatus = new TLMethod_account_updateEmojiStatus();
            tLMethod_account_updateEmojiStatus.emoji_status = emojiStatus;
            TLRPC.User f = getUserConfig().f();
            tLMethod_channels_updateEmojiStatus = tLMethod_account_updateEmojiStatus;
            if (f != null) {
                f.emoji_status = emojiStatus2;
                getNotificationCenter().k(v28.v5, f);
                tLMethod_channels_updateEmojiStatus = tLMethod_account_updateEmojiStatus;
            }
        } else {
            TLMethod_channels_updateEmojiStatus tLMethod_channels_updateEmojiStatus2 = new TLMethod_channels_updateEmojiStatus();
            long j2 = -j;
            tLMethod_channels_updateEmojiStatus2.channel = j1(j2);
            tLMethod_channels_updateEmojiStatus2.emoji_status = emojiStatus;
            TLRPC.Chat O0 = O0(Long.valueOf(j2));
            tLMethod_channels_updateEmojiStatus = tLMethod_channels_updateEmojiStatus2;
            if (O0 != null) {
                O0.flags |= 512;
                O0.emoji_status = emojiStatus2;
                g4(O0, true);
                tLMethod_channels_updateEmojiStatus = tLMethod_channels_updateEmojiStatus2;
            }
        }
        getMessagesController().D5(j, emojiStatus2);
        getNotificationCenter().k(2, 524288);
        getConnectionsManager().sendRequest(tLMethod_channels_updateEmojiStatus, new am1(this, z, t18Var, (byte) 9));
    }

    public final void B() {
        if (!this.m0 && S1().h.isEmpty()) {
            z4(1);
        } else {
            boolean[] zArr = {false};
            r0(1, zArr);
            if (zArr[0]) {
                n5(null);
                getNotificationCenter().k(v28.r, new Object[0]);
            }
        }
        getNotificationCenter().k(2, 0);
    }

    public final void B0() {
        qs7 messagesStorage = getMessagesStorage();
        messagesStorage.I();
        int i = messagesStorage.w;
        qs7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.I();
        int i2 = messagesStorage2.r;
        qs7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.I();
        int i3 = messagesStorage3.n;
        qs7 messagesStorage4 = getMessagesStorage();
        messagesStorage4.I();
        G4(true, i, i2, i3, messagesStorage4.s);
        t48 notificationsController = getNotificationsController();
        notificationsController.getClass();
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        t48.o0.b(new h48(notificationsController, (byte) 7));
    }

    public final Long B1() {
        if (this.U3 == null && !this.l5) {
            this.l5 = true;
            getConnectionsManager().sendRequest(new TLMethod_messages_getPaidReactionPrivacy(), null);
        }
        return this.U3;
    }

    public final boolean B2() {
        ht htVar = this.r4;
        if (htVar.m3.f() != 0 && htVar.n3.f() != 0) {
            return true;
        }
        return false;
    }

    public final void B3(long j, long j2) {
        if (!im3.B(j) && j != getUserConfig().e()) {
            qs7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ir7(messagesStorage, j2, j, 0, (byte) 1));
            TLMethod_messages_readMentions tLMethod_messages_readMentions = new TLMethod_messages_readMentions();
            tLMethod_messages_readMentions.peer = n1(j);
            if (j2 != 0) {
                tLMethod_messages_readMentions.top_msg_id = (int) j2;
                tLMethod_messages_readMentions.flags |= 1;
            }
            getConnectionsManager().sendRequest(tLMethod_messages_readMentions, null);
        }
    }

    public final void B4(long j, String str) {
        if (!TextUtils.isEmpty(str)) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i == 0) {
                TLRPC.TL_pendingSuggestion tL_pendingSuggestion = this.C3;
                int i2 = v28.u1;
                if (tL_pendingSuggestion != null && TextUtils.equals(str, tL_pendingSuggestion.suggestion)) {
                    this.C3 = null;
                    getNotificationCenter().k(i2, new Object[0]);
                } else if (!this.A3.remove(str) && this.B3.contains(str)) {
                    return;
                } else {
                    this.B3.add(str);
                    SharedPreferences.Editor edit = this.d4.edit();
                    edit.putStringSet("pendingSuggestions", this.A3);
                    edit.putStringSet("dismissedSuggestions", this.B3);
                    edit.commit();
                    getNotificationCenter().k(i2, new Object[0]);
                }
            }
            TLMethod_help_dismissSuggestion tLMethod_help_dismissSuggestion = new TLMethod_help_dismissSuggestion();
            tLMethod_help_dismissSuggestion.suggestion = str;
            if (i == 0) {
                tLMethod_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                tLMethod_help_dismissSuggestion.peer = n1(j);
            }
            getConnectionsManager().sendRequest(tLMethod_help_dismissSuggestion, new jj2((byte) 0));
        }
    }

    public final void B5(TLRPC.EmojiStatus emojiStatus, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        A5(0L, emojiStatus, tL_starGiftUnique, null);
    }

    public final boolean C(Bundle bundle, e eVar, qh7 qh7Var, bt1 bt1Var) {
        TLRPC.User user;
        TLRPC.Chat chat;
        String I1;
        ef efVar;
        TLMethod_messages_getMessages tLMethod_messages_getMessages;
        if (eVar != null) {
            long j = bundle.getLong("user_id", 0L);
            long j2 = bundle.getLong("chat_id", 0L);
            int i = bundle.getInt("message_id", 0);
            if (j != 0) {
                user = b2(Long.valueOf(j));
                chat = null;
            } else if (j2 != 0) {
                chat = O0(Long.valueOf(j2));
                user = null;
            } else {
                user = null;
                chat = null;
            }
            if (user != null || chat != null) {
                if (chat != null) {
                    I1 = I1(chat.restriction_reason);
                } else {
                    I1 = I1(user.restriction_reason);
                }
                if (I1 != null) {
                    l5(I1, eVar);
                    return false;
                } else if (i != 0 && qh7Var != null && chat != null && chat.access_hash == 0) {
                    long E0 = qh7.E0(qh7Var.k);
                    if (!im3.B(E0)) {
                        if (bt1Var != null) {
                            bt1Var.d();
                            efVar = null;
                        } else {
                            efVar = new ef(3, null, eVar.getParentActivity());
                        }
                        int i2 = (E0 > 0L ? 1 : (E0 == 0L ? 0 : -1));
                        if (i2 < 0) {
                            chat = O0(Long.valueOf(-E0));
                        }
                        if (i2 <= 0 && fh2.T(chat)) {
                            TLRPC.Chat O0 = O0(Long.valueOf(-E0));
                            TLMethod_channels_getMessages tLMethod_channels_getMessages = new TLMethod_channels_getMessages();
                            tLMethod_channels_getMessages.channel = k1(O0);
                            tLMethod_channels_getMessages.id.add(l1(qh7Var.i1()));
                            tLMethod_messages_getMessages = tLMethod_channels_getMessages;
                        } else {
                            TLMethod_messages_getMessages tLMethod_messages_getMessages2 = new TLMethod_messages_getMessages();
                            tLMethod_messages_getMessages2.id.add(l1(qh7Var.i1()));
                            tLMethod_messages_getMessages = tLMethod_messages_getMessages2;
                        }
                        int sendRequest = getConnectionsManager().sendRequest(tLMethod_messages_getMessages, new gq0(this, (Object) efVar, (Object) bt1Var, (Object) eVar, (Object) bundle, (byte) 10));
                        if (efVar != null) {
                            efVar.setOnCancelListener(new ah(this, sendRequest, eVar, (byte) 2));
                            eVar.setVisibleDialog(efVar);
                            efVar.show();
                            return false;
                        }
                        bt1Var.b = new tf5(this, sendRequest, eVar, (byte) 14);
                        bt1Var.d();
                        return false;
                    }
                    return true;
                } else if (i != 0 && qh7Var != null && bt1Var != null) {
                    bt1Var.d();
                    bt1Var.b = s0(-j2, i, new z63(bt1Var, eVar, bundle, (byte) 27));
                    return false;
                } else {
                    return true;
                }
            }
            return true;
        }
        return true;
    }

    public final void C0(long j, boolean z) {
        TLRPC.Chat O0 = O0(Long.valueOf(j));
        if (O0 != null && fh2.S(this.currentAccount, j)) {
            if ((!fh2.r0(O0) || z) && !O0.creator && !fh2.p0(O0)) {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.flags = 256;
                int i = getUserConfig().i();
                tL_messageService.id = i;
                tL_messageService.local_id = i;
                if ((O0 instanceof TLRPC.TL_channel) && !z) {
                    tL_messageService.date = O0.date;
                } else {
                    tL_messageService.date = getConnectionsManager().getCurrentTime();
                }
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_messageService.from_id = tL_peerUser;
                tL_peerUser.user_id = getUserConfig().e();
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                tL_messageService.peer_id = tL_peerChannel;
                tL_peerChannel.channel_id = j;
                tL_messageService.dialog_id = -j;
                tL_messageService.post = true;
                TLRPC.TL_messageActionChatAddUser tL_messageActionChatAddUser = new TLRPC.TL_messageActionChatAddUser();
                tL_messageService.action = tL_messageActionChatAddUser;
                tL_messageActionChatAddUser.users.add(Long.valueOf(getUserConfig().e()));
                getUserConfig().u(false);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(tL_messageService);
                arrayList.add(new qh7(this.currentAccount, tL_messageService, true, false));
                getMessagesStorage().n1(arrayList2, true, true, false, 0, false, 0, 0L);
                cn.g3(new tk7(this, j, arrayList, (byte) 3));
            }
        }
    }

    public final TLRPC.Peer C1(long j) {
        if (j < 0) {
            long j2 = -j;
            if (fh2.T(O0(Long.valueOf(j2)))) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                tL_peerChannel.channel_id = j2;
                return tL_peerChannel;
            }
            TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
            tL_peerChat.chat_id = j2;
            return tL_peerChat;
        }
        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
        tL_peerUser.user_id = j;
        return tL_peerUser;
    }

    public final boolean C2(long j) {
        ArrayList arrayList = this.N0;
        if (!arrayList.isEmpty() && arrayList.contains(Long.valueOf(j))) {
            return true;
        }
        return false;
    }

    public final void C3(long j, int i, long j2) {
        TLRPC.EncryptedChat c1;
        if (j2 != 0 && j != 0) {
            if ((i > 0 || i == Integer.MIN_VALUE) && im3.B(j) && (c1 = c1(Integer.valueOf((int) (j & 4294967295L)))) != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(j2));
                getSecretChatHelper().u(c1, arrayList, null);
                if (i > 0) {
                    int currentTime = getConnectionsManager().getCurrentTime();
                    qs7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new pq7(messagesStorage, c1.id, arrayList, 0, currentTime, currentTime));
                }
            }
        }
    }

    public final void C4(pl9 pl9Var, String str) {
        int i;
        pl9 pl9Var2;
        boolean z;
        boolean z2;
        long j;
        int i2;
        long j2;
        String str2;
        int i3;
        int i4;
        int i5;
        int i6;
        jv6 jv6Var = this.Y4;
        if (jv6Var != null) {
            long j3 = 0;
            TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) jv6Var.f(0L);
            if (tL_messages_savedReactionsTags == null) {
                jv6 jv6Var2 = this.Y4;
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                jv6Var2.k(0L, tL_messages_savedReactionsTags2);
                tL_messages_savedReactionsTags = tL_messages_savedReactionsTags2;
            }
            int i7 = 0;
            int i8 = 0;
            while (true) {
                i = 1;
                if (i8 < tL_messages_savedReactionsTags.tags.size()) {
                    TLRPC.TL_savedReactionTag tL_savedReactionTag = tL_messages_savedReactionsTags.tags.get(i8);
                    pl9Var2 = pl9Var;
                    if (pl9Var2.f(tL_savedReactionTag.reaction)) {
                        boolean isEmpty = TextUtils.isEmpty(str);
                        String str3 = tL_savedReactionTag.title;
                        if (isEmpty) {
                            if (str3 != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            tL_savedReactionTag.flags &= -2;
                            tL_savedReactionTag.title = null;
                        } else {
                            z = !TextUtils.equals(str3, str);
                            tL_savedReactionTag.flags |= 1;
                            tL_savedReactionTag.title = str;
                        }
                        z2 = true;
                    } else {
                        i8++;
                    }
                } else {
                    pl9Var2 = pl9Var;
                    z = false;
                    z2 = false;
                    break;
                }
            }
            if (!z2) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag2 = new TLRPC.TL_savedReactionTag();
                tL_savedReactionTag2.reaction = pl9Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    tL_savedReactionTag2.title = str;
                }
                tL_savedReactionTag2.count = 1;
                tL_messages_savedReactionsTags.tags.add(tL_savedReactionTag2);
                z = true;
            }
            if (z) {
                TLMethod_messages_updateSavedReactionTag tLMethod_messages_updateSavedReactionTag = new TLMethod_messages_updateSavedReactionTag();
                tLMethod_messages_updateSavedReactionTag.reaction = pl9Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    tLMethod_messages_updateSavedReactionTag.title = str;
                }
                getConnectionsManager().sendRequest(tLMethod_messages_updateSavedReactionTag, null);
                Collections.sort(tL_messages_savedReactionsTags.tags, new gm6(this, (byte) 20));
                long j4 = 0;
                int i9 = 0;
                while (i9 < tL_messages_savedReactionsTags.tags.size()) {
                    TLRPC.TL_savedReactionTag tL_savedReactionTag3 = tL_messages_savedReactionsTags.tags.get(i9);
                    if (tL_savedReactionTag3.count <= 0) {
                        j = j3;
                    } else {
                        TLRPC.Reaction reaction = tL_savedReactionTag3.reaction;
                        int i10 = -1;
                        j = j3;
                        int i11 = 16;
                        if (reaction instanceof TLRPC.TL_reactionEmoji) {
                            String substring = Utilities.a(((TLRPC.TL_reactionEmoji) reaction).emoticon).substring(i7, 16);
                            int length = substring.length();
                            if (length != 0) {
                                if (substring.charAt(i7) == '+' && length > i) {
                                    i5 = i;
                                } else {
                                    i5 = i7;
                                }
                                long j5 = j4;
                                long j6 = j;
                                while (i5 < length) {
                                    int digit = Character.digit(substring.charAt(i5), 16);
                                    if (digit != i10) {
                                        if (j6 >= j && j6 <= 1152921504606846975L && (i6 != 0 || digit <= 15)) {
                                            j6 = (j6 << 4) + digit;
                                            i5++;
                                            i = i;
                                            substring = substring;
                                            i10 = -1;
                                        } else {
                                            throw new NumberFormatException("Too large for unsigned long: ".concat(substring.toString()));
                                        }
                                    } else {
                                        throw new NumberFormatException(substring.toString());
                                    }
                                }
                                i2 = i;
                                j2 = i57.s(j5, j6);
                            } else {
                                throw new NumberFormatException("empty string");
                            }
                        } else {
                            long j7 = j4;
                            i2 = i;
                            if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                                j2 = i57.s(j7, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                            } else {
                                j2 = j7;
                            }
                        }
                        if ((tL_savedReactionTag3.flags & i2) != 0 && (str2 = tL_savedReactionTag3.title) != null) {
                            String substring2 = Utilities.a(str2).substring(0, 16);
                            int length2 = substring2.length();
                            if (length2 != 0) {
                                if (substring2.charAt(0) == '+' && length2 > i2) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                long j8 = j;
                                while (i3 < length2) {
                                    int digit2 = Character.digit(substring2.charAt(i3), i11);
                                    if (digit2 != -1) {
                                        if (j8 >= j && j8 <= 1152921504606846975L && (i4 != 0 || digit2 <= 15)) {
                                            j8 = (j8 << 4) + digit2;
                                            i3++;
                                            substring2 = substring2;
                                            i11 = 16;
                                        } else {
                                            throw new NumberFormatException("Too large for unsigned long: ".concat(substring2.toString()));
                                        }
                                    } else {
                                        throw new NumberFormatException(substring2.toString());
                                    }
                                }
                                j2 = i57.s(j2, j8);
                            } else {
                                throw new NumberFormatException("empty string");
                            }
                        }
                        j4 = i57.s(j2, tL_savedReactionTag3.count);
                    }
                    i9++;
                    j3 = j;
                    i7 = 0;
                    i = 1;
                }
                tL_messages_savedReactionsTags.hash = j4;
                N4(j3, tL_messages_savedReactionsTags);
                getNotificationCenter().k(v28.n3, Long.valueOf(j3));
            }
        }
    }

    public final void C5() {
        int intValue;
        long longValue;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        ConcurrentHashMap concurrentHashMap = this.l4;
        Iterator it = concurrentHashMap.keySet().iterator();
        Long l = null;
        while (it.hasNext()) {
            if (((Integer) concurrentHashMap.get(it.next())).intValue() > currentTimeMillis) {
                if (l == null) {
                    longValue = Long.MAX_VALUE;
                } else {
                    longValue = l.longValue();
                }
                l = Long.valueOf(Math.min(longValue, intValue - currentTimeMillis));
            } else {
                it.remove();
            }
        }
        if (l != null) {
            long longValue2 = l.longValue() + 2;
            long j = currentTimeMillis;
            if (j + longValue2 != this.j4 + this.i4) {
                cn.r(this.k4);
                this.j4 = j;
                this.i4 = longValue2;
                ml7 ml7Var = new ml7(this, (byte) 10);
                this.k4 = ml7Var;
                cn.h3(ml7Var, longValue2 * 1000);
                return;
            }
            return;
        }
        ml7 ml7Var2 = this.k4;
        if (ml7Var2 != null) {
            this.j4 = -1L;
            this.i4 = -1L;
            cn.r(ml7Var2);
        }
    }

    public final void D(long j, String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1809401834:
                if (str.equals("USER_BANNED_IN_CHANNEL")) {
                    c = 0;
                    break;
                }
                break;
            case -795226617:
                if (str.equals("CHANNEL_PRIVATE")) {
                    c = 1;
                    break;
                }
                break;
            case -471086771:
                if (str.equals("CHANNEL_PUBLIC_GROUP_NA")) {
                    c = 2;
                    break;
                }
                break;
        }
        int i = v28.W;
        switch (c) {
            case 0:
                getNotificationCenter().k(i, Long.valueOf(j), 2);
                return;
            case 1:
                getNotificationCenter().k(i, Long.valueOf(j), 0);
                return;
            case 2:
                getNotificationCenter().k(i, Long.valueOf(j), 1);
                return;
            default:
                return;
        }
    }

    public final String D0(long j, long j2) {
        TLRPC.ChannelParticipant channelParticipant;
        TLRPC.ChannelParticipant channelParticipant2;
        if (j == j2) {
            return "";
        }
        jv6 jv6Var = (jv6) this.v1.f(j);
        if (jv6Var != null && (channelParticipant2 = (TLRPC.ChannelParticipant) jv6Var.f(j2)) != null) {
            String str = channelParticipant2.rank;
            if (str != null) {
                return str;
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) {
                return uo6.M0(2131752130, null);
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) {
                return uo6.M0(2131752131, null);
            }
        }
        TLRPC.ChatFull P0 = P0(j);
        if (P0 != null && P0.participants != null) {
            int i = 0;
            while (true) {
                if (i >= P0.participants.participants.size()) {
                    break;
                }
                TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(i);
                if (chatParticipant.user_id == j2) {
                    String str2 = chatParticipant.rank;
                    if (str2 != null) {
                        return str2;
                    }
                    if ((chatParticipant instanceof TLRPC.TL_chatChannelParticipant) && (channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant) != null) {
                        return channelParticipant.rank;
                    }
                    if (chatParticipant instanceof TLRPC.TL_chatParticipantCreator) {
                        return uo6.M0(2131752130, null);
                    }
                    if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                        return uo6.M0(2131752131, null);
                    }
                } else {
                    i++;
                }
            }
        }
        return null;
    }

    public final String D1(long j) {
        return E1(j, false);
    }

    public final boolean D2(TLRPC.Chat chat, TLRPC.User user) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        if (chat != null && user != null) {
            if (lvc.D(user)) {
                return !fh2.r0(chat);
            }
            TLRPC.ChatFull P0 = P0(chat.id);
            if (P0 != null && (chatParticipants = P0.participants) != null && (arrayList = chatParticipants.participants) != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = arrayList.get(i);
                    if (chatParticipant != null && chatParticipant.user_id == user.id) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void D3(long r13, int r15, org.telegram.tgnet.TLRPC.InputChannel r16, int r17, long r18, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq7.D3(long, int, org.telegram.tgnet.TLRPC$InputChannel, int, long, boolean):void");
    }

    public final void D4(int i, long j, ArrayList arrayList) {
        NativeByteBuffer nativeByteBuffer;
        int objectSize;
        TLMethod_messages_reorderPinnedDialogs tLMethod_messages_reorderPinnedDialogs = new TLMethod_messages_reorderPinnedDialogs();
        tLMethod_messages_reorderPinnedDialogs.folder_id = i;
        tLMethod_messages_reorderPinnedDialogs.force = true;
        if (j == 0) {
            ArrayList Y0 = Y0(i);
            if (Y0.isEmpty()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int size = Y0.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) Y0.get(i3);
                if (!(dialog instanceof TLRPC.TL_dialogFolder)) {
                    boolean z = dialog.pinned;
                    long j2 = dialog.id;
                    if (!z) {
                        if (j2 != this.x2) {
                            break;
                        }
                    } else {
                        arrayList2.add(Long.valueOf(j2));
                        arrayList3.add(Integer.valueOf(dialog.pinnedNum));
                        if (!im3.B(dialog.id)) {
                            TLRPC.InputPeer n1 = n1(dialog.id);
                            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-dialog.id));
                            if (fh2.Y(O0)) {
                                TLRPC.TL_inputDialogPeerCommunity tL_inputDialogPeerCommunity = new TLRPC.TL_inputDialogPeerCommunity();
                                tL_inputDialogPeerCommunity.community = getMessagesController().j1(O0.id);
                                tLMethod_messages_reorderPinnedDialogs.order.add(tL_inputDialogPeerCommunity);
                                objectSize = tL_inputDialogPeerCommunity.getObjectSize();
                            } else {
                                TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                                tL_inputDialogPeer.peer = n1;
                                tLMethod_messages_reorderPinnedDialogs.order.add(tL_inputDialogPeer);
                                objectSize = tL_inputDialogPeer.getObjectSize();
                            }
                            i2 += objectSize;
                        }
                    }
                }
            }
            qs7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new zq7(messagesStorage, arrayList2, arrayList3, (byte) 1));
            NativeByteBuffer nativeByteBuffer2 = null;
            try {
                nativeByteBuffer = new NativeByteBuffer(i2 + 12);
            } catch (Exception e) {
                e = e;
            }
            try {
                nativeByteBuffer.writeInt32(16);
                nativeByteBuffer.writeInt32(i);
                nativeByteBuffer.writeInt32(tLMethod_messages_reorderPinnedDialogs.order.size());
                int size2 = tLMethod_messages_reorderPinnedDialogs.order.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    tLMethod_messages_reorderPinnedDialogs.order.get(i4).serializeToStream(nativeByteBuffer);
                }
            } catch (Exception e2) {
                e = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                rk4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j = getMessagesStorage().A(nativeByteBuffer);
                getConnectionsManager().sendRequest(tLMethod_messages_reorderPinnedDialogs, new hk7(this, j, (byte) 7));
            }
            j = getMessagesStorage().A(nativeByteBuffer);
        } else {
            tLMethod_messages_reorderPinnedDialogs.order = arrayList;
        }
        getConnectionsManager().sendRequest(tLMethod_messages_reorderPinnedDialogs, new hk7(this, j, (byte) 7));
    }

    public final void D5(long j, TLRPC.EmojiStatus emojiStatus) {
        int g = im3.g(emojiStatus);
        ConcurrentHashMap concurrentHashMap = this.l4;
        if (g != 0) {
            concurrentHashMap.put(Long.valueOf(j), Integer.valueOf(g));
        } else if (!concurrentHashMap.containsKey(Long.valueOf(j))) {
            return;
        } else {
            concurrentHashMap.remove(Long.valueOf(j));
        }
        C5();
    }

    public final void E(long j, boolean z) {
        TLRPC.Chat O0 = O0(Long.valueOf(j));
        if (fh2.T(O0) && !O0.creator) {
            jv6 jv6Var = this.W0;
            if (jv6Var.h(j) < 0) {
                if (fh2.p0(O0)) {
                    z = false;
                }
                boolean z2 = z;
                jv6Var.k(j, Boolean.TRUE);
                TLMethod_channels_getParticipant tLMethod_channels_getParticipant = new TLMethod_channels_getParticipant();
                tLMethod_channels_getParticipant.channel = j1(j);
                tLMethod_channels_getParticipant.participant = n1(getUserConfig().e());
                getConnectionsManager().sendRequest(tLMethod_channels_getParticipant, new gl7((byte) 0, j, this, O0, z2));
            }
        }
    }

    public final qc E0() {
        qc qcVar = this.q4;
        if (qcVar == null) {
            qc qcVar2 = new qc(this.currentAccount);
            this.q4 = qcVar2;
            return qcVar2;
        }
        return qcVar;
    }

    public final String E1(long j, boolean z) {
        String str;
        if (j >= 0) {
            TLRPC.User b2 = b2(Long.valueOf(j));
            if (z) {
                return cn.G2(cn.E2(lvc.k(b2, true)));
            }
            return cn.G2(cn.E2(lvc.r(b2)));
        }
        TLRPC.Chat O0 = O0(Long.valueOf(-j));
        if (O0 == null) {
            str = "";
        } else {
            str = O0.title;
        }
        return cn.G2(cn.E2(str));
    }

    public final boolean E2(TLRPC.Dialog dialog, long j) {
        long j2;
        HashMap hashMap = this.v4;
        if (!hashMap.isEmpty()) {
            if (!hashMap.containsKey(Long.valueOf(dialog.id)) && !hashMap.containsKey(Long.valueOf(j))) {
                if (dialog instanceof TLRPC.TL_dialogCommunity) {
                    for (Long l : hashMap.keySet()) {
                        if (l.longValue() > 0) {
                            TLRPC.User b2 = b2(l);
                            if (b2 != null) {
                                j2 = b2.linked_community_id;
                            }
                            j2 = 0;
                        } else {
                            TLRPC.Chat O0 = O0(Long.valueOf(-l.longValue()));
                            if (O0 != null) {
                                j2 = O0.linked_community_id;
                            }
                            j2 = 0;
                        }
                        if (j2 != 0 && (-j2) == dialog.id) {
                            return true;
                        }
                    }
                    return false;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void E3(qh7 qh7Var) {
        if (qh7Var.r1) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (qh7Var.k.mentioned) {
            qs7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ir7(messagesStorage, qh7Var.i1(), -qh7Var.k.peer_id.channel_id, qh7.E0(qh7Var.k), (byte) 0));
        }
        arrayList.add(Integer.valueOf(qh7Var.i1()));
        long E0 = qh7.E0(qh7Var.k);
        getMessagesStorage().V0(0, 0, E0, arrayList);
        getNotificationCenter().k(v28.E0, Long.valueOf(E0), arrayList);
        int i1 = qh7Var.i1();
        TLRPC.Message message = qh7Var.k;
        if (i1 < 0) {
            C3(qh7.E0(message), Integer.MIN_VALUE, qh7Var.k.random_id);
        } else if (message.peer_id.channel_id != 0) {
            TLMethod_channels_readMessageContents tLMethod_channels_readMessageContents = new TLMethod_channels_readMessageContents();
            tLMethod_channels_readMessageContents.channel = j1(qh7Var.k.peer_id.channel_id);
            tLMethod_channels_readMessageContents.id.add(Integer.valueOf(qh7Var.i1()));
            getConnectionsManager().sendRequest(tLMethod_channels_readMessageContents, new jj2((byte) 0));
        } else {
            TLMethod_messages_readMessageContents tLMethod_messages_readMessageContents = new TLMethod_messages_readMessageContents();
            tLMethod_messages_readMessageContents.id.add(Integer.valueOf(qh7Var.i1()));
            getConnectionsManager().sendRequest(tLMethod_messages_readMessageContents, new kk7(this, (byte) 1));
        }
    }

    public final void E4(int i, long j, boolean z) {
        sfb sfbVar = new sfb(j, i);
        HashSet hashSet = this.m5;
        if (hashSet.contains(sfbVar)) {
            return;
        }
        hashSet.add(sfbVar);
        this.n5.add(new Pair(sfbVar, new AtomicBoolean(z)));
        ml7 ml7Var = this.o5;
        cn.r(ml7Var);
        cn.g3(ml7Var);
    }

    public final void E5(ip7 ip7Var) {
        ip7 ip7Var2;
        TLRPC.EncryptedChat c1;
        TLRPC.Chat O0;
        ArrayList arrayList = this.y;
        if (ip7Var != null) {
            ArrayList arrayList2 = ip7Var.k;
            ArrayList arrayList3 = ip7Var.l;
            arrayList2.clear();
            arrayList3.clear();
            this.x4 = ip7Var;
            try {
                Collections.sort(arrayList, this.y4);
            } catch (Exception e) {
                rk4.g(e, true);
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
                boolean z = dialog instanceof TLRPC.TL_dialogCommunity;
                if ((dialog instanceof TLRPC.TL_dialog) || z) {
                    long j = dialog.id;
                    if (!z || (O0 = O0(Long.valueOf(-j))) == null || O0.collapsed_in_dialogs) {
                        if (im3.B(j) && (c1 = c1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = c1.user_id;
                        }
                        long j2 = j;
                        ip7Var2 = ip7Var;
                        if (ip7Var2.b(getAccountInstance(), j2, dialog, false)) {
                            if (x(dialog)) {
                                arrayList3.add(dialog);
                            }
                            arrayList2.add(dialog);
                        }
                        i++;
                        ip7Var = ip7Var2;
                    }
                }
                ip7Var2 = ip7Var;
                i++;
                ip7Var = ip7Var2;
            }
            I3(ip7Var, arrayList2);
            try {
                Collections.sort(arrayList, this.z4);
            } catch (Exception unused) {
            }
        }
    }

    public final void F(int i, boolean z) {
        if (i >= 0) {
            SparseArray sparseArray = this.i0;
            ep7 ep7Var = (ep7) sparseArray.get(i);
            if (ep7Var != 0) {
                if (!ep7Var.a) {
                    if (System.currentTimeMillis() - ep7Var.b <= this.r4.H1.f() * 1000 && !z) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (ep7Var == 0) {
                ep7Var = new Object();
                ep7Var.a = true;
                sparseArray.put(i, ep7Var);
            }
            ep7Var.a = false;
            TLMethod_chatlists_getChatlistUpdates tLMethod_chatlists_getChatlistUpdates = new TLMethod_chatlists_getChatlistUpdates();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tLMethod_chatlists_getChatlistUpdates.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = i;
            getConnectionsManager().sendRequest(tLMethod_chatlists_getChatlistUpdates, new no7(this, i, ep7Var, (byte) 10));
        }
    }

    public final int F0() {
        int i = 0;
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.w;
            if (i < sparseArray.size()) {
                List list = (List) sparseArray.get(sparseArray.keyAt(i));
                if (list != null) {
                    i2 = list.size() + i2;
                }
                i++;
            } else {
                return i2;
            }
        }
    }

    public final TLRPC.PeerSettings F1(long j) {
        TLRPC.PeerSettings peerSettings;
        TLRPC.UserFull c2 = c2(j);
        if (c2 != null && (peerSettings = c2.settings) != null) {
            return peerSettings;
        }
        return (TLRPC.PeerSettings) this.l1.f(j);
    }

    public final boolean F2(long j) {
        TLRPC.Chat O0 = O0(Long.valueOf(-j));
        if (O0 != null && O0.monoforum) {
            return true;
        }
        return false;
    }

    public final void F3(long j, long j2) {
        long j3;
        ArrayList m;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        gic gicVar = this.m4;
        if (i == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) this.W.f(j);
            if (dialog != null) {
                dialog.unread_poll_votes_count = 0;
            }
            if ((z2(j) || G2(j)) && (m = gicVar.m((j3 = -j))) != null) {
                for (int i2 = 0; i2 < m.size(); i2++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i2);
                    if (tL_forumTopic != null) {
                        tL_forumTopic.unread_poll_votes_count = 0;
                    }
                }
                gicVar.z(j3, true);
            }
        } else {
            long j4 = -j;
            TLRPC.TL_forumTopic g = gicVar.g(j4, j2);
            if (g != null && g.unread_poll_votes_count > 0) {
                g.unread_poll_votes_count = 0;
                gicVar.z(j4, true);
            }
        }
        getMessagesStorage().n2(0, j, j2, false);
        TLMethod_messages_readPollVotes tLMethod_messages_readPollVotes = new TLMethod_messages_readPollVotes();
        tLMethod_messages_readPollVotes.peer = n1(j);
        if (i != 0 && !F2(j)) {
            tLMethod_messages_readPollVotes.top_msg_id = (int) j2;
            tLMethod_messages_readPollVotes.flags |= 1;
        }
        getConnectionsManager().sendRequest(tLMethod_messages_readPollVotes, new jj2((byte) 0));
        v28.f(this.currentAccount).k(2, 1048576);
    }

    public final void F4(long j, TLRPC.User user, TLRPC.Chat chat, TLRPC.EncryptedChat encryptedChat, boolean z) {
        if (user != null || chat != null || encryptedChat != null) {
            SharedPreferences.Editor edit = this.c4.edit();
            edit.putInt("dialog_bar_vis3" + j, 3);
            edit.commit();
            if (im3.B(j)) {
                if (encryptedChat != null && encryptedChat.access_hash != 0) {
                    TLMethod_messages_reportEncryptedSpam tLMethod_messages_reportEncryptedSpam = new TLMethod_messages_reportEncryptedSpam();
                    TLRPC.TL_inputEncryptedChat tL_inputEncryptedChat = new TLRPC.TL_inputEncryptedChat();
                    tLMethod_messages_reportEncryptedSpam.peer = tL_inputEncryptedChat;
                    tL_inputEncryptedChat.chat_id = encryptedChat.id;
                    tL_inputEncryptedChat.access_hash = encryptedChat.access_hash;
                    getConnectionsManager().sendRequest(tLMethod_messages_reportEncryptedSpam, new jj2((byte) 0), 2);
                }
            } else if (z) {
                TLMethod_account_reportPeer tLMethod_account_reportPeer = new TLMethod_account_reportPeer();
                if (chat != null) {
                    tLMethod_account_reportPeer.peer = n1(-chat.id);
                } else if (user != null) {
                    tLMethod_account_reportPeer.peer = n1(user.id);
                }
                tLMethod_account_reportPeer.message = "";
                tLMethod_account_reportPeer.reason = new TLRPC.TL_inputReportReasonGeoIrrelevant();
                getConnectionsManager().sendRequest(tLMethod_account_reportPeer, new jj2((byte) 0), 2);
            } else {
                TLMethod_messages_reportSpam tLMethod_messages_reportSpam = new TLMethod_messages_reportSpam();
                if (chat != null) {
                    tLMethod_messages_reportSpam.peer = n1(-chat.id);
                } else if (user != null) {
                    tLMethod_messages_reportSpam.peer = n1(user.id);
                }
                getConnectionsManager().sendRequest(tLMethod_messages_reportSpam, new jj2((byte) 0), 2);
            }
        }
    }

    public final boolean F5(int r30, long r31, java.util.ArrayList r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq7.F5(int, long, java.util.ArrayList):boolean");
    }

    public final boolean G(boolean z) {
        jv6 jv6Var;
        int i;
        int currentTime = getConnectionsManager().getCurrentTime();
        if ((this.T1 == null && this.U1 == null) || (!z && ((i = this.S1) == 0 || i > currentTime))) {
            return false;
        }
        this.S1 = 0;
        if (this.V1 != null && !z) {
            Utilities.d.a(this.V1);
        }
        jv6 jv6Var2 = null;
        this.V1 = null;
        jv6 jv6Var3 = this.T1;
        if (jv6Var3 != null) {
            jv6Var = jv6Var3.clone();
        } else {
            jv6Var = null;
        }
        jv6 jv6Var4 = this.U1;
        if (jv6Var4 != null) {
            jv6Var2 = jv6Var4.clone();
        }
        cn.g3(new wo7(this, jv6Var, jv6Var2, (byte) 0));
        return true;
    }

    public final TLRPC.messages_AvailableEffects G0() {
        if (!this.e5) {
            this.e5 = true;
            this.g5.c(this.currentAccount, 0, new so7(this, (byte) 0));
        }
        return this.f5;
    }

    public final CharSequence G1(long j, long j2, boolean z) {
        jv6 jv6Var;
        TLRPC.User b2;
        TLRPC.UserStatus userStatus;
        if ((z && im3.D(j) && (b2 = b2(Long.valueOf(j))) != null && (userStatus = b2.status) != null && userStatus.expires < 0) || (jv6Var = (jv6) this.c0.f(j)) == null) {
            return null;
        }
        return (CharSequence) jv6Var.f(j2);
    }

    public final boolean G2(long j) {
        TLRPC.Chat O0 = O0(Long.valueOf(-j));
        if (fh2.p0(O0) && fh2.A(this.currentAccount, O0, 24)) {
            return true;
        }
        return false;
    }

    public final void G3(long j, long j2) {
        long j3;
        ArrayList m;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        gic gicVar = this.m4;
        if (i == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) this.W.f(j);
            if (dialog != null) {
                dialog.unread_reactions_count = 0;
            }
            if ((z2(j) || G2(j)) && (m = gicVar.m((j3 = -j))) != null) {
                for (int i2 = 0; i2 < m.size(); i2++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i2);
                    if (tL_forumTopic != null) {
                        tL_forumTopic.unread_reactions_count = 0;
                    }
                }
                gicVar.z(j3, true);
            }
        } else {
            long j4 = -j;
            TLRPC.TL_forumTopic g = gicVar.g(j4, j2);
            if (g != null && g.unread_reactions_count > 0) {
                g.unread_reactions_count = 0;
                gicVar.z(j4, true);
            }
        }
        getMessagesStorage().o2(0, j, j2, false);
        TLMethod_messages_readReactions tLMethod_messages_readReactions = new TLMethod_messages_readReactions();
        tLMethod_messages_readReactions.peer = n1(j);
        if (i != 0) {
            if (F2(j)) {
                tLMethod_messages_readReactions.saved_peer_id = n1(j2);
                tLMethod_messages_readReactions.flags |= 2;
            } else {
                tLMethod_messages_readReactions.top_msg_id = (int) j2;
                tLMethod_messages_readReactions.flags |= 1;
            }
        }
        getConnectionsManager().sendRequest(tLMethod_messages_readReactions, new jj2((byte) 0));
        v28.f(this.currentAccount).k(2, 1048576);
    }

    public final void G4(boolean r23, final int r24, final int r25, final int r26, final int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq7.G4(boolean, int, int, int, int):void");
    }

    public final void G5(boolean z) {
        if (this.L0.isEmpty()) {
            return;
        }
        if (!z) {
            if (!((ip7) this.L0.get(0)).d()) {
                int i = 1;
                while (true) {
                    if (i >= this.L0.size()) {
                        break;
                    } else if (((ip7) this.L0.get(i)).d()) {
                        this.L0.add(0, (ip7) this.L0.remove(i));
                        break;
                    } else {
                        i++;
                    }
                }
            }
            v3();
        } else {
            for (int i2 = 0; i2 < this.L0.size(); i2++) {
                ((ip7) this.L0.get(i2)).p = false;
            }
        }
        getMessagesStorage().C1();
        getNotificationCenter().k(v28.P2, new Object[0]);
        S1().x.b();
    }

    public final void H(int i) {
        if (i == 0) {
            return;
        }
        qs7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new jq7(messagesStorage, i, (byte) 0));
    }

    public final void H0(boolean z) {
        int size;
        int i;
        if (getUserConfig().o() && !this.B0) {
            this.B0 = true;
            TLMethod_contacts_getBlocked tLMethod_contacts_getBlocked = new TLMethod_contacts_getBlocked();
            if (z) {
                size = 0;
            } else {
                size = this.C0.size();
            }
            tLMethod_contacts_getBlocked.offset = size;
            if (z) {
                i = 20;
            } else {
                i = 100;
            }
            tLMethod_contacts_getBlocked.limit = i;
            getConnectionsManager().sendRequest(tLMethod_contacts_getBlocked, new am1(this, z, tLMethod_contacts_getBlocked, (byte) 8));
        }
    }

    public final Integer H1(long j, long j2) {
        jv6 jv6Var = (jv6) this.d0.f(j);
        if (jv6Var == null) {
            return null;
        }
        return (Integer) jv6Var.f(j2);
    }

    public final boolean H2(long j) {
        TLRPC.Chat chat;
        if (j < 0) {
            chat = O0(Long.valueOf(-j));
        } else {
            chat = null;
        }
        if (fh2.V(chat) && chat.in_news) {
            return true;
        }
        return false;
    }

    public final boolean H3(TLRPC.Chat chat, TLRPC.User user, TLRPC.TL_chatAdminRights tL_chatAdminRights) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        TLRPC.ChannelParticipant channelParticipant;
        if (tL_chatAdminRights != null) {
            TLRPC.TL_chatAdminRights tL_chatAdminRights2 = null;
            if (chat != null && user != null) {
                if (lvc.D(user)) {
                    tL_chatAdminRights2 = chat.admin_rights;
                } else {
                    TLRPC.ChatFull P0 = P0(chat.id);
                    if (P0 != null && (chatParticipants = P0.participants) != null && (arrayList = chatParticipants.participants) != null) {
                        int i = 0;
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            TLRPC.ChatParticipant chatParticipant = arrayList.get(i);
                            if (chatParticipant != null && chatParticipant.user_id == user.id) {
                                if ((chatParticipant instanceof TLRPC.TL_chatChannelParticipant) && (channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant) != null) {
                                    tL_chatAdminRights2 = channelParticipant.admin_rights;
                                }
                            } else {
                                i++;
                            }
                        }
                    }
                }
            }
            if ((!tL_chatAdminRights.change_info || (tL_chatAdminRights2 != null && tL_chatAdminRights2.change_info)) && ((!tL_chatAdminRights.post_messages || (tL_chatAdminRights2 != null && tL_chatAdminRights2.post_messages)) && ((!tL_chatAdminRights.edit_messages || (tL_chatAdminRights2 != null && tL_chatAdminRights2.edit_messages)) && ((!tL_chatAdminRights.delete_messages || (tL_chatAdminRights2 != null && tL_chatAdminRights2.delete_messages)) && ((!tL_chatAdminRights.ban_users || (tL_chatAdminRights2 != null && tL_chatAdminRights2.ban_users)) && ((!tL_chatAdminRights.invite_users || (tL_chatAdminRights2 != null && tL_chatAdminRights2.invite_users)) && ((!tL_chatAdminRights.pin_messages || (tL_chatAdminRights2 != null && tL_chatAdminRights2.pin_messages)) && ((!tL_chatAdminRights.add_admins || (tL_chatAdminRights2 != null && tL_chatAdminRights2.add_admins)) && ((!tL_chatAdminRights.anonymous || (tL_chatAdminRights2 != null && tL_chatAdminRights2.anonymous)) && ((!tL_chatAdminRights.manage_call || (tL_chatAdminRights2 != null && tL_chatAdminRights2.manage_call)) && ((!tL_chatAdminRights.other || (tL_chatAdminRights2 != null && tL_chatAdminRights2.other)) && (!tL_chatAdminRights.manage_linked_peers || (tL_chatAdminRights2 != null && tL_chatAdminRights2.manage_linked_peers))))))))))))) {
                if (tL_chatAdminRights.manage_topics) {
                    if (tL_chatAdminRights2 != null && tL_chatAdminRights2.manage_topics) {
                        return true;
                    }
                } else {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final boolean H4(long j) {
        if (j != 0 && cn.S1()) {
            Long valueOf = Long.valueOf(j);
            HashMap hashMap = this.v4;
            Integer num = (Integer) hashMap.get(valueOf);
            if (num != null) {
                hashMap.put(Long.valueOf(j), Integer.valueOf(num.intValue() + 1));
                return true;
            } else if (w2((TLRPC.Dialog) this.W.f(j))) {
                hashMap.put(Long.valueOf(j), 1);
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public final void H5() {
        Iterator it;
        Iterator it2;
        boolean z;
        String M0;
        String M02;
        String str;
        int i;
        String M03;
        String M04;
        String M05;
        int i2;
        String M06;
        int i3;
        String a0;
        jv6 jv6Var = new jv6();
        jv6 jv6Var2 = new jv6();
        Iterator it3 = this.b0.entrySet().iterator();
        while (true) {
            int i4 = 1;
            if (it3.hasNext()) {
                Map.Entry entry = (Map.Entry) it3.next();
                Long l = (Long) entry.getKey();
                boolean B = im3.B(l.longValue());
                Iterator it4 = ((ConcurrentHashMap) entry.getValue()).entrySet().iterator();
                while (it4.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it4.next();
                    Integer num = (Integer) entry2.getKey();
                    ArrayList arrayList = (ArrayList) entry2.getValue();
                    jv6 jv6Var3 = new jv6();
                    jv6 jv6Var4 = new jv6();
                    jv6Var.k(l.longValue(), jv6Var3);
                    jv6Var2.k(l.longValue(), jv6Var4);
                    if (l.longValue() <= 0 && !B && arrayList.size() != i4) {
                        StringBuilder sb = new StringBuilder();
                        int size = arrayList.size();
                        int i5 = 0;
                        int i6 = 0;
                        while (true) {
                            if (i5 < size) {
                                Object obj = arrayList.get(i5);
                                i5++;
                                it = it3;
                                it2 = it4;
                                TLRPC.User b2 = b2(Long.valueOf(((up7) obj).b));
                                if (b2 != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(d2(b2));
                                    i6++;
                                }
                                i3 = i6;
                                if (i3 == 2) {
                                    break;
                                }
                                i6 = i3;
                                it3 = it;
                                it4 = it2;
                            } else {
                                it = it3;
                                it2 = it4;
                                i3 = i6;
                                break;
                            }
                        }
                        if (sb.length() != 0) {
                            if (i3 == 1) {
                                a0 = uo6.a0("IsTypingGroup", null, 2131748730, sb.toString());
                            } else if (arrayList.size() > 2) {
                                try {
                                    a0 = String.format(uo6.J0(arrayList.size() - 2, "AndMoreTypingGroup"), sb.toString(), Integer.valueOf(arrayList.size() - 2));
                                } catch (Exception unused) {
                                    a0 = "LOC_ERR: AndMoreTypingGroup";
                                }
                            } else {
                                a0 = uo6.a0("AreTypingGroup", null, 2131754074, sb.toString());
                            }
                            str = a0;
                            i2 = 0;
                        } else {
                            i2 = 0;
                            str = null;
                        }
                    } else {
                        it = it3;
                        it2 = it4;
                        up7 up7Var = (up7) arrayList.get(0);
                        TLRPC.User b22 = b2(Long.valueOf(up7Var.b));
                        if (b22 != null) {
                            if (l.longValue() < 0 && !B) {
                                z = true;
                            } else {
                                z = false;
                            }
                            TLRPC.SendMessageAction sendMessageAction = up7Var.c;
                            if (sendMessageAction instanceof TLRPC.TL_sendMessageRecordAudioAction) {
                                if (z) {
                                    M06 = uo6.a0("IsRecordingAudio", null, 2131748741, d2(b22));
                                } else {
                                    M06 = uo6.M0(2131745915, null);
                                }
                                str = M06;
                                i = 1;
                            } else {
                                if (sendMessageAction instanceof TLRPC.TL_sendMessageRecordRoundAction) {
                                    if (z) {
                                        M05 = uo6.a0("IsRecordingRound", null, 2131748740, d2(b22));
                                    } else {
                                        M05 = uo6.M0(2131745914, null);
                                    }
                                    str = M05;
                                } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadRoundAction) {
                                    if (z) {
                                        str = uo6.a0("IsSendingVideo", null, 2131748732, d2(b22));
                                    } else {
                                        str = uo6.M0(2131745131, null);
                                    }
                                } else {
                                    if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadAudioAction) {
                                        if (z) {
                                            M04 = uo6.a0("IsSendingAudio", null, 2131748736, d2(b22));
                                        } else {
                                            M04 = uo6.M0(2131745138, null);
                                        }
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadVideoAction) {
                                        if (z) {
                                            M04 = uo6.a0("IsSendingVideo", null, 2131748732, d2(b22));
                                        } else {
                                            M04 = uo6.M0(2131745131, null);
                                        }
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageRecordVideoAction) {
                                        if (z) {
                                            M04 = uo6.a0("IsRecordingVideo", null, 2131748739, d2(b22));
                                        } else {
                                            M04 = uo6.M0(2131745911, null);
                                        }
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadDocumentAction) {
                                        if (z) {
                                            M04 = uo6.a0("IsSendingFile", null, 2131748735, d2(b22));
                                        } else {
                                            M04 = uo6.M0(2131745137, null);
                                        }
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadPhotoAction) {
                                        if (z) {
                                            M04 = uo6.a0("IsSendingPhoto", null, 2131748733, d2(b22));
                                        } else {
                                            M04 = uo6.M0(2131745134, null);
                                        }
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageGamePlayAction) {
                                        if (z) {
                                            M03 = uo6.a0("IsSendingGame", null, 2131748734, d2(b22));
                                        } else {
                                            M03 = uo6.M0(2131745136, null);
                                        }
                                        i = 3;
                                        str = M03;
                                    } else {
                                        if (sendMessageAction instanceof TLRPC.TL_sendMessageGeoLocationAction) {
                                            if (z) {
                                                M0 = uo6.a0("IsSelectingLocation", null, 2131748737, d2(b22));
                                            } else {
                                                M0 = uo6.M0(2131745202, null);
                                            }
                                        } else if (sendMessageAction instanceof TLRPC.TL_sendMessageChooseContactAction) {
                                            if (z) {
                                                M0 = uo6.a0("IsSelectingContact", null, 2131748738, d2(b22));
                                            } else {
                                                M0 = uo6.M0(2131745203, null);
                                            }
                                        } else {
                                            if (sendMessageAction instanceof TLRPC.TL_sendMessageEmojiInteractionSeen) {
                                                String str2 = ((TLRPC.TL_sendMessageEmojiInteractionSeen) sendMessageAction).emoticon;
                                                if (z) {
                                                    M02 = uo6.a0("IsEnjoyngAnimations", null, 2131748742, d2(b22), str2);
                                                } else {
                                                    M02 = uo6.a0("EnjoyngAnimations", null, 2131751048, str2);
                                                }
                                            } else if (sendMessageAction instanceof TLRPC.TL_sendMessageChooseStickerAction) {
                                                if (z) {
                                                    M02 = uo6.a0("IsChoosingSticker", null, 2131748743, d2(b22));
                                                } else {
                                                    M02 = uo6.M0(2131752029, null);
                                                }
                                            } else if (z) {
                                                M0 = uo6.a0("IsTypingGroup", null, 2131748730, d2(b22));
                                            } else {
                                                M0 = uo6.M0(2131743367, null);
                                            }
                                            str = M02;
                                            i = 5;
                                        }
                                        str = M0;
                                        i = 0;
                                    }
                                    str = M04;
                                    i = 2;
                                }
                                i = 4;
                            }
                            i2 = i;
                        } else {
                            it3 = it;
                            it4 = it2;
                            i4 = 1;
                        }
                    }
                    if (str != null) {
                        Paint paint = d7c.D0;
                        if (paint == null) {
                            paint = new Paint();
                            paint.setTypeface(cn.o());
                            paint.setTextSize(cn.M(14.0f));
                        }
                        jv6Var3.k(num.intValue(), s24.m(str, paint.getFontMetricsInt(), false, null, 0));
                        jv6Var4.k(num.intValue(), Integer.valueOf(i2));
                    }
                    it3 = it;
                    it4 = it2;
                    i4 = 1;
                }
            } else {
                this.h0 = jv6Var.m();
                cn.g3(new wo7(this, jv6Var, jv6Var2, (byte) 1));
                return;
            }
        }
    }

    public final void I(TLRPC.Chat chat, TLRPC.User user, qp7 qp7Var) {
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        if (!chat.megagroup && !fh2.T(chat)) {
            TLRPC.ChatFull P0 = P0(chat.id);
            boolean z = false;
            if (P0 != null) {
                TLRPC.ChatParticipants chatParticipants = P0.participants;
                if (chatParticipants != null && (arrayList = chatParticipants.participants) != null) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        chatParticipant = P0.participants.participants.get(i);
                        if (chatParticipant != null && chatParticipant.user_id == user.id) {
                            break;
                        }
                    }
                }
                chatParticipant = null;
                if (chatParticipant != null) {
                    z = true;
                }
                TLRPC.ChatParticipants chatParticipants2 = P0.participants;
                if (chatParticipants2 != null && chatParticipants2.admin_id == user.id) {
                    tL_chatAdminRights = bi2.l0(true);
                } else {
                    tL_chatAdminRights = null;
                }
                qp7Var.a(z, tL_chatAdminRights, null);
                return;
            }
            qp7Var.a(false, null, null);
            return;
        }
        TLMethod_channels_getParticipant tLMethod_channels_getParticipant = new TLMethod_channels_getParticipant();
        tLMethod_channels_getParticipant.channel = j1(chat.id);
        tLMethod_channels_getParticipant.participant = r1(user);
        getConnectionsManager().sendRequest(tLMethod_channels_getParticipant, new qk5(qp7Var, (byte) 10));
    }

    public final zj1 I0() {
        zj1 zj1Var = this.n0;
        if (zj1Var != null) {
            return zj1Var;
        }
        synchronized (D5[this.currentAccount]) {
            zj1 zj1Var2 = this.n0;
            if (zj1Var2 != null) {
                return zj1Var2;
            }
            zj1 zj1Var3 = new zj1(this.currentAccount);
            this.n0 = zj1Var3;
            return zj1Var3;
        }
    }

    public final String I1(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                TLRPC.RestrictionReason restrictionReason = (TLRPC.RestrictionReason) arrayList.get(i);
                Set set = this.Q3;
                if ((set == null || !set.contains(restrictionReason.reason)) && !"sensitive".equals(restrictionReason.reason)) {
                    if (!"all".equals(restrictionReason.platform)) {
                        if ("android".equals(restrictionReason.platform) || "android-ios".equals(restrictionReason.platform) || "ios-android".equals(restrictionReason.platform)) {
                            a.t();
                            if (!e41.a()) {
                            }
                        }
                        if (!"android-all".equals(restrictionReason.platform)) {
                        }
                    }
                    return restrictionReason.text;
                }
            }
            return null;
        }
        return null;
    }

    public final boolean I2(long j) {
        if (j > 0) {
            return U2(c2(j));
        }
        return q2(O0(Long.valueOf(-j)));
    }

    public final void I3(ip7 ip7Var, ArrayList arrayList) {
        if (this.S && ip7Var != null && !ip7Var.d() && !arrayList.isEmpty()) {
            int min = Math.min(50, arrayList.size());
            long j = 1;
            for (int i = 0; i < min; i++) {
                j = (j * 31) + ((TLRPC.Dialog) arrayList.get(i)).id;
            }
            int i2 = ip7Var.a;
            SparseArray sparseArray = this.T;
            Long l = (Long) sparseArray.get(i2);
            if (l == null || l.longValue() != j) {
                sparseArray.put(ip7Var.a, Long.valueOf(j));
                ArrayList arrayList2 = new ArrayList(min);
                for (int i3 = 0; i3 < min; i3++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i3);
                    arrayList2.add(new Pair(Long.valueOf(dialog.id), Integer.valueOf(dialog.last_message_date)));
                }
                qs7 messagesStorage = getMessagesStorage();
                int i4 = ip7Var.a;
                messagesStorage.getClass();
                if (!arrayList2.isEmpty()) {
                    messagesStorage.a.b(new br7(messagesStorage, i4, arrayList2, (byte) 3));
                }
            }
        }
    }

    public final void I4(qh7 qh7Var) {
        long j;
        if (qh7Var == null) {
            return;
        }
        qs7 messagesStorage = getMessagesStorage();
        long E0 = qh7.E0(qh7Var.k);
        int T0 = qh7Var.T0();
        messagesStorage.getClass();
        jv6 jv6Var = new jv6(1);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(T0));
        jv6Var.k(E0, arrayList);
        messagesStorage.J(new jn7((Object) messagesStorage, (Object) jv6Var, false, (byte) 2));
        TLMethod_ephemeral_deleteMessage tLMethod_ephemeral_deleteMessage = new TLMethod_ephemeral_deleteMessage();
        tLMethod_ephemeral_deleteMessage.peer = n1(qh7.E0(qh7Var.k));
        TLRPC.Message message = qh7Var.k;
        if (message != null) {
            j = message.ephemeralReceiverBotId;
        } else {
            j = 0;
        }
        tLMethod_ephemeral_deleteMessage.receiver_id = s1(j);
        tLMethod_ephemeral_deleteMessage.id = qh7Var.T0();
        getConnectionsManager().sendRequestTyped(tLMethod_ephemeral_deleteMessage, new ns0((byte) 0));
    }

    public final boolean I5(ArrayList arrayList, long j) {
        boolean z;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        ConcurrentHashMap concurrentHashMap = this.b0;
        if (i > 0) {
            if (((ConcurrentHashMap) concurrentHashMap.get(Long.valueOf(j))) != null) {
                concurrentHashMap.remove(Long.valueOf(j));
                return true;
            }
        } else if (i < 0) {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                qh7 qh7Var = (qh7) obj;
                if (qh7Var.B3() && !arrayList2.contains(Long.valueOf(qh7Var.k.from_id.user_id))) {
                    arrayList2.add(Long.valueOf(qh7Var.k.from_id.user_id));
                }
            }
            ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) concurrentHashMap.get(Long.valueOf(j));
            if (concurrentHashMap2 != null) {
                ArrayList arrayList3 = null;
                z = false;
                for (Map.Entry entry : concurrentHashMap2.entrySet()) {
                    Integer num = (Integer) entry.getKey();
                    ArrayList arrayList4 = (ArrayList) entry.getValue();
                    int i3 = 0;
                    while (i3 < arrayList4.size()) {
                        if (arrayList2.contains(Long.valueOf(((up7) arrayList4.get(i3)).b))) {
                            arrayList4.remove(i3);
                            i3--;
                            if (arrayList4.isEmpty()) {
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                }
                                arrayList3.add(num);
                            }
                            z = true;
                        }
                        i3++;
                    }
                }
                if (arrayList3 != null) {
                    int size2 = arrayList3.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        concurrentHashMap2.remove(arrayList3.get(i4));
                    }
                    if (concurrentHashMap2.isEmpty()) {
                        concurrentHashMap.remove(Long.valueOf(j));
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public final void J(TLRPC.Dialog dialog, TLRPC.InputPeer inputPeer, long j) {
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (!im3.B(dialog.id)) {
            long j2 = dialog.id;
            jv6 jv6Var = this.Z0;
            if (jv6Var.h(j2) < 0) {
                TLMethod_messages_getHistory tLMethod_messages_getHistory = new TLMethod_messages_getHistory();
                if (inputPeer == null) {
                    inputPeer = n1(dialog.id);
                }
                tLMethod_messages_getHistory.peer = inputPeer;
                tLMethod_messages_getHistory.limit = 1;
                jv6Var.k(dialog.id, Boolean.TRUE);
                if (e41.a) {
                    k09.r(dialog.id, new StringBuilder("checkLastDialogMessage for "));
                }
                if (j == 0) {
                    try {
                        nativeByteBuffer = new NativeByteBuffer(tLMethod_messages_getHistory.peer.getObjectSize() + 60);
                    } catch (Exception e) {
                        nativeByteBuffer = null;
                        exc = e;
                    }
                    try {
                        nativeByteBuffer.writeInt32(14);
                        nativeByteBuffer.writeInt64(dialog.id);
                        nativeByteBuffer.writeInt32(dialog.top_message);
                        nativeByteBuffer.writeInt32(dialog.read_inbox_max_id);
                        nativeByteBuffer.writeInt32(dialog.read_outbox_max_id);
                        nativeByteBuffer.writeInt32(dialog.unread_count);
                        nativeByteBuffer.writeInt32(dialog.last_message_date);
                        nativeByteBuffer.writeInt32(dialog.pts);
                        nativeByteBuffer.writeInt32(dialog.flags);
                        nativeByteBuffer.writeBool(dialog.pinned);
                        nativeByteBuffer.writeInt32(dialog.pinnedNum);
                        nativeByteBuffer.writeInt32(dialog.unread_mentions_count);
                        nativeByteBuffer.writeBool(dialog.unread_mark);
                        nativeByteBuffer.writeInt32(dialog.folder_id);
                        tLMethod_messages_getHistory.peer.serializeToStream(nativeByteBuffer);
                    } catch (Exception e2) {
                        exc = e2;
                        rk4.g(exc, true);
                        j = getMessagesStorage().A(nativeByteBuffer);
                        getConnectionsManager().sendRequest(tLMethod_messages_getHistory, new rl7(this, dialog, j, (byte) 12));
                    }
                    j = getMessagesStorage().A(nativeByteBuffer);
                }
                getConnectionsManager().sendRequest(tLMethod_messages_getHistory, new rl7(this, dialog, j, (byte) 12));
            }
        }
    }

    public final int J0() {
        ax2 ax2Var;
        boolean p = getUserConfig().p();
        ht htVar = this.r4;
        if (p) {
            ax2Var = htVar.w1;
        } else {
            ax2Var = htVar.v1;
        }
        return ax2Var.f();
    }

    public final qaa J1() {
        qaa qaaVar = this.k0;
        if (qaaVar != null) {
            return qaaVar;
        }
        synchronized (D5[this.currentAccount]) {
            qaa qaaVar2 = this.k0;
            if (qaaVar2 != null) {
                return qaaVar2;
            }
            qaa qaaVar3 = new qaa(this.currentAccount);
            this.k0 = qaaVar3;
            return qaaVar3;
        }
    }

    public final boolean J4() {
        String str = this.r4.s0.f;
        int hashCode = str.hashCode();
        if (hashCode != -1609594047) {
            if (hashCode != -318452137) {
                if (hashCode == 270940796) {
                    str.equals("disabled");
                    return false;
                }
                return false;
            } else if (str.equals("premium")) {
                return getUserConfig().p();
            } else {
                return false;
            }
        } else if (str.equals("enabled")) {
            return true;
        } else {
            return false;
        }
    }

    public final void J5(long j, long j2, String str) {
        TLRPC.ChannelParticipant channelParticipant;
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        String str2 = str;
        O0(Long.valueOf(j));
        jv6 jv6Var = (jv6) this.v1.f(j);
        if (jv6Var != null && (channelParticipant = (TLRPC.ChannelParticipant) jv6Var.f(j2)) != null) {
            channelParticipant.rank = str2;
        }
        TLRPC.ChatFull P0 = P0(j);
        if (P0 != null && P0.participants != null) {
            for (int i = 0; i < P0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(i);
                chatParticipant.setRank(j2, str2);
                if (chatParticipant.user_id == j2) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant2 = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        if (channelParticipant2 != null) {
                            channelParticipant2.rank = str2;
                        }
                    } else {
                        chatParticipant.rank = str2;
                    }
                }
            }
        }
        v28.f(this.currentAccount).k(2, 0);
        v28.f(this.currentAccount).k(v28.d4, Long.valueOf(j), Long.valueOf(j2), str2);
        qs7 a0 = qs7.a0(this.currentAccount);
        a0.a.b(new uq7(a0, -j, j2, str2, (byte) 0));
    }

    public final void K(boolean z) {
        int i;
        tp7 tp7Var;
        int i2;
        if (getUserConfig().f() != null) {
            if (!this.Z4 && ((tp7Var = this.K3) == null || tp7Var.g() || z)) {
                this.Z4 = true;
                TLMethod_help_getPeerColors tLMethod_help_getPeerColors = new TLMethod_help_getPeerColors();
                tp7 tp7Var2 = this.K3;
                if (tp7Var2 != null) {
                    i2 = tp7Var2.b;
                } else {
                    i2 = 0;
                }
                tLMethod_help_getPeerColors.hash = i2;
                if (tp7Var2 != null && tp7Var2.g()) {
                    tLMethod_help_getPeerColors.hash = 0;
                }
                getConnectionsManager().sendRequest(tLMethod_help_getPeerColors, new kk7(this, (byte) 19));
            }
            if (!this.a5) {
                tp7 tp7Var3 = this.L3;
                if (tp7Var3 == null || tp7Var3.g() || z) {
                    this.a5 = true;
                    TLMethod_help_getPeerProfileColors tLMethod_help_getPeerProfileColors = new TLMethod_help_getPeerProfileColors();
                    tp7 tp7Var4 = this.L3;
                    if (tp7Var4 != null) {
                        i = tp7Var4.b;
                    } else {
                        i = 0;
                    }
                    tLMethod_help_getPeerProfileColors.hash = i;
                    if (tp7Var4 != null && tp7Var4.g()) {
                        tLMethod_help_getPeerProfileColors.hash = 0;
                    }
                    getConnectionsManager().sendRequest(tLMethod_help_getPeerProfileColors, new kk7(this, (byte) 20));
                }
            }
        }
    }

    public final void K0(long j) {
        L0(j, 0, 0L, null);
    }

    public final wp7 K1() {
        wp7 wp7Var = this.r5;
        if (wp7Var == null) {
            wp7 wp7Var2 = new wp7(this.currentAccount);
            this.r5 = wp7Var2;
            return wp7Var2;
        }
        return wp7Var;
    }

    public final boolean K2(long j, boolean z) {
        TLRPC.Dialog dialog = this.v2;
        if (dialog != null && dialog.id == j) {
            if (!z || this.w2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean K3() {
        String str = this.r4.u0.f;
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1609594047) {
                if (hashCode != -318452137) {
                    if (hashCode == 270940796) {
                        str.equals("disabled");
                        return false;
                    }
                } else if (str.equals("premium")) {
                    return getUserConfig().p();
                }
            } else if (str.equals("enabled")) {
                return true;
            }
        }
        return false;
    }

    public final void K4(Object obj, TLRPC.Document document) {
        if (obj != null && qh7.E3(document, false)) {
            TLMethod_messages_saveGif tLMethod_messages_saveGif = new TLMethod_messages_saveGif();
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tLMethod_messages_saveGif.id = tL_inputDocument;
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            byte[] bArr = document.file_reference;
            tL_inputDocument.file_reference = bArr;
            if (bArr == null) {
                tL_inputDocument.file_reference = new byte[0];
            }
            tLMethod_messages_saveGif.unsave = false;
            getConnectionsManager().sendRequest(tLMethod_messages_saveGif, new vi5(this, obj, tLMethod_messages_saveGif, (byte) 18));
        }
    }

    public final void K5(long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq7.K5(long):void");
    }

    public final void L(boolean z) {
        String str;
        boolean z2 = false;
        if (z && this.s2) {
            this.s2 = false;
        }
        if ((z || this.r2 <= getConnectionsManager().getCurrentTime()) && !this.s2) {
            if (this.t2 != 0) {
                getConnectionsManager().cancelRequest(this.t2, true);
                this.t2 = 0;
            }
            SharedPreferences g1 = g1();
            g1.getBoolean("proxy_enabled", false);
            String string = g1.getString("proxy_ip", "");
            String string2 = g1.getString("proxy_secret", "");
            if (this.x2 != 0 && this.y2 == 0 && (str = this.B2) != null) {
                if (!str.equals(string + string2)) {
                    z2 = true;
                }
            }
            int i = this.u2 + 1;
            this.u2 = i;
            this.s2 = true;
            this.t2 = getConnectionsManager().sendRequest(new TLMethod_help_getPromoData(), new gj(this, i, string, string2, (byte) 6));
            if (z2) {
                this.x2 = 0L;
                this.B2 = null;
                this.r2 = getConnectionsManager().getCurrentTime() + 3600;
                g1().edit().putLong("proxy_dialog", this.x2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", this.r2).commit();
                cn.g3(new on7(this, (byte) 18));
            }
        }
    }

    public final void L0(final long r18, final int r20, long r21, org.telegram.tgnet.TLRPC.InputChannel r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq7.L0(long, int, long, org.telegram.tgnet.TLRPC$InputChannel):void");
    }

    public final TLRPC.TL_messages_savedReactionsTags L1(long j, boolean z) {
        HashSet hashSet = this.X4;
        if (hashSet != null && hashSet.contains(Long.valueOf(j)) && !z) {
            jv6 jv6Var = this.Y4;
            if (jv6Var == null) {
                return null;
            }
            return (TLRPC.TL_messages_savedReactionsTags) jv6Var.f(j);
        }
        HashSet hashSet2 = this.X4;
        if (hashSet2 == null) {
            hashSet2 = new HashSet();
            this.X4 = hashSet2;
        }
        hashSet2.add(Long.valueOf(j));
        getMessagesStorage().a.b(new xk7(this, j, (byte) 9));
        return null;
    }

    public final boolean L2(int i, long j, boolean z) {
        Boolean bool = (Boolean) this.q5.get(j + "_" + i);
        if (bool != null && bool.booleanValue() == z) {
            return true;
        }
        return false;
    }

    public final void L3(ip7 ip7Var) {
        for (int i = 0; i < 2; i++) {
            if (this.Q[i] == ip7Var) {
                n5(null);
                getNotificationCenter().k(v28.r, Boolean.TRUE);
                return;
            }
        }
    }

    public final void L4(long j, TLRPC.PeerSettings peerSettings) {
        Object[] objArr;
        boolean z;
        int i;
        if (peerSettings == null) {
            return;
        }
        SharedPreferences sharedPreferences = this.c4;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        int i2 = 2;
        if (peerSettings.business_bot_id != 0) {
            edit.putLong(jz6.m(j, "dialog_botid"), peerSettings.business_bot_id);
            edit.putString("dialog_boturl" + j, peerSettings.business_bot_manage_url);
            String str = "dialog_botflags" + j;
            boolean z2 = peerSettings.business_bot_paused;
            if (peerSettings.business_bot_can_reply) {
                i = 2;
            } else {
                i = 0;
            }
            edit.putInt(str, (z2 ? 1 : 0) + i);
        } else {
            edit.remove("dialog_botid" + j).remove("dialog_boturl" + j).remove("dialog_botflags" + j);
        }
        edit.putLong(jz6.m(j, "dialog_bar_paying_"), peerSettings.charge_paid_message_stars);
        if (peerSettings.spam && j > 0 && !v2(j)) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean j4 = j4(edit, j, peerSettings.spam);
        int i3 = v28.S0;
        int i4 = v28.r;
        if (objArr == null) {
            if (sharedPreferences.getInt("dialog_bar_vis3" + j, 0) == 3) {
                edit.apply();
                if (j4) {
                    getNotificationCenter().k(i4, new Object[0]);
                }
                getNotificationCenter().k(i3, Long.valueOf(j));
                return;
            }
        }
        if (peerSettings.flags == 0) {
            z = true;
        } else {
            z = false;
        }
        if (e41.a) {
            StringBuilder o = k09.o(j, "peer settings loaded for ", " add = ");
            o.append(peerSettings.add_contact);
            o.append(" block = ");
            o.append(peerSettings.block_contact);
            o.append(" spam = ");
            o.append(peerSettings.report_spam);
            o.append(" share = ");
            o.append(peerSettings.share_contact);
            o.append(" geo = ");
            o.append(peerSettings.report_geo);
            o.append(" hide = ");
            o.append(z);
            o.append(" distance = ");
            o.append(peerSettings.geo_distance);
            o.append(" invite = ");
            o.append(peerSettings.invite_members);
            rk4.b(o.toString());
        }
        String m = jz6.m(j, "dialog_bar_vis3");
        if (z) {
            i2 = 1;
        }
        edit.putInt(m, i2);
        edit.putBoolean("dialog_bar_share" + j, peerSettings.share_contact);
        edit.putBoolean("dialog_bar_report" + j, peerSettings.report_spam);
        edit.putBoolean("dialog_bar_add" + j, peerSettings.add_contact);
        edit.putBoolean("dialog_bar_block" + j, peerSettings.block_contact);
        edit.putBoolean("dialog_bar_exception" + j, peerSettings.need_contacts_exception);
        edit.putBoolean("dialog_bar_location" + j, peerSettings.report_geo);
        edit.putBoolean("dialog_bar_archived" + j, peerSettings.autoarchived);
        edit.putBoolean("dialog_bar_invite" + j, peerSettings.invite_members);
        edit.putString("dialog_bar_chat_with_admin_title" + j, peerSettings.request_chat_title);
        edit.putBoolean("dialog_bar_chat_with_channel" + j, peerSettings.request_chat_broadcast);
        edit.putInt("dialog_bar_chat_with_date" + j, peerSettings.request_chat_date);
        if (sharedPreferences.getInt("dialog_bar_distance" + j, -1) != -2) {
            if ((peerSettings.flags & 64) != 0) {
                edit.putInt(jz6.m(j, "dialog_bar_distance"), peerSettings.geo_distance);
            } else {
                edit.remove("dialog_bar_distance" + j);
            }
        }
        if (j == getUserConfig().e()) {
            peerSettings.business_bot_id = 1271266957L;
            peerSettings.business_bot_manage_url = "https://telegram.org/";
        }
        edit.apply();
        this.l1.k(j, peerSettings);
        if (j4) {
            getNotificationCenter().k(i4, new Object[0]);
        }
        getNotificationCenter().k(i3, Long.valueOf(j));
    }

    public final void L5(HashSet hashSet) {
        K5(0L);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            K5(((Long) it.next()).longValue());
        }
    }

    public final void M(long j, long j2, SparseBooleanArray sparseBooleanArray) {
        N(j, j2, sparseBooleanArray, false);
    }

    public final void M0(TLRPC.Chat chat, TLRPC.User user, cxc cxcVar) {
        if (chat != null) {
            TLMethod_channels_getParticipant tLMethod_channels_getParticipant = new TLMethod_channels_getParticipant();
            tLMethod_channels_getParticipant.channel = j1(chat.id);
            tLMethod_channels_getParticipant.participant = r1(user);
            getConnectionsManager().sendRequest(tLMethod_channels_getParticipant, new wj1(cxcVar, (byte) 1));
            return;
        }
        cxcVar.a(null);
    }

    public final void M1() {
        L1(0L, false);
    }

    public final boolean M2(java.util.ArrayList r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq7.M2(java.util.ArrayList):boolean");
    }

    public final void M3(e eVar, TLRPC.User user, String str, int i, j31 j31Var, boolean z, boolean z2) {
        if (user == null) {
            return;
        }
        boolean[] zArr = {false};
        if (j31Var != null) {
            j31Var.b = new np1(zArr, (byte) 6);
            j31Var.d();
        }
        em7 em7Var = new em7(this, eVar, j31Var, zArr, user, str, z, z2, r9);
        i57 mediaDataController = getMediaDataController();
        long j = user.id;
        HashMap hashMap = mediaDataController.B1;
        TL_bots.BotInfo botInfo = (TL_bots.BotInfo) hashMap.get(j + "_" + j);
        TL_bots.BotInfo[] botInfoArr = {botInfo};
        if (user.bot_has_main_app) {
            em7Var.run();
        } else if (botInfo == null) {
            i57 mediaDataController2 = getMediaDataController();
            long j2 = user.id;
            mediaDataController2.K0(j2, j2, false, i, new fm7(this, zArr, botInfoArr, user, i, em7Var));
        } else {
            em7Var.run();
        }
    }

    public final boolean M4(String str, SparseIntArray sparseIntArray, SharedPreferences.Editor editor, ArrayList arrayList) {
        char c;
        StringBuilder sb = new StringBuilder();
        sparseIntArray.clear();
        int i = 0;
        while (true) {
            String str2 = null;
            int i2 = 1;
            if (i < arrayList.size()) {
                if (arrayList.get(i) instanceof TLRPC.TL_jsonString) {
                    str2 = ((TLRPC.TL_jsonString) arrayList.get(i)).value;
                }
                if (str2 != null) {
                    switch (str2.hashCode()) {
                        case -2145993328:
                            if (str2.equals("animated_userpics")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case -2080028929:
                            if (str2.equals("infinite_reactions")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case -2022719725:
                            if (str2.equals("stories__caption")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1975141450:
                            if (str2.equals("away_message")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1953490480:
                            if (str2.equals("business_hours")) {
                                c = 4;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1952597715:
                            if (str2.equals("business_intro")) {
                                c = 5;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1949982086:
                            if (str2.equals("business_links")) {
                                c = 6;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1924078036:
                            if (str2.equals("stories__quality")) {
                                c = 7;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1919626711:
                            if (str2.equals("stories__save_stories_to_gallery")) {
                                c = '\b';
                                break;
                            }
                            c = 65535;
                            break;
                        case -1884266413:
                            if (str2.equals("stories")) {
                                c = '\t';
                                break;
                            }
                            c = 65535;
                            break;
                        case -1833928446:
                            if (str2.equals("effects")) {
                                c = '\n';
                                break;
                            }
                            c = 65535;
                            break;
                        case -1777612460:
                            if (str2.equals("business_location")) {
                                c = 11;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1761847571:
                            if (str2.equals("peer_colors")) {
                                c = '\f';
                                break;
                            }
                            c = 65535;
                            break;
                        case -1755514268:
                            if (str2.equals("voice_to_text")) {
                                c = '\r';
                                break;
                            }
                            c = 65535;
                            break;
                        case -1529105743:
                            if (str2.equals("wallpapers")) {
                                c = 14;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1516580016:
                            if (str2.equals("message_privacy")) {
                                c = 15;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1425144150:
                            if (str2.equals("animated_emoji")) {
                                c = 16;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1225497630:
                            if (str2.equals("translations")) {
                                c = 17;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1146830912:
                            if (str2.equals("business")) {
                                c = 18;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1040323278:
                            if (str2.equals("no_ads")) {
                                c = 19;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1023650261:
                            if (str2.equals("more_upload")) {
                                c = 20;
                                break;
                            }
                            c = 65535;
                            break;
                        case -969043445:
                            if (str2.equals("emoji_status")) {
                                c = 21;
                                break;
                            }
                            c = 65535;
                            break;
                        case -730864243:
                            if (str2.equals("profile_badge")) {
                                c = 22;
                                break;
                            }
                            c = 65535;
                            break;
                        case -448825858:
                            if (str2.equals("faster_download")) {
                                c = 23;
                                break;
                            }
                            c = 65535;
                            break;
                        case -294265343:
                            if (str2.equals("greeting_message")) {
                                c = 24;
                                break;
                            }
                            c = 65535;
                            break;
                        case -165039170:
                            if (str2.equals("premium_stickers")) {
                                c = 25;
                                break;
                            }
                            c = 65535;
                            break;
                        case -96210874:
                            if (str2.equals("double_limits")) {
                                c = 26;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3565638:
                            if (str2.equals("todo")) {
                                c = 27;
                                break;
                            }
                            c = 65535;
                            break;
                        case 98352451:
                            if (str2.equals("gifts")) {
                                c = 28;
                                break;
                            }
                            c = 65535;
                            break;
                        case 110781770:
                            if (str2.equals("folder_tags")) {
                                c = 29;
                                break;
                            }
                            c = 65535;
                            break;
                        case 234735554:
                            if (str2.equals("stories__expiration_durations")) {
                                c = 30;
                                break;
                            }
                            c = 65535;
                            break;
                        case 388416338:
                            if (str2.equals("stories__stealth_mode")) {
                                c = 31;
                                break;
                            }
                            c = 65535;
                            break;
                        case 480338102:
                            if (str2.equals("quick_replies")) {
                                c = ' ';
                                break;
                            }
                            c = 65535;
                            break;
                        case 622623867:
                            if (str2.equals("ai_compose")) {
                                c = '!';
                                break;
                            }
                            c = 65535;
                            break;
                        case 629542059:
                            if (str2.equals("business_bots")) {
                                c = '\"';
                                break;
                            }
                            c = 65535;
                            break;
                        case 705083174:
                            if (str2.equals("stories__priority_order")) {
                                c = '#';
                                break;
                            }
                            c = 65535;
                            break;
                        case 1054743185:
                            if (str2.equals("pm_noforwards")) {
                                c = '$';
                                break;
                            }
                            c = 65535;
                            break;
                        case 1080006662:
                            if (str2.equals("stories__links_and_formatting")) {
                                c = '%';
                                break;
                            }
                            c = 65535;
                            break;
                        case 1219849581:
                            if (str2.equals("advanced_chat_management")) {
                                c = '&';
                                break;
                            }
                            c = 65535;
                            break;
                        case 1438966047:
                            if (str2.equals("stories__permanent_views_history")) {
                                c = '\'';
                                break;
                            }
                            c = 65535;
                            break;
                        case 1488814760:
                            if (str2.equals("rich_formatting")) {
                                c = '(';
                                break;
                            }
                            c = 65535;
                            break;
                        case 1537309393:
                            if (str2.equals("saved_tags")) {
                                c = ')';
                                break;
                            }
                            c = 65535;
                            break;
                        case 1832801148:
                            if (str2.equals("app_icons")) {
                                c = '*';
                                break;
                            }
                            c = 65535;
                            break;
                        case 2013274756:
                            if (str2.equals("last_seen")) {
                                c = '+';
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
                    switch (c) {
                        case 0:
                            i2 = 7;
                            break;
                        case 1:
                            i2 = 4;
                            break;
                        case 2:
                            i2 = 21;
                            break;
                        case 3:
                            i2 = 33;
                            break;
                        case 4:
                            i2 = 30;
                            break;
                        case 5:
                            i2 = 36;
                            break;
                        case 6:
                            i2 = 37;
                            break;
                        case 7:
                            i2 = 25;
                            break;
                        case '\b':
                            i2 = 18;
                            break;
                        case '\t':
                            i2 = 14;
                            break;
                        case '\n':
                            i2 = 38;
                            break;
                        case 11:
                            i2 = 29;
                            break;
                        case '\f':
                            i2 = 23;
                            break;
                        case '\r':
                            i2 = 8;
                            break;
                        case 14:
                            i2 = 22;
                            break;
                        case 15:
                            i2 = 27;
                            break;
                        case 16:
                            i2 = 11;
                            break;
                        case 17:
                            i2 = 13;
                            break;
                        case 18:
                            i2 = 28;
                            break;
                        case 19:
                            i2 = 3;
                            break;
                        case 20:
                            break;
                        case 21:
                            i2 = 12;
                            break;
                        case 22:
                            i2 = 6;
                            break;
                        case 23:
                            i2 = 2;
                            break;
                        case 24:
                            i2 = 32;
                            break;
                        case 25:
                            i2 = 5;
                            break;
                        case 26:
                            i2 = 0;
                            break;
                        case 27:
                            i2 = 39;
                            break;
                        case 28:
                            i2 = 40;
                            break;
                        case 29:
                            i2 = 35;
                            break;
                        case 30:
                            i2 = 17;
                            break;
                        case 31:
                            i2 = 15;
                            break;
                        case ' ':
                            i2 = 31;
                            break;
                        case '!':
                            i2 = 42;
                            break;
                        case '\"':
                            i2 = 34;
                            break;
                        case '#':
                            i2 = 20;
                            break;
                        case '$':
                            i2 = 41;
                            break;
                        case '%':
                            i2 = 19;
                            break;
                        case '&':
                            i2 = 9;
                            break;
                        case '\'':
                            i2 = 16;
                            break;
                        case '(':
                            i2 = 43;
                            break;
                        case ')':
                            i2 = 24;
                            break;
                        case '*':
                            i2 = 10;
                            break;
                        case '+':
                            i2 = 26;
                            break;
                        default:
                            i2 = -1;
                            break;
                    }
                    if (i2 >= 0) {
                        sparseIntArray.put(i2, i);
                        if (sb.length() > 0) {
                            sb.append('_');
                        }
                        sb.append(i2);
                    }
                }
                i++;
            } else {
                int length = sb.length();
                SharedPreferences sharedPreferences = this.d4;
                if (length > 0) {
                    String sb2 = sb.toString();
                    boolean z = !sb2.equals(sharedPreferences.getString(str, null));
                    editor.putString(str, sb2);
                    return z;
                }
                editor.remove(str);
                if (sharedPreferences.getString(str, null) == null) {
                    return false;
                }
                return true;
            }
        }
    }

    public final boolean M5(long j, pl9 pl9Var, boolean z) {
        long j2;
        int i;
        if (this.Y4 == null) {
            return false;
        }
        boolean z2 = false;
        for (int i2 = 0; i2 < 2; i2++) {
            if (i2 == 0) {
                j2 = 0;
            } else {
                j2 = j;
            }
            if (i2 != 1 || j2 != 0) {
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) this.Y4.f(j2);
                if (tL_messages_savedReactionsTags == null) {
                    if (j2 != 0) {
                        jv6 jv6Var = this.Y4;
                        tL_messages_savedReactionsTags = new TLRPC.TL_messages_savedReactionsTags();
                        jv6Var.k(j2, tL_messages_savedReactionsTags);
                    }
                }
                int i3 = 0;
                boolean z3 = false;
                while (i3 < tL_messages_savedReactionsTags.tags.size()) {
                    TLRPC.TL_savedReactionTag tL_savedReactionTag = tL_messages_savedReactionsTags.tags.get(i3);
                    if (pl9Var.f(tL_savedReactionTag.reaction)) {
                        int i4 = tL_savedReactionTag.count;
                        if (z) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        int max = Math.max(0, i + i4);
                        tL_savedReactionTag.count = max;
                        if (max <= 0) {
                            tL_messages_savedReactionsTags.tags.remove(i3);
                            i3--;
                        } else if (max == i4) {
                            z3 = true;
                        }
                        z2 = true;
                        z3 = true;
                    }
                    i3++;
                }
                if (!z3 && z) {
                    TLRPC.TL_savedReactionTag tL_savedReactionTag2 = new TLRPC.TL_savedReactionTag();
                    tL_savedReactionTag2.reaction = pl9Var.g();
                    tL_savedReactionTag2.count = 1;
                    tL_messages_savedReactionsTags.tags.add(tL_savedReactionTag2);
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void N(final long j, final long j2, final SparseBooleanArray sparseBooleanArray, final boolean z) {
        String str;
        String str2;
        if (z) {
            str = "reaction_mentions";
            str2 = "reaction_mentions_topics";
        } else {
            str = "poll_votes_mentions";
            str2 = "poll_votes_mentions_topics";
        }
        final String str3 = str;
        final String str4 = str2;
        final boolean z2 = !z;
        getMessagesStorage().a.b(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.jk7.run():void");
            }
        });
    }

    public final dp7 N0(long j) {
        dp7 dp7Var;
        TLMethod_channels_getChannelRecommendations tLMethod_channels_getChannelRecommendations;
        if (this.W4 == null) {
            this.W4 = new HashMap();
        }
        boolean p = getUserConfig().p();
        if (this.W4.containsKey(Long.valueOf(j))) {
            dp7Var = (dp7) this.W4.get(Long.valueOf(j));
            if (dp7Var == null || dp7Var.a == p) {
                return dp7Var;
            }
        } else {
            dp7Var = null;
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i > 0) {
            TLMethod_bots_getBotRecommendations tLMethod_bots_getBotRecommendations = new TLMethod_bots_getBotRecommendations();
            tLMethod_bots_getBotRecommendations.bot = s1(j);
            tLMethod_channels_getChannelRecommendations = tLMethod_bots_getBotRecommendations;
        } else {
            TLMethod_channels_getChannelRecommendations tLMethod_channels_getChannelRecommendations2 = new TLMethod_channels_getChannelRecommendations();
            if (i != 0) {
                tLMethod_channels_getChannelRecommendations2.channel = j1(-j);
            }
            tLMethod_channels_getChannelRecommendations = tLMethod_channels_getChannelRecommendations2;
        }
        this.W4.put(Long.valueOf(j), null);
        getConnectionsManager().sendRequest(tLMethod_channels_getChannelRecommendations, new w47(this, p, j, (byte) 1));
        return dp7Var;
    }

    public final String N1(TLRPC.Reaction reaction) {
        TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags;
        boolean z;
        jv6 jv6Var = this.Y4;
        if (jv6Var == null || (tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) jv6Var.f(0L)) == null) {
            return null;
        }
        for (int i = 0; i < tL_messages_savedReactionsTags.tags.size(); i++) {
            TLRPC.Reaction reaction2 = tL_messages_savedReactionsTags.tags.get(i).reaction;
            Paint paint = ql9.T;
            if (reaction instanceof TLRPC.TL_reactionEmoji) {
                if (reaction2 instanceof TLRPC.TL_reactionEmoji) {
                    z = TextUtils.equals(((TLRPC.TL_reactionEmoji) reaction).emoticon, ((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                }
                z = false;
            } else {
                if ((reaction instanceof TLRPC.TL_reactionCustomEmoji) && (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) && ((TLRPC.TL_reactionCustomEmoji) reaction).document_id == ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id) {
                    z = true;
                }
                z = false;
            }
            if (z) {
                return tL_messages_savedReactionsTags.tags.get(i).title;
            }
        }
        return null;
    }

    public final boolean N2() {
        TLRPC.UserFull c2 = c2(getUserConfig().e());
        if (c2 == null) {
            return false;
        }
        return !c2.sponsored_enabled;
    }

    public final void N3(String str, final e eVar, final int i, final j31 j31Var) {
        TLRPC.Chat chat;
        TLRPC.User user;
        if (str != null && eVar != null) {
            TLObject g2 = g2(str);
            if (g2 instanceof TLRPC.User) {
                user = (TLRPC.User) g2;
                if (!user.min) {
                    chat = null;
                }
                user = null;
                chat = null;
            } else {
                if (g2 instanceof TLRPC.Chat) {
                    TLRPC.Chat chat2 = (TLRPC.Chat) g2;
                    if (!chat2.min) {
                        chat = chat2;
                        user = null;
                    }
                }
                user = null;
                chat = null;
            }
            if (user != null) {
                O3(user, null, eVar, i);
            } else if (chat != null) {
                O3(null, chat, eVar, 1);
            } else if (eVar.getParentActivity() != null) {
                final ef[] efVarArr = {new ef(3, null, eVar.getParentActivity())};
                final boolean[] zArr = {false};
                getMessagesController().e2().a(str, null, new cxc() {
                    @Override
                    public final void a(Object obj) {
                        Long l = (Long) obj;
                        j31 j31Var2 = j31Var;
                        ef[] efVarArr2 = efVarArr;
                        try {
                            if (j31Var2 != null) {
                                j31Var2.b();
                            } else {
                                efVarArr2[0].dismiss();
                            }
                        } catch (Exception unused) {
                        }
                        efVarArr2[0] = null;
                        e eVar2 = eVar;
                        eVar2.setVisibleDialog(null);
                        if (!zArr[0]) {
                            if (l != null) {
                                int i2 = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
                                cq7 cq7Var = cq7.this;
                                if (i2 < 0) {
                                    cq7Var.O3(null, cq7Var.O0(Long.valueOf(-l.longValue())), eVar2, 1);
                                } else {
                                    cq7Var.O3(cq7Var.b2(l), null, eVar2, i);
                                }
                            } else if (eVar2.getParentActivity() != null) {
                                try {
                                    if (eVar2 instanceof wx1) {
                                        ((wx1) eVar2).bc();
                                    }
                                    b61.b0(eVar2).t(uo6.M0(2131747703, null), null).j();
                                } catch (Exception e) {
                                    rk4.g(e, true);
                                }
                            }
                        }
                    }
                });
                if (j31Var != null) {
                    j31Var.b = new np1(zArr, (byte) 5);
                    j31Var.d();
                    return;
                }
                cn.h3(new vt6(efVarArr, zArr, eVar, (byte) 25), 500L);
            }
        }
    }

    public final void N4(long j, TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags) {
        getMessagesStorage().a.b(new dp6(this, j, tL_messages_savedReactionsTags, (byte) 8));
    }

    public final void N5() {
        byte b;
        long j;
        int i;
        long j2;
        long j3;
        byte b2;
        long j4;
        int i2;
        int i3;
        jv6 jv6Var;
        boolean z;
        int i4;
        boolean z2;
        long currentTimeMillis = System.currentTimeMillis();
        int i5 = 0;
        G(false);
        ArrayList arrayList = this.P1;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList2 = this.N1;
        int size = arrayList2.size();
        int i6 = 0;
        while (true) {
            b = 1;
            if (i6 >= size) {
                break;
            }
            vp7 vp7Var = (vp7) arrayList2.get(i6);
            if (vp7Var.f <= elapsedRealtime) {
                P(vp7Var);
                arrayList2.remove(i6);
                this.O1.l(vp7Var.a);
                i6--;
                size--;
            }
            i6++;
        }
        int size2 = arrayList.size();
        int i7 = 0;
        while (i7 < size2) {
            vp7 vp7Var2 = (vp7) arrayList.get(i7);
            if (vp7Var2.f <= elapsedRealtime) {
                P(vp7Var2);
                arrayList.remove(i7);
                this.Q1.remove(vp7Var2.a + "_" + vp7Var2.b);
                i7 += -1;
                size2 += -1;
            }
            i7++;
        }
        k3b n = k3b.n(this.currentAccount);
        if (n.getUserConfig().o()) {
            m3b m3bVar = n.R;
            if (!m3bVar.c || !m3bVar.b.isEmpty()) {
                m3bVar.l();
            }
            if (!n.x) {
                n.x = true;
                cn.g3(new sy6((byte) 28));
                n.v("launch: " + n3b.e(a.b) + " primary=" + n.r() + " frozen=" + n.a + " state=" + k3b.g(n.c));
                if (n.r()) {
                    if (!n.a && !n.p()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    n.d("launch", z2);
                } else {
                    TL_account.simBindState simbindstate = n.c;
                    if (n.getMessagesController().r4.C.f || n.a || (simbindstate != null && (simbindstate.required || simbindstate.restricted || simbindstate.limited))) {
                        n.u(null);
                    }
                }
            } else {
                int currentTime = n.getConnectionsManager().getCurrentTime();
                if (!n.f.isEmpty() && !n.y && currentTime >= n.s && currentTime >= n.w) {
                    n.m();
                }
                TL_account.simBindState simbindstate2 = n.c;
                if (n.r() && n.e() && (i4 = simbindstate2.next_check) != 0 && (simbindstate2.flags & 256) != 0 && currentTime >= i4 && n.r != i4) {
                    n.r = i4;
                    n.D();
                    n.d("daily", true);
                }
            }
        }
        if (!n.a) {
            long j5 = 1000;
            long j6 = 0;
            if (getUserConfig().o()) {
                if (!this.f4 && getConnectionsManager().getPauseTime() == 0 && a.w && !a.I) {
                    if (a.K != 0 && Math.abs(a.K - System.currentTimeMillis()) > 1000 && this.J2 != 1 && (this.H2 == 0 || Math.abs(System.currentTimeMillis() - this.H2) >= 55000 || this.K2)) {
                        this.J2 = (byte) 1;
                        if (this.I2 != 0) {
                            getConnectionsManager().cancelRequest(this.I2, true);
                        }
                        TLMethod_account_updateStatus tLMethod_account_updateStatus = new TLMethod_account_updateStatus();
                        tLMethod_account_updateStatus.offline = false;
                        this.I2 = getConnectionsManager().sendRequest(tLMethod_account_updateStatus, new kk7(this, (byte) 8));
                    }
                } else if (this.J2 != 2 && !this.K2 && Math.abs(System.currentTimeMillis() - getConnectionsManager().getPauseTime()) >= 2000) {
                    this.J2 = (byte) 2;
                    if (this.I2 != 0) {
                        getConnectionsManager().cancelRequest(this.I2, true);
                    }
                    TLMethod_account_updateStatus tLMethod_account_updateStatus2 = new TLMethod_account_updateStatus();
                    tLMethod_account_updateStatus2.offline = true;
                    this.I2 = getConnectionsManager().sendRequest(tLMethod_account_updateStatus2, new kk7(this, (byte) 9));
                }
                if (this.S0.m() != 0) {
                    for (int i8 = 0; i8 < this.S0.m(); i8++) {
                        long j7 = this.S0.j(i8);
                        if (Math.abs(currentTimeMillis - this.T0.valueAt(i8)) >= 1500) {
                            if (e41.a) {
                                rk4.b("QUEUE CHANNEL " + j7 + " UPDATES WAIT TIMEOUT - CHECK QUEUE");
                            }
                            V3(0, j7);
                        }
                    }
                }
                for (int i9 = 0; i9 < 3; i9++) {
                    if (a2(i9) != 0 && Math.abs(currentTimeMillis - a2(i9)) >= 1500) {
                        if (e41.a) {
                            rk4.b(i9 + " QUEUE UPDATES WAIT TIMEOUT - CHECK QUEUE");
                        }
                        f4(i9, 0);
                    }
                }
            }
            int currentTime2 = getConnectionsManager().getCurrentTime();
            if (Math.abs(System.currentTimeMillis() - this.I0) >= 5000) {
                this.I0 = System.currentTimeMillis();
                if (this.F0.m() != 0) {
                    int i10 = 0;
                    while (true) {
                        int m = this.F0.m();
                        jv6Var = this.F0;
                        if (i10 >= m) {
                            break;
                        }
                        long j8 = jv6Var.j(i10);
                        TLMethod_messages_getMessagesViews tLMethod_messages_getMessagesViews = new TLMethod_messages_getMessagesViews();
                        tLMethod_messages_getMessagesViews.peer = n1(j8);
                        tLMethod_messages_getMessagesViews.id = (ArrayList) this.F0.n(i10);
                        if (i10 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        tLMethod_messages_getMessagesViews.increment = z;
                        getConnectionsManager().sendRequest(tLMethod_messages_getMessagesViews, new rl7(this, j8, tLMethod_messages_getMessagesViews, (byte) 6));
                        i10++;
                        currentTime2 = currentTime2;
                        j5 = j5;
                    }
                    j = j5;
                    i = currentTime2;
                    jv6Var.b();
                } else {
                    j = 1000;
                    i = currentTime2;
                }
                if (this.H0 > 0) {
                    cn.g3(new cl7(this, i, (byte) 2));
                }
            } else {
                j = 1000;
                i = currentTime2;
            }
            if (!this.f0.isEmpty()) {
                ArrayList arrayList3 = null;
                for (Map.Entry entry : this.f0.entrySet()) {
                    if (((Integer) entry.getValue()).intValue() < i - 30) {
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        arrayList3.add((Long) entry.getKey());
                    }
                }
                if (arrayList3 != null) {
                    int size3 = arrayList3.size();
                    int i11 = 0;
                    while (i11 < size3) {
                        Object obj = arrayList3.get(i11);
                        i11++;
                        this.f0.remove((Long) obj);
                    }
                    cn.g3(new ml7(this, (byte) 28));
                }
            }
            if (this.v0.size() != 0) {
                int i12 = 0;
                while (i12 < this.v0.size()) {
                    long keyAt = this.v0.keyAt(i12);
                    if (this.v0.valueAt(i12) < System.currentTimeMillis() / j) {
                        this.v0.delete(keyAt);
                        i12--;
                        if (this.w0.h(keyAt) >= 0) {
                            K0(keyAt);
                        }
                    }
                    i12++;
                }
            }
            if (this.x0.size() != 0) {
                long elapsedRealtime2 = SystemClock.elapsedRealtime() / j;
                int i13 = 0;
                while (i13 < this.x0.size()) {
                    long keyAt2 = this.x0.keyAt(i13);
                    if (this.x0.valueAt(i13) < elapsedRealtime2) {
                        int h = this.w0.h(keyAt2);
                        LongSparseIntArray longSparseIntArray = this.x0;
                        if (h >= 0) {
                            longSparseIntArray.put(keyAt2, (int) (300 + elapsedRealtime2));
                        } else {
                            longSparseIntArray.delete(keyAt2);
                            i13--;
                        }
                        TLMethod_messages_getOnlines tLMethod_messages_getOnlines = new TLMethod_messages_getOnlines();
                        tLMethod_messages_getOnlines.peer = n1(-keyAt2);
                        getConnectionsManager().sendRequest(tLMethod_messages_getOnlines, new hk7(this, keyAt2, (byte) 12));
                    }
                    i13++;
                }
            }
            if (this.b0.isEmpty() && this.h0 == this.b0.size()) {
                j2 = currentTimeMillis;
                b2 = 1;
                j3 = 0;
            } else {
                ArrayList arrayList4 = new ArrayList(this.b0.keySet());
                int i14 = 0;
                byte b3 = 0;
                while (i14 < arrayList4.size()) {
                    Long l = (Long) arrayList4.get(i14);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b0.get(l);
                    if (concurrentHashMap != null) {
                        ArrayList arrayList5 = new ArrayList(concurrentHashMap.keySet());
                        int i15 = i5;
                        while (i15 < arrayList5.size()) {
                            Integer num = (Integer) arrayList5.get(i15);
                            ArrayList arrayList6 = (ArrayList) concurrentHashMap.get(num);
                            if (arrayList6 != null) {
                                int i16 = i5;
                                j4 = j6;
                                while (i16 < arrayList6.size()) {
                                    up7 up7Var = (up7) arrayList6.get(i16);
                                    if (up7Var.c instanceof TLRPC.TL_sendMessageGamePlayAction) {
                                        i3 = 30000;
                                    } else {
                                        i3 = 5900;
                                    }
                                    byte b4 = b;
                                    int i17 = i15;
                                    long j9 = currentTimeMillis;
                                    if (up7Var.a + i3 < j9) {
                                        arrayList6.remove(up7Var);
                                        i16--;
                                        b3 = b4;
                                    }
                                    i16++;
                                    b = b4;
                                    i15 = i17;
                                    currentTimeMillis = j9;
                                }
                            } else {
                                j4 = j6;
                            }
                            long j10 = currentTimeMillis;
                            byte b5 = b;
                            int i18 = i15;
                            if (arrayList6 != null && !arrayList6.isEmpty()) {
                                i2 = i18;
                            } else {
                                concurrentHashMap.remove(num);
                                arrayList5.remove(i18);
                                i2 = i18 - 1;
                            }
                            i15 = i2 + 1;
                            j6 = j4;
                            b = b5;
                            currentTimeMillis = j10;
                            i5 = 0;
                        }
                    }
                    long j11 = currentTimeMillis;
                    byte b6 = b;
                    long j12 = j6;
                    if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                        this.b0.remove(l);
                        arrayList4.remove(i14);
                        i14--;
                    }
                    i14++;
                    j6 = j12;
                    b = b6;
                    currentTimeMillis = j11;
                    i5 = 0;
                }
                j2 = currentTimeMillis;
                byte b7 = b;
                j3 = j6;
                H5();
                if (b3 != 0) {
                    b2 = b7;
                    cn.g3(new on7(this, b2));
                } else {
                    b2 = b7;
                }
            }
            if (d7c.o == b2 && Math.abs(j2 - y5) >= 60) {
                cn.g3(this.F2);
                y5 = j2;
            }
            if (getUserConfig().n0 != null && Math.abs(j2 - z5) >= 60) {
                cn.g3(this.G2);
                z5 = j2;
            }
            if (this.i2 != j3 && Math.abs(SystemClock.elapsedRealtime() - this.i2) >= 10800000) {
                PushListenerController.sendRegistrationToServer(xwa.e, xwa.f);
            }
            getLocationController().t();
            L(false);
            if (this.D2 <= getConnectionsManager().getCurrentTime() && !this.C2 && getUserConfig().o()) {
                this.C2 = true;
                getConnectionsManager().sendRequest(new TLMethod_help_getTermsOfServiceUpdate(), new kk7(this, (byte) 0));
            }
        }
    }

    public final void O() {
        h03 contactsController = getContactsController();
        contactsController.c0.clear();
        contactsController.d0.clear();
        contactsController.e0.clear();
        contactsController.i0.clear();
        contactsController.j0.clear();
        contactsController.k0.clear();
        contactsController.m0.clear();
        contactsController.l0.clear();
        contactsController.n0.clear();
        contactsController.x.clear();
        contactsController.o0.clear();
        contactsController.p0.clear();
        contactsController.f0.clear();
        contactsController.g0.clear();
        contactsController.h0.clear();
        contactsController.b = false;
        contactsController.e = false;
        contactsController.n = false;
        contactsController.h = false;
        contactsController.r = false;
        contactsController.w = "";
        contactsController.J = (byte) 0;
        contactsController.K = (byte) 0;
        contactsController.L = 0;
        Arrays.fill(contactsController.M, 0);
        contactsController.N = null;
        contactsController.O = null;
        contactsController.P = null;
        contactsController.Q = null;
        contactsController.R = null;
        contactsController.S = null;
        contactsController.T = null;
        contactsController.Y = null;
        contactsController.Z = null;
        contactsController.U = null;
        contactsController.V = null;
        Utilities.e.b(new mz2(contactsController, (byte) 4));
        MediaController.x().j();
        t48 notificationsController = getNotificationsController();
        notificationsController.w.clear();
        notificationsController.x.clear();
        notificationsController.U = false;
        t48.o0.b(new h48(notificationsController, (byte) 2));
        epa sendMessagesHelper = getSendMessagesHelper();
        sendMessagesHelper.a.clear();
        sendMessagesHelper.b.clear();
        sendMessagesHelper.c.clear();
        sendMessagesHelper.d.clear();
        sendMessagesHelper.f.b();
        sendMessagesHelper.e.clear();
        sendMessagesHelper.h.b();
        sendMessagesHelper.n.clear();
        sendMessagesHelper.r.clear();
        sendMessagesHelper.w.clear();
        sendMessagesHelper.y.clear();
        sendMessagesHelper.H.b();
        sendMessagesHelper.I.clear();
        sendMessagesHelper.J.clear();
        sendMessagesHelper.K.o();
        bfa secretChatHelper = getSecretChatHelper();
        secretChatHelper.a.clear();
        secretChatHelper.e.clear();
        secretChatHelper.b.clear();
        secretChatHelper.c.clear();
        secretChatHelper.d.clear();
        secretChatHelper.f.clear();
        secretChatHelper.h.clear();
        secretChatHelper.n = false;
        pq6 locationController = getLocationController();
        locationController.M.clear();
        locationController.N.b();
        locationController.c.b();
        locationController.K.b();
        locationController.d.b();
        pq6.s();
        Utilities.d.b(new gq6(locationController, (byte) 2));
        i57 mediaDataController = getMediaDataController();
        int i = 0;
        while (true) {
            ArrayList[] arrayListArr = mediaDataController.j0;
            if (i >= arrayListArr.length) {
                break;
            }
            ArrayList arrayList = arrayListArr[i];
            if (arrayList != null) {
                arrayList.clear();
            }
            mediaDataController.k0[i] = false;
            mediaDataController.l0[i] = false;
            i++;
        }
        for (int i2 = 0; i2 < 4; i2++) {
            mediaDataController.b0[i2] = 0;
            mediaDataController.c0[i2] = 0;
            mediaDataController.K[i2].clear();
            mediaDataController.Z[i2] = false;
            mediaDataController.a0[i2] = false;
        }
        mediaDataController.t1.b();
        int[] iArr = mediaDataController.u0;
        iArr[0] = 0;
        long[] jArr = mediaDataController.t0;
        jArr[0] = 0;
        iArr[1] = 0;
        jArr[1] = 0;
        mediaDataController.h0.clear();
        mediaDataController.i0.clear();
        mediaDataController.g0.b();
        mediaDataController.x0[0].b();
        mediaDataController.w0[0].clear();
        mediaDataController.x0[1].b();
        mediaDataController.w0[1].clear();
        mediaDataController.y0[0].clear();
        mediaDataController.y0[1].clear();
        mediaDataController.m0.clear();
        mediaDataController.M.b();
        mediaDataController.N.b();
        mediaDataController.R.clear();
        mediaDataController.U.clear();
        mediaDataController.V.b();
        mediaDataController.W.clear();
        boolean[] zArr = mediaDataController.A0;
        zArr[0] = false;
        boolean[] zArr2 = mediaDataController.B0;
        zArr2[0] = false;
        zArr[1] = false;
        zArr2[1] = false;
        mediaDataController.n0 = false;
        mediaDataController.o0 = false;
        mediaDataController.F1.clear();
        if (Build.VERSION.SDK_INT >= 25) {
            Utilities.e.b(new sy6((byte) 2));
        }
        mediaDataController.e0.clear();
        mediaDataController.r1 = false;
        mediaDataController.q1 = false;
        mediaDataController.m1.clear();
        mediaDataController.n1.clear();
        mediaDataController.o1.clear();
        mediaDataController.p1.clear();
        cn.g3(new i27(mediaDataController, (byte) 5));
        mediaDataController.x1.b();
        mediaDataController.y1.b();
        mediaDataController.z1.edit().clear().apply();
        mediaDataController.u1.b();
        mediaDataController.l().edit().clear().apply();
        mediaDataController.B1.clear();
        mediaDataController.D1.clear();
        mediaDataController.E1.b();
        getColorPalette().a();
        this.o4.i();
        J1().a();
        c cVar = c.U[this.currentAccount];
        if (cVar != null) {
            lf5.A(cVar.N);
            cVar.K.clear();
            cVar.R.clear();
            WalletEngine2 walletEngine2 = cVar.b;
            if (walletEngine2 != null) {
                walletEngine2.close();
                cVar.b = null;
                cVar.d = null;
            }
            pe5 pe5Var = cVar.o;
            if (pe5Var != null) {
                pe5Var.b();
            }
            int i3 = cVar.a;
            if (cVar.D >= 0) {
                ConnectionsManager.getInstance(i3).cancelRequest(cVar.D, true);
                cVar.D = -1;
            }
            if (cVar.E >= 0) {
                ConnectionsManager.getInstance(i3).cancelRequest(cVar.E, true);
                cVar.E = -1;
            }
            if (cVar.F >= 0) {
                ConnectionsManager.getInstance(i3).cancelRequest(cVar.F, true);
                cVar.F = -1;
            }
            cVar.y0();
            cVar.H.clear();
            vf5 vf5Var = cVar.t;
            if (vf5Var != null) {
                vf5Var.h();
                cVar.t = null;
            }
            cn.r(cVar.I);
            cn.r(cVar.J);
            synchronized (c.class) {
                if (c.U[cVar.a] == cVar) {
                    c.U[cVar.a] = null;
                }
            }
        }
        int i4 = this.currentAccount;
        hf5 hf5Var = hf5.s[i4];
        if (hf5Var != null) {
            int i5 = hf5Var.a;
            if (hf5Var.e >= 0) {
                ConnectionsManager.getInstance(i5).cancelRequest(hf5Var.e, true);
                hf5Var.e = -1;
            }
            hf5Var.b();
            cn.r(hf5Var.h);
            cn.r(hf5Var.i);
            hf5Var.g = -1;
            hf5Var.f = null;
            hf5Var.m = -1L;
            hf5Var.j = 0;
            hf5Var.l = false;
            hf5Var.b = null;
            hf5Var.c = 0L;
            hf5Var.d = 0L;
            hf5Var.k = 0;
            hf5Var.q.clear();
            hf5.l(i5).edit().clear().apply();
        }
        hf5.l(i4).edit().clear().apply();
        uob uobVar = this.j0;
        if (uobVar != null) {
            uobVar.p();
        }
        rsc rscVar = this.l0;
        if (rscVar != null) {
            rscVar.a();
        }
        Utilities.d.b(new f3b(k3b.n(this.currentAccount), (byte) 0));
        this.s3 = false;
        eq3.J4[this.currentAccount] = false;
        this.c4.edit().clear().commit();
        this.e4.edit().putLong("lastGifLoadTime", 0L).putLong("lastStickersLoadTime", 0L).putLong("lastStickersLoadTimeMask", 0L).putLong("lastStickersLoadTimeFavs", 0L).commit();
        jz6.i(this.d4.edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("gifhint"), "reminderhint", "soundHint", "dcDomainName2", "webFileDatacenterId").remove("themehint").remove("showFiltersTooltip").remove("transcribeButtonPressed").commit();
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("shortcut_widget", 0);
        SharedPreferences.Editor editor = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        AppWidgetManager appWidgetManager = null;
        for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
            String key = entry.getKey();
            if (key.startsWith("account") && ((Integer) entry.getValue()).intValue() == this.currentAccount) {
                Integer z = Utilities.z(key);
                int intValue = z.intValue();
                if (editor == null) {
                    editor = sharedPreferences.edit();
                    appWidgetManager = AppWidgetManager.getInstance(a.b);
                }
                editor.putBoolean("deleted" + intValue, true);
                if (sharedPreferences.getInt("type" + intValue, 0) == 0) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(z);
                } else {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(z);
                }
            }
        }
        if (editor != null) {
            editor.commit();
        }
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                ChatsWidgetProvider.a(a.b, appWidgetManager, ((Integer) arrayList2.get(i6)).intValue());
            }
        }
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                ContactsWidgetProvider.a(a.b, appWidgetManager, ((Integer) arrayList3.get(i7)).intValue());
            }
        }
        this.H1.b();
        this.I1.b();
        this.J1.b();
        this.K1.b();
        this.L1.b();
        this.B1.clear();
        this.C1.b();
        this.D1.clear();
        this.E1.b();
        this.F1.clear();
        this.G1.b();
        this.y1.b();
        this.z1.b();
        this.A1.b();
        this.W.b();
        this.U.clear();
        this.m2.clear();
        this.V.clear();
        this.r.b();
        this.g1.b();
        this.h1.b();
        this.h.clear();
        this.r1.clear();
        this.j1.b();
        this.w.clear();
        this.x.b();
        this.Q4.clear();
        this.P4.clear();
        this.S4.b();
        this.R4.clear();
        this.n.clear();
        this.x1.clear();
        this.F0.b();
        this.G0.b();
        this.H0 = 0;
        this.I.clear();
        this.H.clear();
        this.w4.clear();
        this.v4.clear();
        this.y.clear();
        this.R = Integer.MAX_VALUE;
        this.S = false;
        this.T.clear();
        this.J.clear();
        this.K.clear();
        this.L.clear();
        this.M.clear();
        this.P.clear();
        this.N.clear();
        this.O.clear();
        this.a0.clear();
        this.Y.b();
        this.v1.b();
        this.w1.clear();
        this.d.clear();
        this.e.clear();
        this.Q2 = null;
        this.b5.b();
        this.c5.clear();
        this.b.clear();
        this.X.b();
        this.Z.clear();
        this.b0.clear();
        this.c0.b();
        this.d0.b();
        this.f0.clear();
        this.p0.b();
        this.z0.b();
        this.A0.b();
        this.h0 = 0;
        ip7[] ip7VarArr = this.Q;
        ip7VarArr[1] = null;
        ip7VarArr[0] = null;
        this.L0.clear();
        this.O0.clear();
        this.P0 = false;
        this.R0.clear();
        this.Q0 = false;
        this.f4 = false;
        Utilities.d.b(new on7(this, (byte) 15));
        this.s0.clear();
        this.t0.clear();
        this.u0.clear();
        this.C0.clear();
        int i8 = 0;
        while (true) {
            jv6[] jv6VarArr = this.e0;
            if (i8 >= jv6VarArr.length) {
                break;
            }
            jv6 jv6Var = jv6VarArr[i8];
            if (jv6Var != null) {
                jv6Var.b();
            }
            i8++;
        }
        this.m1.clear();
        this.n1.clear();
        this.o1.clear();
        this.M1.b();
        this.q1.clear();
        this.s1.clear();
        this.t1.clear();
        this.u1.clear();
        this.W1 = false;
        this.X1.clear();
        this.Y1.clear();
        this.Z1.clear();
        this.a2.clear();
        this.C2 = false;
        this.D2 = 0;
        this.r2 = 0;
        this.s2 = false;
        this.b2 = false;
        this.S1 = 0;
        this.T1 = null;
        this.U1 = null;
        this.R1 = false;
        this.B0 = false;
        this.D0 = -1;
        this.E0 = false;
        this.g2 = false;
        this.f2 = false;
        this.j2 = false;
        this.H2 = 0L;
        this.K2 = false;
        this.h2 = false;
        this.e2 = true;
        this.L2 = null;
        this.O2 = null;
        this.P2 = null;
        this.N2.clear();
        this.W0.b();
        this.I2 = 0;
        this.J2 = (byte) 0;
        Utilities.d.b(new on7(this, (byte) 16));
        if (this.V1 != null) {
            Utilities.d.a(this.V1);
            this.V1 = null;
        }
        h();
        cn.g3(new on7(this, (byte) 17));
    }

    public final TLRPC.Chat O0(Long l) {
        return (TLRPC.Chat) this.b.get(l);
    }

    public final TLRPC.TL_channels_sendAsPeers O1(long j) {
        return P1(j, false);
    }

    public final void O3(org.telegram.tgnet.TLRPC.User r8, org.telegram.tgnet.TLRPC.Chat r9, org.telegram.ui.ActionBar.e r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq7.O3(org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.ui.ActionBar.e, int):void");
    }

    public final void O4(c7c c7cVar, b7c b7cVar, boolean z, boolean z2) {
        TLRPC.TL_theme tL_theme;
        if (b7cVar != null) {
            tL_theme = b7cVar.r;
        } else {
            tL_theme = c7cVar.J;
        }
        if (tL_theme != null) {
            TLMethod_account_saveTheme tLMethod_account_saveTheme = new TLMethod_account_saveTheme();
            TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
            tL_inputTheme.id = tL_theme.id;
            tL_inputTheme.access_hash = tL_theme.access_hash;
            tLMethod_account_saveTheme.theme = tL_inputTheme;
            tLMethod_account_saveTheme.unsave = z2;
            getConnectionsManager().sendRequest(tLMethod_account_saveTheme, new jj2((byte) 0));
            getConnectionsManager().resumeNetworkMaybe();
        }
        if (!z2) {
            l2(c7cVar, b7cVar, z);
        }
    }

    public final void O5(String str, TLObject tLObject, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            ConcurrentHashMap concurrentHashMap = this.e;
            concurrentHashMap.remove(str);
            if (z) {
                concurrentHashMap.put(str.toLowerCase(), tLObject);
            }
        }
    }

    public final void P(vp7 vp7Var) {
        TLMethod_messages_readHistory tLMethod_messages_readHistory;
        if (vp7Var.b != 0 && vp7Var.c == 0) {
            TLMethod_messages_readDiscussion tLMethod_messages_readDiscussion = new TLMethod_messages_readDiscussion();
            tLMethod_messages_readDiscussion.msg_id = (int) vp7Var.b;
            tLMethod_messages_readDiscussion.peer = n1(vp7Var.a);
            tLMethod_messages_readDiscussion.read_max_id = vp7Var.d;
            getConnectionsManager().sendRequest(tLMethod_messages_readDiscussion, new jj2((byte) 0));
            return;
        }
        boolean B = im3.B(vp7Var.a);
        long j = vp7Var.a;
        if (!B) {
            TLRPC.InputPeer n1 = n1(j);
            if (vp7Var.c != 0) {
                TLMethod_messages_readSavedHistory tLMethod_messages_readSavedHistory = new TLMethod_messages_readSavedHistory();
                tLMethod_messages_readSavedHistory.parent_peer = n1(vp7Var.a);
                tLMethod_messages_readSavedHistory.peer = n1(vp7Var.c);
                tLMethod_messages_readSavedHistory.max_id = vp7Var.d;
                tLMethod_messages_readHistory = tLMethod_messages_readSavedHistory;
            } else if (n1 instanceof TLRPC.TL_inputPeerChannel) {
                TLMethod_channels_readHistory tLMethod_channels_readHistory = new TLMethod_channels_readHistory();
                tLMethod_channels_readHistory.channel = j1(-vp7Var.a);
                tLMethod_channels_readHistory.max_id = vp7Var.d;
                tLMethod_messages_readHistory = tLMethod_channels_readHistory;
            } else {
                TLMethod_messages_readHistory tLMethod_messages_readHistory2 = new TLMethod_messages_readHistory();
                tLMethod_messages_readHistory2.peer = n1;
                tLMethod_messages_readHistory2.max_id = vp7Var.d;
                tLMethod_messages_readHistory = tLMethod_messages_readHistory2;
            }
            getConnectionsManager().sendRequest(tLMethod_messages_readHistory, new kk7(this, (byte) 25));
            return;
        }
        TLRPC.EncryptedChat c1 = c1(Integer.valueOf((int) (j & 4294967295L)));
        byte[] bArr = c1.auth_key;
        if (bArr != null && bArr.length > 1 && (c1 instanceof TLRPC.TL_encryptedChat)) {
            TLMethod_messages_readEncryptedHistory tLMethod_messages_readEncryptedHistory = new TLMethod_messages_readEncryptedHistory();
            TLRPC.TL_inputEncryptedChat tL_inputEncryptedChat = new TLRPC.TL_inputEncryptedChat();
            tLMethod_messages_readEncryptedHistory.peer = tL_inputEncryptedChat;
            tL_inputEncryptedChat.chat_id = c1.id;
            tL_inputEncryptedChat.access_hash = c1.access_hash;
            tLMethod_messages_readEncryptedHistory.max_date = vp7Var.e;
            getConnectionsManager().sendRequest(tLMethod_messages_readEncryptedHistory, new jj2((byte) 0));
        }
    }

    public final TLRPC.ChatFull P0(long j) {
        return (TLRPC.ChatFull) this.h1.f(j);
    }

    public final TLRPC.TL_channels_sendAsPeers P1(long j, boolean z) {
        jv6 jv6Var;
        TLRPC.Chat O0;
        if (z) {
            jv6Var = this.A1;
        } else {
            jv6Var = this.z1;
        }
        jv6 jv6Var2 = jv6Var;
        yp7 yp7Var = (yp7) jv6Var2.f(j);
        if (yp7Var != null) {
            return yp7Var.a;
        }
        if (!z && ((O0 = O0(Long.valueOf(-j))) == null || !fh2.k(O0))) {
            return null;
        }
        ?? obj = new Object();
        jv6Var2.k(j, obj);
        TLMethod_channels_getSendAs tLMethod_channels_getSendAs = new TLMethod_channels_getSendAs();
        tLMethod_channels_getSendAs.peer = n1(j);
        tLMethod_channels_getSendAs.for_live_stories = z;
        getConnectionsManager().sendRequest(tLMethod_channels_getSendAs, new nv0(this, jv6Var2, j, (yp7) obj, z));
        return null;
    }

    public final boolean P2(long j) {
        String str = "dialog_bar_vis3" + j;
        SharedPreferences sharedPreferences = this.c4;
        if (sharedPreferences.getInt(str, 0) != 2 || (!jz6.x("dialog_bar_report", j, sharedPreferences, false) && !jz6.x("dialog_bar_block", j, sharedPreferences, false))) {
            return false;
        }
        return true;
    }

    public final void P3(int i) {
        boolean z;
        ArrayList arrayList;
        TLRPC.User f;
        if (i == 1) {
            Context context = a.b;
            int i2 = this.currentAccount;
            long e = getUserConfig().e();
            if (e == 0) {
                Object obj = lf5.g;
            } else {
                synchronized (lf5.g) {
                    ArrayList o = lf5.o(context, e);
                    int size = o.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = o.get(i3);
                        i3++;
                        new lf5(i2, context, (String) obj2).C();
                    }
                }
            }
            if (getUserConfig().d && xwa.f.length() == 0) {
                TLMethod_account_unregisterDevice tLMethod_account_unregisterDevice = new TLMethod_account_unregisterDevice();
                tLMethod_account_unregisterDevice.token = xwa.f;
                tLMethod_account_unregisterDevice.token_type = xwa.e;
                for (int i4 = 0; i4 < 4; i4++) {
                    yuc h = yuc.h(i4);
                    if (i4 != this.currentAccount && h.o()) {
                        tLMethod_account_unregisterDevice.other_uids.add(Long.valueOf(h.e()));
                    }
                }
                getConnectionsManager().sendRequest(tLMethod_account_unregisterDevice, new jj2((byte) 0));
            }
            TLMethod_auth_logOut tLMethod_auth_logOut = new TLMethod_auth_logOut();
            ConnectionsManager connectionsManager = getConnectionsManager();
            k3b n = k3b.n(this.currentAccount);
            Utilities.d.b(new r47(n, n.R.f(), new td7(connectionsManager, tLMethod_auth_logOut, (byte) 24), (byte) 25));
        } else {
            ConnectionsManager connectionsManager2 = getConnectionsManager();
            if (i == 2) {
                z = true;
            } else {
                z = false;
            }
            connectionsManager2.cleanup(z);
        }
        getUserConfig().b();
        si4.a(si4.k.e(this.currentAccount, 0, 0, false));
        fmf.a(this.currentAccount);
        ArrayList arrayList2 = (ArrayList) getNotificationCenter().a.get(v28.J2);
        if (arrayList2 == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(arrayList2.size());
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                r28 r28Var = (r28) arrayList2.get(i5);
                if (r28Var instanceof u28) {
                    r28Var = (r28) ((u28) r28Var).b.get();
                }
                if (r28Var != null) {
                    arrayList.add(r28Var);
                }
            }
        }
        if (arrayList != null) {
            int size2 = arrayList.size();
            for (int i6 = 0; i6 < size2; i6++) {
                if (arrayList.get(i6) instanceof LaunchActivity) {
                    break;
                }
            }
        }
        if (yuc.w0 == this.currentAccount) {
            int i7 = 0;
            while (true) {
                if (i7 < 4) {
                    if (yuc.h(i7).o()) {
                        break;
                    }
                    i7++;
                } else {
                    i7 = -1;
                    break;
                }
            }
            if (i7 != -1) {
                yuc.w0 = i7;
                yuc.h(0).u(false);
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null) {
                    launchActivity.K();
                }
            }
        }
        getNotificationCenter().k(v28.J2, new Object[0]);
        qs7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new rr7(messagesStorage, false, (byte) 1));
        O();
        h03 contactsController = getContactsController();
        contactsController.getClass();
        try {
            contactsController.a = null;
            AccountManager accountManager = AccountManager.get(a.b);
            Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
            for (int i8 = 0; i8 < accountsByType.length; i8++) {
                Account account = accountsByType[i8];
                int i9 = 0;
                while (true) {
                    if (i9 < 4) {
                        if (yuc.h(i9).f() != null) {
                            if (!account.name.equals("" + f.id)) {
                            }
                        }
                        i9++;
                    } else {
                        try {
                            accountManager.removeAccount(accountsByType[i8], null, null);
                            break;
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void P4(defpackage.c7c r20, defpackage.b7c r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq7.P4(c7c, b7c):void");
    }

    public final void P5(boolean z, boolean z2) {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        if (tL_webBrowserSettings != null) {
            tL_webBrowserSettings.open_external_browser = z;
            tL_webBrowserSettings.display_close_button = z2;
            k5(tL_webBrowserSettings);
        }
        TLMethod_account_updateWebBrowserSettings tLMethod_account_updateWebBrowserSettings = new TLMethod_account_updateWebBrowserSettings();
        tLMethod_account_updateWebBrowserSettings.open_external_browser = z;
        tLMethod_account_updateWebBrowserSettings.display_close_button = z2;
        getConnectionsManager().sendRequestTyped(tLMethod_account_updateWebBrowserSettings, new oc((byte) 0), new il7(this, (byte) 1));
    }

    public final void Q(Activity activity, TLRPC.Chat chat, e eVar, hs7 hs7Var) {
        ef efVar;
        TLMethod_channels_convertToGigagroup tLMethod_channels_convertToGigagroup = new TLMethod_channels_convertToGigagroup();
        tLMethod_channels_convertToGigagroup.channel = k1(chat);
        if (activity != null) {
            efVar = new ef(3, null, activity);
        } else {
            efVar = null;
        }
        int sendRequest = getConnectionsManager().sendRequest(tLMethod_channels_convertToGigagroup, new kq0(this, activity, efVar, hs7Var, eVar, tLMethod_channels_convertToGigagroup, (byte) 3));
        if (efVar != null) {
            efVar.setOnCancelListener(new tm7(this, sendRequest, (byte) 1));
            try {
                efVar.r(400L);
            } catch (Exception unused) {
            }
        }
    }

    public final int Q0(long j) {
        TLRPC.ChatFull P0 = w1(this.currentAccount).P0(-j);
        if (P0 != null && (!(P0 instanceof TLRPC.TL_chatFull) ? (P0.flags2 & 8192) != 0 : (P0.flags & 1048576) != 0)) {
            return P0.reactions_limit;
        }
        return this.r4.y3.f();
    }

    public final long Q1(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i > 0) {
            if (j == getUserConfig().e()) {
                return 0L;
            }
            TLRPC.UserFull c2 = c2(j);
            if (c2 != null) {
                return c2.send_paid_messages_stars;
            }
            TLRPC.User b2 = b2(Long.valueOf(j));
            if (b2 != null && b2.send_paid_messages_stars > 0) {
                return im3.j(T2(b2.id));
            }
        } else if (i < 0) {
            long j2 = -j;
            TLRPC.Chat O0 = O0(Long.valueOf(j2));
            if (fh2.N(O0)) {
                return 0L;
            }
            if (fh2.p0(O0) && fh2.A(this.currentAccount, O0, 24)) {
                return 0L;
            }
            TLRPC.ChatFull P0 = P0(j2);
            if (P0 != null) {
                return P0.send_paid_messages_stars;
            }
            if (O0 != null) {
                return O0.send_paid_messages_stars;
            }
        }
        return 0L;
    }

    public final boolean Q2() {
        return !"disabled".equals(this.r4.Z2.f);
    }

    public final boolean Q3(long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        TLRPC.InputPeer inputPeer2;
        NativeByteBuffer nativeByteBuffer;
        long A;
        TLRPC.Dialog dialog = (TLRPC.Dialog) this.W.f(j);
        if (dialog != null) {
            if (dialog.pinned == z) {
                return true;
            }
            int i = dialog.folder_id;
            ArrayList Y0 = Y0(i);
            dialog.pinned = z;
            if (z) {
                int i2 = 0;
                for (int i3 = 0; i3 < Y0.size(); i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) Y0.get(i3);
                    if (!(dialog2 instanceof TLRPC.TL_dialogFolder)) {
                        if (!dialog2.pinned) {
                            if (dialog2.id != this.x2) {
                                break;
                            }
                        } else {
                            i2 = Math.max(dialog2.pinnedNum, i2);
                        }
                    }
                }
                dialog.pinnedNum = i2 + 1;
            } else {
                dialog.pinnedNum = 0;
            }
            NativeByteBuffer nativeByteBuffer2 = null;
            n5(null);
            if (!z && !Y0.isEmpty() && y50.g(1, Y0) == dialog && !this.Z1.get(i)) {
                pl4.v(1, Y0);
            }
            getNotificationCenter().k(v28.r, new Object[0]);
            if (!im3.B(j) && j2 != -1) {
                TLMethod_messages_toggleDialogPin tLMethod_messages_toggleDialogPin = new TLMethod_messages_toggleDialogPin();
                tLMethod_messages_toggleDialogPin.pinned = z;
                if (inputPeer == null) {
                    inputPeer2 = n1(j);
                } else {
                    inputPeer2 = inputPeer;
                }
                if (!(inputPeer2 instanceof TLRPC.TL_inputPeerEmpty)) {
                    TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                    tL_inputDialogPeer.peer = inputPeer2;
                    tLMethod_messages_toggleDialogPin.peer = tL_inputDialogPeer;
                    if (j2 == 0) {
                        try {
                            nativeByteBuffer = new NativeByteBuffer(inputPeer2.getObjectSize() + 16);
                        } catch (Exception e) {
                            e = e;
                        }
                        try {
                            nativeByteBuffer.writeInt32(4);
                            nativeByteBuffer.writeInt64(j);
                            nativeByteBuffer.writeBool(z);
                            inputPeer2.serializeToStream(nativeByteBuffer);
                        } catch (Exception e2) {
                            e = e2;
                            nativeByteBuffer2 = nativeByteBuffer;
                            rk4.g(e, true);
                            nativeByteBuffer = nativeByteBuffer2;
                            A = getMessagesStorage().A(nativeByteBuffer);
                            getConnectionsManager().sendRequest(tLMethod_messages_toggleDialogPin, new hk7(this, A, (byte) 9));
                            qs7 messagesStorage = getMessagesStorage();
                            messagesStorage.a.b(new tq7(messagesStorage, dialog.pinnedNum, j, (byte) 3));
                            return true;
                        }
                        A = getMessagesStorage().A(nativeByteBuffer);
                    } else {
                        A = j2;
                    }
                    getConnectionsManager().sendRequest(tLMethod_messages_toggleDialogPin, new hk7(this, A, (byte) 9));
                }
            }
            qs7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new tq7(messagesStorage2, dialog.pinnedNum, j, (byte) 3));
            return true;
        }
        return false;
    }

    public final void Q4() {
        StringBuilder sb = new StringBuilder();
        Iterator it = this.u4.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(num);
        }
        this.d4.edit().putString("unreadOnlyFilters", sb.toString()).apply();
    }

    public final void R(Context context, long j, e eVar, ks7 ks7Var, je2 je2Var) {
        ef efVar;
        TLMethod_messages_migrateChat tLMethod_messages_migrateChat = new TLMethod_messages_migrateChat();
        tLMethod_messages_migrateChat.chat_id = j;
        if (context != null) {
            efVar = new ef(3, null, context);
        } else {
            efVar = null;
        }
        int sendRequest = getConnectionsManager().sendRequest(tLMethod_messages_migrateChat, new sm7(this, context, efVar, ks7Var, j, je2Var, eVar, tLMethod_messages_migrateChat));
        if (efVar != null) {
            efVar.setOnCancelListener(new tm7(this, sendRequest, (byte) 0));
            try {
                efVar.show();
            } catch (Exception unused) {
            }
        }
    }

    public final gp7 R0(long j) {
        LongSparseArray longSparseArray = this.p5;
        gp7 gp7Var = (gp7) longSparseArray.get(j);
        if (gp7Var == null) {
            gp7 gp7Var2 = new gp7(this.currentAccount, j);
            longSparseArray.put(j, gp7Var2);
            return gp7Var2;
        }
        return gp7Var;
    }

    public final zp7 R1(long j) {
        jv6 jv6Var = this.y1;
        zp7 zp7Var = (zp7) jv6Var.f(j);
        if (zp7Var != null && (zp7Var.d || Math.abs(SystemClock.elapsedRealtime() - zp7Var.c) <= 300000)) {
            return zp7Var;
        }
        if (j >= 0 ? !lvc.v(b2(Long.valueOf(j))) : !fh2.T(O0(Long.valueOf(-j)))) {
            return null;
        }
        ?? obj = new Object();
        obj.d = true;
        jv6Var.k(j, obj);
        TLMethod_messages_getSponsoredMessages tLMethod_messages_getSponsoredMessages = new TLMethod_messages_getSponsoredMessages();
        tLMethod_messages_getSponsoredMessages.peer = n1(j);
        getConnectionsManager().sendRequest(tLMethod_messages_getSponsoredMessages, new rl7(this, j, (Object) obj, (byte) 0));
        return null;
    }

    public final boolean R2() {
        return !"disabled".equals(this.r4.Y2.f);
    }

    public final void R3(TLRPC.Chat chat, TLRPC.User user, int i, boolean z, boolean z2, boolean z3) {
        long j;
        if (chat == null && user == null) {
            return;
        }
        TLMethod_messages_updatePinnedMessage tLMethod_messages_updatePinnedMessage = new TLMethod_messages_updatePinnedMessage();
        if (chat != null) {
            j = -chat.id;
        } else {
            j = user.id;
        }
        tLMethod_messages_updatePinnedMessage.peer = n1(j);
        tLMethod_messages_updatePinnedMessage.id = i;
        tLMethod_messages_updatePinnedMessage.unpin = z;
        tLMethod_messages_updatePinnedMessage.silent = !z3;
        tLMethod_messages_updatePinnedMessage.pm_oneside = z2;
        getConnectionsManager().sendRequest(tLMethod_messages_updatePinnedMessage, new wn7(this, i, chat, user, z));
    }

    public final void R4(java.io.File r9, defpackage.y6c r10, boolean r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq7.R4(java.io.File, y6c, boolean, long):void");
    }

    public final int S(String str, ArrayList arrayList, String str2, int i, boolean z, Location location, String str3, int i2, e eVar) {
        boolean z2 = false;
        if (i == 0 && !z) {
            TLMethod_messages_createChat tLMethod_messages_createChat = new TLMethod_messages_createChat();
            tLMethod_messages_createChat.title = str;
            if (i2 >= 0) {
                tLMethod_messages_createChat.ttl_period = i2;
                tLMethod_messages_createChat.flags |= 1;
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.User b2 = b2((Long) arrayList.get(i3));
                if (b2 != null) {
                    tLMethod_messages_createChat.users.add(u1(b2));
                }
            }
            return getConnectionsManager().sendRequest(tLMethod_messages_createChat, new vi5(this, eVar, tLMethod_messages_createChat, (byte) 16), 2);
        } else if (!z && i != 2 && i != 4 && i != 5) {
            return 0;
        } else {
            TLMethod_channels_createChannel tLMethod_channels_createChannel = new TLMethod_channels_createChannel();
            tLMethod_channels_createChannel.title = str;
            if (str2 == null) {
                str2 = "";
            }
            tLMethod_channels_createChannel.about = str2;
            tLMethod_channels_createChannel.for_import = z;
            if (!z && i != 4 && i != 5) {
                tLMethod_channels_createChannel.broadcast = true;
            } else {
                tLMethod_channels_createChannel.megagroup = true;
            }
            if (i == 5) {
                z2 = true;
            }
            tLMethod_channels_createChannel.forum = z2;
            if (location != null) {
                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                tLMethod_channels_createChannel.geo_point = tL_inputGeoPoint;
                tL_inputGeoPoint.lat = location.getLatitude();
                tLMethod_channels_createChannel.geo_point._long = location.getLongitude();
                tLMethod_channels_createChannel.address = str3;
                tLMethod_channels_createChannel.flags |= 4;
            }
            return getConnectionsManager().sendRequest(tLMethod_channels_createChannel, new vi5(this, eVar, tLMethod_channels_createChannel, (byte) 17), 2);
        }
    }

    public final ln6 S0(long j) {
        TLRPC.Chat O0;
        ?? obj = new Object();
        ArrayList arrayList = (ArrayList) this.x.f(j);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
                long j2 = dialog.id;
                boolean z = true;
                if (j2 < 0 && (O0 = O0(Long.valueOf(-j2))) != null && (O0.forum || (O0.monoforum && fh2.A(this.currentAccount, O0, 24)))) {
                    w1(this.currentAccount).m4.i(O0.id);
                    int i2 = obj.a;
                    int[] iArr = gic.w;
                    int i3 = iArr[0];
                    obj.a = i2 + i3;
                    obj.b += iArr[1];
                    obj.c += iArr[2];
                    obj.d += iArr[4];
                    boolean z2 = obj.e;
                    if (!z2 && i3 > 0) {
                        if (iArr[3] == 0) {
                            z = false;
                        }
                        obj.e = z2 | z;
                    }
                } else {
                    int i4 = obj.a;
                    int i5 = dialog.unread_count;
                    obj.a = i4 + i5;
                    obj.b += dialog.unread_mentions_count;
                    obj.c += dialog.unread_reactions_count;
                    obj.d += dialog.unread_poll_votes_count;
                    boolean z3 = obj.e;
                    if (!z3 && i5 > 0) {
                        obj.e = z3 | (!t2(dialog.id, 0L, null));
                    }
                }
            }
        }
        return obj;
    }

    public final uob S1() {
        uob uobVar = this.j0;
        if (uobVar != null) {
            return uobVar;
        }
        synchronized (D5[this.currentAccount]) {
            uob uobVar2 = this.j0;
            if (uobVar2 != null) {
                return uobVar2;
            }
            uob uobVar3 = new uob(this.currentAccount);
            this.j0 = uobVar3;
            return uobVar3;
        }
    }

    public final boolean S2(long j) {
        if (j != 0 && !im3.B(j) && j != getUserConfig().e()) {
            String str = "dialog_bar_vis3" + j;
            SharedPreferences sharedPreferences = this.c4;
            if (sharedPreferences.getInt(str, 0) == 2 && jz6.x("dialog_bar_report", j, sharedPreferences, false) && !jz6.x("dialog_bar_replied", j, sharedPreferences, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean S3() {
        if (this.r4.p3.f && !getUserConfig().p()) {
            return true;
        }
        return false;
    }

    public final void S4(String str, TLRPC.User user) {
        if (user == null) {
            return;
        }
        TLMethod_messages_startBot tLMethod_messages_startBot = new TLMethod_messages_startBot();
        tLMethod_messages_startBot.bot = u1(user);
        tLMethod_messages_startBot.peer = n1(user.id);
        tLMethod_messages_startBot.start_param = str;
        tLMethod_messages_startBot.random_id = Utilities.b.nextLong();
        getConnectionsManager().sendRequest(tLMethod_messages_startBot, new kk7(this, (byte) 18));
    }

    public final long T(int i, long j) {
        NativeByteBuffer nativeByteBuffer;
        NativeByteBuffer nativeByteBuffer2 = null;
        try {
            nativeByteBuffer = new NativeByteBuffer(16);
        } catch (Exception e) {
            e = e;
        }
        try {
            nativeByteBuffer.writeInt32(102);
            nativeByteBuffer.writeInt64(j);
            nativeByteBuffer.writeInt32(i);
        } catch (Exception e2) {
            e = e2;
            nativeByteBuffer2 = nativeByteBuffer;
            rk4.g(e, true);
            nativeByteBuffer = nativeByteBuffer2;
            return getMessagesStorage().A(nativeByteBuffer);
        }
        return getMessagesStorage().A(nativeByteBuffer);
    }

    public final void T0(cxc cxcVar) {
        if (this.k5 != null && System.currentTimeMillis() - this.j5 < 3600000) {
            if (cxcVar != null) {
                cxcVar.a(this.k5);
                return;
            }
            return;
        }
        ArrayList arrayList = this.i5;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.i5 = arrayList;
        }
        if (cxcVar != null) {
            arrayList.add(cxcVar);
        }
        if (this.h5) {
            return;
        }
        this.h5 = true;
        getConnectionsManager().sendRequest(new TLMethod_account_getContentSettings(), new kk7(this, (byte) 22));
    }

    public final TL_account.RequirementToContact T2(long j) {
        if (!getUserConfig().p() && getUserConfig().e() != j) {
            TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) this.b5.f(j);
            if (requirementToContact != null) {
                return requirementToContact;
            }
            TLRPC.User b2 = b2(Long.valueOf(j));
            if (b2 == null || b2.contact_require_premium || b2.send_paid_messages_stars != 0) {
                TLRPC.UserFull c2 = c2(j);
                if (c2 != null) {
                    return lvc.q(c2);
                }
                s1(j);
                this.c5.add(Long.valueOf(j));
                ml7 ml7Var = this.d5;
                cn.r(ml7Var);
                cn.h3(ml7Var, 60L);
            }
        }
        return null;
    }

    public final boolean T3() {
        return this.r4.p3.f;
    }

    public final void T4(final TLMethod tLMethod, final ArrayList arrayList, final TLRPC.TL_messages_dialogs tL_messages_dialogs, final TLRPC.TL_messages_dialogs tL_messages_dialogs2, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final SparseArray sparseArray, final ArrayList arrayList5, final HashMap hashMap, final HashSet hashSet, final Runnable runnable) {
        getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z = tLObject instanceof TLRPC.TL_messages_chats;
                final ArrayList arrayList6 = arrayList3;
                final ArrayList arrayList7 = arrayList2;
                final TLRPC.TL_messages_dialogs tL_messages_dialogs3 = tL_messages_dialogs;
                final TLRPC.TL_messages_dialogs tL_messages_dialogs4 = tL_messages_dialogs2;
                if (z) {
                    arrayList6.addAll(((TLRPC.TL_messages_chats) tLObject).chats);
                } else if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        arrayList7.add((TLRPC.User) vector.objects.get(i));
                    }
                } else if (tLObject instanceof TLRPC.TL_messages_peerDialogs) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    tL_messages_dialogs3.dialogs.addAll(tL_messages_peerDialogs.dialogs);
                    tL_messages_dialogs3.messages.addAll(tL_messages_peerDialogs.messages);
                    tL_messages_dialogs4.dialogs.addAll(tL_messages_peerDialogs.dialogs);
                    tL_messages_dialogs4.messages.addAll(tL_messages_peerDialogs.messages);
                    arrayList7.addAll(tL_messages_peerDialogs.users);
                    arrayList6.addAll(tL_messages_peerDialogs.chats);
                }
                ArrayList arrayList8 = arrayList;
                arrayList8.remove(tLMethod);
                if (arrayList8.isEmpty()) {
                    final qs7 messagesStorage = cq7.this.getMessagesStorage();
                    nv3 nv3Var = messagesStorage.a;
                    final ArrayList arrayList9 = arrayList4;
                    final SparseArray sparseArray2 = sparseArray;
                    final ArrayList arrayList10 = arrayList5;
                    final HashMap hashMap2 = hashMap;
                    final HashSet hashSet2 = hashSet;
                    final Runnable runnable2 = runnable;
                    nv3Var.b(new Runnable() {
                        @Override
                        public final void run() {
                            qs7.this.c1(tL_messages_dialogs3, tL_messages_dialogs4, arrayList7, arrayList6, arrayList9, sparseArray2, arrayList10, hashMap2, hashSet2, runnable2);
                        }
                    });
                }
            }
        });
    }

    public final void U(long j, long j2) {
        qs7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.J(new ir7(messagesStorage, 0, j, j2, (byte) 5));
        TLMethod_messages_deleteParticipantReactions tLMethod_messages_deleteParticipantReactions = new TLMethod_messages_deleteParticipantReactions();
        tLMethod_messages_deleteParticipantReactions.peer = n1(j);
        tLMethod_messages_deleteParticipantReactions.participant = n1(j2);
        getConnectionsManager().sendRequestTyped(tLMethod_messages_deleteParticipantReactions, new ns0((byte) 0));
    }

    public final TLRPC.Dialog U0(long j) {
        return (TLRPC.Dialog) this.W.f(j);
    }

    public final vd U1() {
        vd vdVar = this.p4;
        if (vdVar == null) {
            vd vdVar2 = new vd(this.currentAccount);
            this.p4 = vdVar2;
            return vdVar2;
        }
        return vdVar;
    }

    public final void U3() {
        int i = this.g4;
        if (i < 2) {
            this.g4 = i + 1;
            SharedPreferences sharedPreferences = this.d4;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putInt("transcribeButtonPressed", this.g4).apply();
            }
        }
    }

    public final void U4(long j, long j2) {
        V4(2, 0, j, j2, null);
    }

    public final void V(int i, long j, boolean z) {
        W(j, 1, i, 0, z, null, 0L);
    }

    public final ArrayList V0() {
        ArrayList arrayList = this.M0;
        if (arrayList != null) {
            return arrayList;
        }
        return this.L0;
    }

    public final rsc V1() {
        rsc rscVar = this.l0;
        if (rscVar != null) {
            return rscVar;
        }
        synchronized (D5[this.currentAccount]) {
            rsc rscVar2 = this.l0;
            if (rscVar2 != null) {
                return rscVar2;
            }
            rsc rscVar3 = new rsc(this.currentAccount);
            this.l0 = rscVar3;
            return rscVar3;
        }
    }

    public final boolean V2(boolean z) {
        ArrayList<TL_account.WebDomainException> arrayList;
        int i;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        if (tL_webBrowserSettings == null) {
            return false;
        }
        if (z) {
            arrayList = tL_webBrowserSettings.external_exceptions;
        } else {
            arrayList = tL_webBrowserSettings.inapp_exceptions;
        }
        int size = arrayList.size();
        if (getConnectionsManager().isTestBackend()) {
            i = 5;
        } else {
            i = 100;
        }
        if (size < i) {
            return false;
        }
        return true;
    }

    public final void V3(int r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq7.V3(int, long):void");
    }

    public final boolean V4(final int r17, int r18, final long r19, final long r21, java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq7.V4(int, int, long, long, java.lang.String):boolean");
    }

    public final void W(long r33, int r35, int r36, int r37, boolean r38, org.telegram.tgnet.TLRPC.InputPeer r39, long r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq7.W(long, int, int, int, boolean, org.telegram.tgnet.TLRPC$InputPeer, long):void");
    }

    public final lp7 W0(long j) {
        jv6 jv6Var = this.I4;
        lp7 lp7Var = (lp7) jv6Var.f(j);
        if (lp7Var == null) {
            lp7 lp7Var2 = new lp7(this, j);
            jv6Var.k(j, lp7Var2);
            return lp7Var2;
        }
        return lp7Var;
    }

    public final boolean W2() {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        if (tL_webBrowserSettings != null && !tL_webBrowserSettings.open_external_browser) {
            return true;
        }
        return false;
    }

    public final boolean W3(TLRPC.Message message) {
        TLRPC.TL_messageReactions tL_messageReactions;
        if (message == null || im3.n(message.peer_id) != getUserConfig().e() || (tL_messageReactions = message.reactions) == null || !tL_messageReactions.reactions_as_tags || tL_messageReactions.results == null) {
            return false;
        }
        long X1 = qh7.X1(getUserConfig().e(), message);
        boolean z = false;
        for (int i = 0; i < message.reactions.results.size(); i++) {
            if (M5(X1, pl9.d(message.reactions.results.get(i).reaction), false)) {
                z = true;
            }
        }
        return z;
    }

    public final void W4(int i, long j) {
        TLMethod_channels_setBoostsToUnblockRestrictions tLMethod_channels_setBoostsToUnblockRestrictions = new TLMethod_channels_setBoostsToUnblockRestrictions();
        tLMethod_channels_setBoostsToUnblockRestrictions.boosts = i;
        tLMethod_channels_setBoostsToUnblockRestrictions.channel = j1(j);
        getConnectionsManager().sendRequest(tLMethod_channels_setBoostsToUnblockRestrictions, new hk7(this, j, (byte) 14));
    }

    public final void X(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, int i, boolean z, int i2) {
        Y(arrayList, arrayList2, encryptedChat, j, z, i2, false, 0L, null, i);
    }

    public final int X0(TLRPC.Dialog dialog) {
        if (dialog == null) {
            return 0;
        }
        int i = dialog.unread_count;
        TLRPC.Chat O0 = O0(Long.valueOf(-dialog.id));
        if (O0 != null && (O0.forum || O0.monoforum)) {
            this.m4.i(-dialog.id);
            return gic.w[0];
        }
        return i;
    }

    public final boolean X2(String str) {
        boolean i2;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        if (tL_webBrowserSettings != null && str != null) {
            String L0 = cn.L0(str, false);
            if (L0 == null) {
                L0 = cn.L0("//".concat(str), false);
            }
            if (tL_webBrowserSettings.open_external_browser) {
                i2 = !i2(L0, tL_webBrowserSettings.inapp_exceptions);
            } else {
                i2 = i2(L0, tL_webBrowserSettings.external_exceptions);
            }
            if (!i2) {
                return true;
            }
        }
        return false;
    }

    public final void X3(LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2) {
        cn.g3(new vt6(this, longSparseIntArray, longSparseIntArray2, (byte) 27));
    }

    public final void X4(int i, long j) {
        SharedPreferences.Editor edit = this.d4.edit();
        edit.putInt("chatPendingRequests" + j, i).apply();
    }

    public final void Y(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, boolean z, int i, boolean z2, long j2, TLMethod tLMethod, int i2) {
        Z(arrayList, arrayList2, encryptedChat, j, z, i, z2, j2, tLMethod, i2, false, 0);
    }

    public final ArrayList Y0(int i) {
        ArrayList arrayList = (ArrayList) this.w.get(i);
        if (arrayList == null) {
            return new ArrayList();
        }
        return arrayList;
    }

    public final boolean Y2() {
        if (!W2()) {
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
            if (tL_webBrowserSettings == null || tL_webBrowserSettings.display_close_button) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Y3(long j, TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants) {
        jv6 jv6Var = new jv6(tL_channels_channelParticipants.participants.size());
        for (int i = 0; i < tL_channels_channelParticipants.participants.size(); i++) {
            TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
            jv6Var.k(qh7.F1(channelParticipant.peer), channelParticipant);
        }
        qs7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new dp6(messagesStorage, j, jv6Var, (byte) 12));
        cn.g3(new k91((Object) this, j, (Object) jv6Var, false, (byte) 5));
    }

    public final void Y4(boolean z) {
        TL_account.contentSettings contentsettings = this.k5;
        if (contentsettings != null) {
            if (!contentsettings.sensitive_can_change) {
                return;
            }
            contentsettings.sensitive_enabled = z;
        }
        if (this.Q3 == null) {
            this.Q3 = new HashSet();
        }
        Set set = this.Q3;
        if (z) {
            set.add("sensitive");
        } else {
            set.remove("sensitive");
        }
        SharedPreferences sharedPreferences = this.d4;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putStringSet("ignoreRestrictionReasons", this.Q3).apply();
        }
        TLMethod_account_setContentSettings tLMethod_account_setContentSettings = new TLMethod_account_setContentSettings();
        tLMethod_account_setContentSettings.sensitive_enabled = z;
        getConnectionsManager().sendRequest(tLMethod_account_setContentSettings, new jj2((byte) 2));
    }

    public final void Z(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, boolean z, int i, boolean z2, long j2, TLMethod tLMethod, int i2, boolean z3, int i3) {
        boolean z4;
        boolean z6;
        boolean z7;
        int i4;
        byte b;
        long j3;
        ArrayList<Integer> arrayList3;
        NativeByteBuffer nativeByteBuffer;
        NativeByteBuffer nativeByteBuffer2;
        NativeByteBuffer nativeByteBuffer3;
        long A;
        TLMethod_messages_deleteMessages tLMethod_messages_deleteMessages;
        boolean z8;
        NativeByteBuffer nativeByteBuffer4;
        NativeByteBuffer nativeByteBuffer5;
        long A2;
        TLMethod_channels_deleteMessages tLMethod_channels_deleteMessages;
        boolean z9;
        NativeByteBuffer nativeByteBuffer6;
        NativeByteBuffer nativeByteBuffer7;
        long A3;
        TLMethod_messages_deleteQuickReplyMessages tLMethod_messages_deleteQuickReplyMessages;
        boolean z10;
        NativeByteBuffer nativeByteBuffer8;
        NativeByteBuffer nativeByteBuffer9;
        boolean z11;
        long A4;
        TLMethod_messages_deleteScheduledMessages tLMethod_messages_deleteScheduledMessages;
        byte b2;
        long j4;
        char c;
        char c2;
        long j5;
        long j6 = j;
        if (i == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        char c3 = 5;
        if (i == 5) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (i == 9) {
            z7 = true;
        } else {
            z7 = false;
        }
        if ((arrayList != null && !arrayList.isEmpty()) || j2 != 0) {
            if (j2 == 0) {
                if (j6 != 0 && im3.y(j6)) {
                    TLRPC.Chat O0 = O0(Long.valueOf(-j6));
                    if (fh2.T(O0)) {
                        j5 = O0.id;
                    } else {
                        j5 = 0;
                    }
                    j4 = j5;
                } else {
                    j4 = 0;
                }
                if (!z2) {
                    ArrayList<Integer> arrayList4 = new ArrayList<>();
                    int size = arrayList.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        Integer num = (Integer) arrayList.get(i5);
                        if (num.intValue() > 0) {
                            arrayList4.add(num);
                        }
                    }
                    arrayList3 = arrayList4;
                } else {
                    arrayList3 = null;
                }
                if (z4) {
                    getMessagesStorage().S0(j6, arrayList, true, false, 1, 0);
                    j6 = j;
                    i4 = i2;
                    c = 5;
                } else if (z6) {
                    if (i == 5) {
                        vh9 f = vh9.f(this.currentAccount);
                        int size2 = arrayList.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj = arrayList.get(i6);
                            i6++;
                            Integer num2 = (Integer) obj;
                            num2.getClass();
                            ArrayList arrayList5 = f.c;
                            int i7 = 0;
                            while (true) {
                                if (i7 < arrayList5.size()) {
                                    uh9 uh9Var = (uh9) arrayList5.get(i7);
                                    c2 = c3;
                                    if (uh9Var.h.contains(num2)) {
                                        uh9Var.h.remove(num2);
                                        if (uh9Var.a() <= 0) {
                                            arrayList5.remove(uh9Var);
                                        }
                                        v28.f(f.a).k(v28.H1, new Object[0]);
                                    } else {
                                        i7++;
                                        c3 = c2;
                                    }
                                } else {
                                    c2 = c3;
                                    break;
                                }
                            }
                            c3 = c2;
                        }
                    }
                    c = c3;
                    j6 = j;
                    i4 = i2;
                    getMessagesStorage().S0(j6, arrayList, true, false, 5, i4);
                } else {
                    c = 5;
                    if (z7) {
                        j6 = j;
                        i4 = i2;
                        getMessagesStorage().S0(j6, arrayList, true, false, 9, i4);
                    } else {
                        if (j4 == 0) {
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                qh7 qh7Var = (qh7) this.a0.get(((Integer) arrayList.get(i8)).intValue());
                                if (qh7Var != null) {
                                    qh7Var.Z = true;
                                }
                            }
                        } else {
                            y3(arrayList, j);
                        }
                        i4 = i2;
                        getMessagesStorage().S0(j, arrayList, true, z, 0, i4);
                        j6 = j;
                        j3 = j4;
                        getMessagesStorage().W1(j6, j3, arrayList, null);
                        v28 notificationCenter = getNotificationCenter();
                        Long valueOf = Long.valueOf(j3);
                        Boolean valueOf2 = Boolean.valueOf(z4);
                        Boolean valueOf3 = Boolean.valueOf(z3);
                        Integer valueOf4 = Integer.valueOf(i3);
                        Object[] objArr = new Object[6];
                        objArr[0] = arrayList;
                        objArr[1] = valueOf;
                        objArr[2] = valueOf2;
                        b = 3;
                        objArr[3] = Boolean.FALSE;
                        objArr[4] = valueOf3;
                        objArr[c] = valueOf4;
                        notificationCenter.k(v28.v, objArr);
                    }
                }
                j3 = j4;
                v28 notificationCenter2 = getNotificationCenter();
                Long valueOf5 = Long.valueOf(j3);
                Boolean valueOf22 = Boolean.valueOf(z4);
                Boolean valueOf32 = Boolean.valueOf(z3);
                Integer valueOf42 = Integer.valueOf(i3);
                Object[] objArr2 = new Object[6];
                objArr2[0] = arrayList;
                objArr2[1] = valueOf5;
                objArr2[2] = valueOf22;
                b = 3;
                objArr2[3] = Boolean.FALSE;
                objArr2[4] = valueOf32;
                objArr2[c] = valueOf42;
                notificationCenter2.k(v28.v, objArr2);
            } else {
                i4 = i2;
                b = 3;
                if (tLMethod instanceof TLMethod_channels_deleteMessages) {
                    j3 = ((TLMethod_channels_deleteMessages) tLMethod).channel.channel_id;
                } else {
                    j3 = 0;
                }
                arrayList3 = null;
            }
            if (!z2) {
                if (z4) {
                    if (tLMethod instanceof TLMethod_messages_deleteScheduledMessages) {
                        tLMethod_messages_deleteScheduledMessages = (TLMethod_messages_deleteScheduledMessages) tLMethod;
                        A4 = j2;
                        b2 = 1;
                    } else {
                        TLMethod_messages_deleteScheduledMessages tLMethod_messages_deleteScheduledMessages2 = new TLMethod_messages_deleteScheduledMessages();
                        tLMethod_messages_deleteScheduledMessages2.id = arrayList3;
                        tLMethod_messages_deleteScheduledMessages2.peer = n1(j6);
                        try {
                            nativeByteBuffer9 = new NativeByteBuffer(tLMethod_messages_deleteScheduledMessages2.getObjectSize() + 12);
                        } catch (Exception e) {
                            e = e;
                            z10 = true;
                            nativeByteBuffer8 = null;
                        }
                        try {
                            nativeByteBuffer9.writeInt32(24);
                            nativeByteBuffer9.writeInt64(j6);
                            tLMethod_messages_deleteScheduledMessages2.serializeToStream(nativeByteBuffer9);
                            z11 = true;
                        } catch (Exception e2) {
                            e = e2;
                            nativeByteBuffer8 = nativeByteBuffer9;
                            z10 = true;
                            rk4.g(e, z10);
                            nativeByteBuffer9 = nativeByteBuffer8;
                            z11 = z10;
                            A4 = getMessagesStorage().A(nativeByteBuffer9);
                            tLMethod_messages_deleteScheduledMessages = tLMethod_messages_deleteScheduledMessages2;
                            b2 = z11;
                            getConnectionsManager().sendRequest(tLMethod_messages_deleteScheduledMessages, new hk7(this, A4, b2));
                        }
                        A4 = getMessagesStorage().A(nativeByteBuffer9);
                        tLMethod_messages_deleteScheduledMessages = tLMethod_messages_deleteScheduledMessages2;
                        b2 = z11;
                    }
                    getConnectionsManager().sendRequest(tLMethod_messages_deleteScheduledMessages, new hk7(this, A4, b2));
                } else if (z6) {
                    if (tLMethod instanceof TLMethod_messages_deleteQuickReplyMessages) {
                        tLMethod_messages_deleteQuickReplyMessages = (TLMethod_messages_deleteQuickReplyMessages) tLMethod;
                        A3 = j2;
                    } else {
                        TLMethod_messages_deleteQuickReplyMessages tLMethod_messages_deleteQuickReplyMessages2 = new TLMethod_messages_deleteQuickReplyMessages();
                        tLMethod_messages_deleteQuickReplyMessages2.id = arrayList3;
                        tLMethod_messages_deleteQuickReplyMessages2.shortcut_id = i4;
                        try {
                            nativeByteBuffer7 = new NativeByteBuffer(tLMethod_messages_deleteQuickReplyMessages2.getObjectSize() + 16);
                        } catch (Exception e3) {
                            e = e3;
                            z9 = true;
                            nativeByteBuffer6 = null;
                        }
                        try {
                            nativeByteBuffer7.writeInt32(103);
                            nativeByteBuffer7.writeInt64(j6);
                            nativeByteBuffer7.writeInt32(i4);
                            tLMethod_messages_deleteQuickReplyMessages2.serializeToStream(nativeByteBuffer7);
                        } catch (Exception e4) {
                            e = e4;
                            nativeByteBuffer6 = nativeByteBuffer7;
                            z9 = true;
                            rk4.g(e, z9);
                            nativeByteBuffer7 = nativeByteBuffer6;
                            A3 = getMessagesStorage().A(nativeByteBuffer7);
                            tLMethod_messages_deleteQuickReplyMessages = tLMethod_messages_deleteQuickReplyMessages2;
                            getConnectionsManager().sendRequest(tLMethod_messages_deleteQuickReplyMessages, new hk7(this, A3, (byte) 2));
                        }
                        A3 = getMessagesStorage().A(nativeByteBuffer7);
                        tLMethod_messages_deleteQuickReplyMessages = tLMethod_messages_deleteQuickReplyMessages2;
                    }
                    getConnectionsManager().sendRequest(tLMethod_messages_deleteQuickReplyMessages, new hk7(this, A3, (byte) 2));
                } else if (j3 != 0) {
                    if (tLMethod != null) {
                        tLMethod_channels_deleteMessages = (TLMethod_channels_deleteMessages) tLMethod;
                        A2 = j2;
                    } else {
                        TLMethod_channels_deleteMessages tLMethod_channels_deleteMessages2 = new TLMethod_channels_deleteMessages();
                        tLMethod_channels_deleteMessages2.id = arrayList3;
                        tLMethod_channels_deleteMessages2.channel = j1(j3);
                        try {
                            nativeByteBuffer5 = new NativeByteBuffer(tLMethod_channels_deleteMessages2.getObjectSize() + 12);
                        } catch (Exception e5) {
                            e = e5;
                            z8 = true;
                            nativeByteBuffer4 = null;
                        }
                        try {
                            nativeByteBuffer5.writeInt32(24);
                            nativeByteBuffer5.writeInt64(j6);
                            tLMethod_channels_deleteMessages2.serializeToStream(nativeByteBuffer5);
                        } catch (Exception e6) {
                            e = e6;
                            nativeByteBuffer4 = nativeByteBuffer5;
                            z8 = true;
                            rk4.g(e, z8);
                            nativeByteBuffer5 = nativeByteBuffer4;
                            A2 = getMessagesStorage().A(nativeByteBuffer5);
                            tLMethod_channels_deleteMessages = tLMethod_channels_deleteMessages2;
                            getConnectionsManager().sendRequest(tLMethod_channels_deleteMessages, new zk7(this, j3, A2, (byte) 0));
                        }
                        A2 = getMessagesStorage().A(nativeByteBuffer5);
                        tLMethod_channels_deleteMessages = tLMethod_channels_deleteMessages2;
                    }
                    getConnectionsManager().sendRequest(tLMethod_channels_deleteMessages, new zk7(this, j3, A2, (byte) 0));
                } else {
                    if (arrayList2 != null && encryptedChat != null && !arrayList2.isEmpty()) {
                        nativeByteBuffer = null;
                        getSecretChatHelper().t(encryptedChat, arrayList2, null);
                    } else {
                        nativeByteBuffer = null;
                    }
                    if (tLMethod instanceof TLMethod_messages_deleteMessages) {
                        tLMethod_messages_deleteMessages = (TLMethod_messages_deleteMessages) tLMethod;
                        A = j2;
                    } else {
                        TLMethod_messages_deleteMessages tLMethod_messages_deleteMessages2 = new TLMethod_messages_deleteMessages();
                        tLMethod_messages_deleteMessages2.id = arrayList3;
                        tLMethod_messages_deleteMessages2.revoke = z;
                        try {
                            nativeByteBuffer3 = new NativeByteBuffer(tLMethod_messages_deleteMessages2.getObjectSize() + 12);
                        } catch (Exception e7) {
                            e = e7;
                            nativeByteBuffer2 = nativeByteBuffer;
                        }
                        try {
                            nativeByteBuffer3.writeInt32(24);
                            nativeByteBuffer3.writeInt64(j6);
                            tLMethod_messages_deleteMessages2.serializeToStream(nativeByteBuffer3);
                        } catch (Exception e8) {
                            e = e8;
                            nativeByteBuffer2 = nativeByteBuffer3;
                            rk4.g(e, true);
                            nativeByteBuffer3 = nativeByteBuffer2;
                            A = getMessagesStorage().A(nativeByteBuffer3);
                            tLMethod_messages_deleteMessages = tLMethod_messages_deleteMessages2;
                            getConnectionsManager().sendRequest(tLMethod_messages_deleteMessages, new hk7(this, A, b));
                        }
                        A = getMessagesStorage().A(nativeByteBuffer3);
                        tLMethod_messages_deleteMessages = tLMethod_messages_deleteMessages2;
                    }
                    getConnectionsManager().sendRequest(tLMethod_messages_deleteMessages, new hk7(this, A, b));
                }
            }
        }
    }

    public final void Z0() {
        qs7 messagesStorage = getMessagesStorage();
        messagesStorage.I();
        int i = messagesStorage.r;
        qs7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.I();
        int i2 = messagesStorage2.n;
        qs7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.I();
        a1(i, i2, messagesStorage3.s, false);
    }

    public final void Z3(final TLRPC.messages_Dialogs messages_dialogs, final ArrayList arrayList, final ArrayList arrayList2, final int i, final int i2, final int i3, final int i4, final boolean z, final boolean z2, final boolean z3) {
        Utilities.d.b(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.gm7.run():void");
            }
        });
    }

    public final void Z4(long j, int i, ArrayList arrayList, int i2, Boolean bool, mc2 mc2Var, lc2 lc2Var) {
        TLMethod_messages_setChatAvailableReactions tLMethod_messages_setChatAvailableReactions = new TLMethod_messages_setChatAvailableReactions();
        tLMethod_messages_setChatAvailableReactions.peer = n1(-j);
        if (i != 2 && !arrayList.isEmpty()) {
            if (i == 0) {
                tLMethod_messages_setChatAvailableReactions.available_reactions = new TLRPC.TL_chatReactionsAll();
            } else {
                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = new TLRPC.TL_chatReactionsSome();
                tLMethod_messages_setChatAvailableReactions.available_reactions = tL_chatReactionsSome;
                tL_chatReactionsSome.reactions.addAll(arrayList);
            }
        } else {
            tLMethod_messages_setChatAvailableReactions.available_reactions = new TLRPC.TL_chatReactionsNone();
        }
        if (bool != null) {
            tLMethod_messages_setChatAvailableReactions.flags |= 2;
            tLMethod_messages_setChatAvailableReactions.paid_enabled = bool.booleanValue();
        }
        tLMethod_messages_setChatAvailableReactions.flags |= 1;
        tLMethod_messages_setChatAvailableReactions.reactions_limit = i2;
        getConnectionsManager().sendRequest(tLMethod_messages_setChatAvailableReactions, new ow2(this, j, tLMethod_messages_setChatAvailableReactions, lc2Var, mc2Var, (byte) 1));
        TLRPC.ChatFull P0 = P0(j);
        if (P0 != null) {
            if (P0 instanceof TLRPC.TL_channelFull) {
                P0.flags2 |= 8192;
            } else {
                P0.flags |= 1048576;
            }
            P0.reactions_limit = i2;
            if (bool != null) {
                P0.paid_reactions_available = bool.booleanValue();
            }
            getMessagesStorage().S1(P0, false);
        }
    }

    public final void a(long j, boolean z) {
        TLRPC.Dialog dialog = (TLRPC.Dialog) this.W.f(j);
        if (dialog == null) {
            return;
        }
        if (z) {
            this.A0.k(j, dialog);
        } else {
            this.z0.k(j, dialog);
            this.y.remove(dialog);
            n5(null);
        }
        getNotificationCenter().k(v28.r, Boolean.TRUE);
    }

    public final void a0(long j, long j2, ArrayList arrayList) {
        getMessagesStorage().a.b(new uk7(this, arrayList, j2, j));
    }

    public final void a1(int i, int i2, int i3, boolean z) {
        if (!k3b.n(this.currentAccount).a) {
            q4(xwa.e, xwa.f);
            qs7 messagesStorage = getMessagesStorage();
            messagesStorage.I();
            if (messagesStorage.r == 0) {
                h3();
            } else if (!z && this.d2) {
            } else {
                this.d2 = true;
                TLMethod_updates_getDifference tLMethod_updates_getDifference = new TLMethod_updates_getDifference();
                tLMethod_updates_getDifference.pts = i;
                tLMethod_updates_getDifference.date = i2;
                tLMethod_updates_getDifference.qts = i3;
                if (this.e2) {
                    tLMethod_updates_getDifference.flags |= 1;
                    if (a.n()) {
                        tLMethod_updates_getDifference.pts_total_limit = 5000;
                    } else {
                        tLMethod_updates_getDifference.pts_total_limit = 1000;
                    }
                    this.e2 = false;
                }
                if (tLMethod_updates_getDifference.date == 0) {
                    tLMethod_updates_getDifference.date = getConnectionsManager().getCurrentTime();
                }
                if (e41.a) {
                    StringBuilder p = yw2.p("start getDifference with date = ", i2, " pts = ", i, " qts = ");
                    p.append(i3);
                    rk4.b(p.toString());
                    rk4.b("getDifference: isUpdating = true");
                }
                getConnectionsManager().setIsUpdating(true);
                getConnectionsManager().sendRequest(tLMethod_updates_getDifference, new t07(this, i2, i3, (byte) 1));
            }
        }
    }

    public final long a2(int i) {
        if (i == 0) {
            return this.d1;
        }
        if (i == 1) {
            return this.e1;
        }
        if (i == 2) {
            return this.f1;
        }
        return 0L;
    }

    public final void a3(org.telegram.tgnet.TLRPC.TL_help_appConfig r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq7.a3(org.telegram.tgnet.TLRPC$TL_help_appConfig):void");
    }

    public final void a4(final org.telegram.tgnet.TLRPC.messages_Messages r50, final int r51, long r52, final long r54, final int r56, final int r57, final int r58, final boolean r59, final int r60, final int r61, final int r62, final int r63, final int r64, final int r65, final boolean r66, final int r67, long r68, final int r70, final boolean r71, final int r72, final boolean r73, final boolean r74, final defpackage.gcc r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq7.a4(org.telegram.tgnet.TLRPC$messages_Messages, int, long, long, int, int, int, boolean, int, int, int, int, int, int, boolean, int, long, int, boolean, int, boolean, boolean, gcc):void");
    }

    public final void a5(long j, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar) {
        if (tL_chatBannedRights == null) {
            return;
        }
        TLMethod_messages_editChatDefaultBannedRights tLMethod_messages_editChatDefaultBannedRights = new TLMethod_messages_editChatDefaultBannedRights();
        tLMethod_messages_editChatDefaultBannedRights.peer = n1(-j);
        tLMethod_messages_editChatDefaultBannedRights.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequestTypedAndProcessUpdates(tLMethod_messages_editChatDefaultBannedRights, new oc((byte) 0), new co7(this, j, eVar, tLMethod_messages_editChatDefaultBannedRights, z));
    }

    public final int b(int i, int i2, long j) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Long.valueOf(j));
        return c(arrayList, i, i2, null, 0L);
    }

    public final void b0(long j, long j2, int i, int i2, boolean z, fq1 fq1Var) {
        TLMethod_messages_deleteHistory tLMethod_messages_deleteHistory = new TLMethod_messages_deleteHistory();
        tLMethod_messages_deleteHistory.peer = n1(j);
        tLMethod_messages_deleteHistory.flags = 12;
        tLMethod_messages_deleteHistory.min_date = i;
        tLMethod_messages_deleteHistory.max_date = i2;
        tLMethod_messages_deleteHistory.revoke = z;
        getConnectionsManager().sendRequest(tLMethod_messages_deleteHistory, new go7(this, j, i, i2, j2, z, fq1Var));
    }

    public final TLRPC.TL_availableEffect b1(long j) {
        G0();
        if (this.f5 != null) {
            for (int i = 0; i < this.f5.effects.size(); i++) {
                if (this.f5.effects.get(i).id == j) {
                    return this.f5.effects.get(i);
                }
            }
            return null;
        }
        return null;
    }

    public final TLRPC.User b2(Long l) {
        if (l.longValue() == 0) {
            return yuc.h(this.currentAccount).f();
        }
        return (TLRPC.User) this.d.get(l);
    }

    public final void b4(int i, int i2, long j) {
        if (e41.a) {
            k09.r(j, yw2.p("processNewChannelDifferenceParams pts = ", i, " pts_count = ", i2, " channeldId = "));
        }
        LongSparseIntArray longSparseIntArray = this.U0;
        int i3 = longSparseIntArray.get(j);
        if (i3 == 0) {
            i3 = getMessagesStorage().O(j);
            if (i3 == 0) {
                i3 = 1;
            }
            longSparseIntArray.put(j, i3);
        }
        if (i3 + i2 == i) {
            if (e41.a) {
                rk4.b("APPLY CHANNEL PTS");
            }
            longSparseIntArray.put(j, i);
            qs7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new tq7(messagesStorage, i, j, (byte) 5));
        } else if (i3 != i) {
            LongSparseLongArray longSparseLongArray = this.T0;
            long j2 = longSparseLongArray.get(j);
            if (!((Boolean) this.V0.g(j, Boolean.FALSE)).booleanValue() && j2 != 0 && Math.abs(System.currentTimeMillis() - j2) > 1500) {
                K0(j);
                return;
            }
            if (e41.a) {
                rk4.b("ADD CHANNEL UPDATE TO QUEUE pts = " + i + " pts_count = " + i2);
            }
            if (j2 == 0) {
                longSparseLongArray.put(j, System.currentTimeMillis());
            }
            TLRPC.Updates updates = new TLRPC.Updates();
            updates.pts = i;
            updates.pts_count = i2;
            updates.chat_id = j;
            jv6 jv6Var = this.S0;
            ArrayList arrayList = (ArrayList) jv6Var.f(j);
            if (arrayList == null) {
                arrayList = jz6.r(jv6Var, j);
            }
            arrayList.add(updates);
        }
    }

    public final void b5(int i, long j) {
        TLRPC.UserFull userFull;
        TLMethod_messages_setHistoryTTL tLMethod_messages_setHistoryTTL = new TLMethod_messages_setHistoryTTL();
        tLMethod_messages_setHistoryTTL.peer = n1(j);
        tLMethod_messages_setHistoryTTL.period = i;
        getConnectionsManager().sendRequest(tLMethod_messages_setHistoryTTL, new kk7(this, (byte) 4));
        TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().W.f(j);
        if (dialog != null) {
            dialog.ttl_period = i;
        }
        qs7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new tq7(messagesStorage, i, j, (byte) 1));
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TLRPC.ChatFull chatFull = null;
        if (i2 > 0) {
            userFull = c2(j);
            if (userFull != null) {
                userFull.ttl_period = i;
                userFull.flags |= 16384;
            }
        } else {
            TLRPC.ChatFull P0 = P0(-j);
            if (P0 != null) {
                P0.ttl_period = i;
                boolean z = P0 instanceof TLRPC.TL_channelFull;
                int i3 = P0.flags;
                if (z) {
                    P0.flags = i3 | 16777216;
                } else {
                    P0.flags = i3 | 16384;
                }
            }
            chatFull = P0;
            userFull = null;
        }
        if (chatFull != null) {
            v28 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(v28.V, chatFull, 0, bool, bool);
        } else if (userFull != null) {
            getNotificationCenter().k(v28.G0, Long.valueOf(j), userFull);
        }
    }

    public final int c(java.util.ArrayList r23, int r24, int r25, java.util.ArrayList r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq7.c(java.util.ArrayList, int, int, java.util.ArrayList, long):int");
    }

    public final void c0(int i, int i2, long j, long j2) {
        getMessagesStorage().a.b(new pl7(this, j, j2, i, i2, (byte) 0));
    }

    public final TLRPC.EncryptedChat c1(Integer num) {
        return (TLRPC.EncryptedChat) this.c.get(num);
    }

    public final TLRPC.UserFull c2(long j) {
        return (TLRPC.UserFull) this.g1.f(j);
    }

    public final void c3(int r64, java.util.ArrayList r65, java.util.ArrayList r66, java.util.ArrayList r67, java.util.ArrayList r68, defpackage.jv6 r69, int r70, org.telegram.messenger.support.LongSparseIntArray r71, defpackage.jv6 r72, defpackage.jv6 r73, java.util.ArrayList r74, defpackage.jv6 r75, defpackage.jv6 r76, defpackage.nb4 r77, defpackage.jv6 r78, boolean r79, java.util.ArrayList r80, java.util.ArrayList r81, defpackage.jv6 r82, defpackage.jv6 r83, defpackage.jv6 r84, java.util.ArrayList r85) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq7.c3(int, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, jv6, int, org.telegram.messenger.support.LongSparseIntArray, jv6, jv6, java.util.ArrayList, jv6, jv6, nb4, jv6, boolean, java.util.ArrayList, java.util.ArrayList, jv6, jv6, jv6, java.util.ArrayList):void");
    }

    public final void c4(int i, int i2, int i3) {
        if (e41.a) {
            y50.q(i3, yw2.p("processNewDifferenceParams seq = -1 pts = ", i, " date = ", i2, " pts_count = "));
        }
        if (i != -1) {
            qs7 messagesStorage = getMessagesStorage();
            messagesStorage.I();
            if (messagesStorage.r + i3 == i) {
                if (e41.a) {
                    rk4.b("APPLY PTS");
                }
                getMessagesStorage().N1(i);
                qs7 messagesStorage2 = getMessagesStorage();
                qs7 messagesStorage3 = getMessagesStorage();
                messagesStorage3.I();
                int i4 = messagesStorage3.w;
                qs7 messagesStorage4 = getMessagesStorage();
                messagesStorage4.I();
                int i5 = messagesStorage4.r;
                qs7 messagesStorage5 = getMessagesStorage();
                messagesStorage5.I();
                int i6 = messagesStorage5.n;
                qs7 messagesStorage6 = getMessagesStorage();
                messagesStorage6.I();
                messagesStorage2.E1(i4, i5, i6, messagesStorage6.s);
                return;
            }
            qs7 messagesStorage7 = getMessagesStorage();
            messagesStorage7.I();
            if (messagesStorage7.r != i) {
                if (!this.d2 && this.e1 != 0 && Math.abs(System.currentTimeMillis() - this.e1) > 1500) {
                    Z0();
                    return;
                }
                if (e41.a) {
                    rk4.b("ADD UPDATE TO QUEUE pts = " + i + " pts_count = " + i3);
                }
                if (this.e1 == 0) {
                    this.e1 = System.currentTimeMillis();
                }
                TLRPC.Updates updates = new TLRPC.Updates();
                updates.pts = i;
                updates.pts_count = i3;
                this.b1.add(updates);
            }
        }
    }

    public final void c5(ip7 ip7Var, boolean z) {
        if (ip7Var != null) {
            Integer valueOf = Integer.valueOf(ip7Var.a);
            HashSet hashSet = this.u4;
            if (z != hashSet.contains(valueOf)) {
                int i = ip7Var.a;
                if (z) {
                    hashSet.add(Integer.valueOf(i));
                } else {
                    hashSet.remove(Integer.valueOf(i));
                }
                Q4();
                n5(null);
                getNotificationCenter().k(v28.Q2, Integer.valueOf(ip7Var.a));
            }
        }
    }

    public final void d(int i, TLRPC.Dialog dialog) {
        int i2;
        if (H2(dialog.id)) {
            return;
        }
        if (dialog instanceof TLRPC.TL_dialogFolder) {
            i2 = 0;
        } else {
            i2 = dialog.folder_id;
        }
        SparseArray sparseArray = this.w;
        ArrayList arrayList = (ArrayList) sparseArray.get(i2);
        if (arrayList == null) {
            arrayList = new ArrayList();
            sparseArray.put(i2, arrayList);
        }
        if (i == -1) {
            arrayList.add(dialog);
        } else if (i == -2) {
            if (!arrayList.isEmpty() && (arrayList.get(0) instanceof TLRPC.TL_dialogFolder)) {
                arrayList.add(1, dialog);
            } else {
                arrayList.add(0, dialog);
            }
        } else {
            arrayList.add(i, dialog);
        }
    }

    public final void d0(final long j, TLRPC.InputPeer inputPeer, boolean z, final hi1 hi1Var) {
        final boolean z2;
        TLMethod_messages_deleteChatUser tLMethod_messages_deleteChatUser;
        TLRPC.Chat O0 = O0(Long.valueOf(j));
        if ((inputPeer instanceof TLRPC.TL_inputPeerUser) && lvc.D(getMessagesController().b2(Long.valueOf(inputPeer.user_id)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        final boolean T = fh2.T(O0);
        if (T) {
            if (z2) {
                boolean z3 = O0.creator;
                TLMethod_channels_leaveChannel tLMethod_channels_leaveChannel = new TLMethod_channels_leaveChannel();
                tLMethod_channels_leaveChannel.channel = k1(O0);
                tLMethod_messages_deleteChatUser = tLMethod_channels_leaveChannel;
            } else {
                TLMethod_channels_editBanned tLMethod_channels_editBanned = new TLMethod_channels_editBanned();
                tLMethod_channels_editBanned.channel = k1(O0);
                tLMethod_channels_editBanned.participant = inputPeer;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = new TLRPC.TL_chatBannedRights();
                tLMethod_channels_editBanned.banned_rights = tL_chatBannedRights;
                tL_chatBannedRights.view_messages = true;
                tL_chatBannedRights.send_media = true;
                tL_chatBannedRights.send_messages = true;
                tL_chatBannedRights.send_stickers = true;
                tL_chatBannedRights.send_gifs = true;
                tL_chatBannedRights.send_games = true;
                tL_chatBannedRights.send_inline = true;
                tL_chatBannedRights.embed_links = true;
                tL_chatBannedRights.pin_messages = true;
                tL_chatBannedRights.send_polls = true;
                tL_chatBannedRights.invite_users = true;
                tL_chatBannedRights.change_info = true;
                tL_chatBannedRights.edit_rank = true;
                tL_chatBannedRights.send_reactions = true;
                tLMethod_messages_deleteChatUser = tLMethod_channels_editBanned;
            }
        } else {
            TLMethod_messages_deleteChatUser tLMethod_messages_deleteChatUser2 = new TLMethod_messages_deleteChatUser();
            tLMethod_messages_deleteChatUser2.chat_id = j;
            tLMethod_messages_deleteChatUser2.user_id = t1(inputPeer);
            tLMethod_messages_deleteChatUser2.revoke_history = true;
            tLMethod_messages_deleteChatUser = tLMethod_messages_deleteChatUser2;
        }
        if (z2) {
            V(0, -j, z);
        }
        getConnectionsManager().sendRequest(tLMethod_messages_deleteChatUser, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                if (tL_error == null) {
                    cq7 cq7Var = cq7.this;
                    cq7Var.e4((TLRPC.Updates) tLObject, false);
                    if (T && !z2) {
                        cn.h3(new xk7(cq7Var, j, (byte) 22), 1000L);
                    }
                    hi1 hi1Var2 = hi1Var;
                    if (hi1Var2 != null) {
                        cn.g3(hi1Var2);
                    }
                }
            }
        }, 64);
    }

    public final TLRPC.EncryptedChat d1(int i, boolean z) {
        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c.get(Integer.valueOf(i));
        if (encryptedChat != null) {
            if (z) {
                if (!(encryptedChat instanceof TLRPC.TL_encryptedChatWaiting) && !(encryptedChat instanceof TLRPC.TL_encryptedChatRequested)) {
                    return encryptedChat;
                }
            } else {
                return encryptedChat;
            }
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ArrayList arrayList = new ArrayList();
        qs7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.a.b(new bn7(messagesStorage, i, arrayList, countDownLatch, (byte) 26));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        if (arrayList.size() == 2) {
            TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) arrayList.get(0);
            l4(encryptedChat2, false);
            o4((TLRPC.User) arrayList.get(1), true, false);
            return encryptedChat2;
        }
        return encryptedChat;
    }

    public final int d3(final long j, final long j2, final boolean z, boolean z2, final vwc vwcVar) {
        TLMethod_communities_togglePeerLink tLMethod_communities_togglePeerLink = new TLMethod_communities_togglePeerLink();
        tLMethod_communities_togglePeerLink.community = j1(j2);
        tLMethod_communities_togglePeerLink.peer = n1(j);
        tLMethod_communities_togglePeerLink.deleted = z;
        tLMethod_communities_togglePeerLink.visible = !z2;
        tLMethod_communities_togglePeerLink.hidden = z2;
        return getConnectionsManager().sendRequestTyped(tLMethod_communities_togglePeerLink, new oc((byte) 0), new vwc() {
            @Override
            public final void a(Object obj, Object obj2) {
                TLRPC.Chat O0;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                cq7 cq7Var = cq7.this;
                long j3 = j;
                vwc vwcVar2 = vwcVar;
                if (tL_error != null && TextUtils.equals("CHANNEL_ALREADY_LINKED", tL_error.text) && (O0 = cq7Var.O0(Long.valueOf(-j3))) != null) {
                    cq7Var.d3(j3, O0.linked_community_id, true, false, vwcVar2);
                    return;
                }
                boolean z3 = bool instanceof TLRPC.TL_boolTrue;
                long j4 = j2;
                if (z3) {
                    long j5 = 0;
                    int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                    boolean z4 = z;
                    if (i > 0) {
                        TLRPC.User b2 = cq7Var.b2(Long.valueOf(j3));
                        if (b2 != null) {
                            if (!z4) {
                                j5 = j4;
                            }
                            b2.linked_community_id = j5;
                            b2.flags2 = pge.b(b2.flags2, 2097152, !z4);
                        }
                    } else {
                        TLRPC.Chat O02 = cq7Var.O0(Long.valueOf(-j3));
                        if (O02 != null) {
                            if (!z4) {
                                j5 = j4;
                            }
                            O02.linked_community_id = j5;
                            O02.flags2 = pge.b(O02.flags2, 1048576, !z4);
                        }
                    }
                }
                cq7Var.j3(0, j4, true);
                vwcVar2.a(bool, tL_error);
            }
        });
    }

    public final boolean d4(java.util.ArrayList r100, final java.util.ArrayList r101, final java.util.ArrayList r102, boolean r103, final int r104) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq7.d4(java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, boolean, int):boolean");
    }

    public final void d5(long j, long j2) {
        this.d4.edit().putLong(jz6.m(j, "forumlasttopic"), j2).apply();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qh7 qh7Var;
        c7c c7cVar;
        TLRPC.InputFile inputFile;
        b7c b7cVar;
        TLRPC.InputFile inputFile2;
        TLRPC.TL_theme tL_theme;
        TLRPC.TL_inputThemeSettings tL_inputThemeSettings;
        cq7 cq7Var = this;
        int i3 = v28.W1;
        HashMap hashMap = cq7Var.N2;
        TLRPC.BaseTheme baseTheme = null;
        if (i == i3) {
            String str = (String) objArr[0];
            TLRPC.InputFile inputFile3 = (TLRPC.InputFile) objArr[1];
            String str2 = cq7Var.L2;
            if (str2 != null && str2.equals(str)) {
                TLMethod_photos_uploadProfilePhoto tLMethod_photos_uploadProfilePhoto = new TLMethod_photos_uploadProfilePhoto();
                tLMethod_photos_uploadProfilePhoto.file = inputFile3;
                tLMethod_photos_uploadProfilePhoto.flags |= 1;
                cq7Var.getConnectionsManager().sendRequest(tLMethod_photos_uploadProfilePhoto, new kk7(cq7Var, (byte) 2));
            } else {
                String str3 = cq7Var.O2;
                if (str3 != null && str3.equals(str)) {
                    TLMethod_account_uploadWallPaper tLMethod_account_uploadWallPaper = new TLMethod_account_uploadWallPaper();
                    tLMethod_account_uploadWallPaper.file = inputFile3;
                    tLMethod_account_uploadWallPaper.mime_type = "image/jpeg";
                    y6c y6cVar = cq7Var.P2;
                    String str4 = cq7Var.O2;
                    TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                    tL_wallPaperSettings.blur = y6cVar.i;
                    tL_wallPaperSettings.motion = y6cVar.j;
                    tLMethod_account_uploadWallPaper.settings = tL_wallPaperSettings;
                    y6c y6cVar2 = cq7Var.P2;
                    y6cVar2.r = 1.0f;
                    y6cVar2.s = new ArrayList();
                    cq7Var.P2.s.add(Integer.valueOf(cq7Var.getConnectionsManager().sendRequest(tLMethod_account_uploadWallPaper, new vw0((Object) cq7Var, (Object) y6cVar, (Object) tL_wallPaperSettings, str4, (byte) 10))));
                } else {
                    Object obj = hashMap.get(str);
                    if (obj instanceof c7c) {
                        c7cVar = (c7c) obj;
                        if (str.equals(c7cVar.L)) {
                            c7cVar.N = inputFile3;
                            c7cVar.L = null;
                        } else if (str.equals(c7cVar.M)) {
                            c7cVar.O = inputFile3;
                            c7cVar.M = null;
                        }
                        inputFile = c7cVar.N;
                        inputFile2 = c7cVar.O;
                        b7cVar = null;
                    } else if (obj instanceof b7c) {
                        b7c b7cVar2 = (b7c) obj;
                        if (str.equals(b7cVar2.u)) {
                            b7cVar2.w = inputFile3;
                            b7cVar2.u = null;
                        } else if (str.equals(b7cVar2.v)) {
                            b7cVar2.x = inputFile3;
                            b7cVar2.v = null;
                        }
                        c7c c7cVar2 = b7cVar2.b;
                        TLRPC.InputFile inputFile4 = b7cVar2.w;
                        inputFile2 = b7cVar2.x;
                        b7cVar = b7cVar2;
                        c7cVar = c7cVar2;
                        inputFile = inputFile4;
                    } else {
                        c7cVar = null;
                        inputFile = null;
                        b7cVar = null;
                        inputFile2 = null;
                    }
                    hashMap.remove(str);
                    if (inputFile2 != null && inputFile != null) {
                        new File(str);
                        TLMethod_account_uploadTheme tLMethod_account_uploadTheme = new TLMethod_account_uploadTheme();
                        tLMethod_account_uploadTheme.mime_type = "application/x-tgtheme-android";
                        tLMethod_account_uploadTheme.file_name = "theme.attheme";
                        tLMethod_account_uploadTheme.file = inputFile2;
                        inputFile2.name = "theme.attheme";
                        tLMethod_account_uploadTheme.thumb = inputFile;
                        inputFile.name = "theme-preview.jpg";
                        if (b7cVar != null) {
                            b7cVar.x = null;
                            b7cVar.w = null;
                            tL_theme = b7cVar.r;
                            TLRPC.TL_inputThemeSettings tL_inputThemeSettings2 = new TLRPC.TL_inputThemeSettings();
                            String str5 = c7cVar.a;
                            int i4 = d7c.a;
                            if ("Blue".equals(str5)) {
                                baseTheme = new TLRPC.TL_baseThemeClassic();
                            } else if ("Day".equals(str5)) {
                                baseTheme = new TLRPC.TL_baseThemeDay();
                            } else if ("Dark Blue".equals(str5)) {
                                baseTheme = new TLRPC.TL_baseThemeTinted();
                            } else if ("Arctic Blue".equals(str5)) {
                                baseTheme = new TLRPC.TL_baseThemeArctic();
                            } else if ("Night".equals(str5)) {
                                baseTheme = new TLRPC.TL_baseThemeNight();
                            }
                            tL_inputThemeSettings2.base_theme = baseTheme;
                            tL_inputThemeSettings2.accent_color = b7cVar.c;
                            int i5 = b7cVar.d;
                            if (i5 != 0) {
                                tL_inputThemeSettings2.flags |= 8;
                                tL_inputThemeSettings2.outbox_accent_color = i5;
                            }
                            int i6 = b7cVar.e;
                            if (i6 != 0) {
                                tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i6));
                                tL_inputThemeSettings2.flags |= 1;
                                int i7 = b7cVar.f;
                                if (i7 != 0) {
                                    tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i7));
                                    int i8 = b7cVar.g;
                                    if (i8 != 0) {
                                        tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i8));
                                        int i9 = b7cVar.h;
                                        if (i9 != 0) {
                                            tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i9));
                                        }
                                    }
                                }
                                tL_inputThemeSettings2.message_colors_animated = b7cVar.i;
                            }
                            tL_inputThemeSettings2.flags |= 2;
                            tL_inputThemeSettings2.wallpaper_settings = new TLRPC.TL_wallPaperSettings();
                            if (!TextUtils.isEmpty(b7cVar.o)) {
                                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                                tL_inputWallPaperSlug.slug = b7cVar.o;
                                tL_inputThemeSettings2.wallpaper = tL_inputWallPaperSlug;
                                TLRPC.WallPaperSettings wallPaperSettings = tL_inputThemeSettings2.wallpaper_settings;
                                wallPaperSettings.intensity = (int) (b7cVar.p * 100.0f);
                                wallPaperSettings.flags |= 8;
                            } else {
                                TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile = new TLRPC.TL_inputWallPaperNoFile();
                                tL_inputWallPaperNoFile.id = 0L;
                                tL_inputThemeSettings2.wallpaper = tL_inputWallPaperNoFile;
                            }
                            TLRPC.WallPaperSettings wallPaperSettings2 = tL_inputThemeSettings2.wallpaper_settings;
                            wallPaperSettings2.motion = b7cVar.q;
                            long j = b7cVar.j;
                            if (j != 0) {
                                wallPaperSettings2.background_color = (int) j;
                                wallPaperSettings2.flags |= 1;
                            }
                            long j2 = b7cVar.k;
                            if (j2 != 0) {
                                wallPaperSettings2.second_background_color = (int) j2;
                                wallPaperSettings2.flags |= 16;
                                wallPaperSettings2.rotation = cn.u1(b7cVar.n, true);
                            }
                            long j3 = b7cVar.l;
                            if (j3 != 0) {
                                TLRPC.WallPaperSettings wallPaperSettings3 = tL_inputThemeSettings2.wallpaper_settings;
                                wallPaperSettings3.third_background_color = (int) j3;
                                wallPaperSettings3.flags |= 32;
                            }
                            long j4 = b7cVar.m;
                            if (j4 != 0) {
                                TLRPC.WallPaperSettings wallPaperSettings4 = tL_inputThemeSettings2.wallpaper_settings;
                                wallPaperSettings4.fourth_background_color = (int) j4;
                                wallPaperSettings4.flags |= 64;
                            }
                            tL_inputThemeSettings = tL_inputThemeSettings2;
                        } else {
                            c7cVar.O = null;
                            c7cVar.N = null;
                            tL_theme = c7cVar.J;
                            tL_inputThemeSettings = null;
                        }
                        c7c c7cVar3 = c7cVar;
                        cq7Var = this;
                        getConnectionsManager().sendRequest(tLMethod_account_uploadTheme, new gq0(cq7Var, (Object) tL_theme, (Object) c7cVar3, (Object) tL_inputThemeSettings, (Object) b7cVar, (byte) 9));
                    }
                }
                cq7Var = this;
            }
        } else if (i == v28.X1) {
            String str6 = (String) objArr[0];
            String str7 = cq7Var.L2;
            if (str7 != null && str7.equals(str6)) {
                cq7Var.L2 = null;
            } else {
                String str8 = cq7Var.O2;
                if (str8 != null && str8.equals(str6)) {
                    cq7Var.O2 = null;
                    cq7Var.P2 = null;
                } else {
                    Object remove = hashMap.remove(str6);
                    boolean z = remove instanceof c7c;
                    int i10 = v28.O2;
                    if (z) {
                        c7c c7cVar4 = (c7c) remove;
                        c7cVar4.O = null;
                        c7cVar4.N = null;
                        cq7Var.getNotificationCenter().k(i10, c7cVar4, 0);
                    } else if (remove instanceof b7c) {
                        b7c b7cVar3 = (b7c) remove;
                        b7cVar3.u = null;
                        cq7Var.getNotificationCenter().k(i10, b7cVar3.b, b7cVar3);
                    }
                }
            }
        }
        if (i == v28.Y1) {
            String str9 = (String) objArr[0];
            String str10 = cq7Var.O2;
            if (str10 != null && str10.equals(str9)) {
                cq7Var.P2.r = ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue());
                return;
            }
            return;
        }
        int i11 = v28.J;
        SparseArray sparseArray = cq7Var.a0;
        if (i == i11) {
            if (!((Boolean) objArr[6]).booleanValue()) {
                Integer num = (Integer) objArr[0];
                Integer num2 = (Integer) objArr[1];
                Long l = (Long) objArr[3];
                ArrayList arrayList = (ArrayList) cq7Var.X.f(l.longValue());
                for (int i12 = 0; arrayList != null && i12 < arrayList.size(); i12++) {
                    qh7 qh7Var2 = (qh7) arrayList.get(i12);
                    if (qh7Var2 != null && (qh7Var2.i1() == num.intValue() || qh7Var2.k.local_id == num.intValue())) {
                        qh7Var2.k.id = num2.intValue();
                        qh7Var2.k.send_state = 0;
                    }
                    qh7 qh7Var3 = (qh7) sparseArray.get(num.intValue());
                    if (qh7Var3 != null) {
                        sparseArray.remove(num.intValue());
                        sparseArray.put(num2.intValue(), qh7Var3);
                    }
                }
                TLRPC.Dialog dialog = (TLRPC.Dialog) cq7Var.W.f(l.longValue());
                if (dialog != null && dialog.top_message == num.intValue()) {
                    dialog.top_message = num2.intValue();
                    cq7Var.getNotificationCenter().k(v28.r, new Object[0]);
                }
                if (im3.y(l.longValue())) {
                    TLRPC.ChatFull chatFull = (TLRPC.ChatFull) cq7Var.h1.f(-l.longValue());
                    TLRPC.Chat O0 = cq7Var.O0(Long.valueOf(-l.longValue()));
                    if (O0 != null && !fh2.N(O0) && !qh7.r3(num2.intValue()) && chatFull != null && chatFull.slowmode_seconds != 0) {
                        chatFull.slowmode_next_send_date = cq7Var.getConnectionsManager().getCurrentTime() + chatFull.slowmode_seconds;
                        chatFull.flags |= 262144;
                        cq7Var.getMessagesStorage().S1(chatFull, false);
                    }
                }
            }
        } else if (i == v28.n0) {
            TLRPC.Message message = (TLRPC.Message) objArr[0];
            if (message.peer_id.channel_id == 0 && (qh7Var = (qh7) sparseArray.get(message.id)) != null) {
                qh7Var.k.media = qh7.r1(message);
                if (qh7.r1(message).ttl_seconds != 0) {
                    if ((qh7.r1(message).photo instanceof TLRPC.TL_photoEmpty) || (qh7.r1(message).document instanceof TLRPC.TL_documentEmpty)) {
                        qh7Var.Z5();
                        cq7Var.getNotificationCenter().k(v28.h0, new Object[0]);
                    }
                }
            }
        } else if (i == v28.o5) {
            cq7Var.e3(false);
            cq7Var.getContactsController().J(true);
            if ((cq7Var.W3 && !cq7Var.getUserConfig().p()) || cq7Var.getUserConfig().p()) {
                cq7Var.getNotificationCenter().k(v28.s3, new Object[0]);
            }
        }
    }

    public final void e(qh7 qh7Var, TLRPC.SuggestedPost suggestedPost) {
        qh7 qh7Var2 = qh7Var;
        if (qh7Var2 != null && qh7Var2.k != null) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(qh7Var2);
            epa sendMessagesHelper = getSendMessagesHelper();
            long E0 = qh7.E0(qh7Var2.k);
            boolean z = !qh7.x3(qh7Var2.k);
            TLRPC.Message message = qh7Var2.k;
            if (message.suggested_post == null) {
                qh7Var2 = null;
            }
            sendMessagesHelper.p0(arrayList, E0, z, false, true, 0, 0, qh7Var2, -1, 0L, im3.n(message.saved_peer_id), fk7.b(suggestedPost));
        }
    }

    public final void e0(long j, TLRPC.User user) {
        f0(j, user, null, false, false);
    }

    public final String e1(long j) {
        if (j > 0) {
            TLRPC.User b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                return h03.m(0, b2.first_name, b2.last_name);
            }
            return null;
        }
        TLRPC.Chat O0 = O0(Long.valueOf(-j));
        if (O0 != null) {
            return O0.title;
        }
        return null;
    }

    public final kvc e2() {
        kvc kvcVar = this.Q2;
        if (kvcVar == null) {
            kvc kvcVar2 = new kvc(this.currentAccount);
            this.Q2 = kvcVar2;
            return kvcVar2;
        }
        return kvcVar;
    }

    public final void e3(boolean z) {
        cn.r(this.F4);
        zo7 zo7Var = this.R2;
        if (z) {
            zo7Var.d(this.currentAccount, 0);
        }
        zo7Var.c(this.currentAccount, 0, new so7(this, (byte) 1));
    }

    public final void e4(org.telegram.tgnet.TLRPC.Updates r37, boolean r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq7.e4(org.telegram.tgnet.TLRPC$Updates, boolean):void");
    }

    public final void e5(long j, boolean z, boolean z2) {
        if (!z) {
            ArrayList arrayList = this.s0;
            if (z2) {
                if (arrayList.contains(Long.valueOf(j))) {
                    return;
                }
                arrayList.add(Long.valueOf(j));
            } else {
                arrayList.remove(Long.valueOf(j));
                SparseArray sparseArray = (SparseArray) this.G0.f(j);
                if (sparseArray != null) {
                    int size = sparseArray.size();
                    for (int i = 0; i < size; i++) {
                        ((qh7) sparseArray.valueAt(i)).v0 = false;
                    }
                }
            }
        }
        Utilities.d.b(new cp1(this, z, z2, j, (byte) 3));
    }

    public final void f(TLRPC.Chat chat) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            cn.g3(new rm7(this, chat, (byte) 5));
        } else {
            g(chat);
        }
    }

    public final void f0(long j, TLRPC.User user, TLRPC.Chat chat, boolean z, boolean z2) {
        TLRPC.InputPeer r1;
        TLMethod_messages_deleteChatUser tLMethod_messages_deleteChatUser;
        TLMethod_messages_deleteChatUser tLMethod_messages_deleteChatUser2;
        if (user == null) {
            if (chat == null) {
                return;
            }
            r1 = p1(chat);
        } else {
            r1 = r1(user);
        }
        TLRPC.Chat O0 = O0(Long.valueOf(j));
        boolean T = fh2.T(O0);
        if (T) {
            if (lvc.D(user)) {
                if (O0.creator && z) {
                    TLMethod_channels_deleteChannel tLMethod_channels_deleteChannel = new TLMethod_channels_deleteChannel();
                    tLMethod_channels_deleteChannel.channel = k1(O0);
                    tLMethod_messages_deleteChatUser = tLMethod_channels_deleteChannel;
                } else {
                    TLMethod_channels_leaveChannel tLMethod_channels_leaveChannel = new TLMethod_channels_leaveChannel();
                    tLMethod_channels_leaveChannel.channel = k1(O0);
                    tLMethod_messages_deleteChatUser = tLMethod_channels_leaveChannel;
                }
            } else {
                if (fh2.Y(O0)) {
                    TLMethod_communities_toggleParticipantBanned tLMethod_communities_toggleParticipantBanned = new TLMethod_communities_toggleParticipantBanned();
                    tLMethod_communities_toggleParticipantBanned.participant = r1;
                    tLMethod_communities_toggleParticipantBanned.community = k1(O0);
                    tLMethod_messages_deleteChatUser2 = tLMethod_communities_toggleParticipantBanned;
                } else {
                    TLMethod_channels_editBanned tLMethod_channels_editBanned = new TLMethod_channels_editBanned();
                    tLMethod_channels_editBanned.channel = k1(O0);
                    tLMethod_channels_editBanned.participant = r1;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights = new TLRPC.TL_chatBannedRights();
                    tLMethod_channels_editBanned.banned_rights = tL_chatBannedRights;
                    tL_chatBannedRights.view_messages = true;
                    tL_chatBannedRights.send_media = true;
                    tL_chatBannedRights.send_messages = true;
                    tL_chatBannedRights.send_stickers = true;
                    tL_chatBannedRights.send_gifs = true;
                    tL_chatBannedRights.send_games = true;
                    tL_chatBannedRights.send_inline = true;
                    tL_chatBannedRights.embed_links = true;
                    tL_chatBannedRights.pin_messages = true;
                    tL_chatBannedRights.send_polls = true;
                    tL_chatBannedRights.invite_users = true;
                    tL_chatBannedRights.change_info = true;
                    tL_chatBannedRights.edit_rank = true;
                    tL_chatBannedRights.send_reactions = true;
                    tLMethod_messages_deleteChatUser2 = tLMethod_channels_editBanned;
                }
                tLMethod_messages_deleteChatUser = tLMethod_messages_deleteChatUser2;
            }
        } else if (z) {
            TLMethod_messages_deleteChat tLMethod_messages_deleteChat = new TLMethod_messages_deleteChat();
            tLMethod_messages_deleteChat.chat_id = j;
            getConnectionsManager().sendRequest(tLMethod_messages_deleteChat, new jj2((byte) 0));
            return;
        } else {
            TLMethod_messages_deleteChatUser tLMethod_messages_deleteChatUser3 = new TLMethod_messages_deleteChatUser();
            tLMethod_messages_deleteChatUser3.chat_id = j;
            tLMethod_messages_deleteChatUser3.user_id = u1(user);
            tLMethod_messages_deleteChatUser3.revoke_history = true;
            tLMethod_messages_deleteChatUser = tLMethod_messages_deleteChatUser3;
        }
        if (lvc.D(user)) {
            V(0, -j, z2);
        }
        getConnectionsManager().sendRequest(tLMethod_messages_deleteChatUser, new gl7(this, T, user, j), 64);
    }

    public final TLObject f2(long j) {
        Long valueOf = Long.valueOf(j);
        ConcurrentHashMap concurrentHashMap = this.d;
        if (concurrentHashMap.containsKey(valueOf)) {
            return (TLObject) concurrentHashMap.get(Long.valueOf(j));
        }
        long j2 = -j;
        Long valueOf2 = Long.valueOf(j2);
        ConcurrentHashMap concurrentHashMap2 = this.b;
        if (concurrentHashMap2.containsKey(valueOf2)) {
            return (TLObject) concurrentHashMap2.get(Long.valueOf(j2));
        }
        return null;
    }

    public final void f3(long j, boolean z) {
        LongSparseIntArray longSparseIntArray = this.w1;
        if ((SystemClock.elapsedRealtime() / 1000) - longSparseIntArray.get(j) < 60) {
            return;
        }
        longSparseIntArray.put(j, (int) (SystemClock.elapsedRealtime() / 1000));
        if (z) {
            qs7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new tr7(messagesStorage, j, (byte) 6));
            return;
        }
        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
        tLMethod_channels_getParticipants.channel = j1(j);
        tLMethod_channels_getParticipants.limit = 100;
        tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        getConnectionsManager().sendRequest(tLMethod_channels_getParticipants, new hk7(this, j, (byte) 0));
    }

    public final void f4(int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq7.f4(int, int):void");
    }

    public final void f5(long j, boolean z, boolean z2) {
        ArrayList arrayList;
        if (z) {
            arrayList = this.u0;
        } else {
            arrayList = this.t0;
        }
        if (z2) {
            if (arrayList.contains(Long.valueOf(j))) {
                return;
            }
            arrayList.add(Long.valueOf(j));
            return;
        }
        arrayList.remove(Long.valueOf(j));
    }

    public final void g(TLRPC.Chat chat) {
        Long valueOf = Long.valueOf(chat.id);
        HashMap hashMap = this.h;
        TLRPC.Chat chat2 = (TLRPC.Chat) hashMap.get(valueOf);
        boolean z = chat.call_active;
        int i = v28.B2;
        if (z && chat.call_not_empty && chat.migrated_to == null && !fh2.r0(chat)) {
            if (chat2 == null) {
                hashMap.put(Long.valueOf(chat.id), chat);
                getNotificationCenter().k(i, new Object[0]);
            }
        } else if (chat2 == null) {
        } else {
            hashMap.remove(Long.valueOf(chat.id));
            getNotificationCenter().k(i, new Object[0]);
        }
    }

    public final void g0(long j, int i, long j2) {
        qs7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.J(new ir7(messagesStorage, i, j, j2, (byte) 5));
        TLMethod_messages_deleteParticipantReaction tLMethod_messages_deleteParticipantReaction = new TLMethod_messages_deleteParticipantReaction();
        tLMethod_messages_deleteParticipantReaction.peer = n1(j);
        tLMethod_messages_deleteParticipantReaction.participant = n1(j2);
        tLMethod_messages_deleteParticipantReaction.msg_id = i;
        getConnectionsManager().sendRequestTyped(tLMethod_messages_deleteParticipantReaction, new oc((byte) 0), new il7(this, (byte) 6));
    }

    public final TLObject g2(String str) {
        if (str != null && str.length() != 0) {
            return (TLObject) this.e.get(str.toLowerCase());
        }
        return null;
    }

    public final void g3(Long l, d64 d64Var, int i) {
        HashSet hashSet = this.s1;
        if (d64Var == null && (hashSet.contains(l) || this.t1.contains(l))) {
            return;
        }
        hashSet.add(l);
        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
        l.getClass();
        tLMethod_channels_getParticipants.channel = k1(O0(l));
        tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        tLMethod_channels_getParticipants.offset = 0;
        tLMethod_channels_getParticipants.limit = i;
        getConnectionsManager().sendRequest(tLMethod_channels_getParticipants, new vi5(this, l, d64Var, (byte) 19));
    }

    public final void g4(TLRPC.Chat chat, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (chat != null) {
            Long valueOf = Long.valueOf(chat.id);
            ConcurrentHashMap concurrentHashMap = this.b;
            TLRPC.Chat chat2 = (TLRPC.Chat) concurrentHashMap.get(valueOf);
            if (chat2 != chat) {
                ConcurrentHashMap concurrentHashMap2 = this.e;
                if (chat2 != null && !TextUtils.isEmpty(chat2.username)) {
                    concurrentHashMap2.remove(chat2.username.toLowerCase());
                }
                if (chat2 != null && chat2.usernames != null) {
                    for (int i9 = 0; i9 < chat2.usernames.size(); i9++) {
                        TLRPC.TL_username tL_username = chat2.usernames.get(i9);
                        if (tL_username != null && !TextUtils.isEmpty(tL_username.username)) {
                            concurrentHashMap2.remove(tL_username.username.toLowerCase());
                        }
                    }
                }
                if (!TextUtils.isEmpty(chat.username)) {
                    concurrentHashMap2.put(chat.username.toLowerCase(), chat);
                }
                if (chat.usernames != null) {
                    for (int i10 = 0; i10 < chat.usernames.size(); i10++) {
                        TLRPC.TL_username tL_username2 = chat.usernames.get(i10);
                        if (tL_username2 != null && !TextUtils.isEmpty(tL_username2.username) && tL_username2.active) {
                            concurrentHashMap2.put(tL_username2.username.toLowerCase(), chat);
                        }
                    }
                }
                D5(-chat.id, chat.emoji_status);
                if (chat2 != null && chat2.access_hash == 0) {
                    long j = chat.fromMessageDialogId;
                    if (j != 0 && (i8 = chat.fromMessageId) != 0) {
                        chat2.fromMessageDialogId = j;
                        chat2.fromMessageId = i8;
                    }
                }
                if (chat.min) {
                    if (chat2 != null) {
                        if (!z) {
                            LruCache lruCache = e2().b;
                            String str = chat2.username;
                            if (str != null && !TextUtils.equals(str, chat.username)) {
                                lruCache.remove(chat2.username);
                                String str2 = chat.username;
                                if (str2 != null) {
                                    lruCache.put(str2, new jvc(-chat.id));
                                }
                            }
                            chat2.title = chat.title;
                            chat2.photo = chat.photo;
                            chat2.broadcast = chat.broadcast;
                            chat2.verified = chat.verified;
                            chat2.megagroup = chat.megagroup;
                            chat2.call_not_empty = chat.call_not_empty;
                            chat2.call_active = chat.call_active;
                            chat2.monoforum = chat.monoforum;
                            chat2.broadcast_messages_allowed = chat.broadcast_messages_allowed;
                            if ((chat.flags2 & 262144) != 0) {
                                chat2.linked_monoforum_id = chat.linked_monoforum_id;
                                chat2.flags2 |= 262144;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = chat.default_banned_rights;
                            if (tL_chatBannedRights != null) {
                                chat2.default_banned_rights = tL_chatBannedRights;
                                chat2.flags |= 262144;
                            }
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = chat.admin_rights;
                            if (tL_chatAdminRights != null) {
                                chat2.admin_rights = tL_chatAdminRights;
                                chat2.flags |= 16384;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = chat.banned_rights;
                            if (tL_chatBannedRights2 != null) {
                                chat2.banned_rights = tL_chatBannedRights2;
                                chat2.flags |= 32768;
                            }
                            String str3 = chat.username;
                            if (str3 != null) {
                                chat2.username = str3;
                                chat2.flags |= 64;
                            } else {
                                chat2.flags &= -65;
                                chat2.username = null;
                            }
                            int i11 = chat.participants_count;
                            if (i11 != 0) {
                                chat2.participants_count = i11;
                            }
                            f(chat2);
                            boolean z2 = chat2.forum;
                            boolean z3 = chat.forum;
                            if (z2 != z3) {
                                chat2.forum = z3;
                                int i12 = chat2.flags;
                                if (z3) {
                                    chat2.flags = i12 | 1073741824;
                                } else {
                                    chat2.flags = i12 & (-1073741825);
                                }
                                getNotificationCenter().k(v28.A5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                            }
                        }
                    } else {
                        concurrentHashMap.put(Long.valueOf(chat.id), chat);
                        f(chat);
                    }
                } else {
                    if (!z) {
                        if (chat2 != null) {
                            if (chat.version != chat2.version) {
                                this.u1.delete(chat.id);
                            }
                            int i13 = chat2.participants_count;
                            if (i13 != 0 && chat.participants_count == 0) {
                                chat.participants_count = i13;
                                chat.flags |= 131072;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = chat2.banned_rights;
                            if (tL_chatBannedRights3 != null) {
                                i2 = tL_chatBannedRights3.flags;
                            } else {
                                i2 = 0;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights4 = chat.banned_rights;
                            if (tL_chatBannedRights4 != null) {
                                i3 = tL_chatBannedRights4.flags;
                            } else {
                                i3 = 0;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights5 = chat2.default_banned_rights;
                            if (tL_chatBannedRights5 != null) {
                                i4 = tL_chatBannedRights5.flags;
                            } else {
                                i4 = 0;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights6 = chat.default_banned_rights;
                            if (tL_chatBannedRights6 != null) {
                                i5 = tL_chatBannedRights6.flags;
                            } else {
                                i5 = 0;
                            }
                            chat2.default_banned_rights = tL_chatBannedRights6;
                            int i14 = chat2.flags;
                            if (tL_chatBannedRights6 == null) {
                                i6 = i14 & (-262145);
                                chat2.flags = i6;
                            } else {
                                i6 = i14 | 262144;
                                chat2.flags = i6;
                            }
                            chat2.banned_rights = tL_chatBannedRights4;
                            if (tL_chatBannedRights4 == null) {
                                i7 = i6 & (-32769);
                                chat2.flags = i7;
                            } else {
                                i7 = i6 | 32768;
                                chat2.flags = i7;
                            }
                            TLRPC.TL_chatAdminRights tL_chatAdminRights2 = chat.admin_rights;
                            chat2.admin_rights = tL_chatAdminRights2;
                            if (tL_chatAdminRights2 == null) {
                                chat2.flags = i7 & (-16385);
                            } else {
                                chat2.flags = i7 | 16384;
                            }
                            if (chat.stories_hidden_min) {
                                chat.stories_hidden = chat2.stories_hidden;
                            }
                            if (i2 != i3 || i4 != i5) {
                                cn.g3(new rm7(this, chat, (byte) 2));
                            }
                        }
                        concurrentHashMap.put(Long.valueOf(chat.id), chat);
                    } else if (chat2 == null) {
                        concurrentHashMap.put(Long.valueOf(chat.id), chat);
                    } else if (chat2.min) {
                        chat.title = chat2.title;
                        chat.photo = chat2.photo;
                        chat.broadcast = chat2.broadcast;
                        chat.verified = chat2.verified;
                        chat.megagroup = chat2.megagroup;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights7 = chat2.default_banned_rights;
                        if (tL_chatBannedRights7 != null) {
                            chat.default_banned_rights = tL_chatBannedRights7;
                            chat.flags |= 262144;
                        }
                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = chat2.admin_rights;
                        if (tL_chatAdminRights3 != null) {
                            chat.admin_rights = tL_chatAdminRights3;
                            chat.flags |= 16384;
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights8 = chat2.banned_rights;
                        if (tL_chatBannedRights8 != null) {
                            chat.banned_rights = tL_chatBannedRights8;
                            chat.flags |= 32768;
                        }
                        String str4 = chat2.username;
                        if (str4 != null) {
                            chat.username = str4;
                            i = chat.flags | 64;
                            chat.flags = i;
                        } else {
                            i = chat.flags & (-65);
                            chat.flags = i;
                            chat.username = null;
                        }
                        int i15 = chat2.participants_count;
                        if (i15 != 0 && chat.participants_count == 0) {
                            chat.participants_count = i15;
                            chat.flags = i | 131072;
                        }
                        concurrentHashMap.put(Long.valueOf(chat.id), chat);
                    }
                    f(chat);
                }
                if (chat2 != null && chat2.forum != chat.forum) {
                    cn.g3(new rm7(this, chat, (byte) 3));
                }
                if (chat2 != null && chat2.collapsed_in_dialogs != chat.collapsed_in_dialogs) {
                    cn.g3(new rm7(this, chat, (byte) 4));
                }
                if (chat instanceof TLRPC.TL_community) {
                    long j2 = chat.id;
                    if (P0(j2) == null) {
                        getMessagesStorage().H0(j2, false, null, false, false, 0);
                        j3(0, j2, false);
                    }
                }
            }
        }
    }

    public final void g5(long j, TLRPC.User user, TLRPC.Chat chat, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar, f31 f31Var) {
        if ((user == null && chat == null) || tL_chatBannedRights == null) {
            return;
        }
        TLMethod_channels_editBanned tLMethod_channels_editBanned = new TLMethod_channels_editBanned();
        tLMethod_channels_editBanned.channel = j1(j);
        if (user != null) {
            tLMethod_channels_editBanned.participant = r1(user);
        } else {
            tLMethod_channels_editBanned.participant = p1(chat);
        }
        tLMethod_channels_editBanned.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequest(tLMethod_channels_editBanned, new ui5(this, j, f31Var, eVar, tLMethod_channels_editBanned, z));
    }

    public final void h() {
        TLRPC.TL_userForeign_old2 tL_userForeign_old2 = new TLRPC.TL_userForeign_old2();
        tL_userForeign_old2.phone = "333";
        tL_userForeign_old2.id = 333000L;
        tL_userForeign_old2.first_name = "Telegram";
        tL_userForeign_old2.last_name = "";
        tL_userForeign_old2.status = null;
        tL_userForeign_old2.photo = new TLRPC.TL_userProfilePhotoEmpty();
        o4(tL_userForeign_old2, true, false);
        TLRPC.TL_userForeign_old2 tL_userForeign_old22 = new TLRPC.TL_userForeign_old2();
        tL_userForeign_old22.phone = "42777";
        tL_userForeign_old22.id = 777000L;
        tL_userForeign_old22.verified = true;
        tL_userForeign_old22.first_name = "Telegram";
        tL_userForeign_old22.last_name = "Notifications";
        tL_userForeign_old22.status = null;
        tL_userForeign_old22.photo = new TLRPC.TL_userProfilePhotoEmpty();
        o4(tL_userForeign_old22, true, false);
    }

    public final void h0(long j, int i, TLRPC.InputPeer inputPeer) {
        long m = im3.m(inputPeer);
        int[] iArr = {i};
        qg2 qg2Var = new qg2(this, m, j, inputPeer, i, iArr);
        if (iArr[0] <= 0 && m == 0) {
            qs7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new dp6(messagesStorage, j, new sw1(iArr, qg2Var, (byte) 1), (byte) 19));
            return;
        }
        qg2Var.run();
    }

    public final void h3() {
        if (k3b.n(this.currentAccount).a || this.f2) {
            return;
        }
        this.f2 = true;
        getConnectionsManager().sendRequest(new TLMethod_updates_getState(), new kk7(this, (byte) 21));
    }

    public final void h4(TLRPC.ChatFull chatFull) {
        this.h1.k(chatFull.id, chatFull);
        this.o4.N(-chatFull.id);
    }

    public final void h5(boolean z) {
        if (this.V3 != z) {
            SharedPreferences.Editor edit = this.d4.edit();
            this.V3 = z;
            edit.putBoolean("savedViewAsChats", z).apply();
        }
    }

    public final void i(ArrayList arrayList, long j) {
        int i;
        jv6 jv6Var = this.G0;
        SparseArray sparseArray = (SparseArray) jv6Var.f(j);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            jv6Var.k(j, sparseArray);
            this.H0++;
        }
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((qh7) sparseArray.valueAt(i2)).v0 = false;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        int size2 = arrayList.size();
        int i3 = Integer.MAX_VALUE;
        boolean z = false;
        for (int i4 = 0; i4 < size2; i4++) {
            qh7 qh7Var = (qh7) arrayList.get(i4);
            if (qh7Var.D == 17) {
                TLRPC.MessageMedia messageMedia = qh7Var.k.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                    TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) messageMedia).poll;
                    if (!poll.closed && (i = poll.close_date) != 0) {
                        if (i <= currentTime) {
                            z = true;
                        } else {
                            i3 = Math.min(i3, i - currentTime);
                        }
                    }
                    int i1 = qh7Var.i1();
                    qh7 qh7Var2 = (qh7) sparseArray.get(i1);
                    if (qh7Var2 != null) {
                        qh7Var2.v0 = true;
                    } else {
                        sparseArray.put(i1, qh7Var);
                    }
                }
            }
        }
        if (z) {
            this.I0 = 0L;
        } else if (i3 < 5) {
            this.I0 = Math.min(this.I0, System.currentTimeMillis() - ((5 - i3) * 1000));
        }
    }

    public final void i0(TLRPC.Chat chat, TLRPC.User user, TLRPC.Chat chat2) {
        long j;
        if (user != null) {
            j = user.id;
        } else if (chat2 != null) {
            j = chat2.id;
        } else {
            j = 0;
        }
        U(-chat.id, j);
    }

    public final dh2 i1(long j, boolean z, ve6 ve6Var) {
        TLRPC.InputGroupCall inputGroupCall;
        TLRPC.ChatFull P0 = P0(j);
        if (P0 != null && (inputGroupCall = P0.call) != null) {
            dh2 dh2Var = (dh2) this.i1.f(inputGroupCall.id);
            if (dh2Var == null && z) {
                Long valueOf = Long.valueOf(j);
                HashSet hashSet = this.r1;
                if (!hashSet.contains(valueOf)) {
                    hashSet.add(Long.valueOf(j));
                    if (P0.call != null) {
                        TLMethod_phone_getGroupCall tLMethod_phone_getGroupCall = new TLMethod_phone_getGroupCall();
                        tLMethod_phone_getGroupCall.call = P0.call;
                        tLMethod_phone_getGroupCall.limit = 20;
                        getConnectionsManager().sendRequest(tLMethod_phone_getGroupCall, new rl7(this, j, ve6Var, (byte) 11));
                    }
                }
            }
            if (dh2Var == null || !(dh2Var.b instanceof TLRPC.TL_groupCallDiscarded)) {
                return dh2Var;
            }
            return null;
        }
        return null;
    }

    public final void i3(int i, int i2, int i3, boolean z, cl7 cl7Var) {
        long j;
        TLRPC.InputPeer tL_inputPeerChat;
        int i4;
        jv6 jv6Var;
        int m;
        SparseBooleanArray sparseBooleanArray = this.Y1;
        if (!sparseBooleanArray.get(i) && !this.j2) {
            boolean z2 = true;
            sparseBooleanArray.put(i, true);
            int i5 = v28.r;
            getNotificationCenter().k(i5, new Object[0]);
            if (e41.a) {
                StringBuilder p = yw2.p("folderId = ", i, " load cacheOffset = ", i2, " count = ");
                p.append(i3);
                p.append(" cache = ");
                p.append(z);
                rk4.b(p.toString());
            }
            long[] jArr = null;
            if (z) {
                qs7 messagesStorage = getMessagesStorage();
                if (i2 == 0) {
                    i4 = 0;
                } else {
                    i4 = this.X1.get(i, 0);
                }
                z2 = (i == 0 && i2 == 0) ? false : false;
                if (z2 && (m = (jv6Var = messagesStorage.getMediaDataController().x1).m()) > 0) {
                    jArr = new long[m];
                    for (int i6 = 0; i6 < m; i6++) {
                        if (((jv6) jv6Var.n(i6)).f(0L) != null) {
                            jArr[i6] = jv6Var.j(i6);
                        }
                    }
                }
                messagesStorage.a.b(new pq7(messagesStorage, i, i4, i3, jArr, z2));
                return;
            }
            TLMethod_messages_getDialogs tLMethod_messages_getDialogs = new TLMethod_messages_getDialogs();
            tLMethod_messages_getDialogs.limit = i3;
            tLMethod_messages_getDialogs.exclude_pinned = true;
            if (i != 0) {
                tLMethod_messages_getDialogs.flags |= 2;
                tLMethod_messages_getDialogs.folder_id = i;
            }
            long[] g = getUserConfig().g(i);
            long j2 = g[0];
            if (j2 != -1) {
                if (j2 == 2147483647L) {
                    this.Z1.put(i, true);
                    this.a2.put(i, true);
                    sparseBooleanArray.put(i, false);
                    getNotificationCenter().k(i5, new Object[0]);
                    return;
                }
                int i7 = (int) j2;
                tLMethod_messages_getDialogs.offset_id = i7;
                tLMethod_messages_getDialogs.offset_date = (int) g[1];
                if (i7 == 0) {
                    tLMethod_messages_getDialogs.offset_peer = new TLRPC.TL_inputPeerEmpty();
                } else {
                    if (g[4] != 0) {
                        tL_inputPeerChat = new TLRPC.TL_inputPeerChannel();
                        tLMethod_messages_getDialogs.offset_peer = tL_inputPeerChat;
                        tL_inputPeerChat.channel_id = g[4];
                    } else if (g[2] != 0) {
                        TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                        tLMethod_messages_getDialogs.offset_peer = tL_inputPeerUser;
                        tL_inputPeerUser.user_id = g[2];
                        tL_inputPeerChat = tL_inputPeerUser;
                    } else {
                        tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
                        tLMethod_messages_getDialogs.offset_peer = tL_inputPeerChat;
                        tL_inputPeerChat.chat_id = g[3];
                    }
                    tL_inputPeerChat.access_hash = g[5];
                }
            } else {
                ArrayList Y0 = Y0(i);
                int size = Y0.size() - 1;
                while (true) {
                    if (size >= 0) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) Y0.get(size);
                        if (!dialog.pinned && !im3.B(dialog.id) && dialog.top_message > 0) {
                            ArrayList arrayList = (ArrayList) this.X.f(dialog.id);
                            qh7 qh7Var = null;
                            if (arrayList != null) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    qh7 qh7Var2 = (qh7) arrayList.get(i8);
                                    if (qh7Var2 != null && (qh7Var == null || qh7Var2.i1() > qh7Var.i1())) {
                                        qh7Var = (qh7) arrayList.get(i8);
                                    }
                                }
                            }
                            if (qh7Var != null && qh7Var.i1() > 0) {
                                TLRPC.Message message = qh7Var.k;
                                tLMethod_messages_getDialogs.offset_date = message.date;
                                tLMethod_messages_getDialogs.offset_id = message.id;
                                TLRPC.Peer peer = message.peer_id;
                                long j3 = peer.channel_id;
                                if (j3 == 0) {
                                    j3 = peer.chat_id;
                                    if (j3 == 0) {
                                        j = peer.user_id;
                                        tLMethod_messages_getDialogs.offset_peer = n1(j);
                                    }
                                }
                                j = -j3;
                                tLMethod_messages_getDialogs.offset_peer = n1(j);
                            }
                        }
                        size--;
                    } else {
                        tLMethod_messages_getDialogs.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        break;
                    }
                }
            }
            getConnectionsManager().sendRequest(tLMethod_messages_getDialogs, new qm7(this, i, i3, cl7Var, (byte) 0));
        }
    }

    public final void i4(ArrayList arrayList, boolean z) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                g4((TLRPC.Chat) arrayList.get(i), z);
            }
        }
    }

    public final void i5(int i, long j) {
        if (i == 0) {
            this.d1 = j;
        } else if (i == 1) {
            this.e1 = j;
        } else if (i == 2) {
            this.f1 = j;
        }
    }

    public final void j(final long j, final TLRPC.User user, int i, String str, final e eVar, final boolean z, final Runnable runnable, final op7 op7Var, final cxc cxcVar, boolean z2) {
        boolean z3;
        final boolean z4;
        TLMethod_messages_addChatUser tLMethod_messages_addChatUser;
        if (user == null) {
            if (op7Var != null) {
                op7Var.b(null);
            }
            if (cxcVar != null) {
                cxcVar.a(null);
                return;
            }
            return;
        }
        final TLRPC.Chat O0 = O0(Long.valueOf(j));
        final boolean T = fh2.T(O0);
        if (T && O0.megagroup) {
            z3 = true;
        } else {
            z3 = false;
        }
        final boolean z6 = z3;
        final TLRPC.InputUser u1 = u1(user);
        if (str != null && (!T || z6)) {
            TLMethod_messages_startBot tLMethod_messages_startBot = new TLMethod_messages_startBot();
            tLMethod_messages_startBot.bot = u1;
            if (T) {
                tLMethod_messages_startBot.peer = n1(-j);
            } else {
                TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
                tLMethod_messages_startBot.peer = tL_inputPeerChat;
                tL_inputPeerChat.chat_id = j;
            }
            tLMethod_messages_startBot.start_param = str;
            tLMethod_messages_startBot.random_id = Utilities.b.nextLong();
            z4 = z2;
            tLMethod_messages_addChatUser = tLMethod_messages_startBot;
        } else if (T) {
            if (u1 instanceof TLRPC.TL_inputUserSelf) {
                Long valueOf = Long.valueOf(j);
                ArrayList arrayList = this.n;
                if (arrayList.contains(valueOf)) {
                    if (op7Var != null) {
                        op7Var.b(null);
                        return;
                    }
                    return;
                }
                TLMethod_channels_joinChannel tLMethod_channels_joinChannel = new TLMethod_channels_joinChannel();
                tLMethod_channels_joinChannel.channel = j1(j);
                z4 = z2;
                tLMethod_channels_joinChannel.for_news = z4;
                arrayList.add(Long.valueOf(j));
                tLMethod_messages_addChatUser = tLMethod_channels_joinChannel;
            } else {
                z4 = z2;
                TLMethod_channels_inviteToChannel tLMethod_channels_inviteToChannel = new TLMethod_channels_inviteToChannel();
                tLMethod_channels_inviteToChannel.channel = j1(j);
                tLMethod_channels_inviteToChannel.users.add(u1);
                tLMethod_messages_addChatUser = tLMethod_channels_inviteToChannel;
            }
        } else {
            z4 = z2;
            TLMethod_messages_addChatUser tLMethod_messages_addChatUser2 = new TLMethod_messages_addChatUser();
            tLMethod_messages_addChatUser2.chat_id = j;
            tLMethod_messages_addChatUser2.fwd_limit = i;
            tLMethod_messages_addChatUser2.user_id = u1;
            tLMethod_messages_addChatUser = tLMethod_messages_addChatUser2;
        }
        final TLMethod_messages_addChatUser tLMethod_messages_addChatUser3 = tLMethod_messages_addChatUser;
        getConnectionsManager().sendRequest(tLMethod_messages_addChatUser3, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                TLRPC.Updates updates;
                boolean z7;
                TLRPC.User user2;
                cq7 cq7Var;
                e eVar2;
                cq7 cq7Var2 = cq7.this;
                boolean z8 = T;
                TLRPC.InputUser inputUser = u1;
                long j2 = j;
                if (z8 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    cn.g3(new xk7(cq7Var2, j2, (byte) 10));
                }
                cxc cxcVar2 = cxcVar;
                Runnable runnable2 = runnable;
                TLRPC.User user3 = user;
                if (tL_error != null) {
                    if ("JOIN_GUARD_TIMEOUT".equals(tL_error.text)) {
                        cn.g3(new td7(cxcVar2, runnable2, (byte) 17));
                        return;
                    } else if ("PRIVACY_PREMIUM_REQUIRED".equals(tL_error.text)) {
                        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = new TLRPC.TL_messages_invitedUsers();
                        tL_messages_invitedUsers.updates = new TLRPC.TL_updates();
                        TLRPC.TL_missingInvitee tL_missingInvitee = new TLRPC.TL_missingInvitee();
                        tL_missingInvitee.user_id = user3.id;
                        tL_missingInvitee.premium_would_allow_invite = true;
                        tL_missingInvitee.premium_required_for_pm = true;
                        tL_messages_invitedUsers.missing_invitees.add(tL_missingInvitee);
                        cn.g3(new bn7(cq7Var2, cxcVar2, tL_messages_invitedUsers, j2, (byte) 0));
                        return;
                    } else {
                        cn.g3(new hq0(cxcVar2, (byte) 10));
                        if ("USER_ALREADY_PARTICIPANT".equals(tL_error.text) && z) {
                            if (runnable2 != null) {
                                cn.g3(runnable2);
                                return;
                            }
                            return;
                        }
                        op7 op7Var2 = op7Var;
                        e eVar3 = eVar;
                        TLMethod tLMethod = tLMethod_messages_addChatUser3;
                        boolean z9 = z6;
                        if (op7Var2 != null) {
                            z37 z37Var = new z37(cq7Var2, op7Var2, tL_error, eVar3, tLMethod, z8, z9);
                            cq7Var = cq7Var2;
                            eVar2 = eVar3;
                            cn.g3(z37Var);
                        } else {
                            cq7Var = cq7Var2;
                            eVar2 = eVar3;
                        }
                        cn.g3(new cn7(cq7Var, op7Var2, tL_error, eVar2, tLMethod, z8, z9, inputUser, (byte) 0));
                        return;
                    }
                }
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = null;
                if (tLObject instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) tLObject).updates;
                } else if (tLObject instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    cn.g3(new gj2(cq7Var2, (TLRPC.TL_chatInviteJoinResultWebView) tLObject, j2, (byte) 3));
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_invitedUsers) {
                    tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) tLObject;
                    updates = tL_messages_invitedUsers2.updates;
                } else if (tLObject instanceof TLRPC.Updates) {
                    updates = (TLRPC.Updates) tLObject;
                } else {
                    rk4.d("unexpected " + tLObject + " in addUserToChat");
                    cn.g3(new hq0(cxcVar2, (byte) 11));
                    return;
                }
                int i2 = 0;
                while (true) {
                    if (i2 < updates.updates.size()) {
                        TLRPC.Update update = updates.updates.get(i2);
                        if ((update instanceof TL_update.TL_updateNewChannelMessage) && (((TL_update.TL_updateNewChannelMessage) update).message.action instanceof TLRPC.TL_messageActionChatAddUser)) {
                            z7 = true;
                            break;
                        }
                        i2++;
                    } else {
                        z7 = false;
                        break;
                    }
                }
                cq7Var2.e4(updates, false);
                if (tL_messages_invitedUsers2 != null && !tL_messages_invitedUsers2.missing_invitees.isEmpty()) {
                    cn.g3(new dn7(cq7Var2, updates, cxcVar2, tL_messages_invitedUsers2, j2, (byte) 0));
                    return;
                }
                TLRPC.Updates updates2 = updates;
                if (z8) {
                    if (!z4 && !z7 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                        cq7Var2.C0(j2, true);
                    }
                    cn.h3(new xk7(cq7Var2, j2, (byte) 13), 1000L);
                }
                if (z8 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    cn.g3(new xk7(cq7Var2, j2, (byte) 11));
                    user2 = user3;
                    cq7Var2.getMessagesStorage().W1(-j2, j2, new ArrayList(), null);
                } else {
                    user2 = user3;
                }
                if (runnable2 != null) {
                    cn.g3(new vt6((Object) cq7Var2, (Object) updates2, (Object) runnable2, (byte) 28));
                }
                if (cxcVar2 != null) {
                    cn.g3(new hq0(cxcVar2, (byte) 9));
                }
                if (lvc.D(user2) && !fh2.V(O0) && z7) {
                    cn.g3(new xk7(cq7Var2, j2, (byte) 12));
                }
            }
        });
    }

    public final void j0(TLRPC.Chat chat, TLRPC.User user, TLRPC.Chat chat2, int i) {
        long j;
        TLRPC.InputPeer p1;
        if (user != null) {
            j = user.id;
        } else if (chat2 != null) {
            j = chat2.id;
        } else {
            j = 0;
        }
        long j2 = j;
        if (i == 0) {
            qs7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new vq7(messagesStorage, -chat.id, j2, (byte) 3));
        }
        TLMethod_channels_deleteParticipantHistory tLMethod_channels_deleteParticipantHistory = new TLMethod_channels_deleteParticipantHistory();
        tLMethod_channels_deleteParticipantHistory.channel = k1(chat);
        if (user != null) {
            p1 = r1(user);
        } else {
            p1 = p1(chat2);
        }
        tLMethod_channels_deleteParticipantHistory.participant = p1;
        getConnectionsManager().sendRequest(tLMethod_channels_deleteParticipantHistory, new vw0(this, chat, user, chat2, (byte) 11));
    }

    public final TLRPC.InputChannel j1(long j) {
        return k1(O0(Long.valueOf(j)));
    }

    public final void j2(long j, TLRPC.User user, TLRPC.Chat chat) {
        if (user != null || chat != null) {
            SharedPreferences.Editor edit = this.c4.edit();
            edit.putInt("dialog_bar_vis3" + j, 3);
            edit.remove("dialog_bar_invite" + j);
            edit.commit();
            if (!im3.B(j)) {
                TLMethod_messages_hidePeerSettingsBar tLMethod_messages_hidePeerSettingsBar = new TLMethod_messages_hidePeerSettingsBar();
                if (user != null) {
                    tLMethod_messages_hidePeerSettingsBar.peer = n1(user.id);
                } else {
                    tLMethod_messages_hidePeerSettingsBar.peer = n1(-chat.id);
                }
                getConnectionsManager().sendRequest(tLMethod_messages_hidePeerSettingsBar, new jj2((byte) 0));
            }
        }
    }

    public final void j3(final int r11, final long r12, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq7.j3(int, long, boolean):void");
    }

    public final boolean j4(SharedPreferences.Editor editor, long j, boolean z) {
        if (j > 0 && v2(j) != z) {
            if (z) {
                editor.putBoolean("dialog_bar_spam" + j, true);
            } else {
                editor.remove("dialog_bar_spam" + j);
            }
            return true;
        }
        return false;
    }

    public final void j5(final long j, final TLRPC.User user, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, final boolean z, final e eVar, boolean z2, boolean z3, String str2, final Runnable runnable, final op7 op7Var) {
        boolean z4;
        if (user != null && tL_chatAdminRights != null) {
            final TLRPC.Chat O0 = O0(Long.valueOf(j));
            final boolean Y = fh2.Y(O0);
            if (fh2.T(O0)) {
                final TLMethod_channels_editAdmin tLMethod_channels_editAdmin = new TLMethod_channels_editAdmin();
                tLMethod_channels_editAdmin.channel = k1(O0);
                tLMethod_channels_editAdmin.user_id = u1(user);
                tLMethod_channels_editAdmin.admin_rights = tL_chatAdminRights;
                if (!TextUtils.isEmpty(str)) {
                    tLMethod_channels_editAdmin.rank = str;
                }
                RequestDelegate requestDelegate = new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        cq7 cq7Var = cq7.this;
                        if (tL_error == null) {
                            cq7Var.e4((TLRPC.Updates) tLObject, false);
                            cn.h3(new pn7(cq7Var, j, runnable, (byte) 1), 1000L);
                            return;
                        }
                        boolean equals = "USER_PRIVACY_RESTRICTED".equals(tL_error.text);
                        op7 op7Var2 = op7Var;
                        if (equals) {
                            TLRPC.Chat chat = O0;
                            if (!fh2.Y(chat) && fh2.y(3, chat)) {
                                cn.g3(new rn7(cq7Var, user, chat, op7Var2, tL_error, (byte) 0));
                                return;
                            }
                        }
                        cn.g3(new sn7(cq7Var, tL_error, eVar, tLMethod_channels_editAdmin, z, Y));
                        if (op7Var2 != null) {
                            cn.g3(new qn7(op7Var2, tL_error, (byte) 1));
                        }
                    }
                };
                if (!user.bot && z2) {
                    k(j, user, str2, eVar, true, new vt6((Object) this, (Object) tLMethod_channels_editAdmin, (Object) requestDelegate, (byte) 29), op7Var);
                    return;
                } else {
                    getConnectionsManager().sendRequest(tLMethod_channels_editAdmin, requestDelegate);
                    return;
                }
            }
            TLMethod_messages_editChatAdmin tLMethod_messages_editChatAdmin = new TLMethod_messages_editChatAdmin();
            tLMethod_messages_editChatAdmin.chat_id = j;
            tLMethod_messages_editChatAdmin.user_id = u1(user);
            if (!z3 && !tL_chatAdminRights.change_info && !tL_chatAdminRights.delete_messages && !tL_chatAdminRights.ban_users && !tL_chatAdminRights.invite_users && !tL_chatAdminRights.pin_messages && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.manage_call) {
                z4 = false;
            } else {
                z4 = true;
            }
            tLMethod_messages_editChatAdmin.is_admin = z4;
            bo3 bo3Var = new bo3(this, j, runnable, eVar, tLMethod_messages_editChatAdmin, op7Var);
            if (!z4 && !z2 && TextUtils.isEmpty(str2)) {
                getConnectionsManager().sendRequest(tLMethod_messages_editChatAdmin, bo3Var);
            } else {
                k(j, user, str2, eVar, true, new gn7(this, tLMethod_messages_editChatAdmin, bo3Var, (byte) 0), op7Var);
            }
        }
    }

    public final void k(long j, TLRPC.User user, String str, e eVar, boolean z, Runnable runnable, op7 op7Var) {
        j(j, user, 0, str, eVar, z, runnable, op7Var, null, false);
    }

    public final void k0(TLRPC.TL_inputPhoto tL_inputPhoto) {
        TLRPC.Photo photo;
        long e = getUserConfig().e();
        if (tL_inputPhoto == null) {
            lp7 W0 = W0(e);
            ArrayList arrayList = W0.b;
            if (arrayList.size() > 0 && (photo = (TLRPC.Photo) arrayList.get(0)) != null) {
                W0.e(photo.id);
            }
            TLMethod_photos_updateProfilePhoto tLMethod_photos_updateProfilePhoto = new TLMethod_photos_updateProfilePhoto();
            tLMethod_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            TLRPC.User b2 = b2(Long.valueOf(getUserConfig().e()));
            if (b2 == null) {
                b2 = getUserConfig().f();
            }
            if (b2 == null) {
                return;
            }
            if (b2.photo != null) {
                qs7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new vq7(messagesStorage, b2.id, b2.photo.photo_id, (byte) 0));
            }
            getNotificationCenter().k(v28.l0, new Object[0]);
            getNotificationCenter().k(2, Integer.valueOf(A5));
            getConnectionsManager().sendRequest(tLMethod_photos_updateProfilePhoto, new hk7(this, e, (byte) 6));
            return;
        }
        TLMethod_photos_deletePhotos tLMethod_photos_deletePhotos = new TLMethod_photos_deletePhotos();
        tLMethod_photos_deletePhotos.id.add(tL_inputPhoto);
        W0(e).e(tL_inputPhoto.id);
        getConnectionsManager().sendRequest(tLMethod_photos_deletePhotos, null);
    }

    public final void k2() {
        if (this.v2 == null) {
            return;
        }
        TLMethod_help_hidePromoData tLMethod_help_hidePromoData = new TLMethod_help_hidePromoData();
        tLMethod_help_hidePromoData.peer = n1(this.v2.id);
        getConnectionsManager().sendRequest(tLMethod_help_hidePromoData, new jj2((byte) 0));
        Utilities.d.b(new ml7(this, (byte) 29));
        A4();
    }

    public final void k3(TLRPC.User user, int i, boolean z, cxc cxcVar) {
        if (user != null) {
            HashSet hashSet = this.m1;
            if (cxcVar == null) {
                if (!hashSet.contains(Long.valueOf(user.id))) {
                    if (!z && this.n1.get(user.id) > 0) {
                        return;
                    }
                } else {
                    return;
                }
            }
            hashSet.add(Long.valueOf(user.id));
            TLMethod_users_getFullUser tLMethod_users_getFullUser = new TLMethod_users_getFullUser();
            tLMethod_users_getFullUser.id = u1(user);
            long j = user.id;
            if (this.U.get(Long.valueOf(j)) == null || this.V.get(Long.valueOf(j)) == null) {
                s4(null, j);
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_users_getFullUser, new ro7(this, user, j, cxcVar, i)), i);
        }
    }

    public final void k4(long j, TLRPC.DraftMessage draftMessage) {
        jv6 jv6Var = this.W;
        if (jv6Var.h(j) < 0) {
            if (!fh2.o0(this.currentAccount, j) || fh2.z(this.currentAccount, 24, j)) {
                i57 mediaDataController = getMediaDataController();
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                int i = 1;
                if (size > 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(size - 1);
                    if (draftMessage.date < im3.i(dialog, mediaDataController.U(dialog.id, 0L))) {
                        return;
                    }
                }
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = j;
                tL_dialog.draft = draftMessage;
                tL_dialog.folder_id = ((Integer) mediaDataController.w1.g(j, 0)).intValue();
                if (j >= 0 || !fh2.T(O0(Long.valueOf(-j)))) {
                    i = 0;
                }
                tL_dialog.flags = i;
                jv6Var.k(j, tL_dialog);
                arrayList.add(tL_dialog);
                n5(null);
            }
        }
    }

    public final void k5(TL_account.TL_webBrowserSettings tL_webBrowserSettings) {
        this.w5 = tL_webBrowserSettings;
        int i = this.currentAccount;
        long j = tL_webBrowserSettings.hash;
        this.x5.g(i, null, tL_webBrowserSettings);
        getNotificationCenter().k(v28.a6, new Object[0]);
    }

    public final void l(TLRPC.Chat chat, e eVar, ArrayList arrayList, int i, my2 my2Var, my2 my2Var2, m98 m98Var) {
        int size = arrayList.size();
        int[] iArr = {0};
        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = new TLRPC.TL_messages_invitedUsers();
        tL_messages_invitedUsers.updates = new TLRPC.TL_updates();
        TLRPC.Chat chat2 = chat;
        long j = chat2.id;
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.User user = (TLRPC.User) arrayList.get(i2);
            j(j, user, i, null, eVar, false, new td7(my2Var, user, (byte) 23), new tu6(my2Var2, user, (byte) 12), new fm7(this, tL_messages_invitedUsers, iArr, size, chat2, m98Var), false);
            o4(user, false, false);
            chat2 = chat;
        }
    }

    public final void l2(c7c c7cVar, b7c b7cVar, boolean z) {
        TLRPC.TL_theme tL_theme;
        String str;
        boolean z2;
        boolean z3;
        if (b7cVar != null) {
            tL_theme = b7cVar.r;
            str = b7cVar.o;
        } else {
            tL_theme = c7cVar.J;
            str = c7cVar.e;
        }
        if (b7cVar == null && c7cVar.h) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (b7cVar != null) {
            z3 = b7cVar.q;
        } else {
            z3 = c7cVar.n;
        }
        TLMethod_account_installTheme tLMethod_account_installTheme = new TLMethod_account_installTheme();
        tLMethod_account_installTheme.dark = z;
        if (tL_theme != null) {
            tLMethod_account_installTheme.format = "android";
            TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
            tL_inputTheme.id = tL_theme.id;
            tL_inputTheme.access_hash = tL_theme.access_hash;
            tLMethod_account_installTheme.theme = tL_inputTheme;
        }
        getConnectionsManager().sendRequest(tLMethod_account_installTheme, new jj2((byte) 0));
        if (!TextUtils.isEmpty(str)) {
            TLMethod_account_installWallPaper tLMethod_account_installWallPaper = new TLMethod_account_installWallPaper();
            TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
            tL_inputWallPaperSlug.slug = str;
            tLMethod_account_installWallPaper.wallpaper = tL_inputWallPaperSlug;
            TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
            tLMethod_account_installWallPaper.settings = tL_wallPaperSettings;
            tL_wallPaperSettings.blur = z2;
            tL_wallPaperSettings.motion = z3;
            getConnectionsManager().sendRequest(tLMethod_account_installWallPaper, new jj2((byte) 0));
        }
    }

    public final void l3(long j, long j2, boolean z, int i, int i2, int i3, boolean z2, int i4, int i5, int i6, int i7, long j3, int i8, int i9, boolean z3) {
        int i10;
        if (j3 != 0) {
            i10 = i8;
        } else {
            i10 = 0;
        }
        m3(j, j2, z, i, i2, i3, z2, i4, i5, i6, 0, i7, j3, i9, i10, 0, 0, false, 0, true, true, z3, null, 0L);
    }

    public final void l4(TLRPC.EncryptedChat encryptedChat, boolean z) {
        if (encryptedChat == null) {
            return;
        }
        int i = encryptedChat.id;
        ConcurrentHashMap concurrentHashMap = this.c;
        if (z) {
            concurrentHashMap.putIfAbsent(Integer.valueOf(i), encryptedChat);
        } else {
            concurrentHashMap.put(Integer.valueOf(i), encryptedChat);
        }
    }

    public final void m(String str, boolean z) {
        TLMethod_account_toggleWebBrowserSettingsException tLMethod_account_toggleWebBrowserSettingsException = new TLMethod_account_toggleWebBrowserSettingsException();
        tLMethod_account_toggleWebBrowserSettingsException.flags |= 1;
        tLMethod_account_toggleWebBrowserSettingsException.open_external_browser = z;
        tLMethod_account_toggleWebBrowserSettingsException.url = str;
        getConnectionsManager().sendRequestTyped(tLMethod_account_toggleWebBrowserSettingsException, new il7(this, (byte) 3));
    }

    public final boolean m0() {
        int i = 0;
        while (true) {
            ip7[] ip7VarArr = this.Q;
            if (i < ip7VarArr.length) {
                if (w0(ip7VarArr[i])) {
                    return true;
                }
                i++;
            } else {
                return p2();
            }
        }
    }

    public final void m2(int i) {
        this.i0.remove(i);
        getNotificationCenter().k(v28.I5, Integer.valueOf(i));
    }

    public final void m3(final long j, final long j2, final boolean z, final int i, final int i2, final int i3, boolean z2, final int i4, final int i5, final int i6, final int i7, final int i8, final long j3, final int i9, final int i10, final int i11, final int i12, final boolean z3, final int i13, boolean z4, final boolean z6, final boolean z7, gcc gccVar, long j4) {
        int i14;
        gcc gccVar2;
        TLRPC.TL_forumTopic g;
        if (e41.a) {
            StringBuilder o = k09.o(j, "load messages in chat ", " topic_id ");
            o.append(j3);
            o.append(" count ");
            o.append(i);
            o.append(" max_id ");
            o.append(i2);
            o.append(" cache ");
            o.append(z2);
            o.append(" mindate = ");
            i14 = i4;
            o.append(i14);
            o.append(" guid ");
            o.append(i5);
            o.append(" load_type ");
            o.append(i6);
            o.append(" last_message_id ");
            o.append(i7);
            o.append(" mode ");
            o.append(i8);
            o.append(" index ");
            o.append(i9);
            o.append(" firstUnread ");
            o.append(i10);
            o.append(" unread_count ");
            o.append(i11);
            o.append(" last_date ");
            o.append(i12);
            o.append(" queryFromServer ");
            o.append(z3);
            o.append(" isTopic ");
            o.append(z7);
            rk4.b(o.toString());
        } else {
            i14 = i4;
        }
        if (e41.a && gccVar == null && i8 == 0) {
            gccVar2 = new gcc("MessageLoaderLogger dialogId=" + j + " index=" + i9 + " count=" + i);
        } else {
            gccVar2 = gccVar;
        }
        int i15 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
        if ((i15 == 0 || z7 || i8 == 8 || i8 == 3 || i8 == 5 || i8 == 9) && i8 != 2 && (z2 || im3.B(j))) {
            qs7 messagesStorage = getMessagesStorage();
            messagesStorage.getClass();
            messagesStorage.a.b(new cr7(messagesStorage, gcc.d(gccVar2, "MessagesStorage.getMessages: storageQueue.postRunnable"), gccVar2, j, j2, i, i2, i3, i14, i5, i6, i8, j3, i9, z6, z7));
            return;
        }
        gcc gccVar3 = gccVar2;
        int i16 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TLRPC.Chat O0 = i16 < 0 ? O0(Long.valueOf(-j)) : null;
        if (i8 == 9) {
            TLMethod_ephemeral_getWelcomeMessages tLMethod_ephemeral_getWelcomeMessages = new TLMethod_ephemeral_getWelcomeMessages();
            tLMethod_ephemeral_getWelcomeMessages.peer = n1(j);
            tLMethod_ephemeral_getWelcomeMessages.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequestTyped(tLMethod_ephemeral_getWelcomeMessages, new vwc() {
                @Override
                public final void a(Object obj, Object obj2) {
                    TL_ephemeral.WelcomeMessages welcomeMessages = (TL_ephemeral.WelcomeMessages) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    if (welcomeMessages != null && !(welcomeMessages instanceof TL_ephemeral.TL_welcomeMessagesNotModified)) {
                        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                        ArrayList<TL_ephemeral.EphemeralMessage> arrayList = welcomeMessages.messages;
                        int size = arrayList.size();
                        int i17 = 0;
                        while (i17 < size) {
                            TL_ephemeral.EphemeralMessage ephemeralMessage = arrayList.get(i17);
                            i17++;
                            tL_messages_messages.messages.add(ob4.b(ephemeralMessage));
                        }
                        cq7.this.a4(tL_messages_messages, tL_messages_messages.messages.size(), j, j2, i, i2, i3, false, i5, i10, i7, i11, i12, i6, false, i8, j3, i9, z3, i13, z6, z7, null);
                    }
                }
            }), i5);
        } else if (i8 == 5) {
            TLMethod_messages_getQuickReplyMessages tLMethod_messages_getQuickReplyMessages = new TLMethod_messages_getQuickReplyMessages();
            tLMethod_messages_getQuickReplyMessages.shortcut_id = (int) j3;
            tLMethod_messages_getQuickReplyMessages.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_getQuickReplyMessages, new mm7(this, j, j2, i, i2, i3, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
        } else if (i15 == 0) {
            if (i8 == 2) {
                return;
            }
            if (i8 == 1) {
                TLMethod_messages_getScheduledHistory tLMethod_messages_getScheduledHistory = new TLMethod_messages_getScheduledHistory();
                tLMethod_messages_getScheduledHistory.peer = n1(j);
                tLMethod_messages_getScheduledHistory.hash = j4;
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_getScheduledHistory, new mm7(this, i2, i3, j, j2, i, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
                return;
            }
            boolean z8 = this.K4.contains(Integer.valueOf(i5)) && this.W.f(j) == null;
            if (!fh2.p0(O0) && z4 && !z8 && ((i6 == 3 || i6 == 2) && i7 == 0)) {
                final TLMethod_messages_getPeerDialogs tLMethod_messages_getPeerDialogs = new TLMethod_messages_getPeerDialogs();
                TLRPC.InputPeer n1 = n1(j);
                TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                tL_inputDialogPeer.peer = n1;
                tLMethod_messages_getPeerDialogs.peers.add(tL_inputDialogPeer);
                getConnectionsManager().sendRequest(tLMethod_messages_getPeerDialogs, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        cq7 cq7Var = cq7.this;
                        int i17 = i5;
                        if (tLObject != null) {
                            TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                            if (!tL_messages_peerDialogs.dialogs.isEmpty()) {
                                TLRPC.Dialog dialog = tL_messages_peerDialogs.dialogs.get(0);
                                if (dialog.top_message != 0) {
                                    TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                                    tL_messages_dialogs.chats = tL_messages_peerDialogs.chats;
                                    tL_messages_dialogs.users = tL_messages_peerDialogs.users;
                                    tL_messages_dialogs.dialogs = tL_messages_peerDialogs.dialogs;
                                    tL_messages_dialogs.messages = tL_messages_peerDialogs.messages;
                                    cq7Var.getMessagesStorage().h1(tL_messages_dialogs, 2);
                                }
                                cq7Var.m3(j, j2, z, i, i2, i3, false, i4, i17, i6, dialog.top_message, 0, j3, i9, i10, dialog.unread_count, i12, z3, dialog.unread_mentions_count, false, z6, z7, null, 0L);
                                return;
                            }
                            return;
                        }
                        cn.g3(new bh6(cq7Var, i17, tLMethod_messages_getPeerDialogs, tL_error, (byte) 9));
                    }
                });
                return;
            }
            TLMethod_messages_getHistory tLMethod_messages_getHistory = new TLMethod_messages_getHistory();
            tLMethod_messages_getHistory.peer = n1(j);
            if (i6 == 4) {
                tLMethod_messages_getHistory.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                tLMethod_messages_getHistory.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                tLMethod_messages_getHistory.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                tLMethod_messages_getHistory.add_offset = (-i) + 6;
            } else if (i16 < 0 && i2 != 0 && fh2.T(O0)) {
                tLMethod_messages_getHistory.add_offset = -1;
                tLMethod_messages_getHistory.limit++;
            }
            tLMethod_messages_getHistory.limit = i;
            tLMethod_messages_getHistory.offset_id = i2;
            tLMethod_messages_getHistory.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_getHistory, new nm7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, tLMethod_messages_getHistory, (byte) 2)), i5);
        } else if (i8 == 3 || fh2.p0(O0)) {
            TLMethod_messages_getSavedHistory tLMethod_messages_getSavedHistory = new TLMethod_messages_getSavedHistory();
            tLMethod_messages_getSavedHistory.peer = n1(j3);
            if (fh2.p0(O0)) {
                tLMethod_messages_getSavedHistory.parent_peer = n1(j);
            }
            if (i6 == 4) {
                tLMethod_messages_getSavedHistory.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                tLMethod_messages_getSavedHistory.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                tLMethod_messages_getSavedHistory.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                tLMethod_messages_getSavedHistory.add_offset = (-i) + 6;
            } else if (i16 < 0 && i2 != 0 && fh2.T(O0)) {
                tLMethod_messages_getSavedHistory.add_offset = -1;
                tLMethod_messages_getSavedHistory.limit++;
            }
            tLMethod_messages_getSavedHistory.limit = i;
            tLMethod_messages_getSavedHistory.offset_id = i2;
            tLMethod_messages_getSavedHistory.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_getSavedHistory, new nm7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, tLMethod_messages_getSavedHistory, (byte) 0)), i5);
        } else if (z4 && z7 && i6 == 2 && i7 == 0 && (g = this.m4.g(-j, j3)) != null) {
            m3(j, j2, z, i, i2, i3, false, i4, i5, i6, g.top_message, i8, j3, i9, i10, g.unread_count, i12, z3, g.unread_mentions_count, false, z6, z7, gccVar3, 0L);
        } else if (i8 == 0) {
            TLMethod_messages_getReplies tLMethod_messages_getReplies = new TLMethod_messages_getReplies();
            tLMethod_messages_getReplies.peer = n1(j);
            tLMethod_messages_getReplies.msg_id = (int) j3;
            tLMethod_messages_getReplies.offset_date = i3;
            if (i6 == 4) {
                tLMethod_messages_getReplies.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                tLMethod_messages_getReplies.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                tLMethod_messages_getReplies.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                tLMethod_messages_getReplies.add_offset = (-i) + 10;
            } else if (i16 < 0 && i2 != 0 && fh2.T(O0)) {
                tLMethod_messages_getReplies.add_offset = -1;
                tLMethod_messages_getReplies.limit++;
            }
            tLMethod_messages_getReplies.limit = i;
            tLMethod_messages_getReplies.offset_id = i2;
            tLMethod_messages_getReplies.hash = j4;
            System.currentTimeMillis();
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_getReplies, new nm7(this, i, i2, i3, i10, i6, j, j2, i5, i7, i11, i12, i8, j3, i9, z3, i13, z6, z7, tLMethod_messages_getReplies)), i5);
        }
    }

    public final void m4(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                l4((TLRPC.EncryptedChat) arrayList.get(i), true);
            }
        }
    }

    public final boolean m5() {
        if (this.k5 != null && System.currentTimeMillis() - this.j5 < 3600000) {
            return this.k5.sensitive_enabled;
        }
        Set set = this.Q3;
        if (set != null && !set.contains("sensitive")) {
            return false;
        }
        return true;
    }

    public final void n(ArrayList arrayList) {
        SharedPreferences.Editor edit = w1(this.currentAccount).c4.edit();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
            if (dialog.peer != null && (dialog.notify_settings instanceof TLRPC.TL_peerNotifySettings)) {
                i58 i58Var = getNotificationsController().k0;
                i58Var.getClass();
                long F1 = qh7.F1(dialog.peer);
                if ((dialog.notify_settings.flags & 2) != 0) {
                    edit.putBoolean(jz6.m(F1, "silent_"), dialog.notify_settings.silent);
                } else {
                    edit.remove("silent_" + F1);
                }
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i58Var.a);
                TLRPC.PeerNotifySettings peerNotifySettings = dialog.notify_settings;
                if ((peerNotifySettings.flags & 4) != 0) {
                    if (peerNotifySettings.mute_until > connectionsManager.getCurrentTime()) {
                        if (dialog.notify_settings.mute_until > connectionsManager.getCurrentTime() + 31536000) {
                            edit.putInt("notify2_" + F1, 2);
                            dialog.notify_settings.mute_until = Integer.MAX_VALUE;
                        } else {
                            edit.putInt("notify2_" + F1, 3);
                            edit.putInt(jz6.m(F1, "notifyuntil_"), dialog.notify_settings.mute_until);
                        }
                    } else {
                        edit.putInt("notify2_" + F1, 0);
                    }
                } else {
                    edit.remove("notify2_" + F1);
                }
            }
        }
        edit.apply();
    }

    public final void n0(int i, long j, SparseArray sparseArray) {
        Utilities.d.b(new cl7(this, i, (byte) 1));
        if (sparseArray != null) {
            cn.g3(new dp6(this, j, sparseArray, (byte) 4));
        }
    }

    public final TLRPC.InputPeer n1(long j) {
        if (j == getUserConfig().e()) {
            return new TLRPC.TL_inputPeerSelf();
        }
        if (j < 0) {
            long j2 = -j;
            TLRPC.Chat O0 = O0(Long.valueOf(j2));
            if (fh2.T(O0)) {
                if (O0 != null && O0.access_hash == 0) {
                    long j3 = O0.fromMessageDialogId;
                    if (j3 != 0 && j3 != j && O0.fromMessageId != 0) {
                        TLRPC.TL_inputPeerChannelFromMessage tL_inputPeerChannelFromMessage = new TLRPC.TL_inputPeerChannelFromMessage();
                        tL_inputPeerChannelFromMessage.channel_id = j2;
                        tL_inputPeerChannelFromMessage.peer = n1(O0.fromMessageDialogId);
                        tL_inputPeerChannelFromMessage.msg_id = O0.fromMessageId;
                        return tL_inputPeerChannelFromMessage;
                    }
                }
                TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
                tL_inputPeerChannel.channel_id = j2;
                tL_inputPeerChannel.access_hash = O0.access_hash;
                return tL_inputPeerChannel;
            }
            TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
            tL_inputPeerChat.chat_id = j2;
            return tL_inputPeerChat;
        }
        TLRPC.User b2 = b2(Long.valueOf(j));
        if (b2 != null && b2.access_hash == 0) {
            long j4 = b2.fromMessageDialogId;
            if (j4 != 0 && j4 != j && b2.fromMessageId != 0) {
                TLRPC.TL_inputPeerUserFromMessage tL_inputPeerUserFromMessage = new TLRPC.TL_inputPeerUserFromMessage();
                tL_inputPeerUserFromMessage.user_id = j;
                tL_inputPeerUserFromMessage.peer = n1(b2.fromMessageDialogId);
                tL_inputPeerUserFromMessage.msg_id = b2.fromMessageId;
                return tL_inputPeerUserFromMessage;
            }
        }
        TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
        tL_inputPeerUser.user_id = j;
        if (b2 != null) {
            tL_inputPeerUser.access_hash = b2.access_hash;
        }
        return tL_inputPeerUser;
    }

    public final void n2() {
        this.k5 = null;
        this.j5 = 0L;
    }

    public final void n3(TLRPC.User user, TLRPC.Chat chat, boolean z) {
        long j;
        if (user == null) {
            if (chat != null) {
                j = -chat.id;
            } else {
                return;
            }
        } else {
            j = user.id;
        }
        jv6 jv6Var = this.p0;
        if (jv6Var.h(j) < 0) {
            if (e41.a) {
                rk4.b("request spam button for " + j);
            }
            int i = this.c4.getInt("dialog_bar_vis3" + j, 0);
            if (!z && (i == 1 || i == 3)) {
                if (e41.a) {
                    rk4.b("dialog bar already hidden for " + j);
                    return;
                }
                return;
            }
            jv6Var.k(j, Boolean.TRUE);
            TLMethod_messages_getPeerSettings tLMethod_messages_getPeerSettings = new TLMethod_messages_getPeerSettings();
            if (user != null) {
                tLMethod_messages_getPeerSettings.peer = n1(user.id);
            } else {
                tLMethod_messages_getPeerSettings.peer = n1(-chat.id);
            }
            getConnectionsManager().sendRequest(tLMethod_messages_getPeerSettings, new hk7(this, j, (byte) 17));
        }
    }

    public final void n4(long j, dh2 dh2Var) {
        this.i1.k(dh2Var.b.id, dh2Var);
        this.j1.k(j, dh2Var);
        TLRPC.ChatFull P0 = P0(j);
        if (P0 != null) {
            P0.call = dh2Var.h(dh2Var.a);
        }
        getNotificationCenter().k(v28.x2, Long.valueOf(j), Long.valueOf(dh2Var.b.id), Boolean.FALSE);
        j3(0, j, true);
    }

    public final void n5(defpackage.jv6 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq7.n5(jv6):void");
    }

    public final void o(ArrayList arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            SharedPreferences.Editor editor = null;
            ArrayList arrayList2 = null;
            for (int i = 0; i < size; i++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
                if (dialog instanceof TLRPC.TL_dialog) {
                    TLRPC.Peer peer = dialog.peer;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        long j = peer.user_id;
                        if (v2(j) != dialog.spam) {
                            if (editor == null) {
                                editor = this.c4.edit();
                            }
                            j4(editor, j, dialog.spam);
                            if (dialog.spam) {
                                editor.remove("dialog_bar_vis3" + j);
                            }
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(Long.valueOf(j));
                        }
                    }
                }
            }
            if (editor != null) {
                editor.apply();
            }
            if (arrayList2 != null) {
                cn.g3(new ok7(this, arrayList2, (byte) 4));
            }
        }
    }

    public final void o0(boolean z) {
        TLRPC.UserFull c2 = c2(getUserConfig().e());
        if (c2 != null) {
            c2.sponsored_enabled = false;
            getMessagesStorage().p2(c2, false);
            if (z) {
                TLMethod_account_toggleSponsoredMessages tLMethod_account_toggleSponsoredMessages = new TLMethod_account_toggleSponsoredMessages();
                tLMethod_account_toggleSponsoredMessages.enabled = false;
                getConnectionsManager().sendRequest(tLMethod_account_toggleSponsoredMessages, null);
            }
        }
    }

    public final void o2(int i, long j) {
        if (this.m1.contains(Long.valueOf(j))) {
            return;
        }
        LongSparseLongArray longSparseLongArray = this.n1;
        int indexOfKey = longSparseLongArray.indexOfKey(j);
        if (indexOfKey >= 0) {
            longSparseLongArray.removeAt(indexOfKey);
        }
        k3(b2(Long.valueOf(j)), i, true, null);
    }

    public final void o3(int i) {
        SparseIntArray sparseIntArray = this.m2;
        if (sparseIntArray.indexOfKey(i) < 0) {
            SharedPreferences j = getUserConfig().j();
            if (!j.getBoolean("2pinnedDialogsLoaded" + i, false)) {
                sparseIntArray.put(i, 1);
                TLMethod_messages_getPinnedDialogs tLMethod_messages_getPinnedDialogs = new TLMethod_messages_getPinnedDialogs();
                tLMethod_messages_getPinnedDialogs.folder_id = i;
                getConnectionsManager().sendRequest(tLMethod_messages_getPinnedDialogs, new fl7(this, i, (byte) 0));
            }
        }
    }

    public final boolean o4(org.telegram.tgnet.TLRPC.User r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq7.o4(org.telegram.tgnet.TLRPC$User, boolean, boolean):boolean");
    }

    public final boolean o5() {
        return !this.r4.d3.f;
    }

    public final boolean p(ArrayList arrayList) {
        if (arrayList == null) {
            return false;
        }
        int size = arrayList.size();
        int i = 0;
        boolean z = false;
        while (i < size) {
            TL_update.TL_updateFolderPeers tL_updateFolderPeers = (TL_update.TL_updateFolderPeers) arrayList.get(i);
            int size2 = tL_updateFolderPeers.folder_peers.size();
            for (int i2 = 0; i2 < size2; i2++) {
                TLRPC.TL_folderPeer tL_folderPeer = tL_updateFolderPeers.folder_peers.get(i2);
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.W.f(im3.n(tL_folderPeer.peer));
                if (dialog != null) {
                    int i3 = dialog.folder_id;
                    int i4 = tL_folderPeer.folder_id;
                    if (i3 != i4) {
                        dialog.pinned = false;
                        dialog.pinnedNum = 0;
                        dialog.folder_id = i4;
                        this.m0 = true;
                        B();
                    }
                }
            }
            getMessagesStorage().L1(((TL_update.TL_updateFolderPeers) arrayList.get(i)).folder_peers, null, 0L, 0);
            i++;
            z = true;
        }
        return z;
    }

    public final void p0(long j, int i, long j2) {
        getMessagesStorage().u1(j);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i));
        qs7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new yr7(messagesStorage, arrayList, j2, (byte) 1));
    }

    public final boolean p2() {
        if (this.L0.size() <= 1 || !this.u4.contains(0)) {
            return false;
        }
        return true;
    }

    public final void p3(boolean z, j91 j91Var) {
        if (j91Var != null) {
            this.C4 = j91Var;
        }
        if (getUserConfig().o()) {
            if (!z) {
                if (getUserConfig().T) {
                    return;
                }
            } else {
                getUserConfig().T = false;
                getUserConfig().u(false);
            }
            getConnectionsManager().sendRequest(new TLMethod_messages_getDialogFilters(), new kk7(this, (byte) 17));
        }
    }

    public final void p4(ArrayList arrayList, boolean z) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                if (o4((TLRPC.User) arrayList.get(i), z, false)) {
                    z2 = true;
                }
            }
            if (z2) {
                cn.g3(new on7(this, (byte) 14));
            }
        }
    }

    public final void p5(TLRPC.Chat chat, int i, boolean z, rp1 rp1Var) {
        if (chat == null) {
            return;
        }
        Utilities.d.b(new rq3(this, chat, z, i, rp1Var));
    }

    public final void q(ArrayList arrayList, ArrayList arrayList2, TLRPC.TL_pendingSuggestion tL_pendingSuggestion) {
        HashSet hashSet;
        if (arrayList != null) {
            hashSet = new HashSet(arrayList);
        } else {
            hashSet = new HashSet();
        }
        this.A3 = hashSet;
        if (arrayList2 != null) {
            this.B3 = new HashSet(arrayList2);
        }
        this.C3 = tL_pendingSuggestion;
        getNotificationCenter().k(v28.u1, new Object[0]);
        SharedPreferences.Editor edit = this.d4.edit();
        edit.putStringSet("pendingSuggestions", this.A3);
        edit.putStringSet("dismissedSuggestions", this.B3);
        edit.apply();
    }

    public final TLRPC.InputPeer q1(TLRPC.Peer peer) {
        if (peer instanceof TLRPC.TL_peerChat) {
            TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
            tL_inputPeerChat.chat_id = peer.chat_id;
            return tL_inputPeerChat;
        } else if (peer instanceof TLRPC.TL_peerChannel) {
            TLRPC.Chat O0 = O0(Long.valueOf(peer.channel_id));
            if (O0 != null && O0.access_hash == 0) {
                long j = O0.fromMessageDialogId;
                if (j != 0 && j != peer.channel_id && O0.fromMessageId != 0) {
                    TLRPC.TL_inputPeerChannelFromMessage tL_inputPeerChannelFromMessage = new TLRPC.TL_inputPeerChannelFromMessage();
                    tL_inputPeerChannelFromMessage.channel_id = peer.channel_id;
                    tL_inputPeerChannelFromMessage.peer = n1(O0.fromMessageDialogId);
                    tL_inputPeerChannelFromMessage.msg_id = O0.fromMessageId;
                    return tL_inputPeerChannelFromMessage;
                }
            }
            TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
            tL_inputPeerChannel.channel_id = peer.channel_id;
            if (O0 != null) {
                tL_inputPeerChannel.access_hash = O0.access_hash;
            }
            return tL_inputPeerChannel;
        } else {
            TLRPC.User b2 = b2(Long.valueOf(peer.user_id));
            if (b2 != null && b2.access_hash == 0 && b2.fromMessageDialogId != 0 && b2.fromMessageId != 0) {
                TLRPC.TL_inputPeerUserFromMessage tL_inputPeerUserFromMessage = new TLRPC.TL_inputPeerUserFromMessage();
                tL_inputPeerUserFromMessage.user_id = peer.user_id;
                tL_inputPeerUserFromMessage.peer = n1(b2.fromMessageDialogId);
                tL_inputPeerUserFromMessage.msg_id = b2.fromMessageId;
                return tL_inputPeerUserFromMessage;
            }
            TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
            tL_inputPeerUser.user_id = peer.user_id;
            if (b2 != null) {
                tL_inputPeerUser.access_hash = b2.access_hash;
            }
            return tL_inputPeerUser;
        }
    }

    public final boolean q2(TLRPC.Chat chat) {
        TLRPC.Chat O0;
        if (chat == null) {
            return false;
        }
        TLRPC.InputChannel inputChannel = chat.migrated_to;
        if (inputChannel != null && (O0 = O0(Long.valueOf(inputChannel.channel_id))) != null) {
            return O0.noforwards;
        }
        return chat.noforwards;
    }

    public final void q3() {
        if (this.P0) {
            return;
        }
        this.P0 = true;
        getConnectionsManager().sendRequest(new TLMethod_messages_getSuggestedDialogFilters(), new kk7(this, (byte) 26));
    }

    public final void q4(int i, String str) {
        if (!TextUtils.isEmpty(str) && !this.h2 && getUserConfig().e() != 0) {
            if (!getUserConfig().d || !str.equals(xwa.f)) {
                this.h2 = true;
                this.i2 = SystemClock.elapsedRealtime();
                if (xwa.k == null) {
                    xwa.k = new byte[256];
                    Utilities.b.nextBytes(xwa.k);
                    xwa.z();
                }
                TLMethod_account_registerDevice tLMethod_account_registerDevice = new TLMethod_account_registerDevice();
                tLMethod_account_registerDevice.token_type = i;
                tLMethod_account_registerDevice.token = str;
                tLMethod_account_registerDevice.no_muted = false;
                tLMethod_account_registerDevice.secret = xwa.k;
                for (int i2 = 0; i2 < 4; i2++) {
                    yuc h = yuc.h(i2);
                    if (i2 != this.currentAccount && h.o()) {
                        long e = h.e();
                        tLMethod_account_registerDevice.other_uids.add(Long.valueOf(e));
                        if (e41.a) {
                            y50.q(this.currentAccount, k09.o(e, "add other uid = ", " for account "));
                        }
                    }
                }
                getConnectionsManager().sendRequest(tLMethod_account_registerDevice, new no7(this, i, str, (byte) 0));
            }
        }
    }

    public final boolean q5() {
        String str = this.X3;
        int hashCode = str.hashCode();
        if (hashCode != -1609594047) {
            if (hashCode != -318452137) {
                if (hashCode == 270940796) {
                    str.equals("disabled");
                    return false;
                }
                return false;
            } else if (str.equals("premium")) {
                return getUserConfig().p();
            } else {
                return false;
            }
        } else if (str.equals("enabled")) {
            return true;
        } else {
            return false;
        }
    }

    public final void r(TL_update.TL_updateWebBrowserException tL_updateWebBrowserException) {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        if (tL_webBrowserSettings == null) {
            return;
        }
        if (tL_updateWebBrowserException.delete) {
            if (pge.a(tL_updateWebBrowserException.flags, 1)) {
                boolean z = tL_updateWebBrowserException.open_external_browser;
                TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = this.w5;
                if (z) {
                    l0(tL_webBrowserSettings2.external_exceptions, tL_updateWebBrowserException.exception);
                } else {
                    l0(tL_webBrowserSettings2.inapp_exceptions, tL_updateWebBrowserException.exception);
                }
            } else {
                l0(this.w5.external_exceptions, tL_updateWebBrowserException.exception);
                l0(this.w5.inapp_exceptions, tL_updateWebBrowserException.exception);
            }
        } else if (tL_updateWebBrowserException.open_external_browser) {
            ArrayList<TL_account.WebDomainException> arrayList = tL_webBrowserSettings.external_exceptions;
            TL_account.WebDomainException webDomainException = tL_updateWebBrowserException.exception;
            l0(arrayList, webDomainException);
            arrayList.add(webDomainException);
            l0(this.w5.inapp_exceptions, tL_updateWebBrowserException.exception);
        } else {
            ArrayList<TL_account.WebDomainException> arrayList2 = tL_webBrowserSettings.inapp_exceptions;
            TL_account.WebDomainException webDomainException2 = tL_updateWebBrowserException.exception;
            l0(arrayList2, webDomainException2);
            arrayList2.add(webDomainException2);
            l0(this.w5.external_exceptions, tL_updateWebBrowserException.exception);
        }
        k5(this.w5);
    }

    public final void r0(int i, boolean[] zArr) {
        ArrayList arrayList;
        if (i == 0) {
            return;
        }
        long j = i | 2305843009213693952L;
        jv6 jv6Var = this.W;
        if (((TLRPC.Dialog) jv6Var.f(j)) instanceof TLRPC.TL_dialogFolder) {
            zArr[0] = false;
            return;
        }
        zArr[0] = true;
        TLRPC.TL_dialogFolder tL_dialogFolder = new TLRPC.TL_dialogFolder();
        tL_dialogFolder.id = j;
        tL_dialogFolder.peer = new TLRPC.TL_peerUser();
        TLRPC.TL_folder tL_folder = new TLRPC.TL_folder();
        tL_dialogFolder.folder = tL_folder;
        tL_folder.id = i;
        tL_folder.title = uo6.M0(2131754089, null);
        tL_dialogFolder.pinned = true;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            arrayList = this.y;
            if (i2 >= arrayList.size()) {
                break;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i2);
            if (!dialog.pinned) {
                if (dialog.id != this.x2) {
                    break;
                }
            } else {
                i3 = Math.max(dialog.pinnedNum, i3);
            }
            i2++;
        }
        tL_dialogFolder.pinnedNum = i3 + 1;
        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
        tL_messages_dialogs.dialogs.add(tL_dialogFolder);
        getMessagesStorage().h1(tL_messages_dialogs, 1);
        jv6Var.k(j, tL_dialogFolder);
        arrayList.add(0, tL_dialogFolder);
    }

    public final boolean r2(long j) {
        if (j < 0) {
            return fh2.Y(O0(Long.valueOf(-j)));
        }
        return false;
    }

    public final void r3(long j, TLRPC.Chat chat) {
        TLRPC.InputPeer tL_inputPeerChannel;
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (chat instanceof TLRPC.TL_channel) {
            long j2 = chat.id;
            jv6 jv6Var = this.X0;
            if (jv6Var.h(j2) < 0) {
                int i = (chat.access_hash > 0L ? 1 : (chat.access_hash == 0L ? 0 : -1));
                if (i == 0 && chat.fromMessageDialogId != 0 && chat.fromMessageId != 0) {
                    tL_inputPeerChannel = new TLRPC.TL_inputPeerChannelFromMessage();
                    tL_inputPeerChannel.channel_id = chat.id;
                    tL_inputPeerChannel.peer = n1(chat.fromMessageDialogId);
                    tL_inputPeerChannel.msg_id = chat.fromMessageId;
                } else if (i == 0) {
                    if (j != 0) {
                        getMessagesStorage().u1(j);
                        return;
                    }
                    return;
                } else {
                    tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
                    tL_inputPeerChannel.channel_id = chat.id;
                    tL_inputPeerChannel.access_hash = chat.access_hash;
                }
                jv6Var.k(chat.id, Boolean.TRUE);
                TLMethod_messages_getPeerDialogs tLMethod_messages_getPeerDialogs = new TLMethod_messages_getPeerDialogs();
                TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                tL_inputDialogPeer.peer = tL_inputPeerChannel;
                tLMethod_messages_getPeerDialogs.peers.add(tL_inputDialogPeer);
                if (j == 0) {
                    try {
                        nativeByteBuffer = new NativeByteBuffer(chat.getObjectSize() + 4);
                    } catch (Exception e) {
                        nativeByteBuffer = null;
                        exc = e;
                    }
                    try {
                        nativeByteBuffer.writeInt32(0);
                        chat.serializeToStream(nativeByteBuffer);
                    } catch (Exception e2) {
                        exc = e2;
                        rk4.g(exc, true);
                        j = getMessagesStorage().A(nativeByteBuffer);
                        getConnectionsManager().sendRequest(tLMethod_messages_getPeerDialogs, new rl7(this, j, chat, (byte) 13));
                    }
                    j = getMessagesStorage().A(nativeByteBuffer);
                }
                getConnectionsManager().sendRequest(tLMethod_messages_getPeerDialogs, new rl7(this, j, chat, (byte) 13));
            }
        }
    }

    public final void r4(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.v4;
        Integer num = (Integer) hashMap.get(valueOf);
        if (num != null) {
            if (num.intValue() > 1) {
                hashMap.put(Long.valueOf(j), Integer.valueOf(num.intValue() - 1));
                return;
            }
            hashMap.remove(Long.valueOf(j));
            if (!w2((TLRPC.Dialog) this.W.f(j)) && m0()) {
                n5(null);
                getNotificationCenter().k(v28.R2, Long.valueOf(j));
            }
        }
    }

    public final boolean r5() {
        String str = this.r4.b2.f;
        int hashCode = str.hashCode();
        if (hashCode != -1609594047) {
            if (hashCode != -318452137) {
                if (hashCode == 270940796) {
                    str.equals("disabled");
                    return false;
                }
                return false;
            } else if (str.equals("premium")) {
                return getUserConfig().p();
            } else {
                return false;
            }
        } else if (str.equals("enabled")) {
            return true;
        } else {
            return false;
        }
    }

    public final void s(TL_update.TL_updateWebBrowserSettings tL_updateWebBrowserSettings) {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        if (tL_webBrowserSettings == null) {
            return;
        }
        tL_webBrowserSettings.open_external_browser = tL_updateWebBrowserSettings.open_external_browser;
        tL_webBrowserSettings.display_close_button = tL_updateWebBrowserSettings.display_close_button;
        k5(tL_webBrowserSettings);
    }

    public final Runnable s0(long j, int i, rp7 rp7Var) {
        int i2;
        long j2;
        int i3;
        int i4;
        cq7 cq7Var;
        SharedPreferences sharedPreferences = w1(this.currentAccount).c4;
        if (i == 0) {
            i2 = sharedPreferences.getInt("diditem" + j, 0);
        } else {
            i2 = i;
        }
        int generateClassGuid = ConnectionsManager.generateClassGuid();
        if (im3.y(j)) {
            j2 = -j;
        } else {
            j2 = 0;
        }
        if (j2 != 0 && getMessagesController().O0(Long.valueOf(j2)) == null) {
            boolean[] zArr = new boolean[1];
            Runnable[] runnableArr = new Runnable[1];
            qs7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new al7(this, zArr, messagesStorage, j2, runnableArr, j, i2, rp7Var));
            return new bl7(zArr, runnableArr, (byte) 0);
        }
        if (cn.S1()) {
            i3 = 30;
        } else {
            i3 = 20;
        }
        int i5 = i3;
        int i6 = i2;
        ap7 ap7Var = new ap7(this, generateClassGuid, i5, i6, j, rp7Var);
        getNotificationCenter().a(ap7Var, v28.G);
        getNotificationCenter().a(ap7Var, v28.H);
        if (i6 != 0) {
            cq7Var = this;
            i4 = generateClassGuid;
            cq7Var.m3(j, 0L, true, i5, i6, 0, true, 0, i4, 3, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        } else {
            i4 = generateClassGuid;
            cq7Var = this;
            cq7Var.m3(j, 0L, true, i5, i6, 0, true, 0, i4, 2, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        }
        return new cl7(cq7Var, i4, (byte) 0);
    }

    public final TLRPC.InputUser s1(long j) {
        return u1(b2(Long.valueOf(j)));
    }

    public final boolean s2(long j, long j2) {
        return t2(j, j2, null);
    }

    public final void s3(TLRPC.InputPeer inputPeer, long j) {
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        if (inputPeer != null) {
            long m = im3.m(inputPeer);
            jv6 jv6Var = this.Y0;
            if (jv6Var.h(m) >= 0) {
                return;
            }
            jv6Var.k(m, Boolean.TRUE);
            if (e41.a) {
                rk4.b("load unknown dialog " + m);
            }
            TLMethod_messages_getPeerDialogs tLMethod_messages_getPeerDialogs = new TLMethod_messages_getPeerDialogs();
            TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
            tL_inputDialogPeer.peer = inputPeer;
            tLMethod_messages_getPeerDialogs.peers.add(tL_inputDialogPeer);
            if (j == 0) {
                NativeByteBuffer nativeByteBuffer2 = null;
                try {
                    nativeByteBuffer = new NativeByteBuffer(inputPeer.getObjectSize() + 4);
                } catch (Exception e) {
                    exc = e;
                }
                try {
                    nativeByteBuffer.writeInt32(15);
                    inputPeer.serializeToStream(nativeByteBuffer);
                } catch (Exception e2) {
                    exc = e2;
                    nativeByteBuffer2 = nativeByteBuffer;
                    rk4.g(exc, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j = getMessagesStorage().A(nativeByteBuffer);
                    getConnectionsManager().sendRequest(tLMethod_messages_getPeerDialogs, new zk7(this, j, m, (byte) 1));
                }
                j = getMessagesStorage().A(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(tLMethod_messages_getPeerDialogs, new zk7(this, j, m, (byte) 1));
        }
    }

    public final void s4(ArrayList arrayList, long j) {
        if (j != 0 || (arrayList != null && !arrayList.isEmpty())) {
            TLMethod_messages_getPeerDialogs tLMethod_messages_getPeerDialogs = new TLMethod_messages_getPeerDialogs();
            jv6 jv6Var = this.H4;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.InputPeer n1 = n1(((TLRPC.Dialog) arrayList.get(i)).id);
                    if (!(n1 instanceof TLRPC.TL_inputPeerChannel) || n1.access_hash != 0) {
                        TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                        tL_inputDialogPeer.peer = n1;
                        long m = im3.m(n1);
                        Long l = (Long) jv6Var.f(m);
                        if (l == null || System.currentTimeMillis() - l.longValue() > 240000) {
                            tLMethod_messages_getPeerDialogs.peers.add(tL_inputDialogPeer);
                            jv6Var.k(m, Long.valueOf(System.currentTimeMillis()));
                        }
                    }
                }
            } else {
                TLRPC.InputPeer n12 = n1(j);
                if (!(n12 instanceof TLRPC.TL_inputPeerChannel) || n12.access_hash != 0) {
                    TLRPC.TL_inputDialogPeer tL_inputDialogPeer2 = new TLRPC.TL_inputDialogPeer();
                    tL_inputDialogPeer2.peer = n12;
                    long m2 = im3.m(n12);
                    Long l2 = (Long) jv6Var.f(m2);
                    if (l2 == null || System.currentTimeMillis() - l2.longValue() > 240000) {
                        tLMethod_messages_getPeerDialogs.peers.add(tL_inputDialogPeer2);
                        jv6Var.k(m2, Long.valueOf(System.currentTimeMillis()));
                    }
                } else {
                    return;
                }
            }
            if (tLMethod_messages_getPeerDialogs.peers.isEmpty()) {
                return;
            }
            getConnectionsManager().sendRequest(tLMethod_messages_getPeerDialogs, new kk7(this, (byte) 23));
        }
    }

    public final boolean s5(TLRPC.User user) {
        if (user == null || user.id != this.r4.r3.f()) {
            String str = this.r4.b2.f;
            int hashCode = str.hashCode();
            if (hashCode != -1609594047) {
                if (hashCode != -318452137) {
                    if (hashCode == 270940796) {
                        str.equals("disabled");
                        return false;
                    }
                } else if (str.equals("premium") && user != null && user.premium) {
                    return true;
                }
            } else if (str.equals("enabled")) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void t(int i, int i2, long j, String str, boolean z) {
        String str2 = j + "_" + i;
        HashMap hashMap = this.q5;
        if (hashMap.containsKey(str2)) {
            return;
        }
        TLMethod_messages_toggleSuggestedPostApproval tLMethod_messages_toggleSuggestedPostApproval = new TLMethod_messages_toggleSuggestedPostApproval();
        tLMethod_messages_toggleSuggestedPostApproval.reject = z;
        tLMethod_messages_toggleSuggestedPostApproval.peer = getMessagesController().n1(j);
        tLMethod_messages_toggleSuggestedPostApproval.msg_id = i;
        if (i2 > 0) {
            tLMethod_messages_toggleSuggestedPostApproval.schedule_date = i2;
            tLMethod_messages_toggleSuggestedPostApproval.flags |= 1;
        }
        if (z && !TextUtils.isEmpty(str)) {
            tLMethod_messages_toggleSuggestedPostApproval.reject_comment = str;
        }
        hashMap.put(j + "_" + i, Boolean.valueOf(!z));
        getConnectionsManager().sendRequest(tLMethod_messages_toggleSuggestedPostApproval, new mv(this, j, i));
    }

    public final TLRPC.InputUser t1(TLRPC.InputPeer inputPeer) {
        if (inputPeer == null) {
            return new TLRPC.TL_inputUserEmpty();
        }
        if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
            return new TLRPC.TL_inputUserSelf();
        }
        if (inputPeer.access_hash == 0) {
            TLRPC.User b2 = b2(Long.valueOf(inputPeer.user_id));
            if (b2.access_hash == 0 && b2.fromMessageDialogId != 0 && b2.fromMessageId != 0) {
                TLRPC.TL_inputUserFromMessage tL_inputUserFromMessage = new TLRPC.TL_inputUserFromMessage();
                tL_inputUserFromMessage.user_id = inputPeer.user_id;
                tL_inputUserFromMessage.peer = n1(b2.fromMessageDialogId);
                tL_inputUserFromMessage.msg_id = b2.fromMessageId;
                return tL_inputUserFromMessage;
            }
        }
        TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
        tL_inputUser.user_id = inputPeer.user_id;
        tL_inputUser.access_hash = inputPeer.access_hash;
        return tL_inputUser;
    }

    public final boolean t2(long j, long j2, TLRPC.Chat chat) {
        Boolean bool;
        StringBuilder sb = new StringBuilder("notify2_");
        boolean z = false;
        sb.append(t48.p(j, j2, false));
        String sb2 = sb.toString();
        SharedPreferences sharedPreferences = this.c4;
        int i = sharedPreferences.getInt(sb2, -1);
        if (i == -1) {
            if (chat != null) {
                if (fh2.T(chat) && !chat.megagroup) {
                    z = true;
                }
                bool = Boolean.valueOf(z);
            } else {
                bool = null;
            }
            Boolean bool2 = bool;
            if (j2 != 0) {
                return t2(j, 0L, chat);
            }
            return !getNotificationsController().x(j, bool2, false, false);
        } else if (i == 2) {
            return true;
        } else {
            if (i == 3) {
                if (sharedPreferences.getInt("notifyuntil_" + t48.p(j, j2, false), 0) >= getConnectionsManager().getCurrentTime()) {
                    return true;
                }
            }
            return false;
        }
    }

    public final void t3(int i, TLRPC.User user, boolean z) {
        qs7 messagesStorage = getMessagesStorage();
        if (user == null) {
            messagesStorage.getClass();
        } else {
            messagesStorage.a.b(new kv1(messagesStorage, user, z, i, (byte) 9));
        }
    }

    public final void t4(TLRPC.InputPeer inputPeer, long j) {
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (j == 0) {
            try {
                nativeByteBuffer = new NativeByteBuffer(inputPeer.getObjectSize() + 4);
            } catch (Exception e) {
                nativeByteBuffer = null;
                exc = e;
            }
            try {
                nativeByteBuffer.writeInt32(22);
                inputPeer.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                exc = e2;
                rk4.g(exc, true);
                j = getMessagesStorage().A(nativeByteBuffer);
                long j2 = j;
                TLMethod_messages_getUnreadMentions tLMethod_messages_getUnreadMentions = new TLMethod_messages_getUnreadMentions();
                tLMethod_messages_getUnreadMentions.peer = inputPeer;
                tLMethod_messages_getUnreadMentions.limit = 1;
                getConnectionsManager().sendRequest(tLMethod_messages_getUnreadMentions, new rl7(this, inputPeer, j2, (byte) 10));
            }
            j = getMessagesStorage().A(nativeByteBuffer);
        }
        long j22 = j;
        TLMethod_messages_getUnreadMentions tLMethod_messages_getUnreadMentions2 = new TLMethod_messages_getUnreadMentions();
        tLMethod_messages_getUnreadMentions2.peer = inputPeer;
        tLMethod_messages_getUnreadMentions2.limit = 1;
        getConnectionsManager().sendRequest(tLMethod_messages_getUnreadMentions2, new rl7(this, inputPeer, j22, (byte) 10));
    }

    public final void u(long j) {
        TLRPC.Chat O0;
        TLRPC.User user = null;
        if (j > 0) {
            TLRPC.User b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                user = b2;
                O0 = null;
            } else {
                return;
            }
        } else {
            O0 = O0(Long.valueOf(-j));
            if (O0 == null) {
                return;
            }
        }
        LongSparseIntArray longSparseIntArray = this.C0;
        if (longSparseIntArray.indexOfKey(j) >= 0) {
            return;
        }
        longSparseIntArray.put(j, 1);
        if (user != null) {
            if (user.bot) {
                getMediaDataController().Q1(j);
            } else {
                getMediaDataController().S1(j);
            }
        }
        int i = this.D0;
        if (i >= 0) {
            this.D0 = i + 1;
        }
        getNotificationCenter().k(v28.i0, new Object[0]);
        TLMethod_contacts_block tLMethod_contacts_block = new TLMethod_contacts_block();
        if (user != null) {
            tLMethod_contacts_block.id = r1(user);
        } else {
            tLMethod_contacts_block.id = p1(O0);
        }
        getConnectionsManager().sendRequest(tLMethod_contacts_block, new jj2((byte) 0));
    }

    public final TLRPC.InputUser u1(TLRPC.User user) {
        if (user == null) {
            return new TLRPC.TL_inputUserEmpty();
        }
        if (user.id == getUserConfig().e()) {
            return new TLRPC.TL_inputUserSelf();
        }
        if (user.access_hash == 0 && user.fromMessageDialogId != 0 && user.fromMessageId != 0) {
            TLRPC.TL_inputUserFromMessage tL_inputUserFromMessage = new TLRPC.TL_inputUserFromMessage();
            tL_inputUserFromMessage.user_id = user.id;
            tL_inputUserFromMessage.peer = n1(user.fromMessageDialogId);
            tL_inputUserFromMessage.msg_id = user.fromMessageId;
            return tL_inputUserFromMessage;
        }
        TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
        tL_inputUser.user_id = user.id;
        tL_inputUser.access_hash = user.access_hash;
        return tL_inputUser;
    }

    public final boolean u2(long j, long j2) {
        return this.c4.getBoolean("sound_enabled_" + t48.p(j, j2, false), true);
    }

    public final void u3() {
        cn.r(this.v5);
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        cp7 cp7Var = this.x5;
        if (tL_webBrowserSettings == null) {
            cp7Var.e(this.currentAccount, null, new il7(this, (byte) 0));
        }
        cp7Var.d(this.currentAccount, null);
        cp7Var.c(this.currentAccount, null, new so7(this, (byte) 2));
    }

    public final void u4(long j, HashMap hashMap, int i) {
        boolean z;
        HashMap hashMap2;
        jv6 jv6Var;
        boolean z2 = false;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        if (i == 3) {
            z2 = true;
        }
        if (z) {
            hashMap2 = this.D1;
            jv6Var = this.E1;
        } else if (z2) {
            hashMap2 = this.F1;
            jv6Var = this.G1;
        } else {
            hashMap2 = this.B1;
            jv6Var = this.C1;
        }
        HashMap hashMap3 = hashMap2;
        jv6 jv6Var2 = jv6Var;
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            ArrayList arrayList = (ArrayList) entry.getValue();
            ArrayList arrayList2 = (ArrayList) hashMap3.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                hashMap3.put(str, arrayList2);
            }
            arrayList2.addAll(arrayList);
            TLMethod_messages_getWebPagePreview tLMethod_messages_getWebPagePreview = new TLMethod_messages_getWebPagePreview();
            tLMethod_messages_getWebPagePreview.message = str;
            getConnectionsManager().sendRequest(tLMethod_messages_getWebPagePreview, new ld5(this, hashMap3, str, jv6Var2, j, i));
        }
    }

    public final void u5(long j, boolean z, boolean z2, boolean z3) {
        TLMethod_channels_toggleForum tLMethod_channels_toggleForum = new TLMethod_channels_toggleForum();
        tLMethod_channels_toggleForum.channel = j1(j);
        tLMethod_channels_toggleForum.enabled = z;
        tLMethod_channels_toggleForum.tabs = z2;
        tLMethod_channels_toggleForum.sidebar = z3;
        getConnectionsManager().sendRequest(tLMethod_channels_toggleForum, new kk7(this, (byte) 15), 64);
        getNotificationCenter().k(v28.A5, Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3));
    }

    public final qqa v(long j) {
        ArrayList<TL_communities.CommunityPeer> arrayList;
        TLRPC.ChatFull P0 = P0(j);
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        if (P0 != null && (arrayList = P0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                i2++;
                TL_communities.CommunityPeer communityPeer2 = communityPeer;
                long n = im3.n(communityPeer2.peer);
                TLRPC.Chat O0 = O0(Long.valueOf(-n));
                TLRPC.User b2 = b2(Long.valueOf(n));
                if (O0 != null || b2 != null) {
                    arrayList2.add(new hp7(O0, U0(n), b2, communityPeer2));
                }
            }
        }
        qqa qqaVar = new qqa((byte) 9);
        ArrayList arrayList3 = (ArrayList) qqaVar.d;
        ArrayList arrayList4 = (ArrayList) qqaVar.e;
        ArrayList arrayList5 = (ArrayList) qqaVar.c;
        ArrayList arrayList6 = (ArrayList) qqaVar.b;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            hp7 hp7Var = (hp7) obj;
            int c = xt2.c(hp7Var.b, hp7Var.d, hp7Var.c, hp7Var.a);
            if (c == 1) {
                arrayList6.add(hp7Var);
            } else if (c == 2) {
                arrayList5.add(hp7Var);
            } else if (c == 4) {
                arrayList4.add(hp7Var);
            } else if (c == 3) {
                arrayList3.add(hp7Var);
            }
        }
        pm7 pm7Var = this.A4;
        Collections.sort(arrayList6, pm7Var);
        Collections.sort(arrayList5, pm7Var);
        Collections.sort(arrayList3, pm7Var);
        Collections.sort(arrayList4, pm7Var);
        return qqaVar;
    }

    public final void v0(TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs) {
        TLRPC.InputPeer tL_inputPeerUser;
        int size = tL_messages_peerDialogs.dialogs.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.Dialog dialog = tL_messages_peerDialogs.dialogs.get(i2);
            if (dialog instanceof TLRPC.TL_dialogFolder) {
                TLRPC.TL_dialogFolder tL_dialogFolder = (TLRPC.TL_dialogFolder) dialog;
                long n = im3.n(dialog.peer);
                if (tL_dialogFolder.top_message != 0 && n != 0) {
                    int size2 = tL_messages_peerDialogs.messages.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        TLRPC.Message message = tL_messages_peerDialogs.messages.get(i3);
                        if (n == qh7.E0(message) && dialog.top_message == message.id) {
                            TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                            tL_dialog.peer = dialog.peer;
                            tL_dialog.top_message = dialog.top_message;
                            tL_dialog.folder_id = tL_dialogFolder.folder.id;
                            tL_dialog.flags |= 16;
                            tL_messages_peerDialogs.dialogs.add(tL_dialog);
                            TLRPC.Peer peer = dialog.peer;
                            if (peer instanceof TLRPC.TL_peerChannel) {
                                tL_inputPeerUser = new TLRPC.TL_inputPeerChannel();
                                tL_inputPeerUser.channel_id = dialog.peer.channel_id;
                                int size3 = tL_messages_peerDialogs.chats.size();
                                while (true) {
                                    if (i >= size3) {
                                        break;
                                    }
                                    TLRPC.Chat chat = tL_messages_peerDialogs.chats.get(i);
                                    if (chat.id == tL_inputPeerUser.channel_id) {
                                        tL_inputPeerUser.access_hash = chat.access_hash;
                                        break;
                                    }
                                    i++;
                                }
                            } else if (peer instanceof TLRPC.TL_peerChat) {
                                tL_inputPeerUser = new TLRPC.TL_inputPeerChat();
                                tL_inputPeerUser.chat_id = dialog.peer.chat_id;
                            } else {
                                tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                                tL_inputPeerUser.user_id = dialog.peer.user_id;
                                int size4 = tL_messages_peerDialogs.users.size();
                                while (true) {
                                    if (i >= size4) {
                                        break;
                                    }
                                    TLRPC.User user = tL_messages_peerDialogs.users.get(i);
                                    if (user.id == tL_inputPeerUser.user_id) {
                                        tL_inputPeerUser.access_hash = user.access_hash;
                                        break;
                                    }
                                    i++;
                                }
                            }
                            s3(tL_inputPeerUser, 0L);
                            return;
                        }
                    }
                    return;
                }
                tL_messages_peerDialogs.dialogs.remove(tL_dialogFolder);
            }
        }
    }

    public final boolean v2(long j) {
        if (j <= 0 || !jz6.x("dialog_bar_spam", j, this.c4, false)) {
            return false;
        }
        return true;
    }

    public final void v3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq7.v3():void");
    }

    public final void v4(ArrayList arrayList, long j) {
        int i = 0;
        int i2 = this.Z.get(j, 0);
        if (i2 != 0) {
            int size = arrayList.size();
            while (i < size) {
                if (((TLRPC.Message) arrayList.get(i)).id <= i2) {
                    arrayList.remove(i);
                    i--;
                    size--;
                }
                i++;
            }
        }
    }

    public final void v5(long j, boolean z) {
        TLMethod_channels_togglePreHistoryHidden tLMethod_channels_togglePreHistoryHidden = new TLMethod_channels_togglePreHistoryHidden();
        tLMethod_channels_togglePreHistoryHidden.channel = j1(j);
        tLMethod_channels_togglePreHistoryHidden.enabled = z;
        getConnectionsManager().sendRequest(tLMethod_channels_togglePreHistoryHidden, new kk7(this, (byte) 10), 64);
    }

    public final boolean w() {
        if (getUserConfig().a0 && !K3()) {
            return true;
        }
        return false;
    }

    public final boolean w0(ip7 ip7Var) {
        if (ip7Var != null) {
            if ((ip7Var.g & 64) == 0) {
                if (this.u4.contains(Integer.valueOf(ip7Var.a))) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean w2(TLRPC.Dialog dialog) {
        TLRPC.Chat chat;
        if (dialog != null) {
            if (!dialog.unread_mark) {
                boolean z = dialog instanceof TLRPC.TL_dialogCommunity;
                long j = dialog.id;
                if (z) {
                    ln6 S0 = S0(-j);
                    if (S0.a > 0 || S0.b > 0) {
                    }
                } else {
                    if (j < 0) {
                        chat = O0(Long.valueOf(-j));
                    } else {
                        chat = null;
                    }
                    if (chat != null && (chat.forum || (chat.monoforum && fh2.A(this.currentAccount, chat, 24)))) {
                        long j2 = chat.id;
                        gic gicVar = this.m4;
                        if (gicVar.m(j2) == null) {
                            if (dialog.unread_count > 0 || (dialog.unread_mentions_count > 0 && !chat.monoforum)) {
                            }
                        } else {
                            gicVar.i(chat.id);
                            int[] iArr = gic.w;
                            if (iArr[0] > 0 || (iArr[1] > 0 && !chat.monoforum)) {
                            }
                        }
                    } else if (dialog.unread_count > 0 || (dialog.unread_mentions_count > 0 && !fh2.p0(chat))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void w3(long r18, int r20, int r21, int r22, boolean r23, long r24, int r26, boolean r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq7.w3(long, int, int, int, boolean, long, int, boolean, int):void");
    }

    public final void w4(TLRPC.Dialog dialog) {
        if (dialog == null) {
            return;
        }
        long j = dialog.id;
        if (this.I.remove(dialog) && im3.x(dialog)) {
            Utilities.d.b(new xk7(this, j, (byte) 7));
        }
        this.y.remove(dialog);
        this.K.remove(dialog);
        this.L.remove(dialog);
        this.J.remove(dialog);
        this.M.remove(dialog);
        this.P.remove(dialog);
        this.N.remove(dialog);
        this.O.remove(dialog);
        this.H.remove(dialog);
        int i = 0;
        while (true) {
            ip7[] ip7VarArr = this.Q;
            if (i >= ip7VarArr.length) {
                break;
            }
            ip7 ip7Var = ip7VarArr[i];
            if (ip7Var != null) {
                ip7Var.k.remove(dialog);
                this.Q[i].l.remove(dialog);
            }
            i++;
        }
        this.w4.remove(dialog);
        this.W.l(j);
        ArrayList arrayList = (ArrayList) this.w.get(dialog.folder_id);
        if (arrayList != null) {
            arrayList.remove(dialog);
        }
        x4(dialog);
    }

    public final void w5(final long j, final long j2, boolean z, boolean z2, final boolean z3, final Runnable runnable, final Runnable runnable2) {
        TLRPC.InputUser tL_inputUserEmpty;
        TLMethod_channels_toggleJoinRequest tLMethod_channels_toggleJoinRequest = new TLMethod_channels_toggleJoinRequest();
        tLMethod_channels_toggleJoinRequest.channel = j1(j);
        tLMethod_channels_toggleJoinRequest.enabled = z;
        tLMethod_channels_toggleJoinRequest.apply_to_invites = z2;
        if (z3) {
            if (j2 != 0) {
                tL_inputUserEmpty = s1(j2);
            } else {
                tL_inputUserEmpty = new TLRPC.TL_inputUserEmpty();
            }
            tLMethod_channels_toggleJoinRequest.guard_bot = tL_inputUserEmpty;
        }
        getConnectionsManager().sendRequest(tLMethod_channels_toggleJoinRequest, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                Runnable runnable3 = runnable;
                if (tLObject != null) {
                    cq7 cq7Var = cq7.this;
                    cq7Var.e4((TLRPC.Updates) tLObject, false);
                    cn.h3(new jo7(cq7Var, z3, j, j2, (byte) 0), 100L);
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                } else if (tL_error != null && !"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                    Runnable runnable4 = runnable2;
                    if (runnable4 != null) {
                        runnable4.run();
                    }
                } else if (runnable3 != null) {
                    runnable3.run();
                }
            }
        }, 64);
    }

    public final boolean x(TLRPC.Dialog dialog) {
        if (dialog != null) {
            if (!im3.B(dialog.id)) {
                boolean x = im3.x(dialog);
                long j = dialog.id;
                if (x) {
                    TLRPC.Chat O0 = O0(Long.valueOf(-j));
                    if (!fh2.X(this.currentAccount, O0)) {
                        if (O0 != null && O0.megagroup) {
                            if (O0.gigagroup && !fh2.N(O0)) {
                                return false;
                            }
                            return true;
                        } else if (!fh2.N(O0) || !fh2.w(5, O0)) {
                            return false;
                        } else {
                            return true;
                        }
                    }
                    return false;
                } else if (j > 0) {
                    if (fh2.v0(this.currentAccount, b2(Long.valueOf(j)))) {
                        return false;
                    }
                    return true;
                } else {
                    return true;
                }
            }
            return true;
        }
        return false;
    }

    public final ArrayList x0(ArrayList arrayList) {
        if (!S3()) {
            return arrayList;
        }
        int i = 0;
        while (i < arrayList.size()) {
            TLRPC.TL_messages_stickerSet y0 = w1(this.currentAccount).y0((TLRPC.TL_messages_stickerSet) arrayList.get(i));
            if (y0 == null) {
                arrayList.remove(i);
                i--;
            } else {
                arrayList.set(i, y0);
            }
            i++;
        }
        return arrayList;
    }

    public final int x1() {
        ax2 ax2Var;
        boolean p = getUserConfig().p();
        ht htVar = this.r4;
        if (p) {
            ax2Var = htVar.w0;
        } else {
            ax2Var = htVar.v0;
        }
        return ax2Var.f();
    }

    public final boolean x2(long j, boolean z) {
        ArrayList arrayList;
        if (z) {
            arrayList = this.u0;
        } else {
            arrayList = this.t0;
        }
        return arrayList.contains(Long.valueOf(j));
    }

    public final void x3(long j, TLRPC.InputPeer inputPeer, long j2) {
        cq7 cq7Var;
        long j3;
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        TLRPC.Dialog dialog = (TLRPC.Dialog) this.W.f(j);
        NativeByteBuffer nativeByteBuffer2 = null;
        if (dialog != null) {
            dialog.unread_mark = true;
            if (dialog.unread_count == 0) {
                cq7Var = this;
                j3 = j;
                cq7Var.t2(j3, 0L, null);
            } else {
                cq7Var = this;
                j3 = j;
            }
            cq7Var.getNotificationCenter().k(2, 256);
            cq7Var.getMessagesStorage().K1(j3, true);
            if (cq7Var.m0()) {
                cq7Var.n5(null);
                cq7Var.getNotificationCenter().k(v28.r, new Object[0]);
            }
        } else {
            cq7Var = this;
            j3 = j;
        }
        if (!im3.B(j3)) {
            TLMethod_messages_markDialogUnread tLMethod_messages_markDialogUnread = new TLMethod_messages_markDialogUnread();
            tLMethod_messages_markDialogUnread.unread = true;
            if (inputPeer == null) {
                inputPeer = cq7Var.n1(j3);
            }
            if (!(inputPeer instanceof TLRPC.TL_inputPeerEmpty)) {
                TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                tL_inputDialogPeer.peer = inputPeer;
                tLMethod_messages_markDialogUnread.peer = tL_inputDialogPeer;
                if (j2 == 0) {
                    try {
                        nativeByteBuffer = new NativeByteBuffer(inputPeer.getObjectSize() + 12);
                    } catch (Exception e) {
                        exc = e;
                    }
                    try {
                        nativeByteBuffer.writeInt32(9);
                        nativeByteBuffer.writeInt64(j3);
                        inputPeer.serializeToStream(nativeByteBuffer);
                    } catch (Exception e2) {
                        exc = e2;
                        nativeByteBuffer2 = nativeByteBuffer;
                        rk4.g(exc, true);
                        nativeByteBuffer = nativeByteBuffer2;
                        j2 = cq7Var.getMessagesStorage().A(nativeByteBuffer);
                        cq7Var.getConnectionsManager().sendRequest(tLMethod_messages_markDialogUnread, new hk7(cq7Var, j2, (byte) 8));
                    }
                    j2 = cq7Var.getMessagesStorage().A(nativeByteBuffer);
                }
                cq7Var.getConnectionsManager().sendRequest(tLMethod_messages_markDialogUnread, new hk7(cq7Var, j2, (byte) 8));
            }
        }
    }

    public final void x4(TLRPC.Dialog dialog) {
        ArrayList arrayList;
        ArrayList arrayList2;
        long j = dialog.id;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        jv6 jv6Var = this.x;
        if (i > 0) {
            TLRPC.User b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                long j2 = b2.linked_community_id;
                if (j2 != 0 && (arrayList2 = (ArrayList) jv6Var.f(j2)) != null) {
                    arrayList2.remove(dialog);
                    return;
                }
                return;
            }
            return;
        }
        TLRPC.Chat O0 = O0(Long.valueOf(-j));
        if (O0 != null) {
            long j3 = O0.linked_community_id;
            if (j3 != 0 && (arrayList = (ArrayList) jv6Var.f(j3)) != null) {
                arrayList.remove(dialog);
            }
        }
    }

    public final void x5(long j, int i, boolean z, gt2 gt2Var) {
        TLMethod_messages_toggleNoForwards tLMethod_messages_toggleNoForwards = new TLMethod_messages_toggleNoForwards();
        tLMethod_messages_toggleNoForwards.peer = n1(j);
        tLMethod_messages_toggleNoForwards.enabled = z;
        if (i > 0) {
            tLMethod_messages_toggleNoForwards.request_msg_id = i;
            tLMethod_messages_toggleNoForwards.flags |= 1;
        }
        getConnectionsManager().sendRequestTyped(tLMethod_messages_toggleNoForwards, null, new ym7(this, gt2Var, (byte) 0), 64);
    }

    public final void y(long j, int i, long j2) {
        jv6 jv6Var;
        jv6 jv6Var2;
        if (i >= 0) {
            jv6[] jv6VarArr = this.e0;
            if (i < jv6VarArr.length && (jv6Var = jv6VarArr[i]) != null && (jv6Var2 = (jv6) jv6Var.f(j)) != null) {
                jv6Var2.l(j2);
                if (jv6Var2.m() == 0) {
                    jv6Var.l(j);
                }
            }
        }
    }

    public final TLRPC.TL_messages_stickerSet y0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        if (S3() && tL_messages_stickerSet != null) {
            int i = 0;
            for (int i2 = 0; i2 < tL_messages_stickerSet.documents.size(); i2++) {
                try {
                    if (qh7.i4(tL_messages_stickerSet.documents.get(i2))) {
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_messages_stickerSet.getObjectSize());
                        tL_messages_stickerSet.serializeToStream(nativeByteBuffer);
                        nativeByteBuffer.position(0);
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = new TLRPC.TL_messages_stickerSet();
                        nativeByteBuffer.readInt32(true);
                        tL_messages_stickerSet2.readParams(nativeByteBuffer, true);
                        nativeByteBuffer.reuse();
                        while (i < tL_messages_stickerSet2.documents.size()) {
                            try {
                                if (qh7.i4(tL_messages_stickerSet2.documents.get(i))) {
                                    tL_messages_stickerSet2.documents.remove(i);
                                    tL_messages_stickerSet2.packs.remove(i);
                                    i--;
                                    if (tL_messages_stickerSet2.documents.isEmpty()) {
                                        return null;
                                    }
                                }
                                i++;
                            } catch (Exception e) {
                                e = e;
                                tL_messages_stickerSet = tL_messages_stickerSet2;
                                e.printStackTrace();
                                return tL_messages_stickerSet;
                            }
                        }
                        return tL_messages_stickerSet2;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
            return tL_messages_stickerSet;
        }
        return tL_messages_stickerSet;
    }

    public final TLRPC.Chat y1(long j) {
        TLRPC.Chat O0;
        TLRPC.Chat O02;
        TLRPC.Chat O03 = O0(Long.valueOf(j));
        if (O03 != null && (O02 = O0(Long.valueOf(O03.linked_monoforum_id))) != null) {
            return O02;
        }
        Long l = (Long) this.f.get(Long.valueOf(j));
        if (l != null && (O0 = O0(l)) != null) {
            return O0;
        }
        return null;
    }

    public final boolean y2(ip7 ip7Var) {
        if (ip7Var != null && (ip7Var.g & 64) == 0) {
            if (this.u4.contains(Integer.valueOf(ip7Var.a))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void y3(ArrayList arrayList, long j) {
        ArrayList arrayList2 = (ArrayList) this.X.f(j);
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                qh7 qh7Var = (qh7) arrayList2.get(i);
                if (qh7Var != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        } else if (qh7Var.i1() == ((Integer) arrayList.get(i2)).intValue()) {
                            qh7Var.Z = true;
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
    }

    public final void y4(ip7 ip7Var) {
        this.L0.remove(ip7Var);
        this.O0.remove(ip7Var.a);
        Integer valueOf = Integer.valueOf(ip7Var.a);
        HashSet hashSet = this.u4;
        if (hashSet.remove(valueOf)) {
            Q4();
        }
        if (hashSet.contains(0)) {
            n5(null);
        }
        getNotificationCenter().k(v28.P2, new Object[0]);
    }

    public final void y5(long j, boolean z) {
        TLMethod_communities_toggleCommunityCollapsedInDialogs tLMethod_communities_toggleCommunityCollapsedInDialogs = new TLMethod_communities_toggleCommunityCollapsedInDialogs();
        tLMethod_communities_toggleCommunityCollapsedInDialogs.community = j1(j);
        tLMethod_communities_toggleCommunityCollapsedInDialogs.collapsed = z;
        TLRPC.Chat O0 = O0(Long.valueOf(j));
        if (O0 != null) {
            O0.collapsed_in_dialogs = z;
            g4(O0, true);
            n5(null);
            getNotificationCenter().k(v28.c6, Long.valueOf(j), Boolean.valueOf(z));
            getNotificationCenter().k(v28.r, new Object[0]);
        }
        getConnectionsManager().sendRequestTypedAndProcessUpdates(tLMethod_communities_toggleCommunityCollapsedInDialogs, new oc((byte) 0), new ns0((byte) 2));
    }

    public final void z(long j, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, w85 w85Var) {
        TLRPC.InputChatPhoto inputChatPhoto;
        TLMethod_messages_editChatPhoto tLMethod_messages_editChatPhoto;
        if (tL_inputChatPhoto != null) {
            inputChatPhoto = tL_inputChatPhoto;
        } else if (inputFile == null && inputFile2 == null && videoSize == null) {
            inputChatPhoto = new TLRPC.TL_inputChatPhotoEmpty();
        } else {
            TLRPC.TL_inputChatUploadedPhoto tL_inputChatUploadedPhoto = new TLRPC.TL_inputChatUploadedPhoto();
            if (inputFile != null) {
                tL_inputChatUploadedPhoto.file = inputFile;
                tL_inputChatUploadedPhoto.flags |= 1;
            }
            if (inputFile2 != null) {
                tL_inputChatUploadedPhoto.video = inputFile2;
                int i = tL_inputChatUploadedPhoto.flags;
                tL_inputChatUploadedPhoto.video_start_ts = d;
                tL_inputChatUploadedPhoto.flags = i | 6;
            }
            if (videoSize != null) {
                tL_inputChatUploadedPhoto.video_emoji_markup = videoSize;
                tL_inputChatUploadedPhoto.flags |= 8;
            }
            inputChatPhoto = tL_inputChatUploadedPhoto;
        }
        if (fh2.S(this.currentAccount, j)) {
            TLMethod_channels_editPhoto tLMethod_channels_editPhoto = new TLMethod_channels_editPhoto();
            tLMethod_channels_editPhoto.channel = j1(j);
            tLMethod_channels_editPhoto.photo = inputChatPhoto;
            tLMethod_messages_editChatPhoto = tLMethod_channels_editPhoto;
        } else {
            TLMethod_messages_editChatPhoto tLMethod_messages_editChatPhoto2 = new TLMethod_messages_editChatPhoto();
            tLMethod_messages_editChatPhoto2.chat_id = j;
            tLMethod_messages_editChatPhoto2.photo = inputChatPhoto;
            tLMethod_messages_editChatPhoto = tLMethod_messages_editChatPhoto2;
        }
        getConnectionsManager().sendRequest(tLMethod_messages_editChatPhoto, new zm7(this, tL_inputChatPhoto, fileLocation, fileLocation2, str, j, w85Var), 64);
    }

    public final void z1(final long j, final long j2, final int i, final boolean z, final my2 my2Var) {
        String str;
        String str2;
        if (z) {
            str = "reaction_mentions";
            str2 = "reaction_mentions_topics";
        } else {
            str = "poll_votes_mentions";
            str2 = "poll_votes_mentions_topics";
        }
        final String str3 = str;
        final String str4 = str2;
        final boolean z2 = !z;
        getMessagesStorage().a.b(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.xm7.run():void");
            }
        });
    }

    public final boolean z2(long j) {
        if (j < 0) {
            TLRPC.Chat O0 = O0(Long.valueOf(-j));
            if (O0 != null && O0.forum) {
                return true;
            }
            return false;
        }
        return lvc.w(b2(Long.valueOf(j)));
    }

    public final void z3(long j) {
        SharedPreferences.Editor edit = this.c4.edit();
        edit.putBoolean("dialog_bar_replied" + j, true).apply();
        cn.g3(new xk7(this, j, (byte) 8));
    }

    public final void z4(int i) {
        long j = i | 2305843009213693952L;
        jv6 jv6Var = this.W;
        TLRPC.Dialog dialog = (TLRPC.Dialog) jv6Var.f(j);
        if (dialog == null) {
            return;
        }
        jv6Var.l(j);
        this.y.remove(dialog);
        n5(null);
        getNotificationCenter().k(v28.r, new Object[0]);
        getNotificationCenter().k(v28.f0, Integer.valueOf(i));
    }

    public final void z5(Runnable runnable, long j) {
        TLRPC.Chat O0;
        TLMethod_contacts_unblock tLMethod_contacts_unblock = new TLMethod_contacts_unblock();
        TLRPC.User user = null;
        if (j > 0) {
            TLRPC.User b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                user = b2;
                O0 = null;
            } else {
                return;
            }
        } else {
            O0 = O0(Long.valueOf(-j));
            if (O0 == null) {
                return;
            }
        }
        this.D0--;
        this.C0.delete(j);
        if (user != null) {
            tLMethod_contacts_unblock.id = r1(user);
        } else {
            tLMethod_contacts_unblock.id = p1(O0);
        }
        getNotificationCenter().k(v28.i0, new Object[0]);
        getConnectionsManager().sendRequest(tLMethod_contacts_unblock, new qk5(runnable, (byte) 9));
    }
}
