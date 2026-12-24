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
public final class pk7 extends zg0 implements tw7 {
    public static volatile long u5 = 0;
    public static volatile long v5 = 0;
    public static final int w5 = 1050111;
    public static final int x5 = 31;
    public static volatile pk7[] y5 = new pk7[4];
    public static final Object[] z5 = new Object[4];
    public int A0;
    public final HashMap A1;
    public int A2;
    public ArrayList A3;
    public int A4;
    public boolean B0;
    public final kp6 B1;
    public int B2;
    public HashSet B3;
    public final cg7 B4;
    public final kp6 C0;
    public final HashMap C1;
    public final ft6 C2;
    public String C3;
    public final cg7 C4;
    public final kp6 D0;
    public final kp6 D1;
    public final cg7 D2;
    public HashMap D3;
    public final kp6 D4;
    public final ArrayList E;
    public int E0;
    public final kp6 E1;
    public long E2;
    public HashMap E3;
    public final kp6 E4;
    public final ArrayList F;
    public long F0;
    public final kp6 F1;
    public int F2;
    public boolean F3;
    public long F4;
    public final ArrayList G;
    public final SparseIntArray G0;
    public final kp6 G1;
    public byte G2;
    public boolean G3;
    public final Set G4;
    public final ArrayList H;
    public final SparseIntArray H0;
    public final kp6 H1;
    public boolean H2;
    public gk7 H3;
    public final boolean H4;
    public final ArrayList I;
    public ArrayList I0;
    public final kp6 I1;
    public String I2;
    public gk7 I3;
    public final byte I4;
    public final ArrayList J;
    public ArrayList J0;
    public final kp6 J1;
    public final kp6 J2;
    public int J3;
    public final byte J4;
    public final ArrayList K;
    public final ArrayList K0;
    public final ArrayList K1;
    public final HashMap K2;
    public int K3;
    public ArrayList K4;
    public final ArrayList L;
    public final SparseArray L0;
    public final kp6 L1;
    public String L2;
    public int L3;
    public final LongSparseIntArray L4;
    public final ArrayList M;
    public boolean M0;
    public final ArrayList M1;
    public j0c M2;
    public Set M3;
    public final LongSparseIntArray M4;
    public final vj7[] N;
    public boolean N0;
    public final HashMap N1;
    public loc N2;
    public Set N3;
    public final LongSparseIntArray N4;
    public int O;
    public final ArrayList O0;
    public boolean O1;
    public final mj7 O2;
    public long O3;
    public final kp6 O4;
    public boolean P;
    public final kp6 P0;
    public int P1;
    public String P2;
    public Set P3;
    public final HashSet P4;
    public final SparseArray Q;
    public final LongSparseLongArray Q0;
    public kp6 Q1;
    public int Q2;
    public long Q3;
    public boolean Q4;
    public final ConcurrentHashMap R;
    public final LongSparseIntArray R0;
    public kp6 R1;
    public final byte R2;
    public Long R3;
    public TLRPC.TL_exportedContactToken R4;
    public final ConcurrentHashMap S;
    public final kp6 S0;
    public ai7 S1;
    public int S2;
    public boolean S3;
    public HashMap S4;
    public final kp6 T;
    public final kp6 T0;
    public boolean T1;
    public int T2;
    public boolean T3;
    public HashSet T4;
    public final kp6 U;
    public final kp6 U0;
    public final SparseIntArray U1;
    public int U2;
    public String U3;
    public kp6 U4;
    public final kp6 V;
    public final kp6 V0;
    public final SparseBooleanArray V1;
    public int V2;
    public HashSet V3;
    public boolean V4;
    public final LongSparseIntArray W;
    public final kp6 W0;
    public final SparseBooleanArray W1;
    public int W2;
    public int[] W3;
    public boolean W4;
    public final SparseArray X;
    public final ArrayList X0;
    public final SparseBooleanArray X1;
    public boolean X2;
    public long[] X3;
    public final kp6 X4;
    public final ConcurrentHashMap Y;
    public final ArrayList Y0;
    public boolean Y1;
    public int Y2;
    public int[][] Y3;
    public final HashSet Y4;
    public kp6 Z;
    public final ArrayList Z0;
    public boolean Z1;
    public final int Z2;
    public final SharedPreferences Z3;
    public final cg7 Z4;
    public int a;
    public kp6 a0;
    public long a1;
    public boolean a2;
    public final int a3;
    public final SharedPreferences a4;
    public boolean a5;
    public final ConcurrentHashMap b;
    public final kp6[] b0;
    public long b1;
    public boolean b2;
    public int b3;
    public final SharedPreferences b4;
    public TLRPC.messages_AvailableEffects b5;
    public final ConcurrentHashMap c;
    public final ConcurrentHashMap c0;
    public long c1;
    public boolean c2;
    public int c3;
    public volatile boolean c4;
    public final oj7 c5;
    public final ConcurrentHashMap d;
    public final LongSparseIntArray d0;
    public final kp6 d1;
    public boolean d2;
    public int d3;
    public int d4;
    public boolean d5;
    public final ConcurrentHashMap e;
    public int e0;
    public final kp6 e1;
    public boolean e2;
    public int e3;
    public tw2 e4;
    public ArrayList e5;
    public final ConcurrentHashMap f;
    public final SparseArray f0;
    public final kp6 f1;
    public long f2;
    public final int f3;
    public long f4;
    public long f5;
    public yhb g0;
    public final kp6 g1;
    public boolean g2;
    public final int g3;
    public long g4;
    public TL_account.contentSettings g5;
    public final HashMap h;
    public h4a h0;
    public VoIPDebugToSend h1;
    public TLRPC.TL_messages_peerDialogs h2;
    public int h3;
    public cg7 h4;
    public boolean h5;
    public rlc i0;
    public final kp6 i1;
    public TLRPC.messages_Dialogs i2;
    public int i3;
    public final ConcurrentHashMap i4;
    public final HashSet i5;
    public boolean j0;
    public final HashSet j1;
    public final SparseIntArray j2;
    public int j3;
    public final sbc j4;
    public final HashSet j5;
    public gi1 k0;
    public final LongSparseLongArray k1;
    public ArrayList k2;
    public String k3;
    public final f71 k4;
    public final cg7 k5;
    public boolean l0;
    public final ConcurrentHashMap l1;
    public TLRPC.WebPage l2;
    public int l3;
    public final aic l4;
    public final LongSparseArray l5;
    public final kp6 m0;
    public final int m1;
    public int m2;
    public int m3;
    public uc m4;
    public final HashMap m5;
    public final ArrayList n;
    public final ArrayList n0;
    public final HashSet n1;
    public boolean n2;
    public boolean n3;
    public final gs n4;
    public jk7 n5;
    public final ArrayList o0;
    public final HashSet o1;
    public int o2;
    public boolean o3;
    public boolean o4;
    public boolean o5;
    public final ArrayList p0;
    public final HashSet p1;
    public boolean p2;
    public boolean p3;
    public final SparseArray p4;
    public ArrayList p5;
    public final ArrayList q0;
    public final HashSet q1;
    public int q2;
    public volatile boolean q3;
    public final HashSet q4;
    public TLRPC.EmojiGameInfo q5;
    public final kp6 r;
    public final ArrayList r0;
    public final LongSparseLongArray r1;
    public int r2;
    public String r3;
    public final HashMap r4;
    public final cg7 r5;
    public final ArrayList s;
    public final LongSparseIntArray s0;
    public final kp6 s1;
    public TLRPC.Dialog s2;
    public String s3;
    public final ArrayList s4;
    public TL_account.TL_webBrowserSettings s5;
    public final kp6 t0;
    public final LongSparseIntArray t1;
    public boolean t2;
    public String t3;
    public vj7 t4;
    public final pj7 t5;
    public final LongSparseIntArray u0;
    public final SparseIntArray u1;
    public long u2;
    public int u3;
    public final eh7 u4;
    public final kp6 v0;
    public final kp6 v1;
    public int v2;
    public String v3;
    public final eh7 v4;
    public final SparseArray w;
    public final kp6 w0;
    public final kp6 w1;
    public String w2;
    public String w3;
    public final eh7 w4;
    public final kp6 x;
    public final kp6 x0;
    public final kp6 x1;
    public String x2;
    public Set x3;
    public final ig6 x4;
    public final ArrayList y;
    public boolean y0;
    public final HashMap y1;
    public String y2;
    public Set y3;
    public r71 y4;
    public final LongSparseIntArray z0;
    public final kp6 z1;
    public boolean z2;
    public TLRPC.TL_pendingSuggestion z3;
    public int z4;

    static {
        for (int i = 0; i < 4; i++) {
            z5[i] = new Object();
        }
    }

    public pk7(int i) {
        super(i);
        SharedPreferences o;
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
        this.r = new kp6();
        this.s = new ArrayList();
        this.w = new SparseArray();
        this.x = new kp6();
        this.y = new ArrayList();
        this.E = new ArrayList();
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.N = new vj7[2];
        this.O = Integer.MAX_VALUE;
        this.Q = new SparseArray();
        this.R = new ConcurrentHashMap(100, 1.0f, 2);
        this.S = new ConcurrentHashMap(100, 1.0f, 2);
        this.T = new kp6();
        this.U = new kp6();
        this.V = new kp6();
        this.W = new LongSparseIntArray();
        this.X = new SparseArray();
        this.Y = new ConcurrentHashMap(20, 1.0f, 2);
        this.Z = new kp6();
        this.a0 = new kp6();
        this.b0 = new kp6[12];
        this.c0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.d0 = new LongSparseIntArray();
        this.f0 = new SparseArray();
        this.m0 = new kp6();
        this.n0 = new ArrayList();
        this.o0 = new ArrayList();
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new ArrayList();
        this.s0 = new LongSparseIntArray();
        this.t0 = new kp6();
        this.u0 = new LongSparseIntArray();
        this.v0 = new kp6();
        this.w0 = new kp6();
        this.x0 = new kp6();
        this.y0 = false;
        this.z0 = new LongSparseIntArray();
        this.A0 = -1;
        this.C0 = new kp6();
        this.D0 = new kp6();
        this.G0 = new SparseIntArray();
        this.H0 = new SparseIntArray();
        this.I0 = new ArrayList();
        this.J0 = null;
        this.K0 = new ArrayList();
        this.L0 = new SparseArray();
        this.O0 = new ArrayList();
        this.P0 = new kp6();
        this.Q0 = new LongSparseLongArray();
        this.R0 = new LongSparseIntArray();
        this.S0 = new kp6();
        this.T0 = new kp6();
        this.U0 = new kp6();
        this.V0 = new kp6();
        this.W0 = new kp6();
        this.X0 = new ArrayList();
        this.Y0 = new ArrayList();
        this.Z0 = new ArrayList();
        this.d1 = new kp6();
        this.e1 = new kp6();
        this.f1 = new kp6();
        this.g1 = new kp6();
        this.i1 = new kp6();
        this.j1 = new HashSet();
        this.k1 = new LongSparseLongArray();
        this.l1 = new ConcurrentHashMap();
        this.m1 = ConnectionsManager.generateClassGuid();
        this.n1 = new HashSet();
        this.o1 = new HashSet();
        this.p1 = new HashSet();
        this.q1 = new HashSet();
        this.r1 = new LongSparseLongArray();
        this.s1 = new kp6();
        this.t1 = new LongSparseIntArray();
        this.u1 = new SparseIntArray();
        this.v1 = new kp6();
        this.w1 = new kp6();
        this.x1 = new kp6();
        this.y1 = new HashMap();
        this.z1 = new kp6();
        this.A1 = new HashMap();
        this.B1 = new kp6();
        this.C1 = new HashMap();
        this.D1 = new kp6();
        this.E1 = new kp6();
        this.F1 = new kp6();
        this.G1 = new kp6();
        this.H1 = new kp6();
        this.I1 = new kp6();
        this.J1 = new kp6();
        this.K1 = new ArrayList();
        this.L1 = new kp6();
        this.M1 = new ArrayList();
        this.N1 = new HashMap();
        this.U1 = new SparseIntArray();
        this.V1 = new SparseBooleanArray();
        this.W1 = new SparseBooleanArray();
        this.X1 = new SparseBooleanArray();
        this.b2 = true;
        this.j2 = new SparseIntArray();
        this.k2 = new ArrayList();
        this.C2 = new ft6((byte) 3);
        this.D2 = new cg7(this, (byte) 12);
        this.J2 = new kp6();
        this.K2 = new HashMap();
        this.O2 = new mj7(this);
        this.R2 = (byte) 100;
        this.q3 = true;
        this.A3 = new ArrayList();
        this.D3 = new HashMap();
        this.E3 = new HashMap();
        this.P3 = new HashSet();
        this.i4 = new ConcurrentHashMap();
        this.n4 = new gs(this.currentAccount);
        this.p4 = new SparseArray();
        HashSet hashSet = new HashSet();
        this.q4 = hashSet;
        this.r4 = new HashMap();
        this.s4 = new ArrayList();
        this.u4 = new eh7(this, (byte) 0);
        this.v4 = new eh7(this, (byte) 1);
        this.w4 = new eh7(this, (byte) 2);
        this.x4 = new ig6(this, (byte) 19);
        this.B4 = new cg7(this, (byte) 15);
        this.C4 = new cg7(this, (byte) 22);
        this.D4 = new kp6();
        this.E4 = new kp6();
        this.G4 = DesugarCollections.synchronizedSet(new HashSet());
        this.H4 = true;
        this.I4 = (byte) 2;
        this.J4 = (byte) 3;
        this.K4 = new ArrayList();
        this.L4 = new LongSparseIntArray();
        this.M4 = new LongSparseIntArray();
        this.N4 = new LongSparseIntArray();
        this.O4 = new kp6();
        this.P4 = new HashSet();
        this.X4 = new kp6();
        this.Y4 = new HashSet();
        this.Z4 = new cg7(this, (byte) 25);
        this.c5 = new oj7(this);
        this.i5 = new HashSet();
        this.j5 = new HashSet();
        this.k5 = new cg7(this, (byte) 26);
        this.l5 = new LongSparseArray();
        this.m5 = new HashMap();
        this.r5 = new cg7(this, (byte) 7);
        this.t5 = new pj7(this);
        fu5.z();
        getMessagesStorage();
        getLocationController();
        bm.g3(new cg7(this, (byte) 8));
        h();
        if (this.currentAccount == 0) {
            this.Z3 = a.b.getSharedPreferences("Notifications", 0);
            o = a.b.getSharedPreferences("mainconfig", 0);
            this.a4 = o;
            this.b4 = a.b.getSharedPreferences("emoji", 0);
        } else {
            this.Z3 = xr1.o(new StringBuilder("Notifications"), this.currentAccount, a.b, 0);
            o = xr1.o(new StringBuilder("mainconfig"), this.currentAccount, a.b, 0);
            this.a4 = o;
            this.b4 = xr1.o(new StringBuilder("emoji"), this.currentAccount, a.b, 0);
        }
        System.currentTimeMillis();
        this.F3 = o.getBoolean("remoteConfigLoaded", false);
        this.G3 = o.getBoolean("fpnvAllowed", false);
        this.B2 = o.getInt("secretWebpage2", 2);
        this.Q2 = o.getInt("maxGroupCount", 200);
        this.S2 = o.getInt("maxMegagroupCount", 10000);
        this.a3 = o.getInt("maxRecentGifsCount", 200);
        this.Y2 = o.getInt("maxRecentStickersCount", 30);
        this.Z2 = o.getInt("maxFaveStickersCount", 5);
        this.T2 = o.getInt("maxEditTime", 3600);
        this.U2 = o.getInt("ratingDecay", 2419200);
        this.P2 = o.getString("linkPrefix", "t.me");
        hashSet.clear();
        String string = o.getString("unreadOnlyFilters", null);
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split(",")) {
                try {
                    hashSet.add(Integer.valueOf(Integer.parseInt(str)));
                } catch (NumberFormatException unused) {
                }
            }
        }
        this.b3 = this.a4.getInt("callReceiveTimeout", 20000);
        this.c3 = this.a4.getInt("callRingTimeout", 90000);
        this.d3 = this.a4.getInt("callConnectTimeout", 30000);
        this.e3 = this.a4.getInt("callPacketTimeout", 10000);
        this.j3 = this.a4.getInt("updateCheckDelay", 86400);
        this.f3 = this.a4.getInt("maxFolderPinnedDialogsCountDefault", 100);
        this.g3 = this.a4.getInt("maxFolderPinnedDialogsCountPremium", 100);
        this.l3 = this.a4.getInt("maxMessageLength", 4096);
        this.m3 = this.a4.getInt("maxCaptionLength", 1024);
        this.h3 = this.a4.getInt("mapProvider", 0);
        this.i3 = this.a4.getInt("availableMapProviders", 3);
        this.k3 = this.a4.getString("pk", null);
        this.w3 = this.a4.getString("installReferer", null);
        this.V2 = this.a4.getInt("revokeTimeLimit", Integer.MAX_VALUE);
        this.W2 = this.a4.getInt("revokeTimePmLimit", Integer.MAX_VALUE);
        this.X2 = this.a4.getBoolean("canRevokePmInbox", this.X2);
        this.o3 = this.a4.getBoolean("preloadFeaturedStickers", false);
        this.u2 = this.a4.getLong("proxy_dialog", 0L);
        this.o2 = this.a4.getInt("nextPromoInfoCheckTime", 0);
        this.v2 = this.a4.getInt("promo_dialog_type", 0);
        this.w2 = this.a4.getString("promo_psa_message", null);
        this.x2 = this.a4.getString("promo_psa_type", null);
        this.y2 = this.a4.getString("proxyDialogAddress", null);
        this.r3 = this.a4.getString("gifSearchBot", "gif");
        this.s3 = this.a4.getString("imageSearchBot", "pic");
        this.n3 = this.a4.getBoolean("blockedCountry", false);
        this.v3 = this.a4.getString("suggestedLangCode", "en");
        this.p3 = this.a4.getBoolean("showFiltersTooltip", false);
        this.q3 = this.a4.getBoolean("databaseMigrationEnabled", true);
        this.x3 = this.a4.getStringSet("pendingSuggestions", null);
        this.y3 = this.a4.getStringSet("dismissedSuggestions", null);
        this.d4 = this.a4.getInt("transcribeButtonPressed", 0);
        this.O3 = this.a4.getLong("telegramAntispamUserId", -1L);
        if (ConnectionsManager.native_isTestBackend(this.currentAccount) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.V3 = (HashSet) Collection.EL.stream(this.a4.getStringSet("whitelistedBots", new HashSet())).map(new h10((byte) 11)).collect(Collectors.toCollection(new en1((byte) 1)));
        String string2 = this.a4.getString("starsGroupcallMessageLimits", null);
        if (string2 != null && string2.length() != 0) {
            try {
                a = DesugarArrays.stream(string2.split(",")).mapToInt(new hn((byte) 8)).toArray();
            } catch (Exception e) {
                zf4.g(e, true);
                a = bn5.a();
            }
        } else {
            a = bn5.a();
        }
        this.W3 = a;
        this.U3 = this.a4.getString("storiesPosting", "enabled");
        this.H3 = gk7.b(0, this.a4.getString("peerColors", ""));
        this.I3 = gk7.b(1, this.a4.getString("profilePeerColors", ""));
        SharedPreferences sharedPreferences = this.a4;
        boolean z2 = l21.a;
        int i3 = sharedPreferences.getInt("transcribeAudioTrialWeeklyNumber", 0);
        this.J3 = i3;
        this.L3 = this.a4.getInt("transcribeAudioTrialCurrentNumber", i3);
        this.K3 = this.a4.getInt("transcribeAudioTrialCooldownUntil", 0);
        this.T3 = this.a4.getBoolean("storyQualityFull", true);
        this.S3 = this.a4.getBoolean("savedViewAsChats", false);
        this.o4 = this.a4.getBoolean("folderTags", false);
        this.M3 = this.a4.getStringSet("webAppAllowedProtocols", new HashSet(Arrays.asList("http", "https")));
        this.N3 = this.a4.getStringSet("ignoreRestrictionReasons", new HashSet(Arrays.asList(new String[0])));
        this.P3 = this.a4.getStringSet("starrefStartParamPrefixes", new HashSet(Arrays.asList("_tgr_")));
        this.Q3 = this.a4.getLong("paidReactionsAnonymousTime", 0L);
        this.X3 = DesugarArrays.stream(this.a4.getString("tonStakediceStakeSuggestedAmounts", "100000000,1000000000,2000000000,5000000000,10000000000,20000000000").split(",")).mapToLong(new zh((byte) 1)).toArray();
        this.Y3 = (int[][]) DesugarArrays.stream(this.a4.getString("stargiftsCraftAttributesPermilles", "90,,80,200,,70,190,460,,60,180,450,1000").split(",,")).map(new h10((byte) 12)).toArray(new xf7((byte) 0));
        gs gsVar = this.n4;
        SharedPreferences sharedPreferences2 = this.a4;
        gsVar.getClass();
        String[] strArr = gs.V3;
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
        for (mu2 mu2Var : gsVar.a.a.values()) {
            mu2Var.d(sharedPreferences2);
        }
        this.n4.Q0.a(new cg7(this, (byte) 0));
        this.n4.I1.a(new cg7(this, (byte) 1));
        cg7 cg7Var = new cg7(this, (byte) 11);
        this.n4.N3.a(cg7Var);
        this.n4.O3.a(cg7Var);
        this.n4.P3.a(new ft6((byte) 4));
        this.n4.H0.a(new cg7(this, (byte) 14));
        System.currentTimeMillis();
        this.R3 = null;
        if (System.currentTimeMillis() - this.Q3 < 7200000) {
            boolean contains = this.a4.contains("paidReactionsDialogId");
            SharedPreferences sharedPreferences3 = this.a4;
            if (contains) {
                this.R3 = Long.valueOf(sharedPreferences3.getLong("paidReactionsDialogId", 0L));
            } else {
                this.R3 = Long.valueOf(sharedPreferences3.getBoolean("paidReactionsAnonymous", false) ? 2666000L : 0L);
            }
        }
        bm.g3(new cg7(this, (byte) 9));
        l21.h = this.a4.getString("googleAuthClientId", l21.h);
        if (this.a4.contains("dcDomainName2")) {
            this.t3 = this.a4.getString("dcDomainName2", "apv3.stel.com");
        } else {
            this.t3 = z ? "tapv3.stel.com" : "apv3.stel.com";
        }
        if (this.a4.contains("webFileDatacenterId")) {
            this.u3 = this.a4.getInt("webFileDatacenterId", 4);
        } else {
            if (z) {
                i2 = 2;
            } else {
                i2 = 4;
            }
            this.u3 = i2;
        }
        SparseIntArray sparseIntArray = this.G0;
        String string3 = this.a4.getString("premiumFeaturesTypesToPosition", null);
        sparseIntArray.clear();
        if (string3 != null) {
            String[] split = string3.split("_");
            for (int i5 = 0; i5 < split.length; i5++) {
                sparseIntArray.put(Integer.parseInt(split[i5]), i5);
            }
        }
        SparseIntArray sparseIntArray2 = this.H0;
        String string4 = this.a4.getString("businessFeaturesTypesToPosition", null);
        sparseIntArray2.clear();
        if (string4 != null) {
            String[] split2 = string4.split("_");
            for (int i6 = 0; i6 < split2.length; i6++) {
                sparseIntArray2.put(Integer.parseInt(split2[i6]), i6);
            }
        }
        if (this.x3 != null) {
            this.x3 = new HashSet(this.x3);
        } else {
            this.x3 = new HashSet();
        }
        if (this.y3 != null) {
            this.y3 = new HashSet(this.y3);
        } else {
            this.y3 = new HashSet();
        }
        this.C3 = this.a4.getString("autologinToken", null);
        Set<String> stringSet = this.a4.getStringSet("diceEmojies", null);
        if (stringSet == null) {
            HashSet hashSet2 = new HashSet();
            this.B3 = hashSet2;
            hashSet2.add("🎲");
            this.B3.add("🎯");
        } else {
            this.B3 = new HashSet(stringSet);
        }
        String string5 = this.a4.getString("diceSuccess", null);
        if (string5 == null) {
            this.D3.put("🎯", new zj7(62, 6));
        } else {
            try {
                byte[] decode = Base64.decode(string5, 0);
                if (decode != null) {
                    SerializedData serializedData = new SerializedData(decode);
                    int readInt32 = serializedData.readInt32(true);
                    for (int i7 = 0; i7 < readInt32; i7++) {
                        this.D3.put(serializedData.readString(true), new zj7(serializedData.readInt32(true), serializedData.readInt32(true)));
                    }
                    serializedData.cleanup();
                }
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
        }
        String string6 = this.a4.getString("emojiSounds", null);
        if (string6 != null) {
            try {
                byte[] decode2 = Base64.decode(string6, 0);
                if (decode2 != null) {
                    SerializedData serializedData2 = new SerializedData(decode2);
                    int readInt322 = serializedData2.readInt32(true);
                    for (int i8 = 0; i8 < readInt322; i8++) {
                        HashMap hashMap = this.E3;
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
                zf4.g(e3, true);
            }
        }
        String string7 = this.a4.getString("gifSearchEmojies", null);
        if (string7 == null) {
            this.A3.add("👍");
            this.A3.add("👎");
            this.A3.add("😍");
            this.A3.add("😂");
            this.A3.add("😮");
            this.A3.add("🙄");
            this.A3.add("😥");
            this.A3.add("😡");
            this.A3.add("🥳");
            this.A3.add("😎");
        } else {
            try {
                byte[] decode3 = Base64.decode(string7, 0);
                if (decode3 != null) {
                    SerializedData serializedData3 = new SerializedData(decode3);
                    int readInt323 = serializedData3.readInt32(true);
                    for (int i9 = 0; i9 < readInt323; i9++) {
                        this.A3.add(serializedData3.readString(true));
                    }
                    serializedData3.cleanup();
                }
            } catch (Exception e4) {
                zf4.g(e4, true);
            }
        }
        bm.h3(new cg7(this, (byte) 15), 2000L);
        bm.h3(new cg7(this, (byte) 7), 2000L);
        bm.h3(new cg7(this, (byte) 16), 400L);
        ?? zg0Var = new zg0(i);
        zg0Var.a = new kp6();
        zg0Var.b = new kp6();
        zg0Var.c = new LongSparseIntArray();
        zg0Var.d = new LongSparseIntArray();
        zg0Var.e = new kp6();
        zg0Var.f = new kp6();
        zg0Var.h = new LongSparseLongArray();
        zg0Var.n = new LongSparseIntArray();
        new LongSparseIntArray();
        zg0Var.r = new LongSparseIntArray();
        zg0Var.s = new kp6();
        this.j4 = zg0Var;
        this.k4 = new f71(i);
        this.l4 = new aic(this);
        Utilities.e.b(new cg7(this, (byte) 17));
    }

    public static boolean G2(TLRPC.User user) {
        if (user != null && user.premium && !L2(user)) {
            return true;
        }
        return false;
    }

    public static int G3(ArrayList arrayList) {
        TLRPC.Message message;
        int i;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; arrayList != null && i3 < arrayList.size(); i3++) {
            fc7 fc7Var = (fc7) arrayList.get(i3);
            if (fc7Var != null && (message = fc7Var.k) != null && (i = message.date) > i2) {
                i2 = i;
            }
        }
        return i2;
    }

    public static boolean L2(TLRPC.User user) {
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

    public static long R1(TLRPC.Reaction reaction) {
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

    public static boolean R2(TLRPC.UserFull userFull) {
        if (userFull != null) {
            if (!userFull.noforwards_peer_enabled && !userFull.noforwards_my_enabled) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static long U1(TLRPC.Update update) {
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
        if (l21.a) {
            zf4.d("trying to get unknown update channel_id for " + update);
            return 0L;
        }
        return 0L;
    }

    public static int V1(TLRPC.Update update) {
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

    public static int W1(TLRPC.Update update) {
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

    public static String W2(int[] iArr) {
        return (String) DesugarArrays.stream(iArr).mapToObj(new xf7((byte) 1)).collect(Collectors.joining(","));
    }

    public static int X1(TLRPC.Update update) {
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

    public static String b2(TLRPC.User user) {
        String str = user.first_name;
        if (str != null && str.length() > 0) {
            return bm.E2(user.first_name);
        }
        String str2 = user.last_name;
        if (str2 != null && str2.length() > 0) {
            return bm.E2(user.last_name);
        }
        return "";
    }

    public static SharedPreferences d1() {
        return u1(0).b4;
    }

    public static SharedPreferences e1() {
        return u1(0).a4;
    }

    public static SharedPreferences f1() {
        return u1(0).Z3;
    }

    public static TLRPC.TL_wallPaperSettings f2(j0c j0cVar) {
        TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
        tL_wallPaperSettings.blur = j0cVar.i;
        tL_wallPaperSettings.motion = j0cVar.j;
        int i = j0cVar.d;
        if (i != 0) {
            tL_wallPaperSettings.background_color = i & 16777215;
            int i2 = tL_wallPaperSettings.flags;
            tL_wallPaperSettings.intensity = (int) (j0cVar.k * 100.0f);
            tL_wallPaperSettings.flags = i2 | 9;
        } else {
            float f = j0cVar.k;
            if (f > 0.0f) {
                tL_wallPaperSettings.intensity = (int) (f * 100.0f);
                tL_wallPaperSettings.flags |= 8;
            }
        }
        int i3 = j0cVar.e;
        if (i3 != 0) {
            tL_wallPaperSettings.second_background_color = i3 & 16777215;
            tL_wallPaperSettings.rotation = bm.u1(j0cVar.h, true);
            tL_wallPaperSettings.flags |= 16;
        }
        int i4 = j0cVar.f;
        if (i4 != 0) {
            tL_wallPaperSettings.third_background_color = i4 & 16777215;
            tL_wallPaperSettings.flags |= 32;
        }
        int i5 = j0cVar.g;
        if (i5 != 0) {
            tL_wallPaperSettings.fourth_background_color = i5 & 16777215;
            tL_wallPaperSettings.flags |= 64;
        }
        return tL_wallPaperSettings;
    }

    public static boolean g2(String str, ArrayList arrayList) {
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

    public static TLRPC.InputChannel i1(TLRPC.Chat chat) {
        if (bf2.T(chat)) {
            if (chat.access_hash == 0 && chat.fromMessageDialogId != 0 && chat.fromMessageId != 0) {
                TLRPC.TL_inputChannelFromMessage tL_inputChannelFromMessage = new TLRPC.TL_inputChannelFromMessage();
                tL_inputChannelFromMessage.channel_id = chat.id;
                tL_inputChannelFromMessage.peer = u1(znc.t0).l1(chat.fromMessageDialogId);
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

    public static void i5(String str, e eVar) {
        if (eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getParentActivity());
            String M0 = wi6.M0(2131751410, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            HashMap hashMap = new HashMap();
            int i = p0c.F5;
            hashMap.put("info1", Integer.valueOf(eVar.getThemedColor(i)));
            hashMap.put("info2", Integer.valueOf(eVar.getThemedColor(i)));
            alertDialog$Builder.l(2131624112, 52, eVar.getThemedColor(i), hashMap);
            deVar.X = true;
            alertDialog$Builder.j(wi6.M0(2131751997, null), null);
            deVar.U = str;
            eVar.showDialog(deVar);
        }
    }

    public static TLRPC.TL_inputMessageID j1(int i) {
        TLRPC.TL_inputMessageID tL_inputMessageID = new TLRPC.TL_inputMessageID();
        tL_inputMessageID.id = i;
        return tL_inputMessageID;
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

    public static ArrayList k1(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(j1(((Integer) arrayList.get(i)).intValue()));
        }
        return arrayList2;
    }

    public static TLRPC.InputPeer m1(TLObject tLObject) {
        if (tLObject instanceof TLRPC.User) {
            return p1((TLRPC.User) tLObject);
        }
        if (tLObject instanceof TLRPC.Chat) {
            return n1((TLRPC.Chat) tLObject);
        }
        return null;
    }

    public static TLRPC.InputPeer n1(TLRPC.Chat chat) {
        if (bf2.T(chat)) {
            if (chat != null && chat.access_hash == 0 && chat.fromMessageDialogId != 0 && chat.fromMessageId != 0) {
                TLRPC.TL_inputPeerChannelFromMessage tL_inputPeerChannelFromMessage = new TLRPC.TL_inputPeerChannelFromMessage();
                tL_inputPeerChannelFromMessage.channel_id = chat.id;
                tL_inputPeerChannelFromMessage.peer = u1(znc.t0).l1(chat.fromMessageDialogId);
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
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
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

    public static TLRPC.InputPeer p1(TLRPC.User user) {
        if (user != null && user.access_hash == 0 && user.fromMessageDialogId != 0 && user.fromMessageId != 0) {
            TLRPC.TL_inputPeerUserFromMessage tL_inputPeerUserFromMessage = new TLRPC.TL_inputPeerUserFromMessage();
            tL_inputPeerUserFromMessage.user_id = user.id;
            tL_inputPeerUserFromMessage.peer = u1(znc.t0).l1(user.fromMessageDialogId);
            tL_inputPeerUserFromMessage.msg_id = user.fromMessageId;
            return tL_inputPeerUserFromMessage;
        }
        TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
        tL_inputPeerUser.user_id = user.id;
        tL_inputPeerUser.access_hash = user.access_hash;
        return tL_inputPeerUser;
    }

    public static TLRPC.InputMedia q5(TLRPC.MessageMedia messageMedia) {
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

    public static void t0(long j, TLObject tLObject, ArrayList arrayList) {
        int i = 0;
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            if (user.access_hash == 0 && user.fromMessageDialogId == 0 && arrayList != null) {
                while (i < arrayList.size()) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                    if (qi3.n(message.from_id) == user.id) {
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
                    if (qi3.n(message2.from_id) == (-chat.id)) {
                        chat.fromMessageDialogId = j;
                        chat.fromMessageId = message2.id;
                        return;
                    }
                    i++;
                }
            }
        }
    }

    public static TLRPC.InputWallPaper t1(j0c j0cVar) {
        if (j0cVar.l > 0) {
            TLRPC.TL_inputWallPaper tL_inputWallPaper = new TLRPC.TL_inputWallPaper();
            tL_inputWallPaper.id = j0cVar.l;
            tL_inputWallPaper.access_hash = j0cVar.m;
            return tL_inputWallPaper;
        }
        TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
        tL_inputWallPaperSlug.slug = j0cVar.c;
        return tL_inputWallPaperSlug;
    }

    public static pk7 u1(int i) {
        pk7 pk7Var;
        pk7 pk7Var2 = y5[i];
        if (pk7Var2 == null) {
            synchronized (z5[i]) {
                pk7Var = y5[i];
                if (pk7Var == null) {
                    pk7[] pk7VarArr = y5;
                    pk7 pk7Var3 = new pk7(i);
                    pk7VarArr[i] = pk7Var3;
                    pk7Var = pk7Var3;
                }
            }
            return pk7Var;
        }
        return pk7Var2;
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

    public static SharedPreferences y1(int i) {
        return u1(i).Z3;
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

    public final void A(long j, String str, bq2 bq2Var) {
        TLMethod_messages_editChatTitle tLMethod_messages_editChatTitle;
        if (bf2.S(this.currentAccount, j)) {
            TLMethod_channels_editTitle tLMethod_channels_editTitle = new TLMethod_channels_editTitle();
            tLMethod_channels_editTitle.channel = h1(j);
            tLMethod_channels_editTitle.title = str;
            tLMethod_messages_editChatTitle = tLMethod_channels_editTitle;
        } else {
            TLMethod_messages_editChatTitle tLMethod_messages_editChatTitle2 = new TLMethod_messages_editChatTitle();
            tLMethod_messages_editChatTitle2.chat_id = j;
            tLMethod_messages_editChatTitle2.title = str;
            tLMethod_messages_editChatTitle = tLMethod_messages_editChatTitle2;
        }
        getConnectionsManager().sendRequest(tLMethod_messages_editChatTitle, new ze7(this, bq2Var, (byte) 1), 64);
    }

    public final void A0() {
        en7 messagesStorage = getMessagesStorage();
        messagesStorage.I();
        int i = messagesStorage.w;
        en7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.I();
        int i2 = messagesStorage2.r;
        en7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.I();
        int i3 = messagesStorage3.n;
        en7 messagesStorage4 = getMessagesStorage();
        messagesStorage4.I();
        D4(true, i, i2, i3, messagesStorage4.s);
        vy7 notificationsController = getNotificationsController();
        notificationsController.getClass();
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        vy7.l0.b(new jy7(notificationsController, (byte) 7));
    }

    public final TLRPC.Peer A1(long j) {
        if (j < 0) {
            long j2 = -j;
            if (bf2.T(M0(Long.valueOf(j2)))) {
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

    public final boolean A2(TLRPC.Chat chat, TLRPC.User user) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        if (chat != null && user != null) {
            if (moc.D(user)) {
                return !bf2.r0(chat);
            }
            TLRPC.ChatFull N0 = N0(chat.id);
            if (N0 != null && (chatParticipants = N0.participants) != null && (arrayList = chatParticipants.participants) != null) {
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

    public final void A3(long r13, int r15, org.telegram.tgnet.TLRPC.InputChannel r16, int r17, long r18, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.A3(long, int, org.telegram.tgnet.TLRPC$InputChannel, int, long, boolean):void");
    }

    public final void A4(int i, long j, ArrayList arrayList) {
        NativeByteBuffer nativeByteBuffer;
        int objectSize;
        TLMethod_messages_reorderPinnedDialogs tLMethod_messages_reorderPinnedDialogs = new TLMethod_messages_reorderPinnedDialogs();
        tLMethod_messages_reorderPinnedDialogs.folder_id = i;
        tLMethod_messages_reorderPinnedDialogs.force = true;
        if (j == 0) {
            ArrayList W0 = W0(i);
            if (W0.isEmpty()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int size = W0.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) W0.get(i3);
                if (!(dialog instanceof TLRPC.TL_dialogFolder)) {
                    boolean z = dialog.pinned;
                    long j2 = dialog.id;
                    if (!z) {
                        if (j2 != this.u2) {
                            break;
                        }
                    } else {
                        arrayList2.add(Long.valueOf(j2));
                        arrayList3.add(Integer.valueOf(dialog.pinnedNum));
                        if (!qi3.B(dialog.id)) {
                            TLRPC.InputPeer l1 = l1(dialog.id);
                            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-dialog.id));
                            if (bf2.Y(M0)) {
                                TLRPC.TL_inputDialogPeerCommunity tL_inputDialogPeerCommunity = new TLRPC.TL_inputDialogPeerCommunity();
                                tL_inputDialogPeerCommunity.community = getMessagesController().h1(M0.id);
                                tLMethod_messages_reorderPinnedDialogs.order.add(tL_inputDialogPeerCommunity);
                                objectSize = tL_inputDialogPeerCommunity.getObjectSize();
                            } else {
                                TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                                tL_inputDialogPeer.peer = l1;
                                tLMethod_messages_reorderPinnedDialogs.order.add(tL_inputDialogPeer);
                                objectSize = tL_inputDialogPeer.getObjectSize();
                            }
                            i2 += objectSize;
                        }
                    }
                }
            }
            en7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ll7(messagesStorage, arrayList2, arrayList3, (byte) 1));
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
                zf4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j = getMessagesStorage().A(nativeByteBuffer);
                getConnectionsManager().sendRequest(tLMethod_messages_reorderPinnedDialogs, new ve7(this, j, (byte) 7));
            }
            j = getMessagesStorage().A(nativeByteBuffer);
        } else {
            tLMethod_messages_reorderPinnedDialogs.order = arrayList;
        }
        getConnectionsManager().sendRequest(tLMethod_messages_reorderPinnedDialogs, new ve7(this, j, (byte) 7));
    }

    public final void A5(long j, TLRPC.EmojiStatus emojiStatus) {
        int g = qi3.g(emojiStatus);
        ConcurrentHashMap concurrentHashMap = this.i4;
        if (g != 0) {
            concurrentHashMap.put(Long.valueOf(j), Integer.valueOf(g));
        } else if (!concurrentHashMap.containsKey(Long.valueOf(j))) {
            return;
        } else {
            concurrentHashMap.remove(Long.valueOf(j));
        }
        z5();
    }

    public final void B() {
        if (!this.j0 && Q1().h.isEmpty()) {
            w4(1);
        } else {
            boolean[] zArr = {false};
            q0(1, zArr);
            if (zArr[0]) {
                k5(null);
                getNotificationCenter().k(xw7.r, new Object[0]);
            }
        }
        getNotificationCenter().k(2, 0);
    }

    public final void B0(long j, boolean z) {
        TLRPC.Chat M0 = M0(Long.valueOf(j));
        if (M0 != null && bf2.S(this.currentAccount, j)) {
            if ((!bf2.r0(M0) || z) && !M0.creator && !bf2.p0(M0)) {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.flags = 256;
                int i = getUserConfig().i();
                tL_messageService.id = i;
                tL_messageService.local_id = i;
                if ((M0 instanceof TLRPC.TL_channel) && !z) {
                    tL_messageService.date = M0.date;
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
                arrayList.add(new fc7(this.currentAccount, tL_messageService, true, false));
                getMessagesStorage().n1(arrayList2, true, true, false, 0, false, 0, 0L);
                bm.g3(new if7(this, j, arrayList, (byte) 3));
            }
        }
    }

    public final String B1(long j) {
        return C1(j, false);
    }

    public final boolean B2(TLRPC.Dialog dialog, long j) {
        long j2;
        HashMap hashMap = this.r4;
        if (!hashMap.isEmpty()) {
            if (!hashMap.containsKey(Long.valueOf(dialog.id)) && !hashMap.containsKey(Long.valueOf(j))) {
                if (dialog instanceof TLRPC.TL_dialogCommunity) {
                    for (Long l : hashMap.keySet()) {
                        if (l.longValue() > 0) {
                            TLRPC.User Z1 = Z1(l);
                            if (Z1 != null) {
                                j2 = Z1.linked_community_id;
                            }
                            j2 = 0;
                        } else {
                            TLRPC.Chat M0 = M0(Long.valueOf(-l.longValue()));
                            if (M0 != null) {
                                j2 = M0.linked_community_id;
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

    public final void B3(fc7 fc7Var) {
        if (fc7Var.r1) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (fc7Var.k.mentioned) {
            en7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new vl7(messagesStorage, fc7Var.i1(), -fc7Var.k.peer_id.channel_id, fc7.E0(fc7Var.k), (byte) 0));
        }
        arrayList.add(Integer.valueOf(fc7Var.i1()));
        long E0 = fc7.E0(fc7Var.k);
        getMessagesStorage().V0(0, 0, E0, arrayList);
        getNotificationCenter().k(xw7.E0, Long.valueOf(E0), arrayList);
        int i1 = fc7Var.i1();
        TLRPC.Message message = fc7Var.k;
        if (i1 < 0) {
            z3(fc7.E0(message), Integer.MIN_VALUE, fc7Var.k.random_id);
        } else if (message.peer_id.channel_id != 0) {
            TLMethod_channels_readMessageContents tLMethod_channels_readMessageContents = new TLMethod_channels_readMessageContents();
            tLMethod_channels_readMessageContents.channel = h1(fc7Var.k.peer_id.channel_id);
            tLMethod_channels_readMessageContents.id.add(Integer.valueOf(fc7Var.i1()));
            getConnectionsManager().sendRequest(tLMethod_channels_readMessageContents, new eh2((byte) 0));
        } else {
            TLMethod_messages_readMessageContents tLMethod_messages_readMessageContents = new TLMethod_messages_readMessageContents();
            tLMethod_messages_readMessageContents.id.add(Integer.valueOf(fc7Var.i1()));
            getConnectionsManager().sendRequest(tLMethod_messages_readMessageContents, new ye7(this, (byte) 1));
        }
    }

    public final void B4(int i, long j, boolean z) {
        t8b t8bVar = new t8b(j, i);
        HashSet hashSet = this.i5;
        if (hashSet.contains(t8bVar)) {
            return;
        }
        hashSet.add(t8bVar);
        this.j5.add(new Pair(t8bVar, new AtomicBoolean(z)));
        cg7 cg7Var = this.k5;
        bm.r(cg7Var);
        bm.g3(cg7Var);
    }

    public final void B5(vj7 vj7Var) {
        vj7 vj7Var2;
        TLRPC.EncryptedChat a1;
        TLRPC.Chat M0;
        ArrayList arrayList = this.y;
        if (vj7Var != null) {
            ArrayList arrayList2 = vj7Var.k;
            ArrayList arrayList3 = vj7Var.l;
            arrayList2.clear();
            arrayList3.clear();
            this.t4 = vj7Var;
            try {
                Collections.sort(arrayList, this.u4);
            } catch (Exception e) {
                zf4.g(e, true);
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
                boolean z = dialog instanceof TLRPC.TL_dialogCommunity;
                if ((dialog instanceof TLRPC.TL_dialog) || z) {
                    long j = dialog.id;
                    if (!z || (M0 = M0(Long.valueOf(-j))) == null || M0.collapsed_in_dialogs) {
                        if (qi3.B(j) && (a1 = a1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = a1.user_id;
                        }
                        long j2 = j;
                        vj7Var2 = vj7Var;
                        if (vj7Var2.b(getAccountInstance(), j2, dialog, false)) {
                            if (x(dialog)) {
                                arrayList3.add(dialog);
                            }
                            arrayList2.add(dialog);
                        }
                        i++;
                        vj7Var = vj7Var2;
                    }
                }
                vj7Var2 = vj7Var;
                i++;
                vj7Var = vj7Var2;
            }
            F3(vj7Var, arrayList2);
            try {
                Collections.sort(arrayList, this.v4);
            } catch (Exception unused) {
            }
        }
    }

    public final boolean C(Bundle bundle, e eVar, fc7 fc7Var, fr1 fr1Var) {
        TLRPC.User user;
        TLRPC.Chat chat;
        String G1;
        de deVar;
        TLMethod_messages_getMessages tLMethod_messages_getMessages;
        if (eVar != null) {
            long j = bundle.getLong("user_id", 0L);
            long j2 = bundle.getLong("chat_id", 0L);
            int i = bundle.getInt("message_id", 0);
            if (j != 0) {
                user = Z1(Long.valueOf(j));
                chat = null;
            } else if (j2 != 0) {
                chat = M0(Long.valueOf(j2));
                user = null;
            } else {
                user = null;
                chat = null;
            }
            if (user != null || chat != null) {
                if (chat != null) {
                    G1 = G1(chat.restriction_reason);
                } else {
                    G1 = G1(user.restriction_reason);
                }
                if (G1 != null) {
                    i5(G1, eVar);
                    return false;
                } else if (i != 0 && fc7Var != null && chat != null && chat.access_hash == 0) {
                    long E0 = fc7.E0(fc7Var.k);
                    if (!qi3.B(E0)) {
                        if (fr1Var != null) {
                            fr1Var.d();
                            deVar = null;
                        } else {
                            deVar = new de(3, null, eVar.getParentActivity());
                        }
                        int i2 = (E0 > 0L ? 1 : (E0 == 0L ? 0 : -1));
                        if (i2 < 0) {
                            chat = M0(Long.valueOf(-E0));
                        }
                        if (i2 <= 0 && bf2.T(chat)) {
                            TLRPC.Chat M0 = M0(Long.valueOf(-E0));
                            TLMethod_channels_getMessages tLMethod_channels_getMessages = new TLMethod_channels_getMessages();
                            tLMethod_channels_getMessages.channel = i1(M0);
                            tLMethod_channels_getMessages.id.add(j1(fc7Var.i1()));
                            tLMethod_messages_getMessages = tLMethod_channels_getMessages;
                        } else {
                            TLMethod_messages_getMessages tLMethod_messages_getMessages2 = new TLMethod_messages_getMessages();
                            tLMethod_messages_getMessages2.id.add(j1(fc7Var.i1()));
                            tLMethod_messages_getMessages = tLMethod_messages_getMessages2;
                        }
                        int sendRequest = getConnectionsManager().sendRequest(tLMethod_messages_getMessages, new po0(this, (Object) deVar, (Object) fr1Var, (Object) eVar, (Object) bundle, (byte) 10));
                        if (deVar != null) {
                            deVar.setOnCancelListener(new zf(this, sendRequest, eVar, (byte) 2));
                            eVar.setVisibleDialog(deVar);
                            deVar.show();
                            return false;
                        }
                        fr1Var.b = new ga5(this, sendRequest, eVar, (byte) 14);
                        fr1Var.d();
                        return false;
                    }
                    return true;
                } else if (i != 0 && fc7Var != null && fr1Var != null) {
                    fr1Var.d();
                    fr1Var.b = r0(-j2, i, new ue3(fr1Var, eVar, bundle, (byte) 23));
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
        kp6 kp6Var = (kp6) this.s1.f(j);
        if (kp6Var != null && (channelParticipant2 = (TLRPC.ChannelParticipant) kp6Var.f(j2)) != null) {
            String str = channelParticipant2.rank;
            if (str != null) {
                return str;
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) {
                return wi6.M0(2131752163, null);
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) {
                return wi6.M0(2131752164, null);
            }
        }
        TLRPC.ChatFull N0 = N0(j);
        if (N0 != null && N0.participants != null) {
            int i = 0;
            while (true) {
                if (i >= N0.participants.participants.size()) {
                    break;
                }
                TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j2) {
                    String str2 = chatParticipant.rank;
                    if (str2 != null) {
                        return str2;
                    }
                    if ((chatParticipant instanceof TLRPC.TL_chatChannelParticipant) && (channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant) != null) {
                        return channelParticipant.rank;
                    }
                    if (chatParticipant instanceof TLRPC.TL_chatParticipantCreator) {
                        return wi6.M0(2131752163, null);
                    }
                    if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                        return wi6.M0(2131752164, null);
                    }
                } else {
                    i++;
                }
            }
        }
        return null;
    }

    public final String C1(long j, boolean z) {
        String str;
        if (j >= 0) {
            TLRPC.User Z1 = Z1(Long.valueOf(j));
            if (z) {
                return bm.G2(bm.E2(moc.k(Z1, true)));
            }
            return bm.G2(bm.E2(moc.r(Z1)));
        }
        TLRPC.Chat M0 = M0(Long.valueOf(-j));
        if (M0 == null) {
            str = "";
        } else {
            str = M0.title;
        }
        return bm.G2(bm.E2(str));
    }

    public final boolean C2(long j) {
        TLRPC.Chat M0 = M0(Long.valueOf(-j));
        if (M0 != null && M0.monoforum) {
            return true;
        }
        return false;
    }

    public final void C3(long j, long j2) {
        long j3;
        ArrayList m;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        sbc sbcVar = this.j4;
        if (i == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) this.T.f(j);
            if (dialog != null) {
                dialog.unread_poll_votes_count = 0;
            }
            if ((w2(j) || D2(j)) && (m = sbcVar.m((j3 = -j))) != null) {
                for (int i2 = 0; i2 < m.size(); i2++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i2);
                    if (tL_forumTopic != null) {
                        tL_forumTopic.unread_poll_votes_count = 0;
                    }
                }
                sbcVar.z(j3, true);
            }
        } else {
            long j4 = -j;
            TLRPC.TL_forumTopic g = sbcVar.g(j4, j2);
            if (g != null && g.unread_poll_votes_count > 0) {
                g.unread_poll_votes_count = 0;
                sbcVar.z(j4, true);
            }
        }
        getMessagesStorage().n2(0, j, j2, false);
        TLMethod_messages_readPollVotes tLMethod_messages_readPollVotes = new TLMethod_messages_readPollVotes();
        tLMethod_messages_readPollVotes.peer = l1(j);
        if (i != 0 && !C2(j)) {
            tLMethod_messages_readPollVotes.top_msg_id = (int) j2;
            tLMethod_messages_readPollVotes.flags |= 1;
        }
        getConnectionsManager().sendRequest(tLMethod_messages_readPollVotes, new eh2((byte) 0));
        xw7.f(this.currentAccount).k(2, 1048576);
    }

    public final void C4(long j, TLRPC.User user, TLRPC.Chat chat, TLRPC.EncryptedChat encryptedChat, boolean z) {
        if (user != null || chat != null || encryptedChat != null) {
            SharedPreferences.Editor edit = this.Z3.edit();
            edit.putInt("dialog_bar_vis3" + j, 3);
            edit.commit();
            if (qi3.B(j)) {
                if (encryptedChat != null && encryptedChat.access_hash != 0) {
                    TLMethod_messages_reportEncryptedSpam tLMethod_messages_reportEncryptedSpam = new TLMethod_messages_reportEncryptedSpam();
                    TLRPC.TL_inputEncryptedChat tL_inputEncryptedChat = new TLRPC.TL_inputEncryptedChat();
                    tLMethod_messages_reportEncryptedSpam.peer = tL_inputEncryptedChat;
                    tL_inputEncryptedChat.chat_id = encryptedChat.id;
                    tL_inputEncryptedChat.access_hash = encryptedChat.access_hash;
                    getConnectionsManager().sendRequest(tLMethod_messages_reportEncryptedSpam, new eh2((byte) 0), 2);
                }
            } else if (z) {
                TLMethod_account_reportPeer tLMethod_account_reportPeer = new TLMethod_account_reportPeer();
                if (chat != null) {
                    tLMethod_account_reportPeer.peer = l1(-chat.id);
                } else if (user != null) {
                    tLMethod_account_reportPeer.peer = l1(user.id);
                }
                tLMethod_account_reportPeer.message = "";
                tLMethod_account_reportPeer.reason = new TLRPC.TL_inputReportReasonGeoIrrelevant();
                getConnectionsManager().sendRequest(tLMethod_account_reportPeer, new eh2((byte) 0), 2);
            } else {
                TLMethod_messages_reportSpam tLMethod_messages_reportSpam = new TLMethod_messages_reportSpam();
                if (chat != null) {
                    tLMethod_messages_reportSpam.peer = l1(-chat.id);
                } else if (user != null) {
                    tLMethod_messages_reportSpam.peer = l1(user.id);
                }
                getConnectionsManager().sendRequest(tLMethod_messages_reportSpam, new eh2((byte) 0), 2);
            }
        }
    }

    public final boolean C5(int r30, long r31, java.util.ArrayList r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.C5(int, long, java.util.ArrayList):boolean");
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
        int i = xw7.W;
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

    public final int D0() {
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

    public final TLRPC.PeerSettings D1(long j) {
        TLRPC.PeerSettings peerSettings;
        TLRPC.UserFull a2 = a2(j);
        if (a2 != null && (peerSettings = a2.settings) != null) {
            return peerSettings;
        }
        return (TLRPC.PeerSettings) this.i1.f(j);
    }

    public final boolean D2(long j) {
        TLRPC.Chat M0 = M0(Long.valueOf(-j));
        if (bf2.p0(M0) && bf2.A(this.currentAccount, M0, 24)) {
            return true;
        }
        return false;
    }

    public final void D3(long j, long j2) {
        long j3;
        ArrayList m;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        sbc sbcVar = this.j4;
        if (i == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) this.T.f(j);
            if (dialog != null) {
                dialog.unread_reactions_count = 0;
            }
            if ((w2(j) || D2(j)) && (m = sbcVar.m((j3 = -j))) != null) {
                for (int i2 = 0; i2 < m.size(); i2++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i2);
                    if (tL_forumTopic != null) {
                        tL_forumTopic.unread_reactions_count = 0;
                    }
                }
                sbcVar.z(j3, true);
            }
        } else {
            long j4 = -j;
            TLRPC.TL_forumTopic g = sbcVar.g(j4, j2);
            if (g != null && g.unread_reactions_count > 0) {
                g.unread_reactions_count = 0;
                sbcVar.z(j4, true);
            }
        }
        getMessagesStorage().o2(0, j, j2, false);
        TLMethod_messages_readReactions tLMethod_messages_readReactions = new TLMethod_messages_readReactions();
        tLMethod_messages_readReactions.peer = l1(j);
        if (i != 0) {
            if (C2(j)) {
                tLMethod_messages_readReactions.saved_peer_id = l1(j2);
                tLMethod_messages_readReactions.flags |= 2;
            } else {
                tLMethod_messages_readReactions.top_msg_id = (int) j2;
                tLMethod_messages_readReactions.flags |= 1;
            }
        }
        getConnectionsManager().sendRequest(tLMethod_messages_readReactions, new eh2((byte) 0));
        xw7.f(this.currentAccount).k(2, 1048576);
    }

    public final void D4(boolean r23, final int r24, final int r25, final int r26, final int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.D4(boolean, int, int, int, int):void");
    }

    public final void D5(boolean z) {
        if (this.I0.isEmpty()) {
            return;
        }
        if (!z) {
            if (!((vj7) this.I0.get(0)).d()) {
                int i = 1;
                while (true) {
                    if (i >= this.I0.size()) {
                        break;
                    } else if (((vj7) this.I0.get(i)).d()) {
                        this.I0.add(0, (vj7) this.I0.remove(i));
                        break;
                    } else {
                        i++;
                    }
                }
            }
            s3();
        } else {
            for (int i2 = 0; i2 < this.I0.size(); i2++) {
                ((vj7) this.I0.get(i2)).p = false;
            }
        }
        getMessagesStorage().C1();
        getNotificationCenter().k(xw7.P2, new Object[0]);
        Q1().x.b();
    }

    public final void E(long j, boolean z) {
        TLRPC.Chat M0 = M0(Long.valueOf(j));
        if (bf2.T(M0) && !M0.creator) {
            kp6 kp6Var = this.T0;
            if (kp6Var.h(j) < 0) {
                if (bf2.p0(M0)) {
                    z = false;
                }
                boolean z2 = z;
                kp6Var.k(j, Boolean.TRUE);
                TLMethod_channels_getParticipant tLMethod_channels_getParticipant = new TLMethod_channels_getParticipant();
                tLMethod_channels_getParticipant.channel = h1(j);
                tLMethod_channels_getParticipant.participant = l1(getUserConfig().e());
                getConnectionsManager().sendRequest(tLMethod_channels_getParticipant, new wf7((byte) 0, j, this, M0, z2));
            }
        }
    }

    public final TLRPC.messages_AvailableEffects E0() {
        if (!this.a5) {
            this.a5 = true;
            this.c5.c(this.currentAccount, 0, new fj7(this, (byte) 0));
        }
        return this.b5;
    }

    public final CharSequence E1(long j, long j2, boolean z) {
        kp6 kp6Var;
        TLRPC.User Z1;
        TLRPC.UserStatus userStatus;
        if ((z && qi3.D(j) && (Z1 = Z1(Long.valueOf(j))) != null && (userStatus = Z1.status) != null && userStatus.expires < 0) || (kp6Var = (kp6) this.Z.f(j)) == null) {
            return null;
        }
        return (CharSequence) kp6Var.f(j2);
    }

    public final boolean E2(long j) {
        TLRPC.Chat chat;
        if (j < 0) {
            chat = M0(Long.valueOf(-j));
        } else {
            chat = null;
        }
        if (bf2.V(chat) && chat.in_news) {
            return true;
        }
        return false;
    }

    public final boolean E3(TLRPC.Chat chat, TLRPC.User user, TLRPC.TL_chatAdminRights tL_chatAdminRights) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        TLRPC.ChannelParticipant channelParticipant;
        if (tL_chatAdminRights != null) {
            TLRPC.TL_chatAdminRights tL_chatAdminRights2 = null;
            if (chat != null && user != null) {
                if (moc.D(user)) {
                    tL_chatAdminRights2 = chat.admin_rights;
                } else {
                    TLRPC.ChatFull N0 = N0(chat.id);
                    if (N0 != null && (chatParticipants = N0.participants) != null && (arrayList = chatParticipants.participants) != null) {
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

    public final boolean E4(long j) {
        if (j != 0 && bm.S1()) {
            Long valueOf = Long.valueOf(j);
            HashMap hashMap = this.r4;
            Integer num = (Integer) hashMap.get(valueOf);
            if (num != null) {
                hashMap.put(Long.valueOf(j), Integer.valueOf(num.intValue() + 1));
                return true;
            } else if (u2((TLRPC.Dialog) this.T.f(j))) {
                hashMap.put(Long.valueOf(j), 1);
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public final void E5() {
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
        kp6 kp6Var = new kp6();
        kp6 kp6Var2 = new kp6();
        Iterator it3 = this.Y.entrySet().iterator();
        while (true) {
            int i4 = 1;
            if (it3.hasNext()) {
                Map.Entry entry = (Map.Entry) it3.next();
                Long l = (Long) entry.getKey();
                boolean B = qi3.B(l.longValue());
                Iterator it4 = ((ConcurrentHashMap) entry.getValue()).entrySet().iterator();
                while (it4.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it4.next();
                    Integer num = (Integer) entry2.getKey();
                    ArrayList arrayList = (ArrayList) entry2.getValue();
                    kp6 kp6Var3 = new kp6();
                    kp6 kp6Var4 = new kp6();
                    kp6Var.k(l.longValue(), kp6Var3);
                    kp6Var2.k(l.longValue(), kp6Var4);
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
                                TLRPC.User Z1 = Z1(Long.valueOf(((hk7) obj).b));
                                if (Z1 != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(b2(Z1));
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
                                a0 = wi6.a0("IsTypingGroup", null, 2131748760, sb.toString());
                            } else if (arrayList.size() > 2) {
                                try {
                                    a0 = String.format(wi6.J0(arrayList.size() - 2, "AndMoreTypingGroup"), sb.toString(), Integer.valueOf(arrayList.size() - 2));
                                } catch (Exception unused) {
                                    a0 = "LOC_ERR: AndMoreTypingGroup";
                                }
                            } else {
                                a0 = wi6.a0("AreTypingGroup", null, 2131754106, sb.toString());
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
                        hk7 hk7Var = (hk7) arrayList.get(0);
                        TLRPC.User Z12 = Z1(Long.valueOf(hk7Var.b));
                        if (Z12 != null) {
                            if (l.longValue() < 0 && !B) {
                                z = true;
                            } else {
                                z = false;
                            }
                            TLRPC.SendMessageAction sendMessageAction = hk7Var.c;
                            if (sendMessageAction instanceof TLRPC.TL_sendMessageRecordAudioAction) {
                                if (z) {
                                    M06 = wi6.a0("IsRecordingAudio", null, 2131748771, b2(Z12));
                                } else {
                                    M06 = wi6.M0(2131745943, null);
                                }
                                str = M06;
                                i = 1;
                            } else {
                                if (sendMessageAction instanceof TLRPC.TL_sendMessageRecordRoundAction) {
                                    if (z) {
                                        M05 = wi6.a0("IsRecordingRound", null, 2131748770, b2(Z12));
                                    } else {
                                        M05 = wi6.M0(2131745942, null);
                                    }
                                    str = M05;
                                } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadRoundAction) {
                                    if (z) {
                                        str = wi6.a0("IsSendingVideo", null, 2131748762, b2(Z12));
                                    } else {
                                        str = wi6.M0(2131745159, null);
                                    }
                                } else {
                                    if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadAudioAction) {
                                        if (z) {
                                            M04 = wi6.a0("IsSendingAudio", null, 2131748766, b2(Z12));
                                        } else {
                                            M04 = wi6.M0(2131745166, null);
                                        }
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadVideoAction) {
                                        if (z) {
                                            M04 = wi6.a0("IsSendingVideo", null, 2131748762, b2(Z12));
                                        } else {
                                            M04 = wi6.M0(2131745159, null);
                                        }
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageRecordVideoAction) {
                                        if (z) {
                                            M04 = wi6.a0("IsRecordingVideo", null, 2131748769, b2(Z12));
                                        } else {
                                            M04 = wi6.M0(2131745939, null);
                                        }
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadDocumentAction) {
                                        if (z) {
                                            M04 = wi6.a0("IsSendingFile", null, 2131748765, b2(Z12));
                                        } else {
                                            M04 = wi6.M0(2131745165, null);
                                        }
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadPhotoAction) {
                                        if (z) {
                                            M04 = wi6.a0("IsSendingPhoto", null, 2131748763, b2(Z12));
                                        } else {
                                            M04 = wi6.M0(2131745162, null);
                                        }
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageGamePlayAction) {
                                        if (z) {
                                            M03 = wi6.a0("IsSendingGame", null, 2131748764, b2(Z12));
                                        } else {
                                            M03 = wi6.M0(2131745164, null);
                                        }
                                        i = 3;
                                        str = M03;
                                    } else {
                                        if (sendMessageAction instanceof TLRPC.TL_sendMessageGeoLocationAction) {
                                            if (z) {
                                                M0 = wi6.a0("IsSelectingLocation", null, 2131748767, b2(Z12));
                                            } else {
                                                M0 = wi6.M0(2131745230, null);
                                            }
                                        } else if (sendMessageAction instanceof TLRPC.TL_sendMessageChooseContactAction) {
                                            if (z) {
                                                M0 = wi6.a0("IsSelectingContact", null, 2131748768, b2(Z12));
                                            } else {
                                                M0 = wi6.M0(2131745231, null);
                                            }
                                        } else {
                                            if (sendMessageAction instanceof TLRPC.TL_sendMessageEmojiInteractionSeen) {
                                                String str2 = ((TLRPC.TL_sendMessageEmojiInteractionSeen) sendMessageAction).emoticon;
                                                if (z) {
                                                    M02 = wi6.a0("IsEnjoyngAnimations", null, 2131748772, b2(Z12), str2);
                                                } else {
                                                    M02 = wi6.a0("EnjoyngAnimations", null, 2131751081, str2);
                                                }
                                            } else if (sendMessageAction instanceof TLRPC.TL_sendMessageChooseStickerAction) {
                                                if (z) {
                                                    M02 = wi6.a0("IsChoosingSticker", null, 2131748773, b2(Z12));
                                                } else {
                                                    M02 = wi6.M0(2131752062, null);
                                                }
                                            } else if (z) {
                                                M0 = wi6.a0("IsTypingGroup", null, 2131748760, b2(Z12));
                                            } else {
                                                M0 = wi6.M0(2131743395, null);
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
                        Paint paint = p0c.D0;
                        if (paint == null) {
                            paint = new Paint();
                            paint.setTypeface(bm.o());
                            paint.setTextSize(bm.M(14.0f));
                        }
                        kp6Var3.k(num.intValue(), sy3.m(str, paint.getFontMetricsInt(), false, null, 0));
                        kp6Var4.k(num.intValue(), Integer.valueOf(i2));
                    }
                    it3 = it;
                    it4 = it2;
                    i4 = 1;
                }
            } else {
                this.e0 = kp6Var.m();
                bm.g3(new jj7(this, kp6Var, kp6Var2, (byte) 1));
                return;
            }
        }
    }

    public final void F(int i, boolean z) {
        if (i >= 0) {
            SparseArray sparseArray = this.f0;
            rj7 rj7Var = (rj7) sparseArray.get(i);
            if (rj7Var != 0) {
                if (!rj7Var.a) {
                    if (System.currentTimeMillis() - rj7Var.b <= this.n4.H1.f() * 1000 && !z) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (rj7Var == 0) {
                rj7Var = new Object();
                rj7Var.a = true;
                sparseArray.put(i, rj7Var);
            }
            rj7Var.a = false;
            TLMethod_chatlists_getChatlistUpdates tLMethod_chatlists_getChatlistUpdates = new TLMethod_chatlists_getChatlistUpdates();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tLMethod_chatlists_getChatlistUpdates.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = i;
            getConnectionsManager().sendRequest(tLMethod_chatlists_getChatlistUpdates, new aj7(this, i, rj7Var, (byte) 10));
        }
    }

    public final void F0(boolean z) {
        int size;
        int i;
        if (getUserConfig().o() && !this.y0) {
            this.y0 = true;
            TLMethod_contacts_getBlocked tLMethod_contacts_getBlocked = new TLMethod_contacts_getBlocked();
            if (z) {
                size = 0;
            } else {
                size = this.z0.size();
            }
            tLMethod_contacts_getBlocked.offset = size;
            if (z) {
                i = 20;
            } else {
                i = 100;
            }
            tLMethod_contacts_getBlocked.limit = i;
            getConnectionsManager().sendRequest(tLMethod_contacts_getBlocked, new fk1(this, z, tLMethod_contacts_getBlocked, (byte) 8));
        }
    }

    public final Integer F1(long j, long j2) {
        kp6 kp6Var = (kp6) this.a0.f(j);
        if (kp6Var == null) {
            return null;
        }
        return (Integer) kp6Var.f(j2);
    }

    public final boolean F2(long j) {
        if (j > 0) {
            return R2(a2(j));
        }
        return o2(M0(Long.valueOf(-j)));
    }

    public final void F3(vj7 vj7Var, ArrayList arrayList) {
        if (this.P && vj7Var != null && !vj7Var.d() && !arrayList.isEmpty()) {
            int min = Math.min(50, arrayList.size());
            long j = 1;
            for (int i = 0; i < min; i++) {
                j = (j * 31) + ((TLRPC.Dialog) arrayList.get(i)).id;
            }
            int i2 = vj7Var.a;
            SparseArray sparseArray = this.Q;
            Long l = (Long) sparseArray.get(i2);
            if (l == null || l.longValue() != j) {
                sparseArray.put(vj7Var.a, Long.valueOf(j));
                ArrayList arrayList2 = new ArrayList(min);
                for (int i3 = 0; i3 < min; i3++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i3);
                    arrayList2.add(new Pair(Long.valueOf(dialog.id), Integer.valueOf(dialog.last_message_date)));
                }
                en7 messagesStorage = getMessagesStorage();
                int i4 = vj7Var.a;
                messagesStorage.getClass();
                if (!arrayList2.isEmpty()) {
                    messagesStorage.a.b(new ol7(messagesStorage, i4, arrayList2, (byte) 3));
                }
            }
        }
    }

    public final void F4(fc7 fc7Var) {
        long j;
        if (fc7Var == null) {
            return;
        }
        en7 messagesStorage = getMessagesStorage();
        long E0 = fc7.E0(fc7Var.k);
        int T0 = fc7Var.T0();
        messagesStorage.getClass();
        kp6 kp6Var = new kp6(1);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(T0));
        kp6Var.k(E0, arrayList);
        messagesStorage.J(new vh7((Object) messagesStorage, (Object) kp6Var, false, (byte) 2));
        TLMethod_ephemeral_deleteMessage tLMethod_ephemeral_deleteMessage = new TLMethod_ephemeral_deleteMessage();
        tLMethod_ephemeral_deleteMessage.peer = l1(fc7.E0(fc7Var.k));
        TLRPC.Message message = fc7Var.k;
        if (message != null) {
            j = message.ephemeralReceiverBotId;
        } else {
            j = 0;
        }
        tLMethod_ephemeral_deleteMessage.receiver_id = q1(j);
        tLMethod_ephemeral_deleteMessage.id = fc7Var.T0();
        getConnectionsManager().sendRequestTyped(tLMethod_ephemeral_deleteMessage, new wq0((byte) 0));
    }

    public final boolean F5(ArrayList arrayList, long j) {
        boolean z;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        ConcurrentHashMap concurrentHashMap = this.Y;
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
                fc7 fc7Var = (fc7) obj;
                if (fc7Var.z3() && !arrayList2.contains(Long.valueOf(fc7Var.k.from_id.user_id))) {
                    arrayList2.add(Long.valueOf(fc7Var.k.from_id.user_id));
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
                        if (arrayList2.contains(Long.valueOf(((hk7) arrayList4.get(i3)).b))) {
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

    public final boolean G(boolean z) {
        kp6 kp6Var;
        int i;
        int currentTime = getConnectionsManager().getCurrentTime();
        if ((this.Q1 == null && this.R1 == null) || (!z && ((i = this.P1) == 0 || i > currentTime))) {
            return false;
        }
        this.P1 = 0;
        if (this.S1 != null && !z) {
            Utilities.d.a(this.S1);
        }
        kp6 kp6Var2 = null;
        this.S1 = null;
        kp6 kp6Var3 = this.Q1;
        if (kp6Var3 != null) {
            kp6Var = kp6Var3.clone();
        } else {
            kp6Var = null;
        }
        kp6 kp6Var4 = this.R1;
        if (kp6Var4 != null) {
            kp6Var2 = kp6Var4.clone();
        }
        bm.g3(new jj7(this, kp6Var, kp6Var2, (byte) 0));
        return true;
    }

    public final gi1 G0() {
        gi1 gi1Var = this.k0;
        if (gi1Var != null) {
            return gi1Var;
        }
        synchronized (z5[this.currentAccount]) {
            gi1 gi1Var2 = this.k0;
            if (gi1Var2 != null) {
                return gi1Var2;
            }
            gi1 gi1Var3 = new gi1(this.currentAccount);
            this.k0 = gi1Var3;
            return gi1Var3;
        }
    }

    public final String G1(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                TLRPC.RestrictionReason restrictionReason = (TLRPC.RestrictionReason) arrayList.get(i);
                Set set = this.N3;
                if ((set == null || !set.contains(restrictionReason.reason)) && !"sensitive".equals(restrictionReason.reason)) {
                    if (!"all".equals(restrictionReason.platform)) {
                        if ("android".equals(restrictionReason.platform) || "android-ios".equals(restrictionReason.platform) || "ios-android".equals(restrictionReason.platform)) {
                            a.t();
                            if (!l21.a()) {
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

    public final boolean G4() {
        String str = this.n4.s0.f;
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

    public final void G5(long j, long j2, String str) {
        TLRPC.ChannelParticipant channelParticipant;
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        String str2 = str;
        M0(Long.valueOf(j));
        kp6 kp6Var = (kp6) this.s1.f(j);
        if (kp6Var != null && (channelParticipant = (TLRPC.ChannelParticipant) kp6Var.f(j2)) != null) {
            channelParticipant.rank = str2;
        }
        TLRPC.ChatFull N0 = N0(j);
        if (N0 != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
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
        xw7.f(this.currentAccount).k(2, 0);
        xw7.f(this.currentAccount).k(xw7.d4, Long.valueOf(j), Long.valueOf(j2), str2);
        en7 a0 = en7.a0(this.currentAccount);
        a0.a.b(new hl7(a0, -j, j2, str2, (byte) 0));
    }

    public final void H(int i) {
        if (i == 0) {
            return;
        }
        en7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new wk7(messagesStorage, i, (byte) 0));
    }

    public final int H0() {
        qu2 qu2Var;
        boolean p = getUserConfig().p();
        gs gsVar = this.n4;
        if (p) {
            qu2Var = gsVar.w1;
        } else {
            qu2Var = gsVar.v1;
        }
        return qu2Var.f();
    }

    public final h4a H1() {
        h4a h4aVar = this.h0;
        if (h4aVar != null) {
            return h4aVar;
        }
        synchronized (z5[this.currentAccount]) {
            h4a h4aVar2 = this.h0;
            if (h4aVar2 != null) {
                return h4aVar2;
            }
            h4a h4aVar3 = new h4a(this.currentAccount);
            this.h0 = h4aVar3;
            return h4aVar3;
        }
    }

    public final boolean H2(long j, boolean z) {
        TLRPC.Dialog dialog = this.s2;
        if (dialog != null && dialog.id == j) {
            if (!z || this.t2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean H3() {
        String str = this.n4.u0.f;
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

    public final void H4(Object obj, TLRPC.Document document) {
        if (obj != null && fc7.C3(document, false)) {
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
            getConnectionsManager().sendRequest(tLMethod_messages_saveGif, new jd5(this, obj, tLMethod_messages_saveGif, (byte) 21));
        }
    }

    public final void H5(long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.H5(long):void");
    }

    public final void I(TLRPC.Chat chat, TLRPC.User user, dk7 dk7Var) {
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        if (!chat.megagroup && !bf2.T(chat)) {
            TLRPC.ChatFull N0 = N0(chat.id);
            boolean z = false;
            if (N0 != null) {
                TLRPC.ChatParticipants chatParticipants = N0.participants;
                if (chatParticipants != null && (arrayList = chatParticipants.participants) != null) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        chatParticipant = N0.participants.participants.get(i);
                        if (chatParticipant != null && chatParticipant.user_id == user.id) {
                            break;
                        }
                    }
                }
                chatParticipant = null;
                if (chatParticipant != null) {
                    z = true;
                }
                TLRPC.ChatParticipants chatParticipants2 = N0.participants;
                if (chatParticipants2 != null && chatParticipants2.admin_id == user.id) {
                    tL_chatAdminRights = xf2.e0(true);
                } else {
                    tL_chatAdminRights = null;
                }
                dk7Var.a(z, tL_chatAdminRights, null);
                return;
            }
            dk7Var.a(false, null, null);
            return;
        }
        TLMethod_channels_getParticipant tLMethod_channels_getParticipant = new TLMethod_channels_getParticipant();
        tLMethod_channels_getParticipant.channel = h1(chat.id);
        tLMethod_channels_getParticipant.participant = p1(user);
        getConnectionsManager().sendRequest(tLMethod_channels_getParticipant, new ef5(dk7Var, (byte) 10));
    }

    public final void I0(long j) {
        J0(j, 0, 0L, null);
    }

    public final jk7 I1() {
        jk7 jk7Var = this.n5;
        if (jk7Var == null) {
            jk7 jk7Var2 = new jk7(this.currentAccount);
            this.n5 = jk7Var2;
            return jk7Var2;
        }
        return jk7Var;
    }

    public final boolean I2(int i, long j, boolean z) {
        Boolean bool = (Boolean) this.m5.get(j + "_" + i);
        if (bool != null && bool.booleanValue() == z) {
            return true;
        }
        return false;
    }

    public final void I3(vj7 vj7Var) {
        for (int i = 0; i < 2; i++) {
            if (this.N[i] == vj7Var) {
                k5(null);
                getNotificationCenter().k(xw7.r, Boolean.TRUE);
                return;
            }
        }
    }

    public final void I4(long j, TLRPC.PeerSettings peerSettings) {
        Object[] objArr;
        boolean z;
        int i;
        if (peerSettings == null) {
            return;
        }
        SharedPreferences sharedPreferences = this.Z3;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        int i2 = 2;
        if (peerSettings.business_bot_id != 0) {
            edit.putLong(j47.n(j, "dialog_botid"), peerSettings.business_bot_id);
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
        edit.putLong(j47.n(j, "dialog_bar_paying_"), peerSettings.charge_paid_message_stars);
        if (peerSettings.spam && j > 0 && !t2(j)) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean g4 = g4(edit, j, peerSettings.spam);
        int i3 = xw7.S0;
        int i4 = xw7.r;
        if (objArr == null) {
            if (sharedPreferences.getInt("dialog_bar_vis3" + j, 0) == 3) {
                edit.apply();
                if (g4) {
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
        if (l21.a) {
            StringBuilder o = vu8.o(j, "peer settings loaded for ", " add = ");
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
            zf4.b(o.toString());
        }
        String n = j47.n(j, "dialog_bar_vis3");
        if (z) {
            i2 = 1;
        }
        edit.putInt(n, i2);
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
                edit.putInt(j47.n(j, "dialog_bar_distance"), peerSettings.geo_distance);
            } else {
                edit.remove("dialog_bar_distance" + j);
            }
        }
        if (j == getUserConfig().e()) {
            peerSettings.business_bot_id = 1271266957L;
            peerSettings.business_bot_manage_url = "https://telegram.org/";
        }
        edit.apply();
        this.i1.k(j, peerSettings);
        if (g4) {
            getNotificationCenter().k(i4, new Object[0]);
        }
        getNotificationCenter().k(i3, Long.valueOf(j));
    }

    public final void I5(HashSet hashSet) {
        H5(0L);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            H5(((Long) it.next()).longValue());
        }
    }

    public final void J(TLRPC.Dialog dialog, TLRPC.InputPeer inputPeer, long j) {
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (!qi3.B(dialog.id)) {
            long j2 = dialog.id;
            kp6 kp6Var = this.W0;
            if (kp6Var.h(j2) < 0) {
                TLMethod_messages_getHistory tLMethod_messages_getHistory = new TLMethod_messages_getHistory();
                if (inputPeer == null) {
                    inputPeer = l1(dialog.id);
                }
                tLMethod_messages_getHistory.peer = inputPeer;
                tLMethod_messages_getHistory.limit = 1;
                kp6Var.k(dialog.id, Boolean.TRUE);
                if (l21.a) {
                    vu8.r(dialog.id, new StringBuilder("checkLastDialogMessage for "));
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
                        zf4.g(exc, true);
                        j = getMessagesStorage().A(nativeByteBuffer);
                        getConnectionsManager().sendRequest(tLMethod_messages_getHistory, new ig7(this, dialog, j, (byte) 12));
                    }
                    j = getMessagesStorage().A(nativeByteBuffer);
                }
                getConnectionsManager().sendRequest(tLMethod_messages_getHistory, new ig7(this, dialog, j, (byte) 12));
            }
        }
    }

    public final void J0(final long r18, final int r20, long r21, org.telegram.tgnet.TLRPC.InputChannel r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.J0(long, int, long, org.telegram.tgnet.TLRPC$InputChannel):void");
    }

    public final TLRPC.TL_messages_savedReactionsTags J1(long j, boolean z) {
        HashSet hashSet = this.T4;
        if (hashSet != null && hashSet.contains(Long.valueOf(j)) && !z) {
            kp6 kp6Var = this.U4;
            if (kp6Var == null) {
                return null;
            }
            return (TLRPC.TL_messages_savedReactionsTags) kp6Var.f(j);
        }
        HashSet hashSet2 = this.T4;
        if (hashSet2 == null) {
            hashSet2 = new HashSet();
            this.T4 = hashSet2;
        }
        hashSet2.add(Long.valueOf(j));
        getMessagesStorage().a.b(new mf7(this, j, (byte) 9));
        return null;
    }

    public final boolean J2(java.util.ArrayList r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.J2(java.util.ArrayList):boolean");
    }

    public final void J3(e eVar, TLRPC.User user, String str, int i, r11 r11Var, boolean z, boolean z2) {
        if (user == null) {
            return;
        }
        boolean[] zArr = {false};
        if (r11Var != null) {
            r11Var.b = new sn1(zArr, (byte) 6);
            r11Var.d();
        }
        tg7 tg7Var = new tg7(this, eVar, r11Var, zArr, user, str, z, z2, r9);
        uz6 mediaDataController = getMediaDataController();
        long j = user.id;
        HashMap hashMap = mediaDataController.y1;
        TL_bots.BotInfo botInfo = (TL_bots.BotInfo) hashMap.get(j + "_" + j);
        TL_bots.BotInfo[] botInfoArr = {botInfo};
        if (user.bot_has_main_app) {
            tg7Var.run();
        } else if (botInfo == null) {
            uz6 mediaDataController2 = getMediaDataController();
            long j2 = user.id;
            mediaDataController2.K0(j2, j2, false, i, new ug7(this, zArr, botInfoArr, user, i, tg7Var));
        } else {
            tg7Var.run();
        }
    }

    public final boolean J4(String str, SparseIntArray sparseIntArray, SharedPreferences.Editor editor, ArrayList arrayList) {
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
                SharedPreferences sharedPreferences = this.a4;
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

    public final boolean J5(long j, vf9 vf9Var, boolean z) {
        long j2;
        int i;
        if (this.U4 == null) {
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
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) this.U4.f(j2);
                if (tL_messages_savedReactionsTags == null) {
                    if (j2 != 0) {
                        kp6 kp6Var = this.U4;
                        tL_messages_savedReactionsTags = new TLRPC.TL_messages_savedReactionsTags();
                        kp6Var.k(j2, tL_messages_savedReactionsTags);
                    }
                }
                int i3 = 0;
                boolean z3 = false;
                while (i3 < tL_messages_savedReactionsTags.tags.size()) {
                    TLRPC.TL_savedReactionTag tL_savedReactionTag = tL_messages_savedReactionsTags.tags.get(i3);
                    if (vf9Var.f(tL_savedReactionTag.reaction)) {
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
                    tL_savedReactionTag2.reaction = vf9Var.g();
                    tL_savedReactionTag2.count = 1;
                    tL_messages_savedReactionsTags.tags.add(tL_savedReactionTag2);
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void K(boolean z) {
        int i;
        gk7 gk7Var;
        int i2;
        if (getUserConfig().f() != null) {
            if (!this.V4 && ((gk7Var = this.H3) == null || gk7Var.g() || z)) {
                this.V4 = true;
                TLMethod_help_getPeerColors tLMethod_help_getPeerColors = new TLMethod_help_getPeerColors();
                gk7 gk7Var2 = this.H3;
                if (gk7Var2 != null) {
                    i2 = gk7Var2.b;
                } else {
                    i2 = 0;
                }
                tLMethod_help_getPeerColors.hash = i2;
                if (gk7Var2 != null && gk7Var2.g()) {
                    tLMethod_help_getPeerColors.hash = 0;
                }
                getConnectionsManager().sendRequest(tLMethod_help_getPeerColors, new ye7(this, (byte) 19));
            }
            if (!this.W4) {
                gk7 gk7Var3 = this.I3;
                if (gk7Var3 == null || gk7Var3.g() || z) {
                    this.W4 = true;
                    TLMethod_help_getPeerProfileColors tLMethod_help_getPeerProfileColors = new TLMethod_help_getPeerProfileColors();
                    gk7 gk7Var4 = this.I3;
                    if (gk7Var4 != null) {
                        i = gk7Var4.b;
                    } else {
                        i = 0;
                    }
                    tLMethod_help_getPeerProfileColors.hash = i;
                    if (gk7Var4 != null && gk7Var4.g()) {
                        tLMethod_help_getPeerProfileColors.hash = 0;
                    }
                    getConnectionsManager().sendRequest(tLMethod_help_getPeerProfileColors, new ye7(this, (byte) 20));
                }
            }
        }
    }

    public final void K0(TLRPC.Chat chat, TLRPC.User user, cqc cqcVar) {
        if (chat != null) {
            TLMethod_channels_getParticipant tLMethod_channels_getParticipant = new TLMethod_channels_getParticipant();
            tLMethod_channels_getParticipant.channel = h1(chat.id);
            tLMethod_channels_getParticipant.participant = p1(user);
            getConnectionsManager().sendRequest(tLMethod_channels_getParticipant, new di1(cqcVar, (byte) 1));
            return;
        }
        cqcVar.a(null);
    }

    public final void K1() {
        J1(0L, false);
    }

    public final boolean K2() {
        TLRPC.UserFull a2 = a2(getUserConfig().e());
        if (a2 == null) {
            return false;
        }
        return !a2.sponsored_enabled;
    }

    public final void K3(String str, final e eVar, final int i, final r11 r11Var) {
        TLRPC.Chat chat;
        TLRPC.User user;
        if (str != null && eVar != null) {
            TLObject e2 = e2(str);
            if (e2 instanceof TLRPC.User) {
                user = (TLRPC.User) e2;
                if (!user.min) {
                    chat = null;
                }
                user = null;
                chat = null;
            } else {
                if (e2 instanceof TLRPC.Chat) {
                    TLRPC.Chat chat2 = (TLRPC.Chat) e2;
                    if (!chat2.min) {
                        chat = chat2;
                        user = null;
                    }
                }
                user = null;
                chat = null;
            }
            if (user != null) {
                L3(user, null, eVar, i);
            } else if (chat != null) {
                L3(null, chat, eVar, 1);
            } else if (eVar.getParentActivity() != null) {
                final de[] deVarArr = {new de(3, null, eVar.getParentActivity())};
                final boolean[] zArr = {false};
                getMessagesController().c2().a(str, null, new cqc() {
                    @Override
                    public final void a(Object obj) {
                        Long l = (Long) obj;
                        r11 r11Var2 = r11Var;
                        de[] deVarArr2 = deVarArr;
                        try {
                            if (r11Var2 != null) {
                                r11Var2.b();
                            } else {
                                deVarArr2[0].dismiss();
                            }
                        } catch (Exception unused) {
                        }
                        deVarArr2[0] = null;
                        e eVar2 = eVar;
                        eVar2.setVisibleDialog(null);
                        if (!zArr[0]) {
                            if (l != null) {
                                int i2 = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
                                pk7 pk7Var = pk7.this;
                                if (i2 < 0) {
                                    pk7Var.L3(null, pk7Var.M0(Long.valueOf(-l.longValue())), eVar2, 1);
                                } else {
                                    pk7Var.L3(pk7Var.Z1(l), null, eVar2, i);
                                }
                            } else if (eVar2.getParentActivity() != null) {
                                try {
                                    if (eVar2 instanceof zv1) {
                                        ((zv1) eVar2).Sb();
                                    }
                                    j41.b0(eVar2).t(wi6.M0(2131747731, null), null).j();
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                }
                            }
                        }
                    }
                });
                if (r11Var != null) {
                    r11Var.b = new sn1(zArr, (byte) 5);
                    r11Var.d();
                    return;
                }
                bm.h3(new vn6(deVarArr, zArr, eVar, (byte) 24), 500L);
            }
        }
    }

    public final void K4(long j, TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags) {
        getMessagesStorage().a.b(new kx6(this, j, tL_messages_savedReactionsTags, (byte) 6));
    }

    public final void K5() {
        byte b;
        long j;
        int i;
        long j2;
        long j3;
        byte b2;
        int i2;
        int i3;
        kp6 kp6Var;
        boolean z;
        int i4;
        boolean z2;
        long currentTimeMillis = System.currentTimeMillis();
        int i5 = 0;
        G(false);
        ArrayList arrayList = this.M1;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList2 = this.K1;
        int size = arrayList2.size();
        int i6 = 0;
        while (true) {
            b = 1;
            if (i6 >= size) {
                break;
            }
            ik7 ik7Var = (ik7) arrayList2.get(i6);
            if (ik7Var.f <= elapsedRealtime) {
                P(ik7Var);
                arrayList2.remove(i6);
                this.L1.l(ik7Var.a);
                i6--;
                size--;
            }
            i6++;
        }
        int size2 = arrayList.size();
        int i7 = 0;
        while (i7 < size2) {
            ik7 ik7Var2 = (ik7) arrayList.get(i7);
            if (ik7Var2.f <= elapsedRealtime) {
                P(ik7Var2);
                arrayList.remove(i7);
                this.N1.remove(ik7Var2.a + "_" + ik7Var2.b);
                i7 += -1;
                size2 += -1;
            }
            i7++;
        }
        swa n = swa.n(this.currentAccount);
        if (n.getUserConfig().o()) {
            uwa uwaVar = n.O;
            if (!uwaVar.c || !uwaVar.b.isEmpty()) {
                uwaVar.l();
            }
            if (!n.x) {
                n.x = true;
                bm.g3(new ft6((byte) 28));
                n.v("launch: " + vwa.e(a.b) + " primary=" + n.r() + " frozen=" + n.a + " state=" + swa.g(n.c));
                if (n.r()) {
                    if (!n.a && !n.p()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    n.d("launch", z2);
                } else {
                    TL_account.simBindState simbindstate = n.c;
                    if (n.getMessagesController().n4.C.f || n.a || (simbindstate != null && (simbindstate.required || simbindstate.restricted || simbindstate.limited))) {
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
                if (!this.c4 && getConnectionsManager().getPauseTime() == 0 && a.w && !a.F) {
                    if (a.H != 0 && Math.abs(a.H - System.currentTimeMillis()) > 1000 && this.G2 != 1 && (this.E2 == 0 || Math.abs(System.currentTimeMillis() - this.E2) >= 55000 || this.H2)) {
                        this.G2 = (byte) 1;
                        if (this.F2 != 0) {
                            getConnectionsManager().cancelRequest(this.F2, true);
                        }
                        TLMethod_account_updateStatus tLMethod_account_updateStatus = new TLMethod_account_updateStatus();
                        tLMethod_account_updateStatus.offline = false;
                        this.F2 = getConnectionsManager().sendRequest(tLMethod_account_updateStatus, new ye7(this, (byte) 8));
                    }
                } else if (this.G2 != 2 && !this.H2 && Math.abs(System.currentTimeMillis() - getConnectionsManager().getPauseTime()) >= 2000) {
                    this.G2 = (byte) 2;
                    if (this.F2 != 0) {
                        getConnectionsManager().cancelRequest(this.F2, true);
                    }
                    TLMethod_account_updateStatus tLMethod_account_updateStatus2 = new TLMethod_account_updateStatus();
                    tLMethod_account_updateStatus2.offline = true;
                    this.F2 = getConnectionsManager().sendRequest(tLMethod_account_updateStatus2, new ye7(this, (byte) 9));
                }
                if (this.P0.m() != 0) {
                    for (int i8 = 0; i8 < this.P0.m(); i8++) {
                        long j6 = this.P0.j(i8);
                        if (Math.abs(currentTimeMillis - this.Q0.valueAt(i8)) >= 1500) {
                            if (l21.a) {
                                zf4.b("QUEUE CHANNEL " + j6 + " UPDATES WAIT TIMEOUT - CHECK QUEUE");
                            }
                            S3(0, j6);
                        }
                    }
                }
                for (int i9 = 0; i9 < 3; i9++) {
                    if (Y1(i9) != 0 && Math.abs(currentTimeMillis - Y1(i9)) >= 1500) {
                        if (l21.a) {
                            zf4.b(i9 + " QUEUE UPDATES WAIT TIMEOUT - CHECK QUEUE");
                        }
                        c4(i9, 0);
                    }
                }
            }
            int currentTime2 = getConnectionsManager().getCurrentTime();
            if (Math.abs(System.currentTimeMillis() - this.F0) >= 5000) {
                this.F0 = System.currentTimeMillis();
                if (this.C0.m() != 0) {
                    int i10 = 0;
                    while (true) {
                        int m = this.C0.m();
                        kp6Var = this.C0;
                        if (i10 >= m) {
                            break;
                        }
                        long j7 = kp6Var.j(i10);
                        TLMethod_messages_getMessagesViews tLMethod_messages_getMessagesViews = new TLMethod_messages_getMessagesViews();
                        tLMethod_messages_getMessagesViews.peer = l1(j7);
                        tLMethod_messages_getMessagesViews.id = (ArrayList) this.C0.n(i10);
                        if (i10 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        tLMethod_messages_getMessagesViews.increment = z;
                        getConnectionsManager().sendRequest(tLMethod_messages_getMessagesViews, new ig7(this, j7, tLMethod_messages_getMessagesViews, (byte) 6));
                        i10++;
                        currentTime2 = currentTime2;
                        j4 = j4;
                    }
                    j = j4;
                    i = currentTime2;
                    kp6Var.b();
                } else {
                    j = 1000;
                    i = currentTime2;
                }
                if (this.E0 > 0) {
                    bm.g3(new rf7(this, i, (byte) 2));
                }
            } else {
                j = 1000;
                i = currentTime2;
            }
            if (!this.c0.isEmpty()) {
                ArrayList arrayList3 = null;
                for (Map.Entry entry : this.c0.entrySet()) {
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
                        this.c0.remove((Long) obj);
                    }
                    bm.g3(new cg7(this, (byte) 29));
                }
            }
            if (this.s0.size() != 0) {
                int i12 = 0;
                while (i12 < this.s0.size()) {
                    long keyAt = this.s0.keyAt(i12);
                    if (this.s0.valueAt(i12) < System.currentTimeMillis() / j) {
                        this.s0.delete(keyAt);
                        i12--;
                        if (this.t0.h(keyAt) >= 0) {
                            I0(keyAt);
                        }
                    }
                    i12++;
                }
            }
            if (this.u0.size() != 0) {
                long elapsedRealtime2 = SystemClock.elapsedRealtime() / j;
                int i13 = 0;
                while (i13 < this.u0.size()) {
                    long keyAt2 = this.u0.keyAt(i13);
                    if (this.u0.valueAt(i13) < elapsedRealtime2) {
                        int h = this.t0.h(keyAt2);
                        LongSparseIntArray longSparseIntArray = this.u0;
                        if (h >= 0) {
                            longSparseIntArray.put(keyAt2, (int) (300 + elapsedRealtime2));
                        } else {
                            longSparseIntArray.delete(keyAt2);
                            i13--;
                        }
                        TLMethod_messages_getOnlines tLMethod_messages_getOnlines = new TLMethod_messages_getOnlines();
                        tLMethod_messages_getOnlines.peer = l1(-keyAt2);
                        getConnectionsManager().sendRequest(tLMethod_messages_getOnlines, new ve7(this, keyAt2, (byte) 12));
                    }
                    i13++;
                }
            }
            if (this.Y.isEmpty() && this.e0 == this.Y.size()) {
                j2 = currentTimeMillis;
                b2 = 1;
                j3 = 0;
            } else {
                ArrayList arrayList4 = new ArrayList(this.Y.keySet());
                int i14 = 0;
                byte b3 = 0;
                while (i14 < arrayList4.size()) {
                    Long l = (Long) arrayList4.get(i14);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.Y.get(l);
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
                                    hk7 hk7Var = (hk7) arrayList6.get(i16);
                                    if (hk7Var.c instanceof TLRPC.TL_sendMessageGamePlayAction) {
                                        i3 = 30000;
                                    } else {
                                        i3 = 5900;
                                    }
                                    byte b4 = b;
                                    int i17 = i15;
                                    long j9 = currentTimeMillis;
                                    if (hk7Var.a + i3 < j9) {
                                        arrayList6.remove(hk7Var);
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
                        this.Y.remove(l);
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
                E5();
                if (b3 != 0) {
                    b2 = b7;
                    bm.g3(new ai7(this, b2));
                } else {
                    b2 = b7;
                }
            }
            if (p0c.o == b2 && Math.abs(j2 - u5) >= 60) {
                bm.g3(this.C2);
                u5 = j2;
            }
            if (getUserConfig().k0 != null && Math.abs(j2 - v5) >= 60) {
                bm.g3(this.D2);
                v5 = j2;
            }
            if (this.f2 != j3 && Math.abs(SystemClock.elapsedRealtime() - this.f2) >= 10800000) {
                PushListenerController.sendRegistrationToServer(hqa.e, hqa.f);
            }
            getLocationController().t();
            L(false);
            if (this.A2 <= getConnectionsManager().getCurrentTime() && !this.z2 && getUserConfig().o()) {
                this.z2 = true;
                getConnectionsManager().sendRequest(new TLMethod_help_getTermsOfServiceUpdate(), new ye7(this, (byte) 0));
            }
        }
    }

    public final void L(boolean z) {
        String str;
        boolean z2 = false;
        if (z && this.p2) {
            this.p2 = false;
        }
        if ((z || this.o2 <= getConnectionsManager().getCurrentTime()) && !this.p2) {
            if (this.q2 != 0) {
                getConnectionsManager().cancelRequest(this.q2, true);
                this.q2 = 0;
            }
            SharedPreferences e1 = e1();
            e1.getBoolean("proxy_enabled", false);
            String string = e1.getString("proxy_ip", "");
            String string2 = e1.getString("proxy_secret", "");
            if (this.u2 != 0 && this.v2 == 0 && (str = this.y2) != null) {
                if (!str.equals(string + string2)) {
                    z2 = true;
                }
            }
            int i = this.r2 + 1;
            this.r2 = i;
            this.p2 = true;
            this.q2 = getConnectionsManager().sendRequest(new TLMethod_help_getPromoData(), new fi(this, i, string, string2, (byte) 6));
            if (z2) {
                this.u2 = 0L;
                this.y2 = null;
                this.o2 = getConnectionsManager().getCurrentTime() + 3600;
                e1().edit().putLong("proxy_dialog", this.u2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", this.o2).commit();
                bm.g3(new ai7(this, (byte) 18));
            }
        }
    }

    public final qj7 L0(long j) {
        qj7 qj7Var;
        TLMethod_channels_getChannelRecommendations tLMethod_channels_getChannelRecommendations;
        if (this.S4 == null) {
            this.S4 = new HashMap();
        }
        boolean p = getUserConfig().p();
        if (this.S4.containsKey(Long.valueOf(j))) {
            qj7Var = (qj7) this.S4.get(Long.valueOf(j));
            if (qj7Var == null || qj7Var.a == p) {
                return qj7Var;
            }
        } else {
            qj7Var = null;
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i > 0) {
            TLMethod_bots_getBotRecommendations tLMethod_bots_getBotRecommendations = new TLMethod_bots_getBotRecommendations();
            tLMethod_bots_getBotRecommendations.bot = q1(j);
            tLMethod_channels_getChannelRecommendations = tLMethod_bots_getBotRecommendations;
        } else {
            TLMethod_channels_getChannelRecommendations tLMethod_channels_getChannelRecommendations2 = new TLMethod_channels_getChannelRecommendations();
            if (i != 0) {
                tLMethod_channels_getChannelRecommendations2.channel = h1(-j);
            }
            tLMethod_channels_getChannelRecommendations = tLMethod_channels_getChannelRecommendations2;
        }
        this.S4.put(Long.valueOf(j), null);
        getConnectionsManager().sendRequest(tLMethod_channels_getChannelRecommendations, new hz6(this, p, j, (byte) 1));
        return qj7Var;
    }

    public final String L1(TLRPC.Reaction reaction) {
        TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags;
        boolean z;
        kp6 kp6Var = this.U4;
        if (kp6Var == null || (tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) kp6Var.f(0L)) == null) {
            return null;
        }
        for (int i = 0; i < tL_messages_savedReactionsTags.tags.size(); i++) {
            TLRPC.Reaction reaction2 = tL_messages_savedReactionsTags.tags.get(i).reaction;
            Paint paint = wf9.T;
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

    public final void L3(org.telegram.tgnet.TLRPC.User r8, org.telegram.tgnet.TLRPC.Chat r9, org.telegram.ui.ActionBar.e r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.L3(org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.ui.ActionBar.e, int):void");
    }

    public final void L4(o0c o0cVar, n0c n0cVar, boolean z, boolean z2) {
        TLRPC.TL_theme tL_theme;
        if (n0cVar != null) {
            tL_theme = n0cVar.r;
        } else {
            tL_theme = o0cVar.G;
        }
        if (tL_theme != null) {
            TLMethod_account_saveTheme tLMethod_account_saveTheme = new TLMethod_account_saveTheme();
            TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
            tL_inputTheme.id = tL_theme.id;
            tL_inputTheme.access_hash = tL_theme.access_hash;
            tLMethod_account_saveTheme.theme = tL_inputTheme;
            tLMethod_account_saveTheme.unsave = z2;
            getConnectionsManager().sendRequest(tLMethod_account_saveTheme, new eh2((byte) 0));
            getConnectionsManager().resumeNetworkMaybe();
        }
        if (!z2) {
            j2(o0cVar, n0cVar, z);
        }
    }

    public final void L5(String str, TLObject tLObject, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            ConcurrentHashMap concurrentHashMap = this.e;
            concurrentHashMap.remove(str);
            if (z) {
                concurrentHashMap.put(str.toLowerCase(), tLObject);
            }
        }
    }

    public final void M(long j, long j2, SparseBooleanArray sparseBooleanArray) {
        N(j, j2, sparseBooleanArray, false);
    }

    public final TLRPC.Chat M0(Long l) {
        return (TLRPC.Chat) this.b.get(l);
    }

    public final TLRPC.TL_channels_sendAsPeers M1(long j) {
        return N1(j, false);
    }

    public final boolean M2(long j) {
        String str = "dialog_bar_vis3" + j;
        SharedPreferences sharedPreferences = this.Z3;
        if (sharedPreferences.getInt(str, 0) != 2 || (!j47.v("dialog_bar_report", j, sharedPreferences, false) && !j47.v("dialog_bar_block", j, sharedPreferences, false))) {
            return false;
        }
        return true;
    }

    public final void M3(int i) {
        boolean z;
        ArrayList arrayList;
        TLRPC.User f;
        if (i == 1) {
            Context context = a.b;
            int i2 = this.currentAccount;
            long e = getUserConfig().e();
            if (e == 0) {
                Object obj = y95.g;
            } else {
                synchronized (y95.g) {
                    ArrayList o = y95.o(context, e);
                    int size = o.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = o.get(i3);
                        i3++;
                        new y95(i2, context, (String) obj2).C();
                    }
                }
            }
            if (getUserConfig().d && hqa.f.length() == 0) {
                TLMethod_account_unregisterDevice tLMethod_account_unregisterDevice = new TLMethod_account_unregisterDevice();
                tLMethod_account_unregisterDevice.token = hqa.f;
                tLMethod_account_unregisterDevice.token_type = hqa.e;
                for (int i4 = 0; i4 < 4; i4++) {
                    znc h = znc.h(i4);
                    if (i4 != this.currentAccount && h.o()) {
                        tLMethod_account_unregisterDevice.other_uids.add(Long.valueOf(h.e()));
                    }
                }
                getConnectionsManager().sendRequest(tLMethod_account_unregisterDevice, new eh2((byte) 0));
            }
            TLMethod_auth_logOut tLMethod_auth_logOut = new TLMethod_auth_logOut();
            ConnectionsManager connectionsManager = getConnectionsManager();
            swa n = swa.n(this.currentAccount);
            Utilities.d.b(new kz6(n, n.O.f(), new uf7(connectionsManager, tLMethod_auth_logOut, (byte) 16), (byte) 24));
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
        be4.a(be4.k.d(this.currentAccount, 0, 0, false));
        ndf.a(this.currentAccount);
        ArrayList arrayList2 = (ArrayList) getNotificationCenter().a.get(xw7.J2);
        if (arrayList2 == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(arrayList2.size());
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                tw7 tw7Var = (tw7) arrayList2.get(i5);
                if (tw7Var instanceof ww7) {
                    tw7Var = (tw7) ((ww7) tw7Var).b.get();
                }
                if (tw7Var != null) {
                    arrayList.add(tw7Var);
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
        if (znc.t0 == this.currentAccount) {
            int i7 = 0;
            while (true) {
                if (i7 < 4) {
                    if (znc.h(i7).o()) {
                        break;
                    }
                    i7++;
                } else {
                    i7 = -1;
                    break;
                }
            }
            if (i7 != -1) {
                znc.t0 = i7;
                znc.h(0).u(false);
                LaunchActivity launchActivity = LaunchActivity.L1;
                if (launchActivity != null) {
                    launchActivity.K();
                }
            }
        }
        getNotificationCenter().k(xw7.J2, new Object[0]);
        en7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new em7(messagesStorage, false, (byte) 1));
        O();
        yx2 contactsController = getContactsController();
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
                        if (znc.h(i9).f() != null) {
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

    public final void M4(defpackage.o0c r20, defpackage.n0c r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.M4(o0c, n0c):void");
    }

    public final void M5(boolean z, boolean z2) {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.s5;
        if (tL_webBrowserSettings != null) {
            tL_webBrowserSettings.open_external_browser = z;
            tL_webBrowserSettings.display_close_button = z2;
            h5(tL_webBrowserSettings);
        }
        TLMethod_account_updateWebBrowserSettings tLMethod_account_updateWebBrowserSettings = new TLMethod_account_updateWebBrowserSettings();
        tLMethod_account_updateWebBrowserSettings.open_external_browser = z;
        tLMethod_account_updateWebBrowserSettings.display_close_button = z2;
        getConnectionsManager().sendRequestTyped(tLMethod_account_updateWebBrowserSettings, new tc((byte) 0), new yf7(this, (byte) 1));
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
                throw new UnsupportedOperationException("Method not decompiled: defpackage.xe7.run():void");
            }
        });
    }

    public final TLRPC.ChatFull N0(long j) {
        return (TLRPC.ChatFull) this.e1.f(j);
    }

    public final TLRPC.TL_channels_sendAsPeers N1(long j, boolean z) {
        kp6 kp6Var;
        TLRPC.Chat M0;
        if (z) {
            kp6Var = this.x1;
        } else {
            kp6Var = this.w1;
        }
        kp6 kp6Var2 = kp6Var;
        lk7 lk7Var = (lk7) kp6Var2.f(j);
        if (lk7Var != null) {
            return lk7Var.a;
        }
        if (!z && ((M0 = M0(Long.valueOf(-j))) == null || !bf2.k(M0))) {
            return null;
        }
        ?? obj = new Object();
        kp6Var2.k(j, obj);
        TLMethod_channels_getSendAs tLMethod_channels_getSendAs = new TLMethod_channels_getSendAs();
        tLMethod_channels_getSendAs.peer = l1(j);
        tLMethod_channels_getSendAs.for_live_stories = z;
        getConnectionsManager().sendRequest(tLMethod_channels_getSendAs, new wt0(this, kp6Var2, j, (lk7) obj, z));
        return null;
    }

    public final boolean N2() {
        return !"disabled".equals(this.n4.Z2.f);
    }

    public final boolean N3(long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        TLRPC.InputPeer inputPeer2;
        NativeByteBuffer nativeByteBuffer;
        long A;
        TLRPC.Dialog dialog = (TLRPC.Dialog) this.T.f(j);
        if (dialog != null) {
            if (dialog.pinned == z) {
                return true;
            }
            int i = dialog.folder_id;
            ArrayList W0 = W0(i);
            dialog.pinned = z;
            if (z) {
                int i2 = 0;
                for (int i3 = 0; i3 < W0.size(); i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) W0.get(i3);
                    if (!(dialog2 instanceof TLRPC.TL_dialogFolder)) {
                        if (!dialog2.pinned) {
                            if (dialog2.id != this.u2) {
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
            k5(null);
            if (!z && !W0.isEmpty() && o40.h(1, W0) == dialog && !this.W1.get(i)) {
                ho4.v(1, W0);
            }
            getNotificationCenter().k(xw7.r, new Object[0]);
            if (!qi3.B(j) && j2 != -1) {
                TLMethod_messages_toggleDialogPin tLMethod_messages_toggleDialogPin = new TLMethod_messages_toggleDialogPin();
                tLMethod_messages_toggleDialogPin.pinned = z;
                if (inputPeer == null) {
                    inputPeer2 = l1(j);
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
                            zf4.g(e, true);
                            nativeByteBuffer = nativeByteBuffer2;
                            A = getMessagesStorage().A(nativeByteBuffer);
                            getConnectionsManager().sendRequest(tLMethod_messages_toggleDialogPin, new ve7(this, A, (byte) 9));
                            en7 messagesStorage = getMessagesStorage();
                            messagesStorage.a.b(new gl7(messagesStorage, dialog.pinnedNum, j, (byte) 3));
                            return true;
                        }
                        A = getMessagesStorage().A(nativeByteBuffer);
                    } else {
                        A = j2;
                    }
                    getConnectionsManager().sendRequest(tLMethod_messages_toggleDialogPin, new ve7(this, A, (byte) 9));
                }
            }
            en7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new gl7(messagesStorage2, dialog.pinnedNum, j, (byte) 3));
            return true;
        }
        return false;
    }

    public final void N4() {
        StringBuilder sb = new StringBuilder();
        Iterator it = this.q4.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(num);
        }
        this.a4.edit().putString("unreadOnlyFilters", sb.toString()).apply();
    }

    public final void O() {
        yx2 contactsController = getContactsController();
        contactsController.Z.clear();
        contactsController.a0.clear();
        contactsController.b0.clear();
        contactsController.f0.clear();
        contactsController.g0.clear();
        contactsController.h0.clear();
        contactsController.j0.clear();
        contactsController.i0.clear();
        contactsController.k0.clear();
        contactsController.x.clear();
        contactsController.l0.clear();
        contactsController.m0.clear();
        contactsController.c0.clear();
        contactsController.d0.clear();
        contactsController.e0.clear();
        contactsController.b = false;
        contactsController.e = false;
        contactsController.n = false;
        contactsController.h = false;
        contactsController.r = false;
        contactsController.w = "";
        contactsController.G = (byte) 0;
        contactsController.H = (byte) 0;
        contactsController.I = 0;
        Arrays.fill(contactsController.J, 0);
        contactsController.K = null;
        contactsController.L = null;
        contactsController.M = null;
        contactsController.N = null;
        contactsController.O = null;
        contactsController.P = null;
        contactsController.Q = null;
        contactsController.V = null;
        contactsController.W = null;
        contactsController.R = null;
        contactsController.S = null;
        Utilities.e.b(new ex2(contactsController, (byte) 4));
        MediaController.y().j();
        vy7 notificationsController = getNotificationsController();
        notificationsController.w.clear();
        notificationsController.x.clear();
        notificationsController.R = false;
        vy7.l0.b(new jy7(notificationsController, (byte) 2));
        pia sendMessagesHelper = getSendMessagesHelper();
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
        sendMessagesHelper.E.b();
        sendMessagesHelper.F.clear();
        sendMessagesHelper.G.clear();
        sendMessagesHelper.H.o();
        q8a secretChatHelper = getSecretChatHelper();
        secretChatHelper.a.clear();
        secretChatHelper.e.clear();
        secretChatHelper.b.clear();
        secretChatHelper.c.clear();
        secretChatHelper.d.clear();
        secretChatHelper.f.clear();
        secretChatHelper.h.clear();
        secretChatHelper.n = false;
        qk6 locationController = getLocationController();
        locationController.J.clear();
        locationController.K.b();
        locationController.c.b();
        locationController.H.b();
        locationController.d.b();
        qk6.s();
        Utilities.d.b(new hk6(locationController, (byte) 2));
        uz6 mediaDataController = getMediaDataController();
        int i = 0;
        while (true) {
            ArrayList[] arrayListArr = mediaDataController.g0;
            if (i >= arrayListArr.length) {
                break;
            }
            ArrayList arrayList = arrayListArr[i];
            if (arrayList != null) {
                arrayList.clear();
            }
            mediaDataController.h0[i] = false;
            mediaDataController.i0[i] = false;
            i++;
        }
        for (int i2 = 0; i2 < 4; i2++) {
            mediaDataController.Y[i2] = 0;
            mediaDataController.Z[i2] = 0;
            mediaDataController.H[i2].clear();
            mediaDataController.W[i2] = false;
            mediaDataController.X[i2] = false;
        }
        mediaDataController.q1.b();
        int[] iArr = mediaDataController.r0;
        iArr[0] = 0;
        long[] jArr = mediaDataController.q0;
        jArr[0] = 0;
        iArr[1] = 0;
        jArr[1] = 0;
        mediaDataController.e0.clear();
        mediaDataController.f0.clear();
        mediaDataController.d0.b();
        mediaDataController.u0[0].b();
        mediaDataController.t0[0].clear();
        mediaDataController.u0[1].b();
        mediaDataController.t0[1].clear();
        mediaDataController.v0[0].clear();
        mediaDataController.v0[1].clear();
        mediaDataController.j0.clear();
        mediaDataController.J.b();
        mediaDataController.K.b();
        mediaDataController.O.clear();
        mediaDataController.R.clear();
        mediaDataController.S.b();
        mediaDataController.T.clear();
        boolean[] zArr = mediaDataController.x0;
        zArr[0] = false;
        boolean[] zArr2 = mediaDataController.y0;
        zArr2[0] = false;
        zArr[1] = false;
        zArr2[1] = false;
        mediaDataController.k0 = false;
        mediaDataController.l0 = false;
        mediaDataController.C1.clear();
        if (Build.VERSION.SDK_INT >= 25) {
            Utilities.e.b(new ft6((byte) 2));
        }
        mediaDataController.b0.clear();
        mediaDataController.o1 = false;
        mediaDataController.n1 = false;
        mediaDataController.j1.clear();
        mediaDataController.k1.clear();
        mediaDataController.l1.clear();
        mediaDataController.m1.clear();
        bm.g3(new tw6(mediaDataController, (byte) 5));
        mediaDataController.u1.b();
        mediaDataController.v1.b();
        mediaDataController.w1.edit().clear().apply();
        mediaDataController.r1.b();
        mediaDataController.l().edit().clear().apply();
        mediaDataController.y1.clear();
        mediaDataController.A1.clear();
        mediaDataController.B1.b();
        getColorPalette().a();
        this.l4.i();
        H1().a();
        c cVar = c.U[this.currentAccount];
        if (cVar != null) {
            y95.A(cVar.N);
            cVar.K.clear();
            cVar.R.clear();
            WalletEngine2 walletEngine2 = cVar.b;
            if (walletEngine2 != null) {
                walletEngine2.close();
                cVar.b = null;
                cVar.d = null;
            }
            e95 e95Var = cVar.o;
            if (e95Var != null) {
                e95Var.b();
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
            ia5 ia5Var = cVar.t;
            if (ia5Var != null) {
                ia5Var.h();
                cVar.t = null;
            }
            bm.r(cVar.I);
            bm.r(cVar.J);
            synchronized (c.class) {
                if (c.U[cVar.a] == cVar) {
                    c.U[cVar.a] = null;
                }
            }
        }
        int i4 = this.currentAccount;
        u95 u95Var = u95.s[i4];
        if (u95Var != null) {
            int i5 = u95Var.a;
            if (u95Var.e >= 0) {
                ConnectionsManager.getInstance(i5).cancelRequest(u95Var.e, true);
                u95Var.e = -1;
            }
            u95Var.b();
            bm.r(u95Var.h);
            bm.r(u95Var.i);
            u95Var.g = -1;
            u95Var.f = null;
            u95Var.m = -1L;
            u95Var.j = 0;
            u95Var.l = false;
            u95Var.b = null;
            u95Var.c = 0L;
            u95Var.d = 0L;
            u95Var.k = 0;
            u95Var.q.clear();
            u95.l(i5).edit().clear().apply();
        }
        u95.l(i4).edit().clear().apply();
        yhb yhbVar = this.g0;
        if (yhbVar != null) {
            yhbVar.p();
        }
        rlc rlcVar = this.i0;
        if (rlcVar != null) {
            rlcVar.a();
        }
        Utilities.d.b(new owa(swa.n(this.currentAccount), (byte) 0));
        this.p3 = false;
        om3.G4[this.currentAccount] = false;
        this.Z3.edit().clear().commit();
        this.b4.edit().putLong("lastGifLoadTime", 0L).putLong("lastStickersLoadTime", 0L).putLong("lastStickersLoadTimeMask", 0L).putLong("lastStickersLoadTimeFavs", 0L).commit();
        j47.i(this.a4.edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("gifhint"), "reminderhint", "soundHint", "dcDomainName2", "webFileDatacenterId").remove("themehint").remove("showFiltersTooltip").remove("transcribeButtonPressed").commit();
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
        this.E1.b();
        this.F1.b();
        this.G1.b();
        this.H1.b();
        this.I1.b();
        this.y1.clear();
        this.z1.b();
        this.A1.clear();
        this.B1.b();
        this.C1.clear();
        this.D1.b();
        this.v1.b();
        this.w1.b();
        this.x1.b();
        this.T.b();
        this.R.clear();
        this.j2.clear();
        this.S.clear();
        this.r.b();
        this.d1.b();
        this.e1.b();
        this.h.clear();
        this.o1.clear();
        this.g1.b();
        this.w.clear();
        this.x.b();
        this.M4.clear();
        this.L4.clear();
        this.O4.b();
        this.N4.clear();
        this.n.clear();
        this.u1.clear();
        this.C0.b();
        this.D0.b();
        this.E0 = 0;
        this.F.clear();
        this.E.clear();
        this.s4.clear();
        this.r4.clear();
        this.y.clear();
        this.O = Integer.MAX_VALUE;
        this.P = false;
        this.Q.clear();
        this.G.clear();
        this.H.clear();
        this.I.clear();
        this.J.clear();
        this.M.clear();
        this.K.clear();
        this.L.clear();
        this.X.clear();
        this.V.b();
        this.s1.b();
        this.t1.clear();
        this.d.clear();
        this.e.clear();
        this.N2 = null;
        this.X4.b();
        this.Y4.clear();
        this.b.clear();
        this.U.b();
        this.W.clear();
        this.Y.clear();
        this.Z.b();
        this.a0.b();
        this.c0.clear();
        this.m0.b();
        this.w0.b();
        this.x0.b();
        this.e0 = 0;
        vj7[] vj7VarArr = this.N;
        vj7VarArr[1] = null;
        vj7VarArr[0] = null;
        this.I0.clear();
        this.L0.clear();
        this.M0 = false;
        this.O0.clear();
        this.N0 = false;
        this.c4 = false;
        Utilities.d.b(new ai7(this, (byte) 15));
        this.p0.clear();
        this.q0.clear();
        this.r0.clear();
        this.z0.clear();
        int i8 = 0;
        while (true) {
            kp6[] kp6VarArr = this.b0;
            if (i8 >= kp6VarArr.length) {
                break;
            }
            kp6 kp6Var = kp6VarArr[i8];
            if (kp6Var != null) {
                kp6Var.b();
            }
            i8++;
        }
        this.j1.clear();
        this.k1.clear();
        this.l1.clear();
        this.J1.b();
        this.n1.clear();
        this.p1.clear();
        this.q1.clear();
        this.r1.clear();
        this.T1 = false;
        this.U1.clear();
        this.V1.clear();
        this.W1.clear();
        this.X1.clear();
        this.z2 = false;
        this.A2 = 0;
        this.o2 = 0;
        this.p2 = false;
        this.Y1 = false;
        this.P1 = 0;
        this.Q1 = null;
        this.R1 = null;
        this.O1 = false;
        this.y0 = false;
        this.A0 = -1;
        this.B0 = false;
        this.d2 = false;
        this.c2 = false;
        this.g2 = false;
        this.E2 = 0L;
        this.H2 = false;
        this.e2 = false;
        this.b2 = true;
        this.I2 = null;
        this.L2 = null;
        this.M2 = null;
        this.K2.clear();
        this.T0.b();
        this.F2 = 0;
        this.G2 = (byte) 0;
        Utilities.d.b(new ai7(this, (byte) 16));
        if (this.S1 != null) {
            Utilities.d.a(this.S1);
            this.S1 = null;
        }
        h();
        bm.g3(new ai7(this, (byte) 17));
    }

    public final int O0(long j) {
        TLRPC.ChatFull N0 = u1(this.currentAccount).N0(-j);
        if (N0 != null && (!(N0 instanceof TLRPC.TL_chatFull) ? (N0.flags2 & 8192) != 0 : (N0.flags & 1048576) != 0)) {
            return N0.reactions_limit;
        }
        return this.n4.y3.f();
    }

    public final long O1(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i > 0) {
            if (j == getUserConfig().e()) {
                return 0L;
            }
            TLRPC.UserFull a2 = a2(j);
            if (a2 != null) {
                return a2.send_paid_messages_stars;
            }
            TLRPC.User Z1 = Z1(Long.valueOf(j));
            if (Z1 != null && Z1.send_paid_messages_stars > 0) {
                return qi3.j(Q2(Z1.id));
            }
        } else if (i < 0) {
            long j2 = -j;
            TLRPC.Chat M0 = M0(Long.valueOf(j2));
            if (bf2.N(M0)) {
                return 0L;
            }
            if (bf2.p0(M0) && bf2.A(this.currentAccount, M0, 24)) {
                return 0L;
            }
            TLRPC.ChatFull N0 = N0(j2);
            if (N0 != null) {
                return N0.send_paid_messages_stars;
            }
            if (M0 != null) {
                return M0.send_paid_messages_stars;
            }
        }
        return 0L;
    }

    public final boolean O2() {
        return !"disabled".equals(this.n4.Y2.f);
    }

    public final void O3(TLRPC.Chat chat, TLRPC.User user, int i, boolean z, boolean z2, boolean z3) {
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
        tLMethod_messages_updatePinnedMessage.peer = l1(j);
        tLMethod_messages_updatePinnedMessage.id = i;
        tLMethod_messages_updatePinnedMessage.unpin = z;
        tLMethod_messages_updatePinnedMessage.silent = !z3;
        tLMethod_messages_updatePinnedMessage.pm_oneside = z2;
        getConnectionsManager().sendRequest(tLMethod_messages_updatePinnedMessage, new ii7(this, i, chat, user, z));
    }

    public final void O4(java.io.File r9, defpackage.j0c r10, boolean r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.O4(java.io.File, j0c, boolean, long):void");
    }

    public final void P(ik7 ik7Var) {
        TLMethod_messages_readHistory tLMethod_messages_readHistory;
        if (ik7Var.b != 0 && ik7Var.c == 0) {
            TLMethod_messages_readDiscussion tLMethod_messages_readDiscussion = new TLMethod_messages_readDiscussion();
            tLMethod_messages_readDiscussion.msg_id = (int) ik7Var.b;
            tLMethod_messages_readDiscussion.peer = l1(ik7Var.a);
            tLMethod_messages_readDiscussion.read_max_id = ik7Var.d;
            getConnectionsManager().sendRequest(tLMethod_messages_readDiscussion, new eh2((byte) 0));
            return;
        }
        boolean B = qi3.B(ik7Var.a);
        long j = ik7Var.a;
        if (!B) {
            TLRPC.InputPeer l1 = l1(j);
            if (ik7Var.c != 0) {
                TLMethod_messages_readSavedHistory tLMethod_messages_readSavedHistory = new TLMethod_messages_readSavedHistory();
                tLMethod_messages_readSavedHistory.parent_peer = l1(ik7Var.a);
                tLMethod_messages_readSavedHistory.peer = l1(ik7Var.c);
                tLMethod_messages_readSavedHistory.max_id = ik7Var.d;
                tLMethod_messages_readHistory = tLMethod_messages_readSavedHistory;
            } else if (l1 instanceof TLRPC.TL_inputPeerChannel) {
                TLMethod_channels_readHistory tLMethod_channels_readHistory = new TLMethod_channels_readHistory();
                tLMethod_channels_readHistory.channel = h1(-ik7Var.a);
                tLMethod_channels_readHistory.max_id = ik7Var.d;
                tLMethod_messages_readHistory = tLMethod_channels_readHistory;
            } else {
                TLMethod_messages_readHistory tLMethod_messages_readHistory2 = new TLMethod_messages_readHistory();
                tLMethod_messages_readHistory2.peer = l1;
                tLMethod_messages_readHistory2.max_id = ik7Var.d;
                tLMethod_messages_readHistory = tLMethod_messages_readHistory2;
            }
            getConnectionsManager().sendRequest(tLMethod_messages_readHistory, new ye7(this, (byte) 25));
            return;
        }
        TLRPC.EncryptedChat a1 = a1(Integer.valueOf((int) (j & 4294967295L)));
        byte[] bArr = a1.auth_key;
        if (bArr != null && bArr.length > 1 && (a1 instanceof TLRPC.TL_encryptedChat)) {
            TLMethod_messages_readEncryptedHistory tLMethod_messages_readEncryptedHistory = new TLMethod_messages_readEncryptedHistory();
            TLRPC.TL_inputEncryptedChat tL_inputEncryptedChat = new TLRPC.TL_inputEncryptedChat();
            tLMethod_messages_readEncryptedHistory.peer = tL_inputEncryptedChat;
            tL_inputEncryptedChat.chat_id = a1.id;
            tL_inputEncryptedChat.access_hash = a1.access_hash;
            tLMethod_messages_readEncryptedHistory.max_date = ik7Var.e;
            getConnectionsManager().sendRequest(tLMethod_messages_readEncryptedHistory, new eh2((byte) 0));
        }
    }

    public final tj7 P0(long j) {
        LongSparseArray longSparseArray = this.l5;
        tj7 tj7Var = (tj7) longSparseArray.get(j);
        if (tj7Var == null) {
            tj7 tj7Var2 = new tj7(this.currentAccount, j);
            longSparseArray.put(j, tj7Var2);
            return tj7Var2;
        }
        return tj7Var;
    }

    public final mk7 P1(long j) {
        kp6 kp6Var = this.v1;
        mk7 mk7Var = (mk7) kp6Var.f(j);
        if (mk7Var != null && (mk7Var.d || Math.abs(SystemClock.elapsedRealtime() - mk7Var.c) <= 300000)) {
            return mk7Var;
        }
        if (j >= 0 ? !moc.v(Z1(Long.valueOf(j))) : !bf2.T(M0(Long.valueOf(-j)))) {
            return null;
        }
        ?? obj = new Object();
        obj.d = true;
        kp6Var.k(j, obj);
        TLMethod_messages_getSponsoredMessages tLMethod_messages_getSponsoredMessages = new TLMethod_messages_getSponsoredMessages();
        tLMethod_messages_getSponsoredMessages.peer = l1(j);
        getConnectionsManager().sendRequest(tLMethod_messages_getSponsoredMessages, new ig7(this, j, (Object) obj, (byte) 0));
        return null;
    }

    public final boolean P2(long j) {
        if (j != 0 && !qi3.B(j) && j != getUserConfig().e()) {
            String str = "dialog_bar_vis3" + j;
            SharedPreferences sharedPreferences = this.Z3;
            if (sharedPreferences.getInt(str, 0) == 2 && j47.v("dialog_bar_report", j, sharedPreferences, false) && !j47.v("dialog_bar_replied", j, sharedPreferences, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean P3() {
        if (this.n4.p3.f && !getUserConfig().p()) {
            return true;
        }
        return false;
    }

    public final void P4(String str, TLRPC.User user) {
        if (user == null) {
            return;
        }
        TLMethod_messages_startBot tLMethod_messages_startBot = new TLMethod_messages_startBot();
        tLMethod_messages_startBot.bot = s1(user);
        tLMethod_messages_startBot.peer = l1(user.id);
        tLMethod_messages_startBot.start_param = str;
        tLMethod_messages_startBot.random_id = Utilities.b.nextLong();
        getConnectionsManager().sendRequest(tLMethod_messages_startBot, new ye7(this, (byte) 18));
    }

    public final void Q(Activity activity, TLRPC.Chat chat, e eVar, vm7 vm7Var) {
        de deVar;
        TLMethod_channels_convertToGigagroup tLMethod_channels_convertToGigagroup = new TLMethod_channels_convertToGigagroup();
        tLMethod_channels_convertToGigagroup.channel = i1(chat);
        if (activity != null) {
            deVar = new de(3, null, activity);
        } else {
            deVar = null;
        }
        int sendRequest = getConnectionsManager().sendRequest(tLMethod_channels_convertToGigagroup, new to0(this, activity, deVar, vm7Var, eVar, tLMethod_channels_convertToGigagroup, (byte) 3));
        if (deVar != null) {
            deVar.setOnCancelListener(new ih7(this, sendRequest, (byte) 1));
            try {
                deVar.r(400L);
            } catch (Exception unused) {
            }
        }
    }

    public final nh6 Q0(long j) {
        TLRPC.Chat M0;
        ?? obj = new Object();
        ArrayList arrayList = (ArrayList) this.x.f(j);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
                long j2 = dialog.id;
                boolean z = true;
                if (j2 < 0 && (M0 = M0(Long.valueOf(-j2))) != null && (M0.forum || (M0.monoforum && bf2.A(this.currentAccount, M0, 24)))) {
                    u1(this.currentAccount).j4.i(M0.id);
                    int i2 = obj.a;
                    int[] iArr = sbc.w;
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
                        obj.e = z3 | (!r2(dialog.id, 0L, null));
                    }
                }
            }
        }
        return obj;
    }

    public final yhb Q1() {
        yhb yhbVar = this.g0;
        if (yhbVar != null) {
            return yhbVar;
        }
        synchronized (z5[this.currentAccount]) {
            yhb yhbVar2 = this.g0;
            if (yhbVar2 != null) {
                return yhbVar2;
            }
            yhb yhbVar3 = new yhb(this.currentAccount);
            this.g0 = yhbVar3;
            return yhbVar3;
        }
    }

    public final TL_account.RequirementToContact Q2(long j) {
        if (!getUserConfig().p() && getUserConfig().e() != j) {
            TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) this.X4.f(j);
            if (requirementToContact != null) {
                return requirementToContact;
            }
            TLRPC.User Z1 = Z1(Long.valueOf(j));
            if (Z1 == null || Z1.contact_require_premium || Z1.send_paid_messages_stars != 0) {
                TLRPC.UserFull a2 = a2(j);
                if (a2 != null) {
                    return moc.q(a2);
                }
                q1(j);
                this.Y4.add(Long.valueOf(j));
                cg7 cg7Var = this.Z4;
                bm.r(cg7Var);
                bm.h3(cg7Var, 60L);
            }
        }
        return null;
    }

    public final boolean Q3() {
        return this.n4.p3.f;
    }

    public final void Q4(final TLMethod tLMethod, final ArrayList arrayList, final TLRPC.TL_messages_dialogs tL_messages_dialogs, final TLRPC.TL_messages_dialogs tL_messages_dialogs2, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final SparseArray sparseArray, final ArrayList arrayList5, final HashMap hashMap, final HashSet hashSet, final Runnable runnable) {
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
                    final en7 messagesStorage = pk7.this.getMessagesStorage();
                    wr3 wr3Var = messagesStorage.a;
                    final ArrayList arrayList9 = arrayList4;
                    final SparseArray sparseArray2 = sparseArray;
                    final ArrayList arrayList10 = arrayList5;
                    final HashMap hashMap2 = hashMap;
                    final HashSet hashSet2 = hashSet;
                    final Runnable runnable2 = runnable;
                    wr3Var.b(new Runnable() {
                        @Override
                        public final void run() {
                            en7.this.c1(tL_messages_dialogs3, tL_messages_dialogs4, arrayList7, arrayList6, arrayList9, sparseArray2, arrayList10, hashMap2, hashSet2, runnable2);
                        }
                    });
                }
            }
        });
    }

    public final void R(Context context, long j, e eVar, ym7 ym7Var, jc2 jc2Var) {
        de deVar;
        TLMethod_messages_migrateChat tLMethod_messages_migrateChat = new TLMethod_messages_migrateChat();
        tLMethod_messages_migrateChat.chat_id = j;
        if (context != null) {
            deVar = new de(3, null, context);
        } else {
            deVar = null;
        }
        int sendRequest = getConnectionsManager().sendRequest(tLMethod_messages_migrateChat, new hh7(this, context, deVar, ym7Var, j, jc2Var, eVar, tLMethod_messages_migrateChat));
        if (deVar != null) {
            deVar.setOnCancelListener(new ih7(this, sendRequest, (byte) 0));
            try {
                deVar.show();
            } catch (Exception unused) {
            }
        }
    }

    public final void R0(cqc cqcVar) {
        if (this.g5 != null && System.currentTimeMillis() - this.f5 < 3600000) {
            if (cqcVar != null) {
                cqcVar.a(this.g5);
                return;
            }
            return;
        }
        ArrayList arrayList = this.e5;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.e5 = arrayList;
        }
        if (cqcVar != null) {
            arrayList.add(cqcVar);
        }
        if (this.d5) {
            return;
        }
        this.d5 = true;
        getConnectionsManager().sendRequest(new TLMethod_account_getContentSettings(), new ye7(this, (byte) 22));
    }

    public final void R3() {
        int i = this.d4;
        if (i < 2) {
            this.d4 = i + 1;
            SharedPreferences sharedPreferences = this.a4;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putInt("transcribeButtonPressed", this.d4).apply();
            }
        }
    }

    public final void R4(long j, long j2) {
        S4(2, 0, j, j2, null);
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
                TLRPC.User Z1 = Z1((Long) arrayList.get(i3));
                if (Z1 != null) {
                    tLMethod_messages_createChat.users.add(s1(Z1));
                }
            }
            return getConnectionsManager().sendRequest(tLMethod_messages_createChat, new jd5(this, eVar, tLMethod_messages_createChat, (byte) 19), 2);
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
            return getConnectionsManager().sendRequest(tLMethod_channels_createChannel, new jd5(this, eVar, tLMethod_channels_createChannel, (byte) 20), 2);
        }
    }

    public final TLRPC.Dialog S0(long j) {
        return (TLRPC.Dialog) this.T.f(j);
    }

    public final uc S1() {
        uc ucVar = this.m4;
        if (ucVar == null) {
            uc ucVar2 = new uc(this.currentAccount);
            this.m4 = ucVar2;
            return ucVar2;
        }
        return ucVar;
    }

    public final boolean S2(boolean z) {
        ArrayList<TL_account.WebDomainException> arrayList;
        int i;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.s5;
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

    public final void S3(int r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.S3(int, long):void");
    }

    public final boolean S4(final int r17, int r18, final long r19, final long r21, java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.S4(int, int, long, long, java.lang.String):boolean");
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
            zf4.g(e, true);
            nativeByteBuffer = nativeByteBuffer2;
            return getMessagesStorage().A(nativeByteBuffer);
        }
        return getMessagesStorage().A(nativeByteBuffer);
    }

    public final ArrayList T0() {
        ArrayList arrayList = this.J0;
        if (arrayList != null) {
            return arrayList;
        }
        return this.I0;
    }

    public final rlc T1() {
        rlc rlcVar = this.i0;
        if (rlcVar != null) {
            return rlcVar;
        }
        synchronized (z5[this.currentAccount]) {
            rlc rlcVar2 = this.i0;
            if (rlcVar2 != null) {
                return rlcVar2;
            }
            rlc rlcVar3 = new rlc(this.currentAccount);
            this.i0 = rlcVar3;
            return rlcVar3;
        }
    }

    public final boolean T2() {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.s5;
        if (tL_webBrowserSettings != null && !tL_webBrowserSettings.open_external_browser) {
            return true;
        }
        return false;
    }

    public final boolean T3(TLRPC.Message message) {
        TLRPC.TL_messageReactions tL_messageReactions;
        if (message == null || qi3.n(message.peer_id) != getUserConfig().e() || (tL_messageReactions = message.reactions) == null || !tL_messageReactions.reactions_as_tags || tL_messageReactions.results == null) {
            return false;
        }
        long U1 = fc7.U1(getUserConfig().e(), message);
        boolean z = false;
        for (int i = 0; i < message.reactions.results.size(); i++) {
            if (J5(U1, vf9.d(message.reactions.results.get(i).reaction), false)) {
                z = true;
            }
        }
        return z;
    }

    public final void T4(int i, long j) {
        TLMethod_channels_setBoostsToUnblockRestrictions tLMethod_channels_setBoostsToUnblockRestrictions = new TLMethod_channels_setBoostsToUnblockRestrictions();
        tLMethod_channels_setBoostsToUnblockRestrictions.boosts = i;
        tLMethod_channels_setBoostsToUnblockRestrictions.channel = h1(j);
        getConnectionsManager().sendRequest(tLMethod_channels_setBoostsToUnblockRestrictions, new ve7(this, j, (byte) 14));
    }

    public final void U(long j, long j2) {
        en7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.J(new vl7(messagesStorage, 0, j, j2, (byte) 5));
        TLMethod_messages_deleteParticipantReactions tLMethod_messages_deleteParticipantReactions = new TLMethod_messages_deleteParticipantReactions();
        tLMethod_messages_deleteParticipantReactions.peer = l1(j);
        tLMethod_messages_deleteParticipantReactions.participant = l1(j2);
        getConnectionsManager().sendRequestTyped(tLMethod_messages_deleteParticipantReactions, new wq0((byte) 0));
    }

    public final yj7 U0(long j) {
        kp6 kp6Var = this.E4;
        yj7 yj7Var = (yj7) kp6Var.f(j);
        if (yj7Var == null) {
            yj7 yj7Var2 = new yj7(this, j);
            kp6Var.k(j, yj7Var2);
            return yj7Var2;
        }
        return yj7Var;
    }

    public final boolean U2(String str) {
        boolean g2;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.s5;
        if (tL_webBrowserSettings != null && str != null) {
            String L0 = bm.L0(str, false);
            if (L0 == null) {
                L0 = bm.L0("//".concat(str), false);
            }
            if (tL_webBrowserSettings.open_external_browser) {
                g2 = !g2(L0, tL_webBrowserSettings.inapp_exceptions);
            } else {
                g2 = g2(L0, tL_webBrowserSettings.external_exceptions);
            }
            if (!g2) {
                return true;
            }
        }
        return false;
    }

    public final void U3(LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2) {
        bm.g3(new vn6(this, longSparseIntArray, longSparseIntArray2, (byte) 26));
    }

    public final void U4(int i, long j) {
        SharedPreferences.Editor edit = this.a4.edit();
        edit.putInt("chatPendingRequests" + j, i).apply();
    }

    public final void V(int i, long j, boolean z) {
        W(j, 1, i, 0, z, null, 0L);
    }

    public final int V0(TLRPC.Dialog dialog) {
        if (dialog == null) {
            return 0;
        }
        int i = dialog.unread_count;
        TLRPC.Chat M0 = M0(Long.valueOf(-dialog.id));
        if (M0 != null && (M0.forum || M0.monoforum)) {
            this.j4.i(-dialog.id);
            return sbc.w[0];
        }
        return i;
    }

    public final boolean V2() {
        if (!T2()) {
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.s5;
            if (tL_webBrowserSettings == null || tL_webBrowserSettings.display_close_button) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void V3(long j, TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants) {
        kp6 kp6Var = new kp6(tL_channels_channelParticipants.participants.size());
        for (int i = 0; i < tL_channels_channelParticipants.participants.size(); i++) {
            TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
            kp6Var.k(fc7.F1(channelParticipant.peer), channelParticipant);
        }
        en7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new kx6(messagesStorage, j, kp6Var, (byte) 10));
        bm.g3(new s71((Object) this, j, (Object) kp6Var, false, (byte) 5));
    }

    public final void V4(boolean z) {
        TL_account.contentSettings contentsettings = this.g5;
        if (contentsettings != null) {
            if (!contentsettings.sensitive_can_change) {
                return;
            }
            contentsettings.sensitive_enabled = z;
        }
        if (this.N3 == null) {
            this.N3 = new HashSet();
        }
        Set set = this.N3;
        if (z) {
            set.add("sensitive");
        } else {
            set.remove("sensitive");
        }
        SharedPreferences sharedPreferences = this.a4;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putStringSet("ignoreRestrictionReasons", this.N3).apply();
        }
        TLMethod_account_setContentSettings tLMethod_account_setContentSettings = new TLMethod_account_setContentSettings();
        tLMethod_account_setContentSettings.sensitive_enabled = z;
        getConnectionsManager().sendRequest(tLMethod_account_setContentSettings, new eh2((byte) 2));
    }

    public final void W(long r33, int r35, int r36, int r37, boolean r38, org.telegram.tgnet.TLRPC.InputPeer r39, long r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.W(long, int, int, int, boolean, org.telegram.tgnet.TLRPC$InputPeer, long):void");
    }

    public final ArrayList W0(int i) {
        ArrayList arrayList = (ArrayList) this.w.get(i);
        if (arrayList == null) {
            return new ArrayList();
        }
        return arrayList;
    }

    public final void W3(final TLRPC.messages_Dialogs messages_dialogs, final ArrayList arrayList, final ArrayList arrayList2, final int i, final int i2, final int i3, final int i4, final boolean z, final boolean z2, final boolean z3) {
        Utilities.d.b(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.vg7.run():void");
            }
        });
    }

    public final void W4(long j, int i, ArrayList arrayList, int i2, Boolean bool, ja2 ja2Var, ia2 ia2Var) {
        TLMethod_messages_setChatAvailableReactions tLMethod_messages_setChatAvailableReactions = new TLMethod_messages_setChatAvailableReactions();
        tLMethod_messages_setChatAvailableReactions.peer = l1(-j);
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
        getConnectionsManager().sendRequest(tLMethod_messages_setChatAvailableReactions, new fu2(this, j, tLMethod_messages_setChatAvailableReactions, ia2Var, ja2Var, (byte) 1));
        TLRPC.ChatFull N0 = N0(j);
        if (N0 != null) {
            if (N0 instanceof TLRPC.TL_channelFull) {
                N0.flags2 |= 8192;
            } else {
                N0.flags |= 1048576;
            }
            N0.reactions_limit = i2;
            if (bool != null) {
                N0.paid_reactions_available = bool.booleanValue();
            }
            getMessagesStorage().S1(N0, false);
        }
    }

    public final void X(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, int i, boolean z, int i2) {
        Y(arrayList, arrayList2, encryptedChat, j, z, i2, false, 0L, null, i);
    }

    public final void X0() {
        en7 messagesStorage = getMessagesStorage();
        messagesStorage.I();
        int i = messagesStorage.r;
        en7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.I();
        int i2 = messagesStorage2.n;
        en7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.I();
        Y0(i, i2, messagesStorage3.s, false);
    }

    public final void X2(org.telegram.tgnet.TLRPC.TL_help_appConfig r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.X2(org.telegram.tgnet.TLRPC$TL_help_appConfig):void");
    }

    public final void X3(final org.telegram.tgnet.TLRPC.messages_Messages r50, final int r51, long r52, final long r54, final int r56, final int r57, final int r58, final boolean r59, final int r60, final int r61, final int r62, final int r63, final int r64, final int r65, final boolean r66, final int r67, long r68, final int r70, final boolean r71, final int r72, final boolean r73, final boolean r74, final defpackage.s5c r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.X3(org.telegram.tgnet.TLRPC$messages_Messages, int, long, long, int, int, int, boolean, int, int, int, int, int, int, boolean, int, long, int, boolean, int, boolean, boolean, s5c):void");
    }

    public final void X4(long j, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar) {
        if (tL_chatBannedRights == null) {
            return;
        }
        TLMethod_messages_editChatDefaultBannedRights tLMethod_messages_editChatDefaultBannedRights = new TLMethod_messages_editChatDefaultBannedRights();
        tLMethod_messages_editChatDefaultBannedRights.peer = l1(-j);
        tLMethod_messages_editChatDefaultBannedRights.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequestTypedAndProcessUpdates(tLMethod_messages_editChatDefaultBannedRights, new tc((byte) 0), new pi7(this, j, eVar, tLMethod_messages_editChatDefaultBannedRights, z));
    }

    public final void Y(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, boolean z, int i, boolean z2, long j2, TLMethod tLMethod, int i2) {
        Z(arrayList, arrayList2, encryptedChat, j, z, i, z2, j2, tLMethod, i2, false, 0);
    }

    public final void Y0(int i, int i2, int i3, boolean z) {
        if (!swa.n(this.currentAccount).a) {
            n4(hqa.e, hqa.f);
            en7 messagesStorage = getMessagesStorage();
            messagesStorage.I();
            if (messagesStorage.r == 0) {
                e3();
            } else if (!z && this.a2) {
            } else {
                this.a2 = true;
                TLMethod_updates_getDifference tLMethod_updates_getDifference = new TLMethod_updates_getDifference();
                tLMethod_updates_getDifference.pts = i;
                tLMethod_updates_getDifference.date = i2;
                tLMethod_updates_getDifference.qts = i3;
                if (this.b2) {
                    tLMethod_updates_getDifference.flags |= 1;
                    if (a.n()) {
                        tLMethod_updates_getDifference.pts_total_limit = 5000;
                    } else {
                        tLMethod_updates_getDifference.pts_total_limit = 1000;
                    }
                    this.b2 = false;
                }
                if (tLMethod_updates_getDifference.date == 0) {
                    tLMethod_updates_getDifference.date = getConnectionsManager().getCurrentTime();
                }
                if (l21.a) {
                    StringBuilder n = xu2.n("start getDifference with date = ", i2, " pts = ", i, " qts = ");
                    n.append(i3);
                    zf4.b(n.toString());
                    zf4.b("getDifference: isUpdating = true");
                }
                getConnectionsManager().setIsUpdating(true);
                getConnectionsManager().sendRequest(tLMethod_updates_getDifference, new dv6(this, i2, i3, (byte) 1));
            }
        }
    }

    public final long Y1(int i) {
        if (i == 0) {
            return this.a1;
        }
        if (i == 1) {
            return this.b1;
        }
        if (i == 2) {
            return this.c1;
        }
        return 0L;
    }

    public final void Y3(int i, int i2, long j) {
        if (l21.a) {
            vu8.r(j, xu2.n("processNewChannelDifferenceParams pts = ", i, " pts_count = ", i2, " channeldId = "));
        }
        LongSparseIntArray longSparseIntArray = this.R0;
        int i3 = longSparseIntArray.get(j);
        if (i3 == 0) {
            i3 = getMessagesStorage().O(j);
            if (i3 == 0) {
                i3 = 1;
            }
            longSparseIntArray.put(j, i3);
        }
        if (i3 + i2 == i) {
            if (l21.a) {
                zf4.b("APPLY CHANNEL PTS");
            }
            longSparseIntArray.put(j, i);
            en7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new gl7(messagesStorage, i, j, (byte) 5));
        } else if (i3 != i) {
            LongSparseLongArray longSparseLongArray = this.Q0;
            long j2 = longSparseLongArray.get(j);
            if (!((Boolean) this.S0.g(j, Boolean.FALSE)).booleanValue() && j2 != 0 && Math.abs(System.currentTimeMillis() - j2) > 1500) {
                I0(j);
                return;
            }
            if (l21.a) {
                zf4.b("ADD CHANNEL UPDATE TO QUEUE pts = " + i + " pts_count = " + i2);
            }
            if (j2 == 0) {
                longSparseLongArray.put(j, System.currentTimeMillis());
            }
            TLRPC.Updates updates = new TLRPC.Updates();
            updates.pts = i;
            updates.pts_count = i2;
            updates.chat_id = j;
            kp6 kp6Var = this.P0;
            ArrayList arrayList = (ArrayList) kp6Var.f(j);
            if (arrayList == null) {
                arrayList = ho4.s(kp6Var, j);
            }
            arrayList.add(updates);
        }
    }

    public final void Y4(int i, long j) {
        TLRPC.UserFull userFull;
        TLMethod_messages_setHistoryTTL tLMethod_messages_setHistoryTTL = new TLMethod_messages_setHistoryTTL();
        tLMethod_messages_setHistoryTTL.peer = l1(j);
        tLMethod_messages_setHistoryTTL.period = i;
        getConnectionsManager().sendRequest(tLMethod_messages_setHistoryTTL, new ye7(this, (byte) 4));
        TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().T.f(j);
        if (dialog != null) {
            dialog.ttl_period = i;
        }
        en7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new gl7(messagesStorage, i, j, (byte) 1));
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TLRPC.ChatFull chatFull = null;
        if (i2 > 0) {
            userFull = a2(j);
            if (userFull != null) {
                userFull.ttl_period = i;
                userFull.flags |= 16384;
            }
        } else {
            TLRPC.ChatFull N0 = N0(-j);
            if (N0 != null) {
                N0.ttl_period = i;
                boolean z = N0 instanceof TLRPC.TL_channelFull;
                int i3 = N0.flags;
                if (z) {
                    N0.flags = i3 | 16777216;
                } else {
                    N0.flags = i3 | 16384;
                }
            }
            chatFull = N0;
            userFull = null;
        }
        if (chatFull != null) {
            xw7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(xw7.V, chatFull, 0, bool, bool);
        } else if (userFull != null) {
            getNotificationCenter().k(xw7.G0, Long.valueOf(j), userFull);
        }
    }

    public final void Z(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, boolean z, int i, boolean z2, long j2, TLMethod tLMethod, int i2, boolean z3, int i3) {
        int i4;
        byte b;
        long j3;
        ArrayList<Integer> arrayList3;
        NativeByteBuffer nativeByteBuffer;
        NativeByteBuffer nativeByteBuffer2;
        NativeByteBuffer nativeByteBuffer3;
        long A;
        TLMethod_messages_deleteMessages tLMethod_messages_deleteMessages;
        boolean z4;
        NativeByteBuffer nativeByteBuffer4;
        NativeByteBuffer nativeByteBuffer5;
        long A2;
        TLMethod_channels_deleteMessages tLMethod_channels_deleteMessages;
        boolean z6;
        NativeByteBuffer nativeByteBuffer6;
        NativeByteBuffer nativeByteBuffer7;
        long A3;
        TLMethod_messages_deleteQuickReplyMessages tLMethod_messages_deleteQuickReplyMessages;
        boolean z7;
        NativeByteBuffer nativeByteBuffer8;
        NativeByteBuffer nativeByteBuffer9;
        boolean z8;
        long A4;
        TLMethod_messages_deleteScheduledMessages tLMethod_messages_deleteScheduledMessages;
        byte b2;
        long j4;
        char c;
        char c2;
        long j5 = j;
        boolean z9 = i == 1;
        char c3 = 5;
        boolean z10 = i == 5;
        boolean z11 = i == 9;
        if ((arrayList == null || arrayList.isEmpty()) && j2 == 0) {
            return;
        }
        if (j2 == 0) {
            if (j5 == 0 || !qi3.y(j5)) {
                j4 = 0;
            } else {
                TLRPC.Chat M0 = M0(Long.valueOf(-j5));
                j4 = bf2.T(M0) ? M0.id : 0L;
            }
            if (z2) {
                arrayList3 = null;
            } else {
                ArrayList<Integer> arrayList4 = new ArrayList<>();
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    Integer num = (Integer) arrayList.get(i5);
                    if (num.intValue() > 0) {
                        arrayList4.add(num);
                    }
                }
                arrayList3 = arrayList4;
            }
            if (z9) {
                getMessagesStorage().S0(j5, arrayList, true, false, 1, 0);
                j5 = j;
                i4 = i2;
                c = 5;
            } else if (z10) {
                if (i == 5) {
                    bc9 f = bc9.f(this.currentAccount);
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
                            if (i7 >= arrayList5.size()) {
                                c2 = c3;
                                break;
                            }
                            ac9 ac9Var = (ac9) arrayList5.get(i7);
                            c2 = c3;
                            if (ac9Var.h.contains(num2)) {
                                ac9Var.h.remove(num2);
                                if (ac9Var.a() <= 0) {
                                    arrayList5.remove(ac9Var);
                                }
                                xw7.f(f.a).k(xw7.H1, new Object[0]);
                            } else {
                                i7++;
                                c3 = c2;
                            }
                        }
                        c3 = c2;
                    }
                }
                c = c3;
                j5 = j;
                i4 = i2;
                getMessagesStorage().S0(j5, arrayList, true, false, 5, i4);
            } else {
                c = 5;
                if (z11) {
                    j5 = j;
                    i4 = i2;
                    getMessagesStorage().S0(j5, arrayList, true, false, 9, i4);
                } else {
                    if (j4 == 0) {
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            fc7 fc7Var = (fc7) this.X.get(((Integer) arrayList.get(i8)).intValue());
                            if (fc7Var != null) {
                                fc7Var.Z = true;
                            }
                        }
                    } else {
                        v3(arrayList, j);
                    }
                    i4 = i2;
                    getMessagesStorage().S0(j, arrayList, true, z, 0, i4);
                    j5 = j;
                    j3 = j4;
                    getMessagesStorage().W1(j5, j3, arrayList, null);
                    xw7 notificationCenter = getNotificationCenter();
                    Long valueOf = Long.valueOf(j3);
                    Boolean valueOf2 = Boolean.valueOf(z9);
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
                    notificationCenter.k(xw7.v, objArr);
                }
            }
            j3 = j4;
            xw7 notificationCenter2 = getNotificationCenter();
            Long valueOf5 = Long.valueOf(j3);
            Boolean valueOf22 = Boolean.valueOf(z9);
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
            notificationCenter2.k(xw7.v, objArr2);
        } else {
            i4 = i2;
            b = 3;
            j3 = tLMethod instanceof TLMethod_channels_deleteMessages ? ((TLMethod_channels_deleteMessages) tLMethod).channel.channel_id : 0L;
            arrayList3 = null;
        }
        if (z2) {
            return;
        }
        if (z9) {
            if (tLMethod instanceof TLMethod_messages_deleteScheduledMessages) {
                tLMethod_messages_deleteScheduledMessages = (TLMethod_messages_deleteScheduledMessages) tLMethod;
                A4 = j2;
                b2 = 1;
            } else {
                TLMethod_messages_deleteScheduledMessages tLMethod_messages_deleteScheduledMessages2 = new TLMethod_messages_deleteScheduledMessages();
                tLMethod_messages_deleteScheduledMessages2.id = arrayList3;
                tLMethod_messages_deleteScheduledMessages2.peer = l1(j5);
                try {
                    nativeByteBuffer9 = new NativeByteBuffer(tLMethod_messages_deleteScheduledMessages2.getObjectSize() + 12);
                } catch (Exception e) {
                    e = e;
                    z7 = true;
                    nativeByteBuffer8 = null;
                }
                try {
                    nativeByteBuffer9.writeInt32(24);
                    nativeByteBuffer9.writeInt64(j5);
                    tLMethod_messages_deleteScheduledMessages2.serializeToStream(nativeByteBuffer9);
                    z8 = true;
                } catch (Exception e2) {
                    e = e2;
                    nativeByteBuffer8 = nativeByteBuffer9;
                    z7 = true;
                    zf4.g(e, z7);
                    nativeByteBuffer9 = nativeByteBuffer8;
                    z8 = z7;
                    A4 = getMessagesStorage().A(nativeByteBuffer9);
                    tLMethod_messages_deleteScheduledMessages = tLMethod_messages_deleteScheduledMessages2;
                    b2 = z8;
                    getConnectionsManager().sendRequest(tLMethod_messages_deleteScheduledMessages, new ve7(this, A4, b2));
                }
                A4 = getMessagesStorage().A(nativeByteBuffer9);
                tLMethod_messages_deleteScheduledMessages = tLMethod_messages_deleteScheduledMessages2;
                b2 = z8;
            }
            getConnectionsManager().sendRequest(tLMethod_messages_deleteScheduledMessages, new ve7(this, A4, b2));
        } else if (z10) {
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
                    z6 = true;
                    nativeByteBuffer6 = null;
                }
                try {
                    nativeByteBuffer7.writeInt32(103);
                    nativeByteBuffer7.writeInt64(j5);
                    nativeByteBuffer7.writeInt32(i4);
                    tLMethod_messages_deleteQuickReplyMessages2.serializeToStream(nativeByteBuffer7);
                } catch (Exception e4) {
                    e = e4;
                    nativeByteBuffer6 = nativeByteBuffer7;
                    z6 = true;
                    zf4.g(e, z6);
                    nativeByteBuffer7 = nativeByteBuffer6;
                    A3 = getMessagesStorage().A(nativeByteBuffer7);
                    tLMethod_messages_deleteQuickReplyMessages = tLMethod_messages_deleteQuickReplyMessages2;
                    getConnectionsManager().sendRequest(tLMethod_messages_deleteQuickReplyMessages, new ve7(this, A3, (byte) 2));
                }
                A3 = getMessagesStorage().A(nativeByteBuffer7);
                tLMethod_messages_deleteQuickReplyMessages = tLMethod_messages_deleteQuickReplyMessages2;
            }
            getConnectionsManager().sendRequest(tLMethod_messages_deleteQuickReplyMessages, new ve7(this, A3, (byte) 2));
        } else if (j3 != 0) {
            if (tLMethod != null) {
                tLMethod_channels_deleteMessages = (TLMethod_channels_deleteMessages) tLMethod;
                A2 = j2;
            } else {
                TLMethod_channels_deleteMessages tLMethod_channels_deleteMessages2 = new TLMethod_channels_deleteMessages();
                tLMethod_channels_deleteMessages2.id = arrayList3;
                tLMethod_channels_deleteMessages2.channel = h1(j3);
                try {
                    nativeByteBuffer5 = new NativeByteBuffer(tLMethod_channels_deleteMessages2.getObjectSize() + 12);
                } catch (Exception e5) {
                    e = e5;
                    z4 = true;
                    nativeByteBuffer4 = null;
                }
                try {
                    nativeByteBuffer5.writeInt32(24);
                    nativeByteBuffer5.writeInt64(j5);
                    tLMethod_channels_deleteMessages2.serializeToStream(nativeByteBuffer5);
                } catch (Exception e6) {
                    e = e6;
                    nativeByteBuffer4 = nativeByteBuffer5;
                    z4 = true;
                    zf4.g(e, z4);
                    nativeByteBuffer5 = nativeByteBuffer4;
                    A2 = getMessagesStorage().A(nativeByteBuffer5);
                    tLMethod_channels_deleteMessages = tLMethod_channels_deleteMessages2;
                    getConnectionsManager().sendRequest(tLMethod_channels_deleteMessages, new of7(this, j3, A2, (byte) 0));
                }
                A2 = getMessagesStorage().A(nativeByteBuffer5);
                tLMethod_channels_deleteMessages = tLMethod_channels_deleteMessages2;
            }
            getConnectionsManager().sendRequest(tLMethod_channels_deleteMessages, new of7(this, j3, A2, (byte) 0));
        } else {
            if (arrayList2 == null || encryptedChat == null || arrayList2.isEmpty()) {
                nativeByteBuffer = null;
            } else {
                nativeByteBuffer = null;
                getSecretChatHelper().t(encryptedChat, arrayList2, null);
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
                    nativeByteBuffer3.writeInt64(j5);
                    tLMethod_messages_deleteMessages2.serializeToStream(nativeByteBuffer3);
                } catch (Exception e8) {
                    e = e8;
                    nativeByteBuffer2 = nativeByteBuffer3;
                    zf4.g(e, true);
                    nativeByteBuffer3 = nativeByteBuffer2;
                    A = getMessagesStorage().A(nativeByteBuffer3);
                    tLMethod_messages_deleteMessages = tLMethod_messages_deleteMessages2;
                    getConnectionsManager().sendRequest(tLMethod_messages_deleteMessages, new ve7(this, A, b));
                }
                A = getMessagesStorage().A(nativeByteBuffer3);
                tLMethod_messages_deleteMessages = tLMethod_messages_deleteMessages2;
            }
            getConnectionsManager().sendRequest(tLMethod_messages_deleteMessages, new ve7(this, A, b));
        }
    }

    public final TLRPC.TL_availableEffect Z0(long j) {
        E0();
        if (this.b5 != null) {
            for (int i = 0; i < this.b5.effects.size(); i++) {
                if (this.b5.effects.get(i).id == j) {
                    return this.b5.effects.get(i);
                }
            }
            return null;
        }
        return null;
    }

    public final TLRPC.User Z1(Long l) {
        if (l.longValue() == 0) {
            return znc.h(this.currentAccount).f();
        }
        return (TLRPC.User) this.d.get(l);
    }

    public final void Z2(int r63, java.util.ArrayList r64, java.util.ArrayList r65, java.util.ArrayList r66, java.util.ArrayList r67, defpackage.kp6 r68, int r69, org.telegram.messenger.support.LongSparseIntArray r70, defpackage.kp6 r71, defpackage.kp6 r72, java.util.ArrayList r73, defpackage.kp6 r74, defpackage.kp6 r75, defpackage.k74 r76, defpackage.kp6 r77, boolean r78, java.util.ArrayList r79, java.util.ArrayList r80, defpackage.kp6 r81, defpackage.kp6 r82, defpackage.kp6 r83, java.util.ArrayList r84) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.Z2(int, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, kp6, int, org.telegram.messenger.support.LongSparseIntArray, kp6, kp6, java.util.ArrayList, kp6, kp6, k74, kp6, boolean, java.util.ArrayList, java.util.ArrayList, kp6, kp6, kp6, java.util.ArrayList):void");
    }

    public final void Z3(int i, int i2, int i3) {
        if (l21.a) {
            o40.q(i3, xu2.n("processNewDifferenceParams seq = -1 pts = ", i, " date = ", i2, " pts_count = "));
        }
        if (i != -1) {
            en7 messagesStorage = getMessagesStorage();
            messagesStorage.I();
            if (messagesStorage.r + i3 == i) {
                if (l21.a) {
                    zf4.b("APPLY PTS");
                }
                getMessagesStorage().N1(i);
                en7 messagesStorage2 = getMessagesStorage();
                en7 messagesStorage3 = getMessagesStorage();
                messagesStorage3.I();
                int i4 = messagesStorage3.w;
                en7 messagesStorage4 = getMessagesStorage();
                messagesStorage4.I();
                int i5 = messagesStorage4.r;
                en7 messagesStorage5 = getMessagesStorage();
                messagesStorage5.I();
                int i6 = messagesStorage5.n;
                en7 messagesStorage6 = getMessagesStorage();
                messagesStorage6.I();
                messagesStorage2.E1(i4, i5, i6, messagesStorage6.s);
                return;
            }
            en7 messagesStorage7 = getMessagesStorage();
            messagesStorage7.I();
            if (messagesStorage7.r != i) {
                if (!this.a2 && this.b1 != 0 && Math.abs(System.currentTimeMillis() - this.b1) > 1500) {
                    X0();
                    return;
                }
                if (l21.a) {
                    zf4.b("ADD UPDATE TO QUEUE pts = " + i + " pts_count = " + i3);
                }
                if (this.b1 == 0) {
                    this.b1 = System.currentTimeMillis();
                }
                TLRPC.Updates updates = new TLRPC.Updates();
                updates.pts = i;
                updates.pts_count = i3;
                this.Y0.add(updates);
            }
        }
    }

    public final void Z4(vj7 vj7Var, boolean z) {
        if (vj7Var != null) {
            Integer valueOf = Integer.valueOf(vj7Var.a);
            HashSet hashSet = this.q4;
            if (z != hashSet.contains(valueOf)) {
                int i = vj7Var.a;
                if (z) {
                    hashSet.add(Integer.valueOf(i));
                } else {
                    hashSet.remove(Integer.valueOf(i));
                }
                N4();
                k5(null);
                getNotificationCenter().k(xw7.Q2, Integer.valueOf(vj7Var.a));
            }
        }
    }

    public final void a(long j, boolean z) {
        TLRPC.Dialog dialog = (TLRPC.Dialog) this.T.f(j);
        if (dialog == null) {
            return;
        }
        if (z) {
            this.x0.k(j, dialog);
        } else {
            this.w0.k(j, dialog);
            this.y.remove(dialog);
            k5(null);
        }
        getNotificationCenter().k(xw7.r, Boolean.TRUE);
    }

    public final void a0(long j, long j2, ArrayList arrayList) {
        getMessagesStorage().a.b(new jf7(this, arrayList, j2, j));
    }

    public final TLRPC.EncryptedChat a1(Integer num) {
        return (TLRPC.EncryptedChat) this.c.get(num);
    }

    public final TLRPC.UserFull a2(long j) {
        return (TLRPC.UserFull) this.d1.f(j);
    }

    public final int a3(final long j, final long j2, final boolean z, boolean z2, final vpc vpcVar) {
        TLMethod_communities_togglePeerLink tLMethod_communities_togglePeerLink = new TLMethod_communities_togglePeerLink();
        tLMethod_communities_togglePeerLink.community = h1(j2);
        tLMethod_communities_togglePeerLink.peer = l1(j);
        tLMethod_communities_togglePeerLink.deleted = z;
        tLMethod_communities_togglePeerLink.visible = !z2;
        tLMethod_communities_togglePeerLink.hidden = z2;
        return getConnectionsManager().sendRequestTyped(tLMethod_communities_togglePeerLink, new tc((byte) 0), new vpc() {
            @Override
            public final void a(Object obj, Object obj2) {
                TLRPC.Chat M0;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                pk7 pk7Var = pk7.this;
                long j3 = j;
                vpc vpcVar2 = vpcVar;
                if (tL_error != null && TextUtils.equals("CHANNEL_ALREADY_LINKED", tL_error.text) && (M0 = pk7Var.M0(Long.valueOf(-j3))) != null) {
                    pk7Var.a3(j3, M0.linked_community_id, true, false, vpcVar2);
                    return;
                }
                boolean z3 = bool instanceof TLRPC.TL_boolTrue;
                long j4 = j2;
                if (z3) {
                    long j5 = 0;
                    int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                    boolean z4 = z;
                    if (i > 0) {
                        TLRPC.User Z1 = pk7Var.Z1(Long.valueOf(j3));
                        if (Z1 != null) {
                            if (!z4) {
                                j5 = j4;
                            }
                            Z1.linked_community_id = j5;
                            Z1.flags2 = q7e.b(Z1.flags2, 2097152, !z4);
                        }
                    } else {
                        TLRPC.Chat M02 = pk7Var.M0(Long.valueOf(-j3));
                        if (M02 != null) {
                            if (!z4) {
                                j5 = j4;
                            }
                            M02.linked_community_id = j5;
                            M02.flags2 = q7e.b(M02.flags2, 1048576, !z4);
                        }
                    }
                }
                pk7Var.g3(0, j4, true);
                vpcVar2.a(bool, tL_error);
            }
        });
    }

    public final boolean a4(java.util.ArrayList r100, final java.util.ArrayList r101, final java.util.ArrayList r102, boolean r103, final int r104) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.a4(java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, boolean, int):boolean");
    }

    public final void a5(long j, long j2) {
        this.a4.edit().putLong(j47.n(j, "forumlasttopic"), j2).apply();
    }

    public final int b(int i, int i2, long j) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Long.valueOf(j));
        return c(arrayList, i, i2, null, 0L);
    }

    public final void b0(long j, long j2, int i, int i2, boolean z, ko1 ko1Var) {
        TLMethod_messages_deleteHistory tLMethod_messages_deleteHistory = new TLMethod_messages_deleteHistory();
        tLMethod_messages_deleteHistory.peer = l1(j);
        tLMethod_messages_deleteHistory.flags = 12;
        tLMethod_messages_deleteHistory.min_date = i;
        tLMethod_messages_deleteHistory.max_date = i2;
        tLMethod_messages_deleteHistory.revoke = z;
        getConnectionsManager().sendRequest(tLMethod_messages_deleteHistory, new ti7(this, j, i, i2, j2, z, ko1Var));
    }

    public final TLRPC.EncryptedChat b1(int i, boolean z) {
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
        en7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.a.b(new ph7(messagesStorage, i, arrayList, countDownLatch, (byte) 26));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        if (arrayList.size() == 2) {
            TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) arrayList.get(0);
            i4(encryptedChat2, false);
            l4((TLRPC.User) arrayList.get(1), true, false);
            return encryptedChat2;
        }
        return encryptedChat;
    }

    public final void b3(boolean z) {
        bm.r(this.B4);
        mj7 mj7Var = this.O2;
        if (z) {
            mj7Var.d(this.currentAccount, 0);
        }
        mj7Var.c(this.currentAccount, 0, new fj7(this, (byte) 1));
    }

    public final void b4(org.telegram.tgnet.TLRPC.Updates r37, boolean r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.b4(org.telegram.tgnet.TLRPC$Updates, boolean):void");
    }

    public final void b5(long j, boolean z, boolean z2) {
        if (!z) {
            ArrayList arrayList = this.p0;
            if (z2) {
                if (arrayList.contains(Long.valueOf(j))) {
                    return;
                }
                arrayList.add(Long.valueOf(j));
            } else {
                arrayList.remove(Long.valueOf(j));
                SparseArray sparseArray = (SparseArray) this.D0.f(j);
                if (sparseArray != null) {
                    int size = sparseArray.size();
                    for (int i = 0; i < size; i++) {
                        ((fc7) sparseArray.valueAt(i)).v0 = false;
                    }
                }
            }
        }
        Utilities.d.b(new hn1(this, z, z2, j, (byte) 3));
    }

    public final int c(java.util.ArrayList r23, int r24, int r25, java.util.ArrayList r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.c(java.util.ArrayList, int, int, java.util.ArrayList, long):int");
    }

    public final void c0(final long j, TLRPC.InputPeer inputPeer, boolean z, final og1 og1Var) {
        final boolean z2;
        TLMethod_messages_deleteChatUser tLMethod_messages_deleteChatUser;
        TLRPC.Chat M0 = M0(Long.valueOf(j));
        if ((inputPeer instanceof TLRPC.TL_inputPeerUser) && moc.D(getMessagesController().Z1(Long.valueOf(inputPeer.user_id)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        final boolean T = bf2.T(M0);
        if (T) {
            if (z2) {
                boolean z3 = M0.creator;
                TLMethod_channels_leaveChannel tLMethod_channels_leaveChannel = new TLMethod_channels_leaveChannel();
                tLMethod_channels_leaveChannel.channel = i1(M0);
                tLMethod_messages_deleteChatUser = tLMethod_channels_leaveChannel;
            } else {
                TLMethod_channels_editBanned tLMethod_channels_editBanned = new TLMethod_channels_editBanned();
                tLMethod_channels_editBanned.channel = i1(M0);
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
            tLMethod_messages_deleteChatUser2.user_id = r1(inputPeer);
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
                    pk7 pk7Var = pk7.this;
                    pk7Var.b4((TLRPC.Updates) tLObject, false);
                    if (T && !z2) {
                        bm.h3(new mf7(pk7Var, j, (byte) 22), 1000L);
                    }
                    og1 og1Var2 = og1Var;
                    if (og1Var2 != null) {
                        bm.g3(og1Var2);
                    }
                }
            }
        }, 64);
    }

    public final String c1(long j) {
        if (j > 0) {
            TLRPC.User Z1 = Z1(Long.valueOf(j));
            if (Z1 != null) {
                return yx2.m(0, Z1.first_name, Z1.last_name);
            }
            return null;
        }
        TLRPC.Chat M0 = M0(Long.valueOf(-j));
        if (M0 != null) {
            return M0.title;
        }
        return null;
    }

    public final loc c2() {
        loc locVar = this.N2;
        if (locVar == null) {
            loc locVar2 = new loc(this.currentAccount);
            this.N2 = locVar2;
            return locVar2;
        }
        return locVar;
    }

    public final void c3(long j, boolean z) {
        LongSparseIntArray longSparseIntArray = this.t1;
        if ((SystemClock.elapsedRealtime() / 1000) - longSparseIntArray.get(j) < 60) {
            return;
        }
        longSparseIntArray.put(j, (int) (SystemClock.elapsedRealtime() / 1000));
        if (z) {
            en7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new gm7(messagesStorage, j, (byte) 6));
            return;
        }
        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
        tLMethod_channels_getParticipants.channel = h1(j);
        tLMethod_channels_getParticipants.limit = 100;
        tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        getConnectionsManager().sendRequest(tLMethod_channels_getParticipants, new ve7(this, j, (byte) 0));
    }

    public final void c4(int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.c4(int, int):void");
    }

    public final void c5(long j, boolean z, boolean z2) {
        ArrayList arrayList;
        if (z) {
            arrayList = this.r0;
        } else {
            arrayList = this.q0;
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

    public final void d(int i, TLRPC.Dialog dialog) {
        int i2;
        if (E2(dialog.id)) {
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

    public final TLObject d2(long j) {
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

    public final void d3(Long l, c24 c24Var, int i) {
        HashSet hashSet = this.p1;
        if (c24Var == null && (hashSet.contains(l) || this.q1.contains(l))) {
            return;
        }
        hashSet.add(l);
        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
        l.getClass();
        tLMethod_channels_getParticipants.channel = i1(M0(l));
        tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        tLMethod_channels_getParticipants.offset = 0;
        tLMethod_channels_getParticipants.limit = i;
        getConnectionsManager().sendRequest(tLMethod_channels_getParticipants, new jd5(this, l, c24Var, (byte) 22));
    }

    public final void d4(TLRPC.Chat chat, boolean z) {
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
                A5(-chat.id, chat.emoji_status);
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
                            LruCache lruCache = c2().b;
                            String str = chat2.username;
                            if (str != null && !TextUtils.equals(str, chat.username)) {
                                lruCache.remove(chat2.username);
                                String str2 = chat.username;
                                if (str2 != null) {
                                    lruCache.put(str2, new koc(-chat.id));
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
                                getNotificationCenter().k(xw7.z5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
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
                                this.r1.delete(chat.id);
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
                                bm.g3(new gh7(this, chat, (byte) 2));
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
                    bm.g3(new gh7(this, chat, (byte) 3));
                }
                if (chat2 != null && chat2.collapsed_in_dialogs != chat.collapsed_in_dialogs) {
                    bm.g3(new gh7(this, chat, (byte) 4));
                }
                if (chat instanceof TLRPC.TL_community) {
                    long j2 = chat.id;
                    if (N0(j2) == null) {
                        getMessagesStorage().H0(j2, false, null, false, false, 0);
                        g3(0, j2, false);
                    }
                }
            }
        }
    }

    public final void d5(long j, TLRPC.User user, TLRPC.Chat chat, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar, f41 f41Var) {
        if ((user == null && chat == null) || tL_chatBannedRights == null) {
            return;
        }
        TLMethod_channels_editBanned tLMethod_channels_editBanned = new TLMethod_channels_editBanned();
        tLMethod_channels_editBanned.channel = h1(j);
        if (user != null) {
            tLMethod_channels_editBanned.participant = p1(user);
        } else {
            tLMethod_channels_editBanned.participant = n1(chat);
        }
        tLMethod_channels_editBanned.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequest(tLMethod_channels_editBanned, new id5(this, j, f41Var, eVar, tLMethod_channels_editBanned, z));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fc7 fc7Var;
        o0c o0cVar;
        TLRPC.InputFile inputFile;
        n0c n0cVar;
        TLRPC.InputFile inputFile2;
        TLRPC.TL_theme tL_theme;
        TLRPC.TL_inputThemeSettings tL_inputThemeSettings;
        pk7 pk7Var = this;
        int i3 = xw7.W1;
        HashMap hashMap = pk7Var.K2;
        TLRPC.BaseTheme baseTheme = null;
        if (i == i3) {
            String str = (String) objArr[0];
            TLRPC.InputFile inputFile3 = (TLRPC.InputFile) objArr[1];
            String str2 = pk7Var.I2;
            if (str2 != null && str2.equals(str)) {
                TLMethod_photos_uploadProfilePhoto tLMethod_photos_uploadProfilePhoto = new TLMethod_photos_uploadProfilePhoto();
                tLMethod_photos_uploadProfilePhoto.file = inputFile3;
                tLMethod_photos_uploadProfilePhoto.flags |= 1;
                pk7Var.getConnectionsManager().sendRequest(tLMethod_photos_uploadProfilePhoto, new ye7(pk7Var, (byte) 2));
            } else {
                String str3 = pk7Var.L2;
                if (str3 != null && str3.equals(str)) {
                    TLMethod_account_uploadWallPaper tLMethod_account_uploadWallPaper = new TLMethod_account_uploadWallPaper();
                    tLMethod_account_uploadWallPaper.file = inputFile3;
                    tLMethod_account_uploadWallPaper.mime_type = "image/jpeg";
                    j0c j0cVar = pk7Var.M2;
                    String str4 = pk7Var.L2;
                    TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                    tL_wallPaperSettings.blur = j0cVar.i;
                    tL_wallPaperSettings.motion = j0cVar.j;
                    tLMethod_account_uploadWallPaper.settings = tL_wallPaperSettings;
                    j0c j0cVar2 = pk7Var.M2;
                    j0cVar2.r = 1.0f;
                    j0cVar2.s = new ArrayList();
                    pk7Var.M2.s.add(Integer.valueOf(pk7Var.getConnectionsManager().sendRequest(tLMethod_account_uploadWallPaper, new fv0((Object) pk7Var, (Object) j0cVar, (Object) tL_wallPaperSettings, str4, (byte) 10))));
                } else {
                    Object obj = hashMap.get(str);
                    if (obj instanceof o0c) {
                        o0cVar = (o0c) obj;
                        if (str.equals(o0cVar.I)) {
                            o0cVar.K = inputFile3;
                            o0cVar.I = null;
                        } else if (str.equals(o0cVar.J)) {
                            o0cVar.L = inputFile3;
                            o0cVar.J = null;
                        }
                        inputFile = o0cVar.K;
                        inputFile2 = o0cVar.L;
                        n0cVar = null;
                    } else if (obj instanceof n0c) {
                        n0c n0cVar2 = (n0c) obj;
                        if (str.equals(n0cVar2.u)) {
                            n0cVar2.w = inputFile3;
                            n0cVar2.u = null;
                        } else if (str.equals(n0cVar2.v)) {
                            n0cVar2.x = inputFile3;
                            n0cVar2.v = null;
                        }
                        o0c o0cVar2 = n0cVar2.b;
                        TLRPC.InputFile inputFile4 = n0cVar2.w;
                        inputFile2 = n0cVar2.x;
                        n0cVar = n0cVar2;
                        o0cVar = o0cVar2;
                        inputFile = inputFile4;
                    } else {
                        o0cVar = null;
                        inputFile = null;
                        n0cVar = null;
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
                        if (n0cVar != null) {
                            n0cVar.x = null;
                            n0cVar.w = null;
                            tL_theme = n0cVar.r;
                            TLRPC.TL_inputThemeSettings tL_inputThemeSettings2 = new TLRPC.TL_inputThemeSettings();
                            String str5 = o0cVar.a;
                            int i4 = p0c.a;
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
                            tL_inputThemeSettings2.accent_color = n0cVar.c;
                            int i5 = n0cVar.d;
                            if (i5 != 0) {
                                tL_inputThemeSettings2.flags |= 8;
                                tL_inputThemeSettings2.outbox_accent_color = i5;
                            }
                            int i6 = n0cVar.e;
                            if (i6 != 0) {
                                tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i6));
                                tL_inputThemeSettings2.flags |= 1;
                                int i7 = n0cVar.f;
                                if (i7 != 0) {
                                    tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i7));
                                    int i8 = n0cVar.g;
                                    if (i8 != 0) {
                                        tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i8));
                                        int i9 = n0cVar.h;
                                        if (i9 != 0) {
                                            tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i9));
                                        }
                                    }
                                }
                                tL_inputThemeSettings2.message_colors_animated = n0cVar.i;
                            }
                            tL_inputThemeSettings2.flags |= 2;
                            tL_inputThemeSettings2.wallpaper_settings = new TLRPC.TL_wallPaperSettings();
                            if (!TextUtils.isEmpty(n0cVar.o)) {
                                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                                tL_inputWallPaperSlug.slug = n0cVar.o;
                                tL_inputThemeSettings2.wallpaper = tL_inputWallPaperSlug;
                                TLRPC.WallPaperSettings wallPaperSettings = tL_inputThemeSettings2.wallpaper_settings;
                                wallPaperSettings.intensity = (int) (n0cVar.p * 100.0f);
                                wallPaperSettings.flags |= 8;
                            } else {
                                TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile = new TLRPC.TL_inputWallPaperNoFile();
                                tL_inputWallPaperNoFile.id = 0L;
                                tL_inputThemeSettings2.wallpaper = tL_inputWallPaperNoFile;
                            }
                            TLRPC.WallPaperSettings wallPaperSettings2 = tL_inputThemeSettings2.wallpaper_settings;
                            wallPaperSettings2.motion = n0cVar.q;
                            long j = n0cVar.j;
                            if (j != 0) {
                                wallPaperSettings2.background_color = (int) j;
                                wallPaperSettings2.flags |= 1;
                            }
                            long j2 = n0cVar.k;
                            if (j2 != 0) {
                                wallPaperSettings2.second_background_color = (int) j2;
                                wallPaperSettings2.flags |= 16;
                                wallPaperSettings2.rotation = bm.u1(n0cVar.n, true);
                            }
                            long j3 = n0cVar.l;
                            if (j3 != 0) {
                                TLRPC.WallPaperSettings wallPaperSettings3 = tL_inputThemeSettings2.wallpaper_settings;
                                wallPaperSettings3.third_background_color = (int) j3;
                                wallPaperSettings3.flags |= 32;
                            }
                            long j4 = n0cVar.m;
                            if (j4 != 0) {
                                TLRPC.WallPaperSettings wallPaperSettings4 = tL_inputThemeSettings2.wallpaper_settings;
                                wallPaperSettings4.fourth_background_color = (int) j4;
                                wallPaperSettings4.flags |= 64;
                            }
                            tL_inputThemeSettings = tL_inputThemeSettings2;
                        } else {
                            o0cVar.L = null;
                            o0cVar.K = null;
                            tL_theme = o0cVar.G;
                            tL_inputThemeSettings = null;
                        }
                        o0c o0cVar3 = o0cVar;
                        pk7Var = this;
                        getConnectionsManager().sendRequest(tLMethod_account_uploadTheme, new po0(pk7Var, (Object) tL_theme, (Object) o0cVar3, (Object) tL_inputThemeSettings, (Object) n0cVar, (byte) 9));
                    }
                }
                pk7Var = this;
            }
        } else if (i == xw7.X1) {
            String str6 = (String) objArr[0];
            String str7 = pk7Var.I2;
            if (str7 != null && str7.equals(str6)) {
                pk7Var.I2 = null;
            } else {
                String str8 = pk7Var.L2;
                if (str8 != null && str8.equals(str6)) {
                    pk7Var.L2 = null;
                    pk7Var.M2 = null;
                } else {
                    Object remove = hashMap.remove(str6);
                    boolean z = remove instanceof o0c;
                    int i10 = xw7.O2;
                    if (z) {
                        o0c o0cVar4 = (o0c) remove;
                        o0cVar4.L = null;
                        o0cVar4.K = null;
                        pk7Var.getNotificationCenter().k(i10, o0cVar4, 0);
                    } else if (remove instanceof n0c) {
                        n0c n0cVar3 = (n0c) remove;
                        n0cVar3.u = null;
                        pk7Var.getNotificationCenter().k(i10, n0cVar3.b, n0cVar3);
                    }
                }
            }
        }
        if (i == xw7.Y1) {
            String str9 = (String) objArr[0];
            String str10 = pk7Var.L2;
            if (str10 != null && str10.equals(str9)) {
                pk7Var.M2.r = ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue());
                return;
            }
            return;
        }
        int i11 = xw7.J;
        SparseArray sparseArray = pk7Var.X;
        if (i == i11) {
            if (!((Boolean) objArr[6]).booleanValue()) {
                Integer num = (Integer) objArr[0];
                Integer num2 = (Integer) objArr[1];
                Long l = (Long) objArr[3];
                ArrayList arrayList = (ArrayList) pk7Var.U.f(l.longValue());
                for (int i12 = 0; arrayList != null && i12 < arrayList.size(); i12++) {
                    fc7 fc7Var2 = (fc7) arrayList.get(i12);
                    if (fc7Var2 != null && (fc7Var2.i1() == num.intValue() || fc7Var2.k.local_id == num.intValue())) {
                        fc7Var2.k.id = num2.intValue();
                        fc7Var2.k.send_state = 0;
                    }
                    fc7 fc7Var3 = (fc7) sparseArray.get(num.intValue());
                    if (fc7Var3 != null) {
                        sparseArray.remove(num.intValue());
                        sparseArray.put(num2.intValue(), fc7Var3);
                    }
                }
                TLRPC.Dialog dialog = (TLRPC.Dialog) pk7Var.T.f(l.longValue());
                if (dialog != null && dialog.top_message == num.intValue()) {
                    dialog.top_message = num2.intValue();
                    pk7Var.getNotificationCenter().k(xw7.r, new Object[0]);
                }
                if (qi3.y(l.longValue())) {
                    TLRPC.ChatFull chatFull = (TLRPC.ChatFull) pk7Var.e1.f(-l.longValue());
                    TLRPC.Chat M0 = pk7Var.M0(Long.valueOf(-l.longValue()));
                    if (M0 != null && !bf2.N(M0) && !fc7.p3(num2.intValue()) && chatFull != null && chatFull.slowmode_seconds != 0) {
                        chatFull.slowmode_next_send_date = pk7Var.getConnectionsManager().getCurrentTime() + chatFull.slowmode_seconds;
                        chatFull.flags |= 262144;
                        pk7Var.getMessagesStorage().S1(chatFull, false);
                    }
                }
            }
        } else if (i == xw7.n0) {
            TLRPC.Message message = (TLRPC.Message) objArr[0];
            if (message.peer_id.channel_id == 0 && (fc7Var = (fc7) sparseArray.get(message.id)) != null) {
                fc7Var.k.media = fc7.r1(message);
                if (fc7.r1(message).ttl_seconds != 0) {
                    if ((fc7.r1(message).photo instanceof TLRPC.TL_photoEmpty) || (fc7.r1(message).document instanceof TLRPC.TL_documentEmpty)) {
                        fc7Var.X5();
                        pk7Var.getNotificationCenter().k(xw7.h0, new Object[0]);
                    }
                }
            }
        } else if (i == xw7.n5) {
            pk7Var.b3(false);
            pk7Var.getContactsController().J(true);
            if ((pk7Var.T3 && !pk7Var.getUserConfig().p()) || pk7Var.getUserConfig().p()) {
                pk7Var.getNotificationCenter().k(xw7.s3, new Object[0]);
            }
        }
    }

    public final void e(fc7 fc7Var, TLRPC.SuggestedPost suggestedPost) {
        fc7 fc7Var2 = fc7Var;
        if (fc7Var2 != null && fc7Var2.k != null) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(fc7Var2);
            pia sendMessagesHelper = getSendMessagesHelper();
            long E0 = fc7.E0(fc7Var2.k);
            boolean z = !fc7.v3(fc7Var2.k);
            TLRPC.Message message = fc7Var2.k;
            if (message.suggested_post == null) {
                fc7Var2 = null;
            }
            sendMessagesHelper.p0(arrayList, E0, z, false, true, 0, 0, fc7Var2, -1, 0L, qi3.n(message.saved_peer_id), te7.b(suggestedPost));
        }
    }

    public final void e0(long j, TLRPC.User user, TLRPC.Chat chat, boolean z, boolean z2) {
        TLRPC.InputPeer p1;
        TLMethod_messages_deleteChatUser tLMethod_messages_deleteChatUser;
        TLMethod_messages_deleteChatUser tLMethod_messages_deleteChatUser2;
        if (user == null) {
            if (chat == null) {
                return;
            }
            p1 = n1(chat);
        } else {
            p1 = p1(user);
        }
        TLRPC.Chat M0 = M0(Long.valueOf(j));
        boolean T = bf2.T(M0);
        if (T) {
            if (moc.D(user)) {
                if (M0.creator && z) {
                    TLMethod_channels_deleteChannel tLMethod_channels_deleteChannel = new TLMethod_channels_deleteChannel();
                    tLMethod_channels_deleteChannel.channel = i1(M0);
                    tLMethod_messages_deleteChatUser = tLMethod_channels_deleteChannel;
                } else {
                    TLMethod_channels_leaveChannel tLMethod_channels_leaveChannel = new TLMethod_channels_leaveChannel();
                    tLMethod_channels_leaveChannel.channel = i1(M0);
                    tLMethod_messages_deleteChatUser = tLMethod_channels_leaveChannel;
                }
            } else {
                if (bf2.Y(M0)) {
                    TLMethod_communities_toggleParticipantBanned tLMethod_communities_toggleParticipantBanned = new TLMethod_communities_toggleParticipantBanned();
                    tLMethod_communities_toggleParticipantBanned.participant = p1;
                    tLMethod_communities_toggleParticipantBanned.community = i1(M0);
                    tLMethod_messages_deleteChatUser2 = tLMethod_communities_toggleParticipantBanned;
                } else {
                    TLMethod_channels_editBanned tLMethod_channels_editBanned = new TLMethod_channels_editBanned();
                    tLMethod_channels_editBanned.channel = i1(M0);
                    tLMethod_channels_editBanned.participant = p1;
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
            getConnectionsManager().sendRequest(tLMethod_messages_deleteChat, new eh2((byte) 0));
            return;
        } else {
            TLMethod_messages_deleteChatUser tLMethod_messages_deleteChatUser3 = new TLMethod_messages_deleteChatUser();
            tLMethod_messages_deleteChatUser3.chat_id = j;
            tLMethod_messages_deleteChatUser3.user_id = s1(user);
            tLMethod_messages_deleteChatUser3.revoke_history = true;
            tLMethod_messages_deleteChatUser = tLMethod_messages_deleteChatUser3;
        }
        if (moc.D(user)) {
            V(0, -j, z2);
        }
        getConnectionsManager().sendRequest(tLMethod_messages_deleteChatUser, new wf7(this, T, user, j), 64);
    }

    public final TLObject e2(String str) {
        if (str != null && str.length() != 0) {
            return (TLObject) this.e.get(str.toLowerCase());
        }
        return null;
    }

    public final void e3() {
        if (swa.n(this.currentAccount).a || this.c2) {
            return;
        }
        this.c2 = true;
        getConnectionsManager().sendRequest(new TLMethod_updates_getState(), new ye7(this, (byte) 21));
    }

    public final void e4(TLRPC.ChatFull chatFull) {
        this.e1.k(chatFull.id, chatFull);
        this.l4.N(-chatFull.id);
    }

    public final void e5(boolean z) {
        if (this.S3 != z) {
            SharedPreferences.Editor edit = this.a4.edit();
            this.S3 = z;
            edit.putBoolean("savedViewAsChats", z).apply();
        }
    }

    public final void f(TLRPC.Chat chat) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            bm.g3(new gh7(this, chat, (byte) 5));
        } else {
            g(chat);
        }
    }

    public final void f0(long j, int i, long j2) {
        en7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.J(new vl7(messagesStorage, i, j, j2, (byte) 5));
        TLMethod_messages_deleteParticipantReaction tLMethod_messages_deleteParticipantReaction = new TLMethod_messages_deleteParticipantReaction();
        tLMethod_messages_deleteParticipantReaction.peer = l1(j);
        tLMethod_messages_deleteParticipantReaction.participant = l1(j2);
        tLMethod_messages_deleteParticipantReaction.msg_id = i;
        getConnectionsManager().sendRequestTyped(tLMethod_messages_deleteParticipantReaction, new tc((byte) 0), new yf7(this, (byte) 6));
    }

    public final void f3(int i, int i2, int i3, boolean z, rf7 rf7Var) {
        long j;
        TLRPC.InputPeer tL_inputPeerChat;
        int i4;
        kp6 kp6Var;
        int m;
        SparseBooleanArray sparseBooleanArray = this.V1;
        if (!sparseBooleanArray.get(i) && !this.g2) {
            boolean z2 = true;
            sparseBooleanArray.put(i, true);
            int i5 = xw7.r;
            getNotificationCenter().k(i5, new Object[0]);
            if (l21.a) {
                StringBuilder n = xu2.n("folderId = ", i, " load cacheOffset = ", i2, " count = ");
                n.append(i3);
                n.append(" cache = ");
                n.append(z);
                zf4.b(n.toString());
            }
            long[] jArr = null;
            if (z) {
                en7 messagesStorage = getMessagesStorage();
                if (i2 == 0) {
                    i4 = 0;
                } else {
                    i4 = this.U1.get(i, 0);
                }
                z2 = (i == 0 && i2 == 0) ? false : false;
                if (z2 && (m = (kp6Var = messagesStorage.getMediaDataController().u1).m()) > 0) {
                    jArr = new long[m];
                    for (int i6 = 0; i6 < m; i6++) {
                        if (((kp6) kp6Var.n(i6)).f(0L) != null) {
                            jArr[i6] = kp6Var.j(i6);
                        }
                    }
                }
                messagesStorage.a.b(new cl7(messagesStorage, i, i4, i3, jArr, z2));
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
                    this.W1.put(i, true);
                    this.X1.put(i, true);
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
                ArrayList W0 = W0(i);
                int size = W0.size() - 1;
                while (true) {
                    if (size >= 0) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) W0.get(size);
                        if (!dialog.pinned && !qi3.B(dialog.id) && dialog.top_message > 0) {
                            ArrayList arrayList = (ArrayList) this.U.f(dialog.id);
                            fc7 fc7Var = null;
                            if (arrayList != null) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    fc7 fc7Var2 = (fc7) arrayList.get(i8);
                                    if (fc7Var2 != null && (fc7Var == null || fc7Var2.i1() > fc7Var.i1())) {
                                        fc7Var = (fc7) arrayList.get(i8);
                                    }
                                }
                            }
                            if (fc7Var != null && fc7Var.i1() > 0) {
                                TLRPC.Message message = fc7Var.k;
                                tLMethod_messages_getDialogs.offset_date = message.date;
                                tLMethod_messages_getDialogs.offset_id = message.id;
                                TLRPC.Peer peer = message.peer_id;
                                long j3 = peer.channel_id;
                                if (j3 == 0) {
                                    j3 = peer.chat_id;
                                    if (j3 == 0) {
                                        j = peer.user_id;
                                        tLMethod_messages_getDialogs.offset_peer = l1(j);
                                    }
                                }
                                j = -j3;
                                tLMethod_messages_getDialogs.offset_peer = l1(j);
                            }
                        }
                        size--;
                    } else {
                        tLMethod_messages_getDialogs.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        break;
                    }
                }
            }
            getConnectionsManager().sendRequest(tLMethod_messages_getDialogs, new fh7(this, i, i3, rf7Var, (byte) 0));
        }
    }

    public final void f4(ArrayList arrayList, boolean z) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                d4((TLRPC.Chat) arrayList.get(i), z);
            }
        }
    }

    public final void f5(int i, long j) {
        if (i == 0) {
            this.a1 = j;
        } else if (i == 1) {
            this.b1 = j;
        } else if (i == 2) {
            this.c1 = j;
        }
    }

    public final void g(TLRPC.Chat chat) {
        Long valueOf = Long.valueOf(chat.id);
        HashMap hashMap = this.h;
        TLRPC.Chat chat2 = (TLRPC.Chat) hashMap.get(valueOf);
        boolean z = chat.call_active;
        int i = xw7.B2;
        if (z && chat.call_not_empty && chat.migrated_to == null && !bf2.r0(chat)) {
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
        long m = qi3.m(inputPeer);
        int[] iArr = {i};
        le2 le2Var = new le2(this, m, j, inputPeer, i, iArr);
        if (iArr[0] <= 0 && m == 0) {
            en7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new kx6(messagesStorage, j, new wu1(iArr, le2Var, (byte) 1), (byte) 17));
            return;
        }
        le2Var.run();
    }

    public final ze2 g1(long j, boolean z, y86 y86Var) {
        TLRPC.InputGroupCall inputGroupCall;
        TLRPC.ChatFull N0 = N0(j);
        if (N0 != null && (inputGroupCall = N0.call) != null) {
            ze2 ze2Var = (ze2) this.f1.f(inputGroupCall.id);
            if (ze2Var == null && z) {
                Long valueOf = Long.valueOf(j);
                HashSet hashSet = this.o1;
                if (!hashSet.contains(valueOf)) {
                    hashSet.add(Long.valueOf(j));
                    if (N0.call != null) {
                        TLMethod_phone_getGroupCall tLMethod_phone_getGroupCall = new TLMethod_phone_getGroupCall();
                        tLMethod_phone_getGroupCall.call = N0.call;
                        tLMethod_phone_getGroupCall.limit = 20;
                        getConnectionsManager().sendRequest(tLMethod_phone_getGroupCall, new ig7(this, j, y86Var, (byte) 11));
                    }
                }
            }
            if (ze2Var == null || !(ze2Var.b instanceof TLRPC.TL_groupCallDiscarded)) {
                return ze2Var;
            }
            return null;
        }
        return null;
    }

    public final void g3(final int r11, final long r12, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.g3(int, long, boolean):void");
    }

    public final boolean g4(SharedPreferences.Editor editor, long j, boolean z) {
        if (j > 0 && t2(j) != z) {
            if (z) {
                editor.putBoolean("dialog_bar_spam" + j, true);
            } else {
                editor.remove("dialog_bar_spam" + j);
            }
            return true;
        }
        return false;
    }

    public final void g5(final long j, final TLRPC.User user, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, final boolean z, final e eVar, boolean z2, boolean z3, String str2, final Runnable runnable, final bk7 bk7Var) {
        boolean z4;
        if (user != null && tL_chatAdminRights != null) {
            final TLRPC.Chat M0 = M0(Long.valueOf(j));
            final boolean Y = bf2.Y(M0);
            if (bf2.T(M0)) {
                final TLMethod_channels_editAdmin tLMethod_channels_editAdmin = new TLMethod_channels_editAdmin();
                tLMethod_channels_editAdmin.channel = i1(M0);
                tLMethod_channels_editAdmin.user_id = s1(user);
                tLMethod_channels_editAdmin.admin_rights = tL_chatAdminRights;
                if (!TextUtils.isEmpty(str)) {
                    tLMethod_channels_editAdmin.rank = str;
                }
                RequestDelegate requestDelegate = new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        pk7 pk7Var = pk7.this;
                        if (tL_error == null) {
                            pk7Var.b4((TLRPC.Updates) tLObject, false);
                            bm.h3(new bi7(pk7Var, j, runnable, (byte) 1), 1000L);
                            return;
                        }
                        boolean equals = "USER_PRIVACY_RESTRICTED".equals(tL_error.text);
                        bk7 bk7Var2 = bk7Var;
                        if (equals) {
                            TLRPC.Chat chat = M0;
                            if (!bf2.Y(chat) && bf2.y(3, chat)) {
                                bm.g3(new di7(pk7Var, user, chat, bk7Var2, tL_error, (byte) 0));
                                return;
                            }
                        }
                        bm.g3(new ei7(pk7Var, tL_error, eVar, tLMethod_channels_editAdmin, z, Y));
                        if (bk7Var2 != null) {
                            bm.g3(new ci7(bk7Var2, tL_error, (byte) 1));
                        }
                    }
                };
                if (!user.bot && z2) {
                    k(j, user, str2, eVar, true, new vn6(this, tLMethod_channels_editAdmin, requestDelegate, (byte) 28), bk7Var);
                    return;
                } else {
                    getConnectionsManager().sendRequest(tLMethod_channels_editAdmin, requestDelegate);
                    return;
                }
            }
            TLMethod_messages_editChatAdmin tLMethod_messages_editChatAdmin = new TLMethod_messages_editChatAdmin();
            tLMethod_messages_editChatAdmin.chat_id = j;
            tLMethod_messages_editChatAdmin.user_id = s1(user);
            if (!z3 && !tL_chatAdminRights.change_info && !tL_chatAdminRights.delete_messages && !tL_chatAdminRights.ban_users && !tL_chatAdminRights.invite_users && !tL_chatAdminRights.pin_messages && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.manage_call) {
                z4 = false;
            } else {
                z4 = true;
            }
            boolean z6 = z4;
            tLMethod_messages_editChatAdmin.is_admin = z6;
            kk3 kk3Var = new kk3(this, j, runnable, eVar, tLMethod_messages_editChatAdmin, bk7Var);
            if (!z6 && !z2 && TextUtils.isEmpty(str2)) {
                getConnectionsManager().sendRequest(tLMethod_messages_editChatAdmin, kk3Var);
            } else {
                k(j, user, str2, eVar, true, new vn6(this, tLMethod_messages_editChatAdmin, kk3Var, (byte) 29), bk7Var);
            }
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
        l4(tL_userForeign_old2, true, false);
        TLRPC.TL_userForeign_old2 tL_userForeign_old22 = new TLRPC.TL_userForeign_old2();
        tL_userForeign_old22.phone = "42777";
        tL_userForeign_old22.id = 777000L;
        tL_userForeign_old22.verified = true;
        tL_userForeign_old22.first_name = "Telegram";
        tL_userForeign_old22.last_name = "Notifications";
        tL_userForeign_old22.status = null;
        tL_userForeign_old22.photo = new TLRPC.TL_userProfilePhotoEmpty();
        l4(tL_userForeign_old22, true, false);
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

    public final TLRPC.InputChannel h1(long j) {
        return i1(M0(Long.valueOf(j)));
    }

    public final void h2(long j, TLRPC.User user, TLRPC.Chat chat) {
        if (user != null || chat != null) {
            SharedPreferences.Editor edit = this.Z3.edit();
            edit.putInt("dialog_bar_vis3" + j, 3);
            edit.remove("dialog_bar_invite" + j);
            edit.commit();
            if (!qi3.B(j)) {
                TLMethod_messages_hidePeerSettingsBar tLMethod_messages_hidePeerSettingsBar = new TLMethod_messages_hidePeerSettingsBar();
                if (user != null) {
                    tLMethod_messages_hidePeerSettingsBar.peer = l1(user.id);
                } else {
                    tLMethod_messages_hidePeerSettingsBar.peer = l1(-chat.id);
                }
                getConnectionsManager().sendRequest(tLMethod_messages_hidePeerSettingsBar, new eh2((byte) 0));
            }
        }
    }

    public final void h3(TLRPC.User user, int i, boolean z, cqc cqcVar) {
        if (user != null) {
            HashSet hashSet = this.j1;
            if (cqcVar == null) {
                if (!hashSet.contains(Long.valueOf(user.id))) {
                    if (!z && this.k1.get(user.id) > 0) {
                        return;
                    }
                } else {
                    return;
                }
            }
            hashSet.add(Long.valueOf(user.id));
            TLMethod_users_getFullUser tLMethod_users_getFullUser = new TLMethod_users_getFullUser();
            tLMethod_users_getFullUser.id = s1(user);
            long j = user.id;
            if (this.R.get(Long.valueOf(j)) == null || this.S.get(Long.valueOf(j)) == null) {
                p4(null, j);
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_users_getFullUser, new ej7(this, user, j, cqcVar, i)), i);
        }
    }

    public final void h4(long j, TLRPC.DraftMessage draftMessage) {
        kp6 kp6Var = this.T;
        if (kp6Var.h(j) < 0) {
            if (!bf2.o0(this.currentAccount, j) || bf2.z(this.currentAccount, 24, j)) {
                uz6 mediaDataController = getMediaDataController();
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                int i = 1;
                if (size > 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(size - 1);
                    if (draftMessage.date < qi3.i(dialog, mediaDataController.U(dialog.id, 0L))) {
                        return;
                    }
                }
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = j;
                tL_dialog.draft = draftMessage;
                tL_dialog.folder_id = ((Integer) mediaDataController.t1.g(j, 0)).intValue();
                if (j >= 0 || !bf2.T(M0(Long.valueOf(-j)))) {
                    i = 0;
                }
                tL_dialog.flags = i;
                kp6Var.k(j, tL_dialog);
                arrayList.add(tL_dialog);
                k5(null);
            }
        }
    }

    public final void h5(TL_account.TL_webBrowserSettings tL_webBrowserSettings) {
        this.s5 = tL_webBrowserSettings;
        int i = this.currentAccount;
        long j = tL_webBrowserSettings.hash;
        this.t5.g(i, null, tL_webBrowserSettings);
        getNotificationCenter().k(xw7.Z5, new Object[0]);
    }

    public final void i(ArrayList arrayList, long j) {
        int i;
        kp6 kp6Var = this.D0;
        SparseArray sparseArray = (SparseArray) kp6Var.f(j);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            kp6Var.k(j, sparseArray);
            this.E0++;
        }
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((fc7) sparseArray.valueAt(i2)).v0 = false;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        int size2 = arrayList.size();
        int i3 = Integer.MAX_VALUE;
        boolean z = false;
        for (int i4 = 0; i4 < size2; i4++) {
            fc7 fc7Var = (fc7) arrayList.get(i4);
            if (fc7Var.D == 17) {
                TLRPC.MessageMedia messageMedia = fc7Var.k.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                    TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) messageMedia).poll;
                    if (!poll.closed && (i = poll.close_date) != 0) {
                        if (i <= currentTime) {
                            z = true;
                        } else {
                            i3 = Math.min(i3, i - currentTime);
                        }
                    }
                    int i1 = fc7Var.i1();
                    fc7 fc7Var2 = (fc7) sparseArray.get(i1);
                    if (fc7Var2 != null) {
                        fc7Var2.v0 = true;
                    } else {
                        sparseArray.put(i1, fc7Var);
                    }
                }
            }
        }
        if (z) {
            this.F0 = 0L;
        } else if (i3 < 5) {
            this.F0 = Math.min(this.F0, System.currentTimeMillis() - ((5 - i3) * 1000));
        }
    }

    public final void i0(TLRPC.Chat chat, TLRPC.User user, TLRPC.Chat chat2, int i) {
        long j;
        TLRPC.InputPeer n1;
        if (user != null) {
            j = user.id;
        } else if (chat2 != null) {
            j = chat2.id;
        } else {
            j = 0;
        }
        long j2 = j;
        if (i == 0) {
            en7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new il7(messagesStorage, -chat.id, j2, (byte) 3));
        }
        TLMethod_channels_deleteParticipantHistory tLMethod_channels_deleteParticipantHistory = new TLMethod_channels_deleteParticipantHistory();
        tLMethod_channels_deleteParticipantHistory.channel = i1(chat);
        if (user != null) {
            n1 = p1(user);
        } else {
            n1 = n1(chat2);
        }
        tLMethod_channels_deleteParticipantHistory.participant = n1;
        getConnectionsManager().sendRequest(tLMethod_channels_deleteParticipantHistory, new fv0(this, chat, user, chat2, (byte) 11));
    }

    public final void i2() {
        if (this.s2 == null) {
            return;
        }
        TLMethod_help_hidePromoData tLMethod_help_hidePromoData = new TLMethod_help_hidePromoData();
        tLMethod_help_hidePromoData.peer = l1(this.s2.id);
        getConnectionsManager().sendRequest(tLMethod_help_hidePromoData, new eh2((byte) 0));
        Utilities.d.b(new cg7(this, (byte) 28));
        x4();
    }

    public final void i3(long j, long j2, boolean z, int i, int i2, int i3, boolean z2, int i4, int i5, int i6, int i7, long j3, int i8, int i9, boolean z3) {
        int i10;
        if (j3 != 0) {
            i10 = i8;
        } else {
            i10 = 0;
        }
        j3(j, j2, z, i, i2, i3, z2, i4, i5, i6, 0, i7, j3, i9, i10, 0, 0, false, 0, true, true, z3, null, 0L);
    }

    public final void i4(TLRPC.EncryptedChat encryptedChat, boolean z) {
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

    public final void j(final long j, final TLRPC.User user, int i, String str, final e eVar, final boolean z, final Runnable runnable, final bk7 bk7Var, final cqc cqcVar, boolean z2) {
        boolean z3;
        final boolean z4;
        TLMethod_messages_addChatUser tLMethod_messages_addChatUser;
        if (user == null) {
            if (bk7Var != null) {
                bk7Var.b(null);
            }
            if (cqcVar != null) {
                cqcVar.a(null);
                return;
            }
            return;
        }
        final TLRPC.Chat M0 = M0(Long.valueOf(j));
        final boolean T = bf2.T(M0);
        if (T && M0.megagroup) {
            z3 = true;
        } else {
            z3 = false;
        }
        final boolean z6 = z3;
        final TLRPC.InputUser s1 = s1(user);
        if (str != null && (!T || z6)) {
            TLMethod_messages_startBot tLMethod_messages_startBot = new TLMethod_messages_startBot();
            tLMethod_messages_startBot.bot = s1;
            if (T) {
                tLMethod_messages_startBot.peer = l1(-j);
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
            if (s1 instanceof TLRPC.TL_inputUserSelf) {
                Long valueOf = Long.valueOf(j);
                ArrayList arrayList = this.n;
                if (arrayList.contains(valueOf)) {
                    if (bk7Var != null) {
                        bk7Var.b(null);
                        return;
                    }
                    return;
                }
                TLMethod_channels_joinChannel tLMethod_channels_joinChannel = new TLMethod_channels_joinChannel();
                tLMethod_channels_joinChannel.channel = h1(j);
                z4 = z2;
                tLMethod_channels_joinChannel.for_news = z4;
                arrayList.add(Long.valueOf(j));
                tLMethod_messages_addChatUser = tLMethod_channels_joinChannel;
            } else {
                z4 = z2;
                TLMethod_channels_inviteToChannel tLMethod_channels_inviteToChannel = new TLMethod_channels_inviteToChannel();
                tLMethod_channels_inviteToChannel.channel = h1(j);
                tLMethod_channels_inviteToChannel.users.add(s1);
                tLMethod_messages_addChatUser = tLMethod_channels_inviteToChannel;
            }
        } else {
            z4 = z2;
            TLMethod_messages_addChatUser tLMethod_messages_addChatUser2 = new TLMethod_messages_addChatUser();
            tLMethod_messages_addChatUser2.chat_id = j;
            tLMethod_messages_addChatUser2.fwd_limit = i;
            tLMethod_messages_addChatUser2.user_id = s1;
            tLMethod_messages_addChatUser = tLMethod_messages_addChatUser2;
        }
        final TLMethod_messages_addChatUser tLMethod_messages_addChatUser3 = tLMethod_messages_addChatUser;
        getConnectionsManager().sendRequest(tLMethod_messages_addChatUser3, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                TLRPC.Updates updates;
                boolean z7;
                Runnable runnable2;
                TLRPC.User user2;
                pk7 pk7Var;
                e eVar2;
                pk7 pk7Var2 = pk7.this;
                boolean z8 = T;
                TLRPC.InputUser inputUser = s1;
                long j2 = j;
                if (z8 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    bm.g3(new mf7(pk7Var2, j2, (byte) 10));
                }
                cqc cqcVar2 = cqcVar;
                Runnable runnable3 = runnable;
                TLRPC.User user3 = user;
                if (tL_error != null) {
                    if ("JOIN_GUARD_TIMEOUT".equals(tL_error.text)) {
                        bm.g3(new uf7(cqcVar2, runnable3, (byte) 9));
                        return;
                    } else if ("PRIVACY_PREMIUM_REQUIRED".equals(tL_error.text)) {
                        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = new TLRPC.TL_messages_invitedUsers();
                        tL_messages_invitedUsers.updates = new TLRPC.TL_updates();
                        TLRPC.TL_missingInvitee tL_missingInvitee = new TLRPC.TL_missingInvitee();
                        tL_missingInvitee.user_id = user3.id;
                        tL_missingInvitee.premium_would_allow_invite = true;
                        tL_missingInvitee.premium_required_for_pm = true;
                        tL_messages_invitedUsers.missing_invitees.add(tL_missingInvitee);
                        bm.g3(new ph7(pk7Var2, cqcVar2, tL_messages_invitedUsers, j2, (byte) 0));
                        return;
                    } else {
                        bm.g3(new qo0(cqcVar2, (byte) 10));
                        if ("USER_ALREADY_PARTICIPANT".equals(tL_error.text) && z) {
                            if (runnable3 != null) {
                                bm.g3(runnable3);
                                return;
                            }
                            return;
                        }
                        bk7 bk7Var2 = bk7Var;
                        e eVar3 = eVar;
                        TLMethod tLMethod = tLMethod_messages_addChatUser3;
                        boolean z9 = z6;
                        if (bk7Var2 != null) {
                            ly6 ly6Var = new ly6(pk7Var2, bk7Var2, tL_error, eVar3, tLMethod, z8, z9);
                            pk7Var = pk7Var2;
                            eVar2 = eVar3;
                            bm.g3(ly6Var);
                        } else {
                            pk7Var = pk7Var2;
                            eVar2 = eVar3;
                        }
                        bm.g3(new qh7(pk7Var, bk7Var2, tL_error, eVar2, tLMethod, z8, z9, inputUser, (byte) 0));
                        return;
                    }
                }
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = null;
                if (tLObject instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) tLObject).updates;
                } else if (tLObject instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    bm.g3(new bh2(pk7Var2, (TLRPC.TL_chatInviteJoinResultWebView) tLObject, j2, (byte) 3));
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_invitedUsers) {
                    tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) tLObject;
                    updates = tL_messages_invitedUsers2.updates;
                } else if (tLObject instanceof TLRPC.Updates) {
                    updates = (TLRPC.Updates) tLObject;
                } else {
                    zf4.d("unexpected " + tLObject + " in addUserToChat");
                    bm.g3(new qo0(cqcVar2, (byte) 11));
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
                pk7Var2.b4(updates, false);
                if (tL_messages_invitedUsers2 != null && !tL_messages_invitedUsers2.missing_invitees.isEmpty()) {
                    bm.g3(new rh7(pk7Var2, updates, cqcVar2, tL_messages_invitedUsers2, j2, (byte) 0));
                    return;
                }
                if (z8) {
                    if (!z4 && !z7 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                        pk7Var2.B0(j2, true);
                    }
                    bm.h3(new mf7(pk7Var2, j2, (byte) 13), 1000L);
                }
                if (z8 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    bm.g3(new mf7(pk7Var2, j2, (byte) 11));
                    runnable2 = runnable3;
                    user2 = user3;
                    pk7Var2.getMessagesStorage().W1(-j2, j2, new ArrayList(), null);
                } else {
                    runnable2 = runnable3;
                    user2 = user3;
                }
                if (runnable2 != null) {
                    bm.g3(new vn6(pk7Var2, updates, runnable2, (byte) 27));
                }
                if (cqcVar2 != null) {
                    bm.g3(new qo0(cqcVar2, (byte) 9));
                }
                if (moc.D(user2) && !bf2.V(M0) && z7) {
                    bm.g3(new mf7(pk7Var2, j2, (byte) 12));
                }
            }
        });
    }

    public final void j0(TLRPC.TL_inputPhoto tL_inputPhoto) {
        TLRPC.Photo photo;
        long e = getUserConfig().e();
        if (tL_inputPhoto == null) {
            yj7 U0 = U0(e);
            ArrayList arrayList = U0.b;
            if (arrayList.size() > 0 && (photo = (TLRPC.Photo) arrayList.get(0)) != null) {
                U0.e(photo.id);
            }
            TLMethod_photos_updateProfilePhoto tLMethod_photos_updateProfilePhoto = new TLMethod_photos_updateProfilePhoto();
            tLMethod_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            TLRPC.User Z1 = Z1(Long.valueOf(getUserConfig().e()));
            if (Z1 == null) {
                Z1 = getUserConfig().f();
            }
            if (Z1 == null) {
                return;
            }
            if (Z1.photo != null) {
                en7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new il7(messagesStorage, Z1.id, Z1.photo.photo_id, (byte) 0));
            }
            getNotificationCenter().k(xw7.l0, new Object[0]);
            getNotificationCenter().k(2, Integer.valueOf(w5));
            getConnectionsManager().sendRequest(tLMethod_photos_updateProfilePhoto, new ve7(this, e, (byte) 6));
            return;
        }
        TLMethod_photos_deletePhotos tLMethod_photos_deletePhotos = new TLMethod_photos_deletePhotos();
        tLMethod_photos_deletePhotos.id.add(tL_inputPhoto);
        U0(e).e(tL_inputPhoto.id);
        getConnectionsManager().sendRequest(tLMethod_photos_deletePhotos, null);
    }

    public final void j2(o0c o0cVar, n0c n0cVar, boolean z) {
        TLRPC.TL_theme tL_theme;
        String str;
        boolean z2;
        boolean z3;
        if (n0cVar != null) {
            tL_theme = n0cVar.r;
            str = n0cVar.o;
        } else {
            tL_theme = o0cVar.G;
            str = o0cVar.e;
        }
        if (n0cVar == null && o0cVar.h) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (n0cVar != null) {
            z3 = n0cVar.q;
        } else {
            z3 = o0cVar.n;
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
        getConnectionsManager().sendRequest(tLMethod_account_installTheme, new eh2((byte) 0));
        if (!TextUtils.isEmpty(str)) {
            TLMethod_account_installWallPaper tLMethod_account_installWallPaper = new TLMethod_account_installWallPaper();
            TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
            tL_inputWallPaperSlug.slug = str;
            tLMethod_account_installWallPaper.wallpaper = tL_inputWallPaperSlug;
            TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
            tLMethod_account_installWallPaper.settings = tL_wallPaperSettings;
            tL_wallPaperSettings.blur = z2;
            tL_wallPaperSettings.motion = z3;
            getConnectionsManager().sendRequest(tLMethod_account_installWallPaper, new eh2((byte) 0));
        }
    }

    public final void j3(final long j, final long j2, final boolean z, final int i, final int i2, final int i3, boolean z2, final int i4, final int i5, final int i6, final int i7, final int i8, final long j3, final int i9, final int i10, final int i11, final int i12, final boolean z3, final int i13, boolean z4, final boolean z6, final boolean z7, s5c s5cVar, long j4) {
        int i14;
        s5c s5cVar2;
        TLRPC.TL_forumTopic g;
        if (l21.a) {
            StringBuilder o = vu8.o(j, "load messages in chat ", " topic_id ");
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
            zf4.b(o.toString());
        } else {
            i14 = i4;
        }
        if (l21.a && s5cVar == null && i8 == 0) {
            s5cVar2 = new s5c("MessageLoaderLogger dialogId=" + j + " index=" + i9 + " count=" + i);
        } else {
            s5cVar2 = s5cVar;
        }
        int i15 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
        if ((i15 == 0 || z7 || i8 == 8 || i8 == 3 || i8 == 5 || i8 == 9) && i8 != 2 && (z2 || qi3.B(j))) {
            en7 messagesStorage = getMessagesStorage();
            messagesStorage.getClass();
            messagesStorage.a.b(new pl7(messagesStorage, s5c.d(s5cVar2, "MessagesStorage.getMessages: storageQueue.postRunnable"), s5cVar2, j, j2, i, i2, i3, i14, i5, i6, i8, j3, i9, z6, z7));
            return;
        }
        s5c s5cVar3 = s5cVar2;
        int i16 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TLRPC.Chat M0 = i16 < 0 ? M0(Long.valueOf(-j)) : null;
        if (i8 == 9) {
            TLMethod_ephemeral_getWelcomeMessages tLMethod_ephemeral_getWelcomeMessages = new TLMethod_ephemeral_getWelcomeMessages();
            tLMethod_ephemeral_getWelcomeMessages.peer = l1(j);
            tLMethod_ephemeral_getWelcomeMessages.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequestTyped(tLMethod_ephemeral_getWelcomeMessages, new vpc() {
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
                            tL_messages_messages.messages.add(l74.b(ephemeralMessage));
                        }
                        pk7.this.X3(tL_messages_messages, tL_messages_messages.messages.size(), j, j2, i, i2, i3, false, i5, i10, i7, i11, i12, i6, false, i8, j3, i9, z3, i13, z6, z7, null);
                    }
                }
            }), i5);
        } else if (i8 == 5) {
            TLMethod_messages_getQuickReplyMessages tLMethod_messages_getQuickReplyMessages = new TLMethod_messages_getQuickReplyMessages();
            tLMethod_messages_getQuickReplyMessages.shortcut_id = (int) j3;
            tLMethod_messages_getQuickReplyMessages.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_getQuickReplyMessages, new bh7(this, j, j2, i, i2, i3, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
        } else if (i15 == 0) {
            if (i8 == 2) {
                return;
            }
            if (i8 == 1) {
                TLMethod_messages_getScheduledHistory tLMethod_messages_getScheduledHistory = new TLMethod_messages_getScheduledHistory();
                tLMethod_messages_getScheduledHistory.peer = l1(j);
                tLMethod_messages_getScheduledHistory.hash = j4;
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_getScheduledHistory, new bh7(this, i2, i3, j, j2, i, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
                return;
            }
            boolean z8 = this.G4.contains(Integer.valueOf(i5)) && this.T.f(j) == null;
            if (!bf2.p0(M0) && z4 && !z8 && ((i6 == 3 || i6 == 2) && i7 == 0)) {
                final TLMethod_messages_getPeerDialogs tLMethod_messages_getPeerDialogs = new TLMethod_messages_getPeerDialogs();
                TLRPC.InputPeer l1 = l1(j);
                TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                tL_inputDialogPeer.peer = l1;
                tLMethod_messages_getPeerDialogs.peers.add(tL_inputDialogPeer);
                getConnectionsManager().sendRequest(tLMethod_messages_getPeerDialogs, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        pk7 pk7Var = pk7.this;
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
                                    pk7Var.getMessagesStorage().h1(tL_messages_dialogs, 2);
                                }
                                pk7Var.j3(j, j2, z, i, i2, i3, false, i4, i17, i6, dialog.top_message, 0, j3, i9, i10, dialog.unread_count, i12, z3, dialog.unread_mentions_count, false, z6, z7, null, 0L);
                                return;
                            }
                            return;
                        }
                        bm.g3(new cb6(pk7Var, i17, tLMethod_messages_getPeerDialogs, tL_error, (byte) 9));
                    }
                });
                return;
            }
            TLMethod_messages_getHistory tLMethod_messages_getHistory = new TLMethod_messages_getHistory();
            tLMethod_messages_getHistory.peer = l1(j);
            if (i6 == 4) {
                tLMethod_messages_getHistory.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                tLMethod_messages_getHistory.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                tLMethod_messages_getHistory.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                tLMethod_messages_getHistory.add_offset = (-i) + 6;
            } else if (i16 < 0 && i2 != 0 && bf2.T(M0)) {
                tLMethod_messages_getHistory.add_offset = -1;
                tLMethod_messages_getHistory.limit++;
            }
            tLMethod_messages_getHistory.limit = i;
            tLMethod_messages_getHistory.offset_id = i2;
            tLMethod_messages_getHistory.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_getHistory, new ch7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, tLMethod_messages_getHistory, (byte) 2)), i5);
        } else if (i8 == 3 || bf2.p0(M0)) {
            TLMethod_messages_getSavedHistory tLMethod_messages_getSavedHistory = new TLMethod_messages_getSavedHistory();
            tLMethod_messages_getSavedHistory.peer = l1(j3);
            if (bf2.p0(M0)) {
                tLMethod_messages_getSavedHistory.parent_peer = l1(j);
            }
            if (i6 == 4) {
                tLMethod_messages_getSavedHistory.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                tLMethod_messages_getSavedHistory.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                tLMethod_messages_getSavedHistory.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                tLMethod_messages_getSavedHistory.add_offset = (-i) + 6;
            } else if (i16 < 0 && i2 != 0 && bf2.T(M0)) {
                tLMethod_messages_getSavedHistory.add_offset = -1;
                tLMethod_messages_getSavedHistory.limit++;
            }
            tLMethod_messages_getSavedHistory.limit = i;
            tLMethod_messages_getSavedHistory.offset_id = i2;
            tLMethod_messages_getSavedHistory.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_getSavedHistory, new ch7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, tLMethod_messages_getSavedHistory, (byte) 0)), i5);
        } else if (z4 && z7 && i6 == 2 && i7 == 0 && (g = this.j4.g(-j, j3)) != null) {
            j3(j, j2, z, i, i2, i3, false, i4, i5, i6, g.top_message, i8, j3, i9, i10, g.unread_count, i12, z3, g.unread_mentions_count, false, z6, z7, s5cVar3, 0L);
        } else if (i8 == 0) {
            TLMethod_messages_getReplies tLMethod_messages_getReplies = new TLMethod_messages_getReplies();
            tLMethod_messages_getReplies.peer = l1(j);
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
            } else if (i16 < 0 && i2 != 0 && bf2.T(M0)) {
                tLMethod_messages_getReplies.add_offset = -1;
                tLMethod_messages_getReplies.limit++;
            }
            tLMethod_messages_getReplies.limit = i;
            tLMethod_messages_getReplies.offset_id = i2;
            tLMethod_messages_getReplies.hash = j4;
            System.currentTimeMillis();
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_getReplies, new ch7(this, i, i2, i3, i10, i6, j, j2, i5, i7, i11, i12, i8, j3, i9, z3, i13, z6, z7, tLMethod_messages_getReplies)), i5);
        }
    }

    public final void j4(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                i4((TLRPC.EncryptedChat) arrayList.get(i), true);
            }
        }
    }

    public final boolean j5() {
        if (this.g5 != null && System.currentTimeMillis() - this.f5 < 3600000) {
            return this.g5.sensitive_enabled;
        }
        Set set = this.N3;
        if (set != null && !set.contains("sensitive")) {
            return false;
        }
        return true;
    }

    public final void k(long j, TLRPC.User user, String str, e eVar, boolean z, Runnable runnable, bk7 bk7Var) {
        j(j, user, 0, str, eVar, z, runnable, bk7Var, null, false);
    }

    public final void k2(int i) {
        this.f0.remove(i);
        getNotificationCenter().k(xw7.H5, Integer.valueOf(i));
    }

    public final void k3(TLRPC.User user, TLRPC.Chat chat, boolean z) {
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
        kp6 kp6Var = this.m0;
        if (kp6Var.h(j) < 0) {
            if (l21.a) {
                zf4.b("request spam button for " + j);
            }
            int i = this.Z3.getInt("dialog_bar_vis3" + j, 0);
            if (!z && (i == 1 || i == 3)) {
                if (l21.a) {
                    zf4.b("dialog bar already hidden for " + j);
                    return;
                }
                return;
            }
            kp6Var.k(j, Boolean.TRUE);
            TLMethod_messages_getPeerSettings tLMethod_messages_getPeerSettings = new TLMethod_messages_getPeerSettings();
            if (user != null) {
                tLMethod_messages_getPeerSettings.peer = l1(user.id);
            } else {
                tLMethod_messages_getPeerSettings.peer = l1(-chat.id);
            }
            getConnectionsManager().sendRequest(tLMethod_messages_getPeerSettings, new ve7(this, j, (byte) 17));
        }
    }

    public final void k4(long j, ze2 ze2Var) {
        this.f1.k(ze2Var.b.id, ze2Var);
        this.g1.k(j, ze2Var);
        TLRPC.ChatFull N0 = N0(j);
        if (N0 != null) {
            N0.call = ze2Var.h(ze2Var.a);
        }
        getNotificationCenter().k(xw7.x2, Long.valueOf(j), Long.valueOf(ze2Var.b.id), Boolean.FALSE);
        g3(0, j, true);
    }

    public final void k5(defpackage.kp6 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.k5(kp6):void");
    }

    public final void l(TLRPC.Chat chat, e eVar, ArrayList arrayList, int i, dw2 dw2Var, dw2 dw2Var2, w38 w38Var) {
        int size = arrayList.size();
        int[] iArr = {0};
        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = new TLRPC.TL_messages_invitedUsers();
        tL_messages_invitedUsers.updates = new TLRPC.TL_updates();
        TLRPC.Chat chat2 = chat;
        long j = chat2.id;
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.User user = (TLRPC.User) arrayList.get(i2);
            j(j, user, i, null, eVar, false, new uf7(dw2Var, user, (byte) 15), new yo6(dw2Var2, user, (byte) 11), new ug7(this, tL_messages_invitedUsers, iArr, size, chat2, w38Var), false);
            l4(user, false, false);
            chat2 = chat;
        }
    }

    public final boolean l0() {
        int i = 0;
        while (true) {
            vj7[] vj7VarArr = this.N;
            if (i < vj7VarArr.length) {
                if (v0(vj7VarArr[i])) {
                    return true;
                }
                i++;
            } else {
                return n2();
            }
        }
    }

    public final TLRPC.InputPeer l1(long j) {
        if (j == getUserConfig().e()) {
            return new TLRPC.TL_inputPeerSelf();
        }
        if (j < 0) {
            long j2 = -j;
            TLRPC.Chat M0 = M0(Long.valueOf(j2));
            if (bf2.T(M0)) {
                if (M0 != null && M0.access_hash == 0) {
                    long j3 = M0.fromMessageDialogId;
                    if (j3 != 0 && j3 != j && M0.fromMessageId != 0) {
                        TLRPC.TL_inputPeerChannelFromMessage tL_inputPeerChannelFromMessage = new TLRPC.TL_inputPeerChannelFromMessage();
                        tL_inputPeerChannelFromMessage.channel_id = j2;
                        tL_inputPeerChannelFromMessage.peer = l1(M0.fromMessageDialogId);
                        tL_inputPeerChannelFromMessage.msg_id = M0.fromMessageId;
                        return tL_inputPeerChannelFromMessage;
                    }
                }
                TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
                tL_inputPeerChannel.channel_id = j2;
                tL_inputPeerChannel.access_hash = M0.access_hash;
                return tL_inputPeerChannel;
            }
            TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
            tL_inputPeerChat.chat_id = j2;
            return tL_inputPeerChat;
        }
        TLRPC.User Z1 = Z1(Long.valueOf(j));
        if (Z1 != null && Z1.access_hash == 0) {
            long j4 = Z1.fromMessageDialogId;
            if (j4 != 0 && j4 != j && Z1.fromMessageId != 0) {
                TLRPC.TL_inputPeerUserFromMessage tL_inputPeerUserFromMessage = new TLRPC.TL_inputPeerUserFromMessage();
                tL_inputPeerUserFromMessage.user_id = j;
                tL_inputPeerUserFromMessage.peer = l1(Z1.fromMessageDialogId);
                tL_inputPeerUserFromMessage.msg_id = Z1.fromMessageId;
                return tL_inputPeerUserFromMessage;
            }
        }
        TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
        tL_inputPeerUser.user_id = j;
        if (Z1 != null) {
            tL_inputPeerUser.access_hash = Z1.access_hash;
        }
        return tL_inputPeerUser;
    }

    public final void l2() {
        this.g5 = null;
        this.f5 = 0L;
    }

    public final void l3(int i) {
        SparseIntArray sparseIntArray = this.j2;
        if (sparseIntArray.indexOfKey(i) < 0) {
            SharedPreferences j = getUserConfig().j();
            if (!j.getBoolean("2pinnedDialogsLoaded" + i, false)) {
                sparseIntArray.put(i, 1);
                TLMethod_messages_getPinnedDialogs tLMethod_messages_getPinnedDialogs = new TLMethod_messages_getPinnedDialogs();
                tLMethod_messages_getPinnedDialogs.folder_id = i;
                getConnectionsManager().sendRequest(tLMethod_messages_getPinnedDialogs, new vf7(this, i, (byte) 0));
            }
        }
    }

    public final boolean l4(org.telegram.tgnet.TLRPC.User r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.l4(org.telegram.tgnet.TLRPC$User, boolean, boolean):boolean");
    }

    public final boolean l5() {
        return !this.n4.d3.f;
    }

    public final void m(String str, boolean z) {
        TLMethod_account_toggleWebBrowserSettingsException tLMethod_account_toggleWebBrowserSettingsException = new TLMethod_account_toggleWebBrowserSettingsException();
        tLMethod_account_toggleWebBrowserSettingsException.flags |= 1;
        tLMethod_account_toggleWebBrowserSettingsException.open_external_browser = z;
        tLMethod_account_toggleWebBrowserSettingsException.url = str;
        getConnectionsManager().sendRequestTyped(tLMethod_account_toggleWebBrowserSettingsException, new yf7(this, (byte) 3));
    }

    public final void m0(int i, long j, SparseArray sparseArray) {
        Utilities.d.b(new rf7(this, i, (byte) 1));
        if (sparseArray != null) {
            bm.g3(new kx6(this, j, sparseArray, (byte) 2));
        }
    }

    public final void m2(int i, long j) {
        if (this.j1.contains(Long.valueOf(j))) {
            return;
        }
        LongSparseLongArray longSparseLongArray = this.k1;
        int indexOfKey = longSparseLongArray.indexOfKey(j);
        if (indexOfKey >= 0) {
            longSparseLongArray.removeAt(indexOfKey);
        }
        h3(Z1(Long.valueOf(j)), i, true, null);
    }

    public final void m3(boolean z, r71 r71Var) {
        if (r71Var != null) {
            this.y4 = r71Var;
        }
        if (getUserConfig().o()) {
            if (!z) {
                if (getUserConfig().Q) {
                    return;
                }
            } else {
                getUserConfig().Q = false;
                getUserConfig().u(false);
            }
            getConnectionsManager().sendRequest(new TLMethod_messages_getDialogFilters(), new ye7(this, (byte) 17));
        }
    }

    public final void m4(ArrayList arrayList, boolean z) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                if (l4((TLRPC.User) arrayList.get(i), z, false)) {
                    z2 = true;
                }
            }
            if (z2) {
                bm.g3(new ai7(this, (byte) 14));
            }
        }
    }

    public final void m5(TLRPC.Chat chat, int i, boolean z, wn1 wn1Var) {
        if (chat == null) {
            return;
        }
        Utilities.d.b(new an3(this, chat, z, i, wn1Var));
    }

    public final void n(ArrayList arrayList) {
        SharedPreferences.Editor edit = u1(this.currentAccount).Z3.edit();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
            if (dialog.peer != null && (dialog.notify_settings instanceof TLRPC.TL_peerNotifySettings)) {
                jz7 jz7Var = getNotificationsController().h0;
                jz7Var.getClass();
                long F1 = fc7.F1(dialog.peer);
                if ((dialog.notify_settings.flags & 2) != 0) {
                    edit.putBoolean(j47.n(F1, "silent_"), dialog.notify_settings.silent);
                } else {
                    edit.remove("silent_" + F1);
                }
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(jz7Var.a);
                TLRPC.PeerNotifySettings peerNotifySettings = dialog.notify_settings;
                if ((peerNotifySettings.flags & 4) != 0) {
                    if (peerNotifySettings.mute_until > connectionsManager.getCurrentTime()) {
                        if (dialog.notify_settings.mute_until > connectionsManager.getCurrentTime() + 31536000) {
                            edit.putInt("notify2_" + F1, 2);
                            dialog.notify_settings.mute_until = Integer.MAX_VALUE;
                        } else {
                            edit.putInt("notify2_" + F1, 3);
                            edit.putInt(j47.n(F1, "notifyuntil_"), dialog.notify_settings.mute_until);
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
        TLRPC.UserFull a2 = a2(getUserConfig().e());
        if (a2 != null) {
            a2.sponsored_enabled = false;
            getMessagesStorage().p2(a2, false);
            if (z) {
                TLMethod_account_toggleSponsoredMessages tLMethod_account_toggleSponsoredMessages = new TLMethod_account_toggleSponsoredMessages();
                tLMethod_account_toggleSponsoredMessages.enabled = false;
                getConnectionsManager().sendRequest(tLMethod_account_toggleSponsoredMessages, null);
            }
        }
    }

    public final boolean n2() {
        if (this.I0.size() <= 1 || !this.q4.contains(0)) {
            return false;
        }
        return true;
    }

    public final void n3() {
        if (this.M0) {
            return;
        }
        this.M0 = true;
        getConnectionsManager().sendRequest(new TLMethod_messages_getSuggestedDialogFilters(), new ye7(this, (byte) 26));
    }

    public final void n4(int i, String str) {
        if (!TextUtils.isEmpty(str) && !this.e2 && getUserConfig().e() != 0) {
            if (!getUserConfig().d || !str.equals(hqa.f)) {
                this.e2 = true;
                this.f2 = SystemClock.elapsedRealtime();
                if (hqa.k == null) {
                    hqa.k = new byte[256];
                    Utilities.b.nextBytes(hqa.k);
                    hqa.z();
                }
                TLMethod_account_registerDevice tLMethod_account_registerDevice = new TLMethod_account_registerDevice();
                tLMethod_account_registerDevice.token_type = i;
                tLMethod_account_registerDevice.token = str;
                tLMethod_account_registerDevice.no_muted = false;
                tLMethod_account_registerDevice.secret = hqa.k;
                for (int i2 = 0; i2 < 4; i2++) {
                    znc h = znc.h(i2);
                    if (i2 != this.currentAccount && h.o()) {
                        long e = h.e();
                        tLMethod_account_registerDevice.other_uids.add(Long.valueOf(e));
                        if (l21.a) {
                            o40.q(this.currentAccount, vu8.o(e, "add other uid = ", " for account "));
                        }
                    }
                }
                getConnectionsManager().sendRequest(tLMethod_account_registerDevice, new aj7(this, i, str, (byte) 0));
            }
        }
    }

    public final boolean n5() {
        String str = this.U3;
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
                        if (t2(j) != dialog.spam) {
                            if (editor == null) {
                                editor = this.Z3.edit();
                            }
                            g4(editor, j, dialog.spam);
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
                bm.g3(new df7(this, arrayList2, (byte) 4));
            }
        }
    }

    public final void o0(long j, int i, long j2) {
        getMessagesStorage().u1(j);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i));
        en7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new mm7(messagesStorage, arrayList, j2, (byte) 1));
    }

    public final TLRPC.InputPeer o1(TLRPC.Peer peer) {
        if (peer instanceof TLRPC.TL_peerChat) {
            TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
            tL_inputPeerChat.chat_id = peer.chat_id;
            return tL_inputPeerChat;
        } else if (peer instanceof TLRPC.TL_peerChannel) {
            TLRPC.Chat M0 = M0(Long.valueOf(peer.channel_id));
            if (M0 != null && M0.access_hash == 0) {
                long j = M0.fromMessageDialogId;
                if (j != 0 && j != peer.channel_id && M0.fromMessageId != 0) {
                    TLRPC.TL_inputPeerChannelFromMessage tL_inputPeerChannelFromMessage = new TLRPC.TL_inputPeerChannelFromMessage();
                    tL_inputPeerChannelFromMessage.channel_id = peer.channel_id;
                    tL_inputPeerChannelFromMessage.peer = l1(M0.fromMessageDialogId);
                    tL_inputPeerChannelFromMessage.msg_id = M0.fromMessageId;
                    return tL_inputPeerChannelFromMessage;
                }
            }
            TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
            tL_inputPeerChannel.channel_id = peer.channel_id;
            if (M0 != null) {
                tL_inputPeerChannel.access_hash = M0.access_hash;
            }
            return tL_inputPeerChannel;
        } else {
            TLRPC.User Z1 = Z1(Long.valueOf(peer.user_id));
            if (Z1 != null && Z1.access_hash == 0 && Z1.fromMessageDialogId != 0 && Z1.fromMessageId != 0) {
                TLRPC.TL_inputPeerUserFromMessage tL_inputPeerUserFromMessage = new TLRPC.TL_inputPeerUserFromMessage();
                tL_inputPeerUserFromMessage.user_id = peer.user_id;
                tL_inputPeerUserFromMessage.peer = l1(Z1.fromMessageDialogId);
                tL_inputPeerUserFromMessage.msg_id = Z1.fromMessageId;
                return tL_inputPeerUserFromMessage;
            }
            TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
            tL_inputPeerUser.user_id = peer.user_id;
            if (Z1 != null) {
                tL_inputPeerUser.access_hash = Z1.access_hash;
            }
            return tL_inputPeerUser;
        }
    }

    public final boolean o2(TLRPC.Chat chat) {
        TLRPC.Chat M0;
        if (chat == null) {
            return false;
        }
        TLRPC.InputChannel inputChannel = chat.migrated_to;
        if (inputChannel != null && (M0 = M0(Long.valueOf(inputChannel.channel_id))) != null) {
            return M0.noforwards;
        }
        return chat.noforwards;
    }

    public final void o3(long j, TLRPC.Chat chat) {
        TLRPC.InputPeer tL_inputPeerChannel;
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (chat instanceof TLRPC.TL_channel) {
            long j2 = chat.id;
            kp6 kp6Var = this.U0;
            if (kp6Var.h(j2) < 0) {
                int i = (chat.access_hash > 0L ? 1 : (chat.access_hash == 0L ? 0 : -1));
                if (i == 0 && chat.fromMessageDialogId != 0 && chat.fromMessageId != 0) {
                    tL_inputPeerChannel = new TLRPC.TL_inputPeerChannelFromMessage();
                    tL_inputPeerChannel.channel_id = chat.id;
                    tL_inputPeerChannel.peer = l1(chat.fromMessageDialogId);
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
                kp6Var.k(chat.id, Boolean.TRUE);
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
                        zf4.g(exc, true);
                        j = getMessagesStorage().A(nativeByteBuffer);
                        getConnectionsManager().sendRequest(tLMethod_messages_getPeerDialogs, new ig7(this, j, chat, (byte) 13));
                    }
                    j = getMessagesStorage().A(nativeByteBuffer);
                }
                getConnectionsManager().sendRequest(tLMethod_messages_getPeerDialogs, new ig7(this, j, chat, (byte) 13));
            }
        }
    }

    public final void o4(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.r4;
        Integer num = (Integer) hashMap.get(valueOf);
        if (num != null) {
            if (num.intValue() > 1) {
                hashMap.put(Long.valueOf(j), Integer.valueOf(num.intValue() - 1));
                return;
            }
            hashMap.remove(Long.valueOf(j));
            if (!u2((TLRPC.Dialog) this.T.f(j)) && l0()) {
                k5(null);
                getNotificationCenter().k(xw7.R2, Long.valueOf(j));
            }
        }
    }

    public final boolean o5() {
        String str = this.n4.b2.f;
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
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.T.f(qi3.n(tL_folderPeer.peer));
                if (dialog != null) {
                    int i3 = dialog.folder_id;
                    int i4 = tL_folderPeer.folder_id;
                    if (i3 != i4) {
                        dialog.pinned = false;
                        dialog.pinnedNum = 0;
                        dialog.folder_id = i4;
                        this.j0 = true;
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

    public final boolean p2(long j) {
        if (j < 0) {
            return bf2.Y(M0(Long.valueOf(-j)));
        }
        return false;
    }

    public final void p3(TLRPC.InputPeer inputPeer, long j) {
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        if (inputPeer != null) {
            long m = qi3.m(inputPeer);
            kp6 kp6Var = this.V0;
            if (kp6Var.h(m) >= 0) {
                return;
            }
            kp6Var.k(m, Boolean.TRUE);
            if (l21.a) {
                zf4.b("load unknown dialog " + m);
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
                    zf4.g(exc, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j = getMessagesStorage().A(nativeByteBuffer);
                    getConnectionsManager().sendRequest(tLMethod_messages_getPeerDialogs, new of7(this, j, m, (byte) 1));
                }
                j = getMessagesStorage().A(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(tLMethod_messages_getPeerDialogs, new of7(this, j, m, (byte) 1));
        }
    }

    public final void p4(ArrayList arrayList, long j) {
        if (j != 0 || (arrayList != null && !arrayList.isEmpty())) {
            TLMethod_messages_getPeerDialogs tLMethod_messages_getPeerDialogs = new TLMethod_messages_getPeerDialogs();
            kp6 kp6Var = this.D4;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.InputPeer l1 = l1(((TLRPC.Dialog) arrayList.get(i)).id);
                    if (!(l1 instanceof TLRPC.TL_inputPeerChannel) || l1.access_hash != 0) {
                        TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                        tL_inputDialogPeer.peer = l1;
                        long m = qi3.m(l1);
                        Long l = (Long) kp6Var.f(m);
                        if (l == null || System.currentTimeMillis() - l.longValue() > 240000) {
                            tLMethod_messages_getPeerDialogs.peers.add(tL_inputDialogPeer);
                            kp6Var.k(m, Long.valueOf(System.currentTimeMillis()));
                        }
                    }
                }
            } else {
                TLRPC.InputPeer l12 = l1(j);
                if (!(l12 instanceof TLRPC.TL_inputPeerChannel) || l12.access_hash != 0) {
                    TLRPC.TL_inputDialogPeer tL_inputDialogPeer2 = new TLRPC.TL_inputDialogPeer();
                    tL_inputDialogPeer2.peer = l12;
                    long m2 = qi3.m(l12);
                    Long l2 = (Long) kp6Var.f(m2);
                    if (l2 == null || System.currentTimeMillis() - l2.longValue() > 240000) {
                        tLMethod_messages_getPeerDialogs.peers.add(tL_inputDialogPeer2);
                        kp6Var.k(m2, Long.valueOf(System.currentTimeMillis()));
                    }
                } else {
                    return;
                }
            }
            if (tLMethod_messages_getPeerDialogs.peers.isEmpty()) {
                return;
            }
            getConnectionsManager().sendRequest(tLMethod_messages_getPeerDialogs, new ye7(this, (byte) 23));
        }
    }

    public final boolean p5(TLRPC.User user) {
        if (user == null || user.id != this.n4.r3.f()) {
            String str = this.n4.b2.f;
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

    public final void q(ArrayList arrayList, ArrayList arrayList2, TLRPC.TL_pendingSuggestion tL_pendingSuggestion) {
        HashSet hashSet;
        if (arrayList != null) {
            hashSet = new HashSet(arrayList);
        } else {
            hashSet = new HashSet();
        }
        this.x3 = hashSet;
        if (arrayList2 != null) {
            this.y3 = new HashSet(arrayList2);
        }
        this.z3 = tL_pendingSuggestion;
        getNotificationCenter().k(xw7.u1, new Object[0]);
        SharedPreferences.Editor edit = this.a4.edit();
        edit.putStringSet("pendingSuggestions", this.x3);
        edit.putStringSet("dismissedSuggestions", this.y3);
        edit.apply();
    }

    public final void q0(int i, boolean[] zArr) {
        ArrayList arrayList;
        if (i == 0) {
            return;
        }
        long j = i | 2305843009213693952L;
        kp6 kp6Var = this.T;
        if (((TLRPC.Dialog) kp6Var.f(j)) instanceof TLRPC.TL_dialogFolder) {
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
        tL_folder.title = wi6.M0(2131754121, null);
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
                if (dialog.id != this.u2) {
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
        kp6Var.k(j, tL_dialogFolder);
        arrayList.add(0, tL_dialogFolder);
    }

    public final TLRPC.InputUser q1(long j) {
        return s1(Z1(Long.valueOf(j)));
    }

    public final boolean q2(long j, long j2) {
        return r2(j, j2, null);
    }

    public final void q3(int i, TLRPC.User user, boolean z) {
        en7 messagesStorage = getMessagesStorage();
        if (user == null) {
            messagesStorage.getClass();
        } else {
            messagesStorage.a.b(new pt1(messagesStorage, user, z, i, (byte) 9));
        }
    }

    public final void q4(TLRPC.InputPeer inputPeer, long j) {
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
                zf4.g(exc, true);
                j = getMessagesStorage().A(nativeByteBuffer);
                long j2 = j;
                TLMethod_messages_getUnreadMentions tLMethod_messages_getUnreadMentions = new TLMethod_messages_getUnreadMentions();
                tLMethod_messages_getUnreadMentions.peer = inputPeer;
                tLMethod_messages_getUnreadMentions.limit = 1;
                getConnectionsManager().sendRequest(tLMethod_messages_getUnreadMentions, new ig7(this, inputPeer, j2, (byte) 10));
            }
            j = getMessagesStorage().A(nativeByteBuffer);
        }
        long j22 = j;
        TLMethod_messages_getUnreadMentions tLMethod_messages_getUnreadMentions2 = new TLMethod_messages_getUnreadMentions();
        tLMethod_messages_getUnreadMentions2.peer = inputPeer;
        tLMethod_messages_getUnreadMentions2.limit = 1;
        getConnectionsManager().sendRequest(tLMethod_messages_getUnreadMentions2, new ig7(this, inputPeer, j22, (byte) 10));
    }

    public final void r(TL_update.TL_updateWebBrowserException tL_updateWebBrowserException) {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.s5;
        if (tL_webBrowserSettings == null) {
            return;
        }
        if (tL_updateWebBrowserException.delete) {
            if (q7e.a(tL_updateWebBrowserException.flags, 1)) {
                boolean z = tL_updateWebBrowserException.open_external_browser;
                TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = this.s5;
                if (z) {
                    k0(tL_webBrowserSettings2.external_exceptions, tL_updateWebBrowserException.exception);
                } else {
                    k0(tL_webBrowserSettings2.inapp_exceptions, tL_updateWebBrowserException.exception);
                }
            } else {
                k0(this.s5.external_exceptions, tL_updateWebBrowserException.exception);
                k0(this.s5.inapp_exceptions, tL_updateWebBrowserException.exception);
            }
        } else if (tL_updateWebBrowserException.open_external_browser) {
            ArrayList<TL_account.WebDomainException> arrayList = tL_webBrowserSettings.external_exceptions;
            TL_account.WebDomainException webDomainException = tL_updateWebBrowserException.exception;
            k0(arrayList, webDomainException);
            arrayList.add(webDomainException);
            k0(this.s5.inapp_exceptions, tL_updateWebBrowserException.exception);
        } else {
            ArrayList<TL_account.WebDomainException> arrayList2 = tL_webBrowserSettings.inapp_exceptions;
            TL_account.WebDomainException webDomainException2 = tL_updateWebBrowserException.exception;
            k0(arrayList2, webDomainException2);
            arrayList2.add(webDomainException2);
            k0(this.s5.external_exceptions, tL_updateWebBrowserException.exception);
        }
        h5(this.s5);
    }

    public final Runnable r0(long j, int i, ek7 ek7Var) {
        int i2;
        long j2;
        int i3;
        int i4;
        pk7 pk7Var;
        SharedPreferences sharedPreferences = u1(this.currentAccount).Z3;
        if (i == 0) {
            i2 = sharedPreferences.getInt("diditem" + j, 0);
        } else {
            i2 = i;
        }
        int generateClassGuid = ConnectionsManager.generateClassGuid();
        if (qi3.y(j)) {
            j2 = -j;
        } else {
            j2 = 0;
        }
        if (j2 != 0 && getMessagesController().M0(Long.valueOf(j2)) == null) {
            boolean[] zArr = new boolean[1];
            Runnable[] runnableArr = new Runnable[1];
            en7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new pf7(this, zArr, messagesStorage, j2, runnableArr, j, i2, ek7Var));
            return new qf7(zArr, runnableArr, (byte) 0);
        }
        if (bm.S1()) {
            i3 = 30;
        } else {
            i3 = 20;
        }
        int i5 = i3;
        int i6 = i2;
        nj7 nj7Var = new nj7(this, generateClassGuid, i5, i6, j, ek7Var);
        getNotificationCenter().a(nj7Var, xw7.G);
        getNotificationCenter().a(nj7Var, xw7.H);
        if (i6 != 0) {
            pk7Var = this;
            i4 = generateClassGuid;
            pk7Var.j3(j, 0L, true, i5, i6, 0, true, 0, i4, 3, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        } else {
            i4 = generateClassGuid;
            pk7Var = this;
            pk7Var.j3(j, 0L, true, i5, i6, 0, true, 0, i4, 2, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        }
        return new rf7(pk7Var, i4, (byte) 0);
    }

    public final TLRPC.InputUser r1(TLRPC.InputPeer inputPeer) {
        if (inputPeer == null) {
            return new TLRPC.TL_inputUserEmpty();
        }
        if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
            return new TLRPC.TL_inputUserSelf();
        }
        if (inputPeer.access_hash == 0) {
            TLRPC.User Z1 = Z1(Long.valueOf(inputPeer.user_id));
            if (Z1.access_hash == 0 && Z1.fromMessageDialogId != 0 && Z1.fromMessageId != 0) {
                TLRPC.TL_inputUserFromMessage tL_inputUserFromMessage = new TLRPC.TL_inputUserFromMessage();
                tL_inputUserFromMessage.user_id = inputPeer.user_id;
                tL_inputUserFromMessage.peer = l1(Z1.fromMessageDialogId);
                tL_inputUserFromMessage.msg_id = Z1.fromMessageId;
                return tL_inputUserFromMessage;
            }
        }
        TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
        tL_inputUser.user_id = inputPeer.user_id;
        tL_inputUser.access_hash = inputPeer.access_hash;
        return tL_inputUser;
    }

    public final boolean r2(long j, long j2, TLRPC.Chat chat) {
        Boolean bool;
        StringBuilder sb = new StringBuilder("notify2_");
        boolean z = false;
        sb.append(vy7.p(j, j2, false));
        String sb2 = sb.toString();
        SharedPreferences sharedPreferences = this.Z3;
        int i = sharedPreferences.getInt(sb2, -1);
        if (i == -1) {
            if (chat != null) {
                if (bf2.T(chat) && !chat.megagroup) {
                    z = true;
                }
                bool = Boolean.valueOf(z);
            } else {
                bool = null;
            }
            Boolean bool2 = bool;
            if (j2 != 0) {
                return r2(j, 0L, chat);
            }
            return !getNotificationsController().x(j, bool2, false, false);
        } else if (i == 2) {
            return true;
        } else {
            if (i == 3) {
                if (sharedPreferences.getInt("notifyuntil_" + vy7.p(j, j2, false), 0) >= getConnectionsManager().getCurrentTime()) {
                    return true;
                }
            }
            return false;
        }
    }

    public final void r3() {
        bm.r(this.r5);
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.s5;
        pj7 pj7Var = this.t5;
        if (tL_webBrowserSettings == null) {
            pj7Var.e(this.currentAccount, null, new yf7(this, (byte) 0));
        }
        pj7Var.d(this.currentAccount, null);
        pj7Var.c(this.currentAccount, null, new fj7(this, (byte) 2));
    }

    public final void r4(long j, HashMap hashMap, int i) {
        boolean z;
        HashMap hashMap2;
        kp6 kp6Var;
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
            hashMap2 = this.A1;
            kp6Var = this.B1;
        } else if (z2) {
            hashMap2 = this.C1;
            kp6Var = this.D1;
        } else {
            hashMap2 = this.y1;
            kp6Var = this.z1;
        }
        HashMap hashMap3 = hashMap2;
        kp6 kp6Var2 = kp6Var;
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
            getConnectionsManager().sendRequest(tLMethod_messages_getWebPagePreview, new z75(this, hashMap3, str, kp6Var2, j, i));
        }
    }

    public final void r5(long j, boolean z, boolean z2, boolean z3) {
        TLMethod_channels_toggleForum tLMethod_channels_toggleForum = new TLMethod_channels_toggleForum();
        tLMethod_channels_toggleForum.channel = h1(j);
        tLMethod_channels_toggleForum.enabled = z;
        tLMethod_channels_toggleForum.tabs = z2;
        tLMethod_channels_toggleForum.sidebar = z3;
        getConnectionsManager().sendRequest(tLMethod_channels_toggleForum, new ye7(this, (byte) 15), 64);
        getNotificationCenter().k(xw7.z5, Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3));
    }

    public final void s(TL_update.TL_updateWebBrowserSettings tL_updateWebBrowserSettings) {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.s5;
        if (tL_webBrowserSettings == null) {
            return;
        }
        tL_webBrowserSettings.open_external_browser = tL_updateWebBrowserSettings.open_external_browser;
        tL_webBrowserSettings.display_close_button = tL_updateWebBrowserSettings.display_close_button;
        h5(tL_webBrowserSettings);
    }

    public final TLRPC.InputUser s1(TLRPC.User user) {
        if (user == null) {
            return new TLRPC.TL_inputUserEmpty();
        }
        if (user.id == getUserConfig().e()) {
            return new TLRPC.TL_inputUserSelf();
        }
        if (user.access_hash == 0 && user.fromMessageDialogId != 0 && user.fromMessageId != 0) {
            TLRPC.TL_inputUserFromMessage tL_inputUserFromMessage = new TLRPC.TL_inputUserFromMessage();
            tL_inputUserFromMessage.user_id = user.id;
            tL_inputUserFromMessage.peer = l1(user.fromMessageDialogId);
            tL_inputUserFromMessage.msg_id = user.fromMessageId;
            return tL_inputUserFromMessage;
        }
        TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
        tL_inputUser.user_id = user.id;
        tL_inputUser.access_hash = user.access_hash;
        return tL_inputUser;
    }

    public final boolean s2(long j, long j2) {
        return this.Z3.getBoolean("sound_enabled_" + vy7.p(j, j2, false), true);
    }

    public final void s3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.s3():void");
    }

    public final void s4(ArrayList arrayList, long j) {
        int i = 0;
        int i2 = this.W.get(j, 0);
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

    public final void s5(long j, boolean z) {
        TLMethod_channels_togglePreHistoryHidden tLMethod_channels_togglePreHistoryHidden = new TLMethod_channels_togglePreHistoryHidden();
        tLMethod_channels_togglePreHistoryHidden.channel = h1(j);
        tLMethod_channels_togglePreHistoryHidden.enabled = z;
        getConnectionsManager().sendRequest(tLMethod_channels_togglePreHistoryHidden, new ye7(this, (byte) 10), 64);
    }

    public final void t(int i, int i2, long j, String str, boolean z) {
        String str2 = j + "_" + i;
        HashMap hashMap = this.m5;
        if (hashMap.containsKey(str2)) {
            return;
        }
        TLMethod_messages_toggleSuggestedPostApproval tLMethod_messages_toggleSuggestedPostApproval = new TLMethod_messages_toggleSuggestedPostApproval();
        tLMethod_messages_toggleSuggestedPostApproval.reject = z;
        tLMethod_messages_toggleSuggestedPostApproval.peer = getMessagesController().l1(j);
        tLMethod_messages_toggleSuggestedPostApproval.msg_id = i;
        if (i2 > 0) {
            tLMethod_messages_toggleSuggestedPostApproval.schedule_date = i2;
            tLMethod_messages_toggleSuggestedPostApproval.flags |= 1;
        }
        if (z && !TextUtils.isEmpty(str)) {
            tLMethod_messages_toggleSuggestedPostApproval.reject_comment = str;
        }
        hashMap.put(j + "_" + i, Boolean.valueOf(!z));
        getConnectionsManager().sendRequest(tLMethod_messages_toggleSuggestedPostApproval, new ku(this, j, i));
    }

    public final boolean t2(long j) {
        if (j <= 0 || !j47.v("dialog_bar_spam", j, this.Z3, false)) {
            return false;
        }
        return true;
    }

    public final void t3(long r18, int r20, int r21, int r22, boolean r23, long r24, int r26, boolean r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.t3(long, int, int, int, boolean, long, int, boolean, int):void");
    }

    public final void t4(TLRPC.Dialog dialog) {
        if (dialog == null) {
            return;
        }
        long j = dialog.id;
        if (this.F.remove(dialog) && qi3.x(dialog)) {
            Utilities.d.b(new mf7(this, j, (byte) 7));
        }
        this.y.remove(dialog);
        this.H.remove(dialog);
        this.I.remove(dialog);
        this.G.remove(dialog);
        this.J.remove(dialog);
        this.M.remove(dialog);
        this.K.remove(dialog);
        this.L.remove(dialog);
        this.E.remove(dialog);
        int i = 0;
        while (true) {
            vj7[] vj7VarArr = this.N;
            if (i >= vj7VarArr.length) {
                break;
            }
            vj7 vj7Var = vj7VarArr[i];
            if (vj7Var != null) {
                vj7Var.k.remove(dialog);
                this.N[i].l.remove(dialog);
            }
            i++;
        }
        this.s4.remove(dialog);
        this.T.l(j);
        ArrayList arrayList = (ArrayList) this.w.get(dialog.folder_id);
        if (arrayList != null) {
            arrayList.remove(dialog);
        }
        u4(dialog);
    }

    public final void t5(final long j, final long j2, boolean z, boolean z2, final boolean z3, final Runnable runnable, final Runnable runnable2) {
        TLRPC.InputUser tL_inputUserEmpty;
        TLMethod_channels_toggleJoinRequest tLMethod_channels_toggleJoinRequest = new TLMethod_channels_toggleJoinRequest();
        tLMethod_channels_toggleJoinRequest.channel = h1(j);
        tLMethod_channels_toggleJoinRequest.enabled = z;
        tLMethod_channels_toggleJoinRequest.apply_to_invites = z2;
        if (z3) {
            if (j2 != 0) {
                tL_inputUserEmpty = q1(j2);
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
                    final pk7 pk7Var = pk7.this;
                    pk7Var.b4((TLRPC.Updates) tLObject, false);
                    final boolean z4 = z3;
                    final long j3 = j;
                    final long j4 = j2;
                    bm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            TLRPC.ChatFull N0;
                            boolean z6;
                            pk7 pk7Var2 = pk7.this;
                            if (z4 && (N0 = pk7Var2.N0(j3)) != null) {
                                int i = N0.flags2;
                                long j5 = j4;
                                if (j5 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                N0.flags2 = q7e.b(i, 8388608, z6);
                                N0.guard_bot_id = j5;
                                pk7Var2.getMessagesStorage().S1(N0, false);
                                xw7 notificationCenter = pk7Var2.getNotificationCenter();
                                Boolean bool = Boolean.FALSE;
                                notificationCenter.k(xw7.V, N0, 0, bool, bool);
                            }
                            pk7Var2.getNotificationCenter().k(2, 8192);
                        }
                    }, 100L);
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

    public final void u(long j) {
        TLRPC.Chat M0;
        TLRPC.User user = null;
        if (j > 0) {
            TLRPC.User Z1 = Z1(Long.valueOf(j));
            if (Z1 != null) {
                user = Z1;
                M0 = null;
            } else {
                return;
            }
        } else {
            M0 = M0(Long.valueOf(-j));
            if (M0 == null) {
                return;
            }
        }
        LongSparseIntArray longSparseIntArray = this.z0;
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
        int i = this.A0;
        if (i >= 0) {
            this.A0 = i + 1;
        }
        getNotificationCenter().k(xw7.i0, new Object[0]);
        TLMethod_contacts_block tLMethod_contacts_block = new TLMethod_contacts_block();
        if (user != null) {
            tLMethod_contacts_block.id = p1(user);
        } else {
            tLMethod_contacts_block.id = n1(M0);
        }
        getConnectionsManager().sendRequest(tLMethod_contacts_block, new eh2((byte) 0));
    }

    public final void u0(TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs) {
        TLRPC.InputPeer tL_inputPeerUser;
        int size = tL_messages_peerDialogs.dialogs.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.Dialog dialog = tL_messages_peerDialogs.dialogs.get(i2);
            if (dialog instanceof TLRPC.TL_dialogFolder) {
                TLRPC.TL_dialogFolder tL_dialogFolder = (TLRPC.TL_dialogFolder) dialog;
                long n = qi3.n(dialog.peer);
                if (tL_dialogFolder.top_message != 0 && n != 0) {
                    int size2 = tL_messages_peerDialogs.messages.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        TLRPC.Message message = tL_messages_peerDialogs.messages.get(i3);
                        if (n == fc7.E0(message) && dialog.top_message == message.id) {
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
                            p3(tL_inputPeerUser, 0L);
                            return;
                        }
                    }
                    return;
                }
                tL_messages_peerDialogs.dialogs.remove(tL_dialogFolder);
            }
        }
    }

    public final boolean u2(TLRPC.Dialog dialog) {
        TLRPC.Chat chat;
        if (dialog != null) {
            if (!dialog.unread_mark) {
                boolean z = dialog instanceof TLRPC.TL_dialogCommunity;
                long j = dialog.id;
                if (z) {
                    nh6 Q0 = Q0(-j);
                    if (Q0.a > 0 || Q0.b > 0) {
                    }
                } else {
                    if (j < 0) {
                        chat = M0(Long.valueOf(-j));
                    } else {
                        chat = null;
                    }
                    if (chat != null && (chat.forum || (chat.monoforum && bf2.A(this.currentAccount, chat, 24)))) {
                        long j2 = chat.id;
                        sbc sbcVar = this.j4;
                        if (sbcVar.m(j2) == null) {
                            if (dialog.unread_count > 0 || (dialog.unread_mentions_count > 0 && !chat.monoforum)) {
                            }
                        } else {
                            sbcVar.i(chat.id);
                            int[] iArr = sbc.w;
                            if (iArr[0] > 0 || (iArr[1] > 0 && !chat.monoforum)) {
                            }
                        }
                    } else if (dialog.unread_count > 0 || (dialog.unread_mentions_count > 0 && !bf2.p0(chat))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void u3(long j, TLRPC.InputPeer inputPeer, long j2) {
        pk7 pk7Var;
        long j3;
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        TLRPC.Dialog dialog = (TLRPC.Dialog) this.T.f(j);
        NativeByteBuffer nativeByteBuffer2 = null;
        if (dialog != null) {
            dialog.unread_mark = true;
            if (dialog.unread_count == 0) {
                pk7Var = this;
                j3 = j;
                pk7Var.r2(j3, 0L, null);
            } else {
                pk7Var = this;
                j3 = j;
            }
            pk7Var.getNotificationCenter().k(2, 256);
            pk7Var.getMessagesStorage().K1(j3, true);
            if (pk7Var.l0()) {
                pk7Var.k5(null);
                pk7Var.getNotificationCenter().k(xw7.r, new Object[0]);
            }
        } else {
            pk7Var = this;
            j3 = j;
        }
        if (!qi3.B(j3)) {
            TLMethod_messages_markDialogUnread tLMethod_messages_markDialogUnread = new TLMethod_messages_markDialogUnread();
            tLMethod_messages_markDialogUnread.unread = true;
            if (inputPeer == null) {
                inputPeer = pk7Var.l1(j3);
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
                        zf4.g(exc, true);
                        nativeByteBuffer = nativeByteBuffer2;
                        j2 = pk7Var.getMessagesStorage().A(nativeByteBuffer);
                        pk7Var.getConnectionsManager().sendRequest(tLMethod_messages_markDialogUnread, new ve7(pk7Var, j2, (byte) 8));
                    }
                    j2 = pk7Var.getMessagesStorage().A(nativeByteBuffer);
                }
                pk7Var.getConnectionsManager().sendRequest(tLMethod_messages_markDialogUnread, new ve7(pk7Var, j2, (byte) 8));
            }
        }
    }

    public final void u4(TLRPC.Dialog dialog) {
        ArrayList arrayList;
        ArrayList arrayList2;
        long j = dialog.id;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        kp6 kp6Var = this.x;
        if (i > 0) {
            TLRPC.User Z1 = Z1(Long.valueOf(j));
            if (Z1 != null) {
                long j2 = Z1.linked_community_id;
                if (j2 != 0 && (arrayList2 = (ArrayList) kp6Var.f(j2)) != null) {
                    arrayList2.remove(dialog);
                    return;
                }
                return;
            }
            return;
        }
        TLRPC.Chat M0 = M0(Long.valueOf(-j));
        if (M0 != null) {
            long j3 = M0.linked_community_id;
            if (j3 != 0 && (arrayList = (ArrayList) kp6Var.f(j3)) != null) {
                arrayList.remove(dialog);
            }
        }
    }

    public final void u5(long j, int i, boolean z, xq2 xq2Var) {
        TLMethod_messages_toggleNoForwards tLMethod_messages_toggleNoForwards = new TLMethod_messages_toggleNoForwards();
        tLMethod_messages_toggleNoForwards.peer = l1(j);
        tLMethod_messages_toggleNoForwards.enabled = z;
        if (i > 0) {
            tLMethod_messages_toggleNoForwards.request_msg_id = i;
            tLMethod_messages_toggleNoForwards.flags |= 1;
        }
        getConnectionsManager().sendRequestTyped(tLMethod_messages_toggleNoForwards, null, new xg2(this, xq2Var, (byte) 28), 64);
    }

    public final yja v(long j) {
        ArrayList<TL_communities.CommunityPeer> arrayList;
        TLRPC.ChatFull N0 = N0(j);
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        if (N0 != null && (arrayList = N0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                i2++;
                TL_communities.CommunityPeer communityPeer2 = communityPeer;
                long n = qi3.n(communityPeer2.peer);
                TLRPC.Chat M0 = M0(Long.valueOf(-n));
                TLRPC.User Z1 = Z1(Long.valueOf(n));
                if (M0 != null || Z1 != null) {
                    arrayList2.add(new uj7(M0, S0(n), Z1, communityPeer2));
                }
            }
        }
        yja yjaVar = new yja((byte) 9);
        ArrayList arrayList3 = (ArrayList) yjaVar.d;
        ArrayList arrayList4 = (ArrayList) yjaVar.e;
        ArrayList arrayList5 = (ArrayList) yjaVar.c;
        ArrayList arrayList6 = (ArrayList) yjaVar.b;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            uj7 uj7Var = (uj7) obj;
            int c = pr2.c(uj7Var.b, uj7Var.d, uj7Var.c, uj7Var.a);
            if (c == 1) {
                arrayList6.add(uj7Var);
            } else if (c == 2) {
                arrayList5.add(uj7Var);
            } else if (c == 4) {
                arrayList4.add(uj7Var);
            } else if (c == 3) {
                arrayList3.add(uj7Var);
            }
        }
        eh7 eh7Var = this.w4;
        Collections.sort(arrayList6, eh7Var);
        Collections.sort(arrayList5, eh7Var);
        Collections.sort(arrayList3, eh7Var);
        Collections.sort(arrayList4, eh7Var);
        return yjaVar;
    }

    public final boolean v0(vj7 vj7Var) {
        if (vj7Var != null) {
            if ((vj7Var.g & 64) == 0) {
                if (this.q4.contains(Integer.valueOf(vj7Var.a))) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final int v1() {
        qu2 qu2Var;
        boolean p = getUserConfig().p();
        gs gsVar = this.n4;
        if (p) {
            qu2Var = gsVar.w0;
        } else {
            qu2Var = gsVar.v0;
        }
        return qu2Var.f();
    }

    public final boolean v2(vj7 vj7Var) {
        if (vj7Var != null && (vj7Var.g & 64) == 0) {
            if (this.q4.contains(Integer.valueOf(vj7Var.a))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void v3(ArrayList arrayList, long j) {
        ArrayList arrayList2 = (ArrayList) this.U.f(j);
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                fc7 fc7Var = (fc7) arrayList2.get(i);
                if (fc7Var != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        } else if (fc7Var.i1() == ((Integer) arrayList.get(i2)).intValue()) {
                            fc7Var.Z = true;
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
    }

    public final void v4(vj7 vj7Var) {
        this.I0.remove(vj7Var);
        this.L0.remove(vj7Var.a);
        Integer valueOf = Integer.valueOf(vj7Var.a);
        HashSet hashSet = this.q4;
        if (hashSet.remove(valueOf)) {
            N4();
        }
        if (hashSet.contains(0)) {
            k5(null);
        }
        getNotificationCenter().k(xw7.P2, new Object[0]);
    }

    public final void v5(long j, boolean z) {
        TLMethod_communities_toggleCommunityCollapsedInDialogs tLMethod_communities_toggleCommunityCollapsedInDialogs = new TLMethod_communities_toggleCommunityCollapsedInDialogs();
        tLMethod_communities_toggleCommunityCollapsedInDialogs.community = h1(j);
        tLMethod_communities_toggleCommunityCollapsedInDialogs.collapsed = z;
        TLRPC.Chat M0 = M0(Long.valueOf(j));
        if (M0 != null) {
            M0.collapsed_in_dialogs = z;
            d4(M0, true);
            k5(null);
            getNotificationCenter().k(xw7.b6, Long.valueOf(j), Boolean.valueOf(z));
            getNotificationCenter().k(xw7.r, new Object[0]);
        }
        getConnectionsManager().sendRequestTypedAndProcessUpdates(tLMethod_communities_toggleCommunityCollapsedInDialogs, new tc((byte) 0), new wq0((byte) 2));
    }

    public final boolean w() {
        if (getUserConfig().X && !H3()) {
            return true;
        }
        return false;
    }

    public final ArrayList w0(ArrayList arrayList) {
        if (!P3()) {
            return arrayList;
        }
        int i = 0;
        while (i < arrayList.size()) {
            TLRPC.TL_messages_stickerSet x0 = u1(this.currentAccount).x0((TLRPC.TL_messages_stickerSet) arrayList.get(i));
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

    public final TLRPC.Chat w1(long j) {
        TLRPC.Chat M0;
        TLRPC.Chat M02;
        TLRPC.Chat M03 = M0(Long.valueOf(j));
        if (M03 != null && (M02 = M0(Long.valueOf(M03.linked_monoforum_id))) != null) {
            return M02;
        }
        Long l = (Long) this.f.get(Long.valueOf(j));
        if (l != null && (M0 = M0(l)) != null) {
            return M0;
        }
        return null;
    }

    public final boolean w2(long j) {
        if (j < 0) {
            TLRPC.Chat M0 = M0(Long.valueOf(-j));
            if (M0 != null && M0.forum) {
                return true;
            }
            return false;
        }
        return moc.w(Z1(Long.valueOf(j)));
    }

    public final void w3(long j) {
        SharedPreferences.Editor edit = this.Z3.edit();
        edit.putBoolean("dialog_bar_replied" + j, true).apply();
        bm.g3(new mf7(this, j, (byte) 8));
    }

    public final void w4(int i) {
        long j = i | 2305843009213693952L;
        kp6 kp6Var = this.T;
        TLRPC.Dialog dialog = (TLRPC.Dialog) kp6Var.f(j);
        if (dialog == null) {
            return;
        }
        kp6Var.l(j);
        this.y.remove(dialog);
        k5(null);
        getNotificationCenter().k(xw7.r, new Object[0]);
        getNotificationCenter().k(xw7.f0, Integer.valueOf(i));
    }

    public final void w5(Runnable runnable, long j) {
        TLRPC.Chat M0;
        TLMethod_contacts_unblock tLMethod_contacts_unblock = new TLMethod_contacts_unblock();
        TLRPC.User user = null;
        if (j > 0) {
            TLRPC.User Z1 = Z1(Long.valueOf(j));
            if (Z1 != null) {
                user = Z1;
                M0 = null;
            } else {
                return;
            }
        } else {
            M0 = M0(Long.valueOf(-j));
            if (M0 == null) {
                return;
            }
        }
        this.A0--;
        this.z0.delete(j);
        if (user != null) {
            tLMethod_contacts_unblock.id = p1(user);
        } else {
            tLMethod_contacts_unblock.id = n1(M0);
        }
        getNotificationCenter().k(xw7.i0, new Object[0]);
        getConnectionsManager().sendRequest(tLMethod_contacts_unblock, new ef5(runnable, (byte) 9));
    }

    public final boolean x(TLRPC.Dialog dialog) {
        if (dialog != null) {
            if (!qi3.B(dialog.id)) {
                boolean x = qi3.x(dialog);
                long j = dialog.id;
                if (x) {
                    TLRPC.Chat M0 = M0(Long.valueOf(-j));
                    if (!bf2.X(this.currentAccount, M0)) {
                        if (M0 != null && M0.megagroup) {
                            if (M0.gigagroup && !bf2.N(M0)) {
                                return false;
                            }
                            return true;
                        } else if (!bf2.N(M0) || !bf2.w(5, M0)) {
                            return false;
                        } else {
                            return true;
                        }
                    }
                    return false;
                } else if (j > 0) {
                    if (bf2.v0(this.currentAccount, Z1(Long.valueOf(j)))) {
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
        if (P3() && tL_messages_stickerSet != null) {
            int i = 0;
            for (int i2 = 0; i2 < tL_messages_stickerSet.documents.size(); i2++) {
                try {
                    if (fc7.g4(tL_messages_stickerSet.documents.get(i2))) {
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_messages_stickerSet.getObjectSize());
                        tL_messages_stickerSet.serializeToStream(nativeByteBuffer);
                        nativeByteBuffer.position(0);
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = new TLRPC.TL_messages_stickerSet();
                        nativeByteBuffer.readInt32(true);
                        tL_messages_stickerSet2.readParams(nativeByteBuffer, true);
                        nativeByteBuffer.reuse();
                        while (i < tL_messages_stickerSet2.documents.size()) {
                            try {
                                if (fc7.g4(tL_messages_stickerSet2.documents.get(i))) {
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

    public final void x1(final long j, final long j2, final int i, final boolean z, final dw2 dw2Var) {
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
                throw new UnsupportedOperationException("Method not decompiled: defpackage.mh7.run():void");
            }
        });
    }

    public final boolean x2(fc7 fc7Var) {
        if (fc7Var != null && w2(fc7.E0(fc7Var.k))) {
            return true;
        }
        return false;
    }

    public final void x3(long j, int i, long j2) {
        en7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new vl7(messagesStorage, i, -j, j2, (byte) 0));
        if (j != 0) {
            TLMethod_channels_readMessageContents tLMethod_channels_readMessageContents = new TLMethod_channels_readMessageContents();
            tLMethod_channels_readMessageContents.channel = h1(j);
            tLMethod_channels_readMessageContents.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(tLMethod_channels_readMessageContents, new eh2((byte) 0));
            return;
        }
        TLMethod_messages_readMessageContents tLMethod_messages_readMessageContents = new TLMethod_messages_readMessageContents();
        tLMethod_messages_readMessageContents.id.add(Integer.valueOf(i));
        getConnectionsManager().sendRequest(tLMethod_messages_readMessageContents, new ye7(this, (byte) 14));
    }

    public final void x4() {
        TLRPC.Dialog dialog = this.s2;
        if (dialog == null) {
            return;
        }
        long j = dialog.id;
        if (j < 0) {
            TLRPC.Chat M0 = M0(Long.valueOf(-j));
            if (bf2.r0(M0) || M0.restricted) {
                t4(this.s2);
            }
        } else {
            t4(dialog);
        }
        this.s2 = null;
        k5(null);
        getNotificationCenter().k(xw7.r, new Object[0]);
    }

    public final void x5(long j, TLRPC.EmojiStatus emojiStatus, TL_stars.TL_starGiftUnique tL_starGiftUnique, b08 b08Var) {
        boolean z;
        TLRPC.EmojiStatus emojiStatus2;
        TLMethod_channels_updateEmojiStatus tLMethod_channels_updateEmojiStatus;
        if (j != 0 && j != getUserConfig().e()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            this.z4++;
            this.A4++;
        }
        if ((emojiStatus instanceof TLRPC.TL_inputEmojiStatusCollectible) && vu8.B(tL_starGiftUnique)) {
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
                getNotificationCenter().k(xw7.u5, f);
                tLMethod_channels_updateEmojiStatus = tLMethod_account_updateEmojiStatus;
            }
        } else {
            TLMethod_channels_updateEmojiStatus tLMethod_channels_updateEmojiStatus2 = new TLMethod_channels_updateEmojiStatus();
            long j2 = -j;
            tLMethod_channels_updateEmojiStatus2.channel = h1(j2);
            tLMethod_channels_updateEmojiStatus2.emoji_status = emojiStatus;
            TLRPC.Chat M0 = M0(Long.valueOf(j2));
            tLMethod_channels_updateEmojiStatus = tLMethod_channels_updateEmojiStatus2;
            if (M0 != null) {
                M0.flags |= 512;
                M0.emoji_status = emojiStatus2;
                d4(M0, true);
                tLMethod_channels_updateEmojiStatus = tLMethod_channels_updateEmojiStatus2;
            }
        }
        getMessagesController().A5(j, emojiStatus2);
        getNotificationCenter().k(2, 524288);
        getConnectionsManager().sendRequest(tLMethod_channels_updateEmojiStatus, new fk1(this, z, b08Var, (byte) 9));
    }

    public final void y(long j, int i, long j2) {
        kp6 kp6Var;
        kp6 kp6Var2;
        if (i >= 0) {
            kp6[] kp6VarArr = this.b0;
            if (i < kp6VarArr.length && (kp6Var = kp6VarArr[i]) != null && (kp6Var2 = (kp6) kp6Var.f(j)) != null) {
                kp6Var2.l(j2);
                if (kp6Var2.m() == 0) {
                    kp6Var.l(j);
                }
            }
        }
    }

    public final boolean y2() {
        gs gsVar = this.n4;
        if (gsVar.m3.f() != 0 && gsVar.n3.f() != 0) {
            return true;
        }
        return false;
    }

    public final void y3(long j, long j2) {
        if (!qi3.B(j) && j != getUserConfig().e()) {
            en7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new vl7(messagesStorage, j2, j, 0, (byte) 1));
            TLMethod_messages_readMentions tLMethod_messages_readMentions = new TLMethod_messages_readMentions();
            tLMethod_messages_readMentions.peer = l1(j);
            if (j2 != 0) {
                tLMethod_messages_readMentions.top_msg_id = (int) j2;
                tLMethod_messages_readMentions.flags |= 1;
            }
            getConnectionsManager().sendRequest(tLMethod_messages_readMentions, null);
        }
    }

    public final void y4(long j, String str) {
        if (!TextUtils.isEmpty(str)) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i == 0) {
                TLRPC.TL_pendingSuggestion tL_pendingSuggestion = this.z3;
                int i2 = xw7.u1;
                if (tL_pendingSuggestion != null && TextUtils.equals(str, tL_pendingSuggestion.suggestion)) {
                    this.z3 = null;
                    getNotificationCenter().k(i2, new Object[0]);
                } else if (!this.x3.remove(str) && this.y3.contains(str)) {
                    return;
                } else {
                    this.y3.add(str);
                    SharedPreferences.Editor edit = this.a4.edit();
                    edit.putStringSet("pendingSuggestions", this.x3);
                    edit.putStringSet("dismissedSuggestions", this.y3);
                    edit.commit();
                    getNotificationCenter().k(i2, new Object[0]);
                }
            }
            TLMethod_help_dismissSuggestion tLMethod_help_dismissSuggestion = new TLMethod_help_dismissSuggestion();
            tLMethod_help_dismissSuggestion.suggestion = str;
            if (i == 0) {
                tLMethod_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                tLMethod_help_dismissSuggestion.peer = l1(j);
            }
            getConnectionsManager().sendRequest(tLMethod_help_dismissSuggestion, new eh2((byte) 0));
        }
    }

    public final void y5(TLRPC.EmojiStatus emojiStatus, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        x5(0L, emojiStatus, tL_starGiftUnique, null);
    }

    public final void z(long j, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, ya5 ya5Var) {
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
        if (bf2.S(this.currentAccount, j)) {
            TLMethod_channels_editPhoto tLMethod_channels_editPhoto = new TLMethod_channels_editPhoto();
            tLMethod_channels_editPhoto.channel = h1(j);
            tLMethod_channels_editPhoto.photo = inputChatPhoto;
            tLMethod_messages_editChatPhoto = tLMethod_channels_editPhoto;
        } else {
            TLMethod_messages_editChatPhoto tLMethod_messages_editChatPhoto2 = new TLMethod_messages_editChatPhoto();
            tLMethod_messages_editChatPhoto2.chat_id = j;
            tLMethod_messages_editChatPhoto2.photo = inputChatPhoto;
            tLMethod_messages_editChatPhoto = tLMethod_messages_editChatPhoto2;
        }
        getConnectionsManager().sendRequest(tLMethod_messages_editChatPhoto, new nh7(this, tL_inputChatPhoto, fileLocation, fileLocation2, str, j, ya5Var), 64);
    }

    public final Long z1() {
        if (this.R3 == null && !this.h5) {
            this.h5 = true;
            getConnectionsManager().sendRequest(new TLMethod_messages_getPaidReactionPrivacy(), null);
        }
        return this.R3;
    }

    public final boolean z2(long j) {
        ArrayList arrayList = this.K0;
        if (!arrayList.isEmpty() && arrayList.contains(Long.valueOf(j))) {
            return true;
        }
        return false;
    }

    public final void z3(long j, int i, long j2) {
        TLRPC.EncryptedChat a1;
        if (j2 != 0 && j != 0) {
            if ((i > 0 || i == Integer.MIN_VALUE) && qi3.B(j) && (a1 = a1(Integer.valueOf((int) (j & 4294967295L)))) != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(j2));
                getSecretChatHelper().u(a1, arrayList, null);
                if (i > 0) {
                    int currentTime = getConnectionsManager().getCurrentTime();
                    en7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new cl7(messagesStorage, a1.id, arrayList, 0, currentTime, currentTime));
                }
            }
        }
    }

    public final void z4(vf9 vf9Var, String str) {
        int i;
        vf9 vf9Var2;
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
        kp6 kp6Var = this.U4;
        if (kp6Var != null) {
            long j3 = 0;
            TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) kp6Var.f(0L);
            if (tL_messages_savedReactionsTags == null) {
                kp6 kp6Var2 = this.U4;
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                kp6Var2.k(0L, tL_messages_savedReactionsTags2);
                tL_messages_savedReactionsTags = tL_messages_savedReactionsTags2;
            }
            int i7 = 0;
            int i8 = 0;
            while (true) {
                i = 1;
                if (i8 < tL_messages_savedReactionsTags.tags.size()) {
                    TLRPC.TL_savedReactionTag tL_savedReactionTag = tL_messages_savedReactionsTags.tags.get(i8);
                    vf9Var2 = vf9Var;
                    if (vf9Var2.f(tL_savedReactionTag.reaction)) {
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
                    vf9Var2 = vf9Var;
                    z = false;
                    z2 = false;
                    break;
                }
            }
            if (!z2) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag2 = new TLRPC.TL_savedReactionTag();
                tL_savedReactionTag2.reaction = vf9Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    tL_savedReactionTag2.title = str;
                }
                tL_savedReactionTag2.count = 1;
                tL_messages_savedReactionsTags.tags.add(tL_savedReactionTag2);
                z = true;
            }
            if (z) {
                TLMethod_messages_updateSavedReactionTag tLMethod_messages_updateSavedReactionTag = new TLMethod_messages_updateSavedReactionTag();
                tLMethod_messages_updateSavedReactionTag.reaction = vf9Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    tLMethod_messages_updateSavedReactionTag.title = str;
                }
                getConnectionsManager().sendRequest(tLMethod_messages_updateSavedReactionTag, null);
                Collections.sort(tL_messages_savedReactionsTags.tags, new ig6(this, (byte) 20));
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
                                j2 = uz6.s(j5, j6);
                            } else {
                                throw new NumberFormatException("empty string");
                            }
                        } else {
                            long j7 = j4;
                            i2 = i;
                            if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                                j2 = uz6.s(j7, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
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
                                j2 = uz6.s(j2, j8);
                            } else {
                                throw new NumberFormatException("empty string");
                            }
                        }
                        j4 = uz6.s(j2, tL_savedReactionTag3.count);
                    }
                    i9++;
                    j3 = j;
                    i7 = 0;
                    i = 1;
                }
                tL_messages_savedReactionsTags.hash = j4;
                K4(j3, tL_messages_savedReactionsTags);
                getNotificationCenter().k(xw7.n3, Long.valueOf(j3));
            }
        }
    }

    public final void z5() {
        int intValue;
        long longValue;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        ConcurrentHashMap concurrentHashMap = this.i4;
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
            if (j + longValue2 != this.g4 + this.f4) {
                bm.r(this.h4);
                this.g4 = j;
                this.f4 = longValue2;
                cg7 cg7Var = new cg7(this, (byte) 10);
                this.h4 = cg7Var;
                bm.h3(cg7Var, longValue2 * 1000);
                return;
            }
            return;
        }
        cg7 cg7Var2 = this.h4;
        if (cg7Var2 != null) {
            this.g4 = -1L;
            this.f4 = -1L;
            bm.r(cg7Var2);
        }
    }
}
