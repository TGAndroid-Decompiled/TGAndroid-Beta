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
public final class pq7 extends li0 implements f38 {
    public static final int A5 = 1050111;
    public static final int B5 = 31;
    public static volatile pq7[] C5 = new pq7[4];
    public static final Object[] D5 = new Object[4];
    public static volatile long y5;
    public static volatile long z5;
    public final mv6 A0;
    public final mv6 A1;
    public String A2;
    public Set A3;
    public final en7 A4;
    public boolean B0;
    public final HashMap B1;
    public String B2;
    public Set B3;
    public final jm6 B4;
    public final LongSparseIntArray C0;
    public final mv6 C1;
    public boolean C2;
    public TLRPC.TL_pendingSuggestion C3;
    public l91 C4;
    public int D0;
    public final HashMap D1;
    public int D2;
    public ArrayList D3;
    public int D4;
    public boolean E0;
    public final mv6 E1;
    public int E2;
    public HashSet E3;
    public int E4;
    public final mv6 F0;
    public final HashMap F1;
    public final hz6 F2;
    public String F3;
    public final cm7 F4;
    public final mv6 G0;
    public final mv6 G1;
    public final cm7 G2;
    public HashMap G3;
    public final cm7 G4;
    public final ArrayList H;
    public int H0;
    public final mv6 H1;
    public long H2;
    public HashMap H3;
    public final mv6 H4;
    public final ArrayList I;
    public long I0;
    public final mv6 I1;
    public int I2;
    public boolean I3;
    public final mv6 I4;
    public final ArrayList J;
    public final SparseIntArray J0;
    public final mv6 J1;
    public byte J2;
    public boolean J3;
    public long J4;
    public final ArrayList K;
    public final SparseIntArray K0;
    public final mv6 K1;
    public boolean K2;
    public gq7 K3;
    public final Set K4;
    public final ArrayList L;
    public ArrayList L0;
    public final mv6 L1;
    public String L2;
    public gq7 L3;
    public final boolean L4;
    public final ArrayList M;
    public ArrayList M0;
    public final mv6 M1;
    public final mv6 M2;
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
    public final mv6 O1;
    public String O2;
    public int O3;
    public ArrayList O4;
    public final ArrayList P;
    public boolean P0;
    public final ArrayList P1;
    public g8c P2;
    public Set P3;
    public final LongSparseIntArray P4;
    public final vp7[] Q;
    public boolean Q0;
    public final HashMap Q1;
    public twc Q2;
    public Set Q3;
    public final LongSparseIntArray Q4;
    public int R;
    public final ArrayList R0;
    public boolean R1;
    public final mp7 R2;
    public long R3;
    public final LongSparseIntArray R4;
    public boolean S;
    public final mv6 S0;
    public int S1;
    public String S2;
    public Set S3;
    public final mv6 S4;
    public final SparseArray T;
    public final LongSparseLongArray T0;
    public mv6 T1;
    public int T2;
    public long T3;
    public final HashSet T4;
    public final ConcurrentHashMap U;
    public final LongSparseIntArray U0;
    public mv6 U1;
    public final byte U2;
    public Long U3;
    public boolean U4;
    public final ConcurrentHashMap V;
    public final mv6 V0;
    public co7 V1;
    public int V2;
    public boolean V3;
    public TLRPC.TL_exportedContactToken V4;
    public final mv6 W;
    public final mv6 W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public HashMap W4;
    public final mv6 X;
    public final mv6 X0;
    public final SparseIntArray X1;
    public int X2;
    public String X3;
    public HashSet X4;
    public final mv6 Y;
    public final mv6 Y0;
    public final SparseBooleanArray Y1;
    public int Y2;
    public HashSet Y3;
    public mv6 Y4;
    public final LongSparseIntArray Z;
    public final mv6 Z0;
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
    public final mv6 b5;
    public final ConcurrentHashMap c;
    public mv6 c0;
    public final ArrayList c1;
    public boolean c2;
    public final int c3;
    public final SharedPreferences c4;
    public final HashSet c5;
    public final ConcurrentHashMap d;
    public mv6 d0;
    public long d1;
    public boolean d2;
    public final int d3;
    public final SharedPreferences d4;
    public final cm7 d5;
    public final ConcurrentHashMap e;
    public final mv6[] e0;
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
    public final mv6 g1;
    public boolean g2;
    public int g3;
    public int g4;
    public final op7 g5;
    public final HashMap h;
    public int h0;
    public final mv6 h1;
    public boolean h2;
    public int h3;
    public ez2 h4;
    public boolean h5;
    public final SparseArray i0;
    public final mv6 i1;
    public long i2;
    public final int i3;
    public long i4;
    public ArrayList i5;
    public upb j0;
    public final mv6 j1;
    public boolean j2;
    public final int j3;
    public long j4;
    public long j5;
    public qba k0;
    public VoIPDebugToSend k1;
    public TLRPC.TL_messages_peerDialogs k2;
    public int k3;
    public cm7 k4;
    public TL_account.contentSettings k5;
    public auc l0;
    public final mv6 l1;
    public TLRPC.messages_Dialogs l2;
    public int l3;
    public final ConcurrentHashMap l4;
    public boolean l5;
    public boolean m0;
    public final HashSet m1;
    public final SparseIntArray m2;
    public int m3;
    public final qjc m4;
    public final HashSet m5;
    public final ArrayList n;
    public bk1 n0;
    public final LongSparseLongArray n1;
    public ArrayList n2;
    public String n3;
    public final z81 n4;
    public final HashSet n5;
    public boolean o0;
    public final ConcurrentHashMap o1;
    public TLRPC.WebPage o2;
    public int o3;
    public final hqc o4;
    public final cm7 o5;
    public final mv6 p0;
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
    public final mv6 r;
    public final ArrayList r0;
    public final HashSet r1;
    public int r2;
    public boolean r3;
    public final ht r4;
    public jq7 r5;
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
    public final mv6 v1;
    public TLRPC.Dialog v2;
    public String v3;
    public final HashMap v4;
    public final cm7 v5;
    public final SparseArray w;
    public final mv6 w0;
    public final LongSparseIntArray w1;
    public boolean w2;
    public String w3;
    public final ArrayList w4;
    public TL_account.TL_webBrowserSettings w5;
    public final mv6 x;
    public final LongSparseIntArray x0;
    public final SparseIntArray x1;
    public long x2;
    public int x3;
    public vp7 x4;
    public final pp7 x5;
    public final ArrayList y;
    public final mv6 y0;
    public final mv6 y1;
    public int y2;
    public String y3;
    public final en7 y4;
    public final mv6 z0;
    public final mv6 z1;
    public String z2;
    public String z3;
    public final en7 z4;

    static {
        for (int i = 0; i < 4; i++) {
            D5[i] = new Object();
        }
    }

    public pq7(int i) {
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
        this.r = new mv6();
        this.s = new ArrayList();
        this.w = new SparseArray();
        this.x = new mv6();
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
        this.Q = new vp7[2];
        this.R = Integer.MAX_VALUE;
        this.T = new SparseArray();
        this.U = new ConcurrentHashMap(100, 1.0f, 2);
        this.V = new ConcurrentHashMap(100, 1.0f, 2);
        this.W = new mv6();
        this.X = new mv6();
        this.Y = new mv6();
        this.Z = new LongSparseIntArray();
        this.a0 = new SparseArray();
        this.b0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.c0 = new mv6();
        this.d0 = new mv6();
        this.e0 = new mv6[12];
        this.f0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.g0 = new LongSparseIntArray();
        this.i0 = new SparseArray();
        this.p0 = new mv6();
        this.q0 = new ArrayList();
        this.r0 = new ArrayList();
        this.s0 = new ArrayList();
        this.t0 = new ArrayList();
        this.u0 = new ArrayList();
        this.v0 = new LongSparseIntArray();
        this.w0 = new mv6();
        this.x0 = new LongSparseIntArray();
        this.y0 = new mv6();
        this.z0 = new mv6();
        this.A0 = new mv6();
        this.B0 = false;
        this.C0 = new LongSparseIntArray();
        this.D0 = -1;
        this.F0 = new mv6();
        this.G0 = new mv6();
        this.J0 = new SparseIntArray();
        this.K0 = new SparseIntArray();
        this.L0 = new ArrayList();
        this.M0 = null;
        this.N0 = new ArrayList();
        this.O0 = new SparseArray();
        this.R0 = new ArrayList();
        this.S0 = new mv6();
        this.T0 = new LongSparseLongArray();
        this.U0 = new LongSparseIntArray();
        this.V0 = new mv6();
        this.W0 = new mv6();
        this.X0 = new mv6();
        this.Y0 = new mv6();
        this.Z0 = new mv6();
        this.a1 = new ArrayList();
        this.b1 = new ArrayList();
        this.c1 = new ArrayList();
        this.g1 = new mv6();
        this.h1 = new mv6();
        this.i1 = new mv6();
        this.j1 = new mv6();
        this.l1 = new mv6();
        this.m1 = new HashSet();
        this.n1 = new LongSparseLongArray();
        this.o1 = new ConcurrentHashMap();
        this.p1 = ConnectionsManager.generateClassGuid();
        this.q1 = new HashSet();
        this.r1 = new HashSet();
        this.s1 = new HashSet();
        this.t1 = new HashSet();
        this.u1 = new LongSparseLongArray();
        this.v1 = new mv6();
        this.w1 = new LongSparseIntArray();
        this.x1 = new SparseIntArray();
        this.y1 = new mv6();
        this.z1 = new mv6();
        this.A1 = new mv6();
        this.B1 = new HashMap();
        this.C1 = new mv6();
        this.D1 = new HashMap();
        this.E1 = new mv6();
        this.F1 = new HashMap();
        this.G1 = new mv6();
        this.H1 = new mv6();
        this.I1 = new mv6();
        this.J1 = new mv6();
        this.K1 = new mv6();
        this.L1 = new mv6();
        this.M1 = new mv6();
        this.N1 = new ArrayList();
        this.O1 = new mv6();
        this.P1 = new ArrayList();
        this.Q1 = new HashMap();
        this.X1 = new SparseIntArray();
        this.Y1 = new SparseBooleanArray();
        this.Z1 = new SparseBooleanArray();
        this.a2 = new SparseBooleanArray();
        this.e2 = true;
        this.m2 = new SparseIntArray();
        this.n2 = new ArrayList();
        this.F2 = new hz6((byte) 3);
        this.G2 = new cm7(this, (byte) 12);
        this.M2 = new mv6();
        this.N2 = new HashMap();
        this.R2 = new mp7(this);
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
        this.y4 = new en7(this, (byte) 0);
        this.z4 = new en7(this, (byte) 1);
        this.A4 = new en7(this, (byte) 2);
        this.B4 = new jm6(this, (byte) 19);
        this.F4 = new cm7(this, (byte) 15);
        this.G4 = new cm7(this, (byte) 22);
        this.H4 = new mv6();
        this.I4 = new mv6();
        this.K4 = DesugarCollections.synchronizedSet(new HashSet());
        this.L4 = true;
        this.M4 = (byte) 2;
        this.N4 = (byte) 3;
        this.O4 = new ArrayList();
        this.P4 = new LongSparseIntArray();
        this.Q4 = new LongSparseIntArray();
        this.R4 = new LongSparseIntArray();
        this.S4 = new mv6();
        this.T4 = new HashSet();
        this.b5 = new mv6();
        this.c5 = new HashSet();
        this.d5 = new cm7(this, (byte) 25);
        this.g5 = new op7(this);
        this.m5 = new HashSet();
        this.n5 = new HashSet();
        this.o5 = new cm7(this, (byte) 26);
        this.p5 = new LongSparseArray();
        this.q5 = new HashMap();
        this.v5 = new cm7(this, (byte) 7);
        this.x5 = new pp7(this);
        wz5.z();
        getMessagesStorage();
        getLocationController();
        cn.g3(new cm7(this, (byte) 8));
        h();
        if (this.currentAccount == 0) {
            this.c4 = a.b.getSharedPreferences("Notifications", 0);
            l = a.b.getSharedPreferences("mainconfig", 0);
            this.d4 = l;
            this.e4 = a.b.getSharedPreferences("emoji", 0);
        } else {
            this.c4 = ds1.l(new StringBuilder("Notifications"), this.currentAccount, a.b, 0);
            l = ds1.l(new StringBuilder("mainconfig"), this.currentAccount, a.b, 0);
            this.d4 = l;
            this.e4 = ds1.l(new StringBuilder("emoji"), this.currentAccount, a.b, 0);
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
        this.Y3 = (HashSet) Collection.EL.stream(this.d4.getStringSet("whitelistedBots", new HashSet())).map(new m20((byte) 11)).collect(Collectors.toCollection(new bp1((byte) 1)));
        String string2 = this.d4.getString("starsGroupcallMessageLimits", null);
        if (string2 != null && string2.length() != 0) {
            try {
                a = DesugarArrays.stream(string2.split(",")).mapToInt(new jo((byte) 8)).toArray();
            } catch (Exception e) {
                tk4.g(e, true);
                a = ps5.a();
            }
        } else {
            a = ps5.a();
        }
        this.Z3 = a;
        this.X3 = this.d4.getString("storiesPosting", "enabled");
        this.K3 = gq7.b(0, this.d4.getString("peerColors", ""));
        this.L3 = gq7.b(1, this.d4.getString("profilePeerColors", ""));
        SharedPreferences sharedPreferences = this.d4;
        boolean z2 = g41.a;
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
        this.b4 = (int[][]) DesugarArrays.stream(this.d4.getString("stargiftsCraftAttributesPermilles", "90,,80,200,,70,190,460,,60,180,450,1000").split(",,")).map(new m20((byte) 12)).toArray(new xl7((byte) 0));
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
        for (xw2 xw2Var : htVar.a.a.values()) {
            xw2Var.d(sharedPreferences2);
        }
        this.r4.Q0.a(new cm7(this, (byte) 0));
        this.r4.I1.a(new cm7(this, (byte) 1));
        cm7 cm7Var = new cm7(this, (byte) 11);
        this.r4.N3.a(cm7Var);
        this.r4.O3.a(cm7Var);
        this.r4.P3.a(new hz6((byte) 4));
        this.r4.H0.a(new cm7(this, (byte) 14));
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
        cn.g3(new cm7(this, (byte) 9));
        g41.h = this.d4.getString("googleAuthClientId", g41.h);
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
            this.G3.put("🎯", new zp7(62, 6));
        } else {
            try {
                byte[] decode = Base64.decode(string5, 0);
                if (decode != null) {
                    SerializedData serializedData = new SerializedData(decode);
                    int readInt32 = serializedData.readInt32(true);
                    for (int i7 = 0; i7 < readInt32; i7++) {
                        this.G3.put(serializedData.readString(true), new zp7(serializedData.readInt32(true), serializedData.readInt32(true)));
                    }
                    serializedData.cleanup();
                }
            } catch (Exception e2) {
                tk4.g(e2, true);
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
                tk4.g(e3, true);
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
                tk4.g(e4, true);
            }
        }
        cn.h3(new cm7(this, (byte) 15), 2000L);
        cn.h3(new cm7(this, (byte) 7), 2000L);
        cn.h3(new cm7(this, (byte) 16), 400L);
        ?? li0Var = new li0(i);
        li0Var.a = new mv6();
        li0Var.b = new mv6();
        li0Var.c = new LongSparseIntArray();
        li0Var.d = new LongSparseIntArray();
        li0Var.e = new mv6();
        li0Var.f = new mv6();
        li0Var.h = new LongSparseLongArray();
        li0Var.n = new LongSparseIntArray();
        new LongSparseIntArray();
        li0Var.r = new LongSparseIntArray();
        li0Var.s = new mv6();
        this.m4 = li0Var;
        this.n4 = new z81(i);
        this.o4 = new hqc(this);
        Utilities.e.b(new cm7(this, (byte) 17));
    }

    public static boolean I2(TLRPC.User user) {
        if (user != null && user.premium && !N2(user)) {
            return true;
        }
        return false;
    }

    public static int I3(ArrayList arrayList) {
        TLRPC.Message message;
        int i;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; arrayList != null && i3 < arrayList.size(); i3++) {
            fi7 fi7Var = (fi7) arrayList.get(i3);
            if (fi7Var != null && (message = fi7Var.k) != null && (i = message.date) > i2) {
                i2 = i;
            }
        }
        return i2;
    }

    public static boolean N2(TLRPC.User user) {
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

    public static long S1(TLRPC.Reaction reaction) {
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

    public static boolean T2(TLRPC.UserFull userFull) {
        if (userFull != null) {
            if (!userFull.noforwards_peer_enabled && !userFull.noforwards_my_enabled) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static long V1(TLRPC.Update update) {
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
        if (g41.a) {
            tk4.d("trying to get unknown update channel_id for " + update);
            return 0L;
        }
        return 0L;
    }

    public static int W1(TLRPC.Update update) {
        if (update instanceof TL_update.TL_updateDeleteMessages) {
            return ((TL_update.TL_updateDeleteMessages) update).pts;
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

    public static int X1(TLRPC.Update update) {
        if (update instanceof TL_update.TL_updateDeleteMessages) {
            return ((TL_update.TL_updateDeleteMessages) update).pts_count;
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

    public static int Y1(TLRPC.Update update) {
        if (!(update instanceof TL_update.TL_updateNewMessage) && !(update instanceof TL_update.TL_updateReadMessagesContents) && !(update instanceof TL_update.TL_updateReadHistoryInbox) && !(update instanceof TL_update.TL_updateReadHistoryOutbox) && !(update instanceof TL_update.TL_updateDeleteMessages) && !(update instanceof TL_update.TL_updateWebPage) && !(update instanceof TL_update.TL_updateEditMessage) && !(update instanceof TL_update.TL_updateFolderPeers) && !(update instanceof TL_update.TL_updatePinnedMessages) && !(update instanceof TL_update.TL_updateMessageWidgetData)) {
            if (update instanceof TL_update.TL_updateNewEncryptedMessage) {
                return 1;
            }
            if (!(update instanceof TL_update.TL_updateNewChannelMessage) && !(update instanceof TL_update.TL_updateDeleteChannelMessages) && !(update instanceof TL_update.TL_updateEditChannelMessage) && !(update instanceof TL_update.TL_updateChannelWebPage) && !(update instanceof TL_update.TL_updatePinnedChannelMessages)) {
                return 3;
            }
            return 2;
        }
        return 0;
    }

    public static String Y2(int[] iArr) {
        return (String) DesugarArrays.stream(iArr).mapToObj(new xl7((byte) 1)).collect(Collectors.joining(","));
    }

    public static String c2(TLRPC.User user) {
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

    public static SharedPreferences e1() {
        return v1(0).e4;
    }

    public static SharedPreferences f1() {
        return v1(0).d4;
    }

    public static SharedPreferences g1() {
        return v1(0).c4;
    }

    public static TLRPC.TL_wallPaperSettings g2(g8c g8cVar) {
        TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
        tL_wallPaperSettings.blur = g8cVar.i;
        tL_wallPaperSettings.motion = g8cVar.j;
        int i = g8cVar.d;
        if (i != 0) {
            tL_wallPaperSettings.background_color = i & 16777215;
            int i2 = tL_wallPaperSettings.flags;
            tL_wallPaperSettings.intensity = (int) (g8cVar.k * 100.0f);
            tL_wallPaperSettings.flags = i2 | 9;
        } else {
            float f = g8cVar.k;
            if (f > 0.0f) {
                tL_wallPaperSettings.intensity = (int) (f * 100.0f);
                tL_wallPaperSettings.flags |= 8;
            }
        }
        int i3 = g8cVar.e;
        if (i3 != 0) {
            tL_wallPaperSettings.second_background_color = i3 & 16777215;
            tL_wallPaperSettings.rotation = cn.u1(g8cVar.h, true);
            tL_wallPaperSettings.flags |= 16;
        }
        int i4 = g8cVar.f;
        if (i4 != 0) {
            tL_wallPaperSettings.third_background_color = i4 & 16777215;
            tL_wallPaperSettings.flags |= 32;
        }
        int i5 = g8cVar.g;
        if (i5 != 0) {
            tL_wallPaperSettings.fourth_background_color = i5 & 16777215;
            tL_wallPaperSettings.flags |= 64;
        }
        return tL_wallPaperSettings;
    }

    public static boolean h2(String str, ArrayList arrayList) {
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

    public static TLRPC.InputChannel j1(TLRPC.Chat chat) {
        if (hh2.T(chat)) {
            if (chat.access_hash == 0 && chat.fromMessageDialogId != 0 && chat.fromMessageId != 0) {
                TLRPC.TL_inputChannelFromMessage tL_inputChannelFromMessage = new TLRPC.TL_inputChannelFromMessage();
                tL_inputChannelFromMessage.channel_id = chat.id;
                tL_inputChannelFromMessage.peer = v1(hwc.w0).m1(chat.fromMessageDialogId);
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

    public static void k0(ArrayList arrayList, TL_account.WebDomainException webDomainException) {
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

    public static TLRPC.TL_inputMessageID k1(int i) {
        TLRPC.TL_inputMessageID tL_inputMessageID = new TLRPC.TL_inputMessageID();
        tL_inputMessageID.id = i;
        return tL_inputMessageID;
    }

    public static void k5(String str, e eVar) {
        if (eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getParentActivity());
            String M0 = xo6.M0(2131751377, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            HashMap hashMap = new HashMap();
            int i = l8c.F5;
            hashMap.put("info1", Integer.valueOf(eVar.getThemedColor(i)));
            hashMap.put("info2", Integer.valueOf(eVar.getThemedColor(i)));
            alertDialog$Builder.l(2131624128, 52, eVar.getThemedColor(i), hashMap);
            efVar.a0 = true;
            alertDialog$Builder.j(xo6.M0(2131751964, null), null);
            efVar.X = str;
            eVar.showDialog(efVar);
        }
    }

    public static ArrayList l1(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(k1(((Integer) arrayList.get(i)).intValue()));
        }
        return arrayList2;
    }

    public static TLRPC.InputPeer n1(TLObject tLObject) {
        if (tLObject instanceof TLRPC.User) {
            return q1((TLRPC.User) tLObject);
        }
        if (tLObject instanceof TLRPC.Chat) {
            return o1((TLRPC.Chat) tLObject);
        }
        return null;
    }

    public static TLRPC.InputPeer o1(TLRPC.Chat chat) {
        if (hh2.T(chat)) {
            if (chat != null && chat.access_hash == 0 && chat.fromMessageDialogId != 0 && chat.fromMessageId != 0) {
                TLRPC.TL_inputPeerChannelFromMessage tL_inputPeerChannelFromMessage = new TLRPC.TL_inputPeerChannelFromMessage();
                tL_inputPeerChannelFromMessage.channel_id = chat.id;
                tL_inputPeerChannelFromMessage.peer = v1(hwc.w0).m1(chat.fromMessageDialogId);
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

    public static TLRPC.TL_emojiStatusCollectible p0(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = new TLRPC.TL_emojiStatusCollectible();
        tL_emojiStatusCollectible.collectible_id = tL_starGiftUnique.id;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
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

    public static TLRPC.InputPeer q1(TLRPC.User user) {
        if (user != null && user.access_hash == 0 && user.fromMessageDialogId != 0 && user.fromMessageId != 0) {
            TLRPC.TL_inputPeerUserFromMessage tL_inputPeerUserFromMessage = new TLRPC.TL_inputPeerUserFromMessage();
            tL_inputPeerUserFromMessage.user_id = user.id;
            tL_inputPeerUserFromMessage.peer = v1(hwc.w0).m1(user.fromMessageDialogId);
            tL_inputPeerUserFromMessage.msg_id = user.fromMessageId;
            return tL_inputPeerUserFromMessage;
        }
        TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
        tL_inputPeerUser.user_id = user.id;
        tL_inputPeerUser.access_hash = user.access_hash;
        return tL_inputPeerUser;
    }

    public static boolean s0(TLRPC.MessageMedia messageMedia, TLRPC.MessageMedia messageMedia2) {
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

    public static TLRPC.InputMedia s5(TLRPC.MessageMedia messageMedia) {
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

    public static void t0(long j, TLObject tLObject, ArrayList arrayList) {
        int i = 0;
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            if (user.access_hash == 0 && user.fromMessageDialogId == 0 && arrayList != null) {
                while (i < arrayList.size()) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                    if (km3.n(message.from_id) == user.id) {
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
                    if (km3.n(message2.from_id) == (-chat.id)) {
                        chat.fromMessageDialogId = j;
                        chat.fromMessageId = message2.id;
                        return;
                    }
                    i++;
                }
            }
        }
    }

    public static TLRPC.InputWallPaper u1(g8c g8cVar) {
        if (g8cVar.l > 0) {
            TLRPC.TL_inputWallPaper tL_inputWallPaper = new TLRPC.TL_inputWallPaper();
            tL_inputWallPaper.id = g8cVar.l;
            tL_inputWallPaper.access_hash = g8cVar.m;
            return tL_inputWallPaper;
        }
        TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
        tL_inputWallPaperSlug.slug = g8cVar.c;
        return tL_inputWallPaperSlug;
    }

    public static pq7 v1(int i) {
        pq7 pq7Var;
        pq7 pq7Var2 = C5[i];
        if (pq7Var2 == null) {
            synchronized (D5[i]) {
                pq7Var = C5[i];
                if (pq7Var == null) {
                    pq7[] pq7VarArr = C5;
                    pq7 pq7Var3 = new pq7(i);
                    pq7VarArr[i] = pq7Var3;
                    pq7Var = pq7Var3;
                }
            }
            return pq7Var;
        }
        return pq7Var2;
    }

    public static ArrayList y0(TLRPC.Updates updates, Class cls) {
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

    public static ArrayList z0(TLRPC.Updates updates, Class cls) {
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

    public static SharedPreferences z1(int i) {
        return v1(i).c4;
    }

    public final void A(long j, String str, ls2 ls2Var) {
        TLMethod_messages_editChatTitle tLMethod_messages_editChatTitle;
        if (hh2.S(this.currentAccount, j)) {
            TLMethod_channels_editTitle tLMethod_channels_editTitle = new TLMethod_channels_editTitle();
            tLMethod_channels_editTitle.channel = i1(j);
            tLMethod_channels_editTitle.title = str;
            tLMethod_messages_editChatTitle = tLMethod_channels_editTitle;
        } else {
            TLMethod_messages_editChatTitle tLMethod_messages_editChatTitle2 = new TLMethod_messages_editChatTitle();
            tLMethod_messages_editChatTitle2.chat_id = j;
            tLMethod_messages_editChatTitle2.title = str;
            tLMethod_messages_editChatTitle = tLMethod_messages_editChatTitle2;
        }
        getConnectionsManager().sendRequest(tLMethod_messages_editChatTitle, new al7(this, ls2Var, (byte) 1), 64);
    }

    public final void A0() {
        et7 messagesStorage = getMessagesStorage();
        messagesStorage.I();
        int i = messagesStorage.w;
        et7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.I();
        int i2 = messagesStorage2.r;
        et7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.I();
        int i3 = messagesStorage3.n;
        et7 messagesStorage4 = getMessagesStorage();
        messagesStorage4.I();
        F4(true, i, i2, i3, messagesStorage4.s);
        h58 notificationsController = getNotificationsController();
        notificationsController.getClass();
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        h58.o0.b(new v48(notificationsController, (byte) 7));
    }

    public final Long A1() {
        if (this.U3 == null && !this.l5) {
            this.l5 = true;
            getConnectionsManager().sendRequest(new TLMethod_messages_getPaidReactionPrivacy(), null);
        }
        return this.U3;
    }

    public final boolean A2() {
        ht htVar = this.r4;
        if (htVar.m3.f() != 0 && htVar.n3.f() != 0) {
            return true;
        }
        return false;
    }

    public final void A3(long j, long j2) {
        if (!km3.B(j) && j != getUserConfig().e()) {
            et7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new wr7(messagesStorage, j2, j, 0, (byte) 1));
            TLMethod_messages_readMentions tLMethod_messages_readMentions = new TLMethod_messages_readMentions();
            tLMethod_messages_readMentions.peer = m1(j);
            if (j2 != 0) {
                tLMethod_messages_readMentions.top_msg_id = (int) j2;
                tLMethod_messages_readMentions.flags |= 1;
            }
            getConnectionsManager().sendRequest(tLMethod_messages_readMentions, null);
        }
    }

    public final void A4(long j, String str) {
        if (!TextUtils.isEmpty(str)) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i == 0) {
                TLRPC.TL_pendingSuggestion tL_pendingSuggestion = this.C3;
                int i2 = j38.u1;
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
                tLMethod_help_dismissSuggestion.peer = m1(j);
            }
            getConnectionsManager().sendRequest(tLMethod_help_dismissSuggestion, new lj2((byte) 0));
        }
    }

    public final void A5(TLRPC.EmojiStatus emojiStatus, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        z5(0L, emojiStatus, tL_starGiftUnique, null);
    }

    public final void B() {
        if (!this.m0 && R1().h.isEmpty()) {
            y4(1);
        } else {
            boolean[] zArr = {false};
            q0(1, zArr);
            if (zArr[0]) {
                m5(null);
                getNotificationCenter().k(j38.r, new Object[0]);
            }
        }
        getNotificationCenter().k(2, 0);
    }

    public final void B0(long j, boolean z) {
        TLRPC.Chat N0 = N0(Long.valueOf(j));
        if (N0 != null && hh2.S(this.currentAccount, j)) {
            if ((!hh2.r0(N0) || z) && !N0.creator && !hh2.p0(N0)) {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.flags = 256;
                int i = getUserConfig().i();
                tL_messageService.id = i;
                tL_messageService.local_id = i;
                if ((N0 instanceof TLRPC.TL_channel) && !z) {
                    tL_messageService.date = N0.date;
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
                arrayList.add(new fi7(this.currentAccount, tL_messageService, true, false));
                getMessagesStorage().n1(arrayList2, true, true, false, 0, false, 0, 0L);
                cn.g3(new jl7(this, j, arrayList, (byte) 3));
            }
        }
    }

    public final TLRPC.Peer B1(long j) {
        if (j < 0) {
            long j2 = -j;
            if (hh2.T(N0(Long.valueOf(j2)))) {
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

    public final boolean B2(long j) {
        ArrayList arrayList = this.N0;
        if (!arrayList.isEmpty() && arrayList.contains(Long.valueOf(j))) {
            return true;
        }
        return false;
    }

    public final void B3(long j, int i, long j2) {
        TLRPC.EncryptedChat b1;
        if (j2 != 0 && j != 0) {
            if ((i > 0 || i == Integer.MIN_VALUE) && km3.B(j) && (b1 = b1(Integer.valueOf((int) (j & 4294967295L)))) != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(j2));
                getSecretChatHelper().u(b1, arrayList, null);
                if (i > 0) {
                    int currentTime = getConnectionsManager().getCurrentTime();
                    et7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new dr7(messagesStorage, b1.id, arrayList, 0, currentTime, currentTime));
                }
            }
        }
    }

    public final void B4(pm9 pm9Var, String str) {
        int i;
        pm9 pm9Var2;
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
        mv6 mv6Var = this.Y4;
        if (mv6Var != null) {
            long j3 = 0;
            TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) mv6Var.f(0L);
            if (tL_messages_savedReactionsTags == null) {
                mv6 mv6Var2 = this.Y4;
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                mv6Var2.k(0L, tL_messages_savedReactionsTags2);
                tL_messages_savedReactionsTags = tL_messages_savedReactionsTags2;
            }
            int i7 = 0;
            int i8 = 0;
            while (true) {
                i = 1;
                if (i8 < tL_messages_savedReactionsTags.tags.size()) {
                    TLRPC.TL_savedReactionTag tL_savedReactionTag = tL_messages_savedReactionsTags.tags.get(i8);
                    pm9Var2 = pm9Var;
                    if (pm9Var2.f(tL_savedReactionTag.reaction)) {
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
                    pm9Var2 = pm9Var;
                    z = false;
                    z2 = false;
                    break;
                }
            }
            if (!z2) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag2 = new TLRPC.TL_savedReactionTag();
                tL_savedReactionTag2.reaction = pm9Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    tL_savedReactionTag2.title = str;
                }
                tL_savedReactionTag2.count = 1;
                tL_messages_savedReactionsTags.tags.add(tL_savedReactionTag2);
                z = true;
            }
            if (z) {
                TLMethod_messages_updateSavedReactionTag tLMethod_messages_updateSavedReactionTag = new TLMethod_messages_updateSavedReactionTag();
                tLMethod_messages_updateSavedReactionTag.reaction = pm9Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    tLMethod_messages_updateSavedReactionTag.title = str;
                }
                getConnectionsManager().sendRequest(tLMethod_messages_updateSavedReactionTag, null);
                Collections.sort(tL_messages_savedReactionsTags.tags, new jm6(this, (byte) 20));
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
                                j2 = x57.s(j5, j6);
                            } else {
                                throw new NumberFormatException("empty string");
                            }
                        } else {
                            long j7 = j4;
                            i2 = i;
                            if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                                j2 = x57.s(j7, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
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
                                j2 = x57.s(j2, j8);
                            } else {
                                throw new NumberFormatException("empty string");
                            }
                        }
                        j4 = x57.s(j2, tL_savedReactionTag3.count);
                    }
                    i9++;
                    j3 = j;
                    i7 = 0;
                    i = 1;
                }
                tL_messages_savedReactionsTags.hash = j4;
                M4(j3, tL_messages_savedReactionsTags);
                getNotificationCenter().k(j38.n3, Long.valueOf(j3));
            }
        }
    }

    public final void B5() {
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
                cm7 cm7Var = new cm7(this, (byte) 10);
                this.k4 = cm7Var;
                cn.h3(cm7Var, longValue2 * 1000);
                return;
            }
            return;
        }
        cm7 cm7Var2 = this.k4;
        if (cm7Var2 != null) {
            this.j4 = -1L;
            this.i4 = -1L;
            cn.r(cm7Var2);
        }
    }

    public final boolean C(Bundle bundle, e eVar, fi7 fi7Var, dt1 dt1Var) {
        TLRPC.User user;
        TLRPC.Chat chat;
        String H1;
        ef efVar;
        TLMethod_messages_getMessages tLMethod_messages_getMessages;
        if (eVar != null) {
            long j = bundle.getLong("user_id", 0L);
            long j2 = bundle.getLong("chat_id", 0L);
            int i = bundle.getInt("message_id", 0);
            if (j != 0) {
                user = a2(Long.valueOf(j));
                chat = null;
            } else if (j2 != 0) {
                chat = N0(Long.valueOf(j2));
                user = null;
            } else {
                user = null;
                chat = null;
            }
            if (user != null || chat != null) {
                if (chat != null) {
                    H1 = H1(chat.restriction_reason);
                } else {
                    H1 = H1(user.restriction_reason);
                }
                if (H1 != null) {
                    k5(H1, eVar);
                    return false;
                } else if (i != 0 && fi7Var != null && chat != null && chat.access_hash == 0) {
                    long E0 = fi7.E0(fi7Var.k);
                    if (!km3.B(E0)) {
                        if (dt1Var != null) {
                            dt1Var.d();
                            efVar = null;
                        } else {
                            efVar = new ef(3, null, eVar.getParentActivity());
                        }
                        int i2 = (E0 > 0L ? 1 : (E0 == 0L ? 0 : -1));
                        if (i2 < 0) {
                            chat = N0(Long.valueOf(-E0));
                        }
                        if (i2 <= 0 && hh2.T(chat)) {
                            TLRPC.Chat N0 = N0(Long.valueOf(-E0));
                            TLMethod_channels_getMessages tLMethod_channels_getMessages = new TLMethod_channels_getMessages();
                            tLMethod_channels_getMessages.channel = j1(N0);
                            tLMethod_channels_getMessages.id.add(k1(fi7Var.i1()));
                            tLMethod_messages_getMessages = tLMethod_channels_getMessages;
                        } else {
                            TLMethod_messages_getMessages tLMethod_messages_getMessages2 = new TLMethod_messages_getMessages();
                            tLMethod_messages_getMessages2.id.add(k1(fi7Var.i1()));
                            tLMethod_messages_getMessages = tLMethod_messages_getMessages2;
                        }
                        int sendRequest = getConnectionsManager().sendRequest(tLMethod_messages_getMessages, new hq0(this, (Object) efVar, (Object) dt1Var, (Object) eVar, (Object) bundle, (byte) 10));
                        if (efVar != null) {
                            efVar.setOnCancelListener(new ah(this, sendRequest, eVar, (byte) 2));
                            eVar.setVisibleDialog(efVar);
                            efVar.show();
                            return false;
                        }
                        dt1Var.b = new xf5(this, sendRequest, eVar, (byte) 14);
                        dt1Var.d();
                        return false;
                    }
                    return true;
                } else if (i != 0 && fi7Var != null && dt1Var != null) {
                    dt1Var.d();
                    dt1Var.b = r0(-j2, i, new b73(dt1Var, eVar, bundle, (byte) 27));
                    return false;
                } else {
                    return true;
                }
            }
            return true;
        }
        return true;
    }

    public final String C0(long j, long j2) {
        TLRPC.ChannelParticipant channelParticipant;
        TLRPC.ChannelParticipant channelParticipant2;
        if (j == j2) {
            return "";
        }
        mv6 mv6Var = (mv6) this.v1.f(j);
        if (mv6Var != null && (channelParticipant2 = (TLRPC.ChannelParticipant) mv6Var.f(j2)) != null) {
            String str = channelParticipant2.rank;
            if (str != null) {
                return str;
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) {
                return xo6.M0(2131752130, null);
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) {
                return xo6.M0(2131752131, null);
            }
        }
        TLRPC.ChatFull O0 = O0(j);
        if (O0 != null && O0.participants != null) {
            int i = 0;
            while (true) {
                if (i >= O0.participants.participants.size()) {
                    break;
                }
                TLRPC.ChatParticipant chatParticipant = O0.participants.participants.get(i);
                if (chatParticipant.user_id == j2) {
                    String str2 = chatParticipant.rank;
                    if (str2 != null) {
                        return str2;
                    }
                    if ((chatParticipant instanceof TLRPC.TL_chatChannelParticipant) && (channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant) != null) {
                        return channelParticipant.rank;
                    }
                    if (chatParticipant instanceof TLRPC.TL_chatParticipantCreator) {
                        return xo6.M0(2131752130, null);
                    }
                    if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                        return xo6.M0(2131752131, null);
                    }
                } else {
                    i++;
                }
            }
        }
        return null;
    }

    public final String C1(long j) {
        return D1(j, false);
    }

    public final boolean C2(TLRPC.Chat chat, TLRPC.User user) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        if (chat != null && user != null) {
            if (uwc.D(user)) {
                return !hh2.r0(chat);
            }
            TLRPC.ChatFull O0 = O0(chat.id);
            if (O0 != null && (chatParticipants = O0.participants) != null && (arrayList = chatParticipants.participants) != null) {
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

    public final void C3(long r13, int r15, org.telegram.tgnet.TLRPC.InputChannel r16, int r17, long r18, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq7.C3(long, int, org.telegram.tgnet.TLRPC$InputChannel, int, long, boolean):void");
    }

    public final void C4(int i, long j, ArrayList arrayList) {
        NativeByteBuffer nativeByteBuffer;
        int objectSize;
        TLMethod_messages_reorderPinnedDialogs tLMethod_messages_reorderPinnedDialogs = new TLMethod_messages_reorderPinnedDialogs();
        tLMethod_messages_reorderPinnedDialogs.folder_id = i;
        tLMethod_messages_reorderPinnedDialogs.force = true;
        if (j == 0) {
            ArrayList X0 = X0(i);
            if (X0.isEmpty()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int size = X0.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) X0.get(i3);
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
                        if (!km3.B(dialog.id)) {
                            TLRPC.InputPeer m1 = m1(dialog.id);
                            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-dialog.id));
                            if (hh2.Y(N0)) {
                                TLRPC.TL_inputDialogPeerCommunity tL_inputDialogPeerCommunity = new TLRPC.TL_inputDialogPeerCommunity();
                                tL_inputDialogPeerCommunity.community = getMessagesController().i1(N0.id);
                                tLMethod_messages_reorderPinnedDialogs.order.add(tL_inputDialogPeerCommunity);
                                objectSize = tL_inputDialogPeerCommunity.getObjectSize();
                            } else {
                                TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                                tL_inputDialogPeer.peer = m1;
                                tLMethod_messages_reorderPinnedDialogs.order.add(tL_inputDialogPeer);
                                objectSize = tL_inputDialogPeer.getObjectSize();
                            }
                            i2 += objectSize;
                        }
                    }
                }
            }
            et7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new mr7(messagesStorage, arrayList2, arrayList3, (byte) 1));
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
                tk4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j = getMessagesStorage().A(nativeByteBuffer);
                getConnectionsManager().sendRequest(tLMethod_messages_reorderPinnedDialogs, new wk7(this, j, (byte) 7));
            }
            j = getMessagesStorage().A(nativeByteBuffer);
        } else {
            tLMethod_messages_reorderPinnedDialogs.order = arrayList;
        }
        getConnectionsManager().sendRequest(tLMethod_messages_reorderPinnedDialogs, new wk7(this, j, (byte) 7));
    }

    public final void C5(long j, TLRPC.EmojiStatus emojiStatus) {
        int g = km3.g(emojiStatus);
        ConcurrentHashMap concurrentHashMap = this.l4;
        if (g != 0) {
            concurrentHashMap.put(Long.valueOf(j), Integer.valueOf(g));
        } else if (!concurrentHashMap.containsKey(Long.valueOf(j))) {
            return;
        } else {
            concurrentHashMap.remove(Long.valueOf(j));
        }
        B5();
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
        int i = j38.W;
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

    public final qc D0() {
        qc qcVar = this.q4;
        if (qcVar == null) {
            qc qcVar2 = new qc(this.currentAccount);
            this.q4 = qcVar2;
            return qcVar2;
        }
        return qcVar;
    }

    public final String D1(long j, boolean z) {
        String str;
        if (j >= 0) {
            TLRPC.User a2 = a2(Long.valueOf(j));
            if (z) {
                return cn.G2(cn.E2(uwc.k(a2, true)));
            }
            return cn.G2(cn.E2(uwc.r(a2)));
        }
        TLRPC.Chat N0 = N0(Long.valueOf(-j));
        if (N0 == null) {
            str = "";
        } else {
            str = N0.title;
        }
        return cn.G2(cn.E2(str));
    }

    public final boolean D2(TLRPC.Dialog dialog, long j) {
        long j2;
        HashMap hashMap = this.v4;
        if (!hashMap.isEmpty()) {
            if (!hashMap.containsKey(Long.valueOf(dialog.id)) && !hashMap.containsKey(Long.valueOf(j))) {
                if (dialog instanceof TLRPC.TL_dialogCommunity) {
                    for (Long l : hashMap.keySet()) {
                        if (l.longValue() > 0) {
                            TLRPC.User a2 = a2(l);
                            if (a2 != null) {
                                j2 = a2.linked_community_id;
                            }
                            j2 = 0;
                        } else {
                            TLRPC.Chat N0 = N0(Long.valueOf(-l.longValue()));
                            if (N0 != null) {
                                j2 = N0.linked_community_id;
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

    public final void D3(fi7 fi7Var) {
        if (fi7Var.r1) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (fi7Var.k.mentioned) {
            et7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new wr7(messagesStorage, fi7Var.i1(), -fi7Var.k.peer_id.channel_id, fi7.E0(fi7Var.k), (byte) 0));
        }
        arrayList.add(Integer.valueOf(fi7Var.i1()));
        long E0 = fi7.E0(fi7Var.k);
        getMessagesStorage().V0(0, 0, E0, arrayList);
        getNotificationCenter().k(j38.E0, Long.valueOf(E0), arrayList);
        int i1 = fi7Var.i1();
        TLRPC.Message message = fi7Var.k;
        if (i1 < 0) {
            B3(fi7.E0(message), Integer.MIN_VALUE, fi7Var.k.random_id);
        } else if (message.peer_id.channel_id != 0) {
            TLMethod_channels_readMessageContents tLMethod_channels_readMessageContents = new TLMethod_channels_readMessageContents();
            tLMethod_channels_readMessageContents.channel = i1(fi7Var.k.peer_id.channel_id);
            tLMethod_channels_readMessageContents.id.add(Integer.valueOf(fi7Var.i1()));
            getConnectionsManager().sendRequest(tLMethod_channels_readMessageContents, new lj2((byte) 0));
        } else {
            TLMethod_messages_readMessageContents tLMethod_messages_readMessageContents = new TLMethod_messages_readMessageContents();
            tLMethod_messages_readMessageContents.id.add(Integer.valueOf(fi7Var.i1()));
            getConnectionsManager().sendRequest(tLMethod_messages_readMessageContents, new zk7(this, (byte) 1));
        }
    }

    public final void D4(int i, long j, boolean z) {
        rgb rgbVar = new rgb(j, i);
        HashSet hashSet = this.m5;
        if (hashSet.contains(rgbVar)) {
            return;
        }
        hashSet.add(rgbVar);
        this.n5.add(new Pair(rgbVar, new AtomicBoolean(z)));
        cm7 cm7Var = this.o5;
        cn.r(cm7Var);
        cn.g3(cm7Var);
    }

    public final void D5(vp7 vp7Var) {
        vp7 vp7Var2;
        TLRPC.EncryptedChat b1;
        TLRPC.Chat N0;
        ArrayList arrayList = this.y;
        if (vp7Var != null) {
            ArrayList arrayList2 = vp7Var.k;
            ArrayList arrayList3 = vp7Var.l;
            arrayList2.clear();
            arrayList3.clear();
            this.x4 = vp7Var;
            try {
                Collections.sort(arrayList, this.y4);
            } catch (Exception e) {
                tk4.g(e, true);
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
                boolean z = dialog instanceof TLRPC.TL_dialogCommunity;
                if ((dialog instanceof TLRPC.TL_dialog) || z) {
                    long j = dialog.id;
                    if (!z || (N0 = N0(Long.valueOf(-j))) == null || N0.collapsed_in_dialogs) {
                        if (km3.B(j) && (b1 = b1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = b1.user_id;
                        }
                        long j2 = j;
                        vp7Var2 = vp7Var;
                        if (vp7Var2.b(getAccountInstance(), j2, dialog, false)) {
                            if (x(dialog)) {
                                arrayList3.add(dialog);
                            }
                            arrayList2.add(dialog);
                        }
                        i++;
                        vp7Var = vp7Var2;
                    }
                }
                vp7Var2 = vp7Var;
                i++;
                vp7Var = vp7Var2;
            }
            H3(vp7Var, arrayList2);
            try {
                Collections.sort(arrayList, this.z4);
            } catch (Exception unused) {
            }
        }
    }

    public final void E(long j, boolean z) {
        TLRPC.Chat N0 = N0(Long.valueOf(j));
        if (hh2.T(N0) && !N0.creator) {
            mv6 mv6Var = this.W0;
            if (mv6Var.h(j) < 0) {
                if (hh2.p0(N0)) {
                    z = false;
                }
                boolean z2 = z;
                mv6Var.k(j, Boolean.TRUE);
                TLMethod_channels_getParticipant tLMethod_channels_getParticipant = new TLMethod_channels_getParticipant();
                tLMethod_channels_getParticipant.channel = i1(j);
                tLMethod_channels_getParticipant.participant = m1(getUserConfig().e());
                getConnectionsManager().sendRequest(tLMethod_channels_getParticipant, new wl7((byte) 0, j, this, N0, z2));
            }
        }
    }

    public final int E0() {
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

    public final TLRPC.PeerSettings E1(long j) {
        TLRPC.PeerSettings peerSettings;
        TLRPC.UserFull b2 = b2(j);
        if (b2 != null && (peerSettings = b2.settings) != null) {
            return peerSettings;
        }
        return (TLRPC.PeerSettings) this.l1.f(j);
    }

    public final boolean E2(long j) {
        TLRPC.Chat N0 = N0(Long.valueOf(-j));
        if (N0 != null && N0.monoforum) {
            return true;
        }
        return false;
    }

    public final void E3(long j, long j2) {
        long j3;
        ArrayList m;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        qjc qjcVar = this.m4;
        if (i == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) this.W.f(j);
            if (dialog != null) {
                dialog.unread_poll_votes_count = 0;
            }
            if ((y2(j) || F2(j)) && (m = qjcVar.m((j3 = -j))) != null) {
                for (int i2 = 0; i2 < m.size(); i2++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i2);
                    if (tL_forumTopic != null) {
                        tL_forumTopic.unread_poll_votes_count = 0;
                    }
                }
                qjcVar.z(j3, true);
            }
        } else {
            long j4 = -j;
            TLRPC.TL_forumTopic g = qjcVar.g(j4, j2);
            if (g != null && g.unread_poll_votes_count > 0) {
                g.unread_poll_votes_count = 0;
                qjcVar.z(j4, true);
            }
        }
        getMessagesStorage().n2(0, j, j2, false);
        TLMethod_messages_readPollVotes tLMethod_messages_readPollVotes = new TLMethod_messages_readPollVotes();
        tLMethod_messages_readPollVotes.peer = m1(j);
        if (i != 0 && !E2(j)) {
            tLMethod_messages_readPollVotes.top_msg_id = (int) j2;
            tLMethod_messages_readPollVotes.flags |= 1;
        }
        getConnectionsManager().sendRequest(tLMethod_messages_readPollVotes, new lj2((byte) 0));
        j38.f(this.currentAccount).k(2, 1048576);
    }

    public final void E4(long j, TLRPC.User user, TLRPC.Chat chat, TLRPC.EncryptedChat encryptedChat, boolean z) {
        if (user != null || chat != null || encryptedChat != null) {
            SharedPreferences.Editor edit = this.c4.edit();
            edit.putInt("dialog_bar_vis3" + j, 3);
            edit.commit();
            if (km3.B(j)) {
                if (encryptedChat != null && encryptedChat.access_hash != 0) {
                    TLMethod_messages_reportEncryptedSpam tLMethod_messages_reportEncryptedSpam = new TLMethod_messages_reportEncryptedSpam();
                    TLRPC.TL_inputEncryptedChat tL_inputEncryptedChat = new TLRPC.TL_inputEncryptedChat();
                    tLMethod_messages_reportEncryptedSpam.peer = tL_inputEncryptedChat;
                    tL_inputEncryptedChat.chat_id = encryptedChat.id;
                    tL_inputEncryptedChat.access_hash = encryptedChat.access_hash;
                    getConnectionsManager().sendRequest(tLMethod_messages_reportEncryptedSpam, new lj2((byte) 0), 2);
                }
            } else if (z) {
                TLMethod_account_reportPeer tLMethod_account_reportPeer = new TLMethod_account_reportPeer();
                if (chat != null) {
                    tLMethod_account_reportPeer.peer = m1(-chat.id);
                } else if (user != null) {
                    tLMethod_account_reportPeer.peer = m1(user.id);
                }
                tLMethod_account_reportPeer.message = "";
                tLMethod_account_reportPeer.reason = new TLRPC.TL_inputReportReasonGeoIrrelevant();
                getConnectionsManager().sendRequest(tLMethod_account_reportPeer, new lj2((byte) 0), 2);
            } else {
                TLMethod_messages_reportSpam tLMethod_messages_reportSpam = new TLMethod_messages_reportSpam();
                if (chat != null) {
                    tLMethod_messages_reportSpam.peer = m1(-chat.id);
                } else if (user != null) {
                    tLMethod_messages_reportSpam.peer = m1(user.id);
                }
                getConnectionsManager().sendRequest(tLMethod_messages_reportSpam, new lj2((byte) 0), 2);
            }
        }
    }

    public final boolean E5(int r30, long r31, java.util.ArrayList r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq7.E5(int, long, java.util.ArrayList):boolean");
    }

    public final void F(int i, boolean z) {
        if (i >= 0) {
            SparseArray sparseArray = this.i0;
            rp7 rp7Var = (rp7) sparseArray.get(i);
            if (rp7Var != 0) {
                if (!rp7Var.a) {
                    if (System.currentTimeMillis() - rp7Var.b <= this.r4.H1.f() * 1000 && !z) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (rp7Var == 0) {
                rp7Var = new Object();
                rp7Var.a = true;
                sparseArray.put(i, rp7Var);
            }
            rp7Var.a = false;
            TLMethod_chatlists_getChatlistUpdates tLMethod_chatlists_getChatlistUpdates = new TLMethod_chatlists_getChatlistUpdates();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tLMethod_chatlists_getChatlistUpdates.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = i;
            getConnectionsManager().sendRequest(tLMethod_chatlists_getChatlistUpdates, new ap7(this, i, rp7Var, (byte) 10));
        }
    }

    public final TLRPC.messages_AvailableEffects F0() {
        if (!this.e5) {
            this.e5 = true;
            this.g5.c(this.currentAccount, 0, new fp7(this, (byte) 0));
        }
        return this.f5;
    }

    public final CharSequence F1(long j, long j2, boolean z) {
        mv6 mv6Var;
        TLRPC.User a2;
        TLRPC.UserStatus userStatus;
        if ((z && km3.D(j) && (a2 = a2(Long.valueOf(j))) != null && (userStatus = a2.status) != null && userStatus.expires < 0) || (mv6Var = (mv6) this.c0.f(j)) == null) {
            return null;
        }
        return (CharSequence) mv6Var.f(j2);
    }

    public final boolean F2(long j) {
        TLRPC.Chat N0 = N0(Long.valueOf(-j));
        if (hh2.p0(N0) && hh2.A(this.currentAccount, N0, 24)) {
            return true;
        }
        return false;
    }

    public final void F3(long j, long j2) {
        long j3;
        ArrayList m;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        qjc qjcVar = this.m4;
        if (i == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) this.W.f(j);
            if (dialog != null) {
                dialog.unread_reactions_count = 0;
            }
            if ((y2(j) || F2(j)) && (m = qjcVar.m((j3 = -j))) != null) {
                for (int i2 = 0; i2 < m.size(); i2++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i2);
                    if (tL_forumTopic != null) {
                        tL_forumTopic.unread_reactions_count = 0;
                    }
                }
                qjcVar.z(j3, true);
            }
        } else {
            long j4 = -j;
            TLRPC.TL_forumTopic g = qjcVar.g(j4, j2);
            if (g != null && g.unread_reactions_count > 0) {
                g.unread_reactions_count = 0;
                qjcVar.z(j4, true);
            }
        }
        getMessagesStorage().o2(0, j, j2, false);
        TLMethod_messages_readReactions tLMethod_messages_readReactions = new TLMethod_messages_readReactions();
        tLMethod_messages_readReactions.peer = m1(j);
        if (i != 0) {
            if (E2(j)) {
                tLMethod_messages_readReactions.saved_peer_id = m1(j2);
                tLMethod_messages_readReactions.flags |= 2;
            } else {
                tLMethod_messages_readReactions.top_msg_id = (int) j2;
                tLMethod_messages_readReactions.flags |= 1;
            }
        }
        getConnectionsManager().sendRequest(tLMethod_messages_readReactions, new lj2((byte) 0));
        j38.f(this.currentAccount).k(2, 1048576);
    }

    public final void F4(boolean r23, final int r24, final int r25, final int r26, final int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq7.F4(boolean, int, int, int, int):void");
    }

    public final void F5(boolean z) {
        if (this.L0.isEmpty()) {
            return;
        }
        if (!z) {
            if (!((vp7) this.L0.get(0)).d()) {
                int i = 1;
                while (true) {
                    if (i >= this.L0.size()) {
                        break;
                    } else if (((vp7) this.L0.get(i)).d()) {
                        this.L0.add(0, (vp7) this.L0.remove(i));
                        break;
                    } else {
                        i++;
                    }
                }
            }
            u3();
        } else {
            for (int i2 = 0; i2 < this.L0.size(); i2++) {
                ((vp7) this.L0.get(i2)).p = false;
            }
        }
        getMessagesStorage().C1();
        getNotificationCenter().k(j38.P2, new Object[0]);
        R1().x.b();
    }

    public final boolean G(boolean z) {
        mv6 mv6Var;
        int i;
        int currentTime = getConnectionsManager().getCurrentTime();
        if ((this.T1 == null && this.U1 == null) || (!z && ((i = this.S1) == 0 || i > currentTime))) {
            return false;
        }
        this.S1 = 0;
        if (this.V1 != null && !z) {
            Utilities.d.a(this.V1);
        }
        mv6 mv6Var2 = null;
        this.V1 = null;
        mv6 mv6Var3 = this.T1;
        if (mv6Var3 != null) {
            mv6Var = mv6Var3.clone();
        } else {
            mv6Var = null;
        }
        mv6 mv6Var4 = this.U1;
        if (mv6Var4 != null) {
            mv6Var2 = mv6Var4.clone();
        }
        cn.g3(new jp7(this, mv6Var, mv6Var2, (byte) 0));
        return true;
    }

    public final void G0(boolean z) {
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
            getConnectionsManager().sendRequest(tLMethod_contacts_getBlocked, new cm1(this, z, tLMethod_contacts_getBlocked, (byte) 8));
        }
    }

    public final Integer G1(long j, long j2) {
        mv6 mv6Var = (mv6) this.d0.f(j);
        if (mv6Var == null) {
            return null;
        }
        return (Integer) mv6Var.f(j2);
    }

    public final boolean G2(long j) {
        TLRPC.Chat chat;
        if (j < 0) {
            chat = N0(Long.valueOf(-j));
        } else {
            chat = null;
        }
        if (hh2.V(chat) && chat.in_news) {
            return true;
        }
        return false;
    }

    public final boolean G3(TLRPC.Chat chat, TLRPC.User user, TLRPC.TL_chatAdminRights tL_chatAdminRights) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        TLRPC.ChannelParticipant channelParticipant;
        if (tL_chatAdminRights != null) {
            TLRPC.TL_chatAdminRights tL_chatAdminRights2 = null;
            if (chat != null && user != null) {
                if (uwc.D(user)) {
                    tL_chatAdminRights2 = chat.admin_rights;
                } else {
                    TLRPC.ChatFull O0 = O0(chat.id);
                    if (O0 != null && (chatParticipants = O0.participants) != null && (arrayList = chatParticipants.participants) != null) {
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

    public final boolean G4(long j) {
        if (j != 0 && cn.S1()) {
            Long valueOf = Long.valueOf(j);
            HashMap hashMap = this.v4;
            Integer num = (Integer) hashMap.get(valueOf);
            if (num != null) {
                hashMap.put(Long.valueOf(j), Integer.valueOf(num.intValue() + 1));
                return true;
            } else if (v2((TLRPC.Dialog) this.W.f(j))) {
                hashMap.put(Long.valueOf(j), 1);
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public final void G5() {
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
        mv6 mv6Var = new mv6();
        mv6 mv6Var2 = new mv6();
        Iterator it3 = this.b0.entrySet().iterator();
        while (true) {
            int i4 = 1;
            if (it3.hasNext()) {
                Map.Entry entry = (Map.Entry) it3.next();
                Long l = (Long) entry.getKey();
                boolean B = km3.B(l.longValue());
                Iterator it4 = ((ConcurrentHashMap) entry.getValue()).entrySet().iterator();
                while (it4.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it4.next();
                    Integer num = (Integer) entry2.getKey();
                    ArrayList arrayList = (ArrayList) entry2.getValue();
                    mv6 mv6Var3 = new mv6();
                    mv6 mv6Var4 = new mv6();
                    mv6Var.k(l.longValue(), mv6Var3);
                    mv6Var2.k(l.longValue(), mv6Var4);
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
                                TLRPC.User a2 = a2(Long.valueOf(((hq7) obj).b));
                                if (a2 != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(c2(a2));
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
                                a0 = xo6.a0("IsTypingGroup", null, 2131748727, sb.toString());
                            } else if (arrayList.size() > 2) {
                                try {
                                    a0 = String.format(xo6.J0(arrayList.size() - 2, "AndMoreTypingGroup"), sb.toString(), Integer.valueOf(arrayList.size() - 2));
                                } catch (Exception unused) {
                                    a0 = "LOC_ERR: AndMoreTypingGroup";
                                }
                            } else {
                                a0 = xo6.a0("AreTypingGroup", null, 2131754074, sb.toString());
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
                        hq7 hq7Var = (hq7) arrayList.get(0);
                        TLRPC.User a22 = a2(Long.valueOf(hq7Var.b));
                        if (a22 != null) {
                            if (l.longValue() < 0 && !B) {
                                z = true;
                            } else {
                                z = false;
                            }
                            TLRPC.SendMessageAction sendMessageAction = hq7Var.c;
                            if (sendMessageAction instanceof TLRPC.TL_sendMessageRecordAudioAction) {
                                if (z) {
                                    M06 = xo6.a0("IsRecordingAudio", null, 2131748738, c2(a22));
                                } else {
                                    M06 = xo6.M0(2131745912, null);
                                }
                                str = M06;
                                i = 1;
                            } else {
                                if (sendMessageAction instanceof TLRPC.TL_sendMessageRecordRoundAction) {
                                    if (z) {
                                        M05 = xo6.a0("IsRecordingRound", null, 2131748737, c2(a22));
                                    } else {
                                        M05 = xo6.M0(2131745911, null);
                                    }
                                    str = M05;
                                } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadRoundAction) {
                                    if (z) {
                                        str = xo6.a0("IsSendingVideo", null, 2131748729, c2(a22));
                                    } else {
                                        str = xo6.M0(2131745128, null);
                                    }
                                } else {
                                    if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadAudioAction) {
                                        if (z) {
                                            M04 = xo6.a0("IsSendingAudio", null, 2131748733, c2(a22));
                                        } else {
                                            M04 = xo6.M0(2131745135, null);
                                        }
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadVideoAction) {
                                        if (z) {
                                            M04 = xo6.a0("IsSendingVideo", null, 2131748729, c2(a22));
                                        } else {
                                            M04 = xo6.M0(2131745128, null);
                                        }
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageRecordVideoAction) {
                                        if (z) {
                                            M04 = xo6.a0("IsRecordingVideo", null, 2131748736, c2(a22));
                                        } else {
                                            M04 = xo6.M0(2131745908, null);
                                        }
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadDocumentAction) {
                                        if (z) {
                                            M04 = xo6.a0("IsSendingFile", null, 2131748732, c2(a22));
                                        } else {
                                            M04 = xo6.M0(2131745134, null);
                                        }
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadPhotoAction) {
                                        if (z) {
                                            M04 = xo6.a0("IsSendingPhoto", null, 2131748730, c2(a22));
                                        } else {
                                            M04 = xo6.M0(2131745131, null);
                                        }
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageGamePlayAction) {
                                        if (z) {
                                            M03 = xo6.a0("IsSendingGame", null, 2131748731, c2(a22));
                                        } else {
                                            M03 = xo6.M0(2131745133, null);
                                        }
                                        i = 3;
                                        str = M03;
                                    } else {
                                        if (sendMessageAction instanceof TLRPC.TL_sendMessageGeoLocationAction) {
                                            if (z) {
                                                M0 = xo6.a0("IsSelectingLocation", null, 2131748734, c2(a22));
                                            } else {
                                                M0 = xo6.M0(2131745199, null);
                                            }
                                        } else if (sendMessageAction instanceof TLRPC.TL_sendMessageChooseContactAction) {
                                            if (z) {
                                                M0 = xo6.a0("IsSelectingContact", null, 2131748735, c2(a22));
                                            } else {
                                                M0 = xo6.M0(2131745200, null);
                                            }
                                        } else {
                                            if (sendMessageAction instanceof TLRPC.TL_sendMessageEmojiInteractionSeen) {
                                                String str2 = ((TLRPC.TL_sendMessageEmojiInteractionSeen) sendMessageAction).emoticon;
                                                if (z) {
                                                    M02 = xo6.a0("IsEnjoyngAnimations", null, 2131748739, c2(a22), str2);
                                                } else {
                                                    M02 = xo6.a0("EnjoyngAnimations", null, 2131751048, str2);
                                                }
                                            } else if (sendMessageAction instanceof TLRPC.TL_sendMessageChooseStickerAction) {
                                                if (z) {
                                                    M02 = xo6.a0("IsChoosingSticker", null, 2131748740, c2(a22));
                                                } else {
                                                    M02 = xo6.M0(2131752029, null);
                                                }
                                            } else if (z) {
                                                M0 = xo6.a0("IsTypingGroup", null, 2131748727, c2(a22));
                                            } else {
                                                M0 = xo6.M0(2131743364, null);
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
                        Paint paint = l8c.D0;
                        if (paint == null) {
                            paint = new Paint();
                            paint.setTypeface(cn.o());
                            paint.setTextSize(cn.M(14.0f));
                        }
                        mv6Var3.k(num.intValue(), u24.m(str, paint.getFontMetricsInt(), false, null, 0));
                        mv6Var4.k(num.intValue(), Integer.valueOf(i2));
                    }
                    it3 = it;
                    it4 = it2;
                    i4 = 1;
                }
            } else {
                this.h0 = mv6Var.m();
                cn.g3(new jp7(this, mv6Var, mv6Var2, (byte) 1));
                return;
            }
        }
    }

    public final void H(int i) {
        if (i == 0) {
            return;
        }
        et7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new wq7(messagesStorage, i, (byte) 0));
    }

    public final bk1 H0() {
        bk1 bk1Var = this.n0;
        if (bk1Var != null) {
            return bk1Var;
        }
        synchronized (D5[this.currentAccount]) {
            bk1 bk1Var2 = this.n0;
            if (bk1Var2 != null) {
                return bk1Var2;
            }
            bk1 bk1Var3 = new bk1(this.currentAccount);
            this.n0 = bk1Var3;
            return bk1Var3;
        }
    }

    public final String H1(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                TLRPC.RestrictionReason restrictionReason = (TLRPC.RestrictionReason) arrayList.get(i);
                Set set = this.Q3;
                if ((set == null || !set.contains(restrictionReason.reason)) && !"sensitive".equals(restrictionReason.reason)) {
                    if (!"all".equals(restrictionReason.platform)) {
                        if ("android".equals(restrictionReason.platform) || "android-ios".equals(restrictionReason.platform) || "ios-android".equals(restrictionReason.platform)) {
                            a.t();
                            if (!g41.a()) {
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

    public final boolean H2(long j) {
        if (j > 0) {
            return T2(b2(j));
        }
        return p2(N0(Long.valueOf(-j)));
    }

    public final void H3(vp7 vp7Var, ArrayList arrayList) {
        if (this.S && vp7Var != null && !vp7Var.d() && !arrayList.isEmpty()) {
            int min = Math.min(50, arrayList.size());
            long j = 1;
            for (int i = 0; i < min; i++) {
                j = (j * 31) + ((TLRPC.Dialog) arrayList.get(i)).id;
            }
            int i2 = vp7Var.a;
            SparseArray sparseArray = this.T;
            Long l = (Long) sparseArray.get(i2);
            if (l == null || l.longValue() != j) {
                sparseArray.put(vp7Var.a, Long.valueOf(j));
                ArrayList arrayList2 = new ArrayList(min);
                for (int i3 = 0; i3 < min; i3++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i3);
                    arrayList2.add(new Pair(Long.valueOf(dialog.id), Integer.valueOf(dialog.last_message_date)));
                }
                et7 messagesStorage = getMessagesStorage();
                int i4 = vp7Var.a;
                messagesStorage.getClass();
                if (!arrayList2.isEmpty()) {
                    messagesStorage.a.b(new pr7(messagesStorage, i4, arrayList2, (byte) 3));
                }
            }
        }
    }

    public final void H4(fi7 fi7Var) {
        long j;
        if (fi7Var == null) {
            return;
        }
        et7 messagesStorage = getMessagesStorage();
        long E0 = fi7.E0(fi7Var.k);
        int T0 = fi7Var.T0();
        messagesStorage.getClass();
        mv6 mv6Var = new mv6(1);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(T0));
        mv6Var.k(E0, arrayList);
        messagesStorage.J(new xn7((Object) messagesStorage, (Object) mv6Var, false, (byte) 2));
        TLMethod_ephemeral_deleteMessage tLMethod_ephemeral_deleteMessage = new TLMethod_ephemeral_deleteMessage();
        tLMethod_ephemeral_deleteMessage.peer = m1(fi7.E0(fi7Var.k));
        TLRPC.Message message = fi7Var.k;
        if (message != null) {
            j = message.ephemeralReceiverBotId;
        } else {
            j = 0;
        }
        tLMethod_ephemeral_deleteMessage.receiver_id = r1(j);
        tLMethod_ephemeral_deleteMessage.id = fi7Var.T0();
        getConnectionsManager().sendRequestTyped(tLMethod_ephemeral_deleteMessage, new os0((byte) 0));
    }

    public final boolean H5(ArrayList arrayList, long j) {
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
                fi7 fi7Var = (fi7) obj;
                if (fi7Var.B3() && !arrayList2.contains(Long.valueOf(fi7Var.k.from_id.user_id))) {
                    arrayList2.add(Long.valueOf(fi7Var.k.from_id.user_id));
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
                        if (arrayList2.contains(Long.valueOf(((hq7) arrayList4.get(i3)).b))) {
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

    public final void I(TLRPC.Chat chat, TLRPC.User user, dq7 dq7Var) {
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        if (!chat.megagroup && !hh2.T(chat)) {
            TLRPC.ChatFull O0 = O0(chat.id);
            boolean z = false;
            if (O0 != null) {
                TLRPC.ChatParticipants chatParticipants = O0.participants;
                if (chatParticipants != null && (arrayList = chatParticipants.participants) != null) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        chatParticipant = O0.participants.participants.get(i);
                        if (chatParticipant != null && chatParticipant.user_id == user.id) {
                            break;
                        }
                    }
                }
                chatParticipant = null;
                if (chatParticipant != null) {
                    z = true;
                }
                TLRPC.ChatParticipants chatParticipants2 = O0.participants;
                if (chatParticipants2 != null && chatParticipants2.admin_id == user.id) {
                    tL_chatAdminRights = di2.l0(true);
                } else {
                    tL_chatAdminRights = null;
                }
                dq7Var.a(z, tL_chatAdminRights, null);
                return;
            }
            dq7Var.a(false, null, null);
            return;
        }
        TLMethod_channels_getParticipant tLMethod_channels_getParticipant = new TLMethod_channels_getParticipant();
        tLMethod_channels_getParticipant.channel = i1(chat.id);
        tLMethod_channels_getParticipant.participant = q1(user);
        getConnectionsManager().sendRequest(tLMethod_channels_getParticipant, new uk5(dq7Var, (byte) 10));
    }

    public final int I0() {
        cx2 cx2Var;
        boolean p = getUserConfig().p();
        ht htVar = this.r4;
        if (p) {
            cx2Var = htVar.w1;
        } else {
            cx2Var = htVar.v1;
        }
        return cx2Var.f();
    }

    public final qba I1() {
        qba qbaVar = this.k0;
        if (qbaVar != null) {
            return qbaVar;
        }
        synchronized (D5[this.currentAccount]) {
            qba qbaVar2 = this.k0;
            if (qbaVar2 != null) {
                return qbaVar2;
            }
            qba qbaVar3 = new qba(this.currentAccount);
            this.k0 = qbaVar3;
            return qbaVar3;
        }
    }

    public final boolean I4() {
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

    public final void I5(long j, long j2, String str) {
        TLRPC.ChannelParticipant channelParticipant;
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        String str2 = str;
        N0(Long.valueOf(j));
        mv6 mv6Var = (mv6) this.v1.f(j);
        if (mv6Var != null && (channelParticipant = (TLRPC.ChannelParticipant) mv6Var.f(j2)) != null) {
            channelParticipant.rank = str2;
        }
        TLRPC.ChatFull O0 = O0(j);
        if (O0 != null && O0.participants != null) {
            for (int i = 0; i < O0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = O0.participants.participants.get(i);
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
        j38.f(this.currentAccount).k(2, 0);
        j38.f(this.currentAccount).k(j38.d4, Long.valueOf(j), Long.valueOf(j2), str2);
        et7 a0 = et7.a0(this.currentAccount);
        a0.a.b(new ir7(a0, -j, j2, str2, (byte) 0));
    }

    public final void J(TLRPC.Dialog dialog, TLRPC.InputPeer inputPeer, long j) {
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (!km3.B(dialog.id)) {
            long j2 = dialog.id;
            mv6 mv6Var = this.Z0;
            if (mv6Var.h(j2) < 0) {
                TLMethod_messages_getHistory tLMethod_messages_getHistory = new TLMethod_messages_getHistory();
                if (inputPeer == null) {
                    inputPeer = m1(dialog.id);
                }
                tLMethod_messages_getHistory.peer = inputPeer;
                tLMethod_messages_getHistory.limit = 1;
                mv6Var.k(dialog.id, Boolean.TRUE);
                if (g41.a) {
                    j19.r(dialog.id, new StringBuilder("checkLastDialogMessage for "));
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
                        tk4.g(exc, true);
                        j = getMessagesStorage().A(nativeByteBuffer);
                        getConnectionsManager().sendRequest(tLMethod_messages_getHistory, new im7(this, dialog, j, (byte) 12));
                    }
                    j = getMessagesStorage().A(nativeByteBuffer);
                }
                getConnectionsManager().sendRequest(tLMethod_messages_getHistory, new im7(this, dialog, j, (byte) 12));
            }
        }
    }

    public final void J0(long j) {
        K0(j, 0, 0L, null);
    }

    public final jq7 J1() {
        jq7 jq7Var = this.r5;
        if (jq7Var == null) {
            jq7 jq7Var2 = new jq7(this.currentAccount);
            this.r5 = jq7Var2;
            return jq7Var2;
        }
        return jq7Var;
    }

    public final boolean J2(long j, boolean z) {
        TLRPC.Dialog dialog = this.v2;
        if (dialog != null && dialog.id == j) {
            if (!z || this.w2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean J3() {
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

    public final void J4(Object obj, TLRPC.Document document) {
        if (obj != null && fi7.E3(document, false)) {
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
            getConnectionsManager().sendRequest(tLMethod_messages_saveGif, new zi5(this, obj, tLMethod_messages_saveGif, (byte) 21));
        }
    }

    public final void J5(long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq7.J5(long):void");
    }

    public final void K(boolean z) {
        int i;
        gq7 gq7Var;
        int i2;
        if (getUserConfig().f() != null) {
            if (!this.Z4 && ((gq7Var = this.K3) == null || gq7Var.g() || z)) {
                this.Z4 = true;
                TLMethod_help_getPeerColors tLMethod_help_getPeerColors = new TLMethod_help_getPeerColors();
                gq7 gq7Var2 = this.K3;
                if (gq7Var2 != null) {
                    i2 = gq7Var2.b;
                } else {
                    i2 = 0;
                }
                tLMethod_help_getPeerColors.hash = i2;
                if (gq7Var2 != null && gq7Var2.g()) {
                    tLMethod_help_getPeerColors.hash = 0;
                }
                getConnectionsManager().sendRequest(tLMethod_help_getPeerColors, new zk7(this, (byte) 19));
            }
            if (!this.a5) {
                gq7 gq7Var3 = this.L3;
                if (gq7Var3 == null || gq7Var3.g() || z) {
                    this.a5 = true;
                    TLMethod_help_getPeerProfileColors tLMethod_help_getPeerProfileColors = new TLMethod_help_getPeerProfileColors();
                    gq7 gq7Var4 = this.L3;
                    if (gq7Var4 != null) {
                        i = gq7Var4.b;
                    } else {
                        i = 0;
                    }
                    tLMethod_help_getPeerProfileColors.hash = i;
                    if (gq7Var4 != null && gq7Var4.g()) {
                        tLMethod_help_getPeerProfileColors.hash = 0;
                    }
                    getConnectionsManager().sendRequest(tLMethod_help_getPeerProfileColors, new zk7(this, (byte) 20));
                }
            }
        }
    }

    public final void K0(final long r18, final int r20, long r21, org.telegram.tgnet.TLRPC.InputChannel r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq7.K0(long, int, long, org.telegram.tgnet.TLRPC$InputChannel):void");
    }

    public final TLRPC.TL_messages_savedReactionsTags K1(long j, boolean z) {
        HashSet hashSet = this.X4;
        if (hashSet != null && hashSet.contains(Long.valueOf(j)) && !z) {
            mv6 mv6Var = this.Y4;
            if (mv6Var == null) {
                return null;
            }
            return (TLRPC.TL_messages_savedReactionsTags) mv6Var.f(j);
        }
        HashSet hashSet2 = this.X4;
        if (hashSet2 == null) {
            hashSet2 = new HashSet();
            this.X4 = hashSet2;
        }
        hashSet2.add(Long.valueOf(j));
        getMessagesStorage().a.b(new nl7(this, j, (byte) 9));
        return null;
    }

    public final boolean K2(int i, long j, boolean z) {
        Boolean bool = (Boolean) this.q5.get(j + "_" + i);
        if (bool != null && bool.booleanValue() == z) {
            return true;
        }
        return false;
    }

    public final void K3(vp7 vp7Var) {
        for (int i = 0; i < 2; i++) {
            if (this.Q[i] == vp7Var) {
                m5(null);
                getNotificationCenter().k(j38.r, Boolean.TRUE);
                return;
            }
        }
    }

    public final void K4(long j, TLRPC.PeerSettings peerSettings) {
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
            edit.putLong(yz6.l(j, "dialog_botid"), peerSettings.business_bot_id);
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
        edit.putLong(yz6.l(j, "dialog_bar_paying_"), peerSettings.charge_paid_message_stars);
        if (peerSettings.spam && j > 0 && !u2(j)) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean i4 = i4(edit, j, peerSettings.spam);
        int i3 = j38.S0;
        int i5 = j38.r;
        if (objArr == null) {
            if (sharedPreferences.getInt("dialog_bar_vis3" + j, 0) == 3) {
                edit.apply();
                if (i4) {
                    getNotificationCenter().k(i5, new Object[0]);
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
        if (g41.a) {
            StringBuilder o = j19.o(j, "peer settings loaded for ", " add = ");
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
            tk4.b(o.toString());
        }
        String l = yz6.l(j, "dialog_bar_vis3");
        if (z) {
            i2 = 1;
        }
        edit.putInt(l, i2);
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
                edit.putInt(yz6.l(j, "dialog_bar_distance"), peerSettings.geo_distance);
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
        if (i4) {
            getNotificationCenter().k(i5, new Object[0]);
        }
        getNotificationCenter().k(i3, Long.valueOf(j));
    }

    public final void K5(HashSet hashSet) {
        J5(0L);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            J5(((Long) it.next()).longValue());
        }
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
            SharedPreferences f1 = f1();
            f1.getBoolean("proxy_enabled", false);
            String string = f1.getString("proxy_ip", "");
            String string2 = f1.getString("proxy_secret", "");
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
                f1().edit().putLong("proxy_dialog", this.x2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", this.r2).commit();
                cn.g3(new co7(this, (byte) 18));
            }
        }
    }

    public final void L0(TLRPC.Chat chat, TLRPC.User user, kyc kycVar) {
        if (chat != null) {
            TLMethod_channels_getParticipant tLMethod_channels_getParticipant = new TLMethod_channels_getParticipant();
            tLMethod_channels_getParticipant.channel = i1(chat.id);
            tLMethod_channels_getParticipant.participant = q1(user);
            getConnectionsManager().sendRequest(tLMethod_channels_getParticipant, new yj1(kycVar, (byte) 1));
            return;
        }
        kycVar.a(null);
    }

    public final void L1() {
        K1(0L, false);
    }

    public final boolean L2(java.util.ArrayList r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq7.L2(java.util.ArrayList):boolean");
    }

    public final void L3(e eVar, TLRPC.User user, String str, int i, l31 l31Var, boolean z, boolean z2) {
        if (user == null) {
            return;
        }
        boolean[] zArr = {false};
        if (l31Var != null) {
            l31Var.b = new pp1(zArr, (byte) 6);
            l31Var.d();
        }
        tm7 tm7Var = new tm7(this, eVar, l31Var, zArr, user, str, z, z2, r9);
        x57 mediaDataController = getMediaDataController();
        long j = user.id;
        HashMap hashMap = mediaDataController.B1;
        TL_bots.BotInfo botInfo = (TL_bots.BotInfo) hashMap.get(j + "_" + j);
        TL_bots.BotInfo[] botInfoArr = {botInfo};
        if (user.bot_has_main_app) {
            tm7Var.run();
        } else if (botInfo == null) {
            x57 mediaDataController2 = getMediaDataController();
            long j2 = user.id;
            mediaDataController2.K0(j2, j2, false, i, new um7(this, zArr, botInfoArr, user, i, tm7Var));
        } else {
            tm7Var.run();
        }
    }

    public final boolean L4(String str, SparseIntArray sparseIntArray, SharedPreferences.Editor editor, ArrayList arrayList) {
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

    public final boolean L5(long j, pm9 pm9Var, boolean z) {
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
                        mv6 mv6Var = this.Y4;
                        tL_messages_savedReactionsTags = new TLRPC.TL_messages_savedReactionsTags();
                        mv6Var.k(j2, tL_messages_savedReactionsTags);
                    }
                }
                int i3 = 0;
                boolean z3 = false;
                while (i3 < tL_messages_savedReactionsTags.tags.size()) {
                    TLRPC.TL_savedReactionTag tL_savedReactionTag = tL_messages_savedReactionsTags.tags.get(i3);
                    if (pm9Var.f(tL_savedReactionTag.reaction)) {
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
                    tL_savedReactionTag2.reaction = pm9Var.g();
                    tL_savedReactionTag2.count = 1;
                    tL_messages_savedReactionsTags.tags.add(tL_savedReactionTag2);
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void M(long j, long j2, SparseBooleanArray sparseBooleanArray) {
        N(j, j2, sparseBooleanArray, false);
    }

    public final qp7 M0(long j) {
        qp7 qp7Var;
        TLMethod_channels_getChannelRecommendations tLMethod_channels_getChannelRecommendations;
        if (this.W4 == null) {
            this.W4 = new HashMap();
        }
        boolean p = getUserConfig().p();
        if (this.W4.containsKey(Long.valueOf(j))) {
            qp7Var = (qp7) this.W4.get(Long.valueOf(j));
            if (qp7Var == null || qp7Var.a == p) {
                return qp7Var;
            }
        } else {
            qp7Var = null;
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i > 0) {
            TLMethod_bots_getBotRecommendations tLMethod_bots_getBotRecommendations = new TLMethod_bots_getBotRecommendations();
            tLMethod_bots_getBotRecommendations.bot = r1(j);
            tLMethod_channels_getChannelRecommendations = tLMethod_bots_getBotRecommendations;
        } else {
            TLMethod_channels_getChannelRecommendations tLMethod_channels_getChannelRecommendations2 = new TLMethod_channels_getChannelRecommendations();
            if (i != 0) {
                tLMethod_channels_getChannelRecommendations2.channel = i1(-j);
            }
            tLMethod_channels_getChannelRecommendations = tLMethod_channels_getChannelRecommendations2;
        }
        this.W4.put(Long.valueOf(j), null);
        getConnectionsManager().sendRequest(tLMethod_channels_getChannelRecommendations, new l57(this, p, j, (byte) 1));
        return qp7Var;
    }

    public final String M1(TLRPC.Reaction reaction) {
        TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags;
        boolean z;
        mv6 mv6Var = this.Y4;
        if (mv6Var == null || (tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) mv6Var.f(0L)) == null) {
            return null;
        }
        for (int i = 0; i < tL_messages_savedReactionsTags.tags.size(); i++) {
            TLRPC.Reaction reaction2 = tL_messages_savedReactionsTags.tags.get(i).reaction;
            Paint paint = qm9.T;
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

    public final boolean M2() {
        TLRPC.UserFull b2 = b2(getUserConfig().e());
        if (b2 == null) {
            return false;
        }
        return !b2.sponsored_enabled;
    }

    public final void M3(String str, final e eVar, final int i, final l31 l31Var) {
        TLRPC.Chat chat;
        TLRPC.User user;
        if (str != null && eVar != null) {
            TLObject f2 = f2(str);
            if (f2 instanceof TLRPC.User) {
                user = (TLRPC.User) f2;
                if (!user.min) {
                    chat = null;
                }
                user = null;
                chat = null;
            } else {
                if (f2 instanceof TLRPC.Chat) {
                    TLRPC.Chat chat2 = (TLRPC.Chat) f2;
                    if (!chat2.min) {
                        chat = chat2;
                        user = null;
                    }
                }
                user = null;
                chat = null;
            }
            if (user != null) {
                N3(user, null, eVar, i);
            } else if (chat != null) {
                N3(null, chat, eVar, 1);
            } else if (eVar.getParentActivity() != null) {
                final ef[] efVarArr = {new ef(3, null, eVar.getParentActivity())};
                final boolean[] zArr = {false};
                getMessagesController().d2().a(str, null, new kyc() {
                    @Override
                    public final void a(Object obj) {
                        Long l = (Long) obj;
                        l31 l31Var2 = l31Var;
                        ef[] efVarArr2 = efVarArr;
                        try {
                            if (l31Var2 != null) {
                                l31Var2.b();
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
                                pq7 pq7Var = pq7.this;
                                if (i2 < 0) {
                                    pq7Var.N3(null, pq7Var.N0(Long.valueOf(-l.longValue())), eVar2, 1);
                                } else {
                                    pq7Var.N3(pq7Var.a2(l), null, eVar2, i);
                                }
                            } else if (eVar2.getParentActivity() != null) {
                                try {
                                    if (eVar2 instanceof yx1) {
                                        ((yx1) eVar2).ac();
                                    }
                                    d61.b0(eVar2).t(xo6.M0(2131747700, null), null).j();
                                } catch (Exception e) {
                                    tk4.g(e, true);
                                }
                            }
                        }
                    }
                });
                if (l31Var != null) {
                    l31Var.b = new pp1(zArr, (byte) 5);
                    l31Var.d();
                    return;
                }
                cn.h3(new yt6(efVarArr, zArr, eVar, (byte) 25), 500L);
            }
        }
    }

    public final void M4(long j, TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags) {
        getMessagesStorage().a.b(new gp6(this, j, tL_messages_savedReactionsTags, (byte) 8));
    }

    public final void M5() {
        byte b;
        long j;
        int i;
        long j2;
        long j3;
        byte b2;
        int i2;
        int i3;
        mv6 mv6Var;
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
            iq7 iq7Var = (iq7) arrayList2.get(i6);
            if (iq7Var.f <= elapsedRealtime) {
                P(iq7Var);
                arrayList2.remove(i6);
                this.O1.l(iq7Var.a);
                i6--;
                size--;
            }
            i6++;
        }
        int size2 = arrayList.size();
        int i7 = 0;
        while (i7 < size2) {
            iq7 iq7Var2 = (iq7) arrayList.get(i7);
            if (iq7Var2.f <= elapsedRealtime) {
                P(iq7Var2);
                arrayList.remove(i7);
                this.Q1.remove(iq7Var2.a + "_" + iq7Var2.b);
                i7 += -1;
                size2 += -1;
            }
            i7++;
        }
        k4b n = k4b.n(this.currentAccount);
        if (n.getUserConfig().o()) {
            m4b m4bVar = n.R;
            if (!m4bVar.c || !m4bVar.b.isEmpty()) {
                m4bVar.l();
            }
            if (!n.x) {
                n.x = true;
                cn.g3(new hz6((byte) 28));
                n.v("launch: " + n4b.e(a.b) + " primary=" + n.r() + " frozen=" + n.a + " state=" + k4b.g(n.c));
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
            long j4 = 1000;
            long j5 = 0;
            if (getUserConfig().o()) {
                if (!this.f4 && getConnectionsManager().getPauseTime() == 0 && a.w && !a.I) {
                    if (a.K != 0 && Math.abs(a.K - System.currentTimeMillis()) > 1000 && this.J2 != 1 && (this.H2 == 0 || Math.abs(System.currentTimeMillis() - this.H2) >= 55000 || this.K2)) {
                        this.J2 = (byte) 1;
                        if (this.I2 != 0) {
                            getConnectionsManager().cancelRequest(this.I2, true);
                        }
                        TLMethod_account_updateStatus tLMethod_account_updateStatus = new TLMethod_account_updateStatus();
                        tLMethod_account_updateStatus.offline = false;
                        this.I2 = getConnectionsManager().sendRequest(tLMethod_account_updateStatus, new zk7(this, (byte) 8));
                    }
                } else if (this.J2 != 2 && !this.K2 && Math.abs(System.currentTimeMillis() - getConnectionsManager().getPauseTime()) >= 2000) {
                    this.J2 = (byte) 2;
                    if (this.I2 != 0) {
                        getConnectionsManager().cancelRequest(this.I2, true);
                    }
                    TLMethod_account_updateStatus tLMethod_account_updateStatus2 = new TLMethod_account_updateStatus();
                    tLMethod_account_updateStatus2.offline = true;
                    this.I2 = getConnectionsManager().sendRequest(tLMethod_account_updateStatus2, new zk7(this, (byte) 9));
                }
                if (this.S0.m() != 0) {
                    for (int i8 = 0; i8 < this.S0.m(); i8++) {
                        long j6 = this.S0.j(i8);
                        if (Math.abs(currentTimeMillis - this.T0.valueAt(i8)) >= 1500) {
                            if (g41.a) {
                                tk4.b("QUEUE CHANNEL " + j6 + " UPDATES WAIT TIMEOUT - CHECK QUEUE");
                            }
                            U3(0, j6);
                        }
                    }
                }
                for (int i9 = 0; i9 < 3; i9++) {
                    if (Z1(i9) != 0 && Math.abs(currentTimeMillis - Z1(i9)) >= 1500) {
                        if (g41.a) {
                            tk4.b(i9 + " QUEUE UPDATES WAIT TIMEOUT - CHECK QUEUE");
                        }
                        e4(i9, 0);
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
                        mv6Var = this.F0;
                        if (i10 >= m) {
                            break;
                        }
                        long j7 = mv6Var.j(i10);
                        TLMethod_messages_getMessagesViews tLMethod_messages_getMessagesViews = new TLMethod_messages_getMessagesViews();
                        tLMethod_messages_getMessagesViews.peer = m1(j7);
                        tLMethod_messages_getMessagesViews.id = (ArrayList) this.F0.n(i10);
                        if (i10 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        tLMethod_messages_getMessagesViews.increment = z;
                        getConnectionsManager().sendRequest(tLMethod_messages_getMessagesViews, new im7(this, j7, tLMethod_messages_getMessagesViews, (byte) 6));
                        i10++;
                        currentTime2 = currentTime2;
                        j4 = j4;
                    }
                    j = j4;
                    i = currentTime2;
                    mv6Var.b();
                } else {
                    j = 1000;
                    i = currentTime2;
                }
                if (this.H0 > 0) {
                    cn.g3(new sl7(this, i, (byte) 2));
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
                    cn.g3(new cm7(this, (byte) 29));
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
                            J0(keyAt);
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
                        tLMethod_messages_getOnlines.peer = m1(-keyAt2);
                        getConnectionsManager().sendRequest(tLMethod_messages_getOnlines, new wk7(this, keyAt2, (byte) 12));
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
                            long j8 = j5;
                            if (arrayList6 != null) {
                                int i16 = i5;
                                while (i16 < arrayList6.size()) {
                                    hq7 hq7Var = (hq7) arrayList6.get(i16);
                                    if (hq7Var.c instanceof TLRPC.TL_sendMessageGamePlayAction) {
                                        i3 = 30000;
                                    } else {
                                        i3 = 5900;
                                    }
                                    byte b4 = b;
                                    int i17 = i15;
                                    long j9 = currentTimeMillis;
                                    if (hq7Var.a + i3 < j9) {
                                        arrayList6.remove(hq7Var);
                                        i16--;
                                        b3 = b4;
                                    }
                                    i16++;
                                    b = b4;
                                    i15 = i17;
                                    currentTimeMillis = j9;
                                }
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
                            j5 = j8;
                            b = b5;
                            currentTimeMillis = j10;
                            i5 = 0;
                        }
                    }
                    long j11 = currentTimeMillis;
                    byte b6 = b;
                    long j12 = j5;
                    if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                        this.b0.remove(l);
                        arrayList4.remove(i14);
                        i14--;
                    }
                    i14++;
                    j5 = j12;
                    b = b6;
                    currentTimeMillis = j11;
                    i5 = 0;
                }
                j2 = currentTimeMillis;
                byte b7 = b;
                j3 = j5;
                G5();
                if (b3 != 0) {
                    b2 = b7;
                    cn.g3(new co7(this, b2));
                } else {
                    b2 = b7;
                }
            }
            if (l8c.o == b2 && Math.abs(j2 - y5) >= 60) {
                cn.g3(this.F2);
                y5 = j2;
            }
            if (getUserConfig().n0 != null && Math.abs(j2 - z5) >= 60) {
                cn.g3(this.G2);
                z5 = j2;
            }
            if (this.i2 != j3 && Math.abs(SystemClock.elapsedRealtime() - this.i2) >= 10800000) {
                PushListenerController.sendRegistrationToServer(yxa.e, yxa.f);
            }
            getLocationController().t();
            L(false);
            if (this.D2 <= getConnectionsManager().getCurrentTime() && !this.C2 && getUserConfig().o()) {
                this.C2 = true;
                getConnectionsManager().sendRequest(new TLMethod_help_getTermsOfServiceUpdate(), new zk7(this, (byte) 0));
            }
        }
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
                throw new UnsupportedOperationException("Method not decompiled: defpackage.yk7.run():void");
            }
        });
    }

    public final TLRPC.Chat N0(Long l) {
        return (TLRPC.Chat) this.b.get(l);
    }

    public final TLRPC.TL_channels_sendAsPeers N1(long j) {
        return O1(j, false);
    }

    public final void N3(org.telegram.tgnet.TLRPC.User r8, org.telegram.tgnet.TLRPC.Chat r9, org.telegram.ui.ActionBar.e r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq7.N3(org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.ui.ActionBar.e, int):void");
    }

    public final void N4(k8c k8cVar, j8c j8cVar, boolean z, boolean z2) {
        TLRPC.TL_theme tL_theme;
        if (j8cVar != null) {
            tL_theme = j8cVar.r;
        } else {
            tL_theme = k8cVar.J;
        }
        if (tL_theme != null) {
            TLMethod_account_saveTheme tLMethod_account_saveTheme = new TLMethod_account_saveTheme();
            TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
            tL_inputTheme.id = tL_theme.id;
            tL_inputTheme.access_hash = tL_theme.access_hash;
            tLMethod_account_saveTheme.theme = tL_inputTheme;
            tLMethod_account_saveTheme.unsave = z2;
            getConnectionsManager().sendRequest(tLMethod_account_saveTheme, new lj2((byte) 0));
            getConnectionsManager().resumeNetworkMaybe();
        }
        if (!z2) {
            k2(k8cVar, j8cVar, z);
        }
    }

    public final void N5(String str, TLObject tLObject, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            ConcurrentHashMap concurrentHashMap = this.e;
            concurrentHashMap.remove(str);
            if (z) {
                concurrentHashMap.put(str.toLowerCase(), tLObject);
            }
        }
    }

    public final void O() {
        j03 contactsController = getContactsController();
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
        Utilities.e.b(new oz2(contactsController, (byte) 4));
        MediaController.x().j();
        h58 notificationsController = getNotificationsController();
        notificationsController.w.clear();
        notificationsController.x.clear();
        notificationsController.U = false;
        h58.o0.b(new v48(notificationsController, (byte) 2));
        eqa sendMessagesHelper = getSendMessagesHelper();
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
        bga secretChatHelper = getSecretChatHelper();
        secretChatHelper.a.clear();
        secretChatHelper.e.clear();
        secretChatHelper.b.clear();
        secretChatHelper.c.clear();
        secretChatHelper.d.clear();
        secretChatHelper.f.clear();
        secretChatHelper.h.clear();
        secretChatHelper.n = false;
        sq6 locationController = getLocationController();
        locationController.M.clear();
        locationController.N.b();
        locationController.c.b();
        locationController.K.b();
        locationController.d.b();
        sq6.s();
        Utilities.d.b(new jq6(locationController, (byte) 2));
        x57 mediaDataController = getMediaDataController();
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
            Utilities.e.b(new hz6((byte) 2));
        }
        mediaDataController.e0.clear();
        mediaDataController.r1 = false;
        mediaDataController.q1 = false;
        mediaDataController.m1.clear();
        mediaDataController.n1.clear();
        mediaDataController.o1.clear();
        mediaDataController.p1.clear();
        cn.g3(new w27(mediaDataController, (byte) 5));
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
        I1().a();
        c cVar = c.U[this.currentAccount];
        if (cVar != null) {
            pf5.A(cVar.N);
            cVar.K.clear();
            cVar.R.clear();
            WalletEngine2 walletEngine2 = cVar.b;
            if (walletEngine2 != null) {
                walletEngine2.close();
                cVar.b = null;
                cVar.d = null;
            }
            te5 te5Var = cVar.o;
            if (te5Var != null) {
                te5Var.b();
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
            zf5 zf5Var = cVar.t;
            if (zf5Var != null) {
                zf5Var.h();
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
        lf5 lf5Var = lf5.s[i4];
        if (lf5Var != null) {
            int i5 = lf5Var.a;
            if (lf5Var.e >= 0) {
                ConnectionsManager.getInstance(i5).cancelRequest(lf5Var.e, true);
                lf5Var.e = -1;
            }
            lf5Var.b();
            cn.r(lf5Var.h);
            cn.r(lf5Var.i);
            lf5Var.g = -1;
            lf5Var.f = null;
            lf5Var.m = -1L;
            lf5Var.j = 0;
            lf5Var.l = false;
            lf5Var.b = null;
            lf5Var.c = 0L;
            lf5Var.d = 0L;
            lf5Var.k = 0;
            lf5Var.q.clear();
            lf5.l(i5).edit().clear().apply();
        }
        lf5.l(i4).edit().clear().apply();
        upb upbVar = this.j0;
        if (upbVar != null) {
            upbVar.p();
        }
        auc aucVar = this.l0;
        if (aucVar != null) {
            aucVar.a();
        }
        Utilities.d.b(new g4b(k4b.n(this.currentAccount), (byte) 0));
        this.s3 = false;
        gq3.J4[this.currentAccount] = false;
        this.c4.edit().clear().commit();
        this.e4.edit().putLong("lastGifLoadTime", 0L).putLong("lastStickersLoadTime", 0L).putLong("lastStickersLoadTimeMask", 0L).putLong("lastStickersLoadTimeFavs", 0L).commit();
        yz6.h(this.d4.edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("gifhint"), "reminderhint", "soundHint", "dcDomainName2", "webFileDatacenterId").remove("themehint").remove("showFiltersTooltip").remove("transcribeButtonPressed").commit();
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
        vp7[] vp7VarArr = this.Q;
        vp7VarArr[1] = null;
        vp7VarArr[0] = null;
        this.L0.clear();
        this.O0.clear();
        this.P0 = false;
        this.R0.clear();
        this.Q0 = false;
        this.f4 = false;
        Utilities.d.b(new co7(this, (byte) 15));
        this.s0.clear();
        this.t0.clear();
        this.u0.clear();
        this.C0.clear();
        int i8 = 0;
        while (true) {
            mv6[] mv6VarArr = this.e0;
            if (i8 >= mv6VarArr.length) {
                break;
            }
            mv6 mv6Var = mv6VarArr[i8];
            if (mv6Var != null) {
                mv6Var.b();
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
        Utilities.d.b(new co7(this, (byte) 16));
        if (this.V1 != null) {
            Utilities.d.a(this.V1);
            this.V1 = null;
        }
        h();
        cn.g3(new co7(this, (byte) 17));
    }

    public final TLRPC.ChatFull O0(long j) {
        return (TLRPC.ChatFull) this.h1.f(j);
    }

    public final TLRPC.TL_channels_sendAsPeers O1(long j, boolean z) {
        mv6 mv6Var;
        TLRPC.Chat N0;
        if (z) {
            mv6Var = this.A1;
        } else {
            mv6Var = this.z1;
        }
        mv6 mv6Var2 = mv6Var;
        lq7 lq7Var = (lq7) mv6Var2.f(j);
        if (lq7Var != null) {
            return lq7Var.a;
        }
        if (!z && ((N0 = N0(Long.valueOf(-j))) == null || !hh2.k(N0))) {
            return null;
        }
        ?? obj = new Object();
        mv6Var2.k(j, obj);
        TLMethod_channels_getSendAs tLMethod_channels_getSendAs = new TLMethod_channels_getSendAs();
        tLMethod_channels_getSendAs.peer = m1(j);
        tLMethod_channels_getSendAs.for_live_stories = z;
        getConnectionsManager().sendRequest(tLMethod_channels_getSendAs, new ov0(this, mv6Var2, j, (lq7) obj, z));
        return null;
    }

    public final boolean O2(long j) {
        String str = "dialog_bar_vis3" + j;
        SharedPreferences sharedPreferences = this.c4;
        if (sharedPreferences.getInt(str, 0) != 2 || (!yz6.w("dialog_bar_report", j, sharedPreferences, false) && !yz6.w("dialog_bar_block", j, sharedPreferences, false))) {
            return false;
        }
        return true;
    }

    public final void O3(int i) {
        boolean z;
        ArrayList arrayList;
        TLRPC.User f;
        if (i == 1) {
            Context context = a.b;
            int i2 = this.currentAccount;
            long e = getUserConfig().e();
            if (e == 0) {
                Object obj = pf5.g;
            } else {
                synchronized (pf5.g) {
                    ArrayList o = pf5.o(context, e);
                    int size = o.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = o.get(i3);
                        i3++;
                        new pf5(i2, context, (String) obj2).C();
                    }
                }
            }
            if (getUserConfig().d && yxa.f.length() == 0) {
                TLMethod_account_unregisterDevice tLMethod_account_unregisterDevice = new TLMethod_account_unregisterDevice();
                tLMethod_account_unregisterDevice.token = yxa.f;
                tLMethod_account_unregisterDevice.token_type = yxa.e;
                for (int i4 = 0; i4 < 4; i4++) {
                    hwc h = hwc.h(i4);
                    if (i4 != this.currentAccount && h.o()) {
                        tLMethod_account_unregisterDevice.other_uids.add(Long.valueOf(h.e()));
                    }
                }
                getConnectionsManager().sendRequest(tLMethod_account_unregisterDevice, new lj2((byte) 0));
            }
            TLMethod_auth_logOut tLMethod_auth_logOut = new TLMethod_auth_logOut();
            ConnectionsManager connectionsManager = getConnectionsManager();
            k4b n = k4b.n(this.currentAccount);
            Utilities.d.b(new f57(n, n.R.f(), new fe7(connectionsManager, tLMethod_auth_logOut, (byte) 25), (byte) 25));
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
        ui4.a(ui4.k.e(this.currentAccount, 0, 0, false));
        nnf.a(this.currentAccount);
        ArrayList arrayList2 = (ArrayList) getNotificationCenter().a.get(j38.J2);
        if (arrayList2 == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(arrayList2.size());
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                f38 f38Var = (f38) arrayList2.get(i5);
                if (f38Var instanceof i38) {
                    f38Var = (f38) ((i38) f38Var).b.get();
                }
                if (f38Var != null) {
                    arrayList.add(f38Var);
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
        if (hwc.w0 == this.currentAccount) {
            int i7 = 0;
            while (true) {
                if (i7 < 4) {
                    if (hwc.h(i7).o()) {
                        break;
                    }
                    i7++;
                } else {
                    i7 = -1;
                    break;
                }
            }
            if (i7 != -1) {
                hwc.w0 = i7;
                hwc.h(0).u(false);
                LaunchActivity launchActivity = LaunchActivity.O1;
                if (launchActivity != null) {
                    launchActivity.K();
                }
            }
        }
        getNotificationCenter().k(j38.J2, new Object[0]);
        et7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new fs7(messagesStorage, false, (byte) 1));
        O();
        j03 contactsController = getContactsController();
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
                        if (hwc.h(i9).f() != null) {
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

    public final void O4(defpackage.k8c r20, defpackage.j8c r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq7.O4(k8c, j8c):void");
    }

    public final void O5(boolean z, boolean z2) {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        if (tL_webBrowserSettings != null) {
            tL_webBrowserSettings.open_external_browser = z;
            tL_webBrowserSettings.display_close_button = z2;
            j5(tL_webBrowserSettings);
        }
        TLMethod_account_updateWebBrowserSettings tLMethod_account_updateWebBrowserSettings = new TLMethod_account_updateWebBrowserSettings();
        tLMethod_account_updateWebBrowserSettings.open_external_browser = z;
        tLMethod_account_updateWebBrowserSettings.display_close_button = z2;
        getConnectionsManager().sendRequestTyped(tLMethod_account_updateWebBrowserSettings, new oc((byte) 0), new yl7(this, (byte) 1));
    }

    public final void P(iq7 iq7Var) {
        TLMethod_messages_readHistory tLMethod_messages_readHistory;
        if (iq7Var.b != 0 && iq7Var.c == 0) {
            TLMethod_messages_readDiscussion tLMethod_messages_readDiscussion = new TLMethod_messages_readDiscussion();
            tLMethod_messages_readDiscussion.msg_id = (int) iq7Var.b;
            tLMethod_messages_readDiscussion.peer = m1(iq7Var.a);
            tLMethod_messages_readDiscussion.read_max_id = iq7Var.d;
            getConnectionsManager().sendRequest(tLMethod_messages_readDiscussion, new lj2((byte) 0));
            return;
        }
        boolean B = km3.B(iq7Var.a);
        long j = iq7Var.a;
        if (!B) {
            TLRPC.InputPeer m1 = m1(j);
            if (iq7Var.c != 0) {
                TLMethod_messages_readSavedHistory tLMethod_messages_readSavedHistory = new TLMethod_messages_readSavedHistory();
                tLMethod_messages_readSavedHistory.parent_peer = m1(iq7Var.a);
                tLMethod_messages_readSavedHistory.peer = m1(iq7Var.c);
                tLMethod_messages_readSavedHistory.max_id = iq7Var.d;
                tLMethod_messages_readHistory = tLMethod_messages_readSavedHistory;
            } else if (m1 instanceof TLRPC.TL_inputPeerChannel) {
                TLMethod_channels_readHistory tLMethod_channels_readHistory = new TLMethod_channels_readHistory();
                tLMethod_channels_readHistory.channel = i1(-iq7Var.a);
                tLMethod_channels_readHistory.max_id = iq7Var.d;
                tLMethod_messages_readHistory = tLMethod_channels_readHistory;
            } else {
                TLMethod_messages_readHistory tLMethod_messages_readHistory2 = new TLMethod_messages_readHistory();
                tLMethod_messages_readHistory2.peer = m1;
                tLMethod_messages_readHistory2.max_id = iq7Var.d;
                tLMethod_messages_readHistory = tLMethod_messages_readHistory2;
            }
            getConnectionsManager().sendRequest(tLMethod_messages_readHistory, new zk7(this, (byte) 25));
            return;
        }
        TLRPC.EncryptedChat b1 = b1(Integer.valueOf((int) (j & 4294967295L)));
        byte[] bArr = b1.auth_key;
        if (bArr != null && bArr.length > 1 && (b1 instanceof TLRPC.TL_encryptedChat)) {
            TLMethod_messages_readEncryptedHistory tLMethod_messages_readEncryptedHistory = new TLMethod_messages_readEncryptedHistory();
            TLRPC.TL_inputEncryptedChat tL_inputEncryptedChat = new TLRPC.TL_inputEncryptedChat();
            tLMethod_messages_readEncryptedHistory.peer = tL_inputEncryptedChat;
            tL_inputEncryptedChat.chat_id = b1.id;
            tL_inputEncryptedChat.access_hash = b1.access_hash;
            tLMethod_messages_readEncryptedHistory.max_date = iq7Var.e;
            getConnectionsManager().sendRequest(tLMethod_messages_readEncryptedHistory, new lj2((byte) 0));
        }
    }

    public final int P0(long j) {
        TLRPC.ChatFull O0 = v1(this.currentAccount).O0(-j);
        if (O0 != null && (!(O0 instanceof TLRPC.TL_chatFull) ? (O0.flags2 & 8192) != 0 : (O0.flags & 1048576) != 0)) {
            return O0.reactions_limit;
        }
        return this.r4.y3.f();
    }

    public final long P1(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i > 0) {
            if (j == getUserConfig().e()) {
                return 0L;
            }
            TLRPC.UserFull b2 = b2(j);
            if (b2 != null) {
                return b2.send_paid_messages_stars;
            }
            TLRPC.User a2 = a2(Long.valueOf(j));
            if (a2 != null && a2.send_paid_messages_stars > 0) {
                return km3.j(S2(a2.id));
            }
        } else if (i < 0) {
            long j2 = -j;
            TLRPC.Chat N0 = N0(Long.valueOf(j2));
            if (hh2.N(N0)) {
                return 0L;
            }
            if (hh2.p0(N0) && hh2.A(this.currentAccount, N0, 24)) {
                return 0L;
            }
            TLRPC.ChatFull O0 = O0(j2);
            if (O0 != null) {
                return O0.send_paid_messages_stars;
            }
            if (N0 != null) {
                return N0.send_paid_messages_stars;
            }
        }
        return 0L;
    }

    public final boolean P2() {
        return !"disabled".equals(this.r4.Z2.f);
    }

    public final boolean P3(long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        TLRPC.InputPeer inputPeer2;
        NativeByteBuffer nativeByteBuffer;
        long A;
        TLRPC.Dialog dialog = (TLRPC.Dialog) this.W.f(j);
        if (dialog != null) {
            if (dialog.pinned == z) {
                return true;
            }
            int i = dialog.folder_id;
            ArrayList X0 = X0(i);
            dialog.pinned = z;
            if (z) {
                int i2 = 0;
                for (int i3 = 0; i3 < X0.size(); i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) X0.get(i3);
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
            m5(null);
            if (!z && !X0.isEmpty() && y50.g(1, X0) == dialog && !this.Z1.get(i)) {
                rl4.v(1, X0);
            }
            getNotificationCenter().k(j38.r, new Object[0]);
            if (!km3.B(j) && j2 != -1) {
                TLMethod_messages_toggleDialogPin tLMethod_messages_toggleDialogPin = new TLMethod_messages_toggleDialogPin();
                tLMethod_messages_toggleDialogPin.pinned = z;
                if (inputPeer == null) {
                    inputPeer2 = m1(j);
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
                            tk4.g(e, true);
                            nativeByteBuffer = nativeByteBuffer2;
                            A = getMessagesStorage().A(nativeByteBuffer);
                            getConnectionsManager().sendRequest(tLMethod_messages_toggleDialogPin, new wk7(this, A, (byte) 9));
                            et7 messagesStorage = getMessagesStorage();
                            messagesStorage.a.b(new hr7(messagesStorage, dialog.pinnedNum, j, (byte) 3));
                            return true;
                        }
                        A = getMessagesStorage().A(nativeByteBuffer);
                    } else {
                        A = j2;
                    }
                    getConnectionsManager().sendRequest(tLMethod_messages_toggleDialogPin, new wk7(this, A, (byte) 9));
                }
            }
            et7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new hr7(messagesStorage2, dialog.pinnedNum, j, (byte) 3));
            return true;
        }
        return false;
    }

    public final void P4() {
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

    public final void Q(Activity activity, TLRPC.Chat chat, e eVar, vs7 vs7Var) {
        ef efVar;
        TLMethod_channels_convertToGigagroup tLMethod_channels_convertToGigagroup = new TLMethod_channels_convertToGigagroup();
        tLMethod_channels_convertToGigagroup.channel = j1(chat);
        if (activity != null) {
            efVar = new ef(3, null, activity);
        } else {
            efVar = null;
        }
        int sendRequest = getConnectionsManager().sendRequest(tLMethod_channels_convertToGigagroup, new lq0(this, activity, efVar, vs7Var, eVar, tLMethod_channels_convertToGigagroup, (byte) 3));
        if (efVar != null) {
            efVar.setOnCancelListener(new in7(this, sendRequest, (byte) 1));
            try {
                efVar.r(400L);
            } catch (Exception unused) {
            }
        }
    }

    public final tp7 Q0(long j) {
        LongSparseArray longSparseArray = this.p5;
        tp7 tp7Var = (tp7) longSparseArray.get(j);
        if (tp7Var == null) {
            tp7 tp7Var2 = new tp7(this.currentAccount, j);
            longSparseArray.put(j, tp7Var2);
            return tp7Var2;
        }
        return tp7Var;
    }

    public final mq7 Q1(long j) {
        mv6 mv6Var = this.y1;
        mq7 mq7Var = (mq7) mv6Var.f(j);
        if (mq7Var != null && (mq7Var.d || Math.abs(SystemClock.elapsedRealtime() - mq7Var.c) <= 300000)) {
            return mq7Var;
        }
        if (j >= 0 ? !uwc.v(a2(Long.valueOf(j))) : !hh2.T(N0(Long.valueOf(-j)))) {
            return null;
        }
        ?? obj = new Object();
        obj.d = true;
        mv6Var.k(j, obj);
        TLMethod_messages_getSponsoredMessages tLMethod_messages_getSponsoredMessages = new TLMethod_messages_getSponsoredMessages();
        tLMethod_messages_getSponsoredMessages.peer = m1(j);
        getConnectionsManager().sendRequest(tLMethod_messages_getSponsoredMessages, new im7(this, j, (Object) obj, (byte) 0));
        return null;
    }

    public final boolean Q2() {
        return !"disabled".equals(this.r4.Y2.f);
    }

    public final void Q3(TLRPC.Chat chat, TLRPC.User user, int i, boolean z, boolean z2, boolean z3) {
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
        tLMethod_messages_updatePinnedMessage.peer = m1(j);
        tLMethod_messages_updatePinnedMessage.id = i;
        tLMethod_messages_updatePinnedMessage.unpin = z;
        tLMethod_messages_updatePinnedMessage.silent = !z3;
        tLMethod_messages_updatePinnedMessage.pm_oneside = z2;
        getConnectionsManager().sendRequest(tLMethod_messages_updatePinnedMessage, new ko7(this, i, chat, user, z));
    }

    public final void Q4(java.io.File r9, defpackage.g8c r10, boolean r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq7.Q4(java.io.File, g8c, boolean, long):void");
    }

    public final void R(Context context, long j, e eVar, ys7 ys7Var, ke2 ke2Var) {
        ef efVar;
        TLMethod_messages_migrateChat tLMethod_messages_migrateChat = new TLMethod_messages_migrateChat();
        tLMethod_messages_migrateChat.chat_id = j;
        if (context != null) {
            efVar = new ef(3, null, context);
        } else {
            efVar = null;
        }
        int sendRequest = getConnectionsManager().sendRequest(tLMethod_messages_migrateChat, new hn7(this, context, efVar, ys7Var, j, ke2Var, eVar, tLMethod_messages_migrateChat));
        if (efVar != null) {
            efVar.setOnCancelListener(new in7(this, sendRequest, (byte) 0));
            try {
                efVar.show();
            } catch (Exception unused) {
            }
        }
    }

    public final on6 R0(long j) {
        TLRPC.Chat N0;
        ?? obj = new Object();
        ArrayList arrayList = (ArrayList) this.x.f(j);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
                long j2 = dialog.id;
                boolean z = true;
                if (j2 < 0 && (N0 = N0(Long.valueOf(-j2))) != null && (N0.forum || (N0.monoforum && hh2.A(this.currentAccount, N0, 24)))) {
                    v1(this.currentAccount).m4.i(N0.id);
                    int i2 = obj.a;
                    int[] iArr = qjc.w;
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
                        obj.e = z3 | (!s2(dialog.id, 0L, null));
                    }
                }
            }
        }
        return obj;
    }

    public final upb R1() {
        upb upbVar = this.j0;
        if (upbVar != null) {
            return upbVar;
        }
        synchronized (D5[this.currentAccount]) {
            upb upbVar2 = this.j0;
            if (upbVar2 != null) {
                return upbVar2;
            }
            upb upbVar3 = new upb(this.currentAccount);
            this.j0 = upbVar3;
            return upbVar3;
        }
    }

    public final boolean R2(long j) {
        if (j != 0 && !km3.B(j) && j != getUserConfig().e()) {
            String str = "dialog_bar_vis3" + j;
            SharedPreferences sharedPreferences = this.c4;
            if (sharedPreferences.getInt(str, 0) == 2 && yz6.w("dialog_bar_report", j, sharedPreferences, false) && !yz6.w("dialog_bar_replied", j, sharedPreferences, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean R3() {
        if (this.r4.p3.f && !getUserConfig().p()) {
            return true;
        }
        return false;
    }

    public final void R4(String str, TLRPC.User user) {
        if (user == null) {
            return;
        }
        TLMethod_messages_startBot tLMethod_messages_startBot = new TLMethod_messages_startBot();
        tLMethod_messages_startBot.bot = t1(user);
        tLMethod_messages_startBot.peer = m1(user.id);
        tLMethod_messages_startBot.start_param = str;
        tLMethod_messages_startBot.random_id = Utilities.b.nextLong();
        getConnectionsManager().sendRequest(tLMethod_messages_startBot, new zk7(this, (byte) 18));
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
                TLRPC.User a2 = a2((Long) arrayList.get(i3));
                if (a2 != null) {
                    tLMethod_messages_createChat.users.add(t1(a2));
                }
            }
            return getConnectionsManager().sendRequest(tLMethod_messages_createChat, new zi5(this, eVar, tLMethod_messages_createChat, (byte) 19), 2);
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
            return getConnectionsManager().sendRequest(tLMethod_channels_createChannel, new zi5(this, eVar, tLMethod_channels_createChannel, (byte) 20), 2);
        }
    }

    public final void S0(kyc kycVar) {
        if (this.k5 != null && System.currentTimeMillis() - this.j5 < 3600000) {
            if (kycVar != null) {
                kycVar.a(this.k5);
                return;
            }
            return;
        }
        ArrayList arrayList = this.i5;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.i5 = arrayList;
        }
        if (kycVar != null) {
            arrayList.add(kycVar);
        }
        if (this.h5) {
            return;
        }
        this.h5 = true;
        getConnectionsManager().sendRequest(new TLMethod_account_getContentSettings(), new zk7(this, (byte) 22));
    }

    public final TL_account.RequirementToContact S2(long j) {
        if (!getUserConfig().p() && getUserConfig().e() != j) {
            TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) this.b5.f(j);
            if (requirementToContact != null) {
                return requirementToContact;
            }
            TLRPC.User a2 = a2(Long.valueOf(j));
            if (a2 == null || a2.contact_require_premium || a2.send_paid_messages_stars != 0) {
                TLRPC.UserFull b2 = b2(j);
                if (b2 != null) {
                    return uwc.q(b2);
                }
                r1(j);
                this.c5.add(Long.valueOf(j));
                cm7 cm7Var = this.d5;
                cn.r(cm7Var);
                cn.h3(cm7Var, 60L);
            }
        }
        return null;
    }

    public final boolean S3() {
        return this.r4.p3.f;
    }

    public final void S4(final TLMethod tLMethod, final ArrayList arrayList, final TLRPC.TL_messages_dialogs tL_messages_dialogs, final TLRPC.TL_messages_dialogs tL_messages_dialogs2, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final SparseArray sparseArray, final ArrayList arrayList5, final HashMap hashMap, final HashSet hashSet, final Runnable runnable) {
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
                    final et7 messagesStorage = pq7.this.getMessagesStorage();
                    pv3 pv3Var = messagesStorage.a;
                    final ArrayList arrayList9 = arrayList4;
                    final SparseArray sparseArray2 = sparseArray;
                    final ArrayList arrayList10 = arrayList5;
                    final HashMap hashMap2 = hashMap;
                    final HashSet hashSet2 = hashSet;
                    final Runnable runnable2 = runnable;
                    pv3Var.b(new Runnable() {
                        @Override
                        public final void run() {
                            et7.this.c1(tL_messages_dialogs3, tL_messages_dialogs4, arrayList7, arrayList6, arrayList9, sparseArray2, arrayList10, hashMap2, hashSet2, runnable2);
                        }
                    });
                }
            }
        });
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
            tk4.g(e, true);
            nativeByteBuffer = nativeByteBuffer2;
            return getMessagesStorage().A(nativeByteBuffer);
        }
        return getMessagesStorage().A(nativeByteBuffer);
    }

    public final TLRPC.Dialog T0(long j) {
        return (TLRPC.Dialog) this.W.f(j);
    }

    public final vd T1() {
        vd vdVar = this.p4;
        if (vdVar == null) {
            vd vdVar2 = new vd(this.currentAccount);
            this.p4 = vdVar2;
            return vdVar2;
        }
        return vdVar;
    }

    public final void T3() {
        int i = this.g4;
        if (i < 2) {
            this.g4 = i + 1;
            SharedPreferences sharedPreferences = this.d4;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putInt("transcribeButtonPressed", this.g4).apply();
            }
        }
    }

    public final void T4(long j, long j2) {
        U4(2, 0, j, j2, null);
    }

    public final void U(long j, long j2) {
        et7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.J(new wr7(messagesStorage, 0, j, j2, (byte) 5));
        TLMethod_messages_deleteParticipantReactions tLMethod_messages_deleteParticipantReactions = new TLMethod_messages_deleteParticipantReactions();
        tLMethod_messages_deleteParticipantReactions.peer = m1(j);
        tLMethod_messages_deleteParticipantReactions.participant = m1(j2);
        getConnectionsManager().sendRequestTyped(tLMethod_messages_deleteParticipantReactions, new os0((byte) 0));
    }

    public final ArrayList U0() {
        ArrayList arrayList = this.M0;
        if (arrayList != null) {
            return arrayList;
        }
        return this.L0;
    }

    public final auc U1() {
        auc aucVar = this.l0;
        if (aucVar != null) {
            return aucVar;
        }
        synchronized (D5[this.currentAccount]) {
            auc aucVar2 = this.l0;
            if (aucVar2 != null) {
                return aucVar2;
            }
            auc aucVar3 = new auc(this.currentAccount);
            this.l0 = aucVar3;
            return aucVar3;
        }
    }

    public final boolean U2(boolean z) {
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

    public final void U3(int r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq7.U3(int, long):void");
    }

    public final boolean U4(final int r17, int r18, final long r19, final long r21, java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq7.U4(int, int, long, long, java.lang.String):boolean");
    }

    public final void V(int i, long j, boolean z) {
        W(j, 1, i, 0, z, null, 0L);
    }

    public final yp7 V0(long j) {
        mv6 mv6Var = this.I4;
        yp7 yp7Var = (yp7) mv6Var.f(j);
        if (yp7Var == null) {
            yp7 yp7Var2 = new yp7(this, j);
            mv6Var.k(j, yp7Var2);
            return yp7Var2;
        }
        return yp7Var;
    }

    public final boolean V2() {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        if (tL_webBrowserSettings != null && !tL_webBrowserSettings.open_external_browser) {
            return true;
        }
        return false;
    }

    public final boolean V3(TLRPC.Message message) {
        TLRPC.TL_messageReactions tL_messageReactions;
        if (message == null || km3.n(message.peer_id) != getUserConfig().e() || (tL_messageReactions = message.reactions) == null || !tL_messageReactions.reactions_as_tags || tL_messageReactions.results == null) {
            return false;
        }
        long X1 = fi7.X1(getUserConfig().e(), message);
        boolean z = false;
        for (int i = 0; i < message.reactions.results.size(); i++) {
            if (L5(X1, pm9.d(message.reactions.results.get(i).reaction), false)) {
                z = true;
            }
        }
        return z;
    }

    public final void V4(int i, long j) {
        TLMethod_channels_setBoostsToUnblockRestrictions tLMethod_channels_setBoostsToUnblockRestrictions = new TLMethod_channels_setBoostsToUnblockRestrictions();
        tLMethod_channels_setBoostsToUnblockRestrictions.boosts = i;
        tLMethod_channels_setBoostsToUnblockRestrictions.channel = i1(j);
        getConnectionsManager().sendRequest(tLMethod_channels_setBoostsToUnblockRestrictions, new wk7(this, j, (byte) 14));
    }

    public final void W(long r33, int r35, int r36, int r37, boolean r38, org.telegram.tgnet.TLRPC.InputPeer r39, long r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq7.W(long, int, int, int, boolean, org.telegram.tgnet.TLRPC$InputPeer, long):void");
    }

    public final int W0(TLRPC.Dialog dialog) {
        if (dialog == null) {
            return 0;
        }
        int i = dialog.unread_count;
        TLRPC.Chat N0 = N0(Long.valueOf(-dialog.id));
        if (N0 != null && (N0.forum || N0.monoforum)) {
            this.m4.i(-dialog.id);
            return qjc.w[0];
        }
        return i;
    }

    public final boolean W2(String str) {
        boolean h2;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        if (tL_webBrowserSettings != null && str != null) {
            String L0 = cn.L0(str, false);
            if (L0 == null) {
                L0 = cn.L0("//".concat(str), false);
            }
            if (tL_webBrowserSettings.open_external_browser) {
                h2 = !h2(L0, tL_webBrowserSettings.inapp_exceptions);
            } else {
                h2 = h2(L0, tL_webBrowserSettings.external_exceptions);
            }
            if (!h2) {
                return true;
            }
        }
        return false;
    }

    public final void W3(LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2) {
        cn.g3(new yt6(this, longSparseIntArray, longSparseIntArray2, (byte) 27));
    }

    public final void W4(int i, long j) {
        SharedPreferences.Editor edit = this.d4.edit();
        edit.putInt("chatPendingRequests" + j, i).apply();
    }

    public final void X(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, int i, boolean z, int i2) {
        Y(arrayList, arrayList2, encryptedChat, j, z, i2, false, 0L, null, i);
    }

    public final ArrayList X0(int i) {
        ArrayList arrayList = (ArrayList) this.w.get(i);
        if (arrayList == null) {
            return new ArrayList();
        }
        return arrayList;
    }

    public final boolean X2() {
        if (!V2()) {
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
            if (tL_webBrowserSettings == null || tL_webBrowserSettings.display_close_button) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void X3(long j, TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants) {
        mv6 mv6Var = new mv6(tL_channels_channelParticipants.participants.size());
        for (int i = 0; i < tL_channels_channelParticipants.participants.size(); i++) {
            TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
            mv6Var.k(fi7.F1(channelParticipant.peer), channelParticipant);
        }
        et7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new gp6(messagesStorage, j, mv6Var, (byte) 12));
        cn.g3(new m91((Object) this, j, (Object) mv6Var, false, (byte) 5));
    }

    public final void X4(boolean z) {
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
        getConnectionsManager().sendRequest(tLMethod_account_setContentSettings, new lj2((byte) 2));
    }

    public final void Y(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, boolean z, int i, boolean z2, long j2, TLMethod tLMethod, int i2) {
        Z(arrayList, arrayList2, encryptedChat, j, z, i, z2, j2, tLMethod, i2, false, 0);
    }

    public final void Y0() {
        et7 messagesStorage = getMessagesStorage();
        messagesStorage.I();
        int i = messagesStorage.r;
        et7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.I();
        int i2 = messagesStorage2.n;
        et7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.I();
        Z0(i, i2, messagesStorage3.s, false);
    }

    public final void Y3(final TLRPC.messages_Dialogs messages_dialogs, final ArrayList arrayList, final ArrayList arrayList2, final int i, final int i2, final int i3, final int i4, final boolean z, final boolean z2, final boolean z3) {
        Utilities.d.b(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.vm7.run():void");
            }
        });
    }

    public final void Y4(long j, int i, ArrayList arrayList, int i2, Boolean bool, oc2 oc2Var, nc2 nc2Var) {
        TLMethod_messages_setChatAvailableReactions tLMethod_messages_setChatAvailableReactions = new TLMethod_messages_setChatAvailableReactions();
        tLMethod_messages_setChatAvailableReactions.peer = m1(-j);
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
        getConnectionsManager().sendRequest(tLMethod_messages_setChatAvailableReactions, new qw2(this, j, tLMethod_messages_setChatAvailableReactions, nc2Var, oc2Var, (byte) 1));
        TLRPC.ChatFull O0 = O0(j);
        if (O0 != null) {
            if (O0 instanceof TLRPC.TL_channelFull) {
                O0.flags2 |= 8192;
            } else {
                O0.flags |= 1048576;
            }
            O0.reactions_limit = i2;
            if (bool != null) {
                O0.paid_reactions_available = bool.booleanValue();
            }
            getMessagesStorage().S1(O0, false);
        }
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
                if (j6 != 0 && km3.y(j6)) {
                    TLRPC.Chat N0 = N0(Long.valueOf(-j6));
                    if (hh2.T(N0)) {
                        j5 = N0.id;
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
                        vi9 f = vi9.f(this.currentAccount);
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
                                    ui9 ui9Var = (ui9) arrayList5.get(i7);
                                    c2 = c3;
                                    if (ui9Var.h.contains(num2)) {
                                        ui9Var.h.remove(num2);
                                        if (ui9Var.a() <= 0) {
                                            arrayList5.remove(ui9Var);
                                        }
                                        j38.f(f.a).k(j38.H1, new Object[0]);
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
                                fi7 fi7Var = (fi7) this.a0.get(((Integer) arrayList.get(i8)).intValue());
                                if (fi7Var != null) {
                                    fi7Var.Z = true;
                                }
                            }
                        } else {
                            x3(arrayList, j);
                        }
                        i4 = i2;
                        getMessagesStorage().S0(j, arrayList, true, z, 0, i4);
                        j6 = j;
                        j3 = j4;
                        getMessagesStorage().W1(j6, j3, arrayList, null);
                        j38 notificationCenter = getNotificationCenter();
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
                        notificationCenter.k(j38.v, objArr);
                    }
                }
                j3 = j4;
                j38 notificationCenter2 = getNotificationCenter();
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
                notificationCenter2.k(j38.v, objArr2);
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
                        tLMethod_messages_deleteScheduledMessages2.peer = m1(j6);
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
                            tk4.g(e, z10);
                            nativeByteBuffer9 = nativeByteBuffer8;
                            z11 = z10;
                            A4 = getMessagesStorage().A(nativeByteBuffer9);
                            tLMethod_messages_deleteScheduledMessages = tLMethod_messages_deleteScheduledMessages2;
                            b2 = z11;
                            getConnectionsManager().sendRequest(tLMethod_messages_deleteScheduledMessages, new wk7(this, A4, b2));
                        }
                        A4 = getMessagesStorage().A(nativeByteBuffer9);
                        tLMethod_messages_deleteScheduledMessages = tLMethod_messages_deleteScheduledMessages2;
                        b2 = z11;
                    }
                    getConnectionsManager().sendRequest(tLMethod_messages_deleteScheduledMessages, new wk7(this, A4, b2));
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
                            tk4.g(e, z9);
                            nativeByteBuffer7 = nativeByteBuffer6;
                            A3 = getMessagesStorage().A(nativeByteBuffer7);
                            tLMethod_messages_deleteQuickReplyMessages = tLMethod_messages_deleteQuickReplyMessages2;
                            getConnectionsManager().sendRequest(tLMethod_messages_deleteQuickReplyMessages, new wk7(this, A3, (byte) 2));
                        }
                        A3 = getMessagesStorage().A(nativeByteBuffer7);
                        tLMethod_messages_deleteQuickReplyMessages = tLMethod_messages_deleteQuickReplyMessages2;
                    }
                    getConnectionsManager().sendRequest(tLMethod_messages_deleteQuickReplyMessages, new wk7(this, A3, (byte) 2));
                } else if (j3 != 0) {
                    if (tLMethod != null) {
                        tLMethod_channels_deleteMessages = (TLMethod_channels_deleteMessages) tLMethod;
                        A2 = j2;
                    } else {
                        TLMethod_channels_deleteMessages tLMethod_channels_deleteMessages2 = new TLMethod_channels_deleteMessages();
                        tLMethod_channels_deleteMessages2.id = arrayList3;
                        tLMethod_channels_deleteMessages2.channel = i1(j3);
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
                            tk4.g(e, z8);
                            nativeByteBuffer5 = nativeByteBuffer4;
                            A2 = getMessagesStorage().A(nativeByteBuffer5);
                            tLMethod_channels_deleteMessages = tLMethod_channels_deleteMessages2;
                            getConnectionsManager().sendRequest(tLMethod_channels_deleteMessages, new pl7(this, j3, A2, (byte) 0));
                        }
                        A2 = getMessagesStorage().A(nativeByteBuffer5);
                        tLMethod_channels_deleteMessages = tLMethod_channels_deleteMessages2;
                    }
                    getConnectionsManager().sendRequest(tLMethod_channels_deleteMessages, new pl7(this, j3, A2, (byte) 0));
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
                            tk4.g(e, true);
                            nativeByteBuffer3 = nativeByteBuffer2;
                            A = getMessagesStorage().A(nativeByteBuffer3);
                            tLMethod_messages_deleteMessages = tLMethod_messages_deleteMessages2;
                            getConnectionsManager().sendRequest(tLMethod_messages_deleteMessages, new wk7(this, A, b));
                        }
                        A = getMessagesStorage().A(nativeByteBuffer3);
                        tLMethod_messages_deleteMessages = tLMethod_messages_deleteMessages2;
                    }
                    getConnectionsManager().sendRequest(tLMethod_messages_deleteMessages, new wk7(this, A, b));
                }
            }
        }
    }

    public final void Z0(int i, int i2, int i3, boolean z) {
        if (!k4b.n(this.currentAccount).a) {
            p4(yxa.e, yxa.f);
            et7 messagesStorage = getMessagesStorage();
            messagesStorage.I();
            if (messagesStorage.r == 0) {
                g3();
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
                if (g41.a) {
                    StringBuilder p = ax2.p("start getDifference with date = ", i2, " pts = ", i, " qts = ");
                    p.append(i3);
                    tk4.b(p.toString());
                    tk4.b("getDifference: isUpdating = true");
                }
                getConnectionsManager().setIsUpdating(true);
                getConnectionsManager().sendRequest(tLMethod_updates_getDifference, new i17(this, i2, i3, (byte) 1));
            }
        }
    }

    public final long Z1(int i) {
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

    public final void Z2(org.telegram.tgnet.TLRPC.TL_help_appConfig r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq7.Z2(org.telegram.tgnet.TLRPC$TL_help_appConfig):void");
    }

    public final void Z3(final org.telegram.tgnet.TLRPC.messages_Messages r50, final int r51, long r52, final long r54, final int r56, final int r57, final int r58, final boolean r59, final int r60, final int r61, final int r62, final int r63, final int r64, final int r65, final boolean r66, final int r67, long r68, final int r70, final boolean r71, final int r72, final boolean r73, final boolean r74, final defpackage.qdc r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq7.Z3(org.telegram.tgnet.TLRPC$messages_Messages, int, long, long, int, int, int, boolean, int, int, int, int, int, int, boolean, int, long, int, boolean, int, boolean, boolean, qdc):void");
    }

    public final void Z4(long j, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar) {
        if (tL_chatBannedRights == null) {
            return;
        }
        TLMethod_messages_editChatDefaultBannedRights tLMethod_messages_editChatDefaultBannedRights = new TLMethod_messages_editChatDefaultBannedRights();
        tLMethod_messages_editChatDefaultBannedRights.peer = m1(-j);
        tLMethod_messages_editChatDefaultBannedRights.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequestTypedAndProcessUpdates(tLMethod_messages_editChatDefaultBannedRights, new oc((byte) 0), new po7(this, j, eVar, tLMethod_messages_editChatDefaultBannedRights, z));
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
            m5(null);
        }
        getNotificationCenter().k(j38.r, Boolean.TRUE);
    }

    public final void a0(long j, long j2, ArrayList arrayList) {
        getMessagesStorage().a.b(new kl7(this, arrayList, j2, j));
    }

    public final TLRPC.TL_availableEffect a1(long j) {
        F0();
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

    public final TLRPC.User a2(Long l) {
        if (l.longValue() == 0) {
            return hwc.h(this.currentAccount).f();
        }
        return (TLRPC.User) this.d.get(l);
    }

    public final void a4(int i, int i2, long j) {
        if (g41.a) {
            j19.r(j, ax2.p("processNewChannelDifferenceParams pts = ", i, " pts_count = ", i2, " channeldId = "));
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
            if (g41.a) {
                tk4.b("APPLY CHANNEL PTS");
            }
            longSparseIntArray.put(j, i);
            et7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new hr7(messagesStorage, i, j, (byte) 5));
        } else if (i3 != i) {
            LongSparseLongArray longSparseLongArray = this.T0;
            long j2 = longSparseLongArray.get(j);
            if (!((Boolean) this.V0.g(j, Boolean.FALSE)).booleanValue() && j2 != 0 && Math.abs(System.currentTimeMillis() - j2) > 1500) {
                J0(j);
                return;
            }
            if (g41.a) {
                tk4.b("ADD CHANNEL UPDATE TO QUEUE pts = " + i + " pts_count = " + i2);
            }
            if (j2 == 0) {
                longSparseLongArray.put(j, System.currentTimeMillis());
            }
            TLRPC.Updates updates = new TLRPC.Updates();
            updates.pts = i;
            updates.pts_count = i2;
            updates.chat_id = j;
            mv6 mv6Var = this.S0;
            ArrayList arrayList = (ArrayList) mv6Var.f(j);
            if (arrayList == null) {
                arrayList = yz6.q(mv6Var, j);
            }
            arrayList.add(updates);
        }
    }

    public final void a5(int i, long j) {
        TLRPC.UserFull userFull;
        TLMethod_messages_setHistoryTTL tLMethod_messages_setHistoryTTL = new TLMethod_messages_setHistoryTTL();
        tLMethod_messages_setHistoryTTL.peer = m1(j);
        tLMethod_messages_setHistoryTTL.period = i;
        getConnectionsManager().sendRequest(tLMethod_messages_setHistoryTTL, new zk7(this, (byte) 4));
        TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().W.f(j);
        if (dialog != null) {
            dialog.ttl_period = i;
        }
        et7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new hr7(messagesStorage, i, j, (byte) 1));
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TLRPC.ChatFull chatFull = null;
        if (i2 > 0) {
            userFull = b2(j);
            if (userFull != null) {
                userFull.ttl_period = i;
                userFull.flags |= 16384;
            }
        } else {
            TLRPC.ChatFull O0 = O0(-j);
            if (O0 != null) {
                O0.ttl_period = i;
                boolean z = O0 instanceof TLRPC.TL_channelFull;
                int i3 = O0.flags;
                if (z) {
                    O0.flags = i3 | 16777216;
                } else {
                    O0.flags = i3 | 16384;
                }
            }
            chatFull = O0;
            userFull = null;
        }
        if (chatFull != null) {
            j38 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(j38.V, chatFull, 0, bool, bool);
        } else if (userFull != null) {
            getNotificationCenter().k(j38.G0, Long.valueOf(j), userFull);
        }
    }

    public final int b(int i, int i2, long j) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Long.valueOf(j));
        return c(arrayList, i, i2, null, 0L);
    }

    public final void b0(long j, long j2, int i, int i2, boolean z, hq1 hq1Var) {
        TLMethod_messages_deleteHistory tLMethod_messages_deleteHistory = new TLMethod_messages_deleteHistory();
        tLMethod_messages_deleteHistory.peer = m1(j);
        tLMethod_messages_deleteHistory.flags = 12;
        tLMethod_messages_deleteHistory.min_date = i;
        tLMethod_messages_deleteHistory.max_date = i2;
        tLMethod_messages_deleteHistory.revoke = z;
        getConnectionsManager().sendRequest(tLMethod_messages_deleteHistory, new to7(this, j, i, i2, j2, z, hq1Var));
    }

    public final TLRPC.EncryptedChat b1(Integer num) {
        return (TLRPC.EncryptedChat) this.c.get(num);
    }

    public final TLRPC.UserFull b2(long j) {
        return (TLRPC.UserFull) this.g1.f(j);
    }

    public final void b3(int r64, java.util.ArrayList r65, java.util.ArrayList r66, java.util.ArrayList r67, java.util.ArrayList r68, defpackage.mv6 r69, int r70, org.telegram.messenger.support.LongSparseIntArray r71, defpackage.mv6 r72, defpackage.mv6 r73, java.util.ArrayList r74, defpackage.mv6 r75, defpackage.mv6 r76, defpackage.pb4 r77, defpackage.mv6 r78, boolean r79, java.util.ArrayList r80, java.util.ArrayList r81, defpackage.mv6 r82, defpackage.mv6 r83, defpackage.mv6 r84, java.util.ArrayList r85) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq7.b3(int, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, mv6, int, org.telegram.messenger.support.LongSparseIntArray, mv6, mv6, java.util.ArrayList, mv6, mv6, pb4, mv6, boolean, java.util.ArrayList, java.util.ArrayList, mv6, mv6, mv6, java.util.ArrayList):void");
    }

    public final void b4(int i, int i2, int i3) {
        if (g41.a) {
            y50.q(i3, ax2.p("processNewDifferenceParams seq = -1 pts = ", i, " date = ", i2, " pts_count = "));
        }
        if (i != -1) {
            et7 messagesStorage = getMessagesStorage();
            messagesStorage.I();
            if (messagesStorage.r + i3 == i) {
                if (g41.a) {
                    tk4.b("APPLY PTS");
                }
                getMessagesStorage().N1(i);
                et7 messagesStorage2 = getMessagesStorage();
                et7 messagesStorage3 = getMessagesStorage();
                messagesStorage3.I();
                int i4 = messagesStorage3.w;
                et7 messagesStorage4 = getMessagesStorage();
                messagesStorage4.I();
                int i5 = messagesStorage4.r;
                et7 messagesStorage5 = getMessagesStorage();
                messagesStorage5.I();
                int i6 = messagesStorage5.n;
                et7 messagesStorage6 = getMessagesStorage();
                messagesStorage6.I();
                messagesStorage2.E1(i4, i5, i6, messagesStorage6.s);
                return;
            }
            et7 messagesStorage7 = getMessagesStorage();
            messagesStorage7.I();
            if (messagesStorage7.r != i) {
                if (!this.d2 && this.e1 != 0 && Math.abs(System.currentTimeMillis() - this.e1) > 1500) {
                    Y0();
                    return;
                }
                if (g41.a) {
                    tk4.b("ADD UPDATE TO QUEUE pts = " + i + " pts_count = " + i3);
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

    public final void b5(vp7 vp7Var, boolean z) {
        if (vp7Var != null) {
            Integer valueOf = Integer.valueOf(vp7Var.a);
            HashSet hashSet = this.u4;
            if (z != hashSet.contains(valueOf)) {
                int i = vp7Var.a;
                if (z) {
                    hashSet.add(Integer.valueOf(i));
                } else {
                    hashSet.remove(Integer.valueOf(i));
                }
                P4();
                m5(null);
                getNotificationCenter().k(j38.Q2, Integer.valueOf(vp7Var.a));
            }
        }
    }

    public final int c(java.util.ArrayList r23, int r24, int r25, java.util.ArrayList r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq7.c(java.util.ArrayList, int, int, java.util.ArrayList, long):int");
    }

    public final void c0(final long j, TLRPC.InputPeer inputPeer, boolean z, final ji1 ji1Var) {
        final boolean z2;
        TLMethod_messages_deleteChatUser tLMethod_messages_deleteChatUser;
        TLRPC.Chat N0 = N0(Long.valueOf(j));
        if ((inputPeer instanceof TLRPC.TL_inputPeerUser) && uwc.D(getMessagesController().a2(Long.valueOf(inputPeer.user_id)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        final boolean T = hh2.T(N0);
        if (T) {
            if (z2) {
                boolean z3 = N0.creator;
                TLMethod_channels_leaveChannel tLMethod_channels_leaveChannel = new TLMethod_channels_leaveChannel();
                tLMethod_channels_leaveChannel.channel = j1(N0);
                tLMethod_messages_deleteChatUser = tLMethod_channels_leaveChannel;
            } else {
                TLMethod_channels_editBanned tLMethod_channels_editBanned = new TLMethod_channels_editBanned();
                tLMethod_channels_editBanned.channel = j1(N0);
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
            tLMethod_messages_deleteChatUser2.user_id = s1(inputPeer);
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
                    pq7 pq7Var = pq7.this;
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                    if (T && !z2) {
                        cn.h3(new nl7(pq7Var, j, (byte) 22), 1000L);
                    }
                    ji1 ji1Var2 = ji1Var;
                    if (ji1Var2 != null) {
                        cn.g3(ji1Var2);
                    }
                }
            }
        }, 64);
    }

    public final TLRPC.EncryptedChat c1(int i, boolean z) {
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
        et7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.a.b(new qn7(messagesStorage, i, arrayList, countDownLatch, (byte) 26));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        if (arrayList.size() == 2) {
            TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) arrayList.get(0);
            k4(encryptedChat2, false);
            n4((TLRPC.User) arrayList.get(1), true, false);
            return encryptedChat2;
        }
        return encryptedChat;
    }

    public final int c3(final long j, final long j2, final boolean z, boolean z2, final dyc dycVar) {
        TLMethod_communities_togglePeerLink tLMethod_communities_togglePeerLink = new TLMethod_communities_togglePeerLink();
        tLMethod_communities_togglePeerLink.community = i1(j2);
        tLMethod_communities_togglePeerLink.peer = m1(j);
        tLMethod_communities_togglePeerLink.deleted = z;
        tLMethod_communities_togglePeerLink.visible = !z2;
        tLMethod_communities_togglePeerLink.hidden = z2;
        return getConnectionsManager().sendRequestTyped(tLMethod_communities_togglePeerLink, new oc((byte) 0), new dyc() {
            @Override
            public final void a(Object obj, Object obj2) {
                TLRPC.Chat N0;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                pq7 pq7Var = pq7.this;
                long j3 = j;
                dyc dycVar2 = dycVar;
                if (tL_error != null && TextUtils.equals("CHANNEL_ALREADY_LINKED", tL_error.text) && (N0 = pq7Var.N0(Long.valueOf(-j3))) != null) {
                    pq7Var.c3(j3, N0.linked_community_id, true, false, dycVar2);
                    return;
                }
                boolean z3 = bool instanceof TLRPC.TL_boolTrue;
                long j4 = j2;
                if (z3) {
                    long j5 = 0;
                    int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                    boolean z4 = z;
                    if (i > 0) {
                        TLRPC.User a2 = pq7Var.a2(Long.valueOf(j3));
                        if (a2 != null) {
                            if (!z4) {
                                j5 = j4;
                            }
                            a2.linked_community_id = j5;
                            a2.flags2 = the.b(a2.flags2, 2097152, !z4);
                        }
                    } else {
                        TLRPC.Chat N02 = pq7Var.N0(Long.valueOf(-j3));
                        if (N02 != null) {
                            if (!z4) {
                                j5 = j4;
                            }
                            N02.linked_community_id = j5;
                            N02.flags2 = the.b(N02.flags2, 1048576, !z4);
                        }
                    }
                }
                pq7Var.i3(0, j4, true);
                dycVar2.a(bool, tL_error);
            }
        });
    }

    public final boolean c4(java.util.ArrayList r98, final java.util.ArrayList r99, final java.util.ArrayList r100, boolean r101, final int r102) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq7.c4(java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, boolean, int):boolean");
    }

    public final void c5(long j, long j2) {
        this.d4.edit().putLong(yz6.l(j, "forumlasttopic"), j2).apply();
    }

    public final void d(int i, TLRPC.Dialog dialog) {
        int i2;
        if (G2(dialog.id)) {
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

    public final void d0(long j, TLRPC.User user) {
        e0(j, user, null, false, false);
    }

    public final String d1(long j) {
        if (j > 0) {
            TLRPC.User a2 = a2(Long.valueOf(j));
            if (a2 != null) {
                return j03.m(0, a2.first_name, a2.last_name);
            }
            return null;
        }
        TLRPC.Chat N0 = N0(Long.valueOf(-j));
        if (N0 != null) {
            return N0.title;
        }
        return null;
    }

    public final twc d2() {
        twc twcVar = this.Q2;
        if (twcVar == null) {
            twc twcVar2 = new twc(this.currentAccount);
            this.Q2 = twcVar2;
            return twcVar2;
        }
        return twcVar;
    }

    public final void d3(boolean z) {
        cn.r(this.F4);
        mp7 mp7Var = this.R2;
        if (z) {
            mp7Var.d(this.currentAccount, 0);
        }
        mp7Var.c(this.currentAccount, 0, new fp7(this, (byte) 1));
    }

    public final void d4(org.telegram.tgnet.TLRPC.Updates r37, boolean r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq7.d4(org.telegram.tgnet.TLRPC$Updates, boolean):void");
    }

    public final void d5(long j, boolean z, boolean z2) {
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
                        ((fi7) sparseArray.valueAt(i)).v0 = false;
                    }
                }
            }
        }
        Utilities.d.b(new ep1(this, z, z2, j, (byte) 3));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fi7 fi7Var;
        k8c k8cVar;
        TLRPC.InputFile inputFile;
        j8c j8cVar;
        TLRPC.InputFile inputFile2;
        TLRPC.TL_theme tL_theme;
        TLRPC.TL_inputThemeSettings tL_inputThemeSettings;
        pq7 pq7Var = this;
        int i3 = j38.W1;
        HashMap hashMap = pq7Var.N2;
        TLRPC.BaseTheme baseTheme = null;
        if (i == i3) {
            String str = (String) objArr[0];
            TLRPC.InputFile inputFile3 = (TLRPC.InputFile) objArr[1];
            String str2 = pq7Var.L2;
            if (str2 != null && str2.equals(str)) {
                TLMethod_photos_uploadProfilePhoto tLMethod_photos_uploadProfilePhoto = new TLMethod_photos_uploadProfilePhoto();
                tLMethod_photos_uploadProfilePhoto.file = inputFile3;
                tLMethod_photos_uploadProfilePhoto.flags |= 1;
                pq7Var.getConnectionsManager().sendRequest(tLMethod_photos_uploadProfilePhoto, new zk7(pq7Var, (byte) 2));
            } else {
                String str3 = pq7Var.O2;
                if (str3 != null && str3.equals(str)) {
                    TLMethod_account_uploadWallPaper tLMethod_account_uploadWallPaper = new TLMethod_account_uploadWallPaper();
                    tLMethod_account_uploadWallPaper.file = inputFile3;
                    tLMethod_account_uploadWallPaper.mime_type = "image/jpeg";
                    g8c g8cVar = pq7Var.P2;
                    String str4 = pq7Var.O2;
                    TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                    tL_wallPaperSettings.blur = g8cVar.i;
                    tL_wallPaperSettings.motion = g8cVar.j;
                    tLMethod_account_uploadWallPaper.settings = tL_wallPaperSettings;
                    g8c g8cVar2 = pq7Var.P2;
                    g8cVar2.r = 1.0f;
                    g8cVar2.s = new ArrayList();
                    pq7Var.P2.s.add(Integer.valueOf(pq7Var.getConnectionsManager().sendRequest(tLMethod_account_uploadWallPaper, new ww0((Object) pq7Var, (Object) g8cVar, (Object) tL_wallPaperSettings, str4, (byte) 10))));
                } else {
                    Object obj = hashMap.get(str);
                    if (obj instanceof k8c) {
                        k8cVar = (k8c) obj;
                        if (str.equals(k8cVar.L)) {
                            k8cVar.N = inputFile3;
                            k8cVar.L = null;
                        } else if (str.equals(k8cVar.M)) {
                            k8cVar.O = inputFile3;
                            k8cVar.M = null;
                        }
                        inputFile = k8cVar.N;
                        inputFile2 = k8cVar.O;
                        j8cVar = null;
                    } else if (obj instanceof j8c) {
                        j8c j8cVar2 = (j8c) obj;
                        if (str.equals(j8cVar2.u)) {
                            j8cVar2.w = inputFile3;
                            j8cVar2.u = null;
                        } else if (str.equals(j8cVar2.v)) {
                            j8cVar2.x = inputFile3;
                            j8cVar2.v = null;
                        }
                        k8c k8cVar2 = j8cVar2.b;
                        TLRPC.InputFile inputFile4 = j8cVar2.w;
                        inputFile2 = j8cVar2.x;
                        j8cVar = j8cVar2;
                        k8cVar = k8cVar2;
                        inputFile = inputFile4;
                    } else {
                        k8cVar = null;
                        inputFile = null;
                        j8cVar = null;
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
                        if (j8cVar != null) {
                            j8cVar.x = null;
                            j8cVar.w = null;
                            tL_theme = j8cVar.r;
                            TLRPC.TL_inputThemeSettings tL_inputThemeSettings2 = new TLRPC.TL_inputThemeSettings();
                            String str5 = k8cVar.a;
                            int i4 = l8c.a;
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
                            tL_inputThemeSettings2.accent_color = j8cVar.c;
                            int i5 = j8cVar.d;
                            if (i5 != 0) {
                                tL_inputThemeSettings2.flags |= 8;
                                tL_inputThemeSettings2.outbox_accent_color = i5;
                            }
                            int i6 = j8cVar.e;
                            if (i6 != 0) {
                                tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i6));
                                tL_inputThemeSettings2.flags |= 1;
                                int i7 = j8cVar.f;
                                if (i7 != 0) {
                                    tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i7));
                                    int i8 = j8cVar.g;
                                    if (i8 != 0) {
                                        tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i8));
                                        int i9 = j8cVar.h;
                                        if (i9 != 0) {
                                            tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i9));
                                        }
                                    }
                                }
                                tL_inputThemeSettings2.message_colors_animated = j8cVar.i;
                            }
                            tL_inputThemeSettings2.flags |= 2;
                            tL_inputThemeSettings2.wallpaper_settings = new TLRPC.TL_wallPaperSettings();
                            if (!TextUtils.isEmpty(j8cVar.o)) {
                                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                                tL_inputWallPaperSlug.slug = j8cVar.o;
                                tL_inputThemeSettings2.wallpaper = tL_inputWallPaperSlug;
                                TLRPC.WallPaperSettings wallPaperSettings = tL_inputThemeSettings2.wallpaper_settings;
                                wallPaperSettings.intensity = (int) (j8cVar.p * 100.0f);
                                wallPaperSettings.flags |= 8;
                            } else {
                                TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile = new TLRPC.TL_inputWallPaperNoFile();
                                tL_inputWallPaperNoFile.id = 0L;
                                tL_inputThemeSettings2.wallpaper = tL_inputWallPaperNoFile;
                            }
                            TLRPC.WallPaperSettings wallPaperSettings2 = tL_inputThemeSettings2.wallpaper_settings;
                            wallPaperSettings2.motion = j8cVar.q;
                            long j = j8cVar.j;
                            if (j != 0) {
                                wallPaperSettings2.background_color = (int) j;
                                wallPaperSettings2.flags |= 1;
                            }
                            long j2 = j8cVar.k;
                            if (j2 != 0) {
                                wallPaperSettings2.second_background_color = (int) j2;
                                wallPaperSettings2.flags |= 16;
                                wallPaperSettings2.rotation = cn.u1(j8cVar.n, true);
                            }
                            long j3 = j8cVar.l;
                            if (j3 != 0) {
                                TLRPC.WallPaperSettings wallPaperSettings3 = tL_inputThemeSettings2.wallpaper_settings;
                                wallPaperSettings3.third_background_color = (int) j3;
                                wallPaperSettings3.flags |= 32;
                            }
                            long j4 = j8cVar.m;
                            if (j4 != 0) {
                                TLRPC.WallPaperSettings wallPaperSettings4 = tL_inputThemeSettings2.wallpaper_settings;
                                wallPaperSettings4.fourth_background_color = (int) j4;
                                wallPaperSettings4.flags |= 64;
                            }
                            tL_inputThemeSettings = tL_inputThemeSettings2;
                        } else {
                            k8cVar.O = null;
                            k8cVar.N = null;
                            tL_theme = k8cVar.J;
                            tL_inputThemeSettings = null;
                        }
                        k8c k8cVar3 = k8cVar;
                        pq7Var = this;
                        getConnectionsManager().sendRequest(tLMethod_account_uploadTheme, new hq0(pq7Var, (Object) tL_theme, (Object) k8cVar3, (Object) tL_inputThemeSettings, (Object) j8cVar, (byte) 9));
                    }
                }
                pq7Var = this;
            }
        } else if (i == j38.X1) {
            String str6 = (String) objArr[0];
            String str7 = pq7Var.L2;
            if (str7 != null && str7.equals(str6)) {
                pq7Var.L2 = null;
            } else {
                String str8 = pq7Var.O2;
                if (str8 != null && str8.equals(str6)) {
                    pq7Var.O2 = null;
                    pq7Var.P2 = null;
                } else {
                    Object remove = hashMap.remove(str6);
                    boolean z = remove instanceof k8c;
                    int i10 = j38.O2;
                    if (z) {
                        k8c k8cVar4 = (k8c) remove;
                        k8cVar4.O = null;
                        k8cVar4.N = null;
                        pq7Var.getNotificationCenter().k(i10, k8cVar4, 0);
                    } else if (remove instanceof j8c) {
                        j8c j8cVar3 = (j8c) remove;
                        j8cVar3.u = null;
                        pq7Var.getNotificationCenter().k(i10, j8cVar3.b, j8cVar3);
                    }
                }
            }
        }
        if (i == j38.Y1) {
            String str9 = (String) objArr[0];
            String str10 = pq7Var.O2;
            if (str10 != null && str10.equals(str9)) {
                pq7Var.P2.r = ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue());
                return;
            }
            return;
        }
        int i11 = j38.J;
        SparseArray sparseArray = pq7Var.a0;
        if (i == i11) {
            if (!((Boolean) objArr[6]).booleanValue()) {
                Integer num = (Integer) objArr[0];
                Integer num2 = (Integer) objArr[1];
                Long l = (Long) objArr[3];
                ArrayList arrayList = (ArrayList) pq7Var.X.f(l.longValue());
                for (int i12 = 0; arrayList != null && i12 < arrayList.size(); i12++) {
                    fi7 fi7Var2 = (fi7) arrayList.get(i12);
                    if (fi7Var2 != null && (fi7Var2.i1() == num.intValue() || fi7Var2.k.local_id == num.intValue())) {
                        fi7Var2.k.id = num2.intValue();
                        fi7Var2.k.send_state = 0;
                    }
                    fi7 fi7Var3 = (fi7) sparseArray.get(num.intValue());
                    if (fi7Var3 != null) {
                        sparseArray.remove(num.intValue());
                        sparseArray.put(num2.intValue(), fi7Var3);
                    }
                }
                TLRPC.Dialog dialog = (TLRPC.Dialog) pq7Var.W.f(l.longValue());
                if (dialog != null && dialog.top_message == num.intValue()) {
                    dialog.top_message = num2.intValue();
                    pq7Var.getNotificationCenter().k(j38.r, new Object[0]);
                }
                if (km3.y(l.longValue())) {
                    TLRPC.ChatFull chatFull = (TLRPC.ChatFull) pq7Var.h1.f(-l.longValue());
                    TLRPC.Chat N0 = pq7Var.N0(Long.valueOf(-l.longValue()));
                    if (N0 != null && !hh2.N(N0) && !fi7.r3(num2.intValue()) && chatFull != null && chatFull.slowmode_seconds != 0) {
                        chatFull.slowmode_next_send_date = pq7Var.getConnectionsManager().getCurrentTime() + chatFull.slowmode_seconds;
                        chatFull.flags |= 262144;
                        pq7Var.getMessagesStorage().S1(chatFull, false);
                    }
                }
            }
        } else if (i == j38.n0) {
            TLRPC.Message message = (TLRPC.Message) objArr[0];
            if (message.peer_id.channel_id == 0 && (fi7Var = (fi7) sparseArray.get(message.id)) != null) {
                fi7Var.k.media = fi7.r1(message);
                if (fi7.r1(message).ttl_seconds != 0) {
                    if ((fi7.r1(message).photo instanceof TLRPC.TL_photoEmpty) || (fi7.r1(message).document instanceof TLRPC.TL_documentEmpty)) {
                        fi7Var.Z5();
                        pq7Var.getNotificationCenter().k(j38.h0, new Object[0]);
                    }
                }
            }
        } else if (i == j38.o5) {
            pq7Var.d3(false);
            pq7Var.getContactsController().J(true);
            if ((pq7Var.W3 && !pq7Var.getUserConfig().p()) || pq7Var.getUserConfig().p()) {
                pq7Var.getNotificationCenter().k(j38.s3, new Object[0]);
            }
        }
    }

    public final void e(fi7 fi7Var, TLRPC.SuggestedPost suggestedPost) {
        fi7 fi7Var2 = fi7Var;
        if (fi7Var2 != null && fi7Var2.k != null) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(fi7Var2);
            eqa sendMessagesHelper = getSendMessagesHelper();
            long E0 = fi7.E0(fi7Var2.k);
            boolean z = !fi7.x3(fi7Var2.k);
            TLRPC.Message message = fi7Var2.k;
            if (message.suggested_post == null) {
                fi7Var2 = null;
            }
            sendMessagesHelper.p0(arrayList, E0, z, false, true, 0, 0, fi7Var2, -1, 0L, km3.n(message.saved_peer_id), uk7.b(suggestedPost));
        }
    }

    public final void e0(long j, TLRPC.User user, TLRPC.Chat chat, boolean z, boolean z2) {
        TLRPC.InputPeer q1;
        TLMethod_messages_deleteChatUser tLMethod_messages_deleteChatUser;
        TLMethod_messages_deleteChatUser tLMethod_messages_deleteChatUser2;
        if (user == null) {
            if (chat == null) {
                return;
            }
            q1 = o1(chat);
        } else {
            q1 = q1(user);
        }
        TLRPC.Chat N0 = N0(Long.valueOf(j));
        boolean T = hh2.T(N0);
        if (T) {
            if (uwc.D(user)) {
                if (N0.creator && z) {
                    TLMethod_channels_deleteChannel tLMethod_channels_deleteChannel = new TLMethod_channels_deleteChannel();
                    tLMethod_channels_deleteChannel.channel = j1(N0);
                    tLMethod_messages_deleteChatUser = tLMethod_channels_deleteChannel;
                } else {
                    TLMethod_channels_leaveChannel tLMethod_channels_leaveChannel = new TLMethod_channels_leaveChannel();
                    tLMethod_channels_leaveChannel.channel = j1(N0);
                    tLMethod_messages_deleteChatUser = tLMethod_channels_leaveChannel;
                }
            } else {
                if (hh2.Y(N0)) {
                    TLMethod_communities_toggleParticipantBanned tLMethod_communities_toggleParticipantBanned = new TLMethod_communities_toggleParticipantBanned();
                    tLMethod_communities_toggleParticipantBanned.participant = q1;
                    tLMethod_communities_toggleParticipantBanned.community = j1(N0);
                    tLMethod_messages_deleteChatUser2 = tLMethod_communities_toggleParticipantBanned;
                } else {
                    TLMethod_channels_editBanned tLMethod_channels_editBanned = new TLMethod_channels_editBanned();
                    tLMethod_channels_editBanned.channel = j1(N0);
                    tLMethod_channels_editBanned.participant = q1;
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
            getConnectionsManager().sendRequest(tLMethod_messages_deleteChat, new lj2((byte) 0));
            return;
        } else {
            TLMethod_messages_deleteChatUser tLMethod_messages_deleteChatUser3 = new TLMethod_messages_deleteChatUser();
            tLMethod_messages_deleteChatUser3.chat_id = j;
            tLMethod_messages_deleteChatUser3.user_id = t1(user);
            tLMethod_messages_deleteChatUser3.revoke_history = true;
            tLMethod_messages_deleteChatUser = tLMethod_messages_deleteChatUser3;
        }
        if (uwc.D(user)) {
            V(0, -j, z2);
        }
        getConnectionsManager().sendRequest(tLMethod_messages_deleteChatUser, new wl7(this, T, user, j), 64);
    }

    public final TLObject e2(long j) {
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

    public final void e3(long j, boolean z) {
        LongSparseIntArray longSparseIntArray = this.w1;
        if ((SystemClock.elapsedRealtime() / 1000) - longSparseIntArray.get(j) < 60) {
            return;
        }
        longSparseIntArray.put(j, (int) (SystemClock.elapsedRealtime() / 1000));
        if (z) {
            et7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new hs7(messagesStorage, j, (byte) 6));
            return;
        }
        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
        tLMethod_channels_getParticipants.channel = i1(j);
        tLMethod_channels_getParticipants.limit = 100;
        tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        getConnectionsManager().sendRequest(tLMethod_channels_getParticipants, new wk7(this, j, (byte) 0));
    }

    public final void e4(int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq7.e4(int, int):void");
    }

    public final void e5(long j, boolean z, boolean z2) {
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

    public final void f(TLRPC.Chat chat) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            cn.g3(new gn7(this, chat, (byte) 5));
        } else {
            g(chat);
        }
    }

    public final void f0(long j, int i, long j2) {
        et7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.J(new wr7(messagesStorage, i, j, j2, (byte) 5));
        TLMethod_messages_deleteParticipantReaction tLMethod_messages_deleteParticipantReaction = new TLMethod_messages_deleteParticipantReaction();
        tLMethod_messages_deleteParticipantReaction.peer = m1(j);
        tLMethod_messages_deleteParticipantReaction.participant = m1(j2);
        tLMethod_messages_deleteParticipantReaction.msg_id = i;
        getConnectionsManager().sendRequestTyped(tLMethod_messages_deleteParticipantReaction, new oc((byte) 0), new yl7(this, (byte) 6));
    }

    public final TLObject f2(String str) {
        if (str != null && str.length() != 0) {
            return (TLObject) this.e.get(str.toLowerCase());
        }
        return null;
    }

    public final void f3(Long l, f64 f64Var, int i) {
        HashSet hashSet = this.s1;
        if (f64Var == null && (hashSet.contains(l) || this.t1.contains(l))) {
            return;
        }
        hashSet.add(l);
        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
        l.getClass();
        tLMethod_channels_getParticipants.channel = j1(N0(l));
        tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        tLMethod_channels_getParticipants.offset = 0;
        tLMethod_channels_getParticipants.limit = i;
        getConnectionsManager().sendRequest(tLMethod_channels_getParticipants, new zi5(this, l, f64Var, (byte) 22));
    }

    public final void f4(TLRPC.Chat chat, boolean z) {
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
                C5(-chat.id, chat.emoji_status);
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
                            LruCache lruCache = d2().b;
                            String str = chat2.username;
                            if (str != null && !TextUtils.equals(str, chat.username)) {
                                lruCache.remove(chat2.username);
                                String str2 = chat.username;
                                if (str2 != null) {
                                    lruCache.put(str2, new swc(-chat.id));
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
                                getNotificationCenter().k(j38.A5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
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
                                cn.g3(new gn7(this, chat, (byte) 2));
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
                    cn.g3(new gn7(this, chat, (byte) 3));
                }
                if (chat2 != null && chat2.collapsed_in_dialogs != chat.collapsed_in_dialogs) {
                    cn.g3(new gn7(this, chat, (byte) 4));
                }
                if (chat instanceof TLRPC.TL_community) {
                    long j2 = chat.id;
                    if (O0(j2) == null) {
                        getMessagesStorage().H0(j2, false, null, false, false, 0);
                        i3(0, j2, false);
                    }
                }
            }
        }
    }

    public final void f5(long j, TLRPC.User user, TLRPC.Chat chat, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar, h31 h31Var) {
        if ((user == null && chat == null) || tL_chatBannedRights == null) {
            return;
        }
        TLMethod_channels_editBanned tLMethod_channels_editBanned = new TLMethod_channels_editBanned();
        tLMethod_channels_editBanned.channel = i1(j);
        if (user != null) {
            tLMethod_channels_editBanned.participant = q1(user);
        } else {
            tLMethod_channels_editBanned.participant = o1(chat);
        }
        tLMethod_channels_editBanned.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequest(tLMethod_channels_editBanned, new yi5(this, j, h31Var, eVar, tLMethod_channels_editBanned, z));
    }

    public final void g(TLRPC.Chat chat) {
        Long valueOf = Long.valueOf(chat.id);
        HashMap hashMap = this.h;
        TLRPC.Chat chat2 = (TLRPC.Chat) hashMap.get(valueOf);
        boolean z = chat.call_active;
        int i = j38.B2;
        if (z && chat.call_not_empty && chat.migrated_to == null && !hh2.r0(chat)) {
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

    public final void g0(long j, int i, TLRPC.InputPeer inputPeer) {
        long m = km3.m(inputPeer);
        int[] iArr = {i};
        sg2 sg2Var = new sg2(this, m, j, inputPeer, i, iArr);
        if (iArr[0] <= 0 && m == 0) {
            et7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new gp6(messagesStorage, j, new uw1(iArr, sg2Var, (byte) 1), (byte) 19));
            return;
        }
        sg2Var.run();
    }

    public final void g3() {
        if (k4b.n(this.currentAccount).a || this.f2) {
            return;
        }
        this.f2 = true;
        getConnectionsManager().sendRequest(new TLMethod_updates_getState(), new zk7(this, (byte) 21));
    }

    public final void g4(TLRPC.ChatFull chatFull) {
        this.h1.k(chatFull.id, chatFull);
        this.o4.N(-chatFull.id);
    }

    public final void g5(boolean z) {
        if (this.V3 != z) {
            SharedPreferences.Editor edit = this.d4.edit();
            this.V3 = z;
            edit.putBoolean("savedViewAsChats", z).apply();
        }
    }

    public final void h() {
        TLRPC.TL_userForeign_old2 tL_userForeign_old2 = new TLRPC.TL_userForeign_old2();
        tL_userForeign_old2.phone = "333";
        tL_userForeign_old2.id = 333000L;
        tL_userForeign_old2.first_name = "Telegram";
        tL_userForeign_old2.last_name = "";
        tL_userForeign_old2.status = null;
        tL_userForeign_old2.photo = new TLRPC.TL_userProfilePhotoEmpty();
        n4(tL_userForeign_old2, true, false);
        TLRPC.TL_userForeign_old2 tL_userForeign_old22 = new TLRPC.TL_userForeign_old2();
        tL_userForeign_old22.phone = "42777";
        tL_userForeign_old22.id = 777000L;
        tL_userForeign_old22.verified = true;
        tL_userForeign_old22.first_name = "Telegram";
        tL_userForeign_old22.last_name = "Notifications";
        tL_userForeign_old22.status = null;
        tL_userForeign_old22.photo = new TLRPC.TL_userProfilePhotoEmpty();
        n4(tL_userForeign_old22, true, false);
    }

    public final void h0(TLRPC.Chat chat, TLRPC.User user, TLRPC.Chat chat2) {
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

    public final fh2 h1(long j, boolean z, ye6 ye6Var) {
        TLRPC.InputGroupCall inputGroupCall;
        TLRPC.ChatFull O0 = O0(j);
        if (O0 != null && (inputGroupCall = O0.call) != null) {
            fh2 fh2Var = (fh2) this.i1.f(inputGroupCall.id);
            if (fh2Var == null && z) {
                Long valueOf = Long.valueOf(j);
                HashSet hashSet = this.r1;
                if (!hashSet.contains(valueOf)) {
                    hashSet.add(Long.valueOf(j));
                    if (O0.call != null) {
                        TLMethod_phone_getGroupCall tLMethod_phone_getGroupCall = new TLMethod_phone_getGroupCall();
                        tLMethod_phone_getGroupCall.call = O0.call;
                        tLMethod_phone_getGroupCall.limit = 20;
                        getConnectionsManager().sendRequest(tLMethod_phone_getGroupCall, new im7(this, j, ye6Var, (byte) 11));
                    }
                }
            }
            if (fh2Var == null || !(fh2Var.b instanceof TLRPC.TL_groupCallDiscarded)) {
                return fh2Var;
            }
            return null;
        }
        return null;
    }

    public final void h3(int i, int i2, int i3, boolean z, sl7 sl7Var) {
        long j;
        TLRPC.InputPeer tL_inputPeerChat;
        int i4;
        mv6 mv6Var;
        int m;
        SparseBooleanArray sparseBooleanArray = this.Y1;
        if (!sparseBooleanArray.get(i) && !this.j2) {
            boolean z2 = true;
            sparseBooleanArray.put(i, true);
            int i5 = j38.r;
            getNotificationCenter().k(i5, new Object[0]);
            if (g41.a) {
                StringBuilder p = ax2.p("folderId = ", i, " load cacheOffset = ", i2, " count = ");
                p.append(i3);
                p.append(" cache = ");
                p.append(z);
                tk4.b(p.toString());
            }
            long[] jArr = null;
            if (z) {
                et7 messagesStorage = getMessagesStorage();
                if (i2 == 0) {
                    i4 = 0;
                } else {
                    i4 = this.X1.get(i, 0);
                }
                z2 = (i == 0 && i2 == 0) ? false : false;
                if (z2 && (m = (mv6Var = messagesStorage.getMediaDataController().x1).m()) > 0) {
                    jArr = new long[m];
                    for (int i6 = 0; i6 < m; i6++) {
                        if (((mv6) mv6Var.n(i6)).f(0L) != null) {
                            jArr[i6] = mv6Var.j(i6);
                        }
                    }
                }
                messagesStorage.a.b(new dr7(messagesStorage, i, i4, i3, jArr, z2));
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
                ArrayList X0 = X0(i);
                int size = X0.size() - 1;
                while (true) {
                    if (size >= 0) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) X0.get(size);
                        if (!dialog.pinned && !km3.B(dialog.id) && dialog.top_message > 0) {
                            ArrayList arrayList = (ArrayList) this.X.f(dialog.id);
                            fi7 fi7Var = null;
                            if (arrayList != null) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    fi7 fi7Var2 = (fi7) arrayList.get(i8);
                                    if (fi7Var2 != null && (fi7Var == null || fi7Var2.i1() > fi7Var.i1())) {
                                        fi7Var = (fi7) arrayList.get(i8);
                                    }
                                }
                            }
                            if (fi7Var != null && fi7Var.i1() > 0) {
                                TLRPC.Message message = fi7Var.k;
                                tLMethod_messages_getDialogs.offset_date = message.date;
                                tLMethod_messages_getDialogs.offset_id = message.id;
                                TLRPC.Peer peer = message.peer_id;
                                long j3 = peer.channel_id;
                                if (j3 == 0) {
                                    j3 = peer.chat_id;
                                    if (j3 == 0) {
                                        j = peer.user_id;
                                        tLMethod_messages_getDialogs.offset_peer = m1(j);
                                    }
                                }
                                j = -j3;
                                tLMethod_messages_getDialogs.offset_peer = m1(j);
                            }
                        }
                        size--;
                    } else {
                        tLMethod_messages_getDialogs.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        break;
                    }
                }
            }
            getConnectionsManager().sendRequest(tLMethod_messages_getDialogs, new fn7(this, i, i3, sl7Var, (byte) 0));
        }
    }

    public final void h4(ArrayList arrayList, boolean z) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                f4((TLRPC.Chat) arrayList.get(i), z);
            }
        }
    }

    public final void h5(int i, long j) {
        if (i == 0) {
            this.d1 = j;
        } else if (i == 1) {
            this.e1 = j;
        } else if (i == 2) {
            this.f1 = j;
        }
    }

    public final void i(ArrayList arrayList, long j) {
        int i;
        mv6 mv6Var = this.G0;
        SparseArray sparseArray = (SparseArray) mv6Var.f(j);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            mv6Var.k(j, sparseArray);
            this.H0++;
        }
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((fi7) sparseArray.valueAt(i2)).v0 = false;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        int size2 = arrayList.size();
        int i3 = Integer.MAX_VALUE;
        boolean z = false;
        for (int i4 = 0; i4 < size2; i4++) {
            fi7 fi7Var = (fi7) arrayList.get(i4);
            if (fi7Var.D == 17) {
                TLRPC.MessageMedia messageMedia = fi7Var.k.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                    TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) messageMedia).poll;
                    if (!poll.closed && (i = poll.close_date) != 0) {
                        if (i <= currentTime) {
                            z = true;
                        } else {
                            i3 = Math.min(i3, i - currentTime);
                        }
                    }
                    int i1 = fi7Var.i1();
                    fi7 fi7Var2 = (fi7) sparseArray.get(i1);
                    if (fi7Var2 != null) {
                        fi7Var2.v0 = true;
                    } else {
                        sparseArray.put(i1, fi7Var);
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

    public final void i0(TLRPC.Chat chat, TLRPC.User user, TLRPC.Chat chat2, int i) {
        long j;
        TLRPC.InputPeer o1;
        if (user != null) {
            j = user.id;
        } else if (chat2 != null) {
            j = chat2.id;
        } else {
            j = 0;
        }
        long j2 = j;
        if (i == 0) {
            et7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new jr7(messagesStorage, -chat.id, j2, (byte) 3));
        }
        TLMethod_channels_deleteParticipantHistory tLMethod_channels_deleteParticipantHistory = new TLMethod_channels_deleteParticipantHistory();
        tLMethod_channels_deleteParticipantHistory.channel = j1(chat);
        if (user != null) {
            o1 = q1(user);
        } else {
            o1 = o1(chat2);
        }
        tLMethod_channels_deleteParticipantHistory.participant = o1;
        getConnectionsManager().sendRequest(tLMethod_channels_deleteParticipantHistory, new ww0(this, chat, user, chat2, (byte) 11));
    }

    public final TLRPC.InputChannel i1(long j) {
        return j1(N0(Long.valueOf(j)));
    }

    public final void i2(long j, TLRPC.User user, TLRPC.Chat chat) {
        if (user != null || chat != null) {
            SharedPreferences.Editor edit = this.c4.edit();
            edit.putInt("dialog_bar_vis3" + j, 3);
            edit.remove("dialog_bar_invite" + j);
            edit.commit();
            if (!km3.B(j)) {
                TLMethod_messages_hidePeerSettingsBar tLMethod_messages_hidePeerSettingsBar = new TLMethod_messages_hidePeerSettingsBar();
                if (user != null) {
                    tLMethod_messages_hidePeerSettingsBar.peer = m1(user.id);
                } else {
                    tLMethod_messages_hidePeerSettingsBar.peer = m1(-chat.id);
                }
                getConnectionsManager().sendRequest(tLMethod_messages_hidePeerSettingsBar, new lj2((byte) 0));
            }
        }
    }

    public final void i3(final int r11, final long r12, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq7.i3(int, long, boolean):void");
    }

    public final boolean i4(SharedPreferences.Editor editor, long j, boolean z) {
        if (j > 0 && u2(j) != z) {
            if (z) {
                editor.putBoolean("dialog_bar_spam" + j, true);
            } else {
                editor.remove("dialog_bar_spam" + j);
            }
            return true;
        }
        return false;
    }

    public final void i5(final long j, final TLRPC.User user, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, final boolean z, final e eVar, boolean z2, boolean z3, String str2, final Runnable runnable, final bq7 bq7Var) {
        boolean z4;
        if (user != null && tL_chatAdminRights != null) {
            final TLRPC.Chat N0 = N0(Long.valueOf(j));
            final boolean Y = hh2.Y(N0);
            if (hh2.T(N0)) {
                final TLMethod_channels_editAdmin tLMethod_channels_editAdmin = new TLMethod_channels_editAdmin();
                tLMethod_channels_editAdmin.channel = j1(N0);
                tLMethod_channels_editAdmin.user_id = t1(user);
                tLMethod_channels_editAdmin.admin_rights = tL_chatAdminRights;
                if (!TextUtils.isEmpty(str)) {
                    tLMethod_channels_editAdmin.rank = str;
                }
                RequestDelegate requestDelegate = new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        pq7 pq7Var = pq7.this;
                        if (tL_error == null) {
                            pq7Var.d4((TLRPC.Updates) tLObject, false);
                            cn.h3(new do7(pq7Var, j, runnable, (byte) 1), 1000L);
                            return;
                        }
                        boolean equals = "USER_PRIVACY_RESTRICTED".equals(tL_error.text);
                        bq7 bq7Var2 = bq7Var;
                        if (equals) {
                            TLRPC.Chat chat = N0;
                            if (!hh2.Y(chat) && hh2.y(3, chat)) {
                                cn.g3(new fo7(pq7Var, user, chat, bq7Var2, tL_error, (byte) 0));
                                return;
                            }
                        }
                        cn.g3(new go7(pq7Var, tL_error, eVar, tLMethod_channels_editAdmin, z, Y));
                        if (bq7Var2 != null) {
                            cn.g3(new eo7(bq7Var2, tL_error, (byte) 1));
                        }
                    }
                };
                if (!user.bot && z2) {
                    k(j, user, str2, eVar, true, new yt6(this, tLMethod_channels_editAdmin, requestDelegate, (byte) 29), bq7Var);
                    return;
                } else {
                    getConnectionsManager().sendRequest(tLMethod_channels_editAdmin, requestDelegate);
                    return;
                }
            }
            TLMethod_messages_editChatAdmin tLMethod_messages_editChatAdmin = new TLMethod_messages_editChatAdmin();
            tLMethod_messages_editChatAdmin.chat_id = j;
            tLMethod_messages_editChatAdmin.user_id = t1(user);
            if (!z3 && !tL_chatAdminRights.change_info && !tL_chatAdminRights.delete_messages && !tL_chatAdminRights.ban_users && !tL_chatAdminRights.invite_users && !tL_chatAdminRights.pin_messages && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.manage_call) {
                z4 = false;
            } else {
                z4 = true;
            }
            tLMethod_messages_editChatAdmin.is_admin = z4;
            do3 do3Var = new do3(this, j, runnable, eVar, tLMethod_messages_editChatAdmin, bq7Var);
            if (!z4 && !z2 && TextUtils.isEmpty(str2)) {
                getConnectionsManager().sendRequest(tLMethod_messages_editChatAdmin, do3Var);
            } else {
                k(j, user, str2, eVar, true, new vn7(this, tLMethod_messages_editChatAdmin, do3Var, (byte) 0), bq7Var);
            }
        }
    }

    public final void j(final long j, final TLRPC.User user, int i, String str, final e eVar, final boolean z, final Runnable runnable, final bq7 bq7Var, final kyc kycVar, boolean z2) {
        boolean z3;
        final boolean z4;
        TLMethod_messages_addChatUser tLMethod_messages_addChatUser;
        if (user == null) {
            if (bq7Var != null) {
                bq7Var.b(null);
            }
            if (kycVar != null) {
                kycVar.a(null);
                return;
            }
            return;
        }
        final TLRPC.Chat N0 = N0(Long.valueOf(j));
        final boolean T = hh2.T(N0);
        if (T && N0.megagroup) {
            z3 = true;
        } else {
            z3 = false;
        }
        final boolean z6 = z3;
        final TLRPC.InputUser t1 = t1(user);
        if (str != null && (!T || z6)) {
            TLMethod_messages_startBot tLMethod_messages_startBot = new TLMethod_messages_startBot();
            tLMethod_messages_startBot.bot = t1;
            if (T) {
                tLMethod_messages_startBot.peer = m1(-j);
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
            if (t1 instanceof TLRPC.TL_inputUserSelf) {
                Long valueOf = Long.valueOf(j);
                ArrayList arrayList = this.n;
                if (arrayList.contains(valueOf)) {
                    if (bq7Var != null) {
                        bq7Var.b(null);
                        return;
                    }
                    return;
                }
                TLMethod_channels_joinChannel tLMethod_channels_joinChannel = new TLMethod_channels_joinChannel();
                tLMethod_channels_joinChannel.channel = i1(j);
                z4 = z2;
                tLMethod_channels_joinChannel.for_news = z4;
                arrayList.add(Long.valueOf(j));
                tLMethod_messages_addChatUser = tLMethod_channels_joinChannel;
            } else {
                z4 = z2;
                TLMethod_channels_inviteToChannel tLMethod_channels_inviteToChannel = new TLMethod_channels_inviteToChannel();
                tLMethod_channels_inviteToChannel.channel = i1(j);
                tLMethod_channels_inviteToChannel.users.add(t1);
                tLMethod_messages_addChatUser = tLMethod_channels_inviteToChannel;
            }
        } else {
            z4 = z2;
            TLMethod_messages_addChatUser tLMethod_messages_addChatUser2 = new TLMethod_messages_addChatUser();
            tLMethod_messages_addChatUser2.chat_id = j;
            tLMethod_messages_addChatUser2.fwd_limit = i;
            tLMethod_messages_addChatUser2.user_id = t1;
            tLMethod_messages_addChatUser = tLMethod_messages_addChatUser2;
        }
        final TLMethod_messages_addChatUser tLMethod_messages_addChatUser3 = tLMethod_messages_addChatUser;
        getConnectionsManager().sendRequest(tLMethod_messages_addChatUser3, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                TLRPC.Updates updates;
                boolean z7;
                TLRPC.User user2;
                pq7 pq7Var;
                e eVar2;
                pq7 pq7Var2 = pq7.this;
                boolean z8 = T;
                TLRPC.InputUser inputUser = t1;
                long j2 = j;
                if (z8 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    cn.g3(new nl7(pq7Var2, j2, (byte) 10));
                }
                kyc kycVar2 = kycVar;
                Runnable runnable2 = runnable;
                TLRPC.User user3 = user;
                if (tL_error != null) {
                    if ("JOIN_GUARD_TIMEOUT".equals(tL_error.text)) {
                        cn.g3(new fe7(kycVar2, runnable2, (byte) 18));
                        return;
                    } else if ("PRIVACY_PREMIUM_REQUIRED".equals(tL_error.text)) {
                        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = new TLRPC.TL_messages_invitedUsers();
                        tL_messages_invitedUsers.updates = new TLRPC.TL_updates();
                        TLRPC.TL_missingInvitee tL_missingInvitee = new TLRPC.TL_missingInvitee();
                        tL_missingInvitee.user_id = user3.id;
                        tL_missingInvitee.premium_would_allow_invite = true;
                        tL_missingInvitee.premium_required_for_pm = true;
                        tL_messages_invitedUsers.missing_invitees.add(tL_missingInvitee);
                        cn.g3(new qn7(pq7Var2, kycVar2, tL_messages_invitedUsers, j2, (byte) 0));
                        return;
                    } else {
                        cn.g3(new iq0(kycVar2, (byte) 10));
                        if ("USER_ALREADY_PARTICIPANT".equals(tL_error.text) && z) {
                            if (runnable2 != null) {
                                cn.g3(runnable2);
                                return;
                            }
                            return;
                        }
                        bq7 bq7Var2 = bq7Var;
                        e eVar3 = eVar;
                        TLMethod tLMethod = tLMethod_messages_addChatUser3;
                        boolean z9 = z6;
                        if (bq7Var2 != null) {
                            n47 n47Var = new n47(pq7Var2, bq7Var2, tL_error, eVar3, tLMethod, z8, z9);
                            pq7Var = pq7Var2;
                            eVar2 = eVar3;
                            cn.g3(n47Var);
                        } else {
                            pq7Var = pq7Var2;
                            eVar2 = eVar3;
                        }
                        cn.g3(new rn7(pq7Var, bq7Var2, tL_error, eVar2, tLMethod, z8, z9, inputUser, (byte) 0));
                        return;
                    }
                }
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = null;
                if (tLObject instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) tLObject).updates;
                } else if (tLObject instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    cn.g3(new ij2(pq7Var2, (TLRPC.TL_chatInviteJoinResultWebView) tLObject, j2, (byte) 3));
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_invitedUsers) {
                    tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) tLObject;
                    updates = tL_messages_invitedUsers2.updates;
                } else if (tLObject instanceof TLRPC.Updates) {
                    updates = (TLRPC.Updates) tLObject;
                } else {
                    tk4.d("unexpected " + tLObject + " in addUserToChat");
                    cn.g3(new iq0(kycVar2, (byte) 11));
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
                pq7Var2.d4(updates, false);
                if (tL_messages_invitedUsers2 != null && !tL_messages_invitedUsers2.missing_invitees.isEmpty()) {
                    cn.g3(new sn7(pq7Var2, updates, kycVar2, tL_messages_invitedUsers2, j2, (byte) 0));
                    return;
                }
                TLRPC.Updates updates2 = updates;
                if (z8) {
                    if (!z4 && !z7 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                        pq7Var2.B0(j2, true);
                    }
                    cn.h3(new nl7(pq7Var2, j2, (byte) 13), 1000L);
                }
                if (z8 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    cn.g3(new nl7(pq7Var2, j2, (byte) 11));
                    user2 = user3;
                    pq7Var2.getMessagesStorage().W1(-j2, j2, new ArrayList(), null);
                } else {
                    user2 = user3;
                }
                if (runnable2 != null) {
                    cn.g3(new yt6(pq7Var2, updates2, runnable2, (byte) 28));
                }
                if (kycVar2 != null) {
                    cn.g3(new iq0(kycVar2, (byte) 9));
                }
                if (uwc.D(user2) && !hh2.V(N0) && z7) {
                    cn.g3(new nl7(pq7Var2, j2, (byte) 12));
                }
            }
        });
    }

    public final void j0(TLRPC.TL_inputPhoto tL_inputPhoto) {
        TLRPC.Photo photo;
        long e = getUserConfig().e();
        if (tL_inputPhoto == null) {
            yp7 V0 = V0(e);
            ArrayList arrayList = V0.b;
            if (arrayList.size() > 0 && (photo = (TLRPC.Photo) arrayList.get(0)) != null) {
                V0.e(photo.id);
            }
            TLMethod_photos_updateProfilePhoto tLMethod_photos_updateProfilePhoto = new TLMethod_photos_updateProfilePhoto();
            tLMethod_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            TLRPC.User a2 = a2(Long.valueOf(getUserConfig().e()));
            if (a2 == null) {
                a2 = getUserConfig().f();
            }
            if (a2 == null) {
                return;
            }
            if (a2.photo != null) {
                et7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new jr7(messagesStorage, a2.id, a2.photo.photo_id, (byte) 0));
            }
            getNotificationCenter().k(j38.l0, new Object[0]);
            getNotificationCenter().k(2, Integer.valueOf(A5));
            getConnectionsManager().sendRequest(tLMethod_photos_updateProfilePhoto, new wk7(this, e, (byte) 6));
            return;
        }
        TLMethod_photos_deletePhotos tLMethod_photos_deletePhotos = new TLMethod_photos_deletePhotos();
        tLMethod_photos_deletePhotos.id.add(tL_inputPhoto);
        V0(e).e(tL_inputPhoto.id);
        getConnectionsManager().sendRequest(tLMethod_photos_deletePhotos, null);
    }

    public final void j2() {
        if (this.v2 == null) {
            return;
        }
        TLMethod_help_hidePromoData tLMethod_help_hidePromoData = new TLMethod_help_hidePromoData();
        tLMethod_help_hidePromoData.peer = m1(this.v2.id);
        getConnectionsManager().sendRequest(tLMethod_help_hidePromoData, new lj2((byte) 0));
        Utilities.d.b(new cm7(this, (byte) 28));
        z4();
    }

    public final void j3(TLRPC.User user, int i, boolean z, kyc kycVar) {
        if (user != null) {
            HashSet hashSet = this.m1;
            if (kycVar == null) {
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
            tLMethod_users_getFullUser.id = t1(user);
            long j = user.id;
            if (this.U.get(Long.valueOf(j)) == null || this.V.get(Long.valueOf(j)) == null) {
                r4(null, j);
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_users_getFullUser, new ep7(this, user, j, kycVar, i)), i);
        }
    }

    public final void j4(long j, TLRPC.DraftMessage draftMessage) {
        mv6 mv6Var = this.W;
        if (mv6Var.h(j) < 0) {
            if (!hh2.o0(this.currentAccount, j) || hh2.z(this.currentAccount, 24, j)) {
                x57 mediaDataController = getMediaDataController();
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                int i = 1;
                if (size > 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(size - 1);
                    if (draftMessage.date < km3.i(dialog, mediaDataController.U(dialog.id, 0L))) {
                        return;
                    }
                }
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = j;
                tL_dialog.draft = draftMessage;
                tL_dialog.folder_id = ((Integer) mediaDataController.w1.g(j, 0)).intValue();
                if (j >= 0 || !hh2.T(N0(Long.valueOf(-j)))) {
                    i = 0;
                }
                tL_dialog.flags = i;
                mv6Var.k(j, tL_dialog);
                arrayList.add(tL_dialog);
                m5(null);
            }
        }
    }

    public final void j5(TL_account.TL_webBrowserSettings tL_webBrowserSettings) {
        this.w5 = tL_webBrowserSettings;
        int i = this.currentAccount;
        long j = tL_webBrowserSettings.hash;
        this.x5.g(i, null, tL_webBrowserSettings);
        getNotificationCenter().k(j38.a6, new Object[0]);
    }

    public final void k(long j, TLRPC.User user, String str, e eVar, boolean z, Runnable runnable, bq7 bq7Var) {
        j(j, user, 0, str, eVar, z, runnable, bq7Var, null, false);
    }

    public final void k2(k8c k8cVar, j8c j8cVar, boolean z) {
        TLRPC.TL_theme tL_theme;
        String str;
        boolean z2;
        boolean z3;
        if (j8cVar != null) {
            tL_theme = j8cVar.r;
            str = j8cVar.o;
        } else {
            tL_theme = k8cVar.J;
            str = k8cVar.e;
        }
        if (j8cVar == null && k8cVar.h) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (j8cVar != null) {
            z3 = j8cVar.q;
        } else {
            z3 = k8cVar.n;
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
        getConnectionsManager().sendRequest(tLMethod_account_installTheme, new lj2((byte) 0));
        if (!TextUtils.isEmpty(str)) {
            TLMethod_account_installWallPaper tLMethod_account_installWallPaper = new TLMethod_account_installWallPaper();
            TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
            tL_inputWallPaperSlug.slug = str;
            tLMethod_account_installWallPaper.wallpaper = tL_inputWallPaperSlug;
            TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
            tLMethod_account_installWallPaper.settings = tL_wallPaperSettings;
            tL_wallPaperSettings.blur = z2;
            tL_wallPaperSettings.motion = z3;
            getConnectionsManager().sendRequest(tLMethod_account_installWallPaper, new lj2((byte) 0));
        }
    }

    public final void k3(long j, long j2, boolean z, int i, int i2, int i3, boolean z2, int i4, int i5, int i6, int i7, long j3, int i8, int i9, boolean z3) {
        int i10;
        if (j3 != 0) {
            i10 = i8;
        } else {
            i10 = 0;
        }
        l3(j, j2, z, i, i2, i3, z2, i4, i5, i6, 0, i7, j3, i9, i10, 0, 0, false, 0, true, true, z3, null, 0L);
    }

    public final void k4(TLRPC.EncryptedChat encryptedChat, boolean z) {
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

    public final void l(TLRPC.Chat chat, e eVar, ArrayList arrayList, int i, oy2 oy2Var, oy2 oy2Var2, r98 r98Var) {
        int size = arrayList.size();
        int[] iArr = {0};
        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = new TLRPC.TL_messages_invitedUsers();
        tL_messages_invitedUsers.updates = new TLRPC.TL_updates();
        TLRPC.Chat chat2 = chat;
        long j = chat2.id;
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.User user = (TLRPC.User) arrayList.get(i2);
            j(j, user, i, null, eVar, false, new fe7(oy2Var, user, (byte) 24), new wu6(oy2Var2, user, (byte) 12), new um7(this, tL_messages_invitedUsers, iArr, size, chat2, r98Var), false);
            n4(user, false, false);
            chat2 = chat;
        }
    }

    public final boolean l0() {
        int i = 0;
        while (true) {
            vp7[] vp7VarArr = this.Q;
            if (i < vp7VarArr.length) {
                if (v0(vp7VarArr[i])) {
                    return true;
                }
                i++;
            } else {
                return o2();
            }
        }
    }

    public final void l2(int i) {
        this.i0.remove(i);
        getNotificationCenter().k(j38.I5, Integer.valueOf(i));
    }

    public final void l3(final long j, final long j2, final boolean z, final int i, final int i2, final int i3, boolean z2, final int i4, final int i5, final int i6, final int i7, final int i8, final long j3, final int i9, final int i10, final int i11, final int i12, final boolean z3, final int i13, boolean z4, final boolean z6, final boolean z7, qdc qdcVar, long j4) {
        int i14;
        qdc qdcVar2;
        TLRPC.TL_forumTopic g;
        if (g41.a) {
            StringBuilder o = j19.o(j, "load messages in chat ", " topic_id ");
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
            tk4.b(o.toString());
        } else {
            i14 = i4;
        }
        if (g41.a && qdcVar == null && i8 == 0) {
            qdcVar2 = new qdc("MessageLoaderLogger dialogId=" + j + " index=" + i9 + " count=" + i);
        } else {
            qdcVar2 = qdcVar;
        }
        int i15 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
        if ((i15 == 0 || z7 || i8 == 8 || i8 == 3 || i8 == 5 || i8 == 9) && i8 != 2 && (z2 || km3.B(j))) {
            et7 messagesStorage = getMessagesStorage();
            messagesStorage.getClass();
            messagesStorage.a.b(new qr7(messagesStorage, qdc.d(qdcVar2, "MessagesStorage.getMessages: storageQueue.postRunnable"), qdcVar2, j, j2, i, i2, i3, i14, i5, i6, i8, j3, i9, z6, z7));
            return;
        }
        qdc qdcVar3 = qdcVar2;
        int i16 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TLRPC.Chat N0 = i16 < 0 ? N0(Long.valueOf(-j)) : null;
        if (i8 == 9) {
            TLMethod_ephemeral_getWelcomeMessages tLMethod_ephemeral_getWelcomeMessages = new TLMethod_ephemeral_getWelcomeMessages();
            tLMethod_ephemeral_getWelcomeMessages.peer = m1(j);
            tLMethod_ephemeral_getWelcomeMessages.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequestTyped(tLMethod_ephemeral_getWelcomeMessages, new dyc() {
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
                            tL_messages_messages.messages.add(qb4.b(ephemeralMessage));
                        }
                        pq7.this.Z3(tL_messages_messages, tL_messages_messages.messages.size(), j, j2, i, i2, i3, false, i5, i10, i7, i11, i12, i6, false, i8, j3, i9, z3, i13, z6, z7, null);
                    }
                }
            }), i5);
        } else if (i8 == 5) {
            TLMethod_messages_getQuickReplyMessages tLMethod_messages_getQuickReplyMessages = new TLMethod_messages_getQuickReplyMessages();
            tLMethod_messages_getQuickReplyMessages.shortcut_id = (int) j3;
            tLMethod_messages_getQuickReplyMessages.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_getQuickReplyMessages, new bn7(this, j, j2, i, i2, i3, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
        } else if (i15 == 0) {
            if (i8 == 2) {
                return;
            }
            if (i8 == 1) {
                TLMethod_messages_getScheduledHistory tLMethod_messages_getScheduledHistory = new TLMethod_messages_getScheduledHistory();
                tLMethod_messages_getScheduledHistory.peer = m1(j);
                tLMethod_messages_getScheduledHistory.hash = j4;
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_getScheduledHistory, new bn7(this, i2, i3, j, j2, i, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
                return;
            }
            boolean z8 = this.K4.contains(Integer.valueOf(i5)) && this.W.f(j) == null;
            if (!hh2.p0(N0) && z4 && !z8 && ((i6 == 3 || i6 == 2) && i7 == 0)) {
                final TLMethod_messages_getPeerDialogs tLMethod_messages_getPeerDialogs = new TLMethod_messages_getPeerDialogs();
                TLRPC.InputPeer m1 = m1(j);
                TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                tL_inputDialogPeer.peer = m1;
                tLMethod_messages_getPeerDialogs.peers.add(tL_inputDialogPeer);
                getConnectionsManager().sendRequest(tLMethod_messages_getPeerDialogs, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        pq7 pq7Var = pq7.this;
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
                                    pq7Var.getMessagesStorage().h1(tL_messages_dialogs, 2);
                                }
                                pq7Var.l3(j, j2, z, i, i2, i3, false, i4, i17, i6, dialog.top_message, 0, j3, i9, i10, dialog.unread_count, i12, z3, dialog.unread_mentions_count, false, z6, z7, null, 0L);
                                return;
                            }
                            return;
                        }
                        cn.g3(new dh6(pq7Var, i17, tLMethod_messages_getPeerDialogs, tL_error, (byte) 9));
                    }
                });
                return;
            }
            TLMethod_messages_getHistory tLMethod_messages_getHistory = new TLMethod_messages_getHistory();
            tLMethod_messages_getHistory.peer = m1(j);
            if (i6 == 4) {
                tLMethod_messages_getHistory.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                tLMethod_messages_getHistory.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                tLMethod_messages_getHistory.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                tLMethod_messages_getHistory.add_offset = (-i) + 6;
            } else if (i16 < 0 && i2 != 0 && hh2.T(N0)) {
                tLMethod_messages_getHistory.add_offset = -1;
                tLMethod_messages_getHistory.limit++;
            }
            tLMethod_messages_getHistory.limit = i;
            tLMethod_messages_getHistory.offset_id = i2;
            tLMethod_messages_getHistory.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_getHistory, new cn7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, tLMethod_messages_getHistory, (byte) 2)), i5);
        } else if (i8 == 3 || hh2.p0(N0)) {
            TLMethod_messages_getSavedHistory tLMethod_messages_getSavedHistory = new TLMethod_messages_getSavedHistory();
            tLMethod_messages_getSavedHistory.peer = m1(j3);
            if (hh2.p0(N0)) {
                tLMethod_messages_getSavedHistory.parent_peer = m1(j);
            }
            if (i6 == 4) {
                tLMethod_messages_getSavedHistory.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                tLMethod_messages_getSavedHistory.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                tLMethod_messages_getSavedHistory.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                tLMethod_messages_getSavedHistory.add_offset = (-i) + 6;
            } else if (i16 < 0 && i2 != 0 && hh2.T(N0)) {
                tLMethod_messages_getSavedHistory.add_offset = -1;
                tLMethod_messages_getSavedHistory.limit++;
            }
            tLMethod_messages_getSavedHistory.limit = i;
            tLMethod_messages_getSavedHistory.offset_id = i2;
            tLMethod_messages_getSavedHistory.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_getSavedHistory, new cn7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, tLMethod_messages_getSavedHistory, (byte) 0)), i5);
        } else if (z4 && z7 && i6 == 2 && i7 == 0 && (g = this.m4.g(-j, j3)) != null) {
            l3(j, j2, z, i, i2, i3, false, i4, i5, i6, g.top_message, i8, j3, i9, i10, g.unread_count, i12, z3, g.unread_mentions_count, false, z6, z7, qdcVar3, 0L);
        } else if (i8 == 0) {
            TLMethod_messages_getReplies tLMethod_messages_getReplies = new TLMethod_messages_getReplies();
            tLMethod_messages_getReplies.peer = m1(j);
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
            } else if (i16 < 0 && i2 != 0 && hh2.T(N0)) {
                tLMethod_messages_getReplies.add_offset = -1;
                tLMethod_messages_getReplies.limit++;
            }
            tLMethod_messages_getReplies.limit = i;
            tLMethod_messages_getReplies.offset_id = i2;
            tLMethod_messages_getReplies.hash = j4;
            System.currentTimeMillis();
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_getReplies, new cn7(this, i, i2, i3, i10, i6, j, j2, i5, i7, i11, i12, i8, j3, i9, z3, i13, z6, z7, tLMethod_messages_getReplies)), i5);
        }
    }

    public final void l4(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                k4((TLRPC.EncryptedChat) arrayList.get(i), true);
            }
        }
    }

    public final boolean l5() {
        if (this.k5 != null && System.currentTimeMillis() - this.j5 < 3600000) {
            return this.k5.sensitive_enabled;
        }
        Set set = this.Q3;
        if (set != null && !set.contains("sensitive")) {
            return false;
        }
        return true;
    }

    public final void m(String str, boolean z) {
        TLMethod_account_toggleWebBrowserSettingsException tLMethod_account_toggleWebBrowserSettingsException = new TLMethod_account_toggleWebBrowserSettingsException();
        tLMethod_account_toggleWebBrowserSettingsException.flags |= 1;
        tLMethod_account_toggleWebBrowserSettingsException.open_external_browser = z;
        tLMethod_account_toggleWebBrowserSettingsException.url = str;
        getConnectionsManager().sendRequestTyped(tLMethod_account_toggleWebBrowserSettingsException, new yl7(this, (byte) 3));
    }

    public final void m0(int i, long j, SparseArray sparseArray) {
        Utilities.d.b(new sl7(this, i, (byte) 1));
        if (sparseArray != null) {
            cn.g3(new gp6(this, j, sparseArray, (byte) 4));
        }
    }

    public final TLRPC.InputPeer m1(long j) {
        if (j == getUserConfig().e()) {
            return new TLRPC.TL_inputPeerSelf();
        }
        if (j < 0) {
            long j2 = -j;
            TLRPC.Chat N0 = N0(Long.valueOf(j2));
            if (hh2.T(N0)) {
                if (N0 != null && N0.access_hash == 0) {
                    long j3 = N0.fromMessageDialogId;
                    if (j3 != 0 && j3 != j && N0.fromMessageId != 0) {
                        TLRPC.TL_inputPeerChannelFromMessage tL_inputPeerChannelFromMessage = new TLRPC.TL_inputPeerChannelFromMessage();
                        tL_inputPeerChannelFromMessage.channel_id = j2;
                        tL_inputPeerChannelFromMessage.peer = m1(N0.fromMessageDialogId);
                        tL_inputPeerChannelFromMessage.msg_id = N0.fromMessageId;
                        return tL_inputPeerChannelFromMessage;
                    }
                }
                TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
                tL_inputPeerChannel.channel_id = j2;
                tL_inputPeerChannel.access_hash = N0.access_hash;
                return tL_inputPeerChannel;
            }
            TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
            tL_inputPeerChat.chat_id = j2;
            return tL_inputPeerChat;
        }
        TLRPC.User a2 = a2(Long.valueOf(j));
        if (a2 != null && a2.access_hash == 0) {
            long j4 = a2.fromMessageDialogId;
            if (j4 != 0 && j4 != j && a2.fromMessageId != 0) {
                TLRPC.TL_inputPeerUserFromMessage tL_inputPeerUserFromMessage = new TLRPC.TL_inputPeerUserFromMessage();
                tL_inputPeerUserFromMessage.user_id = j;
                tL_inputPeerUserFromMessage.peer = m1(a2.fromMessageDialogId);
                tL_inputPeerUserFromMessage.msg_id = a2.fromMessageId;
                return tL_inputPeerUserFromMessage;
            }
        }
        TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
        tL_inputPeerUser.user_id = j;
        if (a2 != null) {
            tL_inputPeerUser.access_hash = a2.access_hash;
        }
        return tL_inputPeerUser;
    }

    public final void m2() {
        this.k5 = null;
        this.j5 = 0L;
    }

    public final void m3(TLRPC.User user, TLRPC.Chat chat, boolean z) {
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
        mv6 mv6Var = this.p0;
        if (mv6Var.h(j) < 0) {
            if (g41.a) {
                tk4.b("request spam button for " + j);
            }
            int i = this.c4.getInt("dialog_bar_vis3" + j, 0);
            if (!z && (i == 1 || i == 3)) {
                if (g41.a) {
                    tk4.b("dialog bar already hidden for " + j);
                    return;
                }
                return;
            }
            mv6Var.k(j, Boolean.TRUE);
            TLMethod_messages_getPeerSettings tLMethod_messages_getPeerSettings = new TLMethod_messages_getPeerSettings();
            if (user != null) {
                tLMethod_messages_getPeerSettings.peer = m1(user.id);
            } else {
                tLMethod_messages_getPeerSettings.peer = m1(-chat.id);
            }
            getConnectionsManager().sendRequest(tLMethod_messages_getPeerSettings, new wk7(this, j, (byte) 17));
        }
    }

    public final void m4(long j, fh2 fh2Var) {
        this.i1.k(fh2Var.b.id, fh2Var);
        this.j1.k(j, fh2Var);
        TLRPC.ChatFull O0 = O0(j);
        if (O0 != null) {
            O0.call = fh2Var.h(fh2Var.a);
        }
        getNotificationCenter().k(j38.x2, Long.valueOf(j), Long.valueOf(fh2Var.b.id), Boolean.FALSE);
        i3(0, j, true);
    }

    public final void m5(defpackage.mv6 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq7.m5(mv6):void");
    }

    public final void n(ArrayList arrayList) {
        SharedPreferences.Editor edit = v1(this.currentAccount).c4.edit();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
            if (dialog.peer != null && (dialog.notify_settings instanceof TLRPC.TL_peerNotifySettings)) {
                w58 w58Var = getNotificationsController().k0;
                w58Var.getClass();
                long F1 = fi7.F1(dialog.peer);
                if ((dialog.notify_settings.flags & 2) != 0) {
                    edit.putBoolean(yz6.l(F1, "silent_"), dialog.notify_settings.silent);
                } else {
                    edit.remove("silent_" + F1);
                }
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(w58Var.a);
                TLRPC.PeerNotifySettings peerNotifySettings = dialog.notify_settings;
                if ((peerNotifySettings.flags & 4) != 0) {
                    if (peerNotifySettings.mute_until > connectionsManager.getCurrentTime()) {
                        if (dialog.notify_settings.mute_until > connectionsManager.getCurrentTime() + 31536000) {
                            edit.putInt("notify2_" + F1, 2);
                            dialog.notify_settings.mute_until = Integer.MAX_VALUE;
                        } else {
                            edit.putInt("notify2_" + F1, 3);
                            edit.putInt(yz6.l(F1, "notifyuntil_"), dialog.notify_settings.mute_until);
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

    public final void n0(boolean z) {
        TLRPC.UserFull b2 = b2(getUserConfig().e());
        if (b2 != null) {
            b2.sponsored_enabled = false;
            getMessagesStorage().p2(b2, false);
            if (z) {
                TLMethod_account_toggleSponsoredMessages tLMethod_account_toggleSponsoredMessages = new TLMethod_account_toggleSponsoredMessages();
                tLMethod_account_toggleSponsoredMessages.enabled = false;
                getConnectionsManager().sendRequest(tLMethod_account_toggleSponsoredMessages, null);
            }
        }
    }

    public final void n2(int i, long j) {
        if (this.m1.contains(Long.valueOf(j))) {
            return;
        }
        LongSparseLongArray longSparseLongArray = this.n1;
        int indexOfKey = longSparseLongArray.indexOfKey(j);
        if (indexOfKey >= 0) {
            longSparseLongArray.removeAt(indexOfKey);
        }
        j3(a2(Long.valueOf(j)), i, true, null);
    }

    public final void n3(int i) {
        SparseIntArray sparseIntArray = this.m2;
        if (sparseIntArray.indexOfKey(i) < 0) {
            SharedPreferences j = getUserConfig().j();
            if (!j.getBoolean("2pinnedDialogsLoaded" + i, false)) {
                sparseIntArray.put(i, 1);
                TLMethod_messages_getPinnedDialogs tLMethod_messages_getPinnedDialogs = new TLMethod_messages_getPinnedDialogs();
                tLMethod_messages_getPinnedDialogs.folder_id = i;
                getConnectionsManager().sendRequest(tLMethod_messages_getPinnedDialogs, new vl7(this, i, (byte) 0));
            }
        }
    }

    public final boolean n4(org.telegram.tgnet.TLRPC.User r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq7.n4(org.telegram.tgnet.TLRPC$User, boolean, boolean):boolean");
    }

    public final boolean n5() {
        return !this.r4.d3.f;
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
                        if (u2(j) != dialog.spam) {
                            if (editor == null) {
                                editor = this.c4.edit();
                            }
                            i4(editor, j, dialog.spam);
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
                cn.g3(new el7(this, arrayList2, (byte) 4));
            }
        }
    }

    public final void o0(long j, int i, long j2) {
        getMessagesStorage().u1(j);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i));
        et7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new ms7(messagesStorage, arrayList, j2, (byte) 1));
    }

    public final boolean o2() {
        if (this.L0.size() <= 1 || !this.u4.contains(0)) {
            return false;
        }
        return true;
    }

    public final void o3(boolean z, l91 l91Var) {
        if (l91Var != null) {
            this.C4 = l91Var;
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
            getConnectionsManager().sendRequest(new TLMethod_messages_getDialogFilters(), new zk7(this, (byte) 17));
        }
    }

    public final void o4(ArrayList arrayList, boolean z) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                if (n4((TLRPC.User) arrayList.get(i), z, false)) {
                    z2 = true;
                }
            }
            if (z2) {
                cn.g3(new co7(this, (byte) 14));
            }
        }
    }

    public final void o5(TLRPC.Chat chat, int i, boolean z, tp1 tp1Var) {
        if (chat == null) {
            return;
        }
        Utilities.d.b(new tq3(this, chat, z, i, tp1Var));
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
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.W.f(km3.n(tL_folderPeer.peer));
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

    public final TLRPC.InputPeer p1(TLRPC.Peer peer) {
        if (peer instanceof TLRPC.TL_peerChat) {
            TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
            tL_inputPeerChat.chat_id = peer.chat_id;
            return tL_inputPeerChat;
        } else if (peer instanceof TLRPC.TL_peerChannel) {
            TLRPC.Chat N0 = N0(Long.valueOf(peer.channel_id));
            if (N0 != null && N0.access_hash == 0) {
                long j = N0.fromMessageDialogId;
                if (j != 0 && j != peer.channel_id && N0.fromMessageId != 0) {
                    TLRPC.TL_inputPeerChannelFromMessage tL_inputPeerChannelFromMessage = new TLRPC.TL_inputPeerChannelFromMessage();
                    tL_inputPeerChannelFromMessage.channel_id = peer.channel_id;
                    tL_inputPeerChannelFromMessage.peer = m1(N0.fromMessageDialogId);
                    tL_inputPeerChannelFromMessage.msg_id = N0.fromMessageId;
                    return tL_inputPeerChannelFromMessage;
                }
            }
            TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
            tL_inputPeerChannel.channel_id = peer.channel_id;
            if (N0 != null) {
                tL_inputPeerChannel.access_hash = N0.access_hash;
            }
            return tL_inputPeerChannel;
        } else {
            TLRPC.User a2 = a2(Long.valueOf(peer.user_id));
            if (a2 != null && a2.access_hash == 0 && a2.fromMessageDialogId != 0 && a2.fromMessageId != 0) {
                TLRPC.TL_inputPeerUserFromMessage tL_inputPeerUserFromMessage = new TLRPC.TL_inputPeerUserFromMessage();
                tL_inputPeerUserFromMessage.user_id = peer.user_id;
                tL_inputPeerUserFromMessage.peer = m1(a2.fromMessageDialogId);
                tL_inputPeerUserFromMessage.msg_id = a2.fromMessageId;
                return tL_inputPeerUserFromMessage;
            }
            TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
            tL_inputPeerUser.user_id = peer.user_id;
            if (a2 != null) {
                tL_inputPeerUser.access_hash = a2.access_hash;
            }
            return tL_inputPeerUser;
        }
    }

    public final boolean p2(TLRPC.Chat chat) {
        TLRPC.Chat N0;
        if (chat == null) {
            return false;
        }
        TLRPC.InputChannel inputChannel = chat.migrated_to;
        if (inputChannel != null && (N0 = N0(Long.valueOf(inputChannel.channel_id))) != null) {
            return N0.noforwards;
        }
        return chat.noforwards;
    }

    public final void p3() {
        if (this.P0) {
            return;
        }
        this.P0 = true;
        getConnectionsManager().sendRequest(new TLMethod_messages_getSuggestedDialogFilters(), new zk7(this, (byte) 26));
    }

    public final void p4(int i, String str) {
        if (!TextUtils.isEmpty(str) && !this.h2 && getUserConfig().e() != 0) {
            if (!getUserConfig().d || !str.equals(yxa.f)) {
                this.h2 = true;
                this.i2 = SystemClock.elapsedRealtime();
                if (yxa.k == null) {
                    yxa.k = new byte[256];
                    Utilities.b.nextBytes(yxa.k);
                    yxa.z();
                }
                TLMethod_account_registerDevice tLMethod_account_registerDevice = new TLMethod_account_registerDevice();
                tLMethod_account_registerDevice.token_type = i;
                tLMethod_account_registerDevice.token = str;
                tLMethod_account_registerDevice.no_muted = false;
                tLMethod_account_registerDevice.secret = yxa.k;
                for (int i2 = 0; i2 < 4; i2++) {
                    hwc h = hwc.h(i2);
                    if (i2 != this.currentAccount && h.o()) {
                        long e = h.e();
                        tLMethod_account_registerDevice.other_uids.add(Long.valueOf(e));
                        if (g41.a) {
                            y50.q(this.currentAccount, j19.o(e, "add other uid = ", " for account "));
                        }
                    }
                }
                getConnectionsManager().sendRequest(tLMethod_account_registerDevice, new ap7(this, i, str, (byte) 0));
            }
        }
    }

    public final boolean p5() {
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
        getNotificationCenter().k(j38.u1, new Object[0]);
        SharedPreferences.Editor edit = this.d4.edit();
        edit.putStringSet("pendingSuggestions", this.A3);
        edit.putStringSet("dismissedSuggestions", this.B3);
        edit.apply();
    }

    public final void q0(int i, boolean[] zArr) {
        ArrayList arrayList;
        if (i == 0) {
            return;
        }
        long j = i | 2305843009213693952L;
        mv6 mv6Var = this.W;
        if (((TLRPC.Dialog) mv6Var.f(j)) instanceof TLRPC.TL_dialogFolder) {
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
        tL_folder.title = xo6.M0(2131754089, null);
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
        mv6Var.k(j, tL_dialogFolder);
        arrayList.add(0, tL_dialogFolder);
    }

    public final boolean q2(long j) {
        if (j < 0) {
            return hh2.Y(N0(Long.valueOf(-j)));
        }
        return false;
    }

    public final void q3(long j, TLRPC.Chat chat) {
        TLRPC.InputPeer tL_inputPeerChannel;
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (chat instanceof TLRPC.TL_channel) {
            long j2 = chat.id;
            mv6 mv6Var = this.X0;
            if (mv6Var.h(j2) < 0) {
                int i = (chat.access_hash > 0L ? 1 : (chat.access_hash == 0L ? 0 : -1));
                if (i == 0 && chat.fromMessageDialogId != 0 && chat.fromMessageId != 0) {
                    tL_inputPeerChannel = new TLRPC.TL_inputPeerChannelFromMessage();
                    tL_inputPeerChannel.channel_id = chat.id;
                    tL_inputPeerChannel.peer = m1(chat.fromMessageDialogId);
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
                mv6Var.k(chat.id, Boolean.TRUE);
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
                        tk4.g(exc, true);
                        j = getMessagesStorage().A(nativeByteBuffer);
                        getConnectionsManager().sendRequest(tLMethod_messages_getPeerDialogs, new im7(this, j, chat, (byte) 13));
                    }
                    j = getMessagesStorage().A(nativeByteBuffer);
                }
                getConnectionsManager().sendRequest(tLMethod_messages_getPeerDialogs, new im7(this, j, chat, (byte) 13));
            }
        }
    }

    public final void q4(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.v4;
        Integer num = (Integer) hashMap.get(valueOf);
        if (num != null) {
            if (num.intValue() > 1) {
                hashMap.put(Long.valueOf(j), Integer.valueOf(num.intValue() - 1));
                return;
            }
            hashMap.remove(Long.valueOf(j));
            if (!v2((TLRPC.Dialog) this.W.f(j)) && l0()) {
                m5(null);
                getNotificationCenter().k(j38.R2, Long.valueOf(j));
            }
        }
    }

    public final boolean q5() {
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

    public final void r(TL_update.TL_updateWebBrowserException tL_updateWebBrowserException) {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        if (tL_webBrowserSettings == null) {
            return;
        }
        if (tL_updateWebBrowserException.delete) {
            if (the.a(tL_updateWebBrowserException.flags, 1)) {
                boolean z = tL_updateWebBrowserException.open_external_browser;
                TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = this.w5;
                if (z) {
                    k0(tL_webBrowserSettings2.external_exceptions, tL_updateWebBrowserException.exception);
                } else {
                    k0(tL_webBrowserSettings2.inapp_exceptions, tL_updateWebBrowserException.exception);
                }
            } else {
                k0(this.w5.external_exceptions, tL_updateWebBrowserException.exception);
                k0(this.w5.inapp_exceptions, tL_updateWebBrowserException.exception);
            }
        } else if (tL_updateWebBrowserException.open_external_browser) {
            ArrayList<TL_account.WebDomainException> arrayList = tL_webBrowserSettings.external_exceptions;
            TL_account.WebDomainException webDomainException = tL_updateWebBrowserException.exception;
            k0(arrayList, webDomainException);
            arrayList.add(webDomainException);
            k0(this.w5.inapp_exceptions, tL_updateWebBrowserException.exception);
        } else {
            ArrayList<TL_account.WebDomainException> arrayList2 = tL_webBrowserSettings.inapp_exceptions;
            TL_account.WebDomainException webDomainException2 = tL_updateWebBrowserException.exception;
            k0(arrayList2, webDomainException2);
            arrayList2.add(webDomainException2);
            k0(this.w5.external_exceptions, tL_updateWebBrowserException.exception);
        }
        j5(this.w5);
    }

    public final Runnable r0(long j, int i, eq7 eq7Var) {
        int i2;
        long j2;
        int i3;
        int i4;
        pq7 pq7Var;
        SharedPreferences sharedPreferences = v1(this.currentAccount).c4;
        if (i == 0) {
            i2 = sharedPreferences.getInt("diditem" + j, 0);
        } else {
            i2 = i;
        }
        int generateClassGuid = ConnectionsManager.generateClassGuid();
        if (km3.y(j)) {
            j2 = -j;
        } else {
            j2 = 0;
        }
        if (j2 != 0 && getMessagesController().N0(Long.valueOf(j2)) == null) {
            boolean[] zArr = new boolean[1];
            Runnable[] runnableArr = new Runnable[1];
            et7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ql7(this, zArr, messagesStorage, j2, runnableArr, j, i2, eq7Var));
            return new rl7(zArr, runnableArr, (byte) 0);
        }
        if (cn.S1()) {
            i3 = 30;
        } else {
            i3 = 20;
        }
        int i5 = i3;
        int i6 = i2;
        np7 np7Var = new np7(this, generateClassGuid, i5, i6, j, eq7Var);
        getNotificationCenter().a(np7Var, j38.G);
        getNotificationCenter().a(np7Var, j38.H);
        if (i6 != 0) {
            pq7Var = this;
            i4 = generateClassGuid;
            pq7Var.l3(j, 0L, true, i5, i6, 0, true, 0, i4, 3, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        } else {
            i4 = generateClassGuid;
            pq7Var = this;
            pq7Var.l3(j, 0L, true, i5, i6, 0, true, 0, i4, 2, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        }
        return new sl7(pq7Var, i4, (byte) 0);
    }

    public final TLRPC.InputUser r1(long j) {
        return t1(a2(Long.valueOf(j)));
    }

    public final boolean r2(long j, long j2) {
        return s2(j, j2, null);
    }

    public final void r3(TLRPC.InputPeer inputPeer, long j) {
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        if (inputPeer != null) {
            long m = km3.m(inputPeer);
            mv6 mv6Var = this.Y0;
            if (mv6Var.h(m) >= 0) {
                return;
            }
            mv6Var.k(m, Boolean.TRUE);
            if (g41.a) {
                tk4.b("load unknown dialog " + m);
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
                    tk4.g(exc, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j = getMessagesStorage().A(nativeByteBuffer);
                    getConnectionsManager().sendRequest(tLMethod_messages_getPeerDialogs, new pl7(this, j, m, (byte) 1));
                }
                j = getMessagesStorage().A(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(tLMethod_messages_getPeerDialogs, new pl7(this, j, m, (byte) 1));
        }
    }

    public final void r4(ArrayList arrayList, long j) {
        if (j != 0 || (arrayList != null && !arrayList.isEmpty())) {
            TLMethod_messages_getPeerDialogs tLMethod_messages_getPeerDialogs = new TLMethod_messages_getPeerDialogs();
            mv6 mv6Var = this.H4;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.InputPeer m1 = m1(((TLRPC.Dialog) arrayList.get(i)).id);
                    if (!(m1 instanceof TLRPC.TL_inputPeerChannel) || m1.access_hash != 0) {
                        TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                        tL_inputDialogPeer.peer = m1;
                        long m = km3.m(m1);
                        Long l = (Long) mv6Var.f(m);
                        if (l == null || System.currentTimeMillis() - l.longValue() > 240000) {
                            tLMethod_messages_getPeerDialogs.peers.add(tL_inputDialogPeer);
                            mv6Var.k(m, Long.valueOf(System.currentTimeMillis()));
                        }
                    }
                }
            } else {
                TLRPC.InputPeer m12 = m1(j);
                if (!(m12 instanceof TLRPC.TL_inputPeerChannel) || m12.access_hash != 0) {
                    TLRPC.TL_inputDialogPeer tL_inputDialogPeer2 = new TLRPC.TL_inputDialogPeer();
                    tL_inputDialogPeer2.peer = m12;
                    long m2 = km3.m(m12);
                    Long l2 = (Long) mv6Var.f(m2);
                    if (l2 == null || System.currentTimeMillis() - l2.longValue() > 240000) {
                        tLMethod_messages_getPeerDialogs.peers.add(tL_inputDialogPeer2);
                        mv6Var.k(m2, Long.valueOf(System.currentTimeMillis()));
                    }
                } else {
                    return;
                }
            }
            if (tLMethod_messages_getPeerDialogs.peers.isEmpty()) {
                return;
            }
            getConnectionsManager().sendRequest(tLMethod_messages_getPeerDialogs, new zk7(this, (byte) 23));
        }
    }

    public final boolean r5(TLRPC.User user) {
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

    public final void s(TL_update.TL_updateWebBrowserSettings tL_updateWebBrowserSettings) {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        if (tL_webBrowserSettings == null) {
            return;
        }
        tL_webBrowserSettings.open_external_browser = tL_updateWebBrowserSettings.open_external_browser;
        tL_webBrowserSettings.display_close_button = tL_updateWebBrowserSettings.display_close_button;
        j5(tL_webBrowserSettings);
    }

    public final TLRPC.InputUser s1(TLRPC.InputPeer inputPeer) {
        if (inputPeer == null) {
            return new TLRPC.TL_inputUserEmpty();
        }
        if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
            return new TLRPC.TL_inputUserSelf();
        }
        if (inputPeer.access_hash == 0) {
            TLRPC.User a2 = a2(Long.valueOf(inputPeer.user_id));
            if (a2.access_hash == 0 && a2.fromMessageDialogId != 0 && a2.fromMessageId != 0) {
                TLRPC.TL_inputUserFromMessage tL_inputUserFromMessage = new TLRPC.TL_inputUserFromMessage();
                tL_inputUserFromMessage.user_id = inputPeer.user_id;
                tL_inputUserFromMessage.peer = m1(a2.fromMessageDialogId);
                tL_inputUserFromMessage.msg_id = a2.fromMessageId;
                return tL_inputUserFromMessage;
            }
        }
        TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
        tL_inputUser.user_id = inputPeer.user_id;
        tL_inputUser.access_hash = inputPeer.access_hash;
        return tL_inputUser;
    }

    public final boolean s2(long j, long j2, TLRPC.Chat chat) {
        Boolean bool;
        StringBuilder sb = new StringBuilder("notify2_");
        boolean z = false;
        sb.append(h58.p(j, j2, false));
        String sb2 = sb.toString();
        SharedPreferences sharedPreferences = this.c4;
        int i = sharedPreferences.getInt(sb2, -1);
        if (i == -1) {
            if (chat != null) {
                if (hh2.T(chat) && !chat.megagroup) {
                    z = true;
                }
                bool = Boolean.valueOf(z);
            } else {
                bool = null;
            }
            Boolean bool2 = bool;
            if (j2 != 0) {
                return s2(j, 0L, chat);
            }
            return !getNotificationsController().x(j, bool2, false, false);
        } else if (i == 2) {
            return true;
        } else {
            if (i == 3) {
                if (sharedPreferences.getInt("notifyuntil_" + h58.p(j, j2, false), 0) >= getConnectionsManager().getCurrentTime()) {
                    return true;
                }
            }
            return false;
        }
    }

    public final void s3(int i, TLRPC.User user, boolean z) {
        et7 messagesStorage = getMessagesStorage();
        if (user == null) {
            messagesStorage.getClass();
        } else {
            messagesStorage.a.b(new mv1(messagesStorage, user, z, i, (byte) 9));
        }
    }

    public final void s4(TLRPC.InputPeer inputPeer, long j) {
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
                tk4.g(exc, true);
                j = getMessagesStorage().A(nativeByteBuffer);
                long j2 = j;
                TLMethod_messages_getUnreadMentions tLMethod_messages_getUnreadMentions = new TLMethod_messages_getUnreadMentions();
                tLMethod_messages_getUnreadMentions.peer = inputPeer;
                tLMethod_messages_getUnreadMentions.limit = 1;
                getConnectionsManager().sendRequest(tLMethod_messages_getUnreadMentions, new im7(this, inputPeer, j2, (byte) 10));
            }
            j = getMessagesStorage().A(nativeByteBuffer);
        }
        long j22 = j;
        TLMethod_messages_getUnreadMentions tLMethod_messages_getUnreadMentions2 = new TLMethod_messages_getUnreadMentions();
        tLMethod_messages_getUnreadMentions2.peer = inputPeer;
        tLMethod_messages_getUnreadMentions2.limit = 1;
        getConnectionsManager().sendRequest(tLMethod_messages_getUnreadMentions2, new im7(this, inputPeer, j22, (byte) 10));
    }

    public final void t(int i, int i2, long j, String str, boolean z) {
        String str2 = j + "_" + i;
        HashMap hashMap = this.q5;
        if (hashMap.containsKey(str2)) {
            return;
        }
        TLMethod_messages_toggleSuggestedPostApproval tLMethod_messages_toggleSuggestedPostApproval = new TLMethod_messages_toggleSuggestedPostApproval();
        tLMethod_messages_toggleSuggestedPostApproval.reject = z;
        tLMethod_messages_toggleSuggestedPostApproval.peer = getMessagesController().m1(j);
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

    public final TLRPC.InputUser t1(TLRPC.User user) {
        if (user == null) {
            return new TLRPC.TL_inputUserEmpty();
        }
        if (user.id == getUserConfig().e()) {
            return new TLRPC.TL_inputUserSelf();
        }
        if (user.access_hash == 0 && user.fromMessageDialogId != 0 && user.fromMessageId != 0) {
            TLRPC.TL_inputUserFromMessage tL_inputUserFromMessage = new TLRPC.TL_inputUserFromMessage();
            tL_inputUserFromMessage.user_id = user.id;
            tL_inputUserFromMessage.peer = m1(user.fromMessageDialogId);
            tL_inputUserFromMessage.msg_id = user.fromMessageId;
            return tL_inputUserFromMessage;
        }
        TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
        tL_inputUser.user_id = user.id;
        tL_inputUser.access_hash = user.access_hash;
        return tL_inputUser;
    }

    public final boolean t2(long j, long j2) {
        return this.c4.getBoolean("sound_enabled_" + h58.p(j, j2, false), true);
    }

    public final void t3() {
        cn.r(this.v5);
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        pp7 pp7Var = this.x5;
        if (tL_webBrowserSettings == null) {
            pp7Var.e(this.currentAccount, null, new yl7(this, (byte) 0));
        }
        pp7Var.d(this.currentAccount, null);
        pp7Var.c(this.currentAccount, null, new fp7(this, (byte) 2));
    }

    public final void t4(long j, HashMap hashMap, int i) {
        boolean z;
        HashMap hashMap2;
        mv6 mv6Var;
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
            mv6Var = this.E1;
        } else if (z2) {
            hashMap2 = this.F1;
            mv6Var = this.G1;
        } else {
            hashMap2 = this.B1;
            mv6Var = this.C1;
        }
        HashMap hashMap3 = hashMap2;
        mv6 mv6Var2 = mv6Var;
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
            getConnectionsManager().sendRequest(tLMethod_messages_getWebPagePreview, new od5(this, hashMap3, str, mv6Var2, j, i));
        }
    }

    public final void t5(long j, boolean z, boolean z2, boolean z3) {
        TLMethod_channels_toggleForum tLMethod_channels_toggleForum = new TLMethod_channels_toggleForum();
        tLMethod_channels_toggleForum.channel = i1(j);
        tLMethod_channels_toggleForum.enabled = z;
        tLMethod_channels_toggleForum.tabs = z2;
        tLMethod_channels_toggleForum.sidebar = z3;
        getConnectionsManager().sendRequest(tLMethod_channels_toggleForum, new zk7(this, (byte) 15), 64);
        getNotificationCenter().k(j38.A5, Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3));
    }

    public final void u(long j) {
        TLRPC.Chat N0;
        TLRPC.User user = null;
        if (j > 0) {
            TLRPC.User a2 = a2(Long.valueOf(j));
            if (a2 != null) {
                user = a2;
                N0 = null;
            } else {
                return;
            }
        } else {
            N0 = N0(Long.valueOf(-j));
            if (N0 == null) {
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
        getNotificationCenter().k(j38.i0, new Object[0]);
        TLMethod_contacts_block tLMethod_contacts_block = new TLMethod_contacts_block();
        if (user != null) {
            tLMethod_contacts_block.id = q1(user);
        } else {
            tLMethod_contacts_block.id = o1(N0);
        }
        getConnectionsManager().sendRequest(tLMethod_contacts_block, new lj2((byte) 0));
    }

    public final void u0(TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs) {
        TLRPC.InputPeer tL_inputPeerUser;
        int size = tL_messages_peerDialogs.dialogs.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.Dialog dialog = tL_messages_peerDialogs.dialogs.get(i2);
            if (dialog instanceof TLRPC.TL_dialogFolder) {
                TLRPC.TL_dialogFolder tL_dialogFolder = (TLRPC.TL_dialogFolder) dialog;
                long n = km3.n(dialog.peer);
                if (tL_dialogFolder.top_message != 0 && n != 0) {
                    int size2 = tL_messages_peerDialogs.messages.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        TLRPC.Message message = tL_messages_peerDialogs.messages.get(i3);
                        if (n == fi7.E0(message) && dialog.top_message == message.id) {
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
                            r3(tL_inputPeerUser, 0L);
                            return;
                        }
                    }
                    return;
                }
                tL_messages_peerDialogs.dialogs.remove(tL_dialogFolder);
            }
        }
    }

    public final boolean u2(long j) {
        if (j <= 0 || !yz6.w("dialog_bar_spam", j, this.c4, false)) {
            return false;
        }
        return true;
    }

    public final void u3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq7.u3():void");
    }

    public final void u4(ArrayList arrayList, long j) {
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

    public final void u5(long j, boolean z) {
        TLMethod_channels_togglePreHistoryHidden tLMethod_channels_togglePreHistoryHidden = new TLMethod_channels_togglePreHistoryHidden();
        tLMethod_channels_togglePreHistoryHidden.channel = i1(j);
        tLMethod_channels_togglePreHistoryHidden.enabled = z;
        getConnectionsManager().sendRequest(tLMethod_channels_togglePreHistoryHidden, new zk7(this, (byte) 10), 64);
    }

    public final qra v(long j) {
        ArrayList<TL_communities.CommunityPeer> arrayList;
        TLRPC.ChatFull O0 = O0(j);
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        if (O0 != null && (arrayList = O0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                i2++;
                TL_communities.CommunityPeer communityPeer2 = communityPeer;
                long n = km3.n(communityPeer2.peer);
                TLRPC.Chat N0 = N0(Long.valueOf(-n));
                TLRPC.User a2 = a2(Long.valueOf(n));
                if (N0 != null || a2 != null) {
                    arrayList2.add(new up7(N0, T0(n), a2, communityPeer2));
                }
            }
        }
        qra qraVar = new qra((byte) 9);
        ArrayList arrayList3 = (ArrayList) qraVar.d;
        ArrayList arrayList4 = (ArrayList) qraVar.e;
        ArrayList arrayList5 = (ArrayList) qraVar.c;
        ArrayList arrayList6 = (ArrayList) qraVar.b;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            up7 up7Var = (up7) obj;
            int c = zt2.c(up7Var.b, up7Var.d, up7Var.c, up7Var.a);
            if (c == 1) {
                arrayList6.add(up7Var);
            } else if (c == 2) {
                arrayList5.add(up7Var);
            } else if (c == 4) {
                arrayList4.add(up7Var);
            } else if (c == 3) {
                arrayList3.add(up7Var);
            }
        }
        en7 en7Var = this.A4;
        Collections.sort(arrayList6, en7Var);
        Collections.sort(arrayList5, en7Var);
        Collections.sort(arrayList3, en7Var);
        Collections.sort(arrayList4, en7Var);
        return qraVar;
    }

    public final boolean v0(vp7 vp7Var) {
        if (vp7Var != null) {
            if ((vp7Var.g & 64) == 0) {
                if (this.u4.contains(Integer.valueOf(vp7Var.a))) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean v2(TLRPC.Dialog dialog) {
        TLRPC.Chat chat;
        if (dialog != null) {
            if (!dialog.unread_mark) {
                boolean z = dialog instanceof TLRPC.TL_dialogCommunity;
                long j = dialog.id;
                if (z) {
                    on6 R0 = R0(-j);
                    if (R0.a > 0 || R0.b > 0) {
                    }
                } else {
                    if (j < 0) {
                        chat = N0(Long.valueOf(-j));
                    } else {
                        chat = null;
                    }
                    if (chat != null && (chat.forum || (chat.monoforum && hh2.A(this.currentAccount, chat, 24)))) {
                        long j2 = chat.id;
                        qjc qjcVar = this.m4;
                        if (qjcVar.m(j2) == null) {
                            if (dialog.unread_count > 0 || (dialog.unread_mentions_count > 0 && !chat.monoforum)) {
                            }
                        } else {
                            qjcVar.i(chat.id);
                            int[] iArr = qjc.w;
                            if (iArr[0] > 0 || (iArr[1] > 0 && !chat.monoforum)) {
                            }
                        }
                    } else if (dialog.unread_count > 0 || (dialog.unread_mentions_count > 0 && !hh2.p0(chat))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void v3(long r18, int r20, int r21, int r22, boolean r23, long r24, int r26, boolean r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq7.v3(long, int, int, int, boolean, long, int, boolean, int):void");
    }

    public final void v4(TLRPC.Dialog dialog) {
        if (dialog == null) {
            return;
        }
        long j = dialog.id;
        if (this.I.remove(dialog) && km3.x(dialog)) {
            Utilities.d.b(new nl7(this, j, (byte) 7));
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
            vp7[] vp7VarArr = this.Q;
            if (i >= vp7VarArr.length) {
                break;
            }
            vp7 vp7Var = vp7VarArr[i];
            if (vp7Var != null) {
                vp7Var.k.remove(dialog);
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
        w4(dialog);
    }

    public final void v5(final long j, final long j2, boolean z, boolean z2, final boolean z3, final Runnable runnable, final Runnable runnable2) {
        TLRPC.InputUser tL_inputUserEmpty;
        TLMethod_channels_toggleJoinRequest tLMethod_channels_toggleJoinRequest = new TLMethod_channels_toggleJoinRequest();
        tLMethod_channels_toggleJoinRequest.channel = i1(j);
        tLMethod_channels_toggleJoinRequest.enabled = z;
        tLMethod_channels_toggleJoinRequest.apply_to_invites = z2;
        if (z3) {
            if (j2 != 0) {
                tL_inputUserEmpty = r1(j2);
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
                    pq7 pq7Var = pq7.this;
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                    cn.h3(new wo7(pq7Var, z3, j, j2, (byte) 0), 100L);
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

    public final boolean w() {
        if (getUserConfig().a0 && !J3()) {
            return true;
        }
        return false;
    }

    public final ArrayList w0(ArrayList arrayList) {
        if (!R3()) {
            return arrayList;
        }
        int i = 0;
        while (i < arrayList.size()) {
            TLRPC.TL_messages_stickerSet x0 = v1(this.currentAccount).x0((TLRPC.TL_messages_stickerSet) arrayList.get(i));
            if (x0 == null) {
                arrayList.remove(i);
                i--;
            } else {
                arrayList.set(i, x0);
            }
            i++;
        }
        return arrayList;
    }

    public final int w1() {
        cx2 cx2Var;
        boolean p = getUserConfig().p();
        ht htVar = this.r4;
        if (p) {
            cx2Var = htVar.w0;
        } else {
            cx2Var = htVar.v0;
        }
        return cx2Var.f();
    }

    public final boolean w2(long j, boolean z) {
        ArrayList arrayList;
        if (z) {
            arrayList = this.u0;
        } else {
            arrayList = this.t0;
        }
        return arrayList.contains(Long.valueOf(j));
    }

    public final void w3(long j, TLRPC.InputPeer inputPeer, long j2) {
        pq7 pq7Var;
        long j3;
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        TLRPC.Dialog dialog = (TLRPC.Dialog) this.W.f(j);
        NativeByteBuffer nativeByteBuffer2 = null;
        if (dialog != null) {
            dialog.unread_mark = true;
            if (dialog.unread_count == 0) {
                pq7Var = this;
                j3 = j;
                pq7Var.s2(j3, 0L, null);
            } else {
                pq7Var = this;
                j3 = j;
            }
            pq7Var.getNotificationCenter().k(2, 256);
            pq7Var.getMessagesStorage().K1(j3, true);
            if (pq7Var.l0()) {
                pq7Var.m5(null);
                pq7Var.getNotificationCenter().k(j38.r, new Object[0]);
            }
        } else {
            pq7Var = this;
            j3 = j;
        }
        if (!km3.B(j3)) {
            TLMethod_messages_markDialogUnread tLMethod_messages_markDialogUnread = new TLMethod_messages_markDialogUnread();
            tLMethod_messages_markDialogUnread.unread = true;
            if (inputPeer == null) {
                inputPeer = pq7Var.m1(j3);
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
                        tk4.g(exc, true);
                        nativeByteBuffer = nativeByteBuffer2;
                        j2 = pq7Var.getMessagesStorage().A(nativeByteBuffer);
                        pq7Var.getConnectionsManager().sendRequest(tLMethod_messages_markDialogUnread, new wk7(pq7Var, j2, (byte) 8));
                    }
                    j2 = pq7Var.getMessagesStorage().A(nativeByteBuffer);
                }
                pq7Var.getConnectionsManager().sendRequest(tLMethod_messages_markDialogUnread, new wk7(pq7Var, j2, (byte) 8));
            }
        }
    }

    public final void w4(TLRPC.Dialog dialog) {
        ArrayList arrayList;
        ArrayList arrayList2;
        long j = dialog.id;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        mv6 mv6Var = this.x;
        if (i > 0) {
            TLRPC.User a2 = a2(Long.valueOf(j));
            if (a2 != null) {
                long j2 = a2.linked_community_id;
                if (j2 != 0 && (arrayList2 = (ArrayList) mv6Var.f(j2)) != null) {
                    arrayList2.remove(dialog);
                    return;
                }
                return;
            }
            return;
        }
        TLRPC.Chat N0 = N0(Long.valueOf(-j));
        if (N0 != null) {
            long j3 = N0.linked_community_id;
            if (j3 != 0 && (arrayList = (ArrayList) mv6Var.f(j3)) != null) {
                arrayList.remove(dialog);
            }
        }
    }

    public final void w5(long j, int i, boolean z, it2 it2Var) {
        TLMethod_messages_toggleNoForwards tLMethod_messages_toggleNoForwards = new TLMethod_messages_toggleNoForwards();
        tLMethod_messages_toggleNoForwards.peer = m1(j);
        tLMethod_messages_toggleNoForwards.enabled = z;
        if (i > 0) {
            tLMethod_messages_toggleNoForwards.request_msg_id = i;
            tLMethod_messages_toggleNoForwards.flags |= 1;
        }
        getConnectionsManager().sendRequestTyped(tLMethod_messages_toggleNoForwards, null, new nn7(this, it2Var, (byte) 0), 64);
    }

    public final boolean x(TLRPC.Dialog dialog) {
        if (dialog != null) {
            if (!km3.B(dialog.id)) {
                boolean x = km3.x(dialog);
                long j = dialog.id;
                if (x) {
                    TLRPC.Chat N0 = N0(Long.valueOf(-j));
                    if (!hh2.X(this.currentAccount, N0)) {
                        if (N0 != null && N0.megagroup) {
                            if (N0.gigagroup && !hh2.N(N0)) {
                                return false;
                            }
                            return true;
                        } else if (!hh2.N(N0) || !hh2.w(5, N0)) {
                            return false;
                        } else {
                            return true;
                        }
                    }
                    return false;
                } else if (j > 0) {
                    if (hh2.v0(this.currentAccount, a2(Long.valueOf(j)))) {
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

    public final TLRPC.TL_messages_stickerSet x0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        if (R3() && tL_messages_stickerSet != null) {
            int i = 0;
            for (int i2 = 0; i2 < tL_messages_stickerSet.documents.size(); i2++) {
                try {
                    if (fi7.i4(tL_messages_stickerSet.documents.get(i2))) {
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_messages_stickerSet.getObjectSize());
                        tL_messages_stickerSet.serializeToStream(nativeByteBuffer);
                        nativeByteBuffer.position(0);
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = new TLRPC.TL_messages_stickerSet();
                        nativeByteBuffer.readInt32(true);
                        tL_messages_stickerSet2.readParams(nativeByteBuffer, true);
                        nativeByteBuffer.reuse();
                        while (i < tL_messages_stickerSet2.documents.size()) {
                            try {
                                if (fi7.i4(tL_messages_stickerSet2.documents.get(i))) {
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

    public final TLRPC.Chat x1(long j) {
        TLRPC.Chat N0;
        TLRPC.Chat N02;
        TLRPC.Chat N03 = N0(Long.valueOf(j));
        if (N03 != null && (N02 = N0(Long.valueOf(N03.linked_monoforum_id))) != null) {
            return N02;
        }
        Long l = (Long) this.f.get(Long.valueOf(j));
        if (l != null && (N0 = N0(l)) != null) {
            return N0;
        }
        return null;
    }

    public final boolean x2(vp7 vp7Var) {
        if (vp7Var != null && (vp7Var.g & 64) == 0) {
            if (this.u4.contains(Integer.valueOf(vp7Var.a))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void x3(ArrayList arrayList, long j) {
        ArrayList arrayList2 = (ArrayList) this.X.f(j);
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                fi7 fi7Var = (fi7) arrayList2.get(i);
                if (fi7Var != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        } else if (fi7Var.i1() == ((Integer) arrayList.get(i2)).intValue()) {
                            fi7Var.Z = true;
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
    }

    public final void x4(vp7 vp7Var) {
        this.L0.remove(vp7Var);
        this.O0.remove(vp7Var.a);
        Integer valueOf = Integer.valueOf(vp7Var.a);
        HashSet hashSet = this.u4;
        if (hashSet.remove(valueOf)) {
            P4();
        }
        if (hashSet.contains(0)) {
            m5(null);
        }
        getNotificationCenter().k(j38.P2, new Object[0]);
    }

    public final void x5(long j, boolean z) {
        TLMethod_communities_toggleCommunityCollapsedInDialogs tLMethod_communities_toggleCommunityCollapsedInDialogs = new TLMethod_communities_toggleCommunityCollapsedInDialogs();
        tLMethod_communities_toggleCommunityCollapsedInDialogs.community = i1(j);
        tLMethod_communities_toggleCommunityCollapsedInDialogs.collapsed = z;
        TLRPC.Chat N0 = N0(Long.valueOf(j));
        if (N0 != null) {
            N0.collapsed_in_dialogs = z;
            f4(N0, true);
            m5(null);
            getNotificationCenter().k(j38.c6, Long.valueOf(j), Boolean.valueOf(z));
            getNotificationCenter().k(j38.r, new Object[0]);
        }
        getConnectionsManager().sendRequestTypedAndProcessUpdates(tLMethod_communities_toggleCommunityCollapsedInDialogs, new oc((byte) 0), new os0((byte) 2));
    }

    public final void y(long j, int i, long j2) {
        mv6 mv6Var;
        mv6 mv6Var2;
        if (i >= 0) {
            mv6[] mv6VarArr = this.e0;
            if (i < mv6VarArr.length && (mv6Var = mv6VarArr[i]) != null && (mv6Var2 = (mv6) mv6Var.f(j)) != null) {
                mv6Var2.l(j2);
                if (mv6Var2.m() == 0) {
                    mv6Var.l(j);
                }
            }
        }
    }

    public final void y1(final long j, final long j2, final int i, final boolean z, final oy2 oy2Var) {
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
                throw new UnsupportedOperationException("Method not decompiled: defpackage.mn7.run():void");
            }
        });
    }

    public final boolean y2(long j) {
        if (j < 0) {
            TLRPC.Chat N0 = N0(Long.valueOf(-j));
            if (N0 != null && N0.forum) {
                return true;
            }
            return false;
        }
        return uwc.w(a2(Long.valueOf(j)));
    }

    public final void y3(long j) {
        SharedPreferences.Editor edit = this.c4.edit();
        edit.putBoolean("dialog_bar_replied" + j, true).apply();
        cn.g3(new nl7(this, j, (byte) 8));
    }

    public final void y4(int i) {
        long j = i | 2305843009213693952L;
        mv6 mv6Var = this.W;
        TLRPC.Dialog dialog = (TLRPC.Dialog) mv6Var.f(j);
        if (dialog == null) {
            return;
        }
        mv6Var.l(j);
        this.y.remove(dialog);
        m5(null);
        getNotificationCenter().k(j38.r, new Object[0]);
        getNotificationCenter().k(j38.f0, Integer.valueOf(i));
    }

    public final void y5(Runnable runnable, long j) {
        TLRPC.Chat N0;
        TLMethod_contacts_unblock tLMethod_contacts_unblock = new TLMethod_contacts_unblock();
        TLRPC.User user = null;
        if (j > 0) {
            TLRPC.User a2 = a2(Long.valueOf(j));
            if (a2 != null) {
                user = a2;
                N0 = null;
            } else {
                return;
            }
        } else {
            N0 = N0(Long.valueOf(-j));
            if (N0 == null) {
                return;
            }
        }
        this.D0--;
        this.C0.delete(j);
        if (user != null) {
            tLMethod_contacts_unblock.id = q1(user);
        } else {
            tLMethod_contacts_unblock.id = o1(N0);
        }
        getNotificationCenter().k(j38.i0, new Object[0]);
        getConnectionsManager().sendRequest(tLMethod_contacts_unblock, new uk5(runnable, (byte) 9));
    }

    public final void z(long j, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, rb5 rb5Var) {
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
        if (hh2.S(this.currentAccount, j)) {
            TLMethod_channels_editPhoto tLMethod_channels_editPhoto = new TLMethod_channels_editPhoto();
            tLMethod_channels_editPhoto.channel = i1(j);
            tLMethod_channels_editPhoto.photo = inputChatPhoto;
            tLMethod_messages_editChatPhoto = tLMethod_channels_editPhoto;
        } else {
            TLMethod_messages_editChatPhoto tLMethod_messages_editChatPhoto2 = new TLMethod_messages_editChatPhoto();
            tLMethod_messages_editChatPhoto2.chat_id = j;
            tLMethod_messages_editChatPhoto2.photo = inputChatPhoto;
            tLMethod_messages_editChatPhoto = tLMethod_messages_editChatPhoto2;
        }
        getConnectionsManager().sendRequest(tLMethod_messages_editChatPhoto, new on7(this, tL_inputChatPhoto, fileLocation, fileLocation2, str, j, rb5Var), 64);
    }

    public final boolean z2(fi7 fi7Var) {
        if (fi7Var != null && y2(fi7.E0(fi7Var.k))) {
            return true;
        }
        return false;
    }

    public final void z3(long j, int i, long j2) {
        et7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new wr7(messagesStorage, i, -j, j2, (byte) 0));
        if (j != 0) {
            TLMethod_channels_readMessageContents tLMethod_channels_readMessageContents = new TLMethod_channels_readMessageContents();
            tLMethod_channels_readMessageContents.channel = i1(j);
            tLMethod_channels_readMessageContents.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(tLMethod_channels_readMessageContents, new lj2((byte) 0));
            return;
        }
        TLMethod_messages_readMessageContents tLMethod_messages_readMessageContents = new TLMethod_messages_readMessageContents();
        tLMethod_messages_readMessageContents.id.add(Integer.valueOf(i));
        getConnectionsManager().sendRequest(tLMethod_messages_readMessageContents, new zk7(this, (byte) 14));
    }

    public final void z4() {
        TLRPC.Dialog dialog = this.v2;
        if (dialog == null) {
            return;
        }
        long j = dialog.id;
        if (j < 0) {
            TLRPC.Chat N0 = N0(Long.valueOf(-j));
            if (hh2.r0(N0) || N0.restricted) {
                v4(this.v2);
            }
        } else {
            v4(dialog);
        }
        this.v2 = null;
        m5(null);
        getNotificationCenter().k(j38.r, new Object[0]);
    }

    public final void z5(long j, TLRPC.EmojiStatus emojiStatus, TL_stars.TL_starGiftUnique tL_starGiftUnique, bj8 bj8Var) {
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
        if ((emojiStatus instanceof TLRPC.TL_inputEmojiStatusCollectible) && j19.B(tL_starGiftUnique)) {
            emojiStatus2 = p0(tL_starGiftUnique);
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
                getNotificationCenter().k(j38.v5, f);
                tLMethod_channels_updateEmojiStatus = tLMethod_account_updateEmojiStatus;
            }
        } else {
            TLMethod_channels_updateEmojiStatus tLMethod_channels_updateEmojiStatus2 = new TLMethod_channels_updateEmojiStatus();
            long j2 = -j;
            tLMethod_channels_updateEmojiStatus2.channel = i1(j2);
            tLMethod_channels_updateEmojiStatus2.emoji_status = emojiStatus;
            TLRPC.Chat N0 = N0(Long.valueOf(j2));
            tLMethod_channels_updateEmojiStatus = tLMethod_channels_updateEmojiStatus2;
            if (N0 != null) {
                N0.flags |= 512;
                N0.emoji_status = emojiStatus2;
                f4(N0, true);
                tLMethod_channels_updateEmojiStatus = tLMethod_channels_updateEmojiStatus2;
            }
        }
        getMessagesController().C5(j, emojiStatus2);
        getNotificationCenter().k(2, 524288);
        getConnectionsManager().sendRequest(tLMethod_channels_updateEmojiStatus, new cm1(this, z, bj8Var, (byte) 9));
    }
}
