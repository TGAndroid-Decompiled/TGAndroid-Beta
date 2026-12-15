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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class mj7 extends zg0 implements ov7 {
    public static volatile long u5 = 0;
    public static volatile long v5 = 0;
    public static final int w5 = 1050111;
    public static final int x5 = 31;
    public static volatile mj7[] y5 = new mj7[4];
    public static final Object[] z5 = new Object[4];
    public int A0;
    public final HashMap A1;
    public int A2;
    public ArrayList A3;
    public int A4;
    public boolean B0;
    public final uo6 B1;
    public int B2;
    public HashSet B3;
    public final ye7 B4;
    public final uo6 C0;
    public final HashMap C1;
    public final ln6 C2;
    public String C3;
    public final ye7 C4;
    public final uo6 D0;
    public final uo6 D1;
    public final ye7 D2;
    public HashMap D3;
    public final uo6 D4;
    public final ArrayList E;
    public int E0;
    public final uo6 E1;
    public long E2;
    public HashMap E3;
    public final uo6 E4;
    public final ArrayList F;
    public long F0;
    public final uo6 F1;
    public int F2;
    public boolean F3;
    public long F4;
    public final ArrayList G;
    public final SparseIntArray G0;
    public final uo6 G1;
    public byte G2;
    public boolean G3;
    public final Set G4;
    public final ArrayList H;
    public final SparseIntArray H0;
    public final uo6 H1;
    public boolean H2;
    public cj7 H3;
    public final boolean H4;
    public final ArrayList I;
    public ArrayList I0;
    public final uo6 I1;
    public String I2;
    public cj7 I3;
    public final byte I4;
    public final ArrayList J;
    public ArrayList J0;
    public final uo6 J1;
    public final uo6 J2;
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
    public final uo6 L1;
    public String L2;
    public int L3;
    public final LongSparseIntArray L4;
    public final ArrayList M;
    public boolean M0;
    public final ArrayList M1;
    public zxb M2;
    public Set M3;
    public final LongSparseIntArray M4;
    public final ri7[] N;
    public boolean N0;
    public final HashMap N1;
    public slc N2;
    public Set N3;
    public final LongSparseIntArray N4;
    public int O;
    public final ArrayList O0;
    public boolean O1;
    public final hi7 O2;
    public long O3;
    public final uo6 O4;
    public boolean P;
    public final uo6 P0;
    public int P1;
    public String P2;
    public Set P3;
    public final HashSet P4;
    public final SparseArray Q;
    public final LongSparseLongArray Q0;
    public uo6 Q1;
    public int Q2;
    public long Q3;
    public boolean Q4;
    public final ConcurrentHashMap R;
    public final LongSparseIntArray R0;
    public uo6 R1;
    public final byte R2;
    public Long R3;
    public TLRPC.TL_exportedContactToken R4;
    public final ConcurrentHashMap S;
    public final uo6 S0;
    public yg7 S1;
    public int S2;
    public boolean S3;
    public HashMap S4;
    public final uo6 T;
    public final uo6 T0;
    public boolean T1;
    public int T2;
    public boolean T3;
    public HashSet T4;
    public final uo6 U;
    public final uo6 U0;
    public final SparseIntArray U1;
    public int U2;
    public String U3;
    public uo6 U4;
    public final uo6 V;
    public final uo6 V0;
    public final SparseBooleanArray V1;
    public int V2;
    public HashSet V3;
    public boolean V4;
    public final LongSparseIntArray W;
    public final uo6 W0;
    public final SparseBooleanArray W1;
    public int W2;
    public int[] W3;
    public boolean W4;
    public final SparseArray X;
    public final ArrayList X0;
    public final SparseBooleanArray X1;
    public boolean X2;
    public long[] X3;
    public final uo6 X4;
    public final ConcurrentHashMap Y;
    public final ArrayList Y0;
    public boolean Y1;
    public int Y2;
    public int[][] Y3;
    public final HashSet Y4;
    public uo6 Z;
    public final ArrayList Z0;
    public boolean Z1;
    public final int Z2;
    public final SharedPreferences Z3;
    public final ye7 Z4;
    public int a;
    public uo6 a0;
    public long a1;
    public boolean a2;
    public final int a3;
    public final SharedPreferences a4;
    public boolean a5;
    public final ConcurrentHashMap b;
    public final uo6[] b0;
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
    public final ji7 c5;
    public final ConcurrentHashMap d;
    public final LongSparseIntArray d0;
    public final uo6 d1;
    public boolean d2;
    public int d3;
    public int d4;
    public boolean d5;
    public final ConcurrentHashMap e;
    public int e0;
    public final uo6 e1;
    public boolean e2;
    public int e3;
    public ww2 e4;
    public ArrayList e5;
    public final ConcurrentHashMap f;
    public final SparseArray f0;
    public final uo6 f1;
    public long f2;
    public final int f3;
    public long f4;
    public long f5;
    public cgb g0;
    public final uo6 g1;
    public boolean g2;
    public final int g3;
    public long g4;
    public TL_account.contentSettings g5;
    public final HashMap h;
    public l2a h0;
    public VoIPDebugToSend h1;
    public TLRPC.TL_messages_peerDialogs h2;
    public int h3;
    public ye7 h4;
    public boolean h5;
    public bjc i0;
    public final uo6 i1;
    public TLRPC.messages_Dialogs i2;
    public int i3;
    public final ConcurrentHashMap i4;
    public final HashSet i5;
    public boolean j0;
    public final HashSet j1;
    public final SparseIntArray j2;
    public int j3;
    public final b9c j4;
    public final HashSet j5;
    public ji1 k0;
    public final LongSparseLongArray k1;
    public ArrayList k2;
    public String k3;
    public final i71 k4;
    public final ye7 k5;
    public boolean l0;
    public final ConcurrentHashMap l1;
    public TLRPC.WebPage l2;
    public int l3;
    public final jfc l4;
    public final LongSparseArray l5;
    public final uo6 m0;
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
    public fj7 n5;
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
    public final uo6 r;
    public final ArrayList r0;
    public final LongSparseLongArray r1;
    public int r2;
    public String r3;
    public final HashMap r4;
    public final ye7 r5;
    public final ArrayList s;
    public final LongSparseIntArray s0;
    public final uo6 s1;
    public TLRPC.Dialog s2;
    public String s3;
    public final ArrayList s4;
    public TL_account.TL_webBrowserSettings s5;
    public final uo6 t0;
    public final LongSparseIntArray t1;
    public boolean t2;
    public String t3;
    public ri7 t4;
    public final li7 t5;
    public final LongSparseIntArray u0;
    public final SparseIntArray u1;
    public long u2;
    public int u3;
    public final xf7 u4;
    public final uo6 v0;
    public final uo6 v1;
    public int v2;
    public String v3;
    public final xf7 v4;
    public final SparseArray w;
    public final uo6 w0;
    public final uo6 w1;
    public String w2;
    public String w3;
    public final xf7 w4;
    public final uo6 x;
    public final uo6 x0;
    public final uo6 x1;
    public String x2;
    public Set x3;
    public final uf6 x4;
    public final ArrayList y;
    public boolean y0;
    public final HashMap y1;
    public String y2;
    public Set y3;
    public u71 y4;
    public final LongSparseIntArray z0;
    public final uo6 z1;
    public boolean z2;
    public TLRPC.TL_pendingSuggestion z3;
    public int z4;

    static {
        for (int i = 0; i < 4; i++) {
            z5[i] = new Object();
        }
    }

    public mj7(int i) {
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
        this.r = new uo6();
        this.s = new ArrayList();
        this.w = new SparseArray();
        this.x = new uo6();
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
        this.N = new ri7[2];
        this.O = Integer.MAX_VALUE;
        this.Q = new SparseArray();
        this.R = new ConcurrentHashMap(100, 1.0f, 2);
        this.S = new ConcurrentHashMap(100, 1.0f, 2);
        this.T = new uo6();
        this.U = new uo6();
        this.V = new uo6();
        this.W = new LongSparseIntArray();
        this.X = new SparseArray();
        this.Y = new ConcurrentHashMap(20, 1.0f, 2);
        this.Z = new uo6();
        this.a0 = new uo6();
        this.b0 = new uo6[12];
        this.c0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.d0 = new LongSparseIntArray();
        this.f0 = new SparseArray();
        this.m0 = new uo6();
        this.n0 = new ArrayList();
        this.o0 = new ArrayList();
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new ArrayList();
        this.s0 = new LongSparseIntArray();
        this.t0 = new uo6();
        this.u0 = new LongSparseIntArray();
        this.v0 = new uo6();
        this.w0 = new uo6();
        this.x0 = new uo6();
        this.y0 = false;
        this.z0 = new LongSparseIntArray();
        this.A0 = -1;
        this.C0 = new uo6();
        this.D0 = new uo6();
        this.G0 = new SparseIntArray();
        this.H0 = new SparseIntArray();
        this.I0 = new ArrayList();
        this.J0 = null;
        this.K0 = new ArrayList();
        this.L0 = new SparseArray();
        this.O0 = new ArrayList();
        this.P0 = new uo6();
        this.Q0 = new LongSparseLongArray();
        this.R0 = new LongSparseIntArray();
        this.S0 = new uo6();
        this.T0 = new uo6();
        this.U0 = new uo6();
        this.V0 = new uo6();
        this.W0 = new uo6();
        this.X0 = new ArrayList();
        this.Y0 = new ArrayList();
        this.Z0 = new ArrayList();
        this.d1 = new uo6();
        this.e1 = new uo6();
        this.f1 = new uo6();
        this.g1 = new uo6();
        this.i1 = new uo6();
        this.j1 = new HashSet();
        this.k1 = new LongSparseLongArray();
        this.l1 = new ConcurrentHashMap();
        this.m1 = ConnectionsManager.generateClassGuid();
        this.n1 = new HashSet();
        this.o1 = new HashSet();
        this.p1 = new HashSet();
        this.q1 = new HashSet();
        this.r1 = new LongSparseLongArray();
        this.s1 = new uo6();
        this.t1 = new LongSparseIntArray();
        this.u1 = new SparseIntArray();
        this.v1 = new uo6();
        this.w1 = new uo6();
        this.x1 = new uo6();
        this.y1 = new HashMap();
        this.z1 = new uo6();
        this.A1 = new HashMap();
        this.B1 = new uo6();
        this.C1 = new HashMap();
        this.D1 = new uo6();
        this.E1 = new uo6();
        this.F1 = new uo6();
        this.G1 = new uo6();
        this.H1 = new uo6();
        this.I1 = new uo6();
        this.J1 = new uo6();
        this.K1 = new ArrayList();
        this.L1 = new uo6();
        this.M1 = new ArrayList();
        this.N1 = new HashMap();
        this.U1 = new SparseIntArray();
        this.V1 = new SparseBooleanArray();
        this.W1 = new SparseBooleanArray();
        this.X1 = new SparseBooleanArray();
        this.b2 = true;
        this.j2 = new SparseIntArray();
        this.k2 = new ArrayList();
        this.C2 = new ln6((byte) 4);
        this.D2 = new ye7(this, (byte) 12);
        this.J2 = new uo6();
        this.K2 = new HashMap();
        this.O2 = new hi7(this);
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
        this.u4 = new xf7(this, (byte) 0);
        this.v4 = new xf7(this, (byte) 1);
        this.w4 = new xf7(this, (byte) 2);
        this.x4 = new uf6(this, (byte) 19);
        this.B4 = new ye7(this, (byte) 18);
        this.C4 = new ye7(this, (byte) 22);
        this.D4 = new uo6();
        this.E4 = new uo6();
        this.G4 = DesugarCollections.synchronizedSet(new HashSet());
        this.H4 = true;
        this.I4 = (byte) 2;
        this.J4 = (byte) 3;
        this.K4 = new ArrayList();
        this.L4 = new LongSparseIntArray();
        this.M4 = new LongSparseIntArray();
        this.N4 = new LongSparseIntArray();
        this.O4 = new uo6();
        this.P4 = new HashSet();
        this.X4 = new uo6();
        this.Y4 = new HashSet();
        this.Z4 = new ye7(this, (byte) 25);
        this.c5 = new ji7(this);
        this.i5 = new HashSet();
        this.j5 = new HashSet();
        this.k5 = new ye7(this, (byte) 26);
        this.l5 = new LongSparseArray();
        this.m5 = new HashMap();
        this.r5 = new ye7(this, (byte) 6);
        this.t5 = new li7(this);
        st5.z();
        getMessagesStorage();
        getLocationController();
        bm.f3(new ye7(this, (byte) 7));
        h();
        if (this.currentAccount == 0) {
            this.Z3 = a.b.getSharedPreferences("Notifications", 0);
            o = a.b.getSharedPreferences("mainconfig", 0);
            this.a4 = o;
            this.b4 = a.b.getSharedPreferences("emoji", 0);
        } else {
            this.Z3 = ds1.o(new StringBuilder("Notifications"), this.currentAccount, a.b, 0);
            o = ds1.o(new StringBuilder("mainconfig"), this.currentAccount, a.b, 0);
            this.a4 = o;
            this.b4 = ds1.o(new StringBuilder("emoji"), this.currentAccount, a.b, 0);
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
        this.V3 = (HashSet) Collection.EL.stream(this.a4.getStringSet("whitelistedBots", new HashSet())).map(new h10((byte) 11)).collect(Collectors.toCollection(new hn1((byte) 1)));
        String string2 = this.a4.getString("starsGroupcallMessageLimits", null);
        if (string2 != null && string2.length() != 0) {
            try {
                a = DesugarArrays.stream(string2.split(",")).mapToInt(new hn((byte) 8)).toArray();
            } catch (Exception e) {
                cg4.g(e, true);
                a = om5.a();
            }
        } else {
            a = om5.a();
        }
        this.W3 = a;
        this.U3 = this.a4.getString("storiesPosting", "enabled");
        this.H3 = cj7.b(0, this.a4.getString("peerColors", ""));
        this.I3 = cj7.b(1, this.a4.getString("profilePeerColors", ""));
        SharedPreferences sharedPreferences = this.a4;
        boolean z2 = o21.a;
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
        this.Y3 = (int[][]) DesugarArrays.stream(this.a4.getString("stargiftsCraftAttributesPermilles", "90,,80,200,,70,190,460,,60,180,450,1000").split(",,")).map(new h10((byte) 12)).toArray(new te7((byte) 0));
        gs gsVar = this.n4;
        SharedPreferences sharedPreferences2 = this.a4;
        gsVar.getClass();
        String[] strArr = gs.P3;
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
        for (ou2 ou2Var : gsVar.a.a.values()) {
            ou2Var.d(sharedPreferences2);
        }
        this.n4.K0.a(new ye7(this, (byte) 0));
        this.n4.C1.a(new ye7(this, (byte) 1));
        ye7 ye7Var = new ye7(this, (byte) 11);
        this.n4.H3.a(ye7Var);
        this.n4.I3.a(ye7Var);
        this.n4.J3.a(new ln6((byte) 5));
        this.n4.B0.a(new ye7(this, (byte) 17));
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
        bm.f3(new ye7(this, (byte) 8));
        o21.h = this.a4.getString("googleAuthClientId", o21.h);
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
            this.D3.put("🎯", new vi7(62, 6));
        } else {
            try {
                byte[] decode = Base64.decode(string5, 0);
                if (decode != null) {
                    SerializedData serializedData = new SerializedData(decode);
                    int readInt32 = serializedData.readInt32(true);
                    for (int i7 = 0; i7 < readInt32; i7++) {
                        this.D3.put(serializedData.readString(true), new vi7(serializedData.readInt32(true), serializedData.readInt32(true)));
                    }
                    serializedData.cleanup();
                }
            } catch (Exception e2) {
                cg4.g(e2, true);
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
                cg4.g(e3, true);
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
                cg4.g(e4, true);
            }
        }
        bm.g3(new ye7(this, (byte) 18), 2000L);
        bm.g3(new ye7(this, (byte) 6), 2000L);
        bm.g3(new ye7(this, (byte) 19), 400L);
        ?? zg0Var = new zg0(i);
        zg0Var.a = new uo6();
        zg0Var.b = new uo6();
        zg0Var.c = new LongSparseIntArray();
        zg0Var.d = new LongSparseIntArray();
        zg0Var.e = new uo6();
        zg0Var.f = new uo6();
        zg0Var.h = new LongSparseLongArray();
        zg0Var.n = new LongSparseIntArray();
        new LongSparseIntArray();
        zg0Var.r = new LongSparseIntArray();
        zg0Var.s = new uo6();
        this.j4 = zg0Var;
        this.k4 = new i71(i);
        this.l4 = new jfc(this);
        Utilities.e.b(new ye7(this, (byte) 20));
    }

    public static int E3(ArrayList arrayList) {
        TLRPC.Message message;
        int i;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; arrayList != null && i3 < arrayList.size(); i3++) {
            bb7 bb7Var = (bb7) arrayList.get(i3);
            if (bb7Var != null && (message = bb7Var.k) != null && (i = message.date) > i2) {
                i2 = i;
            }
        }
        return i2;
    }

    public static boolean F2(TLRPC.User user) {
        if (user != null && user.premium && !K2(user)) {
            return true;
        }
        return false;
    }

    public static boolean K2(TLRPC.User user) {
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

    public static long P1(TLRPC.Reaction reaction) {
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

    public static boolean Q2(TLRPC.UserFull userFull) {
        if (userFull != null) {
            if (!userFull.noforwards_peer_enabled && !userFull.noforwards_my_enabled) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static long S1(TLRPC.Update update) {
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
        if (o21.a) {
            cg4.d("trying to get unknown update channel_id for " + update);
            return 0L;
        }
        return 0L;
    }

    public static int T1(TLRPC.Update update) {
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

    public static int U1(TLRPC.Update update) {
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

    public static int V1(TLRPC.Update update) {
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

    public static String V2(int[] iArr) {
        return (String) DesugarArrays.stream(iArr).mapToObj(new te7((byte) 1)).collect(Collectors.joining(","));
    }

    public static String Z1(TLRPC.User user) {
        String str = user.first_name;
        if (str != null && str.length() > 0) {
            return bm.D2(user.first_name);
        }
        String str2 = user.last_name;
        if (str2 != null && str2.length() > 0) {
            return bm.D2(user.last_name);
        }
        return "";
    }

    public static SharedPreferences d1() {
        return s1(0).b4;
    }

    public static TLRPC.TL_wallPaperSettings d2(zxb zxbVar) {
        TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
        tL_wallPaperSettings.blur = zxbVar.i;
        tL_wallPaperSettings.motion = zxbVar.j;
        int i = zxbVar.d;
        if (i != 0) {
            tL_wallPaperSettings.background_color = i & 16777215;
            int i2 = tL_wallPaperSettings.flags;
            tL_wallPaperSettings.intensity = (int) (zxbVar.k * 100.0f);
            tL_wallPaperSettings.flags = i2 | 9;
        } else {
            float f = zxbVar.k;
            if (f > 0.0f) {
                tL_wallPaperSettings.intensity = (int) (f * 100.0f);
                tL_wallPaperSettings.flags |= 8;
            }
        }
        int i3 = zxbVar.e;
        if (i3 != 0) {
            tL_wallPaperSettings.second_background_color = i3 & 16777215;
            tL_wallPaperSettings.rotation = bm.t1(zxbVar.h, true);
            tL_wallPaperSettings.flags |= 16;
        }
        int i4 = zxbVar.f;
        if (i4 != 0) {
            tL_wallPaperSettings.third_background_color = i4 & 16777215;
            tL_wallPaperSettings.flags |= 32;
        }
        int i5 = zxbVar.g;
        if (i5 != 0) {
            tL_wallPaperSettings.fourth_background_color = i5 & 16777215;
            tL_wallPaperSettings.flags |= 64;
        }
        return tL_wallPaperSettings;
    }

    public static SharedPreferences e1() {
        return s1(0).a4;
    }

    public static boolean e2(String str, ArrayList arrayList) {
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

    public static SharedPreferences f1() {
        return s1(0).Z3;
    }

    public static void g5(String str, e eVar) {
        if (eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getParentActivity());
            String M0 = ii6.M0(2131751413, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            HashMap hashMap = new HashMap();
            int i = eyb.F5;
            hashMap.put("info1", Integer.valueOf(eVar.getThemedColor(i)));
            hashMap.put("info2", Integer.valueOf(eVar.getThemedColor(i)));
            alertDialog$Builder.l(2131624111, 52, eVar.getThemedColor(i), hashMap);
            deVar.X = true;
            alertDialog$Builder.j(ii6.M0(2131752000, null), null);
            deVar.U = str;
            eVar.showDialog(deVar);
        }
    }

    public static TLRPC.InputChannel i1(TLRPC.Chat chat) {
        if (bf2.T(chat)) {
            if (chat.access_hash == 0 && chat.fromMessageDialogId != 0 && chat.fromMessageId != 0) {
                TLRPC.TL_inputChannelFromMessage tL_inputChannelFromMessage = new TLRPC.TL_inputChannelFromMessage();
                tL_inputChannelFromMessage.channel_id = chat.id;
                tL_inputChannelFromMessage.peer = s1(glc.t0).j1(chat.fromMessageDialogId);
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

    public static TLRPC.InputPeer k1(TLObject tLObject) {
        if (tLObject instanceof TLRPC.User) {
            return n1((TLRPC.User) tLObject);
        }
        if (tLObject instanceof TLRPC.Chat) {
            return l1((TLRPC.Chat) tLObject);
        }
        return null;
    }

    public static TLRPC.InputPeer l1(TLRPC.Chat chat) {
        if (bf2.T(chat)) {
            if (chat != null && chat.access_hash == 0 && chat.fromMessageDialogId != 0 && chat.fromMessageId != 0) {
                TLRPC.TL_inputPeerChannelFromMessage tL_inputPeerChannelFromMessage = new TLRPC.TL_inputPeerChannelFromMessage();
                tL_inputPeerChannelFromMessage.channel_id = chat.id;
                tL_inputPeerChannelFromMessage.peer = s1(glc.t0).j1(chat.fromMessageDialogId);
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

    public static TLRPC.InputPeer n1(TLRPC.User user) {
        if (user != null && user.access_hash == 0 && user.fromMessageDialogId != 0 && user.fromMessageId != 0) {
            TLRPC.TL_inputPeerUserFromMessage tL_inputPeerUserFromMessage = new TLRPC.TL_inputPeerUserFromMessage();
            tL_inputPeerUserFromMessage.user_id = user.id;
            tL_inputPeerUserFromMessage.peer = s1(glc.t0).j1(user.fromMessageDialogId);
            tL_inputPeerUserFromMessage.msg_id = user.fromMessageId;
            return tL_inputPeerUserFromMessage;
        }
        TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
        tL_inputPeerUser.user_id = user.id;
        tL_inputPeerUser.access_hash = user.access_hash;
        return tL_inputPeerUser;
    }

    public static TLRPC.InputMedia o5(TLRPC.MessageMedia messageMedia) {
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

    public static TLRPC.TL_emojiStatusCollectible p0(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = new TLRPC.TL_emojiStatusCollectible();
        tL_emojiStatusCollectible.collectible_id = tL_starGiftUnique.id;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) e7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) e7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) e7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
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

    public static TLRPC.InputWallPaper r1(zxb zxbVar) {
        if (zxbVar.l > 0) {
            TLRPC.TL_inputWallPaper tL_inputWallPaper = new TLRPC.TL_inputWallPaper();
            tL_inputWallPaper.id = zxbVar.l;
            tL_inputWallPaper.access_hash = zxbVar.m;
            return tL_inputWallPaper;
        }
        TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
        tL_inputWallPaperSlug.slug = zxbVar.c;
        return tL_inputWallPaperSlug;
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

    public static mj7 s1(int i) {
        mj7 mj7Var;
        mj7 mj7Var2 = y5[i];
        if (mj7Var2 == null) {
            synchronized (z5[i]) {
                mj7Var = y5[i];
                if (mj7Var == null) {
                    mj7[] mj7VarArr = y5;
                    mj7 mj7Var3 = new mj7(i);
                    mj7VarArr[i] = mj7Var3;
                    mj7Var = mj7Var3;
                }
            }
            return mj7Var;
        }
        return mj7Var2;
    }

    public static void t0(long j, TLObject tLObject, ArrayList arrayList) {
        int i = 0;
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            if (user.access_hash == 0 && user.fromMessageDialogId == 0 && arrayList != null) {
                while (i < arrayList.size()) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                    if (si3.n(message.from_id) == user.id) {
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
                    if (si3.n(message2.from_id) == (-chat.id)) {
                        chat.fromMessageDialogId = j;
                        chat.fromMessageId = message2.id;
                        return;
                    }
                    i++;
                }
            }
        }
    }

    public static SharedPreferences w1(int i) {
        return s1(i).Z3;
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

    public final void A(long j, String str, dq2 dq2Var) {
        TLRPC.TL_messages_editChatTitle tL_messages_editChatTitle;
        if (bf2.S(this.currentAccount, j)) {
            TLRPC.TL_channels_editTitle tL_channels_editTitle = new TLRPC.TL_channels_editTitle();
            tL_channels_editTitle.channel = h1(j);
            tL_channels_editTitle.title = str;
            tL_messages_editChatTitle = tL_channels_editTitle;
        } else {
            TLRPC.TL_messages_editChatTitle tL_messages_editChatTitle2 = new TLRPC.TL_messages_editChatTitle();
            tL_messages_editChatTitle2.chat_id = j;
            tL_messages_editChatTitle2.title = str;
            tL_messages_editChatTitle = tL_messages_editChatTitle2;
        }
        getConnectionsManager().sendRequest(tL_messages_editChatTitle, new oz3(this, dq2Var, (byte) 29), 64);
    }

    public final void A0() {
        am7 messagesStorage = getMessagesStorage();
        messagesStorage.I();
        int i = messagesStorage.w;
        am7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.I();
        int i2 = messagesStorage2.r;
        am7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.I();
        int i3 = messagesStorage3.n;
        am7 messagesStorage4 = getMessagesStorage();
        messagesStorage4.I();
        B4(true, i, i2, i3, messagesStorage4.s);
        qx7 notificationsController = getNotificationsController();
        notificationsController.getClass();
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        qx7.l0.b(new ex7(notificationsController, (byte) 7));
    }

    public final String A1(long j, boolean z) {
        String str;
        if (j >= 0) {
            TLRPC.User X1 = X1(Long.valueOf(j));
            if (z) {
                return bm.F2(bm.D2(tlc.k(X1, true)));
            }
            return bm.F2(bm.D2(tlc.r(X1)));
        }
        TLRPC.Chat M0 = M0(Long.valueOf(-j));
        if (M0 == null) {
            str = "";
        } else {
            str = M0.title;
        }
        return bm.F2(bm.D2(str));
    }

    public final boolean A2(TLRPC.Dialog dialog, long j) {
        long j2;
        HashMap hashMap = this.r4;
        if (!hashMap.isEmpty()) {
            if (!hashMap.containsKey(Long.valueOf(dialog.id)) && !hashMap.containsKey(Long.valueOf(j))) {
                if (dialog instanceof TLRPC.TL_dialogCommunity) {
                    for (Long l : hashMap.keySet()) {
                        if (l.longValue() > 0) {
                            TLRPC.User X1 = X1(l);
                            if (X1 != null) {
                                j2 = X1.linked_community_id;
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

    public final void A3(long j, long j2) {
        long j3;
        ArrayList l;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        b9c b9cVar = this.j4;
        if (i == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) this.T.f(j);
            if (dialog != null) {
                dialog.unread_poll_votes_count = 0;
            }
            if ((v2(j) || C2(j)) && (l = b9cVar.l((j3 = -j))) != null) {
                for (int i2 = 0; i2 < l.size(); i2++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) l.get(i2);
                    if (tL_forumTopic != null) {
                        tL_forumTopic.unread_poll_votes_count = 0;
                    }
                }
                b9cVar.y(j3, true);
            }
        } else {
            long j4 = -j;
            TLRPC.TL_forumTopic f = b9cVar.f(j4, j2);
            if (f != null && f.unread_poll_votes_count > 0) {
                f.unread_poll_votes_count = 0;
                b9cVar.y(j4, true);
            }
        }
        getMessagesStorage().n2(0, j, j2, false);
        TLRPC.TL_messages_readPollVotes tL_messages_readPollVotes = new TLRPC.TL_messages_readPollVotes();
        tL_messages_readPollVotes.peer = j1(j);
        if (i != 0 && !B2(j)) {
            tL_messages_readPollVotes.top_msg_id = (int) j2;
            tL_messages_readPollVotes.flags |= 1;
        }
        getConnectionsManager().sendRequest(tL_messages_readPollVotes, new eh2((byte) 0));
        sv7.f(this.currentAccount).k(2, 1048576);
    }

    public final void A4(long j, TLRPC.User user, TLRPC.Chat chat, TLRPC.EncryptedChat encryptedChat, boolean z) {
        if (user != null || chat != null || encryptedChat != null) {
            SharedPreferences.Editor edit = this.Z3.edit();
            edit.putInt("dialog_bar_vis3" + j, 3);
            edit.commit();
            if (si3.B(j)) {
                if (encryptedChat != null && encryptedChat.access_hash != 0) {
                    TLRPC.TL_messages_reportEncryptedSpam tL_messages_reportEncryptedSpam = new TLRPC.TL_messages_reportEncryptedSpam();
                    TLRPC.TL_inputEncryptedChat tL_inputEncryptedChat = new TLRPC.TL_inputEncryptedChat();
                    tL_messages_reportEncryptedSpam.peer = tL_inputEncryptedChat;
                    tL_inputEncryptedChat.chat_id = encryptedChat.id;
                    tL_inputEncryptedChat.access_hash = encryptedChat.access_hash;
                    getConnectionsManager().sendRequest(tL_messages_reportEncryptedSpam, new eh2((byte) 0), 2);
                }
            } else if (z) {
                TL_account.reportPeer reportpeer = new TL_account.reportPeer();
                if (chat != null) {
                    reportpeer.peer = j1(-chat.id);
                } else if (user != null) {
                    reportpeer.peer = j1(user.id);
                }
                reportpeer.message = "";
                reportpeer.reason = new TLRPC.TL_inputReportReasonGeoIrrelevant();
                getConnectionsManager().sendRequest(reportpeer, new eh2((byte) 0), 2);
            } else {
                TLRPC.TL_messages_reportSpam tL_messages_reportSpam = new TLRPC.TL_messages_reportSpam();
                if (chat != null) {
                    tL_messages_reportSpam.peer = j1(-chat.id);
                } else if (user != null) {
                    tL_messages_reportSpam.peer = j1(user.id);
                }
                getConnectionsManager().sendRequest(tL_messages_reportSpam, new eh2((byte) 0), 2);
            }
        }
    }

    public final boolean A5(int r30, long r31, java.util.ArrayList r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj7.A5(int, long, java.util.ArrayList):boolean");
    }

    public final void B() {
        if (!this.j0 && O1().h.isEmpty()) {
            u4(1);
        } else {
            boolean[] zArr = {false};
            q0(1, zArr);
            if (zArr[0]) {
                i5(null);
                getNotificationCenter().k(sv7.r, new Object[0]);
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
                arrayList.add(new bb7(this.currentAccount, tL_messageService, true, false));
                getMessagesStorage().n1(arrayList2, true, true, false, 0, false, 0, 0L);
                bm.f3(new fe7(this, j, arrayList, (byte) 3));
            }
        }
    }

    public final TLRPC.PeerSettings B1(long j) {
        TLRPC.PeerSettings peerSettings;
        TLRPC.UserFull Y1 = Y1(j);
        if (Y1 != null && (peerSettings = Y1.settings) != null) {
            return peerSettings;
        }
        return (TLRPC.PeerSettings) this.i1.f(j);
    }

    public final boolean B2(long j) {
        TLRPC.Chat M0 = M0(Long.valueOf(-j));
        if (M0 != null && M0.monoforum) {
            return true;
        }
        return false;
    }

    public final void B3(long j, long j2) {
        long j3;
        ArrayList l;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        b9c b9cVar = this.j4;
        if (i == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) this.T.f(j);
            if (dialog != null) {
                dialog.unread_reactions_count = 0;
            }
            if ((v2(j) || C2(j)) && (l = b9cVar.l((j3 = -j))) != null) {
                for (int i2 = 0; i2 < l.size(); i2++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) l.get(i2);
                    if (tL_forumTopic != null) {
                        tL_forumTopic.unread_reactions_count = 0;
                    }
                }
                b9cVar.y(j3, true);
            }
        } else {
            long j4 = -j;
            TLRPC.TL_forumTopic f = b9cVar.f(j4, j2);
            if (f != null && f.unread_reactions_count > 0) {
                f.unread_reactions_count = 0;
                b9cVar.y(j4, true);
            }
        }
        getMessagesStorage().o2(0, j, j2, false);
        TLRPC.TL_messages_readReactions tL_messages_readReactions = new TLRPC.TL_messages_readReactions();
        tL_messages_readReactions.peer = j1(j);
        if (i != 0) {
            if (B2(j)) {
                tL_messages_readReactions.saved_peer_id = j1(j2);
                tL_messages_readReactions.flags |= 2;
            } else {
                tL_messages_readReactions.top_msg_id = (int) j2;
                tL_messages_readReactions.flags |= 1;
            }
        }
        getConnectionsManager().sendRequest(tL_messages_readReactions, new eh2((byte) 0));
        sv7.f(this.currentAccount).k(2, 1048576);
    }

    public final void B4(boolean r23, final int r24, final int r25, final int r26, final int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj7.B4(boolean, int, int, int, int):void");
    }

    public final void B5(boolean z) {
        if (this.I0.isEmpty()) {
            return;
        }
        if (!z) {
            if (!((ri7) this.I0.get(0)).d()) {
                int i = 1;
                while (true) {
                    if (i >= this.I0.size()) {
                        break;
                    } else if (((ri7) this.I0.get(i)).d()) {
                        this.I0.add(0, (ri7) this.I0.remove(i));
                        break;
                    } else {
                        i++;
                    }
                }
            }
            q3();
        } else {
            for (int i2 = 0; i2 < this.I0.size(); i2++) {
                ((ri7) this.I0.get(i2)).p = false;
            }
        }
        getMessagesStorage().C1();
        getNotificationCenter().k(sv7.P2, new Object[0]);
        O1().x.b();
    }

    public final boolean C(Bundle bundle, e eVar, bb7 bb7Var, lr1 lr1Var) {
        TLRPC.User user;
        TLRPC.Chat chat;
        String E1;
        de deVar;
        TLRPC.TL_messages_getMessages tL_messages_getMessages;
        if (eVar != null) {
            long j = bundle.getLong("user_id", 0L);
            long j2 = bundle.getLong("chat_id", 0L);
            int i = bundle.getInt("message_id", 0);
            if (j != 0) {
                user = X1(Long.valueOf(j));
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
                    E1 = E1(chat.restriction_reason);
                } else {
                    E1 = E1(user.restriction_reason);
                }
                if (E1 != null) {
                    g5(E1, eVar);
                    return false;
                } else if (i != 0 && bb7Var != null && chat != null && chat.access_hash == 0) {
                    long B0 = bb7.B0(bb7Var.k);
                    if (!si3.B(B0)) {
                        if (lr1Var != null) {
                            lr1Var.d();
                            deVar = null;
                        } else {
                            deVar = new de(3, null, eVar.getParentActivity());
                        }
                        int i2 = (B0 > 0L ? 1 : (B0 == 0L ? 0 : -1));
                        if (i2 < 0) {
                            chat = M0(Long.valueOf(-B0));
                        }
                        if (i2 <= 0 && bf2.T(chat)) {
                            TLRPC.Chat M0 = M0(Long.valueOf(-B0));
                            TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
                            tL_channels_getMessages.channel = i1(M0);
                            tL_channels_getMessages.id.add(Integer.valueOf(bb7Var.f1()));
                            tL_messages_getMessages = tL_channels_getMessages;
                        } else {
                            TLRPC.TL_messages_getMessages tL_messages_getMessages2 = new TLRPC.TL_messages_getMessages();
                            tL_messages_getMessages2.id.add(Integer.valueOf(bb7Var.f1()));
                            tL_messages_getMessages = tL_messages_getMessages2;
                        }
                        int sendRequest = getConnectionsManager().sendRequest(tL_messages_getMessages, new ro0(this, (Object) deVar, (Object) lr1Var, (Object) eVar, (Object) bundle, (byte) 11));
                        if (deVar != null) {
                            deVar.setOnCancelListener(new zf(this, sendRequest, eVar, (byte) 2));
                            eVar.setVisibleDialog(deVar);
                            deVar.show();
                            return false;
                        }
                        lr1Var.b = new wc5(this, sendRequest, eVar, (byte) 13);
                        lr1Var.d();
                        return false;
                    }
                    return true;
                } else if (i != 0 && bb7Var != null && lr1Var != null) {
                    lr1Var.d();
                    lr1Var.b = r0(-j2, i, new lp3(lr1Var, eVar, bundle, (byte) 22));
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
        uo6 uo6Var = (uo6) this.s1.f(j);
        if (uo6Var != null && (channelParticipant2 = (TLRPC.ChannelParticipant) uo6Var.f(j2)) != null) {
            String str = channelParticipant2.rank;
            if (str != null) {
                return str;
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) {
                return ii6.M0(2131752166, null);
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) {
                return ii6.M0(2131752167, null);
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
                        return ii6.M0(2131752166, null);
                    }
                    if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                        return ii6.M0(2131752167, null);
                    }
                } else {
                    i++;
                }
            }
        }
        return null;
    }

    public final CharSequence C1(long j, long j2, boolean z) {
        uo6 uo6Var;
        TLRPC.User X1;
        TLRPC.UserStatus userStatus;
        if ((z && si3.D(j) && (X1 = X1(Long.valueOf(j))) != null && (userStatus = X1.status) != null && userStatus.expires < 0) || (uo6Var = (uo6) this.Z.f(j)) == null) {
            return null;
        }
        return (CharSequence) uo6Var.f(j2);
    }

    public final boolean C2(long j) {
        TLRPC.Chat M0 = M0(Long.valueOf(-j));
        if (bf2.p0(M0) && bf2.A(this.currentAccount, M0, 24)) {
            return true;
        }
        return false;
    }

    public final boolean C3(TLRPC.Chat chat, TLRPC.User user, TLRPC.TL_chatAdminRights tL_chatAdminRights) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        TLRPC.ChannelParticipant channelParticipant;
        if (tL_chatAdminRights != null) {
            TLRPC.TL_chatAdminRights tL_chatAdminRights2 = null;
            if (chat != null && user != null) {
                if (tlc.D(user)) {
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

    public final boolean C4(long j) {
        if (j != 0 && bm.R1()) {
            Long valueOf = Long.valueOf(j);
            HashMap hashMap = this.r4;
            Integer num = (Integer) hashMap.get(valueOf);
            if (num != null) {
                hashMap.put(Long.valueOf(j), Integer.valueOf(num.intValue() + 1));
                return true;
            } else if (s2((TLRPC.Dialog) this.T.f(j))) {
                hashMap.put(Long.valueOf(j), 1);
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public final void C5() {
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
        uo6 uo6Var = new uo6();
        uo6 uo6Var2 = new uo6();
        Iterator it3 = this.Y.entrySet().iterator();
        while (true) {
            int i4 = 1;
            if (it3.hasNext()) {
                Map.Entry entry = (Map.Entry) it3.next();
                Long l = (Long) entry.getKey();
                boolean B = si3.B(l.longValue());
                Iterator it4 = ((ConcurrentHashMap) entry.getValue()).entrySet().iterator();
                while (it4.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it4.next();
                    Integer num = (Integer) entry2.getKey();
                    ArrayList arrayList = (ArrayList) entry2.getValue();
                    uo6 uo6Var3 = new uo6();
                    uo6 uo6Var4 = new uo6();
                    uo6Var.k(l.longValue(), uo6Var3);
                    uo6Var2.k(l.longValue(), uo6Var4);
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
                                TLRPC.User X1 = X1(Long.valueOf(((dj7) obj).b));
                                if (X1 != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(Z1(X1));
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
                                a0 = ii6.a0("IsTypingGroup", null, 2131748809, sb.toString());
                            } else if (arrayList.size() > 2) {
                                try {
                                    a0 = String.format(ii6.J0(arrayList.size() - 2, "AndMoreTypingGroup"), sb.toString(), Integer.valueOf(arrayList.size() - 2));
                                } catch (Exception unused) {
                                    a0 = "LOC_ERR: AndMoreTypingGroup";
                                }
                            } else {
                                a0 = ii6.a0("AreTypingGroup", null, 2131754106, sb.toString());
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
                        dj7 dj7Var = (dj7) arrayList.get(0);
                        TLRPC.User X12 = X1(Long.valueOf(dj7Var.b));
                        if (X12 != null) {
                            if (l.longValue() < 0 && !B) {
                                z = true;
                            } else {
                                z = false;
                            }
                            TLRPC.SendMessageAction sendMessageAction = dj7Var.c;
                            if (sendMessageAction instanceof TLRPC.TL_sendMessageRecordAudioAction) {
                                if (z) {
                                    M06 = ii6.a0("IsRecordingAudio", null, 2131748820, Z1(X12));
                                } else {
                                    M06 = ii6.M0(2131745993, null);
                                }
                                str = M06;
                                i = 1;
                            } else {
                                if (sendMessageAction instanceof TLRPC.TL_sendMessageRecordRoundAction) {
                                    if (z) {
                                        M05 = ii6.a0("IsRecordingRound", null, 2131748819, Z1(X12));
                                    } else {
                                        M05 = ii6.M0(2131745992, null);
                                    }
                                    str = M05;
                                } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadRoundAction) {
                                    if (z) {
                                        str = ii6.a0("IsSendingVideo", null, 2131748811, Z1(X12));
                                    } else {
                                        str = ii6.M0(2131745209, null);
                                    }
                                } else {
                                    if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadAudioAction) {
                                        if (z) {
                                            M04 = ii6.a0("IsSendingAudio", null, 2131748815, Z1(X12));
                                        } else {
                                            M04 = ii6.M0(2131745216, null);
                                        }
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadVideoAction) {
                                        if (z) {
                                            M04 = ii6.a0("IsSendingVideo", null, 2131748811, Z1(X12));
                                        } else {
                                            M04 = ii6.M0(2131745209, null);
                                        }
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageRecordVideoAction) {
                                        if (z) {
                                            M04 = ii6.a0("IsRecordingVideo", null, 2131748818, Z1(X12));
                                        } else {
                                            M04 = ii6.M0(2131745989, null);
                                        }
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadDocumentAction) {
                                        if (z) {
                                            M04 = ii6.a0("IsSendingFile", null, 2131748814, Z1(X12));
                                        } else {
                                            M04 = ii6.M0(2131745215, null);
                                        }
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadPhotoAction) {
                                        if (z) {
                                            M04 = ii6.a0("IsSendingPhoto", null, 2131748812, Z1(X12));
                                        } else {
                                            M04 = ii6.M0(2131745212, null);
                                        }
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageGamePlayAction) {
                                        if (z) {
                                            M03 = ii6.a0("IsSendingGame", null, 2131748813, Z1(X12));
                                        } else {
                                            M03 = ii6.M0(2131745214, null);
                                        }
                                        i = 3;
                                        str = M03;
                                    } else {
                                        if (sendMessageAction instanceof TLRPC.TL_sendMessageGeoLocationAction) {
                                            if (z) {
                                                M0 = ii6.a0("IsSelectingLocation", null, 2131748816, Z1(X12));
                                            } else {
                                                M0 = ii6.M0(2131745280, null);
                                            }
                                        } else if (sendMessageAction instanceof TLRPC.TL_sendMessageChooseContactAction) {
                                            if (z) {
                                                M0 = ii6.a0("IsSelectingContact", null, 2131748817, Z1(X12));
                                            } else {
                                                M0 = ii6.M0(2131745281, null);
                                            }
                                        } else {
                                            if (sendMessageAction instanceof TLRPC.TL_sendMessageEmojiInteractionSeen) {
                                                String str2 = ((TLRPC.TL_sendMessageEmojiInteractionSeen) sendMessageAction).emoticon;
                                                if (z) {
                                                    M02 = ii6.a0("IsEnjoyngAnimations", null, 2131748821, Z1(X12), str2);
                                                } else {
                                                    M02 = ii6.a0("EnjoyngAnimations", null, 2131751084, str2);
                                                }
                                            } else if (sendMessageAction instanceof TLRPC.TL_sendMessageChooseStickerAction) {
                                                if (z) {
                                                    M02 = ii6.a0("IsChoosingSticker", null, 2131748822, Z1(X12));
                                                } else {
                                                    M02 = ii6.M0(2131752065, null);
                                                }
                                            } else if (z) {
                                                M0 = ii6.a0("IsTypingGroup", null, 2131748809, Z1(X12));
                                            } else {
                                                M0 = ii6.M0(2131743476, null);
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
                        Paint paint = eyb.D0;
                        if (paint == null) {
                            paint = new Paint();
                            paint.setTypeface(bm.o());
                            paint.setTextSize(bm.M(14.0f));
                        }
                        uo6Var3.k(num.intValue(), ry3.m(str, paint.getFontMetricsInt(), false, null, 0));
                        uo6Var4.k(num.intValue(), Integer.valueOf(i2));
                    }
                    it3 = it;
                    it4 = it2;
                    i4 = 1;
                }
            } else {
                this.e0 = uo6Var.m();
                bm.f3(new td7(this, uo6Var, uo6Var2, (byte) 1));
                return;
            }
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
        int i = sv7.W;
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

    public final Integer D1(long j, long j2) {
        uo6 uo6Var = (uo6) this.a0.f(j);
        if (uo6Var == null) {
            return null;
        }
        return (Integer) uo6Var.f(j2);
    }

    public final boolean D2(long j) {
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

    public final void D3(ri7 ri7Var, ArrayList arrayList) {
        if (this.P && ri7Var != null && !ri7Var.d() && !arrayList.isEmpty()) {
            int min = Math.min(50, arrayList.size());
            long j = 1;
            for (int i = 0; i < min; i++) {
                j = (j * 31) + ((TLRPC.Dialog) arrayList.get(i)).id;
            }
            int i2 = ri7Var.a;
            SparseArray sparseArray = this.Q;
            Long l = (Long) sparseArray.get(i2);
            if (l == null || l.longValue() != j) {
                sparseArray.put(ri7Var.a, Long.valueOf(j));
                ArrayList arrayList2 = new ArrayList(min);
                for (int i3 = 0; i3 < min; i3++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i3);
                    arrayList2.add(new Pair(Long.valueOf(dialog.id), Integer.valueOf(dialog.last_message_date)));
                }
                am7 messagesStorage = getMessagesStorage();
                int i4 = ri7Var.a;
                messagesStorage.getClass();
                if (!arrayList2.isEmpty()) {
                    messagesStorage.a.b(new lk7(messagesStorage, i4, arrayList2, (byte) 3));
                }
            }
        }
    }

    public final void D4(bb7 bb7Var) {
        long j;
        if (bb7Var == null) {
            return;
        }
        am7 messagesStorage = getMessagesStorage();
        long B0 = bb7.B0(bb7Var.k);
        int Q0 = bb7Var.Q0();
        messagesStorage.getClass();
        uo6 uo6Var = new uo6(1);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(Q0));
        uo6Var.k(B0, arrayList);
        messagesStorage.J(new qg7((Object) messagesStorage, (Object) uo6Var, false, (byte) 2));
        TL_ephemeral.TL_deleteMessage tL_deleteMessage = new TL_ephemeral.TL_deleteMessage();
        tL_deleteMessage.peer = j1(bb7.B0(bb7Var.k));
        TLRPC.Message message = bb7Var.k;
        if (message != null) {
            j = message.ephemeralReceiverBotId;
        } else {
            j = 0;
        }
        tL_deleteMessage.receiver_id = o1(j);
        tL_deleteMessage.id = bb7Var.Q0();
        getConnectionsManager().sendRequestTyped(tL_deleteMessage, new yq0((byte) 0));
    }

    public final boolean D5(ArrayList arrayList, long j) {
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
                bb7 bb7Var = (bb7) obj;
                if (bb7Var.r3() && !arrayList2.contains(Long.valueOf(bb7Var.k.from_id.user_id))) {
                    arrayList2.add(Long.valueOf(bb7Var.k.from_id.user_id));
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
                        if (arrayList2.contains(Long.valueOf(((dj7) arrayList4.get(i3)).b))) {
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

    public final void E(long j, boolean z) {
        TLRPC.Chat M0 = M0(Long.valueOf(j));
        if (bf2.T(M0) && !M0.creator) {
            uo6 uo6Var = this.T0;
            if (uo6Var.h(j) < 0) {
                if (bf2.p0(M0)) {
                    z = false;
                }
                boolean z2 = z;
                uo6Var.k(j, Boolean.TRUE);
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                tL_channels_getParticipant.channel = h1(j);
                tL_channels_getParticipant.participant = j1(getUserConfig().e());
                getConnectionsManager().sendRequest(tL_channels_getParticipant, new re7((byte) 0, j, this, M0, z2));
            }
        }
    }

    public final TLRPC.messages_AvailableEffects E0() {
        if (!this.a5) {
            this.a5 = true;
            this.c5.c(this.currentAccount, 0, new bi7(this, (byte) 0));
        }
        return this.b5;
    }

    public final String E1(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                TLRPC.RestrictionReason restrictionReason = (TLRPC.RestrictionReason) arrayList.get(i);
                Set set = this.N3;
                if ((set == null || !set.contains(restrictionReason.reason)) && !"sensitive".equals(restrictionReason.reason)) {
                    if (!"all".equals(restrictionReason.platform)) {
                        if ("android".equals(restrictionReason.platform) || "android-ios".equals(restrictionReason.platform) || "ios-android".equals(restrictionReason.platform)) {
                            a.t();
                            if (!o21.a()) {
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

    public final boolean E2(long j) {
        if (j > 0) {
            return Q2(Y1(j));
        }
        return m2(M0(Long.valueOf(-j)));
    }

    public final boolean E4() {
        String str = this.n4.n0.f;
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

    public final void E5(long j, long j2, String str) {
        TLRPC.ChannelParticipant channelParticipant;
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        String str2 = str;
        M0(Long.valueOf(j));
        uo6 uo6Var = (uo6) this.s1.f(j);
        if (uo6Var != null && (channelParticipant = (TLRPC.ChannelParticipant) uo6Var.f(j2)) != null) {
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
        sv7.f(this.currentAccount).k(2, 0);
        sv7.f(this.currentAccount).k(sv7.a4, Long.valueOf(j), Long.valueOf(j2), str2);
        am7 a0 = am7.a0(this.currentAccount);
        a0.a.b(new ek7(a0, -j, j2, str2, (byte) 0));
    }

    public final void F(int i, boolean z) {
        if (i >= 0) {
            SparseArray sparseArray = this.f0;
            ni7 ni7Var = (ni7) sparseArray.get(i);
            if (ni7Var != 0) {
                if (!ni7Var.a) {
                    if (System.currentTimeMillis() - ni7Var.b <= this.n4.B1.f() * 1000 && !z) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (ni7Var == 0) {
                ni7Var = new Object();
                ni7Var.a = true;
                sparseArray.put(i, ni7Var);
            }
            ni7Var.a = false;
            TL_chatlists.TL_chatlists_getChatlistUpdates tL_chatlists_getChatlistUpdates = new TL_chatlists.TL_chatlists_getChatlistUpdates();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tL_chatlists_getChatlistUpdates.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = i;
            getConnectionsManager().sendRequest(tL_chatlists_getChatlistUpdates, new xh7(this, i, ni7Var, (byte) 10));
        }
    }

    public final void F0(boolean z) {
        int size;
        int i;
        if (getUserConfig().o() && !this.y0) {
            this.y0 = true;
            TLRPC.TL_contacts_getBlocked tL_contacts_getBlocked = new TLRPC.TL_contacts_getBlocked();
            if (z) {
                size = 0;
            } else {
                size = this.z0.size();
            }
            tL_contacts_getBlocked.offset = size;
            if (z) {
                i = 20;
            } else {
                i = 100;
            }
            tL_contacts_getBlocked.limit = i;
            getConnectionsManager().sendRequest(tL_contacts_getBlocked, new ik1(this, z, tL_contacts_getBlocked, (byte) 8));
        }
    }

    public final l2a F1() {
        l2a l2aVar = this.h0;
        if (l2aVar != null) {
            return l2aVar;
        }
        synchronized (z5[this.currentAccount]) {
            l2a l2aVar2 = this.h0;
            if (l2aVar2 != null) {
                return l2aVar2;
            }
            l2a l2aVar3 = new l2a(this.currentAccount);
            this.h0 = l2aVar3;
            return l2aVar3;
        }
    }

    public final boolean F3() {
        String str = this.n4.p0.f;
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

    public final void F4(Object obj, TLRPC.Document document) {
        if (obj != null && bb7.u3(document, false)) {
            TLRPC.TL_messages_saveGif tL_messages_saveGif = new TLRPC.TL_messages_saveGif();
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_messages_saveGif.id = tL_inputDocument;
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            byte[] bArr = document.file_reference;
            tL_inputDocument.file_reference = bArr;
            if (bArr == null) {
                tL_inputDocument.file_reference = new byte[0];
            }
            tL_messages_saveGif.unsave = false;
            getConnectionsManager().sendRequest(tL_messages_saveGif, new xc5(this, obj, tL_messages_saveGif, (byte) 18));
        }
    }

    public final void F5(long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj7.F5(long):void");
    }

    public final boolean G(boolean z) {
        uo6 uo6Var;
        int i;
        int currentTime = getConnectionsManager().getCurrentTime();
        if ((this.Q1 == null && this.R1 == null) || (!z && ((i = this.P1) == 0 || i > currentTime))) {
            return false;
        }
        this.P1 = 0;
        if (this.S1 != null && !z) {
            Utilities.d.a(this.S1);
        }
        uo6 uo6Var2 = null;
        this.S1 = null;
        uo6 uo6Var3 = this.Q1;
        if (uo6Var3 != null) {
            uo6Var = uo6Var3.clone();
        } else {
            uo6Var = null;
        }
        uo6 uo6Var4 = this.R1;
        if (uo6Var4 != null) {
            uo6Var2 = uo6Var4.clone();
        }
        bm.f3(new td7(this, uo6Var, uo6Var2, (byte) 0));
        return true;
    }

    public final ji1 G0() {
        ji1 ji1Var = this.k0;
        if (ji1Var != null) {
            return ji1Var;
        }
        synchronized (z5[this.currentAccount]) {
            ji1 ji1Var2 = this.k0;
            if (ji1Var2 != null) {
                return ji1Var2;
            }
            ji1 ji1Var3 = new ji1(this.currentAccount);
            this.k0 = ji1Var3;
            return ji1Var3;
        }
    }

    public final fj7 G1() {
        fj7 fj7Var = this.n5;
        if (fj7Var == null) {
            fj7 fj7Var2 = new fj7(this.currentAccount);
            this.n5 = fj7Var2;
            return fj7Var2;
        }
        return fj7Var;
    }

    public final boolean G2(long j, boolean z) {
        TLRPC.Dialog dialog = this.s2;
        if (dialog != null && dialog.id == j) {
            if (!z || this.t2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void G3(ri7 ri7Var) {
        for (int i = 0; i < 2; i++) {
            if (this.N[i] == ri7Var) {
                i5(null);
                getNotificationCenter().k(sv7.r, Boolean.TRUE);
                return;
            }
        }
    }

    public final void G4(long j, TLRPC.PeerSettings peerSettings) {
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
            edit.putLong(e37.n(j, "dialog_botid"), peerSettings.business_bot_id);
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
        edit.putLong(e37.n(j, "dialog_bar_paying_"), peerSettings.charge_paid_message_stars);
        if (peerSettings.spam && j > 0 && !r2(j)) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean e4 = e4(edit, j, peerSettings.spam);
        int i3 = sv7.S0;
        int i4 = sv7.r;
        if (objArr == null) {
            if (sharedPreferences.getInt("dialog_bar_vis3" + j, 0) == 3) {
                edit.apply();
                if (e4) {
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
        if (o21.a) {
            StringBuilder o = dt8.o(j, "peer settings loaded for ", " add = ");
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
            cg4.b(o.toString());
        }
        String n = e37.n(j, "dialog_bar_vis3");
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
                edit.putInt(e37.n(j, "dialog_bar_distance"), peerSettings.geo_distance);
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
        if (e4) {
            getNotificationCenter().k(i4, new Object[0]);
        }
        getNotificationCenter().k(i3, Long.valueOf(j));
    }

    public final void G5(HashSet hashSet) {
        F5(0L);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            F5(((Long) it.next()).longValue());
        }
    }

    public final void H(int i) {
        if (i == 0) {
            return;
        }
        am7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new tj7(messagesStorage, i, (byte) 0));
    }

    public final int H0() {
        su2 su2Var;
        boolean p = getUserConfig().p();
        gs gsVar = this.n4;
        if (p) {
            su2Var = gsVar.q1;
        } else {
            su2Var = gsVar.p1;
        }
        return su2Var.f();
    }

    public final TLRPC.TL_messages_savedReactionsTags H1(long j, boolean z) {
        HashSet hashSet = this.T4;
        if (hashSet != null && hashSet.contains(Long.valueOf(j)) && !z) {
            uo6 uo6Var = this.U4;
            if (uo6Var == null) {
                return null;
            }
            return (TLRPC.TL_messages_savedReactionsTags) uo6Var.f(j);
        }
        HashSet hashSet2 = this.T4;
        if (hashSet2 == null) {
            hashSet2 = new HashSet();
            this.T4 = hashSet2;
        }
        hashSet2.add(Long.valueOf(j));
        getMessagesStorage().a.b(new je7(this, j, (byte) 9));
        return null;
    }

    public final boolean H2(int i, long j, boolean z) {
        Boolean bool = (Boolean) this.m5.get(j + "_" + i);
        if (bool != null && bool.booleanValue() == z) {
            return true;
        }
        return false;
    }

    public final void H3(e eVar, TLRPC.User user, String str, int i, u11 u11Var, boolean z, boolean z2) {
        if (user == null) {
            return;
        }
        boolean[] zArr = {false};
        if (u11Var != null) {
            u11Var.b = new wn1(zArr, (byte) 6);
            u11Var.d();
        }
        of7 of7Var = new of7(this, eVar, u11Var, zArr, user, str, z, z2, r9);
        qy6 mediaDataController = getMediaDataController();
        long j = user.id;
        HashMap hashMap = mediaDataController.y1;
        TL_bots.BotInfo botInfo = (TL_bots.BotInfo) hashMap.get(j + "_" + j);
        TL_bots.BotInfo[] botInfoArr = {botInfo};
        if (user.bot_has_main_app) {
            of7Var.run();
        } else if (botInfo == null) {
            qy6 mediaDataController2 = getMediaDataController();
            long j2 = user.id;
            mediaDataController2.J0(j2, j2, false, i, new pf7(this, zArr, botInfoArr, user, i, of7Var));
        } else {
            of7Var.run();
        }
    }

    public final boolean H4(String str, SparseIntArray sparseIntArray, SharedPreferences.Editor editor, ArrayList arrayList) {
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

    public final boolean H5(long j, yd9 yd9Var, boolean z) {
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
                        uo6 uo6Var = this.U4;
                        tL_messages_savedReactionsTags = new TLRPC.TL_messages_savedReactionsTags();
                        uo6Var.k(j2, tL_messages_savedReactionsTags);
                    }
                }
                int i3 = 0;
                boolean z3 = false;
                while (i3 < tL_messages_savedReactionsTags.tags.size()) {
                    TLRPC.TL_savedReactionTag tL_savedReactionTag = tL_messages_savedReactionsTags.tags.get(i3);
                    if (yd9Var.f(tL_savedReactionTag.reaction)) {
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
                    tL_savedReactionTag2.reaction = yd9Var.g();
                    tL_savedReactionTag2.count = 1;
                    tL_messages_savedReactionsTags.tags.add(tL_savedReactionTag2);
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void I(TLRPC.Chat chat, TLRPC.User user, zi7 zi7Var) {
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
                    tL_chatAdminRights = xf2.f0(true);
                } else {
                    tL_chatAdminRights = null;
                }
                zi7Var.a(z, tL_chatAdminRights, null);
                return;
            }
            zi7Var.a(false, null, null);
            return;
        }
        TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
        tL_channels_getParticipant.channel = h1(chat.id);
        tL_channels_getParticipant.participant = n1(user);
        getConnectionsManager().sendRequest(tL_channels_getParticipant, new s75(zi7Var, (byte) 13));
    }

    public final void I0(long j) {
        J0(j, 0, 0L, null);
    }

    public final void I1() {
        H1(0L, false);
    }

    public final boolean I2(java.util.ArrayList r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj7.I2(java.util.ArrayList):boolean");
    }

    public final void I3(String str, final e eVar, final int i, final u11 u11Var) {
        TLRPC.Chat chat;
        TLRPC.User user;
        if (str != null && eVar != null) {
            TLObject c2 = c2(str);
            if (c2 instanceof TLRPC.User) {
                user = (TLRPC.User) c2;
                if (!user.min) {
                    chat = null;
                }
                user = null;
                chat = null;
            } else {
                if (c2 instanceof TLRPC.Chat) {
                    TLRPC.Chat chat2 = (TLRPC.Chat) c2;
                    if (!chat2.min) {
                        chat = chat2;
                        user = null;
                    }
                }
                user = null;
                chat = null;
            }
            if (user != null) {
                J3(user, null, eVar, i);
            } else if (chat != null) {
                J3(null, chat, eVar, 1);
            } else if (eVar.getParentActivity() != null) {
                final de[] deVarArr = {new de(3, null, eVar.getParentActivity())};
                final boolean[] zArr = {false};
                getMessagesController().a2().a(str, null, new zmc() {
                    @Override
                    public final void a(Object obj) {
                        Long l = (Long) obj;
                        u11 u11Var2 = u11Var;
                        de[] deVarArr2 = deVarArr;
                        try {
                            if (u11Var2 != null) {
                                u11Var2.b();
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
                                mj7 mj7Var = mj7.this;
                                if (i2 < 0) {
                                    mj7Var.J3(null, mj7Var.M0(Long.valueOf(-l.longValue())), eVar2, 1);
                                } else {
                                    mj7Var.J3(mj7Var.X1(l), null, eVar2, i);
                                }
                            } else if (eVar2.getParentActivity() != null) {
                                try {
                                    if (eVar2 instanceof gw1) {
                                        ((gw1) eVar2).Pb();
                                    }
                                    m41.b0(eVar2).t(ii6.M0(2131747780, null), null).j();
                                } catch (Exception e) {
                                    cg4.g(e, true);
                                }
                            }
                        }
                    }
                });
                if (u11Var != null) {
                    u11Var.b = new wn1(zArr, (byte) 5);
                    u11Var.d();
                    return;
                }
                bm.g3(new un6(deVarArr, zArr, eVar, (byte) 22), 500L);
            }
        }
    }

    public final void I4(long j, TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags) {
        getMessagesStorage().a.b(new iw6(this, j, tL_messages_savedReactionsTags, (byte) 6));
    }

    public final void I5() {
        int i;
        long j;
        int i2;
        long j2;
        int i3;
        long j3;
        ArrayList arrayList;
        int i4;
        uo6 uo6Var;
        boolean z;
        long currentTimeMillis = System.currentTimeMillis();
        int i5 = 0;
        G(false);
        ArrayList arrayList2 = this.M1;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList3 = this.K1;
        int size = arrayList3.size();
        int i6 = 0;
        while (true) {
            i = 1;
            if (i6 >= size) {
                break;
            }
            ej7 ej7Var = (ej7) arrayList3.get(i6);
            if (ej7Var.f <= elapsedRealtime) {
                P(ej7Var);
                arrayList3.remove(i6);
                this.L1.l(ej7Var.a);
                i6--;
                size--;
            }
            i6++;
        }
        int size2 = arrayList2.size();
        int i7 = 0;
        while (i7 < size2) {
            ej7 ej7Var2 = (ej7) arrayList2.get(i7);
            if (ej7Var2.f <= elapsedRealtime) {
                P(ej7Var2);
                arrayList2.remove(i7);
                this.N1.remove(ej7Var2.a + "_" + ej7Var2.b);
                i7 += -1;
                size2 += -1;
            }
            i7++;
        }
        tua b = tua.b(this.currentAccount);
        if (b.getUserConfig().o()) {
            if (b.a.e() && !tua.h) {
                bm.f3(new ln6((byte) 28));
            }
            vua vuaVar = b.a;
            if (!vuaVar.c || !vuaVar.b.isEmpty()) {
                vuaVar.j();
            }
        }
        long j4 = 1000;
        long j5 = 0;
        if (getUserConfig().o()) {
            if (!this.c4 && getConnectionsManager().getPauseTime() == 0 && a.w && !a.F) {
                if (a.H != 0 && Math.abs(a.H - System.currentTimeMillis()) > 1000 && this.G2 != 1 && (this.E2 == 0 || Math.abs(System.currentTimeMillis() - this.E2) >= 55000 || this.H2)) {
                    this.G2 = (byte) 1;
                    if (this.F2 != 0) {
                        getConnectionsManager().cancelRequest(this.F2, true);
                    }
                    TL_account.updateStatus updatestatus = new TL_account.updateStatus();
                    updatestatus.offline = false;
                    this.F2 = getConnectionsManager().sendRequest(updatestatus, new xd7(this, (byte) 8));
                }
            } else if (this.G2 != 2 && !this.H2 && Math.abs(System.currentTimeMillis() - getConnectionsManager().getPauseTime()) >= 2000) {
                this.G2 = (byte) 2;
                if (this.F2 != 0) {
                    getConnectionsManager().cancelRequest(this.F2, true);
                }
                TL_account.updateStatus updatestatus2 = new TL_account.updateStatus();
                updatestatus2.offline = true;
                this.F2 = getConnectionsManager().sendRequest(updatestatus2, new xd7(this, (byte) 9));
            }
            if (this.P0.m() != 0) {
                for (int i8 = 0; i8 < this.P0.m(); i8++) {
                    long j6 = this.P0.j(i8);
                    if (Math.abs(currentTimeMillis - this.Q0.valueAt(i8)) >= 1500) {
                        if (o21.a) {
                            cg4.b("QUEUE CHANNEL " + j6 + " UPDATES WAIT TIMEOUT - CHECK QUEUE");
                        }
                        Q3(0, j6);
                    }
                }
            }
            for (int i9 = 0; i9 < 3; i9++) {
                if (W1(i9) != 0 && Math.abs(currentTimeMillis - W1(i9)) >= 1500) {
                    if (o21.a) {
                        cg4.b(i9 + " QUEUE UPDATES WAIT TIMEOUT - CHECK QUEUE");
                    }
                    a4(i9, 0);
                }
            }
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        if (Math.abs(System.currentTimeMillis() - this.F0) >= 5000) {
            this.F0 = System.currentTimeMillis();
            if (this.C0.m() != 0) {
                int i10 = 0;
                while (true) {
                    int m = this.C0.m();
                    uo6Var = this.C0;
                    if (i10 >= m) {
                        break;
                    }
                    long j7 = uo6Var.j(i10);
                    TLRPC.TL_messages_getMessagesViews tL_messages_getMessagesViews = new TLRPC.TL_messages_getMessagesViews();
                    long j8 = j4;
                    tL_messages_getMessagesViews.peer = j1(j7);
                    tL_messages_getMessagesViews.id = (ArrayList) this.C0.n(i10);
                    if (i10 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tL_messages_getMessagesViews.increment = z;
                    getConnectionsManager().sendRequest(tL_messages_getMessagesViews, new ef7(this, j7, tL_messages_getMessagesViews, (byte) 6));
                    i10++;
                    currentTime = currentTime;
                    j4 = j8;
                }
                j = j4;
                i2 = currentTime;
                uo6Var.b();
            } else {
                j = 1000;
                i2 = currentTime;
            }
            if (this.E0 > 0) {
                bm.f3(new oe7(this, i2, (byte) 2));
            }
        } else {
            j = 1000;
            i2 = currentTime;
        }
        if (!this.c0.isEmpty()) {
            ArrayList arrayList4 = null;
            for (Map.Entry entry : this.c0.entrySet()) {
                if (((Integer) entry.getValue()).intValue() < i2 - 30) {
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList4.add((Long) entry.getKey());
                }
            }
            if (arrayList4 != null) {
                int size3 = arrayList4.size();
                int i11 = 0;
                while (i11 < size3) {
                    Object obj = arrayList4.get(i11);
                    i11++;
                    this.c0.remove((Long) obj);
                }
                bm.f3(new ye7(this, (byte) 28));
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
                    TLRPC.TL_messages_getOnlines tL_messages_getOnlines = new TLRPC.TL_messages_getOnlines();
                    tL_messages_getOnlines.peer = j1(-keyAt2);
                    getConnectionsManager().sendRequest(tL_messages_getOnlines, new ud7(this, keyAt2, (byte) 12));
                }
                i13++;
            }
        }
        if (this.Y.isEmpty() && this.e0 == this.Y.size()) {
            j2 = currentTimeMillis;
            i3 = 1;
            j3 = 0;
        } else {
            ArrayList arrayList5 = new ArrayList(this.Y.keySet());
            int i14 = 0;
            int i15 = 0;
            while (i14 < arrayList5.size()) {
                Long l = (Long) arrayList5.get(i14);
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.Y.get(l);
                if (concurrentHashMap != null) {
                    ArrayList arrayList6 = new ArrayList(concurrentHashMap.keySet());
                    int i16 = i5;
                    while (i16 < arrayList6.size()) {
                        Integer num = (Integer) arrayList6.get(i16);
                        ArrayList arrayList7 = (ArrayList) concurrentHashMap.get(num);
                        long j9 = j5;
                        if (arrayList7 != null) {
                            int i17 = i5;
                            while (i17 < arrayList7.size()) {
                                dj7 dj7Var = (dj7) arrayList7.get(i17);
                                int i18 = i;
                                if (dj7Var.c instanceof TLRPC.TL_sendMessageGamePlayAction) {
                                    i4 = 30000;
                                } else {
                                    i4 = 5900;
                                }
                                ArrayList arrayList8 = arrayList6;
                                long j10 = currentTimeMillis;
                                if (dj7Var.a + i4 < j10) {
                                    arrayList7.remove(dj7Var);
                                    i17--;
                                    i15 = i18;
                                }
                                i17++;
                                i = i18;
                                arrayList6 = arrayList8;
                                currentTimeMillis = j10;
                            }
                        }
                        long j11 = currentTimeMillis;
                        ArrayList arrayList9 = arrayList6;
                        int i19 = i;
                        if (arrayList7 != null && !arrayList7.isEmpty()) {
                            arrayList = arrayList9;
                        } else {
                            concurrentHashMap.remove(num);
                            arrayList = arrayList9;
                            arrayList.remove(i16);
                            i16--;
                        }
                        i16++;
                        arrayList6 = arrayList;
                        j5 = j9;
                        i = i19;
                        currentTimeMillis = j11;
                        i5 = 0;
                    }
                }
                long j12 = currentTimeMillis;
                int i20 = i;
                long j13 = j5;
                if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                    this.Y.remove(l);
                    arrayList5.remove(i14);
                    i14--;
                }
                i14++;
                j5 = j13;
                i = i20;
                currentTimeMillis = j12;
                i5 = 0;
            }
            j2 = currentTimeMillis;
            i3 = i;
            j3 = j5;
            C5();
            if (i15 != 0) {
                bm.f3(new yg7(this, (byte) 0));
            }
        }
        if (eyb.o == i3 && Math.abs(j2 - u5) >= 60) {
            bm.f3(this.C2);
            u5 = j2;
        }
        if (getUserConfig().k0 != null && Math.abs(j2 - v5) >= 60) {
            bm.f3(this.D2);
            v5 = j2;
        }
        if (this.f2 != j3 && Math.abs(SystemClock.elapsedRealtime() - this.f2) >= 10800000) {
            PushListenerController.sendRegistrationToServer(hoa.e, hoa.f);
        }
        getLocationController().t();
        L(false);
        if (this.A2 <= getConnectionsManager().getCurrentTime() && !this.z2 && getUserConfig().o()) {
            this.z2 = true;
            getConnectionsManager().sendRequest(new TLRPC.TL_help_getTermsOfServiceUpdate(), new xd7(this, (byte) 0));
        }
    }

    public final void J(TLRPC.Dialog dialog, TLRPC.InputPeer inputPeer, long j) {
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (!si3.B(dialog.id)) {
            long j2 = dialog.id;
            uo6 uo6Var = this.W0;
            if (uo6Var.h(j2) < 0) {
                TLRPC.TL_messages_getHistory tL_messages_getHistory = new TLRPC.TL_messages_getHistory();
                if (inputPeer == null) {
                    inputPeer = j1(dialog.id);
                }
                tL_messages_getHistory.peer = inputPeer;
                tL_messages_getHistory.limit = 1;
                uo6Var.k(dialog.id, Boolean.TRUE);
                if (o21.a) {
                    dt8.r(dialog.id, new StringBuilder("checkLastDialogMessage for "));
                }
                if (j == 0) {
                    try {
                        nativeByteBuffer = new NativeByteBuffer(tL_messages_getHistory.peer.getObjectSize() + 60);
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
                        tL_messages_getHistory.peer.serializeToStream(nativeByteBuffer);
                    } catch (Exception e2) {
                        exc = e2;
                        cg4.g(exc, true);
                        j = getMessagesStorage().A(nativeByteBuffer);
                        getConnectionsManager().sendRequest(tL_messages_getHistory, new ef7(this, dialog, j, (byte) 12));
                    }
                    j = getMessagesStorage().A(nativeByteBuffer);
                }
                getConnectionsManager().sendRequest(tL_messages_getHistory, new ef7(this, dialog, j, (byte) 12));
            }
        }
    }

    public final void J0(final long r19, final int r21, long r22, org.telegram.tgnet.TLRPC.InputChannel r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj7.J0(long, int, long, org.telegram.tgnet.TLRPC$InputChannel):void");
    }

    public final String J1(TLRPC.Reaction reaction) {
        TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags;
        boolean z;
        uo6 uo6Var = this.U4;
        if (uo6Var == null || (tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) uo6Var.f(0L)) == null) {
            return null;
        }
        for (int i = 0; i < tL_messages_savedReactionsTags.tags.size(); i++) {
            TLRPC.Reaction reaction2 = tL_messages_savedReactionsTags.tags.get(i).reaction;
            Paint paint = zd9.T;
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

    public final boolean J2() {
        TLRPC.UserFull Y1 = Y1(getUserConfig().e());
        if (Y1 == null) {
            return false;
        }
        return !Y1.sponsored_enabled;
    }

    public final void J3(org.telegram.tgnet.TLRPC.User r8, org.telegram.tgnet.TLRPC.Chat r9, org.telegram.ui.ActionBar.e r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj7.J3(org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.ui.ActionBar.e, int):void");
    }

    public final void J4(dyb dybVar, cyb cybVar, boolean z, boolean z2) {
        TLRPC.TL_theme tL_theme;
        if (cybVar != null) {
            tL_theme = cybVar.r;
        } else {
            tL_theme = dybVar.G;
        }
        if (tL_theme != null) {
            TL_account.saveTheme savetheme = new TL_account.saveTheme();
            TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
            tL_inputTheme.id = tL_theme.id;
            tL_inputTheme.access_hash = tL_theme.access_hash;
            savetheme.theme = tL_inputTheme;
            savetheme.unsave = z2;
            getConnectionsManager().sendRequest(savetheme, new eh2((byte) 0));
            getConnectionsManager().resumeNetworkMaybe();
        }
        if (!z2) {
            h2(dybVar, cybVar, z);
        }
    }

    public final void J5(String str, TLObject tLObject, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            ConcurrentHashMap concurrentHashMap = this.e;
            concurrentHashMap.remove(str);
            if (z) {
                concurrentHashMap.put(str.toLowerCase(), tLObject);
            }
        }
    }

    public final void K(boolean z) {
        int i;
        cj7 cj7Var;
        int i2;
        if (getUserConfig().f() != null) {
            if (!this.V4 && ((cj7Var = this.H3) == null || cj7Var.g() || z)) {
                this.V4 = true;
                TLRPC.TL_help_getPeerColors tL_help_getPeerColors = new TLRPC.TL_help_getPeerColors();
                cj7 cj7Var2 = this.H3;
                if (cj7Var2 != null) {
                    i2 = cj7Var2.b;
                } else {
                    i2 = 0;
                }
                tL_help_getPeerColors.hash = i2;
                if (cj7Var2 != null && cj7Var2.g()) {
                    tL_help_getPeerColors.hash = 0;
                }
                getConnectionsManager().sendRequest(tL_help_getPeerColors, new xd7(this, (byte) 19));
            }
            if (!this.W4) {
                cj7 cj7Var3 = this.I3;
                if (cj7Var3 == null || cj7Var3.g() || z) {
                    this.W4 = true;
                    TLRPC.TL_help_getPeerProfileColors tL_help_getPeerProfileColors = new TLRPC.TL_help_getPeerProfileColors();
                    cj7 cj7Var4 = this.I3;
                    if (cj7Var4 != null) {
                        i = cj7Var4.b;
                    } else {
                        i = 0;
                    }
                    tL_help_getPeerProfileColors.hash = i;
                    if (cj7Var4 != null && cj7Var4.g()) {
                        tL_help_getPeerProfileColors.hash = 0;
                    }
                    getConnectionsManager().sendRequest(tL_help_getPeerProfileColors, new xd7(this, (byte) 20));
                }
            }
        }
    }

    public final void K0(TLRPC.Chat chat, TLRPC.User user, zmc zmcVar) {
        if (chat != null) {
            TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
            tL_channels_getParticipant.channel = h1(chat.id);
            tL_channels_getParticipant.participant = n1(user);
            getConnectionsManager().sendRequest(tL_channels_getParticipant, new gi1(zmcVar, (byte) 1));
            return;
        }
        zmcVar.a(null);
    }

    public final TLRPC.TL_channels_sendAsPeers K1(long j) {
        return L1(j, false);
    }

    public final void K3(int i) {
        boolean z;
        ArrayList arrayList;
        TLRPC.User f;
        if (i == 1) {
            Context context = a.b;
            int i2 = this.currentAccount;
            long e = getUserConfig().e();
            if (e == 0) {
                Object obj = q95.g;
            } else {
                synchronized (q95.g) {
                    ArrayList o = q95.o(context, e);
                    int size = o.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = o.get(i3);
                        i3++;
                        new q95(i2, context, (String) obj2).C();
                    }
                }
            }
            if (getUserConfig().d && hoa.f.length() == 0) {
                TL_account.unregisterDevice unregisterdevice = new TL_account.unregisterDevice();
                unregisterdevice.token = hoa.f;
                unregisterdevice.token_type = hoa.e;
                for (int i4 = 0; i4 < 4; i4++) {
                    glc h = glc.h(i4);
                    if (i4 != this.currentAccount && h.o()) {
                        unregisterdevice.other_uids.add(Long.valueOf(h.e()));
                    }
                }
                getConnectionsManager().sendRequest(unregisterdevice, new eh2((byte) 0));
            }
            TLRPC.TL_auth_logOut tL_auth_logOut = new TLRPC.TL_auth_logOut();
            ConnectionsManager connectionsManager = getConnectionsManager();
            tua b = tua.b(this.currentAccount);
            Utilities.d.b(new iy6(b, b.a.e(), new bf7(connectionsManager, tL_auth_logOut, (byte) 14), (byte) 24));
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
        ee4.a(ee4.j.f(this.currentAccount, 0, 0, false));
        gaf.a(this.currentAccount);
        ArrayList arrayList2 = (ArrayList) getNotificationCenter().a.get(sv7.J2);
        if (arrayList2 == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(arrayList2.size());
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ov7 ov7Var = (ov7) arrayList2.get(i5);
                if (ov7Var instanceof rv7) {
                    ov7Var = (ov7) ((rv7) ov7Var).b.get();
                }
                if (ov7Var != null) {
                    arrayList.add(ov7Var);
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
        if (glc.t0 == this.currentAccount) {
            int i7 = 0;
            while (true) {
                if (i7 < 4) {
                    if (glc.h(i7).o()) {
                        break;
                    }
                    i7++;
                } else {
                    i7 = -1;
                    break;
                }
            }
            if (i7 != -1) {
                glc.t0 = i7;
                glc.h(0).u(false);
                LaunchActivity launchActivity = LaunchActivity.I1;
                if (launchActivity != null) {
                    launchActivity.J();
                }
            }
        }
        getNotificationCenter().k(sv7.J2, new Object[0]);
        am7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new al7(messagesStorage, false, (byte) 1));
        O();
        by2 contactsController = getContactsController();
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
                        if (glc.h(i9).f() != null) {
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

    public final void K4(defpackage.dyb r20, defpackage.cyb r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj7.K4(dyb, cyb):void");
    }

    public final void K5(boolean z, boolean z2) {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.s5;
        if (tL_webBrowserSettings != null) {
            tL_webBrowserSettings.open_external_browser = z;
            tL_webBrowserSettings.display_close_button = z2;
            f5(tL_webBrowserSettings);
        }
        TL_account.updateWebBrowserSettings updatewebbrowsersettings = new TL_account.updateWebBrowserSettings();
        updatewebbrowsersettings.open_external_browser = z;
        updatewebbrowsersettings.display_close_button = z2;
        getConnectionsManager().sendRequestTyped(updatewebbrowsersettings, new tc((byte) 0), new se7(this, (byte) 1));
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
            this.q2 = getConnectionsManager().sendRequest(new TLRPC.TL_help_getPromoData(), new fi(this, i, string, string2, (byte) 6));
            if (z2) {
                this.u2 = 0L;
                this.y2 = null;
                this.o2 = getConnectionsManager().getCurrentTime() + 3600;
                e1().edit().putLong("proxy_dialog", this.u2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", this.o2).commit();
                bm.f3(new yg7(this, (byte) 17));
            }
        }
    }

    public final mi7 L0(long j) {
        mi7 mi7Var;
        TLRPC.TL_channels_getChannelRecommendations tL_channels_getChannelRecommendations;
        if (this.S4 == null) {
            this.S4 = new HashMap();
        }
        boolean p = getUserConfig().p();
        if (this.S4.containsKey(Long.valueOf(j))) {
            mi7Var = (mi7) this.S4.get(Long.valueOf(j));
            if (mi7Var == null || mi7Var.a == p) {
                return mi7Var;
            }
        } else {
            mi7Var = null;
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i > 0) {
            TL_bots.getBotRecommendations getbotrecommendations = new TL_bots.getBotRecommendations();
            getbotrecommendations.bot = o1(j);
            tL_channels_getChannelRecommendations = getbotrecommendations;
        } else {
            TLRPC.TL_channels_getChannelRecommendations tL_channels_getChannelRecommendations2 = new TLRPC.TL_channels_getChannelRecommendations();
            if (i != 0) {
                tL_channels_getChannelRecommendations2.flags |= 1;
                tL_channels_getChannelRecommendations2.channel = h1(-j);
            }
            tL_channels_getChannelRecommendations = tL_channels_getChannelRecommendations2;
        }
        this.S4.put(Long.valueOf(j), null);
        getConnectionsManager().sendRequest(tL_channels_getChannelRecommendations, new gy6(this, p, j, (byte) 1));
        return mi7Var;
    }

    public final TLRPC.TL_channels_sendAsPeers L1(long j, boolean z) {
        uo6 uo6Var;
        TLRPC.Chat M0;
        if (z) {
            uo6Var = this.x1;
        } else {
            uo6Var = this.w1;
        }
        uo6 uo6Var2 = uo6Var;
        ij7 ij7Var = (ij7) uo6Var2.f(j);
        if (ij7Var != null) {
            return ij7Var.a;
        }
        if (!z && ((M0 = M0(Long.valueOf(-j))) == null || !bf2.k(M0))) {
            return null;
        }
        ?? obj = new Object();
        uo6Var2.k(j, obj);
        TLRPC.TL_channels_getSendAs tL_channels_getSendAs = new TLRPC.TL_channels_getSendAs();
        tL_channels_getSendAs.peer = j1(j);
        tL_channels_getSendAs.for_live_stories = z;
        getConnectionsManager().sendRequest(tL_channels_getSendAs, new au0(this, uo6Var2, j, (ij7) obj, z));
        return null;
    }

    public final boolean L2(long j) {
        String str = "dialog_bar_vis3" + j;
        SharedPreferences sharedPreferences = this.Z3;
        if (sharedPreferences.getInt(str, 0) != 2 || (!e37.v("dialog_bar_report", j, sharedPreferences, false) && !e37.v("dialog_bar_block", j, sharedPreferences, false))) {
            return false;
        }
        return true;
    }

    public final boolean L3(long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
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
            i5(null);
            if (!z && !W0.isEmpty() && o40.h(1, W0) == dialog && !this.W1.get(i)) {
                jo4.v(1, W0);
            }
            getNotificationCenter().k(sv7.r, new Object[0]);
            if (!si3.B(j) && j2 != -1) {
                TLRPC.TL_messages_toggleDialogPin tL_messages_toggleDialogPin = new TLRPC.TL_messages_toggleDialogPin();
                tL_messages_toggleDialogPin.pinned = z;
                if (inputPeer == null) {
                    inputPeer2 = j1(j);
                } else {
                    inputPeer2 = inputPeer;
                }
                if (!(inputPeer2 instanceof TLRPC.TL_inputPeerEmpty)) {
                    TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                    tL_inputDialogPeer.peer = inputPeer2;
                    tL_messages_toggleDialogPin.peer = tL_inputDialogPeer;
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
                            cg4.g(e, true);
                            nativeByteBuffer = nativeByteBuffer2;
                            A = getMessagesStorage().A(nativeByteBuffer);
                            getConnectionsManager().sendRequest(tL_messages_toggleDialogPin, new ud7(this, A, (byte) 9));
                            am7 messagesStorage = getMessagesStorage();
                            messagesStorage.a.b(new dk7(messagesStorage, dialog.pinnedNum, j, (byte) 3));
                            return true;
                        }
                        A = getMessagesStorage().A(nativeByteBuffer);
                    } else {
                        A = j2;
                    }
                    getConnectionsManager().sendRequest(tL_messages_toggleDialogPin, new ud7(this, A, (byte) 9));
                }
            }
            am7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new dk7(messagesStorage2, dialog.pinnedNum, j, (byte) 3));
            return true;
        }
        return false;
    }

    public final void L4() {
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

    public final void M(long j, long j2, SparseBooleanArray sparseBooleanArray) {
        N(j, j2, sparseBooleanArray, false);
    }

    public final TLRPC.Chat M0(Long l) {
        return (TLRPC.Chat) this.b.get(l);
    }

    public final long M1(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i > 0) {
            if (j == getUserConfig().e()) {
                return 0L;
            }
            TLRPC.UserFull Y1 = Y1(j);
            if (Y1 != null) {
                return Y1.send_paid_messages_stars;
            }
            TLRPC.User X1 = X1(Long.valueOf(j));
            if (X1 != null && X1.send_paid_messages_stars > 0) {
                return si3.j(P2(X1.id));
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

    public final boolean M2() {
        return !"disabled".equals(this.n4.T2.f);
    }

    public final void M3(TLRPC.Chat chat, TLRPC.User user, int i, boolean z, boolean z2, boolean z3) {
        long j;
        if (chat == null && user == null) {
            return;
        }
        TLRPC.TL_messages_updatePinnedMessage tL_messages_updatePinnedMessage = new TLRPC.TL_messages_updatePinnedMessage();
        if (chat != null) {
            j = -chat.id;
        } else {
            j = user.id;
        }
        tL_messages_updatePinnedMessage.peer = j1(j);
        tL_messages_updatePinnedMessage.id = i;
        tL_messages_updatePinnedMessage.unpin = z;
        tL_messages_updatePinnedMessage.silent = !z3;
        tL_messages_updatePinnedMessage.pm_oneside = z2;
        getConnectionsManager().sendRequest(tL_messages_updatePinnedMessage, new bh7(this, i, chat, user, z));
    }

    public final void M4(java.io.File r9, defpackage.zxb r10, boolean r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj7.M4(java.io.File, zxb, boolean, long):void");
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
                throw new UnsupportedOperationException("Method not decompiled: defpackage.wd7.run():void");
            }
        });
    }

    public final TLRPC.ChatFull N0(long j) {
        return (TLRPC.ChatFull) this.e1.f(j);
    }

    public final jj7 N1(long j) {
        uo6 uo6Var = this.v1;
        jj7 jj7Var = (jj7) uo6Var.f(j);
        if (jj7Var != null && (jj7Var.d || Math.abs(SystemClock.elapsedRealtime() - jj7Var.c) <= 300000)) {
            return jj7Var;
        }
        if (j >= 0 ? !tlc.v(X1(Long.valueOf(j))) : !bf2.T(M0(Long.valueOf(-j)))) {
            return null;
        }
        ?? obj = new Object();
        obj.d = true;
        uo6Var.k(j, obj);
        TLRPC.TL_messages_getSponsoredMessages tL_messages_getSponsoredMessages = new TLRPC.TL_messages_getSponsoredMessages();
        tL_messages_getSponsoredMessages.peer = j1(j);
        getConnectionsManager().sendRequest(tL_messages_getSponsoredMessages, new ef7(this, j, (Object) obj, (byte) 0));
        return null;
    }

    public final boolean N2() {
        return !"disabled".equals(this.n4.S2.f);
    }

    public final boolean N3() {
        if (this.n4.j3.f && !getUserConfig().p()) {
            return true;
        }
        return false;
    }

    public final void N4(String str, TLRPC.User user) {
        if (user == null) {
            return;
        }
        TLRPC.TL_messages_startBot tL_messages_startBot = new TLRPC.TL_messages_startBot();
        tL_messages_startBot.bot = q1(user);
        tL_messages_startBot.peer = j1(user.id);
        tL_messages_startBot.start_param = str;
        tL_messages_startBot.random_id = Utilities.b.nextLong();
        getConnectionsManager().sendRequest(tL_messages_startBot, new xd7(this, (byte) 18));
    }

    public final void O() {
        by2 contactsController = getContactsController();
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
        Utilities.e.b(new hx2(contactsController, (byte) 4));
        MediaController.y().j();
        qx7 notificationsController = getNotificationsController();
        notificationsController.w.clear();
        notificationsController.x.clear();
        notificationsController.R = false;
        qx7.l0.b(new ex7(notificationsController, (byte) 2));
        rga sendMessagesHelper = getSendMessagesHelper();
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
        t6a secretChatHelper = getSecretChatHelper();
        secretChatHelper.a.clear();
        secretChatHelper.e.clear();
        secretChatHelper.b.clear();
        secretChatHelper.c.clear();
        secretChatHelper.d.clear();
        secretChatHelper.f.clear();
        secretChatHelper.h.clear();
        secretChatHelper.n = false;
        ck6 locationController = getLocationController();
        locationController.J.clear();
        locationController.K.b();
        locationController.c.b();
        locationController.H.b();
        locationController.d.b();
        ck6.s();
        Utilities.d.b(new tj6(locationController, (byte) 2));
        qy6 mediaDataController = getMediaDataController();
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
            Utilities.e.b(new ln6((byte) 3));
        }
        mediaDataController.b0.clear();
        mediaDataController.o1 = false;
        mediaDataController.n1 = false;
        mediaDataController.j1.clear();
        mediaDataController.k1.clear();
        mediaDataController.l1.clear();
        mediaDataController.m1.clear();
        bm.f3(new pv6(mediaDataController, (byte) 5));
        mediaDataController.u1.b();
        mediaDataController.v1.b();
        mediaDataController.w1.edit().clear().apply();
        mediaDataController.r1.b();
        mediaDataController.k().edit().clear().apply();
        mediaDataController.y1.clear();
        mediaDataController.A1.clear();
        mediaDataController.B1.b();
        getColorPalette().a();
        this.l4.i();
        F1().a();
        c cVar = c.U[this.currentAccount];
        if (cVar != null) {
            q95.A(cVar.N);
            cVar.K.clear();
            cVar.R.clear();
            WalletEngine2 walletEngine2 = cVar.b;
            if (walletEngine2 != null) {
                walletEngine2.close();
                cVar.b = null;
                cVar.d = null;
            }
            u85 u85Var = cVar.o;
            if (u85Var != null) {
                u85Var.b();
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
            cVar.v0();
            cVar.H.clear();
            z95 z95Var = cVar.t;
            if (z95Var != null) {
                z95Var.h();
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
        m95 m95Var = m95.m[this.currentAccount];
        if (m95Var != null) {
            if (m95Var.d >= 0) {
                ConnectionsManager.getInstance(m95Var.a).cancelRequest(m95Var.d, true);
                m95Var.d = -1;
            }
            bm.r(m95Var.g);
            bm.r(m95Var.h);
            m95Var.f = -1;
            m95Var.e = null;
            m95Var.i = 0;
            m95Var.k = false;
            m95Var.b = null;
            m95Var.c = 0L;
            m95Var.j = 0;
            m95Var.i().edit().clear().apply();
        }
        cgb cgbVar = this.g0;
        if (cgbVar != null) {
            cgbVar.p();
        }
        bjc bjcVar = this.i0;
        if (bjcVar != null) {
            bjcVar.a();
        }
        Utilities.d.b(new rua(tua.b(this.currentAccount), (byte) 1));
        this.p3 = false;
        om3.G4[this.currentAccount] = false;
        this.Z3.edit().clear().commit();
        this.b4.edit().putLong("lastGifLoadTime", 0L).putLong("lastStickersLoadTime", 0L).putLong("lastStickersLoadTimeMask", 0L).putLong("lastStickersLoadTimeFavs", 0L).commit();
        e37.i(this.a4.edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("gifhint"), "reminderhint", "soundHint", "dcDomainName2", "webFileDatacenterId").remove("themehint").remove("showFiltersTooltip").remove("transcribeButtonPressed").commit();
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
            for (int i4 = 0; i4 < size; i4++) {
                ChatsWidgetProvider.a(a.b, appWidgetManager, ((Integer) arrayList2.get(i4)).intValue());
            }
        }
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i5 = 0; i5 < size2; i5++) {
                ContactsWidgetProvider.a(a.b, appWidgetManager, ((Integer) arrayList3.get(i5)).intValue());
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
        ri7[] ri7VarArr = this.N;
        ri7VarArr[1] = null;
        ri7VarArr[0] = null;
        this.I0.clear();
        this.L0.clear();
        this.M0 = false;
        this.O0.clear();
        this.N0 = false;
        this.c4 = false;
        Utilities.d.b(new yg7(this, (byte) 14));
        this.p0.clear();
        this.q0.clear();
        this.r0.clear();
        this.z0.clear();
        int i6 = 0;
        while (true) {
            uo6[] uo6VarArr = this.b0;
            if (i6 >= uo6VarArr.length) {
                break;
            }
            uo6 uo6Var = uo6VarArr[i6];
            if (uo6Var != null) {
                uo6Var.b();
            }
            i6++;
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
        Utilities.d.b(new yg7(this, (byte) 15));
        if (this.S1 != null) {
            Utilities.d.a(this.S1);
            this.S1 = null;
        }
        h();
        bm.f3(new yg7(this, (byte) 16));
    }

    public final int O0(long j) {
        TLRPC.ChatFull N0 = s1(this.currentAccount).N0(-j);
        if (N0 != null && (!(N0 instanceof TLRPC.TL_chatFull) ? (N0.flags2 & 8192) != 0 : (N0.flags & 1048576) != 0)) {
            return N0.reactions_limit;
        }
        return this.n4.s3.f();
    }

    public final cgb O1() {
        cgb cgbVar = this.g0;
        if (cgbVar != null) {
            return cgbVar;
        }
        synchronized (z5[this.currentAccount]) {
            cgb cgbVar2 = this.g0;
            if (cgbVar2 != null) {
                return cgbVar2;
            }
            cgb cgbVar3 = new cgb(this.currentAccount);
            this.g0 = cgbVar3;
            return cgbVar3;
        }
    }

    public final boolean O2(long j) {
        if (j != 0 && !si3.B(j) && j != getUserConfig().e()) {
            String str = "dialog_bar_vis3" + j;
            SharedPreferences sharedPreferences = this.Z3;
            if (sharedPreferences.getInt(str, 0) == 2 && e37.v("dialog_bar_report", j, sharedPreferences, false) && !e37.v("dialog_bar_replied", j, sharedPreferences, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean O3() {
        return this.n4.j3.f;
    }

    public final void O4(final TLObject tLObject, final ArrayList arrayList, final TLRPC.TL_messages_dialogs tL_messages_dialogs, final TLRPC.TL_messages_dialogs tL_messages_dialogs2, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final SparseArray sparseArray, final ArrayList arrayList5, final HashMap hashMap, final HashSet hashSet, final Runnable runnable) {
        getConnectionsManager().sendRequest(tLObject, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                boolean z = tLObject2 instanceof TLRPC.TL_messages_chats;
                final ArrayList arrayList6 = arrayList3;
                final ArrayList arrayList7 = arrayList2;
                final TLRPC.TL_messages_dialogs tL_messages_dialogs3 = tL_messages_dialogs;
                final TLRPC.TL_messages_dialogs tL_messages_dialogs4 = tL_messages_dialogs2;
                if (z) {
                    arrayList6.addAll(((TLRPC.TL_messages_chats) tLObject2).chats);
                } else if (tLObject2 instanceof Vector) {
                    Vector vector = (Vector) tLObject2;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        arrayList7.add((TLRPC.User) vector.objects.get(i));
                    }
                } else if (tLObject2 instanceof TLRPC.TL_messages_peerDialogs) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject2;
                    tL_messages_dialogs3.dialogs.addAll(tL_messages_peerDialogs.dialogs);
                    tL_messages_dialogs3.messages.addAll(tL_messages_peerDialogs.messages);
                    tL_messages_dialogs4.dialogs.addAll(tL_messages_peerDialogs.dialogs);
                    tL_messages_dialogs4.messages.addAll(tL_messages_peerDialogs.messages);
                    arrayList7.addAll(tL_messages_peerDialogs.users);
                    arrayList6.addAll(tL_messages_peerDialogs.chats);
                }
                ArrayList arrayList8 = arrayList;
                arrayList8.remove(tLObject);
                if (arrayList8.isEmpty()) {
                    final am7 messagesStorage = mj7.this.getMessagesStorage();
                    tr3 tr3Var = messagesStorage.a;
                    final ArrayList arrayList9 = arrayList4;
                    final SparseArray sparseArray2 = sparseArray;
                    final ArrayList arrayList10 = arrayList5;
                    final HashMap hashMap2 = hashMap;
                    final HashSet hashSet2 = hashSet;
                    final Runnable runnable2 = runnable;
                    tr3Var.b(new Runnable() {
                        @Override
                        public final void run() {
                            am7.this.c1(tL_messages_dialogs3, tL_messages_dialogs4, arrayList7, arrayList6, arrayList9, sparseArray2, arrayList10, hashMap2, hashSet2, runnable2);
                        }
                    });
                }
            }
        });
    }

    public final void P(ej7 ej7Var) {
        TLRPC.TL_messages_readHistory tL_messages_readHistory;
        if (ej7Var.b != 0 && ej7Var.c == 0) {
            TLRPC.TL_messages_readDiscussion tL_messages_readDiscussion = new TLRPC.TL_messages_readDiscussion();
            tL_messages_readDiscussion.msg_id = (int) ej7Var.b;
            tL_messages_readDiscussion.peer = j1(ej7Var.a);
            tL_messages_readDiscussion.read_max_id = ej7Var.d;
            getConnectionsManager().sendRequest(tL_messages_readDiscussion, new eh2((byte) 0));
            return;
        }
        boolean B = si3.B(ej7Var.a);
        long j = ej7Var.a;
        if (!B) {
            TLRPC.InputPeer j1 = j1(j);
            if (ej7Var.c != 0) {
                TLRPC.TL_messages_readSavedHistory tL_messages_readSavedHistory = new TLRPC.TL_messages_readSavedHistory();
                tL_messages_readSavedHistory.parent_peer = j1(ej7Var.a);
                tL_messages_readSavedHistory.peer = j1(ej7Var.c);
                tL_messages_readSavedHistory.max_id = ej7Var.d;
                tL_messages_readHistory = tL_messages_readSavedHistory;
            } else if (j1 instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_channels_readHistory tL_channels_readHistory = new TLRPC.TL_channels_readHistory();
                tL_channels_readHistory.channel = h1(-ej7Var.a);
                tL_channels_readHistory.max_id = ej7Var.d;
                tL_messages_readHistory = tL_channels_readHistory;
            } else {
                TLRPC.TL_messages_readHistory tL_messages_readHistory2 = new TLRPC.TL_messages_readHistory();
                tL_messages_readHistory2.peer = j1;
                tL_messages_readHistory2.max_id = ej7Var.d;
                tL_messages_readHistory = tL_messages_readHistory2;
            }
            getConnectionsManager().sendRequest(tL_messages_readHistory, new xd7(this, (byte) 24));
            return;
        }
        TLRPC.EncryptedChat a1 = a1(Integer.valueOf((int) (j & 4294967295L)));
        byte[] bArr = a1.auth_key;
        if (bArr != null && bArr.length > 1 && (a1 instanceof TLRPC.TL_encryptedChat)) {
            TLRPC.TL_messages_readEncryptedHistory tL_messages_readEncryptedHistory = new TLRPC.TL_messages_readEncryptedHistory();
            TLRPC.TL_inputEncryptedChat tL_inputEncryptedChat = new TLRPC.TL_inputEncryptedChat();
            tL_messages_readEncryptedHistory.peer = tL_inputEncryptedChat;
            tL_inputEncryptedChat.chat_id = a1.id;
            tL_inputEncryptedChat.access_hash = a1.access_hash;
            tL_messages_readEncryptedHistory.max_date = ej7Var.e;
            getConnectionsManager().sendRequest(tL_messages_readEncryptedHistory, new eh2((byte) 0));
        }
    }

    public final pi7 P0(long j) {
        LongSparseArray longSparseArray = this.l5;
        pi7 pi7Var = (pi7) longSparseArray.get(j);
        if (pi7Var == null) {
            pi7 pi7Var2 = new pi7(this.currentAccount, j);
            longSparseArray.put(j, pi7Var2);
            return pi7Var2;
        }
        return pi7Var;
    }

    public final TL_account.RequirementToContact P2(long j) {
        if (!getUserConfig().p() && getUserConfig().e() != j) {
            TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) this.X4.f(j);
            if (requirementToContact != null) {
                return requirementToContact;
            }
            TLRPC.User X1 = X1(Long.valueOf(j));
            if (X1 == null || X1.contact_require_premium || X1.send_paid_messages_stars != 0) {
                TLRPC.UserFull Y1 = Y1(j);
                if (Y1 != null) {
                    return tlc.q(Y1);
                }
                o1(j);
                this.Y4.add(Long.valueOf(j));
                ye7 ye7Var = this.Z4;
                bm.r(ye7Var);
                bm.g3(ye7Var, 60L);
            }
        }
        return null;
    }

    public final void P3() {
        int i = this.d4;
        if (i < 2) {
            this.d4 = i + 1;
            SharedPreferences sharedPreferences = this.a4;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putInt("transcribeButtonPressed", this.d4).apply();
            }
        }
    }

    public final void P4(long j, long j2) {
        Q4(2, 0, j, j2, null);
    }

    public final void Q(Activity activity, TLRPC.Chat chat, e eVar, rl7 rl7Var) {
        de deVar;
        TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = new TLRPC.TL_channels_convertToGigagroup();
        tL_channels_convertToGigagroup.channel = i1(chat);
        if (activity != null) {
            deVar = new de(3, null, activity);
        } else {
            deVar = null;
        }
        int sendRequest = getConnectionsManager().sendRequest(tL_channels_convertToGigagroup, new vo0(this, activity, deVar, rl7Var, eVar, tL_channels_convertToGigagroup, (byte) 2));
        if (deVar != null) {
            deVar.setOnCancelListener(new fg7(this, sendRequest, (byte) 1));
            try {
                deVar.r(400L);
            } catch (Exception unused) {
            }
        }
    }

    public final zg6 Q0(long j) {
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
                    s1(this.currentAccount).j4.h(M0.id);
                    int i2 = obj.a;
                    int[] iArr = b9c.w;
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
                        obj.e = z3 | (!p2(dialog.id, 0L, null));
                    }
                }
            }
        }
        return obj;
    }

    public final uc Q1() {
        uc ucVar = this.m4;
        if (ucVar == null) {
            uc ucVar2 = new uc(this.currentAccount);
            this.m4 = ucVar2;
            return ucVar2;
        }
        return ucVar;
    }

    public final void Q3(int r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj7.Q3(int, long):void");
    }

    public final boolean Q4(final int r17, int r18, final long r19, final long r21, java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj7.Q4(int, int, long, long, java.lang.String):boolean");
    }

    public final void R(Context context, long j, e eVar, ul7 ul7Var, kc2 kc2Var) {
        de deVar;
        TLRPC.TL_messages_migrateChat tL_messages_migrateChat = new TLRPC.TL_messages_migrateChat();
        tL_messages_migrateChat.chat_id = j;
        if (context != null) {
            deVar = new de(3, null, context);
        } else {
            deVar = null;
        }
        int sendRequest = getConnectionsManager().sendRequest(tL_messages_migrateChat, new eg7(this, context, deVar, ul7Var, j, kc2Var, eVar, tL_messages_migrateChat));
        if (deVar != null) {
            deVar.setOnCancelListener(new fg7(this, sendRequest, (byte) 0));
            try {
                deVar.show();
            } catch (Exception unused) {
            }
        }
    }

    public final void R0(zmc zmcVar) {
        if (this.g5 != null && System.currentTimeMillis() - this.f5 < 3600000) {
            if (zmcVar != null) {
                zmcVar.a(this.g5);
                return;
            }
            return;
        }
        ArrayList arrayList = this.e5;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.e5 = arrayList;
        }
        if (zmcVar != null) {
            arrayList.add(zmcVar);
        }
        if (this.d5) {
            return;
        }
        this.d5 = true;
        getConnectionsManager().sendRequest(new TL_account.getContentSettings(), new xd7(this, (byte) 22));
    }

    public final bjc R1() {
        bjc bjcVar = this.i0;
        if (bjcVar != null) {
            return bjcVar;
        }
        synchronized (z5[this.currentAccount]) {
            bjc bjcVar2 = this.i0;
            if (bjcVar2 != null) {
                return bjcVar2;
            }
            bjc bjcVar3 = new bjc(this.currentAccount);
            this.i0 = bjcVar3;
            return bjcVar3;
        }
    }

    public final boolean R2(boolean z) {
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

    public final boolean R3(TLRPC.Message message) {
        TLRPC.TL_messageReactions tL_messageReactions;
        if (message == null || si3.n(message.peer_id) != getUserConfig().e() || (tL_messageReactions = message.reactions) == null || !tL_messageReactions.reactions_as_tags || tL_messageReactions.results == null) {
            return false;
        }
        long R1 = bb7.R1(getUserConfig().e(), message);
        boolean z = false;
        for (int i = 0; i < message.reactions.results.size(); i++) {
            if (H5(R1, yd9.d(message.reactions.results.get(i).reaction), false)) {
                z = true;
            }
        }
        return z;
    }

    public final void R4(int i, long j) {
        TLRPC.TL_channels_setBoostsToUnblockRestrictions tL_channels_setBoostsToUnblockRestrictions = new TLRPC.TL_channels_setBoostsToUnblockRestrictions();
        tL_channels_setBoostsToUnblockRestrictions.boosts = i;
        tL_channels_setBoostsToUnblockRestrictions.channel = h1(j);
        getConnectionsManager().sendRequest(tL_channels_setBoostsToUnblockRestrictions, new ud7(this, j, (byte) 14));
    }

    public final int S(String str, ArrayList arrayList, String str2, int i, boolean z, Location location, String str3, int i2, e eVar) {
        boolean z2 = false;
        if (i == 0 && !z) {
            TLRPC.TL_messages_createChat tL_messages_createChat = new TLRPC.TL_messages_createChat();
            tL_messages_createChat.title = str;
            if (i2 >= 0) {
                tL_messages_createChat.ttl_period = i2;
                tL_messages_createChat.flags |= 1;
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.User X1 = X1((Long) arrayList.get(i3));
                if (X1 != null) {
                    tL_messages_createChat.users.add(q1(X1));
                }
            }
            return getConnectionsManager().sendRequest(tL_messages_createChat, new xc5(this, eVar, tL_messages_createChat, (byte) 16), 2);
        } else if (!z && i != 2 && i != 4 && i != 5) {
            return 0;
        } else {
            TLRPC.TL_channels_createChannel tL_channels_createChannel = new TLRPC.TL_channels_createChannel();
            tL_channels_createChannel.title = str;
            if (str2 == null) {
                str2 = "";
            }
            tL_channels_createChannel.about = str2;
            tL_channels_createChannel.for_import = z;
            if (!z && i != 4 && i != 5) {
                tL_channels_createChannel.broadcast = true;
            } else {
                tL_channels_createChannel.megagroup = true;
            }
            if (i == 5) {
                z2 = true;
            }
            tL_channels_createChannel.forum = z2;
            if (location != null) {
                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                tL_channels_createChannel.geo_point = tL_inputGeoPoint;
                tL_inputGeoPoint.lat = location.getLatitude();
                tL_channels_createChannel.geo_point._long = location.getLongitude();
                tL_channels_createChannel.address = str3;
                tL_channels_createChannel.flags |= 4;
            }
            return getConnectionsManager().sendRequest(tL_channels_createChannel, new xc5(this, eVar, tL_channels_createChannel, (byte) 17), 2);
        }
    }

    public final TLRPC.Dialog S0(long j) {
        return (TLRPC.Dialog) this.T.f(j);
    }

    public final boolean S2() {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.s5;
        if (tL_webBrowserSettings != null && !tL_webBrowserSettings.open_external_browser) {
            return true;
        }
        return false;
    }

    public final void S3(LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2) {
        bm.f3(new un6(this, longSparseIntArray, longSparseIntArray2, (byte) 23));
    }

    public final void S4(int i, long j) {
        SharedPreferences.Editor edit = this.a4.edit();
        edit.putInt("chatPendingRequests" + j, i).apply();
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
            cg4.g(e, true);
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

    public final boolean T2(String str) {
        boolean e2;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.s5;
        if (tL_webBrowserSettings != null && str != null) {
            String K0 = bm.K0(str, false);
            if (K0 == null) {
                K0 = bm.K0("//".concat(str), false);
            }
            if (tL_webBrowserSettings.open_external_browser) {
                e2 = !e2(K0, tL_webBrowserSettings.inapp_exceptions);
            } else {
                e2 = e2(K0, tL_webBrowserSettings.external_exceptions);
            }
            if (!e2) {
                return true;
            }
        }
        return false;
    }

    public final void T3(long j, TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants) {
        uo6 uo6Var = new uo6(tL_channels_channelParticipants.participants.size());
        for (int i = 0; i < tL_channels_channelParticipants.participants.size(); i++) {
            TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
            uo6Var.k(bb7.C1(channelParticipant.peer), channelParticipant);
        }
        am7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new iw6(messagesStorage, j, uo6Var, (byte) 10));
        bm.f3(new v71((Object) this, j, (Object) uo6Var, false, (byte) 5));
    }

    public final void T4(boolean z) {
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
        TL_account.setContentSettings setcontentsettings = new TL_account.setContentSettings();
        setcontentsettings.sensitive_enabled = z;
        getConnectionsManager().sendRequest(setcontentsettings, new eh2((byte) 2));
    }

    public final void U(long j, long j2) {
        am7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.J(new sk7(messagesStorage, 0, j, j2, (byte) 5));
        TLRPC.TL_messages_deleteParticipantReactions tL_messages_deleteParticipantReactions = new TLRPC.TL_messages_deleteParticipantReactions();
        tL_messages_deleteParticipantReactions.peer = j1(j);
        tL_messages_deleteParticipantReactions.participant = j1(j2);
        getConnectionsManager().sendRequestTyped(tL_messages_deleteParticipantReactions, new yq0((byte) 0));
    }

    public final ui7 U0(long j) {
        uo6 uo6Var = this.E4;
        ui7 ui7Var = (ui7) uo6Var.f(j);
        if (ui7Var == null) {
            ui7 ui7Var2 = new ui7(this, j);
            uo6Var.k(j, ui7Var2);
            return ui7Var2;
        }
        return ui7Var;
    }

    public final boolean U2() {
        if (!S2()) {
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.s5;
            if (tL_webBrowserSettings == null || tL_webBrowserSettings.display_close_button) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void U3(final TLRPC.messages_Dialogs messages_dialogs, final ArrayList arrayList, final ArrayList arrayList2, final int i, final int i2, final int i3, final int i4, final boolean z, final boolean z2, final boolean z3) {
        Utilities.d.b(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.qf7.run():void");
            }
        });
    }

    public final void U4(long j, int i, ArrayList arrayList, int i2, Boolean bool, ka2 ka2Var, ja2 ja2Var) {
        TLRPC.TL_messages_setChatAvailableReactions tL_messages_setChatAvailableReactions = new TLRPC.TL_messages_setChatAvailableReactions();
        tL_messages_setChatAvailableReactions.peer = j1(-j);
        if (i != 2 && !arrayList.isEmpty()) {
            if (i == 0) {
                tL_messages_setChatAvailableReactions.available_reactions = new TLRPC.TL_chatReactionsAll();
            } else {
                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = new TLRPC.TL_chatReactionsSome();
                tL_messages_setChatAvailableReactions.available_reactions = tL_chatReactionsSome;
                tL_chatReactionsSome.reactions.addAll(arrayList);
            }
        } else {
            tL_messages_setChatAvailableReactions.available_reactions = new TLRPC.TL_chatReactionsNone();
        }
        if (bool != null) {
            tL_messages_setChatAvailableReactions.flags |= 2;
            tL_messages_setChatAvailableReactions.paid_enabled = bool.booleanValue();
        }
        tL_messages_setChatAvailableReactions.flags |= 1;
        tL_messages_setChatAvailableReactions.reactions_limit = i2;
        getConnectionsManager().sendRequest(tL_messages_setChatAvailableReactions, new hu2(this, j, tL_messages_setChatAvailableReactions, ja2Var, ka2Var, (byte) 1));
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
            this.j4.h(-dialog.id);
            return b9c.w[0];
        }
        return i;
    }

    public final void V3(final org.telegram.tgnet.TLRPC.messages_Messages r50, final int r51, long r52, final long r54, final int r56, final int r57, final int r58, final boolean r59, final int r60, final int r61, final int r62, final int r63, final int r64, final int r65, final boolean r66, final int r67, long r68, final int r70, final boolean r71, final int r72, final boolean r73, final boolean r74, final defpackage.a3c r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj7.V3(org.telegram.tgnet.TLRPC$messages_Messages, int, long, long, int, int, int, boolean, int, int, int, int, int, int, boolean, int, long, int, boolean, int, boolean, boolean, a3c):void");
    }

    public final void V4(long j, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar) {
        if (tL_chatBannedRights == null) {
            return;
        }
        TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights = new TLRPC.TL_messages_editChatDefaultBannedRights();
        tL_messages_editChatDefaultBannedRights.peer = j1(-j);
        tL_messages_editChatDefaultBannedRights.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequestTypedAndProcessUpdates(tL_messages_editChatDefaultBannedRights, new tc((byte) 0), new hh7(this, j, eVar, tL_messages_editChatDefaultBannedRights, z));
    }

    public final void W(long r32, int r34, int r35, int r36, boolean r37, org.telegram.tgnet.TLRPC.InputPeer r38, long r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj7.W(long, int, int, int, boolean, org.telegram.tgnet.TLRPC$InputPeer, long):void");
    }

    public final ArrayList W0(int i) {
        ArrayList arrayList = (ArrayList) this.w.get(i);
        if (arrayList == null) {
            return new ArrayList();
        }
        return arrayList;
    }

    public final long W1(int i) {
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

    public final void W2(org.telegram.tgnet.TLRPC.TL_help_appConfig r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj7.W2(org.telegram.tgnet.TLRPC$TL_help_appConfig):void");
    }

    public final void W3(int i, int i2, long j) {
        if (o21.a) {
            dt8.r(j, zu2.n("processNewChannelDifferenceParams pts = ", i, " pts_count = ", i2, " channeldId = "));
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
            if (o21.a) {
                cg4.b("APPLY CHANNEL PTS");
            }
            longSparseIntArray.put(j, i);
            am7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new dk7(messagesStorage, i, j, (byte) 5));
        } else if (i3 != i) {
            LongSparseLongArray longSparseLongArray = this.Q0;
            long j2 = longSparseLongArray.get(j);
            if (!((Boolean) this.S0.g(j, Boolean.FALSE)).booleanValue() && j2 != 0 && Math.abs(System.currentTimeMillis() - j2) > 1500) {
                I0(j);
                return;
            }
            if (o21.a) {
                cg4.b("ADD CHANNEL UPDATE TO QUEUE pts = " + i + " pts_count = " + i2);
            }
            if (j2 == 0) {
                longSparseLongArray.put(j, System.currentTimeMillis());
            }
            TLRPC.Updates updates = new TLRPC.Updates();
            updates.pts = i;
            updates.pts_count = i2;
            updates.chat_id = j;
            uo6 uo6Var = this.P0;
            ArrayList arrayList = (ArrayList) uo6Var.f(j);
            if (arrayList == null) {
                arrayList = jo4.s(uo6Var, j);
            }
            arrayList.add(updates);
        }
    }

    public final void W4(int i, long j) {
        TLRPC.UserFull userFull;
        TLRPC.TL_messages_setHistoryTTL tL_messages_setHistoryTTL = new TLRPC.TL_messages_setHistoryTTL();
        tL_messages_setHistoryTTL.peer = j1(j);
        tL_messages_setHistoryTTL.period = i;
        getConnectionsManager().sendRequest(tL_messages_setHistoryTTL, new xd7(this, (byte) 5));
        TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().T.f(j);
        if (dialog != null) {
            dialog.ttl_period = i;
        }
        am7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new dk7(messagesStorage, i, j, (byte) 1));
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TLRPC.ChatFull chatFull = null;
        if (i2 > 0) {
            userFull = Y1(j);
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
            sv7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(sv7.V, chatFull, 0, bool, bool);
        } else if (userFull != null) {
            getNotificationCenter().k(sv7.G0, Long.valueOf(j), userFull);
        }
    }

    public final void X(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, int i, boolean z, int i2) {
        Y(arrayList, arrayList2, encryptedChat, j, z, i2, false, 0L, null, i);
    }

    public final void X0() {
        am7 messagesStorage = getMessagesStorage();
        messagesStorage.I();
        int i = messagesStorage.r;
        am7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.I();
        int i2 = messagesStorage2.n;
        am7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.I();
        Y0(i, i2, messagesStorage3.s, false);
    }

    public final TLRPC.User X1(Long l) {
        if (l.longValue() == 0) {
            return glc.h(this.currentAccount).f();
        }
        return (TLRPC.User) this.d.get(l);
    }

    public final void X3(int i, int i2, int i3) {
        if (o21.a) {
            o40.q(i3, zu2.n("processNewDifferenceParams seq = -1 pts = ", i, " date = ", i2, " pts_count = "));
        }
        if (i != -1) {
            am7 messagesStorage = getMessagesStorage();
            messagesStorage.I();
            if (messagesStorage.r + i3 == i) {
                if (o21.a) {
                    cg4.b("APPLY PTS");
                }
                getMessagesStorage().N1(i);
                am7 messagesStorage2 = getMessagesStorage();
                am7 messagesStorage3 = getMessagesStorage();
                messagesStorage3.I();
                int i4 = messagesStorage3.w;
                am7 messagesStorage4 = getMessagesStorage();
                messagesStorage4.I();
                int i5 = messagesStorage4.r;
                am7 messagesStorage5 = getMessagesStorage();
                messagesStorage5.I();
                int i6 = messagesStorage5.n;
                am7 messagesStorage6 = getMessagesStorage();
                messagesStorage6.I();
                messagesStorage2.E1(i4, i5, i6, messagesStorage6.s);
                return;
            }
            am7 messagesStorage7 = getMessagesStorage();
            messagesStorage7.I();
            if (messagesStorage7.r != i) {
                if (!this.a2 && this.b1 != 0 && Math.abs(System.currentTimeMillis() - this.b1) > 1500) {
                    X0();
                    return;
                }
                if (o21.a) {
                    cg4.b("ADD UPDATE TO QUEUE pts = " + i + " pts_count = " + i3);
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

    public final void X4(ri7 ri7Var, boolean z) {
        if (ri7Var != null) {
            Integer valueOf = Integer.valueOf(ri7Var.a);
            HashSet hashSet = this.q4;
            if (z != hashSet.contains(valueOf)) {
                int i = ri7Var.a;
                if (z) {
                    hashSet.add(Integer.valueOf(i));
                } else {
                    hashSet.remove(Integer.valueOf(i));
                }
                L4();
                i5(null);
                getNotificationCenter().k(sv7.Q2, Integer.valueOf(ri7Var.a));
            }
        }
    }

    public final void Y(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, boolean z, int i, boolean z2, long j2, TLObject tLObject, int i2) {
        Z(arrayList, arrayList2, encryptedChat, j, z, i, z2, j2, tLObject, i2, false, 0);
    }

    public final void Y0(int i, int i2, int i3, boolean z) {
        l4(hoa.e, hoa.f);
        am7 messagesStorage = getMessagesStorage();
        messagesStorage.I();
        if (messagesStorage.r == 0) {
            if (!this.c2) {
                this.c2 = true;
                getConnectionsManager().sendRequest(new TLRPC.TL_updates_getState(), new xd7(this, (byte) 21));
            }
        } else if (!z && this.a2) {
        } else {
            this.a2 = true;
            TLRPC.TL_updates_getDifference tL_updates_getDifference = new TLRPC.TL_updates_getDifference();
            tL_updates_getDifference.pts = i;
            tL_updates_getDifference.date = i2;
            tL_updates_getDifference.qts = i3;
            if (this.b2) {
                tL_updates_getDifference.flags |= 1;
                if (a.n()) {
                    tL_updates_getDifference.pts_total_limit = 5000;
                } else {
                    tL_updates_getDifference.pts_total_limit = 1000;
                }
                this.b2 = false;
            }
            if (tL_updates_getDifference.date == 0) {
                tL_updates_getDifference.date = getConnectionsManager().getCurrentTime();
            }
            if (o21.a) {
                StringBuilder n = zu2.n("start getDifference with date = ", i2, " pts = ", i, " qts = ");
                n.append(i3);
                cg4.b(n.toString());
                cg4.b("getDifference: isUpdating = true");
            }
            getConnectionsManager().setIsUpdating(true);
            getConnectionsManager().sendRequest(tL_updates_getDifference, new au6(this, i2, i3, (byte) 1));
        }
    }

    public final TLRPC.UserFull Y1(long j) {
        return (TLRPC.UserFull) this.d1.f(j);
    }

    public final void Y2(int r62, java.util.ArrayList r63, java.util.ArrayList r64, java.util.ArrayList r65, java.util.ArrayList r66, defpackage.uo6 r67, int r68, org.telegram.messenger.support.LongSparseIntArray r69, defpackage.uo6 r70, defpackage.uo6 r71, java.util.ArrayList r72, defpackage.uo6 r73, defpackage.uo6 r74, defpackage.n74 r75, defpackage.uo6 r76, boolean r77, java.util.ArrayList r78, java.util.ArrayList r79, defpackage.uo6 r80, defpackage.uo6 r81, defpackage.uo6 r82, java.util.ArrayList r83) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj7.Y2(int, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, uo6, int, org.telegram.messenger.support.LongSparseIntArray, uo6, uo6, java.util.ArrayList, uo6, uo6, n74, uo6, boolean, java.util.ArrayList, java.util.ArrayList, uo6, uo6, uo6, java.util.ArrayList):void");
    }

    public final boolean Y3(java.util.ArrayList r96, final java.util.ArrayList r97, final java.util.ArrayList r98, boolean r99, final int r100) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj7.Y3(java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, boolean, int):boolean");
    }

    public final void Y4(long j, long j2) {
        this.a4.edit().putLong(e37.n(j, "forumlasttopic"), j2).apply();
    }

    public final void Z(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, boolean z, int i, boolean z2, long j2, TLObject tLObject, int i2, boolean z3, int i3) {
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
        TLRPC.TL_messages_deleteMessages tL_messages_deleteMessages;
        boolean z8;
        NativeByteBuffer nativeByteBuffer4;
        NativeByteBuffer nativeByteBuffer5;
        long A2;
        TLRPC.TL_channels_deleteMessages tL_channels_deleteMessages;
        boolean z9;
        NativeByteBuffer nativeByteBuffer6;
        NativeByteBuffer nativeByteBuffer7;
        long A3;
        TLRPC.TL_messages_deleteQuickReplyMessages tL_messages_deleteQuickReplyMessages;
        boolean z10;
        NativeByteBuffer nativeByteBuffer8;
        NativeByteBuffer nativeByteBuffer9;
        boolean z11;
        long A4;
        TLRPC.TL_messages_deleteScheduledMessages tL_messages_deleteScheduledMessages;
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
                if (j6 != 0 && si3.y(j6)) {
                    TLRPC.Chat M0 = M0(Long.valueOf(-j6));
                    if (bf2.T(M0)) {
                        j5 = M0.id;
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
                        ea9 f = ea9.f(this.currentAccount);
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
                                    da9 da9Var = (da9) arrayList5.get(i7);
                                    c2 = c3;
                                    if (da9Var.h.contains(num2)) {
                                        da9Var.h.remove(num2);
                                        if (da9Var.a() <= 0) {
                                            arrayList5.remove(da9Var);
                                        }
                                        sv7.f(f.a).k(sv7.H1, new Object[0]);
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
                                bb7 bb7Var = (bb7) this.X.get(((Integer) arrayList.get(i8)).intValue());
                                if (bb7Var != null) {
                                    bb7Var.Z = true;
                                }
                            }
                        } else {
                            t3(arrayList, j);
                        }
                        i4 = i2;
                        getMessagesStorage().S0(j, arrayList, true, z, 0, i4);
                        j6 = j;
                        j3 = j4;
                        getMessagesStorage().W1(j6, j3, arrayList, null);
                        sv7 notificationCenter = getNotificationCenter();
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
                        notificationCenter.k(sv7.v, objArr);
                    }
                }
                j3 = j4;
                sv7 notificationCenter2 = getNotificationCenter();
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
                notificationCenter2.k(sv7.v, objArr2);
            } else {
                i4 = i2;
                b = 3;
                if (tLObject instanceof TLRPC.TL_channels_deleteMessages) {
                    j3 = ((TLRPC.TL_channels_deleteMessages) tLObject).channel.channel_id;
                } else {
                    j3 = 0;
                }
                arrayList3 = null;
            }
            if (!z2) {
                if (z4) {
                    if (tLObject instanceof TLRPC.TL_messages_deleteScheduledMessages) {
                        tL_messages_deleteScheduledMessages = (TLRPC.TL_messages_deleteScheduledMessages) tLObject;
                        A4 = j2;
                        b2 = 1;
                    } else {
                        TLRPC.TL_messages_deleteScheduledMessages tL_messages_deleteScheduledMessages2 = new TLRPC.TL_messages_deleteScheduledMessages();
                        tL_messages_deleteScheduledMessages2.id = arrayList3;
                        tL_messages_deleteScheduledMessages2.peer = j1(j6);
                        try {
                            nativeByteBuffer9 = new NativeByteBuffer(tL_messages_deleteScheduledMessages2.getObjectSize() + 12);
                        } catch (Exception e) {
                            e = e;
                            z10 = true;
                            nativeByteBuffer8 = null;
                        }
                        try {
                            nativeByteBuffer9.writeInt32(24);
                            nativeByteBuffer9.writeInt64(j6);
                            tL_messages_deleteScheduledMessages2.serializeToStream(nativeByteBuffer9);
                            z11 = true;
                        } catch (Exception e2) {
                            e = e2;
                            nativeByteBuffer8 = nativeByteBuffer9;
                            z10 = true;
                            cg4.g(e, z10);
                            nativeByteBuffer9 = nativeByteBuffer8;
                            z11 = z10;
                            A4 = getMessagesStorage().A(nativeByteBuffer9);
                            tL_messages_deleteScheduledMessages = tL_messages_deleteScheduledMessages2;
                            b2 = z11;
                            getConnectionsManager().sendRequest(tL_messages_deleteScheduledMessages, new ud7(this, A4, b2));
                        }
                        A4 = getMessagesStorage().A(nativeByteBuffer9);
                        tL_messages_deleteScheduledMessages = tL_messages_deleteScheduledMessages2;
                        b2 = z11;
                    }
                    getConnectionsManager().sendRequest(tL_messages_deleteScheduledMessages, new ud7(this, A4, b2));
                } else if (z6) {
                    if (tLObject instanceof TLRPC.TL_messages_deleteQuickReplyMessages) {
                        tL_messages_deleteQuickReplyMessages = (TLRPC.TL_messages_deleteQuickReplyMessages) tLObject;
                        A3 = j2;
                    } else {
                        TLRPC.TL_messages_deleteQuickReplyMessages tL_messages_deleteQuickReplyMessages2 = new TLRPC.TL_messages_deleteQuickReplyMessages();
                        tL_messages_deleteQuickReplyMessages2.id = arrayList3;
                        tL_messages_deleteQuickReplyMessages2.shortcut_id = i4;
                        try {
                            nativeByteBuffer7 = new NativeByteBuffer(tL_messages_deleteQuickReplyMessages2.getObjectSize() + 16);
                        } catch (Exception e3) {
                            e = e3;
                            z9 = true;
                            nativeByteBuffer6 = null;
                        }
                        try {
                            nativeByteBuffer7.writeInt32(103);
                            nativeByteBuffer7.writeInt64(j6);
                            nativeByteBuffer7.writeInt32(i4);
                            tL_messages_deleteQuickReplyMessages2.serializeToStream(nativeByteBuffer7);
                        } catch (Exception e4) {
                            e = e4;
                            nativeByteBuffer6 = nativeByteBuffer7;
                            z9 = true;
                            cg4.g(e, z9);
                            nativeByteBuffer7 = nativeByteBuffer6;
                            A3 = getMessagesStorage().A(nativeByteBuffer7);
                            tL_messages_deleteQuickReplyMessages = tL_messages_deleteQuickReplyMessages2;
                            getConnectionsManager().sendRequest(tL_messages_deleteQuickReplyMessages, new ud7(this, A3, (byte) 2));
                        }
                        A3 = getMessagesStorage().A(nativeByteBuffer7);
                        tL_messages_deleteQuickReplyMessages = tL_messages_deleteQuickReplyMessages2;
                    }
                    getConnectionsManager().sendRequest(tL_messages_deleteQuickReplyMessages, new ud7(this, A3, (byte) 2));
                } else if (j3 != 0) {
                    if (tLObject != null) {
                        tL_channels_deleteMessages = (TLRPC.TL_channels_deleteMessages) tLObject;
                        A2 = j2;
                    } else {
                        TLRPC.TL_channels_deleteMessages tL_channels_deleteMessages2 = new TLRPC.TL_channels_deleteMessages();
                        tL_channels_deleteMessages2.id = arrayList3;
                        tL_channels_deleteMessages2.channel = h1(j3);
                        try {
                            nativeByteBuffer5 = new NativeByteBuffer(tL_channels_deleteMessages2.getObjectSize() + 12);
                        } catch (Exception e5) {
                            e = e5;
                            z8 = true;
                            nativeByteBuffer4 = null;
                        }
                        try {
                            nativeByteBuffer5.writeInt32(24);
                            nativeByteBuffer5.writeInt64(j6);
                            tL_channels_deleteMessages2.serializeToStream(nativeByteBuffer5);
                        } catch (Exception e6) {
                            e = e6;
                            nativeByteBuffer4 = nativeByteBuffer5;
                            z8 = true;
                            cg4.g(e, z8);
                            nativeByteBuffer5 = nativeByteBuffer4;
                            A2 = getMessagesStorage().A(nativeByteBuffer5);
                            tL_channels_deleteMessages = tL_channels_deleteMessages2;
                            getConnectionsManager().sendRequest(tL_channels_deleteMessages, new le7(this, j3, A2, (byte) 0));
                        }
                        A2 = getMessagesStorage().A(nativeByteBuffer5);
                        tL_channels_deleteMessages = tL_channels_deleteMessages2;
                    }
                    getConnectionsManager().sendRequest(tL_channels_deleteMessages, new le7(this, j3, A2, (byte) 0));
                } else {
                    if (arrayList2 != null && encryptedChat != null && !arrayList2.isEmpty()) {
                        nativeByteBuffer = null;
                        getSecretChatHelper().t(encryptedChat, arrayList2, null);
                    } else {
                        nativeByteBuffer = null;
                    }
                    if (tLObject instanceof TLRPC.TL_messages_deleteMessages) {
                        tL_messages_deleteMessages = (TLRPC.TL_messages_deleteMessages) tLObject;
                        A = j2;
                    } else {
                        TLRPC.TL_messages_deleteMessages tL_messages_deleteMessages2 = new TLRPC.TL_messages_deleteMessages();
                        tL_messages_deleteMessages2.id = arrayList3;
                        tL_messages_deleteMessages2.revoke = z;
                        try {
                            nativeByteBuffer3 = new NativeByteBuffer(tL_messages_deleteMessages2.getObjectSize() + 12);
                        } catch (Exception e7) {
                            e = e7;
                            nativeByteBuffer2 = nativeByteBuffer;
                        }
                        try {
                            nativeByteBuffer3.writeInt32(24);
                            nativeByteBuffer3.writeInt64(j6);
                            tL_messages_deleteMessages2.serializeToStream(nativeByteBuffer3);
                        } catch (Exception e8) {
                            e = e8;
                            nativeByteBuffer2 = nativeByteBuffer3;
                            cg4.g(e, true);
                            nativeByteBuffer3 = nativeByteBuffer2;
                            A = getMessagesStorage().A(nativeByteBuffer3);
                            tL_messages_deleteMessages = tL_messages_deleteMessages2;
                            getConnectionsManager().sendRequest(tL_messages_deleteMessages, new ud7(this, A, b));
                        }
                        A = getMessagesStorage().A(nativeByteBuffer3);
                        tL_messages_deleteMessages = tL_messages_deleteMessages2;
                    }
                    getConnectionsManager().sendRequest(tL_messages_deleteMessages, new ud7(this, A, b));
                }
            }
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

    public final int Z2(final long j, final long j2, final boolean z, boolean z2, final smc smcVar) {
        TL_communities.TL_communities_togglePeerLink tL_communities_togglePeerLink = new TL_communities.TL_communities_togglePeerLink();
        tL_communities_togglePeerLink.community = h1(j2);
        tL_communities_togglePeerLink.peer = j1(j);
        tL_communities_togglePeerLink.deleted = z;
        tL_communities_togglePeerLink.visible = !z2;
        tL_communities_togglePeerLink.hidden = z2;
        return getConnectionsManager().sendRequestTyped(tL_communities_togglePeerLink, new tc((byte) 0), new smc() {
            @Override
            public final void a(Object obj, Object obj2) {
                TLRPC.Chat M0;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                mj7 mj7Var = mj7.this;
                long j3 = j;
                smc smcVar2 = smcVar;
                if (tL_error != null && TextUtils.equals("CHANNEL_ALREADY_LINKED", tL_error.text) && (M0 = mj7Var.M0(Long.valueOf(-j3))) != null) {
                    mj7Var.Z2(j3, M0.linked_community_id, true, false, smcVar2);
                    return;
                }
                boolean z3 = bool instanceof TLRPC.TL_boolTrue;
                long j4 = j2;
                if (z3) {
                    long j5 = 0;
                    int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                    boolean z4 = z;
                    if (i > 0) {
                        TLRPC.User X1 = mj7Var.X1(Long.valueOf(j3));
                        if (X1 != null) {
                            if (!z4) {
                                j5 = j4;
                            }
                            X1.linked_community_id = j5;
                            X1.flags2 = l4e.b(X1.flags2, 2097152, !z4);
                        }
                    } else {
                        TLRPC.Chat M02 = mj7Var.M0(Long.valueOf(-j3));
                        if (M02 != null) {
                            if (!z4) {
                                j5 = j4;
                            }
                            M02.linked_community_id = j5;
                            M02.flags2 = l4e.b(M02.flags2, 1048576, !z4);
                        }
                    }
                }
                mj7Var.e3(0, j4, true);
                smcVar2.a(bool, tL_error);
            }
        });
    }

    public final void Z3(org.telegram.tgnet.TLRPC.Updates r37, boolean r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj7.Z3(org.telegram.tgnet.TLRPC$Updates, boolean):void");
    }

    public final void Z4(long j, boolean z, boolean z2) {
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
                        ((bb7) sparseArray.valueAt(i)).v0 = false;
                    }
                }
            }
        }
        Utilities.d.b(new kn1(this, z, z2, j, (byte) 3));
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
            i5(null);
        }
        getNotificationCenter().k(sv7.r, Boolean.TRUE);
    }

    public final void a0(long j, long j2, ArrayList arrayList) {
        getMessagesStorage().a.b(new ge7(this, arrayList, j2, j));
    }

    public final TLRPC.EncryptedChat a1(Integer num) {
        return (TLRPC.EncryptedChat) this.c.get(num);
    }

    public final slc a2() {
        slc slcVar = this.N2;
        if (slcVar == null) {
            slc slcVar2 = new slc(this.currentAccount);
            this.N2 = slcVar2;
            return slcVar2;
        }
        return slcVar;
    }

    public final void a3(boolean z) {
        bm.r(this.B4);
        hi7 hi7Var = this.O2;
        if (z) {
            hi7Var.d(this.currentAccount, 0);
        }
        hi7Var.c(this.currentAccount, 0, new bi7(this, (byte) 1));
    }

    public final void a4(int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj7.a4(int, int):void");
    }

    public final void a5(long j, boolean z, boolean z2) {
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

    public final int b(int i, int i2, long j) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Long.valueOf(j));
        return c(arrayList, i, i2, null, 0L);
    }

    public final void b0(long j, long j2, int i, int i2, boolean z, oo1 oo1Var) {
        TLRPC.TL_messages_deleteHistory tL_messages_deleteHistory = new TLRPC.TL_messages_deleteHistory();
        tL_messages_deleteHistory.peer = j1(j);
        tL_messages_deleteHistory.flags = 12;
        tL_messages_deleteHistory.min_date = i;
        tL_messages_deleteHistory.max_date = i2;
        tL_messages_deleteHistory.revoke = z;
        getConnectionsManager().sendRequest(tL_messages_deleteHistory, new rh7(this, j, i, i2, j2, z, oo1Var));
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
        am7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.a.b(new sg7(messagesStorage, i, arrayList, countDownLatch, (byte) 26));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            cg4.g(e, true);
        }
        if (arrayList.size() == 2) {
            TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) arrayList.get(0);
            g4(encryptedChat2, false);
            j4((TLRPC.User) arrayList.get(1), true, false);
            return encryptedChat2;
        }
        return encryptedChat;
    }

    public final TLObject b2(long j) {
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

    public final void b3(long j, boolean z) {
        LongSparseIntArray longSparseIntArray = this.t1;
        if ((SystemClock.elapsedRealtime() / 1000) - longSparseIntArray.get(j) < 60) {
            return;
        }
        longSparseIntArray.put(j, (int) (SystemClock.elapsedRealtime() / 1000));
        if (z) {
            am7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new cl7(messagesStorage, j, (byte) 6));
            return;
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = h1(j);
        tL_channels_getParticipants.limit = 100;
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        getConnectionsManager().sendRequest(tL_channels_getParticipants, new ud7(this, j, (byte) 0));
    }

    public final void b4(TLRPC.Chat chat, boolean z) {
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
                y5(-chat.id, chat.emoji_status);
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
                            LruCache lruCache = a2().b;
                            String str = chat2.username;
                            if (str != null && !TextUtils.equals(str, chat.username)) {
                                lruCache.remove(chat2.username);
                                String str2 = chat.username;
                                if (str2 != null) {
                                    lruCache.put(str2, new rlc(-chat.id));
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
                                getNotificationCenter().k(sv7.w5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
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
                                bm.f3(new gf7(this, chat, (byte) 2));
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
                    bm.f3(new gf7(this, chat, (byte) 3));
                }
                if (chat2 != null && chat2.collapsed_in_dialogs != chat.collapsed_in_dialogs) {
                    bm.f3(new gf7(this, chat, (byte) 4));
                }
                if (chat instanceof TLRPC.TL_community) {
                    long j2 = chat.id;
                    if (N0(j2) == null) {
                        getMessagesStorage().H0(j2, false, null, false, false, 0);
                        e3(0, j2, false);
                    }
                }
            }
        }
    }

    public final void b5(long j, TLRPC.User user, TLRPC.Chat chat, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar, i41 i41Var) {
        if ((user == null && chat == null) || tL_chatBannedRights == null) {
            return;
        }
        TLRPC.TL_channels_editBanned tL_channels_editBanned = new TLRPC.TL_channels_editBanned();
        tL_channels_editBanned.channel = h1(j);
        if (user != null) {
            tL_channels_editBanned.participant = n1(user);
        } else {
            tL_channels_editBanned.participant = l1(chat);
        }
        tL_channels_editBanned.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequest(tL_channels_editBanned, new vc5(this, j, i41Var, eVar, tL_channels_editBanned, z));
    }

    public final int c(java.util.ArrayList r23, int r24, int r25, java.util.ArrayList r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj7.c(java.util.ArrayList, int, int, java.util.ArrayList, long):int");
    }

    public final void c0(final long j, TLRPC.InputPeer inputPeer, boolean z, final rg1 rg1Var) {
        final boolean z2;
        TLRPC.TL_messages_deleteChatUser tL_messages_deleteChatUser;
        TLRPC.Chat M0 = M0(Long.valueOf(j));
        if ((inputPeer instanceof TLRPC.TL_inputPeerUser) && tlc.D(getMessagesController().X1(Long.valueOf(inputPeer.user_id)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        final boolean T = bf2.T(M0);
        if (T) {
            if (z2) {
                boolean z3 = M0.creator;
                TLRPC.TL_channels_leaveChannel tL_channels_leaveChannel = new TLRPC.TL_channels_leaveChannel();
                tL_channels_leaveChannel.channel = i1(M0);
                tL_messages_deleteChatUser = tL_channels_leaveChannel;
            } else {
                TLRPC.TL_channels_editBanned tL_channels_editBanned = new TLRPC.TL_channels_editBanned();
                tL_channels_editBanned.channel = i1(M0);
                tL_channels_editBanned.participant = inputPeer;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = new TLRPC.TL_chatBannedRights();
                tL_channels_editBanned.banned_rights = tL_chatBannedRights;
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
                tL_messages_deleteChatUser = tL_channels_editBanned;
            }
        } else {
            TLRPC.TL_messages_deleteChatUser tL_messages_deleteChatUser2 = new TLRPC.TL_messages_deleteChatUser();
            tL_messages_deleteChatUser2.chat_id = j;
            tL_messages_deleteChatUser2.user_id = p1(inputPeer);
            tL_messages_deleteChatUser2.revoke_history = true;
            tL_messages_deleteChatUser = tL_messages_deleteChatUser2;
        }
        if (z2) {
            V(0, -j, z);
        }
        getConnectionsManager().sendRequest(tL_messages_deleteChatUser, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                if (tL_error == null) {
                    mj7 mj7Var = mj7.this;
                    mj7Var.Z3((TLRPC.Updates) tLObject, false);
                    if (T && !z2) {
                        bm.g3(new je7(mj7Var, j, (byte) 22), 1000L);
                    }
                    rg1 rg1Var2 = rg1Var;
                    if (rg1Var2 != null) {
                        bm.f3(rg1Var2);
                    }
                }
            }
        }, 64);
    }

    public final String c1(long j) {
        if (j > 0) {
            TLRPC.User X1 = X1(Long.valueOf(j));
            if (X1 != null) {
                return by2.m(0, X1.first_name, X1.last_name);
            }
            return null;
        }
        TLRPC.Chat M0 = M0(Long.valueOf(-j));
        if (M0 != null) {
            return M0.title;
        }
        return null;
    }

    public final TLObject c2(String str) {
        if (str != null && str.length() != 0) {
            return (TLObject) this.e.get(str.toLowerCase());
        }
        return null;
    }

    public final void c3(Long l, d24 d24Var, int i) {
        HashSet hashSet = this.p1;
        if (d24Var == null && (hashSet.contains(l) || this.q1.contains(l))) {
            return;
        }
        hashSet.add(l);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        l.getClass();
        tL_channels_getParticipants.channel = i1(M0(l));
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = i;
        getConnectionsManager().sendRequest(tL_channels_getParticipants, new xc5(this, l, d24Var, (byte) 19));
    }

    public final void c4(TLRPC.ChatFull chatFull) {
        this.e1.k(chatFull.id, chatFull);
        this.l4.N(-chatFull.id);
    }

    public final void c5(boolean z) {
        if (this.S3 != z) {
            SharedPreferences.Editor edit = this.a4.edit();
            this.S3 = z;
            edit.putBoolean("savedViewAsChats", z).apply();
        }
    }

    public final void d(int i, TLRPC.Dialog dialog) {
        int i2;
        if (D2(dialog.id)) {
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

    public final void d3(int i, int i2, int i3, boolean z, oe7 oe7Var) {
        long j;
        TLRPC.InputPeer tL_inputPeerChat;
        int i4;
        uo6 uo6Var;
        int m;
        SparseBooleanArray sparseBooleanArray = this.V1;
        if (!sparseBooleanArray.get(i) && !this.g2) {
            boolean z2 = true;
            sparseBooleanArray.put(i, true);
            int i5 = sv7.r;
            getNotificationCenter().k(i5, new Object[0]);
            if (o21.a) {
                StringBuilder n = zu2.n("folderId = ", i, " load cacheOffset = ", i2, " count = ");
                n.append(i3);
                n.append(" cache = ");
                n.append(z);
                cg4.b(n.toString());
            }
            long[] jArr = null;
            if (z) {
                am7 messagesStorage = getMessagesStorage();
                if (i2 == 0) {
                    i4 = 0;
                } else {
                    i4 = this.U1.get(i, 0);
                }
                z2 = (i == 0 && i2 == 0) ? false : false;
                if (z2 && (m = (uo6Var = messagesStorage.getMediaDataController().u1).m()) > 0) {
                    jArr = new long[m];
                    for (int i6 = 0; i6 < m; i6++) {
                        if (((uo6) uo6Var.n(i6)).f(0L) != null) {
                            jArr[i6] = uo6Var.j(i6);
                        }
                    }
                }
                messagesStorage.a.b(new zj7(messagesStorage, i, i4, i3, jArr, z2));
                return;
            }
            TLRPC.TL_messages_getDialogs tL_messages_getDialogs = new TLRPC.TL_messages_getDialogs();
            tL_messages_getDialogs.limit = i3;
            tL_messages_getDialogs.exclude_pinned = true;
            if (i != 0) {
                tL_messages_getDialogs.flags |= 2;
                tL_messages_getDialogs.folder_id = i;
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
                tL_messages_getDialogs.offset_id = i7;
                tL_messages_getDialogs.offset_date = (int) g[1];
                if (i7 == 0) {
                    tL_messages_getDialogs.offset_peer = new TLRPC.TL_inputPeerEmpty();
                } else {
                    if (g[4] != 0) {
                        tL_inputPeerChat = new TLRPC.TL_inputPeerChannel();
                        tL_messages_getDialogs.offset_peer = tL_inputPeerChat;
                        tL_inputPeerChat.channel_id = g[4];
                    } else if (g[2] != 0) {
                        TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                        tL_messages_getDialogs.offset_peer = tL_inputPeerUser;
                        tL_inputPeerUser.user_id = g[2];
                        tL_inputPeerChat = tL_inputPeerUser;
                    } else {
                        tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
                        tL_messages_getDialogs.offset_peer = tL_inputPeerChat;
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
                        if (!dialog.pinned && !si3.B(dialog.id) && dialog.top_message > 0) {
                            ArrayList arrayList = (ArrayList) this.U.f(dialog.id);
                            bb7 bb7Var = null;
                            if (arrayList != null) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    bb7 bb7Var2 = (bb7) arrayList.get(i8);
                                    if (bb7Var2 != null && (bb7Var == null || bb7Var2.f1() > bb7Var.f1())) {
                                        bb7Var = (bb7) arrayList.get(i8);
                                    }
                                }
                            }
                            if (bb7Var != null && bb7Var.f1() > 0) {
                                TLRPC.Message message = bb7Var.k;
                                tL_messages_getDialogs.offset_date = message.date;
                                tL_messages_getDialogs.offset_id = message.id;
                                TLRPC.Peer peer = message.peer_id;
                                long j3 = peer.channel_id;
                                if (j3 == 0) {
                                    j3 = peer.chat_id;
                                    if (j3 == 0) {
                                        j = peer.user_id;
                                        tL_messages_getDialogs.offset_peer = j1(j);
                                    }
                                }
                                j = -j3;
                                tL_messages_getDialogs.offset_peer = j1(j);
                            }
                        }
                        size--;
                    } else {
                        tL_messages_getDialogs.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        break;
                    }
                }
            }
            getConnectionsManager().sendRequest(tL_messages_getDialogs, new zf7(this, i, i3, oe7Var, (byte) 0));
        }
    }

    public final void d4(ArrayList arrayList, boolean z) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                b4((TLRPC.Chat) arrayList.get(i), z);
            }
        }
    }

    public final void d5(int i, long j) {
        if (i == 0) {
            this.a1 = j;
        } else if (i == 1) {
            this.b1 = j;
        } else if (i == 2) {
            this.c1 = j;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bb7 bb7Var;
        dyb dybVar;
        TLRPC.InputFile inputFile;
        cyb cybVar;
        TLRPC.InputFile inputFile2;
        TLRPC.TL_theme tL_theme;
        TLRPC.TL_inputThemeSettings tL_inputThemeSettings;
        mj7 mj7Var = this;
        int i3 = sv7.W1;
        HashMap hashMap = mj7Var.K2;
        TLRPC.BaseTheme baseTheme = null;
        if (i == i3) {
            String str = (String) objArr[0];
            TLRPC.InputFile inputFile3 = (TLRPC.InputFile) objArr[1];
            String str2 = mj7Var.I2;
            if (str2 != null && str2.equals(str)) {
                TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto = new TLRPC.TL_photos_uploadProfilePhoto();
                tL_photos_uploadProfilePhoto.file = inputFile3;
                tL_photos_uploadProfilePhoto.flags |= 1;
                mj7Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new xd7(mj7Var, (byte) 2));
            } else {
                String str3 = mj7Var.L2;
                if (str3 != null && str3.equals(str)) {
                    TL_account.uploadWallPaper uploadwallpaper = new TL_account.uploadWallPaper();
                    uploadwallpaper.file = inputFile3;
                    uploadwallpaper.mime_type = "image/jpeg";
                    zxb zxbVar = mj7Var.M2;
                    String str4 = mj7Var.L2;
                    TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                    tL_wallPaperSettings.blur = zxbVar.i;
                    tL_wallPaperSettings.motion = zxbVar.j;
                    uploadwallpaper.settings = tL_wallPaperSettings;
                    zxb zxbVar2 = mj7Var.M2;
                    zxbVar2.r = 1.0f;
                    zxbVar2.s = new ArrayList();
                    mj7Var.M2.s.add(Integer.valueOf(mj7Var.getConnectionsManager().sendRequest(uploadwallpaper, new jv0((Object) mj7Var, (Object) zxbVar, (Object) tL_wallPaperSettings, str4, (byte) 10))));
                } else {
                    Object obj = hashMap.get(str);
                    if (obj instanceof dyb) {
                        dybVar = (dyb) obj;
                        if (str.equals(dybVar.I)) {
                            dybVar.K = inputFile3;
                            dybVar.I = null;
                        } else if (str.equals(dybVar.J)) {
                            dybVar.L = inputFile3;
                            dybVar.J = null;
                        }
                        inputFile = dybVar.K;
                        inputFile2 = dybVar.L;
                        cybVar = null;
                    } else if (obj instanceof cyb) {
                        cyb cybVar2 = (cyb) obj;
                        if (str.equals(cybVar2.u)) {
                            cybVar2.w = inputFile3;
                            cybVar2.u = null;
                        } else if (str.equals(cybVar2.v)) {
                            cybVar2.x = inputFile3;
                            cybVar2.v = null;
                        }
                        dyb dybVar2 = cybVar2.b;
                        TLRPC.InputFile inputFile4 = cybVar2.w;
                        inputFile2 = cybVar2.x;
                        cybVar = cybVar2;
                        dybVar = dybVar2;
                        inputFile = inputFile4;
                    } else {
                        dybVar = null;
                        inputFile = null;
                        cybVar = null;
                        inputFile2 = null;
                    }
                    hashMap.remove(str);
                    if (inputFile2 != null && inputFile != null) {
                        new File(str);
                        TL_account.uploadTheme uploadtheme = new TL_account.uploadTheme();
                        uploadtheme.mime_type = "application/x-tgtheme-android";
                        uploadtheme.file_name = "theme.attheme";
                        uploadtheme.file = inputFile2;
                        inputFile2.name = "theme.attheme";
                        uploadtheme.thumb = inputFile;
                        inputFile.name = "theme-preview.jpg";
                        uploadtheme.flags |= 1;
                        if (cybVar != null) {
                            cybVar.x = null;
                            cybVar.w = null;
                            tL_theme = cybVar.r;
                            TLRPC.TL_inputThemeSettings tL_inputThemeSettings2 = new TLRPC.TL_inputThemeSettings();
                            String str5 = dybVar.a;
                            int i4 = eyb.a;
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
                            tL_inputThemeSettings2.accent_color = cybVar.c;
                            int i5 = cybVar.d;
                            if (i5 != 0) {
                                tL_inputThemeSettings2.flags |= 8;
                                tL_inputThemeSettings2.outbox_accent_color = i5;
                            }
                            int i6 = cybVar.e;
                            if (i6 != 0) {
                                tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i6));
                                tL_inputThemeSettings2.flags |= 1;
                                int i7 = cybVar.f;
                                if (i7 != 0) {
                                    tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i7));
                                    int i8 = cybVar.g;
                                    if (i8 != 0) {
                                        tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i8));
                                        int i9 = cybVar.h;
                                        if (i9 != 0) {
                                            tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i9));
                                        }
                                    }
                                }
                                tL_inputThemeSettings2.message_colors_animated = cybVar.i;
                            }
                            tL_inputThemeSettings2.flags |= 2;
                            tL_inputThemeSettings2.wallpaper_settings = new TLRPC.TL_wallPaperSettings();
                            if (!TextUtils.isEmpty(cybVar.o)) {
                                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                                tL_inputWallPaperSlug.slug = cybVar.o;
                                tL_inputThemeSettings2.wallpaper = tL_inputWallPaperSlug;
                                TLRPC.WallPaperSettings wallPaperSettings = tL_inputThemeSettings2.wallpaper_settings;
                                wallPaperSettings.intensity = (int) (cybVar.p * 100.0f);
                                wallPaperSettings.flags |= 8;
                            } else {
                                TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile = new TLRPC.TL_inputWallPaperNoFile();
                                tL_inputWallPaperNoFile.id = 0L;
                                tL_inputThemeSettings2.wallpaper = tL_inputWallPaperNoFile;
                            }
                            TLRPC.WallPaperSettings wallPaperSettings2 = tL_inputThemeSettings2.wallpaper_settings;
                            wallPaperSettings2.motion = cybVar.q;
                            long j = cybVar.j;
                            if (j != 0) {
                                wallPaperSettings2.background_color = (int) j;
                                wallPaperSettings2.flags |= 1;
                            }
                            long j2 = cybVar.k;
                            if (j2 != 0) {
                                wallPaperSettings2.second_background_color = (int) j2;
                                wallPaperSettings2.flags |= 16;
                                wallPaperSettings2.rotation = bm.t1(cybVar.n, true);
                            }
                            long j3 = cybVar.l;
                            if (j3 != 0) {
                                TLRPC.WallPaperSettings wallPaperSettings3 = tL_inputThemeSettings2.wallpaper_settings;
                                wallPaperSettings3.third_background_color = (int) j3;
                                wallPaperSettings3.flags |= 32;
                            }
                            long j4 = cybVar.m;
                            if (j4 != 0) {
                                TLRPC.WallPaperSettings wallPaperSettings4 = tL_inputThemeSettings2.wallpaper_settings;
                                wallPaperSettings4.fourth_background_color = (int) j4;
                                wallPaperSettings4.flags |= 64;
                            }
                            tL_inputThemeSettings = tL_inputThemeSettings2;
                        } else {
                            dybVar.L = null;
                            dybVar.K = null;
                            tL_theme = dybVar.G;
                            tL_inputThemeSettings = null;
                        }
                        dyb dybVar3 = dybVar;
                        mj7Var = this;
                        getConnectionsManager().sendRequest(uploadtheme, new ro0(mj7Var, (Object) tL_theme, (Object) dybVar3, (Object) tL_inputThemeSettings, (Object) cybVar, (byte) 10));
                    }
                }
                mj7Var = this;
            }
        } else if (i == sv7.X1) {
            String str6 = (String) objArr[0];
            String str7 = mj7Var.I2;
            if (str7 != null && str7.equals(str6)) {
                mj7Var.I2 = null;
            } else {
                String str8 = mj7Var.L2;
                if (str8 != null && str8.equals(str6)) {
                    mj7Var.L2 = null;
                    mj7Var.M2 = null;
                } else {
                    Object remove = hashMap.remove(str6);
                    boolean z = remove instanceof dyb;
                    int i10 = sv7.O2;
                    if (z) {
                        dyb dybVar4 = (dyb) remove;
                        dybVar4.L = null;
                        dybVar4.K = null;
                        mj7Var.getNotificationCenter().k(i10, dybVar4, 0);
                    } else if (remove instanceof cyb) {
                        cyb cybVar3 = (cyb) remove;
                        cybVar3.u = null;
                        mj7Var.getNotificationCenter().k(i10, cybVar3.b, cybVar3);
                    }
                }
            }
        }
        if (i == sv7.Y1) {
            String str9 = (String) objArr[0];
            String str10 = mj7Var.L2;
            if (str10 != null && str10.equals(str9)) {
                mj7Var.M2.r = ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue());
                return;
            }
            return;
        }
        int i11 = sv7.J;
        SparseArray sparseArray = mj7Var.X;
        if (i == i11) {
            if (!((Boolean) objArr[6]).booleanValue()) {
                Integer num = (Integer) objArr[0];
                Integer num2 = (Integer) objArr[1];
                Long l = (Long) objArr[3];
                ArrayList arrayList = (ArrayList) mj7Var.U.f(l.longValue());
                for (int i12 = 0; arrayList != null && i12 < arrayList.size(); i12++) {
                    bb7 bb7Var2 = (bb7) arrayList.get(i12);
                    if (bb7Var2 != null && (bb7Var2.f1() == num.intValue() || bb7Var2.k.local_id == num.intValue())) {
                        bb7Var2.k.id = num2.intValue();
                        bb7Var2.k.send_state = 0;
                    }
                    bb7 bb7Var3 = (bb7) sparseArray.get(num.intValue());
                    if (bb7Var3 != null) {
                        sparseArray.remove(num.intValue());
                        sparseArray.put(num2.intValue(), bb7Var3);
                    }
                }
                TLRPC.Dialog dialog = (TLRPC.Dialog) mj7Var.T.f(l.longValue());
                if (dialog != null && dialog.top_message == num.intValue()) {
                    dialog.top_message = num2.intValue();
                    mj7Var.getNotificationCenter().k(sv7.r, new Object[0]);
                }
                if (si3.y(l.longValue())) {
                    TLRPC.ChatFull chatFull = (TLRPC.ChatFull) mj7Var.e1.f(-l.longValue());
                    TLRPC.Chat M0 = mj7Var.M0(Long.valueOf(-l.longValue()));
                    if (M0 != null && !bf2.N(M0) && !bb7.h3(num2.intValue()) && chatFull != null && chatFull.slowmode_seconds != 0) {
                        chatFull.slowmode_next_send_date = mj7Var.getConnectionsManager().getCurrentTime() + chatFull.slowmode_seconds;
                        chatFull.flags |= 262144;
                        mj7Var.getMessagesStorage().S1(chatFull, false);
                    }
                }
            }
        } else if (i == sv7.n0) {
            TLRPC.Message message = (TLRPC.Message) objArr[0];
            if (message.peer_id.channel_id == 0 && (bb7Var = (bb7) sparseArray.get(message.id)) != null) {
                bb7Var.k.media = bb7.o1(message);
                if (bb7.o1(message).ttl_seconds != 0) {
                    if ((bb7.o1(message).photo instanceof TLRPC.TL_photoEmpty) || (bb7.o1(message).document instanceof TLRPC.TL_documentEmpty)) {
                        bb7Var.P5();
                        mj7Var.getNotificationCenter().k(sv7.h0, new Object[0]);
                    }
                }
            }
        } else if (i == sv7.k5) {
            mj7Var.a3(false);
            mj7Var.getContactsController().J(true);
            if ((mj7Var.T3 && !mj7Var.getUserConfig().p()) || mj7Var.getUserConfig().p()) {
                mj7Var.getNotificationCenter().k(sv7.p3, new Object[0]);
            }
        }
    }

    public final void e(bb7 bb7Var, TLRPC.SuggestedPost suggestedPost) {
        bb7 bb7Var2 = bb7Var;
        if (bb7Var2 != null && bb7Var2.k != null) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(bb7Var2);
            rga sendMessagesHelper = getSendMessagesHelper();
            long B0 = bb7.B0(bb7Var2.k);
            boolean z = !bb7.n3(bb7Var2.k);
            TLRPC.Message message = bb7Var2.k;
            if (message.suggested_post == null) {
                bb7Var2 = null;
            }
            sendMessagesHelper.p0(arrayList, B0, z, false, true, 0, 0, bb7Var2, -1, 0L, si3.n(message.saved_peer_id), qd7.b(suggestedPost));
        }
    }

    public final void e0(long j, TLRPC.User user, TLRPC.Chat chat, boolean z, boolean z2) {
        TLRPC.InputPeer n1;
        TLRPC.TL_messages_deleteChatUser tL_messages_deleteChatUser;
        TLRPC.TL_messages_deleteChatUser tL_messages_deleteChatUser2;
        if (user == null) {
            if (chat == null) {
                return;
            }
            n1 = l1(chat);
        } else {
            n1 = n1(user);
        }
        TLRPC.Chat M0 = M0(Long.valueOf(j));
        boolean T = bf2.T(M0);
        if (T) {
            if (tlc.D(user)) {
                if (M0.creator && z) {
                    TLRPC.TL_channels_deleteChannel tL_channels_deleteChannel = new TLRPC.TL_channels_deleteChannel();
                    tL_channels_deleteChannel.channel = i1(M0);
                    tL_messages_deleteChatUser = tL_channels_deleteChannel;
                } else {
                    TLRPC.TL_channels_leaveChannel tL_channels_leaveChannel = new TLRPC.TL_channels_leaveChannel();
                    tL_channels_leaveChannel.channel = i1(M0);
                    tL_messages_deleteChatUser = tL_channels_leaveChannel;
                }
            } else {
                if (bf2.Y(M0)) {
                    TL_communities.TL_communities_toggleParticipantBanned tL_communities_toggleParticipantBanned = new TL_communities.TL_communities_toggleParticipantBanned();
                    tL_communities_toggleParticipantBanned.participant = n1;
                    tL_communities_toggleParticipantBanned.community = i1(M0);
                    tL_messages_deleteChatUser2 = tL_communities_toggleParticipantBanned;
                } else {
                    TLRPC.TL_channels_editBanned tL_channels_editBanned = new TLRPC.TL_channels_editBanned();
                    tL_channels_editBanned.channel = i1(M0);
                    tL_channels_editBanned.participant = n1;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights = new TLRPC.TL_chatBannedRights();
                    tL_channels_editBanned.banned_rights = tL_chatBannedRights;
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
                    tL_messages_deleteChatUser2 = tL_channels_editBanned;
                }
                tL_messages_deleteChatUser = tL_messages_deleteChatUser2;
            }
        } else if (z) {
            TLRPC.TL_messages_deleteChat tL_messages_deleteChat = new TLRPC.TL_messages_deleteChat();
            tL_messages_deleteChat.chat_id = j;
            getConnectionsManager().sendRequest(tL_messages_deleteChat, new eh2((byte) 0));
            return;
        } else {
            TLRPC.TL_messages_deleteChatUser tL_messages_deleteChatUser3 = new TLRPC.TL_messages_deleteChatUser();
            tL_messages_deleteChatUser3.chat_id = j;
            tL_messages_deleteChatUser3.user_id = q1(user);
            tL_messages_deleteChatUser3.revoke_history = true;
            tL_messages_deleteChatUser = tL_messages_deleteChatUser3;
        }
        if (tlc.D(user)) {
            V(0, -j, z2);
        }
        getConnectionsManager().sendRequest(tL_messages_deleteChatUser, new re7(this, T, user, j), 64);
    }

    public final void e3(final int r11, final long r12, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj7.e3(int, long, boolean):void");
    }

    public final boolean e4(SharedPreferences.Editor editor, long j, boolean z) {
        if (j > 0 && r2(j) != z) {
            if (z) {
                editor.putBoolean("dialog_bar_spam" + j, true);
            } else {
                editor.remove("dialog_bar_spam" + j);
            }
            return true;
        }
        return false;
    }

    public final void e5(final long j, final TLRPC.User user, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, final boolean z, final e eVar, boolean z2, boolean z3, String str2, final Runnable runnable, final xi7 xi7Var) {
        if (user != null && tL_chatAdminRights != null) {
            final TLRPC.Chat M0 = M0(Long.valueOf(j));
            final boolean Y = bf2.Y(M0);
            boolean z4 = true;
            if (bf2.T(M0)) {
                final TLRPC.TL_channels_editAdmin tL_channels_editAdmin = new TLRPC.TL_channels_editAdmin();
                tL_channels_editAdmin.channel = i1(M0);
                tL_channels_editAdmin.user_id = q1(user);
                tL_channels_editAdmin.admin_rights = tL_chatAdminRights;
                if (!TextUtils.isEmpty(str)) {
                    tL_channels_editAdmin.flags |= 1;
                    tL_channels_editAdmin.rank = str;
                }
                RequestDelegate requestDelegate = new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        mj7 mj7Var = mj7.this;
                        if (tL_error == null) {
                            mj7Var.Z3((TLRPC.Updates) tLObject, false);
                            bm.g3(new dh7(mj7Var, j, runnable, (byte) 1), 1000L);
                            return;
                        }
                        boolean equals = "USER_PRIVACY_RESTRICTED".equals(tL_error.text);
                        xi7 xi7Var2 = xi7Var;
                        if (equals) {
                            TLRPC.Chat chat = M0;
                            if (!bf2.Y(chat) && bf2.y(3, chat)) {
                                bm.f3(new wg7((byte) 1, mj7Var, user, chat, xi7Var2, tL_error));
                                return;
                            }
                        }
                        bm.f3(new kh7(mj7Var, tL_error, eVar, tL_channels_editAdmin, z, Y));
                        if (xi7Var2 != null) {
                            bm.f3(new eh7(xi7Var2, tL_error, (byte) 1));
                        }
                    }
                };
                if (!user.bot && z2) {
                    k(j, user, str2, eVar, true, new un6(this, tL_channels_editAdmin, requestDelegate, (byte) 24), xi7Var);
                    return;
                } else {
                    getConnectionsManager().sendRequest(tL_channels_editAdmin, requestDelegate);
                    return;
                }
            }
            TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin = new TLRPC.TL_messages_editChatAdmin();
            tL_messages_editChatAdmin.chat_id = j;
            tL_messages_editChatAdmin.user_id = q1(user);
            if (!z3 && !tL_chatAdminRights.change_info && !tL_chatAdminRights.delete_messages && !tL_chatAdminRights.ban_users && !tL_chatAdminRights.invite_users && !tL_chatAdminRights.pin_messages && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.manage_call) {
                z4 = false;
            }
            boolean z6 = z4;
            tL_messages_editChatAdmin.is_admin = z6;
            lk3 lk3Var = new lk3(this, j, runnable, eVar, tL_messages_editChatAdmin, xi7Var);
            if (!z6 && !z2 && TextUtils.isEmpty(str2)) {
                getConnectionsManager().sendRequest(tL_messages_editChatAdmin, lk3Var);
            } else {
                k(j, user, str2, eVar, true, new un6(this, tL_messages_editChatAdmin, lk3Var, (byte) 25), xi7Var);
            }
        }
    }

    public final void f(TLRPC.Chat chat) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            bm.f3(new gf7(this, chat, (byte) 5));
        } else {
            g(chat);
        }
    }

    public final void f0(long j, int i, long j2) {
        am7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.J(new sk7(messagesStorage, i, j, j2, (byte) 5));
        TLRPC.TL_messages_deleteParticipantReaction tL_messages_deleteParticipantReaction = new TLRPC.TL_messages_deleteParticipantReaction();
        tL_messages_deleteParticipantReaction.peer = j1(j);
        tL_messages_deleteParticipantReaction.participant = j1(j2);
        tL_messages_deleteParticipantReaction.msg_id = i;
        getConnectionsManager().sendRequestTyped(tL_messages_deleteParticipantReaction, new tc((byte) 0), new se7(this, (byte) 6));
    }

    public final void f2(long j, TLRPC.User user, TLRPC.Chat chat) {
        if (user != null || chat != null) {
            SharedPreferences.Editor edit = this.Z3.edit();
            edit.putInt("dialog_bar_vis3" + j, 3);
            edit.remove("dialog_bar_invite" + j);
            edit.commit();
            if (!si3.B(j)) {
                TLRPC.TL_messages_hidePeerSettingsBar tL_messages_hidePeerSettingsBar = new TLRPC.TL_messages_hidePeerSettingsBar();
                if (user != null) {
                    tL_messages_hidePeerSettingsBar.peer = j1(user.id);
                } else {
                    tL_messages_hidePeerSettingsBar.peer = j1(-chat.id);
                }
                getConnectionsManager().sendRequest(tL_messages_hidePeerSettingsBar, new eh2((byte) 0));
            }
        }
    }

    public final void f3(TLRPC.User user, int i, boolean z, zmc zmcVar) {
        if (user != null) {
            HashSet hashSet = this.j1;
            if (zmcVar == null) {
                if (!hashSet.contains(Long.valueOf(user.id))) {
                    if (!z && this.k1.get(user.id) > 0) {
                        return;
                    }
                } else {
                    return;
                }
            }
            hashSet.add(Long.valueOf(user.id));
            TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
            tL_users_getFullUser.id = q1(user);
            long j = user.id;
            if (this.R.get(Long.valueOf(j)) == null || this.S.get(Long.valueOf(j)) == null) {
                n4(null, j);
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_users_getFullUser, new ai7(this, user, j, zmcVar, i)), i);
        }
    }

    public final void f4(long j, TLRPC.DraftMessage draftMessage) {
        uo6 uo6Var = this.T;
        if (uo6Var.h(j) < 0) {
            if (!bf2.o0(this.currentAccount, j) || bf2.z(this.currentAccount, 24, j)) {
                qy6 mediaDataController = getMediaDataController();
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                int i = 1;
                if (size > 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(size - 1);
                    if (draftMessage.date < si3.i(dialog, mediaDataController.T(dialog.id, 0L))) {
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
                uo6Var.k(j, tL_dialog);
                arrayList.add(tL_dialog);
                i5(null);
            }
        }
    }

    public final void f5(TL_account.TL_webBrowserSettings tL_webBrowserSettings) {
        this.s5 = tL_webBrowserSettings;
        int i = this.currentAccount;
        long j = tL_webBrowserSettings.hash;
        this.t5.g(i, null, tL_webBrowserSettings);
        getNotificationCenter().k(sv7.W5, new Object[0]);
    }

    public final void g(TLRPC.Chat chat) {
        Long valueOf = Long.valueOf(chat.id);
        HashMap hashMap = this.h;
        TLRPC.Chat chat2 = (TLRPC.Chat) hashMap.get(valueOf);
        boolean z = chat.call_active;
        int i = sv7.B2;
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
        long m = si3.m(inputPeer);
        int[] iArr = {i};
        le2 le2Var = new le2(this, m, j, inputPeer, i, iArr);
        if (iArr[0] <= 0 && m == 0) {
            am7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new iw6(messagesStorage, j, new dv1(iArr, le2Var, (byte) 1), (byte) 17));
            return;
        }
        le2Var.run();
    }

    public final ze2 g1(long j, boolean z, j86 j86Var) {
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
                        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                        getgroupcall.call = N0.call;
                        getgroupcall.limit = 20;
                        getConnectionsManager().sendRequest(getgroupcall, new ef7(this, j, j86Var, (byte) 11));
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

    public final void g2() {
        if (this.s2 == null) {
            return;
        }
        TLRPC.TL_help_hidePromoData tL_help_hidePromoData = new TLRPC.TL_help_hidePromoData();
        tL_help_hidePromoData.peer = j1(this.s2.id);
        getConnectionsManager().sendRequest(tL_help_hidePromoData, new eh2((byte) 0));
        Utilities.d.b(new ye7(this, (byte) 27));
        v4();
    }

    public final void g3(long j, long j2, boolean z, int i, int i2, int i3, boolean z2, int i4, int i5, int i6, int i7, long j3, int i8, int i9, boolean z3) {
        int i10;
        if (j3 != 0) {
            i10 = i8;
        } else {
            i10 = 0;
        }
        h3(j, j2, z, i, i2, i3, z2, i4, i5, i6, 0, i7, j3, i9, i10, 0, 0, false, 0, true, true, z3, null, 0L);
    }

    public final void g4(TLRPC.EncryptedChat encryptedChat, boolean z) {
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

    public final void h() {
        TLRPC.TL_userForeign_old2 tL_userForeign_old2 = new TLRPC.TL_userForeign_old2();
        tL_userForeign_old2.phone = "333";
        tL_userForeign_old2.id = 333000L;
        tL_userForeign_old2.first_name = "Telegram";
        tL_userForeign_old2.last_name = "";
        tL_userForeign_old2.status = null;
        tL_userForeign_old2.photo = new TLRPC.TL_userProfilePhotoEmpty();
        j4(tL_userForeign_old2, true, false);
        TLRPC.TL_userForeign_old2 tL_userForeign_old22 = new TLRPC.TL_userForeign_old2();
        tL_userForeign_old22.phone = "42777";
        tL_userForeign_old22.id = 777000L;
        tL_userForeign_old22.verified = true;
        tL_userForeign_old22.first_name = "Telegram";
        tL_userForeign_old22.last_name = "Notifications";
        tL_userForeign_old22.status = null;
        tL_userForeign_old22.photo = new TLRPC.TL_userProfilePhotoEmpty();
        j4(tL_userForeign_old22, true, false);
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

    public final void h2(dyb dybVar, cyb cybVar, boolean z) {
        TLRPC.TL_theme tL_theme;
        String str;
        boolean z2;
        boolean z3;
        if (cybVar != null) {
            tL_theme = cybVar.r;
            str = cybVar.o;
        } else {
            tL_theme = dybVar.G;
            str = dybVar.e;
        }
        if (cybVar == null && dybVar.h) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (cybVar != null) {
            z3 = cybVar.q;
        } else {
            z3 = dybVar.n;
        }
        TL_account.installTheme installtheme = new TL_account.installTheme();
        installtheme.dark = z;
        if (tL_theme != null) {
            installtheme.format = "android";
            TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
            tL_inputTheme.id = tL_theme.id;
            tL_inputTheme.access_hash = tL_theme.access_hash;
            installtheme.theme = tL_inputTheme;
            installtheme.flags |= 2;
        }
        getConnectionsManager().sendRequest(installtheme, new eh2((byte) 0));
        if (!TextUtils.isEmpty(str)) {
            TL_account.installWallPaper installwallpaper = new TL_account.installWallPaper();
            TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
            tL_inputWallPaperSlug.slug = str;
            installwallpaper.wallpaper = tL_inputWallPaperSlug;
            TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
            installwallpaper.settings = tL_wallPaperSettings;
            tL_wallPaperSettings.blur = z2;
            tL_wallPaperSettings.motion = z3;
            getConnectionsManager().sendRequest(installwallpaper, new eh2((byte) 0));
        }
    }

    public final void h3(final long j, final long j2, final boolean z, final int i, final int i2, final int i3, boolean z2, final int i4, final int i5, final int i6, final int i7, final int i8, final long j3, final int i9, final int i10, final int i11, final int i12, final boolean z3, final int i13, boolean z4, final boolean z6, final boolean z7, a3c a3cVar, long j4) {
        int i14;
        a3c a3cVar2;
        TLRPC.TL_forumTopic f;
        if (o21.a) {
            StringBuilder o = dt8.o(j, "load messages in chat ", " topic_id ");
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
            cg4.b(o.toString());
        } else {
            i14 = i4;
        }
        if (o21.a && a3cVar == null && i8 == 0) {
            a3cVar2 = new a3c("MessageLoaderLogger dialogId=" + j + " index=" + i9 + " count=" + i);
        } else {
            a3cVar2 = a3cVar;
        }
        int i15 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
        if ((i15 == 0 || z7 || i8 == 8 || i8 == 3 || i8 == 5 || i8 == 9) && i8 != 2 && (z2 || si3.B(j))) {
            am7 messagesStorage = getMessagesStorage();
            messagesStorage.getClass();
            messagesStorage.a.b(new mk7(messagesStorage, a3c.d(a3cVar2, "MessagesStorage.getMessages: storageQueue.postRunnable"), a3cVar2, j, j2, i, i2, i3, i14, i5, i6, i8, j3, i9, z6, z7));
            return;
        }
        a3c a3cVar3 = a3cVar2;
        int i16 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TLRPC.Chat M0 = i16 < 0 ? M0(Long.valueOf(-j)) : null;
        if (i8 == 9) {
            TL_ephemeral.TL_getWelcomeMessages tL_getWelcomeMessages = new TL_ephemeral.TL_getWelcomeMessages();
            tL_getWelcomeMessages.peer = j1(j);
            tL_getWelcomeMessages.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequestTyped(tL_getWelcomeMessages, new smc() {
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
                            tL_messages_messages.messages.add(o74.b(ephemeralMessage));
                        }
                        mj7.this.V3(tL_messages_messages, tL_messages_messages.messages.size(), j, j2, i, i2, i3, false, i5, i10, i7, i11, i12, i6, false, i8, j3, i9, z3, i13, z6, z7, null);
                    }
                }
            }), i5);
        } else if (i8 == 5) {
            TLRPC.TL_messages_getQuickReplyMessages tL_messages_getQuickReplyMessages = new TLRPC.TL_messages_getQuickReplyMessages();
            tL_messages_getQuickReplyMessages.shortcut_id = (int) j3;
            tL_messages_getQuickReplyMessages.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getQuickReplyMessages, new vf7(this, j, j2, i, i2, i3, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
        } else if (i15 == 0) {
            if (i8 == 2) {
                return;
            }
            if (i8 == 1) {
                TLRPC.TL_messages_getScheduledHistory tL_messages_getScheduledHistory = new TLRPC.TL_messages_getScheduledHistory();
                tL_messages_getScheduledHistory.peer = j1(j);
                tL_messages_getScheduledHistory.hash = j4;
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getScheduledHistory, new vf7(this, i2, i3, j, j2, i, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
                return;
            }
            boolean z8 = this.G4.contains(Integer.valueOf(i5)) && this.T.f(j) == null;
            if (!bf2.p0(M0) && z4 && !z8 && ((i6 == 3 || i6 == 2) && i7 == 0)) {
                final TLRPC.TL_messages_getPeerDialogs tL_messages_getPeerDialogs = new TLRPC.TL_messages_getPeerDialogs();
                TLRPC.InputPeer j1 = j1(j);
                TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                tL_inputDialogPeer.peer = j1;
                tL_messages_getPeerDialogs.peers.add(tL_inputDialogPeer);
                getConnectionsManager().sendRequest(tL_messages_getPeerDialogs, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        mj7 mj7Var = mj7.this;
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
                                    mj7Var.getMessagesStorage().h1(tL_messages_dialogs, 2);
                                }
                                mj7Var.h3(j, j2, z, i, i2, i3, false, i4, i17, i6, dialog.top_message, 0, j3, i9, i10, dialog.unread_count, i12, z3, dialog.unread_mentions_count, false, z6, z7, null, 0L);
                                return;
                            }
                            return;
                        }
                        bm.f3(new oa6(mj7Var, i17, tL_messages_getPeerDialogs, tL_error, (byte) 8));
                    }
                });
                return;
            }
            TLRPC.TL_messages_getHistory tL_messages_getHistory = new TLRPC.TL_messages_getHistory();
            tL_messages_getHistory.peer = j1(j);
            if (i6 == 4) {
                tL_messages_getHistory.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                tL_messages_getHistory.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                tL_messages_getHistory.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                tL_messages_getHistory.add_offset = (-i) + 6;
            } else if (i16 < 0 && i2 != 0 && bf2.T(M0)) {
                tL_messages_getHistory.add_offset = -1;
                tL_messages_getHistory.limit++;
            }
            tL_messages_getHistory.limit = i;
            tL_messages_getHistory.offset_id = i2;
            tL_messages_getHistory.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getHistory, new wf7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, tL_messages_getHistory, (byte) 2)), i5);
        } else if (i8 == 3 || bf2.p0(M0)) {
            TLRPC.TL_messages_getSavedHistory tL_messages_getSavedHistory = new TLRPC.TL_messages_getSavedHistory();
            tL_messages_getSavedHistory.peer = j1(j3);
            if (bf2.p0(M0)) {
                tL_messages_getSavedHistory.parent_peer = j1(j);
            }
            if (i6 == 4) {
                tL_messages_getSavedHistory.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                tL_messages_getSavedHistory.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                tL_messages_getSavedHistory.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                tL_messages_getSavedHistory.add_offset = (-i) + 6;
            } else if (i16 < 0 && i2 != 0 && bf2.T(M0)) {
                tL_messages_getSavedHistory.add_offset = -1;
                tL_messages_getSavedHistory.limit++;
            }
            tL_messages_getSavedHistory.limit = i;
            tL_messages_getSavedHistory.offset_id = i2;
            tL_messages_getSavedHistory.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getSavedHistory, new wf7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, tL_messages_getSavedHistory, (byte) 0)), i5);
        } else if (z4 && z7 && i6 == 2 && i7 == 0 && (f = this.j4.f(-j, j3)) != null) {
            h3(j, j2, z, i, i2, i3, false, i4, i5, i6, f.top_message, i8, j3, i9, i10, f.unread_count, i12, z3, f.unread_mentions_count, false, z6, z7, a3cVar3, 0L);
        } else if (i8 == 0) {
            TLRPC.TL_messages_getReplies tL_messages_getReplies = new TLRPC.TL_messages_getReplies();
            tL_messages_getReplies.peer = j1(j);
            tL_messages_getReplies.msg_id = (int) j3;
            tL_messages_getReplies.offset_date = i3;
            if (i6 == 4) {
                tL_messages_getReplies.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                tL_messages_getReplies.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                tL_messages_getReplies.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                tL_messages_getReplies.add_offset = (-i) + 10;
            } else if (i16 < 0 && i2 != 0 && bf2.T(M0)) {
                tL_messages_getReplies.add_offset = -1;
                tL_messages_getReplies.limit++;
            }
            tL_messages_getReplies.limit = i;
            tL_messages_getReplies.offset_id = i2;
            tL_messages_getReplies.hash = j4;
            System.currentTimeMillis();
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getReplies, new wf7(this, i, i2, i3, i10, i6, j, j2, i5, i7, i11, i12, i8, j3, i9, z3, i13, z6, z7, tL_messages_getReplies)), i5);
        }
    }

    public final void h4(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                g4((TLRPC.EncryptedChat) arrayList.get(i), true);
            }
        }
    }

    public final boolean h5() {
        if (this.g5 != null && System.currentTimeMillis() - this.f5 < 3600000) {
            return this.g5.sensitive_enabled;
        }
        Set set = this.N3;
        if (set != null && !set.contains("sensitive")) {
            return false;
        }
        return true;
    }

    public final void i(ArrayList arrayList, long j) {
        int i;
        uo6 uo6Var = this.D0;
        SparseArray sparseArray = (SparseArray) uo6Var.f(j);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            uo6Var.k(j, sparseArray);
            this.E0++;
        }
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((bb7) sparseArray.valueAt(i2)).v0 = false;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        int size2 = arrayList.size();
        int i3 = Integer.MAX_VALUE;
        boolean z = false;
        for (int i4 = 0; i4 < size2; i4++) {
            bb7 bb7Var = (bb7) arrayList.get(i4);
            if (bb7Var.D == 17) {
                TLRPC.MessageMedia messageMedia = bb7Var.k.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                    TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) messageMedia).poll;
                    if (!poll.closed && (i = poll.close_date) != 0) {
                        if (i <= currentTime) {
                            z = true;
                        } else {
                            i3 = Math.min(i3, i - currentTime);
                        }
                    }
                    int f1 = bb7Var.f1();
                    bb7 bb7Var2 = (bb7) sparseArray.get(f1);
                    if (bb7Var2 != null) {
                        bb7Var2.v0 = true;
                    } else {
                        sparseArray.put(f1, bb7Var);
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
        TLRPC.InputPeer l1;
        if (user != null) {
            j = user.id;
        } else if (chat2 != null) {
            j = chat2.id;
        } else {
            j = 0;
        }
        long j2 = j;
        if (i == 0) {
            am7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new fk7(messagesStorage, -chat.id, j2, (byte) 3));
        }
        TLRPC.TL_channels_deleteParticipantHistory tL_channels_deleteParticipantHistory = new TLRPC.TL_channels_deleteParticipantHistory();
        tL_channels_deleteParticipantHistory.channel = i1(chat);
        if (user != null) {
            l1 = n1(user);
        } else {
            l1 = l1(chat2);
        }
        tL_channels_deleteParticipantHistory.participant = l1;
        getConnectionsManager().sendRequest(tL_channels_deleteParticipantHistory, new jv0(this, chat, user, chat2, (byte) 11));
    }

    public final void i2(int i) {
        this.f0.remove(i);
        getNotificationCenter().k(sv7.E5, Integer.valueOf(i));
    }

    public final void i3(TLRPC.User user, TLRPC.Chat chat, boolean z) {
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
        uo6 uo6Var = this.m0;
        if (uo6Var.h(j) < 0) {
            if (o21.a) {
                cg4.b("request spam button for " + j);
            }
            int i = this.Z3.getInt("dialog_bar_vis3" + j, 0);
            if (!z && (i == 1 || i == 3)) {
                if (o21.a) {
                    cg4.b("dialog bar already hidden for " + j);
                    return;
                }
                return;
            }
            uo6Var.k(j, Boolean.TRUE);
            TLRPC.TL_messages_getPeerSettings tL_messages_getPeerSettings = new TLRPC.TL_messages_getPeerSettings();
            if (user != null) {
                tL_messages_getPeerSettings.peer = j1(user.id);
            } else {
                tL_messages_getPeerSettings.peer = j1(-chat.id);
            }
            getConnectionsManager().sendRequest(tL_messages_getPeerSettings, new ud7(this, j, (byte) 17));
        }
    }

    public final void i4(long j, ze2 ze2Var) {
        this.f1.k(ze2Var.b.id, ze2Var);
        this.g1.k(j, ze2Var);
        TLRPC.ChatFull N0 = N0(j);
        if (N0 != null) {
            N0.call = ze2Var.h(ze2Var.a);
        }
        getNotificationCenter().k(sv7.x2, Long.valueOf(j), Long.valueOf(ze2Var.b.id), Boolean.FALSE);
        e3(0, j, true);
    }

    public final void i5(defpackage.uo6 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj7.i5(uo6):void");
    }

    public final void j(final long j, final TLRPC.User user, int i, String str, final e eVar, final boolean z, final Runnable runnable, final xi7 xi7Var, final zmc zmcVar, boolean z2) {
        boolean z3;
        final boolean z4;
        TLRPC.TL_messages_addChatUser tL_messages_addChatUser;
        if (user == null) {
            if (xi7Var != null) {
                xi7Var.b(null);
            }
            if (zmcVar != null) {
                zmcVar.a(null);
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
        final TLRPC.InputUser q1 = q1(user);
        if (str != null && (!T || z6)) {
            TLRPC.TL_messages_startBot tL_messages_startBot = new TLRPC.TL_messages_startBot();
            tL_messages_startBot.bot = q1;
            if (T) {
                tL_messages_startBot.peer = j1(-j);
            } else {
                TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
                tL_messages_startBot.peer = tL_inputPeerChat;
                tL_inputPeerChat.chat_id = j;
            }
            tL_messages_startBot.start_param = str;
            tL_messages_startBot.random_id = Utilities.b.nextLong();
            z4 = z2;
            tL_messages_addChatUser = tL_messages_startBot;
        } else if (T) {
            if (q1 instanceof TLRPC.TL_inputUserSelf) {
                Long valueOf = Long.valueOf(j);
                ArrayList arrayList = this.n;
                if (arrayList.contains(valueOf)) {
                    if (xi7Var != null) {
                        xi7Var.b(null);
                        return;
                    }
                    return;
                }
                TLRPC.TL_channels_joinChannel tL_channels_joinChannel = new TLRPC.TL_channels_joinChannel();
                tL_channels_joinChannel.channel = h1(j);
                z4 = z2;
                tL_channels_joinChannel.for_news = z4;
                arrayList.add(Long.valueOf(j));
                tL_messages_addChatUser = tL_channels_joinChannel;
            } else {
                z4 = z2;
                TLRPC.TL_channels_inviteToChannel tL_channels_inviteToChannel = new TLRPC.TL_channels_inviteToChannel();
                tL_channels_inviteToChannel.channel = h1(j);
                tL_channels_inviteToChannel.users.add(q1);
                tL_messages_addChatUser = tL_channels_inviteToChannel;
            }
        } else {
            z4 = z2;
            TLRPC.TL_messages_addChatUser tL_messages_addChatUser2 = new TLRPC.TL_messages_addChatUser();
            tL_messages_addChatUser2.chat_id = j;
            tL_messages_addChatUser2.fwd_limit = i;
            tL_messages_addChatUser2.user_id = q1;
            tL_messages_addChatUser = tL_messages_addChatUser2;
        }
        final TLRPC.TL_messages_addChatUser tL_messages_addChatUser3 = tL_messages_addChatUser;
        getConnectionsManager().sendRequest(tL_messages_addChatUser3, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                TLRPC.Updates updates;
                boolean z7;
                Runnable runnable2;
                TLRPC.User user2;
                mj7 mj7Var;
                e eVar2;
                mj7 mj7Var2 = mj7.this;
                boolean z8 = T;
                TLRPC.InputUser inputUser = q1;
                long j2 = j;
                if (z8 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    bm.f3(new je7(mj7Var2, j2, (byte) 11));
                }
                zmc zmcVar2 = zmcVar;
                Runnable runnable3 = runnable;
                TLRPC.User user3 = user;
                if (tL_error != null) {
                    if ("JOIN_GUARD_TIMEOUT".equals(tL_error.text)) {
                        bm.f3(new bf7(zmcVar2, runnable3, (byte) 9));
                        return;
                    } else if ("PRIVACY_PREMIUM_REQUIRED".equals(tL_error.text)) {
                        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = new TLRPC.TL_messages_invitedUsers();
                        tL_messages_invitedUsers.updates = new TLRPC.TL_updates();
                        TLRPC.TL_missingInvitee tL_missingInvitee = new TLRPC.TL_missingInvitee();
                        tL_missingInvitee.user_id = user3.id;
                        tL_missingInvitee.premium_would_allow_invite = true;
                        tL_missingInvitee.premium_required_for_pm = true;
                        tL_messages_invitedUsers.missing_invitees.add(tL_missingInvitee);
                        bm.f3(new sg7(mj7Var2, zmcVar2, tL_messages_invitedUsers, j2, (byte) 0));
                        return;
                    } else {
                        bm.f3(new so0(zmcVar2, (byte) 10));
                        if ("USER_ALREADY_PARTICIPANT".equals(tL_error.text) && z) {
                            if (runnable3 != null) {
                                bm.f3(runnable3);
                                return;
                            }
                            return;
                        }
                        xi7 xi7Var2 = xi7Var;
                        e eVar3 = eVar;
                        TLObject tLObject2 = tL_messages_addChatUser3;
                        boolean z9 = z6;
                        if (xi7Var2 != null) {
                            kx6 kx6Var = new kx6(mj7Var2, xi7Var2, tL_error, eVar3, tLObject2, z8, z9);
                            mj7Var = mj7Var2;
                            eVar2 = eVar3;
                            bm.f3(kx6Var);
                        } else {
                            mj7Var = mj7Var2;
                            eVar2 = eVar3;
                        }
                        bm.f3(new tg7(mj7Var, xi7Var2, tL_error, eVar2, tLObject2, z8, z9, inputUser, (byte) 0));
                        return;
                    }
                }
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = null;
                if (tLObject instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) tLObject).updates;
                } else if (tLObject instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    bm.f3(new bh2(mj7Var2, (TLRPC.TL_chatInviteJoinResultWebView) tLObject, j2, (byte) 3));
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_invitedUsers) {
                    tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) tLObject;
                    updates = tL_messages_invitedUsers2.updates;
                } else if (tLObject instanceof TLRPC.Updates) {
                    updates = (TLRPC.Updates) tLObject;
                } else {
                    cg4.d("unexpected " + tLObject + " in addUserToChat");
                    bm.f3(new so0(zmcVar2, (byte) 11));
                    return;
                }
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers3 = tL_messages_invitedUsers2;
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
                mj7Var2.Z3(updates, false);
                if (tL_messages_invitedUsers3 != null && !tL_messages_invitedUsers3.missing_invitees.isEmpty()) {
                    bm.f3(new ug7(mj7Var2, updates, zmcVar2, tL_messages_invitedUsers3, j2, (byte) 0));
                    return;
                }
                if (z8) {
                    if (!z4 && !z7 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                        mj7Var2.B0(j2, true);
                    }
                    bm.g3(new je7(mj7Var2, j2, (byte) 14), 1000L);
                }
                if (z8 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    bm.f3(new je7(mj7Var2, j2, (byte) 12));
                    runnable2 = runnable3;
                    user2 = user3;
                    mj7Var2.getMessagesStorage().W1(-j2, j2, new ArrayList(), null);
                } else {
                    runnable2 = runnable3;
                    user2 = user3;
                }
                if (runnable2 != null) {
                    bm.f3(new un6(mj7Var2, updates, runnable2, (byte) 26));
                }
                if (zmcVar2 != null) {
                    bm.f3(new so0(zmcVar2, (byte) 9));
                }
                if (tlc.D(user2) && !bf2.V(M0) && z7) {
                    bm.f3(new je7(mj7Var2, j2, (byte) 13));
                }
            }
        });
    }

    public final void j0(TLRPC.TL_inputPhoto tL_inputPhoto) {
        TLRPC.Photo photo;
        long e = getUserConfig().e();
        if (tL_inputPhoto == null) {
            ui7 U0 = U0(e);
            ArrayList arrayList = U0.b;
            if (arrayList.size() > 0 && (photo = (TLRPC.Photo) arrayList.get(0)) != null) {
                U0.e(photo.id);
            }
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            TLRPC.User X1 = X1(Long.valueOf(getUserConfig().e()));
            if (X1 == null) {
                X1 = getUserConfig().f();
            }
            if (X1 == null) {
                return;
            }
            if (X1.photo != null) {
                am7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new fk7(messagesStorage, X1.id, X1.photo.photo_id, (byte) 0));
            }
            getNotificationCenter().k(sv7.l0, new Object[0]);
            getNotificationCenter().k(2, Integer.valueOf(w5));
            getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new ud7(this, e, (byte) 6));
            return;
        }
        TLRPC.TL_photos_deletePhotos tL_photos_deletePhotos = new TLRPC.TL_photos_deletePhotos();
        tL_photos_deletePhotos.id.add(tL_inputPhoto);
        U0(e).e(tL_inputPhoto.id);
        getConnectionsManager().sendRequest(tL_photos_deletePhotos, null);
    }

    public final TLRPC.InputPeer j1(long j) {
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
                        tL_inputPeerChannelFromMessage.peer = j1(M0.fromMessageDialogId);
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
        TLRPC.User X1 = X1(Long.valueOf(j));
        if (X1 != null && X1.access_hash == 0) {
            long j4 = X1.fromMessageDialogId;
            if (j4 != 0 && j4 != j && X1.fromMessageId != 0) {
                TLRPC.TL_inputPeerUserFromMessage tL_inputPeerUserFromMessage = new TLRPC.TL_inputPeerUserFromMessage();
                tL_inputPeerUserFromMessage.user_id = j;
                tL_inputPeerUserFromMessage.peer = j1(X1.fromMessageDialogId);
                tL_inputPeerUserFromMessage.msg_id = X1.fromMessageId;
                return tL_inputPeerUserFromMessage;
            }
        }
        TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
        tL_inputPeerUser.user_id = j;
        if (X1 != null) {
            tL_inputPeerUser.access_hash = X1.access_hash;
        }
        return tL_inputPeerUser;
    }

    public final void j2() {
        this.g5 = null;
        this.f5 = 0L;
    }

    public final void j3(int i) {
        SparseIntArray sparseIntArray = this.j2;
        if (sparseIntArray.indexOfKey(i) < 0) {
            SharedPreferences j = getUserConfig().j();
            if (!j.getBoolean("2pinnedDialogsLoaded" + i, false)) {
                sparseIntArray.put(i, 1);
                TLRPC.TL_messages_getPinnedDialogs tL_messages_getPinnedDialogs = new TLRPC.TL_messages_getPinnedDialogs();
                tL_messages_getPinnedDialogs.folder_id = i;
                getConnectionsManager().sendRequest(tL_messages_getPinnedDialogs, new qe7(this, i, (byte) 0));
            }
        }
    }

    public final boolean j4(org.telegram.tgnet.TLRPC.User r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj7.j4(org.telegram.tgnet.TLRPC$User, boolean, boolean):boolean");
    }

    public final boolean j5() {
        return !this.n4.X2.f;
    }

    public final void k(long j, TLRPC.User user, String str, e eVar, boolean z, Runnable runnable, xi7 xi7Var) {
        j(j, user, 0, str, eVar, z, runnable, xi7Var, null, false);
    }

    public final void k2(int i, long j) {
        if (this.j1.contains(Long.valueOf(j))) {
            return;
        }
        LongSparseLongArray longSparseLongArray = this.k1;
        int indexOfKey = longSparseLongArray.indexOfKey(j);
        if (indexOfKey >= 0) {
            longSparseLongArray.removeAt(indexOfKey);
        }
        f3(X1(Long.valueOf(j)), i, true, null);
    }

    public final void k3(boolean z, u71 u71Var) {
        if (u71Var != null) {
            this.y4 = u71Var;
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
            getConnectionsManager().sendRequest(new TLRPC.TL_messages_getDialogFilters(), new xd7(this, (byte) 17));
        }
    }

    public final void k4(ArrayList arrayList, boolean z) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                if (j4((TLRPC.User) arrayList.get(i), z, false)) {
                    z2 = true;
                }
            }
            if (z2) {
                bm.f3(new yg7(this, (byte) 13));
            }
        }
    }

    public final void k5(TLRPC.Chat chat, int i, boolean z, ao1 ao1Var) {
        if (chat == null) {
            return;
        }
        Utilities.d.b(new zm3(this, chat, z, i, ao1Var));
    }

    public final void l(TLRPC.Chat chat, e eVar, ArrayList arrayList, int i, fw2 fw2Var, fw2 fw2Var2, va8 va8Var) {
        int size = arrayList.size();
        int[] iArr = {0};
        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = new TLRPC.TL_messages_invitedUsers();
        tL_messages_invitedUsers.updates = new TLRPC.TL_updates();
        TLRPC.Chat chat2 = chat;
        long j = chat2.id;
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.User user = (TLRPC.User) arrayList.get(i2);
            j(j, user, i, null, eVar, false, new bf7(fw2Var, user, (byte) 13), new ht6(fw2Var2, user, (byte) 10), new pf7(this, tL_messages_invitedUsers, iArr, size, chat2, va8Var), false);
            j4(user, false, false);
            chat2 = chat;
        }
    }

    public final boolean l0() {
        int i = 0;
        while (true) {
            ri7[] ri7VarArr = this.N;
            if (i < ri7VarArr.length) {
                if (v0(ri7VarArr[i])) {
                    return true;
                }
                i++;
            } else {
                return l2();
            }
        }
    }

    public final boolean l2() {
        if (this.I0.size() <= 1 || !this.q4.contains(0)) {
            return false;
        }
        return true;
    }

    public final void l3() {
        if (this.M0) {
            return;
        }
        this.M0 = true;
        getConnectionsManager().sendRequest(new TLRPC.TL_messages_getSuggestedDialogFilters(), new xd7(this, (byte) 25));
    }

    public final void l4(int i, String str) {
        if (!TextUtils.isEmpty(str) && !this.e2 && getUserConfig().e() != 0) {
            if (!getUserConfig().d || !str.equals(hoa.f)) {
                this.e2 = true;
                this.f2 = SystemClock.elapsedRealtime();
                if (hoa.k == null) {
                    hoa.k = new byte[256];
                    Utilities.b.nextBytes(hoa.k);
                    hoa.x();
                }
                TL_account.registerDevice registerdevice = new TL_account.registerDevice();
                registerdevice.token_type = i;
                registerdevice.token = str;
                registerdevice.no_muted = false;
                registerdevice.secret = hoa.k;
                for (int i2 = 0; i2 < 4; i2++) {
                    glc h = glc.h(i2);
                    if (i2 != this.currentAccount && h.o()) {
                        long e = h.e();
                        registerdevice.other_uids.add(Long.valueOf(e));
                        if (o21.a) {
                            o40.q(this.currentAccount, dt8.o(e, "add other uid = ", " for account "));
                        }
                    }
                }
                getConnectionsManager().sendRequest(registerdevice, new xh7(this, i, str, (byte) 0));
            }
        }
    }

    public final boolean l5() {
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

    public final void m(String str, boolean z) {
        TL_account.toggleWebBrowserSettingsException togglewebbrowsersettingsexception = new TL_account.toggleWebBrowserSettingsException();
        togglewebbrowsersettingsexception.flags |= 1;
        togglewebbrowsersettingsexception.open_external_browser = z;
        togglewebbrowsersettingsexception.url = str;
        getConnectionsManager().sendRequestTyped(togglewebbrowsersettingsexception, new se7(this, (byte) 3));
    }

    public final void m0(int i, long j, SparseArray sparseArray) {
        Utilities.d.b(new oe7(this, i, (byte) 1));
        if (sparseArray != null) {
            bm.f3(new iw6(this, j, sparseArray, (byte) 2));
        }
    }

    public final TLRPC.InputPeer m1(TLRPC.Peer peer) {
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
                    tL_inputPeerChannelFromMessage.peer = j1(M0.fromMessageDialogId);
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
            TLRPC.User X1 = X1(Long.valueOf(peer.user_id));
            if (X1 != null && X1.access_hash == 0 && X1.fromMessageDialogId != 0 && X1.fromMessageId != 0) {
                TLRPC.TL_inputPeerUserFromMessage tL_inputPeerUserFromMessage = new TLRPC.TL_inputPeerUserFromMessage();
                tL_inputPeerUserFromMessage.user_id = peer.user_id;
                tL_inputPeerUserFromMessage.peer = j1(X1.fromMessageDialogId);
                tL_inputPeerUserFromMessage.msg_id = X1.fromMessageId;
                return tL_inputPeerUserFromMessage;
            }
            TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
            tL_inputPeerUser.user_id = peer.user_id;
            if (X1 != null) {
                tL_inputPeerUser.access_hash = X1.access_hash;
            }
            return tL_inputPeerUser;
        }
    }

    public final boolean m2(TLRPC.Chat chat) {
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

    public final void m3(long j, TLRPC.Chat chat) {
        TLRPC.InputPeer tL_inputPeerChannel;
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (chat instanceof TLRPC.TL_channel) {
            long j2 = chat.id;
            uo6 uo6Var = this.U0;
            if (uo6Var.h(j2) < 0) {
                int i = (chat.access_hash > 0L ? 1 : (chat.access_hash == 0L ? 0 : -1));
                if (i == 0 && chat.fromMessageDialogId != 0 && chat.fromMessageId != 0) {
                    tL_inputPeerChannel = new TLRPC.TL_inputPeerChannelFromMessage();
                    tL_inputPeerChannel.channel_id = chat.id;
                    tL_inputPeerChannel.peer = j1(chat.fromMessageDialogId);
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
                uo6Var.k(chat.id, Boolean.TRUE);
                TLRPC.TL_messages_getPeerDialogs tL_messages_getPeerDialogs = new TLRPC.TL_messages_getPeerDialogs();
                TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                tL_inputDialogPeer.peer = tL_inputPeerChannel;
                tL_messages_getPeerDialogs.peers.add(tL_inputDialogPeer);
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
                        cg4.g(exc, true);
                        j = getMessagesStorage().A(nativeByteBuffer);
                        getConnectionsManager().sendRequest(tL_messages_getPeerDialogs, new ef7(this, j, chat, (byte) 13));
                    }
                    j = getMessagesStorage().A(nativeByteBuffer);
                }
                getConnectionsManager().sendRequest(tL_messages_getPeerDialogs, new ef7(this, j, chat, (byte) 13));
            }
        }
    }

    public final void m4(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.r4;
        Integer num = (Integer) hashMap.get(valueOf);
        if (num != null) {
            if (num.intValue() > 1) {
                hashMap.put(Long.valueOf(j), Integer.valueOf(num.intValue() - 1));
                return;
            }
            hashMap.remove(Long.valueOf(j));
            if (!s2((TLRPC.Dialog) this.T.f(j)) && l0()) {
                i5(null);
                getNotificationCenter().k(sv7.R2, Long.valueOf(j));
            }
        }
    }

    public final boolean m5() {
        String str = this.n4.V1.f;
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

    public final void n(ArrayList arrayList) {
        SharedPreferences.Editor edit = s1(this.currentAccount).Z3.edit();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
            if (dialog.peer != null && (dialog.notify_settings instanceof TLRPC.TL_peerNotifySettings)) {
                ey7 ey7Var = getNotificationsController().h0;
                ey7Var.getClass();
                long C1 = bb7.C1(dialog.peer);
                if ((dialog.notify_settings.flags & 2) != 0) {
                    edit.putBoolean(e37.n(C1, "silent_"), dialog.notify_settings.silent);
                } else {
                    edit.remove("silent_" + C1);
                }
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ey7Var.a);
                TLRPC.PeerNotifySettings peerNotifySettings = dialog.notify_settings;
                if ((peerNotifySettings.flags & 4) != 0) {
                    if (peerNotifySettings.mute_until > connectionsManager.getCurrentTime()) {
                        if (dialog.notify_settings.mute_until > connectionsManager.getCurrentTime() + 31536000) {
                            edit.putInt("notify2_" + C1, 2);
                            dialog.notify_settings.mute_until = Integer.MAX_VALUE;
                        } else {
                            edit.putInt("notify2_" + C1, 3);
                            edit.putInt(e37.n(C1, "notifyuntil_"), dialog.notify_settings.mute_until);
                        }
                    } else {
                        edit.putInt("notify2_" + C1, 0);
                    }
                } else {
                    edit.remove("notify2_" + C1);
                }
            }
        }
        edit.apply();
    }

    public final void n0(boolean z) {
        TLRPC.UserFull Y1 = Y1(getUserConfig().e());
        if (Y1 != null) {
            Y1.sponsored_enabled = false;
            getMessagesStorage().p2(Y1, false);
            if (z) {
                TL_account.toggleSponsoredMessages togglesponsoredmessages = new TL_account.toggleSponsoredMessages();
                togglesponsoredmessages.enabled = false;
                getConnectionsManager().sendRequest(togglesponsoredmessages, null);
            }
        }
    }

    public final boolean n2(long j) {
        if (j < 0) {
            return bf2.Y(M0(Long.valueOf(-j)));
        }
        return false;
    }

    public final void n3(TLRPC.InputPeer inputPeer, long j) {
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        if (inputPeer != null) {
            long m = si3.m(inputPeer);
            uo6 uo6Var = this.V0;
            if (uo6Var.h(m) >= 0) {
                return;
            }
            uo6Var.k(m, Boolean.TRUE);
            if (o21.a) {
                cg4.b("load unknown dialog " + m);
            }
            TLRPC.TL_messages_getPeerDialogs tL_messages_getPeerDialogs = new TLRPC.TL_messages_getPeerDialogs();
            TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
            tL_inputDialogPeer.peer = inputPeer;
            tL_messages_getPeerDialogs.peers.add(tL_inputDialogPeer);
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
                    cg4.g(exc, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j = getMessagesStorage().A(nativeByteBuffer);
                    getConnectionsManager().sendRequest(tL_messages_getPeerDialogs, new le7(this, j, m, (byte) 1));
                }
                j = getMessagesStorage().A(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(tL_messages_getPeerDialogs, new le7(this, j, m, (byte) 1));
        }
    }

    public final void n4(ArrayList arrayList, long j) {
        if (j != 0 || (arrayList != null && !arrayList.isEmpty())) {
            TLRPC.TL_messages_getPeerDialogs tL_messages_getPeerDialogs = new TLRPC.TL_messages_getPeerDialogs();
            uo6 uo6Var = this.D4;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.InputPeer j1 = j1(((TLRPC.Dialog) arrayList.get(i)).id);
                    if (!(j1 instanceof TLRPC.TL_inputPeerChannel) || j1.access_hash != 0) {
                        TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                        tL_inputDialogPeer.peer = j1;
                        long m = si3.m(j1);
                        Long l = (Long) uo6Var.f(m);
                        if (l == null || System.currentTimeMillis() - l.longValue() > 240000) {
                            tL_messages_getPeerDialogs.peers.add(tL_inputDialogPeer);
                            uo6Var.k(m, Long.valueOf(System.currentTimeMillis()));
                        }
                    }
                }
            } else {
                TLRPC.InputPeer j12 = j1(j);
                if (!(j12 instanceof TLRPC.TL_inputPeerChannel) || j12.access_hash != 0) {
                    TLRPC.TL_inputDialogPeer tL_inputDialogPeer2 = new TLRPC.TL_inputDialogPeer();
                    tL_inputDialogPeer2.peer = j12;
                    long m2 = si3.m(j12);
                    Long l2 = (Long) uo6Var.f(m2);
                    if (l2 == null || System.currentTimeMillis() - l2.longValue() > 240000) {
                        tL_messages_getPeerDialogs.peers.add(tL_inputDialogPeer2);
                        uo6Var.k(m2, Long.valueOf(System.currentTimeMillis()));
                    }
                } else {
                    return;
                }
            }
            if (tL_messages_getPeerDialogs.peers.isEmpty()) {
                return;
            }
            getConnectionsManager().sendRequest(tL_messages_getPeerDialogs, new xd7(this, (byte) 23));
        }
    }

    public final boolean n5(TLRPC.User user) {
        if (user == null || user.id != this.n4.l3.f()) {
            String str = this.n4.V1.f;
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
                        if (r2(j) != dialog.spam) {
                            if (editor == null) {
                                editor = this.Z3.edit();
                            }
                            e4(editor, j, dialog.spam);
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
                bm.f3(new ae7(this, arrayList2, (byte) 3));
            }
        }
    }

    public final void o0(long j, int i, long j2) {
        getMessagesStorage().u1(j);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i));
        am7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new il7(messagesStorage, arrayList, j2, (byte) 1));
    }

    public final TLRPC.InputUser o1(long j) {
        return q1(X1(Long.valueOf(j)));
    }

    public final boolean o2(long j, long j2) {
        return p2(j, j2, null);
    }

    public final void o3(int i, TLRPC.User user, boolean z) {
        am7 messagesStorage = getMessagesStorage();
        if (user == null) {
            messagesStorage.getClass();
        } else {
            messagesStorage.a.b(new wt1(messagesStorage, user, z, i, (byte) 9));
        }
    }

    public final void o4(TLRPC.InputPeer inputPeer, long j) {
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
                cg4.g(exc, true);
                j = getMessagesStorage().A(nativeByteBuffer);
                long j2 = j;
                TLRPC.TL_messages_getUnreadMentions tL_messages_getUnreadMentions = new TLRPC.TL_messages_getUnreadMentions();
                tL_messages_getUnreadMentions.peer = inputPeer;
                tL_messages_getUnreadMentions.limit = 1;
                getConnectionsManager().sendRequest(tL_messages_getUnreadMentions, new ef7(this, inputPeer, j2, (byte) 10));
            }
            j = getMessagesStorage().A(nativeByteBuffer);
        }
        long j22 = j;
        TLRPC.TL_messages_getUnreadMentions tL_messages_getUnreadMentions2 = new TLRPC.TL_messages_getUnreadMentions();
        tL_messages_getUnreadMentions2.peer = inputPeer;
        tL_messages_getUnreadMentions2.limit = 1;
        getConnectionsManager().sendRequest(tL_messages_getUnreadMentions2, new ef7(this, inputPeer, j22, (byte) 10));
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
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.T.f(si3.n(tL_folderPeer.peer));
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

    public final TLRPC.InputUser p1(TLRPC.InputPeer inputPeer) {
        if (inputPeer == null) {
            return new TLRPC.TL_inputUserEmpty();
        }
        if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
            return new TLRPC.TL_inputUserSelf();
        }
        if (inputPeer.access_hash == 0) {
            TLRPC.User X1 = X1(Long.valueOf(inputPeer.user_id));
            if (X1.access_hash == 0 && X1.fromMessageDialogId != 0 && X1.fromMessageId != 0) {
                TLRPC.TL_inputUserFromMessage tL_inputUserFromMessage = new TLRPC.TL_inputUserFromMessage();
                tL_inputUserFromMessage.user_id = inputPeer.user_id;
                tL_inputUserFromMessage.peer = j1(X1.fromMessageDialogId);
                tL_inputUserFromMessage.msg_id = X1.fromMessageId;
                return tL_inputUserFromMessage;
            }
        }
        TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
        tL_inputUser.user_id = inputPeer.user_id;
        tL_inputUser.access_hash = inputPeer.access_hash;
        return tL_inputUser;
    }

    public final boolean p2(long j, long j2, TLRPC.Chat chat) {
        Boolean bool;
        StringBuilder sb = new StringBuilder("notify2_");
        boolean z = false;
        sb.append(qx7.p(j, j2, false));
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
                return p2(j, 0L, chat);
            }
            return !getNotificationsController().x(j, bool2, false, false);
        } else if (i == 2) {
            return true;
        } else {
            if (i == 3) {
                if (sharedPreferences.getInt("notifyuntil_" + qx7.p(j, j2, false), 0) >= getConnectionsManager().getCurrentTime()) {
                    return true;
                }
            }
            return false;
        }
    }

    public final void p3() {
        bm.r(this.r5);
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.s5;
        li7 li7Var = this.t5;
        if (tL_webBrowserSettings == null) {
            li7Var.e(this.currentAccount, null, new se7(this, (byte) 0));
        }
        li7Var.d(this.currentAccount, null);
        li7Var.c(this.currentAccount, null, new bi7(this, (byte) 2));
    }

    public final void p4(long j, HashMap hashMap, int i) {
        boolean z;
        HashMap hashMap2;
        uo6 uo6Var;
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
            uo6Var = this.B1;
        } else if (z2) {
            hashMap2 = this.C1;
            uo6Var = this.D1;
        } else {
            hashMap2 = this.y1;
            uo6Var = this.z1;
        }
        HashMap hashMap3 = hashMap2;
        uo6 uo6Var2 = uo6Var;
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            ArrayList arrayList = (ArrayList) entry.getValue();
            ArrayList arrayList2 = (ArrayList) hashMap3.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                hashMap3.put(str, arrayList2);
            }
            arrayList2.addAll(arrayList);
            TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
            getwebpagepreview.message = str;
            getConnectionsManager().sendRequest(getwebpagepreview, new o75(this, hashMap3, str, uo6Var2, j, i));
        }
    }

    public final void p5(long j, boolean z, boolean z2, boolean z3) {
        TLRPC.TL_channels_toggleForum tL_channels_toggleForum = new TLRPC.TL_channels_toggleForum();
        tL_channels_toggleForum.channel = h1(j);
        tL_channels_toggleForum.enabled = z;
        tL_channels_toggleForum.tabs = z2;
        tL_channels_toggleForum.sidebar = z3;
        getConnectionsManager().sendRequest(tL_channels_toggleForum, new xd7(this, (byte) 15), 64);
        getNotificationCenter().k(sv7.w5, Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3));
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
        getNotificationCenter().k(sv7.u1, new Object[0]);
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
        uo6 uo6Var = this.T;
        if (((TLRPC.Dialog) uo6Var.f(j)) instanceof TLRPC.TL_dialogFolder) {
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
        tL_folder.title = ii6.M0(2131754121, null);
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
        uo6Var.k(j, tL_dialogFolder);
        arrayList.add(0, tL_dialogFolder);
    }

    public final TLRPC.InputUser q1(TLRPC.User user) {
        if (user == null) {
            return new TLRPC.TL_inputUserEmpty();
        }
        if (user.id == getUserConfig().e()) {
            return new TLRPC.TL_inputUserSelf();
        }
        if (user.access_hash == 0 && user.fromMessageDialogId != 0 && user.fromMessageId != 0) {
            TLRPC.TL_inputUserFromMessage tL_inputUserFromMessage = new TLRPC.TL_inputUserFromMessage();
            tL_inputUserFromMessage.user_id = user.id;
            tL_inputUserFromMessage.peer = j1(user.fromMessageDialogId);
            tL_inputUserFromMessage.msg_id = user.fromMessageId;
            return tL_inputUserFromMessage;
        }
        TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
        tL_inputUser.user_id = user.id;
        tL_inputUser.access_hash = user.access_hash;
        return tL_inputUser;
    }

    public final boolean q2(long j, long j2) {
        return this.Z3.getBoolean("sound_enabled_" + qx7.p(j, j2, false), true);
    }

    public final void q3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj7.q3():void");
    }

    public final void q4(ArrayList arrayList, long j) {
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

    public final void q5(long j, boolean z) {
        TLRPC.TL_channels_togglePreHistoryHidden tL_channels_togglePreHistoryHidden = new TLRPC.TL_channels_togglePreHistoryHidden();
        tL_channels_togglePreHistoryHidden.channel = h1(j);
        tL_channels_togglePreHistoryHidden.enabled = z;
        getConnectionsManager().sendRequest(tL_channels_togglePreHistoryHidden, new xd7(this, (byte) 10), 64);
    }

    public final void r(TL_update.TL_updateWebBrowserException tL_updateWebBrowserException) {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.s5;
        if (tL_webBrowserSettings == null) {
            return;
        }
        if (tL_updateWebBrowserException.delete) {
            if (l4e.a(tL_updateWebBrowserException.flags, 1)) {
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
        f5(this.s5);
    }

    public final Runnable r0(long j, int i, aj7 aj7Var) {
        int i2;
        long j2;
        int i3;
        int i4;
        mj7 mj7Var;
        SharedPreferences sharedPreferences = s1(this.currentAccount).Z3;
        if (i == 0) {
            i2 = sharedPreferences.getInt("diditem" + j, 0);
        } else {
            i2 = i;
        }
        int generateClassGuid = ConnectionsManager.generateClassGuid();
        if (si3.y(j)) {
            j2 = -j;
        } else {
            j2 = 0;
        }
        if (j2 != 0 && getMessagesController().M0(Long.valueOf(j2)) == null) {
            boolean[] zArr = new boolean[1];
            Runnable[] runnableArr = new Runnable[1];
            am7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new me7(this, zArr, messagesStorage, j2, runnableArr, j, i2, aj7Var));
            return new ne7(zArr, runnableArr, (byte) 0);
        }
        if (bm.R1()) {
            i3 = 30;
        } else {
            i3 = 20;
        }
        int i5 = i3;
        int i6 = i2;
        ii7 ii7Var = new ii7(this, generateClassGuid, i5, i6, j, aj7Var);
        getNotificationCenter().a(ii7Var, sv7.G);
        getNotificationCenter().a(ii7Var, sv7.H);
        if (i6 != 0) {
            mj7Var = this;
            i4 = generateClassGuid;
            mj7Var.h3(j, 0L, true, i5, i6, 0, true, 0, i4, 3, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        } else {
            i4 = generateClassGuid;
            mj7Var = this;
            mj7Var.h3(j, 0L, true, i5, i6, 0, true, 0, i4, 2, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        }
        return new oe7(mj7Var, i4, (byte) 0);
    }

    public final boolean r2(long j) {
        if (j <= 0 || !e37.v("dialog_bar_spam", j, this.Z3, false)) {
            return false;
        }
        return true;
    }

    public final void r3(final long r18, final int r20, int r21, final int r22, boolean r23, final long r24, int r26, final boolean r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj7.r3(long, int, int, int, boolean, long, int, boolean, int):void");
    }

    public final void r4(TLRPC.Dialog dialog) {
        if (dialog == null) {
            return;
        }
        long j = dialog.id;
        if (this.F.remove(dialog) && si3.x(dialog)) {
            Utilities.d.b(new je7(this, j, (byte) 7));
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
            ri7[] ri7VarArr = this.N;
            if (i >= ri7VarArr.length) {
                break;
            }
            ri7 ri7Var = ri7VarArr[i];
            if (ri7Var != null) {
                ri7Var.k.remove(dialog);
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
        s4(dialog);
    }

    public final void r5(final long j, final long j2, boolean z, boolean z2, final boolean z3, final Runnable runnable, final Runnable runnable2) {
        TLRPC.InputUser tL_inputUserEmpty;
        TLRPC.TL_channels_toggleJoinRequest tL_channels_toggleJoinRequest = new TLRPC.TL_channels_toggleJoinRequest();
        tL_channels_toggleJoinRequest.channel = h1(j);
        tL_channels_toggleJoinRequest.enabled = z;
        tL_channels_toggleJoinRequest.apply_to_invites = z2;
        if (z3) {
            if (j2 != 0) {
                tL_inputUserEmpty = o1(j2);
            } else {
                tL_inputUserEmpty = new TLRPC.TL_inputUserEmpty();
            }
            tL_channels_toggleJoinRequest.guard_bot = tL_inputUserEmpty;
        }
        getConnectionsManager().sendRequest(tL_channels_toggleJoinRequest, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                Runnable runnable3 = runnable;
                if (tLObject != null) {
                    final mj7 mj7Var = mj7.this;
                    mj7Var.Z3((TLRPC.Updates) tLObject, false);
                    final boolean z4 = z3;
                    final long j3 = j;
                    final long j4 = j2;
                    bm.g3(new Runnable() {
                        @Override
                        public final void run() {
                            TLRPC.ChatFull N0;
                            boolean z6;
                            mj7 mj7Var2 = mj7.this;
                            if (z4 && (N0 = mj7Var2.N0(j3)) != null) {
                                int i = N0.flags2;
                                long j5 = j4;
                                if (j5 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                N0.flags2 = l4e.b(i, 8388608, z6);
                                N0.guard_bot_id = j5;
                                mj7Var2.getMessagesStorage().S1(N0, false);
                                sv7 notificationCenter = mj7Var2.getNotificationCenter();
                                Boolean bool = Boolean.FALSE;
                                notificationCenter.k(sv7.V, N0, 0, bool, bool);
                            }
                            mj7Var2.getNotificationCenter().k(2, 8192);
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

    public final void s(TL_update.TL_updateWebBrowserSettings tL_updateWebBrowserSettings) {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.s5;
        if (tL_webBrowserSettings == null) {
            return;
        }
        tL_webBrowserSettings.open_external_browser = tL_updateWebBrowserSettings.open_external_browser;
        tL_webBrowserSettings.display_close_button = tL_updateWebBrowserSettings.display_close_button;
        f5(tL_webBrowserSettings);
    }

    public final boolean s2(TLRPC.Dialog dialog) {
        TLRPC.Chat chat;
        if (dialog != null) {
            if (!dialog.unread_mark) {
                boolean z = dialog instanceof TLRPC.TL_dialogCommunity;
                long j = dialog.id;
                if (z) {
                    zg6 Q0 = Q0(-j);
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
                        b9c b9cVar = this.j4;
                        if (b9cVar.l(j2) == null) {
                            if (dialog.unread_count > 0 || (dialog.unread_mentions_count > 0 && !chat.monoforum)) {
                            }
                        } else {
                            b9cVar.h(chat.id);
                            int[] iArr = b9c.w;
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

    public final void s3(long j, TLRPC.InputPeer inputPeer, long j2) {
        mj7 mj7Var;
        long j3;
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        TLRPC.Dialog dialog = (TLRPC.Dialog) this.T.f(j);
        NativeByteBuffer nativeByteBuffer2 = null;
        if (dialog != null) {
            dialog.unread_mark = true;
            if (dialog.unread_count == 0) {
                mj7Var = this;
                j3 = j;
                mj7Var.p2(j3, 0L, null);
            } else {
                mj7Var = this;
                j3 = j;
            }
            mj7Var.getNotificationCenter().k(2, 256);
            mj7Var.getMessagesStorage().K1(j3, true);
            if (mj7Var.l0()) {
                mj7Var.i5(null);
                mj7Var.getNotificationCenter().k(sv7.r, new Object[0]);
            }
        } else {
            mj7Var = this;
            j3 = j;
        }
        if (!si3.B(j3)) {
            TLRPC.TL_messages_markDialogUnread tL_messages_markDialogUnread = new TLRPC.TL_messages_markDialogUnread();
            tL_messages_markDialogUnread.unread = true;
            if (inputPeer == null) {
                inputPeer = mj7Var.j1(j3);
            }
            if (!(inputPeer instanceof TLRPC.TL_inputPeerEmpty)) {
                TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                tL_inputDialogPeer.peer = inputPeer;
                tL_messages_markDialogUnread.peer = tL_inputDialogPeer;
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
                        cg4.g(exc, true);
                        nativeByteBuffer = nativeByteBuffer2;
                        j2 = mj7Var.getMessagesStorage().A(nativeByteBuffer);
                        mj7Var.getConnectionsManager().sendRequest(tL_messages_markDialogUnread, new ud7(mj7Var, j2, (byte) 8));
                    }
                    j2 = mj7Var.getMessagesStorage().A(nativeByteBuffer);
                }
                mj7Var.getConnectionsManager().sendRequest(tL_messages_markDialogUnread, new ud7(mj7Var, j2, (byte) 8));
            }
        }
    }

    public final void s4(TLRPC.Dialog dialog) {
        ArrayList arrayList;
        ArrayList arrayList2;
        long j = dialog.id;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        uo6 uo6Var = this.x;
        if (i > 0) {
            TLRPC.User X1 = X1(Long.valueOf(j));
            if (X1 != null) {
                long j2 = X1.linked_community_id;
                if (j2 != 0 && (arrayList2 = (ArrayList) uo6Var.f(j2)) != null) {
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
            if (j3 != 0 && (arrayList = (ArrayList) uo6Var.f(j3)) != null) {
                arrayList.remove(dialog);
            }
        }
    }

    public final void s5(long j, int i, boolean z, zq2 zq2Var) {
        TLRPC.TL_messages_toggleNoForwards tL_messages_toggleNoForwards = new TLRPC.TL_messages_toggleNoForwards();
        tL_messages_toggleNoForwards.peer = j1(j);
        tL_messages_toggleNoForwards.enabled = z;
        if (i > 0) {
            tL_messages_toggleNoForwards.request_msg_id = i;
            tL_messages_toggleNoForwards.flags |= 1;
        }
        getConnectionsManager().sendRequestTyped(tL_messages_toggleNoForwards, null, new xg2(this, zq2Var, (byte) 28), 64);
    }

    public final void t(int i, int i2, long j, String str, boolean z) {
        String str2 = j + "_" + i;
        HashMap hashMap = this.m5;
        if (hashMap.containsKey(str2)) {
            return;
        }
        TLRPC.TL_messages_toggleSuggestedPostApproval tL_messages_toggleSuggestedPostApproval = new TLRPC.TL_messages_toggleSuggestedPostApproval();
        tL_messages_toggleSuggestedPostApproval.reject = z;
        tL_messages_toggleSuggestedPostApproval.peer = getMessagesController().j1(j);
        tL_messages_toggleSuggestedPostApproval.msg_id = i;
        if (i2 > 0) {
            tL_messages_toggleSuggestedPostApproval.schedule_date = i2;
            tL_messages_toggleSuggestedPostApproval.flags |= 1;
        }
        if (z && !TextUtils.isEmpty(str)) {
            tL_messages_toggleSuggestedPostApproval.reject_comment = str;
        }
        hashMap.put(j + "_" + i, Boolean.valueOf(!z));
        getConnectionsManager().sendRequest(tL_messages_toggleSuggestedPostApproval, new ku(this, j, i));
    }

    public final int t1() {
        su2 su2Var;
        boolean p = getUserConfig().p();
        gs gsVar = this.n4;
        if (p) {
            su2Var = gsVar.r0;
        } else {
            su2Var = gsVar.q0;
        }
        return su2Var.f();
    }

    public final boolean t2(long j, boolean z) {
        ArrayList arrayList;
        if (z) {
            arrayList = this.r0;
        } else {
            arrayList = this.q0;
        }
        return arrayList.contains(Long.valueOf(j));
    }

    public final void t3(ArrayList arrayList, long j) {
        ArrayList arrayList2 = (ArrayList) this.U.f(j);
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                bb7 bb7Var = (bb7) arrayList2.get(i);
                if (bb7Var != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        } else if (bb7Var.f1() == ((Integer) arrayList.get(i2)).intValue()) {
                            bb7Var.Z = true;
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
    }

    public final void t4(ri7 ri7Var) {
        this.I0.remove(ri7Var);
        this.L0.remove(ri7Var.a);
        Integer valueOf = Integer.valueOf(ri7Var.a);
        HashSet hashSet = this.q4;
        if (hashSet.remove(valueOf)) {
            L4();
        }
        if (hashSet.contains(0)) {
            i5(null);
        }
        getNotificationCenter().k(sv7.P2, new Object[0]);
    }

    public final void t5(long j, boolean z) {
        TL_communities.TL_communities_toggleCommunityCollapsedInDialogs tL_communities_toggleCommunityCollapsedInDialogs = new TL_communities.TL_communities_toggleCommunityCollapsedInDialogs();
        tL_communities_toggleCommunityCollapsedInDialogs.community = h1(j);
        tL_communities_toggleCommunityCollapsedInDialogs.collapsed = z;
        TLRPC.Chat M0 = M0(Long.valueOf(j));
        if (M0 != null) {
            M0.collapsed_in_dialogs = z;
            b4(M0, true);
            i5(null);
            getNotificationCenter().k(sv7.Y5, Long.valueOf(j), Boolean.valueOf(z));
            getNotificationCenter().k(sv7.r, new Object[0]);
        }
        getConnectionsManager().sendRequestTypedAndProcessUpdates(tL_communities_toggleCommunityCollapsedInDialogs, new tc((byte) 0), new yq0((byte) 2));
    }

    public final void u(long j) {
        TLRPC.Chat M0;
        TLRPC.User user = null;
        if (j > 0) {
            TLRPC.User X1 = X1(Long.valueOf(j));
            if (X1 != null) {
                user = X1;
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
                getMediaDataController().P1(j);
            } else {
                getMediaDataController().R1(j);
            }
        }
        int i = this.A0;
        if (i >= 0) {
            this.A0 = i + 1;
        }
        getNotificationCenter().k(sv7.i0, new Object[0]);
        TLRPC.TL_contacts_block tL_contacts_block = new TLRPC.TL_contacts_block();
        if (user != null) {
            tL_contacts_block.id = n1(user);
        } else {
            tL_contacts_block.id = l1(M0);
        }
        getConnectionsManager().sendRequest(tL_contacts_block, new eh2((byte) 0));
    }

    public final void u0(TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs) {
        TLRPC.InputPeer tL_inputPeerUser;
        int size = tL_messages_peerDialogs.dialogs.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.Dialog dialog = tL_messages_peerDialogs.dialogs.get(i2);
            if (dialog instanceof TLRPC.TL_dialogFolder) {
                TLRPC.TL_dialogFolder tL_dialogFolder = (TLRPC.TL_dialogFolder) dialog;
                long n = si3.n(dialog.peer);
                if (tL_dialogFolder.top_message != 0 && n != 0) {
                    int size2 = tL_messages_peerDialogs.messages.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        TLRPC.Message message = tL_messages_peerDialogs.messages.get(i3);
                        if (n == bb7.B0(message) && dialog.top_message == message.id) {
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
                            n3(tL_inputPeerUser, 0L);
                            return;
                        }
                    }
                    return;
                }
                tL_messages_peerDialogs.dialogs.remove(tL_dialogFolder);
            }
        }
    }

    public final TLRPC.Chat u1(long j) {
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

    public final boolean u2(ri7 ri7Var) {
        if (ri7Var != null && (ri7Var.g & 64) == 0) {
            if (this.q4.contains(Integer.valueOf(ri7Var.a))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void u3(long j) {
        SharedPreferences.Editor edit = this.Z3.edit();
        edit.putBoolean("dialog_bar_replied" + j, true).apply();
        bm.f3(new je7(this, j, (byte) 8));
    }

    public final void u4(int i) {
        long j = i | 2305843009213693952L;
        uo6 uo6Var = this.T;
        TLRPC.Dialog dialog = (TLRPC.Dialog) uo6Var.f(j);
        if (dialog == null) {
            return;
        }
        uo6Var.l(j);
        this.y.remove(dialog);
        i5(null);
        getNotificationCenter().k(sv7.r, new Object[0]);
        getNotificationCenter().k(sv7.f0, Integer.valueOf(i));
    }

    public final void u5(Runnable runnable, long j) {
        TLRPC.Chat M0;
        TLRPC.TL_contacts_unblock tL_contacts_unblock = new TLRPC.TL_contacts_unblock();
        TLRPC.User user = null;
        if (j > 0) {
            TLRPC.User X1 = X1(Long.valueOf(j));
            if (X1 != null) {
                user = X1;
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
            tL_contacts_unblock.id = n1(user);
        } else {
            tL_contacts_unblock.id = l1(M0);
        }
        getNotificationCenter().k(sv7.i0, new Object[0]);
        getConnectionsManager().sendRequest(tL_contacts_unblock, new s75(runnable, (byte) 12));
    }

    public final aia v(long j) {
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
                long n = si3.n(communityPeer2.peer);
                TLRPC.Chat M0 = M0(Long.valueOf(-n));
                TLRPC.User X1 = X1(Long.valueOf(n));
                if (M0 != null || X1 != null) {
                    arrayList2.add(new qi7(M0, S0(n), X1, communityPeer2));
                }
            }
        }
        aia aiaVar = new aia((byte) 9);
        ArrayList arrayList3 = (ArrayList) aiaVar.d;
        ArrayList arrayList4 = (ArrayList) aiaVar.e;
        ArrayList arrayList5 = (ArrayList) aiaVar.c;
        ArrayList arrayList6 = (ArrayList) aiaVar.b;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            qi7 qi7Var = (qi7) obj;
            int c = rr2.c(qi7Var.b, qi7Var.d, qi7Var.c, qi7Var.a);
            if (c == 1) {
                arrayList6.add(qi7Var);
            } else if (c == 2) {
                arrayList5.add(qi7Var);
            } else if (c == 4) {
                arrayList4.add(qi7Var);
            } else if (c == 3) {
                arrayList3.add(qi7Var);
            }
        }
        xf7 xf7Var = this.w4;
        Collections.sort(arrayList6, xf7Var);
        Collections.sort(arrayList5, xf7Var);
        Collections.sort(arrayList3, xf7Var);
        Collections.sort(arrayList4, xf7Var);
        return aiaVar;
    }

    public final boolean v0(ri7 ri7Var) {
        if (ri7Var != null) {
            if ((ri7Var.g & 64) == 0) {
                if (this.q4.contains(Integer.valueOf(ri7Var.a))) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void v1(final long j, final long j2, final int i, final boolean z, final fw2 fw2Var) {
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
                throw new UnsupportedOperationException("Method not decompiled: defpackage.jg7.run():void");
            }
        });
    }

    public final boolean v2(long j) {
        if (j < 0) {
            TLRPC.Chat M0 = M0(Long.valueOf(-j));
            if (M0 != null && M0.forum) {
                return true;
            }
            return false;
        }
        return tlc.w(X1(Long.valueOf(j)));
    }

    public final void v3(long j, int i, long j2) {
        am7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new sk7(messagesStorage, i, -j, j2, (byte) 0));
        if (j != 0) {
            TLRPC.TL_channels_readMessageContents tL_channels_readMessageContents = new TLRPC.TL_channels_readMessageContents();
            tL_channels_readMessageContents.channel = h1(j);
            tL_channels_readMessageContents.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(tL_channels_readMessageContents, new eh2((byte) 0));
            return;
        }
        TLRPC.TL_messages_readMessageContents tL_messages_readMessageContents = new TLRPC.TL_messages_readMessageContents();
        tL_messages_readMessageContents.id.add(Integer.valueOf(i));
        getConnectionsManager().sendRequest(tL_messages_readMessageContents, new xd7(this, (byte) 14));
    }

    public final void v4() {
        TLRPC.Dialog dialog = this.s2;
        if (dialog == null) {
            return;
        }
        long j = dialog.id;
        if (j < 0) {
            TLRPC.Chat M0 = M0(Long.valueOf(-j));
            if (bf2.r0(M0) || M0.restricted) {
                r4(this.s2);
            }
        } else {
            r4(dialog);
        }
        this.s2 = null;
        i5(null);
        getNotificationCenter().k(sv7.r, new Object[0]);
    }

    public final void v5(long j, TLRPC.EmojiStatus emojiStatus, TL_stars.TL_starGiftUnique tL_starGiftUnique, h28 h28Var) {
        boolean z;
        TLRPC.EmojiStatus emojiStatus2;
        TLRPC.TL_channels_updateEmojiStatus tL_channels_updateEmojiStatus;
        if (j != 0 && j != getUserConfig().e()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            this.z4++;
            this.A4++;
        }
        if ((emojiStatus instanceof TLRPC.TL_inputEmojiStatusCollectible) && dt8.B(tL_starGiftUnique)) {
            emojiStatus2 = p0(tL_starGiftUnique);
        } else {
            emojiStatus2 = emojiStatus;
        }
        if (z) {
            TL_account.updateEmojiStatus updateemojistatus = new TL_account.updateEmojiStatus();
            updateemojistatus.emoji_status = emojiStatus;
            TLRPC.User f = getUserConfig().f();
            tL_channels_updateEmojiStatus = updateemojistatus;
            if (f != null) {
                f.emoji_status = emojiStatus2;
                getNotificationCenter().k(sv7.r5, f);
                tL_channels_updateEmojiStatus = updateemojistatus;
            }
        } else {
            TLRPC.TL_channels_updateEmojiStatus tL_channels_updateEmojiStatus2 = new TLRPC.TL_channels_updateEmojiStatus();
            long j2 = -j;
            tL_channels_updateEmojiStatus2.channel = h1(j2);
            tL_channels_updateEmojiStatus2.emoji_status = emojiStatus;
            TLRPC.Chat M0 = M0(Long.valueOf(j2));
            tL_channels_updateEmojiStatus = tL_channels_updateEmojiStatus2;
            if (M0 != null) {
                M0.flags |= 512;
                M0.emoji_status = emojiStatus2;
                b4(M0, true);
                tL_channels_updateEmojiStatus = tL_channels_updateEmojiStatus2;
            }
        }
        getMessagesController().y5(j, emojiStatus2);
        getNotificationCenter().k(2, 524288);
        getConnectionsManager().sendRequest(tL_channels_updateEmojiStatus, new ik1(this, z, h28Var, (byte) 9));
    }

    public final boolean w() {
        if (getUserConfig().X && !F3()) {
            return true;
        }
        return false;
    }

    public final ArrayList w0(ArrayList arrayList) {
        if (!N3()) {
            return arrayList;
        }
        int i = 0;
        while (i < arrayList.size()) {
            TLRPC.TL_messages_stickerSet x0 = s1(this.currentAccount).x0((TLRPC.TL_messages_stickerSet) arrayList.get(i));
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

    public final boolean w2(bb7 bb7Var) {
        if (bb7Var != null && v2(bb7.B0(bb7Var.k))) {
            return true;
        }
        return false;
    }

    public final void w3(long j, long j2) {
        if (!si3.B(j) && j != getUserConfig().e()) {
            am7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new sk7(messagesStorage, j2, j, 0, (byte) 1));
            TLRPC.TL_messages_readMentions tL_messages_readMentions = new TLRPC.TL_messages_readMentions();
            tL_messages_readMentions.peer = j1(j);
            if (j2 != 0) {
                tL_messages_readMentions.top_msg_id = (int) j2;
                tL_messages_readMentions.flags |= 1;
            }
            getConnectionsManager().sendRequest(tL_messages_readMentions, null);
        }
    }

    public final void w4(long j, String str) {
        if (!TextUtils.isEmpty(str)) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i == 0) {
                TLRPC.TL_pendingSuggestion tL_pendingSuggestion = this.z3;
                int i2 = sv7.u1;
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
            TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
            tL_help_dismissSuggestion.suggestion = str;
            if (i == 0) {
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                tL_help_dismissSuggestion.peer = j1(j);
            }
            getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new eh2((byte) 0));
        }
    }

    public final void w5(TLRPC.EmojiStatus emojiStatus, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        v5(0L, emojiStatus, tL_starGiftUnique, null);
    }

    public final boolean x(TLRPC.Dialog dialog) {
        if (dialog != null) {
            if (!si3.B(dialog.id)) {
                boolean x = si3.x(dialog);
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
                    if (bf2.v0(this.currentAccount, X1(Long.valueOf(j)))) {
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
        if (N3() && tL_messages_stickerSet != null) {
            int i = 0;
            for (int i2 = 0; i2 < tL_messages_stickerSet.documents.size(); i2++) {
                try {
                    if (bb7.Y3(tL_messages_stickerSet.documents.get(i2))) {
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_messages_stickerSet.getObjectSize());
                        tL_messages_stickerSet.serializeToStream(nativeByteBuffer);
                        nativeByteBuffer.position(0);
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = new TLRPC.TL_messages_stickerSet();
                        nativeByteBuffer.readInt32(true);
                        tL_messages_stickerSet2.readParams(nativeByteBuffer, true);
                        nativeByteBuffer.reuse();
                        while (i < tL_messages_stickerSet2.documents.size()) {
                            try {
                                if (bb7.Y3(tL_messages_stickerSet2.documents.get(i))) {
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

    public final Long x1() {
        if (this.R3 == null && !this.h5) {
            this.h5 = true;
            getConnectionsManager().sendRequest(new TLRPC.TL_messages_getPaidReactionPrivacy(), null);
        }
        return this.R3;
    }

    public final boolean x2() {
        gs gsVar = this.n4;
        if (gsVar.g3.f() != 0 && gsVar.h3.f() != 0) {
            return true;
        }
        return false;
    }

    public final void x3(long j, int i, long j2) {
        TLRPC.EncryptedChat a1;
        if (j2 != 0 && j != 0) {
            if ((i > 0 || i == Integer.MIN_VALUE) && si3.B(j) && (a1 = a1(Integer.valueOf((int) (j & 4294967295L)))) != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(j2));
                getSecretChatHelper().u(a1, arrayList, null);
                if (i > 0) {
                    int currentTime = getConnectionsManager().getCurrentTime();
                    am7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new zj7(messagesStorage, a1.id, arrayList, 0, currentTime, currentTime));
                }
            }
        }
    }

    public final void x4(yd9 yd9Var, String str) {
        int i;
        yd9 yd9Var2;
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
        uo6 uo6Var = this.U4;
        if (uo6Var != null) {
            long j3 = 0;
            TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) uo6Var.f(0L);
            if (tL_messages_savedReactionsTags == null) {
                uo6 uo6Var2 = this.U4;
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                uo6Var2.k(0L, tL_messages_savedReactionsTags2);
                tL_messages_savedReactionsTags = tL_messages_savedReactionsTags2;
            }
            int i7 = 0;
            int i8 = 0;
            while (true) {
                i = 1;
                if (i8 < tL_messages_savedReactionsTags.tags.size()) {
                    TLRPC.TL_savedReactionTag tL_savedReactionTag = tL_messages_savedReactionsTags.tags.get(i8);
                    yd9Var2 = yd9Var;
                    if (yd9Var2.f(tL_savedReactionTag.reaction)) {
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
                    yd9Var2 = yd9Var;
                    z = false;
                    z2 = false;
                    break;
                }
            }
            if (!z2) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag2 = new TLRPC.TL_savedReactionTag();
                tL_savedReactionTag2.reaction = yd9Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    tL_savedReactionTag2.title = str;
                }
                tL_savedReactionTag2.count = 1;
                tL_messages_savedReactionsTags.tags.add(tL_savedReactionTag2);
                z = true;
            }
            if (z) {
                TLRPC.TL_messages_updateSavedReactionTag tL_messages_updateSavedReactionTag = new TLRPC.TL_messages_updateSavedReactionTag();
                tL_messages_updateSavedReactionTag.reaction = yd9Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    tL_messages_updateSavedReactionTag.flags |= 1;
                    tL_messages_updateSavedReactionTag.title = str;
                }
                getConnectionsManager().sendRequest(tL_messages_updateSavedReactionTag, null);
                Collections.sort(tL_messages_savedReactionsTags.tags, new uf6(this, (byte) 20));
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
                                j2 = qy6.r(j5, j6);
                            } else {
                                throw new NumberFormatException("empty string");
                            }
                        } else {
                            long j7 = j4;
                            i2 = i;
                            if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                                j2 = qy6.r(j7, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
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
                                j2 = qy6.r(j2, j8);
                            } else {
                                throw new NumberFormatException("empty string");
                            }
                        }
                        j4 = qy6.r(j2, tL_savedReactionTag3.count);
                    }
                    i9++;
                    j3 = j;
                    i7 = 0;
                    i = 1;
                }
                tL_messages_savedReactionsTags.hash = j4;
                I4(j3, tL_messages_savedReactionsTags);
                getNotificationCenter().k(sv7.k3, Long.valueOf(j3));
            }
        }
    }

    public final void x5() {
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
                ye7 ye7Var = new ye7(this, (byte) 9);
                this.h4 = ye7Var;
                bm.g3(ye7Var, longValue2 * 1000);
                return;
            }
            return;
        }
        ye7 ye7Var2 = this.h4;
        if (ye7Var2 != null) {
            this.g4 = -1L;
            this.f4 = -1L;
            bm.r(ye7Var2);
        }
    }

    public final void y(long j, int i, long j2) {
        uo6 uo6Var;
        uo6 uo6Var2;
        if (i >= 0) {
            uo6[] uo6VarArr = this.b0;
            if (i < uo6VarArr.length && (uo6Var = uo6VarArr[i]) != null && (uo6Var2 = (uo6) uo6Var.f(j)) != null) {
                uo6Var2.l(j2);
                if (uo6Var2.m() == 0) {
                    uo6Var.l(j);
                }
            }
        }
    }

    public final TLRPC.Peer y1(long j) {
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

    public final boolean y2(long j) {
        ArrayList arrayList = this.K0;
        if (!arrayList.isEmpty() && arrayList.contains(Long.valueOf(j))) {
            return true;
        }
        return false;
    }

    public final void y3(long r13, int r15, org.telegram.tgnet.TLRPC.InputChannel r16, int r17, long r18, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj7.y3(long, int, org.telegram.tgnet.TLRPC$InputChannel, int, long, boolean):void");
    }

    public final void y4(int i, long j, ArrayList arrayList) {
        NativeByteBuffer nativeByteBuffer;
        int objectSize;
        TLRPC.TL_messages_reorderPinnedDialogs tL_messages_reorderPinnedDialogs = new TLRPC.TL_messages_reorderPinnedDialogs();
        tL_messages_reorderPinnedDialogs.folder_id = i;
        tL_messages_reorderPinnedDialogs.force = true;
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
                        if (!si3.B(dialog.id)) {
                            TLRPC.InputPeer j1 = j1(dialog.id);
                            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-dialog.id));
                            if (bf2.Y(M0)) {
                                TLRPC.TL_inputDialogPeerCommunity tL_inputDialogPeerCommunity = new TLRPC.TL_inputDialogPeerCommunity();
                                tL_inputDialogPeerCommunity.community = getMessagesController().h1(M0.id);
                                tL_messages_reorderPinnedDialogs.order.add(tL_inputDialogPeerCommunity);
                                objectSize = tL_inputDialogPeerCommunity.getObjectSize();
                            } else {
                                TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                                tL_inputDialogPeer.peer = j1;
                                tL_messages_reorderPinnedDialogs.order.add(tL_inputDialogPeer);
                                objectSize = tL_inputDialogPeer.getObjectSize();
                            }
                            i2 += objectSize;
                        }
                    }
                }
            }
            am7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ik7(messagesStorage, arrayList2, arrayList3, (byte) 1));
            NativeByteBuffer nativeByteBuffer2 = null;
            try {
                nativeByteBuffer = new NativeByteBuffer(i2 + 12);
            } catch (Exception e) {
                e = e;
            }
            try {
                nativeByteBuffer.writeInt32(16);
                nativeByteBuffer.writeInt32(i);
                nativeByteBuffer.writeInt32(tL_messages_reorderPinnedDialogs.order.size());
                int size2 = tL_messages_reorderPinnedDialogs.order.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    tL_messages_reorderPinnedDialogs.order.get(i4).serializeToStream(nativeByteBuffer);
                }
            } catch (Exception e2) {
                e = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                cg4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j = getMessagesStorage().A(nativeByteBuffer);
                getConnectionsManager().sendRequest(tL_messages_reorderPinnedDialogs, new ud7(this, j, (byte) 7));
            }
            j = getMessagesStorage().A(nativeByteBuffer);
        } else {
            tL_messages_reorderPinnedDialogs.order = arrayList;
        }
        getConnectionsManager().sendRequest(tL_messages_reorderPinnedDialogs, new ud7(this, j, (byte) 7));
    }

    public final void y5(long j, TLRPC.EmojiStatus emojiStatus) {
        int g = si3.g(emojiStatus);
        ConcurrentHashMap concurrentHashMap = this.i4;
        if (g != 0) {
            concurrentHashMap.put(Long.valueOf(j), Integer.valueOf(g));
        } else if (!concurrentHashMap.containsKey(Long.valueOf(j))) {
            return;
        } else {
            concurrentHashMap.remove(Long.valueOf(j));
        }
        x5();
    }

    public final void z(long j, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, xb5 xb5Var) {
        TLRPC.InputChatPhoto inputChatPhoto;
        TLRPC.TL_messages_editChatPhoto tL_messages_editChatPhoto;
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
            TLRPC.TL_channels_editPhoto tL_channels_editPhoto = new TLRPC.TL_channels_editPhoto();
            tL_channels_editPhoto.channel = h1(j);
            tL_channels_editPhoto.photo = inputChatPhoto;
            tL_messages_editChatPhoto = tL_channels_editPhoto;
        } else {
            TLRPC.TL_messages_editChatPhoto tL_messages_editChatPhoto2 = new TLRPC.TL_messages_editChatPhoto();
            tL_messages_editChatPhoto2.chat_id = j;
            tL_messages_editChatPhoto2.photo = inputChatPhoto;
            tL_messages_editChatPhoto = tL_messages_editChatPhoto2;
        }
        getConnectionsManager().sendRequest(tL_messages_editChatPhoto, new mg7(this, tL_inputChatPhoto, fileLocation, fileLocation2, str, j, xb5Var), 64);
    }

    public final String z1(long j) {
        return A1(j, false);
    }

    public final boolean z2(TLRPC.Chat chat, TLRPC.User user) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        if (chat != null && user != null) {
            if (tlc.D(user)) {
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

    public final void z3(bb7 bb7Var) {
        if (bb7Var.r1) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (bb7Var.k.mentioned) {
            am7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new sk7(messagesStorage, bb7Var.f1(), -bb7Var.k.peer_id.channel_id, bb7.B0(bb7Var.k), (byte) 0));
        }
        arrayList.add(Integer.valueOf(bb7Var.f1()));
        long B0 = bb7.B0(bb7Var.k);
        getMessagesStorage().V0(0, 0, B0, arrayList);
        getNotificationCenter().k(sv7.E0, Long.valueOf(B0), arrayList);
        int f1 = bb7Var.f1();
        TLRPC.Message message = bb7Var.k;
        if (f1 < 0) {
            x3(bb7.B0(message), Integer.MIN_VALUE, bb7Var.k.random_id);
        } else if (message.peer_id.channel_id != 0) {
            TLRPC.TL_channels_readMessageContents tL_channels_readMessageContents = new TLRPC.TL_channels_readMessageContents();
            tL_channels_readMessageContents.channel = h1(bb7Var.k.peer_id.channel_id);
            tL_channels_readMessageContents.id.add(Integer.valueOf(bb7Var.f1()));
            getConnectionsManager().sendRequest(tL_channels_readMessageContents, new eh2((byte) 0));
        } else {
            TLRPC.TL_messages_readMessageContents tL_messages_readMessageContents = new TLRPC.TL_messages_readMessageContents();
            tL_messages_readMessageContents.id.add(Integer.valueOf(bb7Var.f1()));
            getConnectionsManager().sendRequest(tL_messages_readMessageContents, new xd7(this, (byte) 1));
        }
    }

    public final void z4(int i, long j, boolean z) {
        x6b x6bVar = new x6b(j, i);
        HashSet hashSet = this.i5;
        if (hashSet.contains(x6bVar)) {
            return;
        }
        hashSet.add(x6bVar);
        this.j5.add(new Pair(x6bVar, new AtomicBoolean(z)));
        ye7 ye7Var = this.k5;
        bm.r(ye7Var);
        bm.f3(ye7Var);
    }

    public final void z5(ri7 ri7Var) {
        ri7 ri7Var2;
        TLRPC.EncryptedChat a1;
        TLRPC.Chat M0;
        ArrayList arrayList = this.y;
        if (ri7Var != null) {
            ArrayList arrayList2 = ri7Var.k;
            ArrayList arrayList3 = ri7Var.l;
            arrayList2.clear();
            arrayList3.clear();
            this.t4 = ri7Var;
            try {
                Collections.sort(arrayList, this.u4);
            } catch (Exception e) {
                cg4.g(e, true);
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
                boolean z = dialog instanceof TLRPC.TL_dialogCommunity;
                if ((dialog instanceof TLRPC.TL_dialog) || z) {
                    long j = dialog.id;
                    if (!z || (M0 = M0(Long.valueOf(-j))) == null || M0.collapsed_in_dialogs) {
                        if (si3.B(j) && (a1 = a1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = a1.user_id;
                        }
                        long j2 = j;
                        ri7Var2 = ri7Var;
                        if (ri7Var2.b(getAccountInstance(), j2, dialog, false)) {
                            if (x(dialog)) {
                                arrayList3.add(dialog);
                            }
                            arrayList2.add(dialog);
                        }
                        i++;
                        ri7Var = ri7Var2;
                    }
                }
                ri7Var2 = ri7Var;
                i++;
                ri7Var = ri7Var2;
            }
            D3(ri7Var, arrayList2);
            try {
                Collections.sort(arrayList, this.v4);
            } catch (Exception unused) {
            }
        }
    }
}
