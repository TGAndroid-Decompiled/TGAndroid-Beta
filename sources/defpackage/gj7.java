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
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class gj7 extends ph0 implements uv7 {
    public static final int A5 = 1050111;
    public static final int B5 = 31;
    public static volatile gj7[] C5 = new gj7[4];
    public static final Object[] D5 = new Object[4];
    public static volatile long y5;
    public static volatile long z5;
    public final xo6 A0;
    public final xo6 A1;
    public String A2;
    public Set A3;
    public final ye7 A4;
    public boolean B0;
    public final HashMap B1;
    public String B2;
    public Set B3;
    public final uf6 B4;
    public final LongSparseIntArray C0;
    public final xo6 C1;
    public boolean C2;
    public vic C3;
    public a81 C4;
    public int D0;
    public final HashMap D1;
    public int D2;
    public ArrayList D3;
    public int D4;
    public boolean E0;
    public final xo6 E1;
    public int E2;
    public HashSet E3;
    public int E4;
    public final xo6 F0;
    public final HashMap F1;
    public final yt6 F2;
    public String F3;
    public final sd7 F4;
    public final xo6 G0;
    public final xo6 G1;
    public final sd7 G2;
    public HashMap G3;
    public final sd7 G4;
    public final ArrayList H;
    public int H0;
    public final xo6 H1;
    public long H2;
    public HashMap H3;
    public final xo6 H4;
    public final ArrayList I;
    public long I0;
    public final xo6 I1;
    public int I2;
    public boolean I3;
    public final xo6 I4;
    public final ArrayList J;
    public final SparseIntArray J0;
    public final xo6 J1;
    public byte J2;
    public boolean J3;
    public long J4;
    public final ArrayList K;
    public final SparseIntArray K0;
    public final xo6 K1;
    public boolean K2;
    public l01 K3;
    public final Set K4;
    public final ArrayList L;
    public ArrayList L0;
    public final xo6 L1;
    public String L2;
    public l01 L3;
    public final boolean L4;
    public final ArrayList M;
    public ArrayList M0;
    public final xo6 M1;
    public final xo6 M2;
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
    public final xo6 O1;
    public String O2;
    public int O3;
    public ArrayList O4;
    public final ArrayList P;
    public boolean P0;
    public final ArrayList P1;
    public vie P2;
    public Set P3;
    public final LongSparseIntArray P4;
    public final ni7[] Q;
    public boolean Q0;
    public final HashMap Q1;
    public m6f Q2;
    public Set Q3;
    public final LongSparseIntArray Q4;
    public int R;
    public final ArrayList R0;
    public boolean R1;
    public final ei7 R2;
    public long R3;
    public final LongSparseIntArray R4;
    public boolean S;
    public final xo6 S0;
    public int S1;
    public String S2;
    public Set S3;
    public final xo6 S4;
    public final SparseArray T;
    public final LongSparseLongArray T0;
    public xo6 T1;
    public int T2;
    public long T3;
    public final HashSet T4;
    public final ConcurrentHashMap U;
    public final LongSparseIntArray U0;
    public xo6 U1;
    public final byte U2;
    public Long U3;
    public boolean U4;
    public final ConcurrentHashMap V;
    public final xo6 V0;
    public yg7 V1;
    public int V2;
    public boolean V3;
    public b0c V4;
    public final xo6 W;
    public final xo6 W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public HashMap W4;
    public final xo6 X;
    public final xo6 X0;
    public final SparseIntArray X1;
    public int X2;
    public String X3;
    public HashSet X4;
    public final xo6 Y;
    public final xo6 Y0;
    public final SparseBooleanArray Y1;
    public int Y2;
    public HashSet Y3;
    public xo6 Y4;
    public final LongSparseIntArray Z;
    public final xo6 Z0;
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
    public final xo6 b5;
    public final ConcurrentHashMap c;
    public xo6 c0;
    public final ArrayList c1;
    public boolean c2;
    public final int c3;
    public final SharedPreferences c4;
    public final HashSet c5;
    public final ConcurrentHashMap d;
    public xo6 d0;
    public long d1;
    public boolean d2;
    public final int d3;
    public final SharedPreferences d4;
    public final sd7 d5;
    public final ConcurrentHashMap e;
    public final xo6[] e0;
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
    public cad f5;
    public final LongSparseIntArray g0;
    public final xo6 g1;
    public boolean g2;
    public int g3;
    public int g4;
    public final gi7 g5;
    public final HashMap h;
    public int h0;
    public final xo6 h1;
    public boolean h2;
    public int h3;
    public ew2 h4;
    public boolean h5;
    public final SparseArray i0;
    public final xo6 i1;
    public long i2;
    public final int i3;
    public long i4;
    public ArrayList i5;
    public deb j0;
    public final xo6 j1;
    public boolean j2;
    public final int j3;
    public long j4;
    public long j5;
    public s1a k0;
    public VoIPDebugToSend k1;
    public vcd k2;
    public int k3;
    public sd7 k4;
    public f3d k5;
    public w3f l0;
    public final xo6 l1;
    public ebd l2;
    public int l3;
    public final ConcurrentHashMap l4;
    public boolean l5;
    public boolean m0;
    public final HashSet m1;
    public final SparseIntArray m2;
    public int m3;
    public final tte m4;
    public final HashSet m5;
    public final ArrayList n;
    public ki1 n0;
    public final LongSparseLongArray n1;
    public ArrayList n2;
    public String n3;
    public final p71 n4;
    public final HashSet n5;
    public boolean o0;
    public final ConcurrentHashMap o1;
    public j2d o2;
    public int o3;
    public final i0f o4;
    public final sd7 o5;
    public final xo6 p0;
    public final int p1;
    public int p2;
    public int p3;
    public rd p4;
    public final LongSparseArray p5;
    public final ArrayList q0;
    public final HashSet q1;
    public boolean q2;
    public boolean q3;
    public nc q4;
    public final HashMap q5;
    public final xo6 r;
    public final ArrayList r0;
    public final HashSet r1;
    public int r2;
    public boolean r3;
    public final ss r4;
    public aj7 r5;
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
    public jbd u5;
    public final LongSparseIntArray v0;
    public final xo6 v1;
    public yxb v2;
    public String v3;
    public final HashMap v4;
    public final yg7 v5;
    public final SparseArray w;
    public final xo6 w0;
    public final LongSparseIntArray w1;
    public boolean w2;
    public String w3;
    public final ArrayList w4;
    public v4d w5;
    public final xo6 x;
    public final LongSparseIntArray x0;
    public final SparseIntArray x1;
    public long x2;
    public int x3;
    public ni7 x4;
    public final hi7 x5;
    public final ArrayList y;
    public final xo6 y0;
    public final xo6 y1;
    public int y2;
    public String y3;
    public final ye7 y4;
    public final xo6 z0;
    public final xo6 z1;
    public String z2;
    public String z3;
    public final ye7 z4;

    static {
        for (int i = 0; i < 4; i++) {
            D5[i] = new Object();
        }
    }

    public gj7(int i) {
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
        this.r = new xo6();
        this.s = new ArrayList();
        this.w = new SparseArray();
        this.x = new xo6();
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
        this.Q = new ni7[2];
        this.R = Integer.MAX_VALUE;
        this.T = new SparseArray();
        this.U = new ConcurrentHashMap(100, 1.0f, 2);
        this.V = new ConcurrentHashMap(100, 1.0f, 2);
        this.W = new xo6();
        this.X = new xo6();
        this.Y = new xo6();
        this.Z = new LongSparseIntArray();
        this.a0 = new SparseArray();
        this.b0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.c0 = new xo6();
        this.d0 = new xo6();
        this.e0 = new xo6[12];
        this.f0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.g0 = new LongSparseIntArray();
        this.i0 = new SparseArray();
        this.p0 = new xo6();
        this.q0 = new ArrayList();
        this.r0 = new ArrayList();
        this.s0 = new ArrayList();
        this.t0 = new ArrayList();
        this.u0 = new ArrayList();
        this.v0 = new LongSparseIntArray();
        this.w0 = new xo6();
        this.x0 = new LongSparseIntArray();
        this.y0 = new xo6();
        this.z0 = new xo6();
        this.A0 = new xo6();
        this.B0 = false;
        this.C0 = new LongSparseIntArray();
        this.D0 = -1;
        this.F0 = new xo6();
        this.G0 = new xo6();
        this.J0 = new SparseIntArray();
        this.K0 = new SparseIntArray();
        this.L0 = new ArrayList();
        this.M0 = null;
        this.N0 = new ArrayList();
        this.O0 = new SparseArray();
        this.R0 = new ArrayList();
        this.S0 = new xo6();
        this.T0 = new LongSparseLongArray();
        this.U0 = new LongSparseIntArray();
        this.V0 = new xo6();
        this.W0 = new xo6();
        this.X0 = new xo6();
        this.Y0 = new xo6();
        this.Z0 = new xo6();
        this.a1 = new ArrayList();
        this.b1 = new ArrayList();
        this.c1 = new ArrayList();
        this.g1 = new xo6();
        this.h1 = new xo6();
        this.i1 = new xo6();
        this.j1 = new xo6();
        this.l1 = new xo6();
        this.m1 = new HashSet();
        this.n1 = new LongSparseLongArray();
        this.o1 = new ConcurrentHashMap();
        this.p1 = ConnectionsManager.generateClassGuid();
        this.q1 = new HashSet();
        this.r1 = new HashSet();
        this.s1 = new HashSet();
        this.t1 = new HashSet();
        this.u1 = new LongSparseLongArray();
        this.v1 = new xo6();
        this.w1 = new LongSparseIntArray();
        this.x1 = new SparseIntArray();
        this.y1 = new xo6();
        this.z1 = new xo6();
        this.A1 = new xo6();
        this.B1 = new HashMap();
        this.C1 = new xo6();
        this.D1 = new HashMap();
        this.E1 = new xo6();
        this.F1 = new HashMap();
        this.G1 = new xo6();
        this.H1 = new xo6();
        this.I1 = new xo6();
        this.J1 = new xo6();
        this.K1 = new xo6();
        this.L1 = new xo6();
        this.M1 = new xo6();
        this.N1 = new ArrayList();
        this.O1 = new xo6();
        this.P1 = new ArrayList();
        this.Q1 = new HashMap();
        this.X1 = new SparseIntArray();
        this.Y1 = new SparseBooleanArray();
        this.Z1 = new SparseBooleanArray();
        this.a2 = new SparseBooleanArray();
        this.e2 = true;
        this.m2 = new SparseIntArray();
        this.n2 = new ArrayList();
        this.F2 = new yt6((byte) 3);
        this.G2 = new sd7(this, (byte) 9);
        this.M2 = new xo6();
        this.N2 = new HashMap();
        this.R2 = new ei7(this);
        this.U2 = (byte) 100;
        this.t3 = true;
        this.D3 = new ArrayList();
        this.G3 = new HashMap();
        this.H3 = new HashMap();
        this.S3 = new HashSet();
        this.l4 = new ConcurrentHashMap();
        this.r4 = new ss(this.currentAccount);
        this.t4 = new SparseArray();
        HashSet hashSet = new HashSet();
        this.u4 = hashSet;
        this.v4 = new HashMap();
        this.w4 = new ArrayList();
        this.y4 = new ye7(this, (byte) 0);
        this.z4 = new ye7(this, (byte) 1);
        this.A4 = new ye7(this, (byte) 2);
        this.B4 = new uf6(this, (byte) 17);
        this.F4 = new sd7(this, (byte) 12);
        this.G4 = new sd7(this, (byte) 16);
        this.H4 = new xo6();
        this.I4 = new xo6();
        this.K4 = DesugarCollections.synchronizedSet(new HashSet());
        this.L4 = true;
        this.M4 = (byte) 2;
        this.N4 = (byte) 3;
        this.O4 = new ArrayList();
        this.P4 = new LongSparseIntArray();
        this.Q4 = new LongSparseIntArray();
        this.R4 = new LongSparseIntArray();
        this.S4 = new xo6();
        this.T4 = new HashSet();
        this.b5 = new xo6();
        this.c5 = new HashSet();
        this.d5 = new sd7(this, (byte) 17);
        this.g5 = new gi7(this);
        this.m5 = new HashSet();
        this.n5 = new HashSet();
        this.o5 = new sd7(this, (byte) 18);
        this.p5 = new LongSparseArray();
        this.q5 = new HashMap();
        this.v5 = new yg7(this, (byte) 13);
        this.x5 = new hi7(this);
        xt5.z();
        getMessagesStorage();
        getLocationController();
        nm.h3(new yg7(this, (byte) 18));
        h();
        if (this.currentAccount == 0) {
            this.c4 = a.b.getSharedPreferences("Notifications", 0);
            l = a.b.getSharedPreferences("mainconfig", 0);
            this.d4 = l;
            this.e4 = a.b.getSharedPreferences("emoji", 0);
        } else {
            this.c4 = mq1.l(new StringBuilder("Notifications"), this.currentAccount, a.b, 0);
            l = mq1.l(new StringBuilder("mainconfig"), this.currentAccount, a.b, 0);
            this.d4 = l;
            this.e4 = mq1.l(new StringBuilder("emoji"), this.currentAccount, a.b, 0);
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
        this.Y3 = (HashSet) Collection.EL.stream(this.d4.getStringSet("whitelistedBots", new HashSet())).map(new v10((byte) 14)).collect(Collectors.toCollection(new kn1((byte) 1)));
        String string2 = this.d4.getString("starsGroupcallMessageLimits", null);
        if (string2 != null && string2.length() != 0) {
            try {
                a = DesugarArrays.stream(string2.split(",")).mapToInt(new tn((byte) 8)).toArray();
            } catch (Exception e) {
                tg4.g(e, true);
                a = rm5.a();
            }
        } else {
            a = rm5.a();
        }
        this.Z3 = a;
        this.X3 = this.d4.getString("storiesPosting", "enabled");
        this.K3 = l01.e(0, this.d4.getString("peerColors", ""));
        this.L3 = l01.e(1, this.d4.getString("profilePeerColors", ""));
        SharedPreferences sharedPreferences = this.d4;
        boolean z2 = y21.a;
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
        this.a4 = DesugarArrays.stream(this.d4.getString("tonStakediceStakeSuggestedAmounts", "100000000,1000000000,2000000000,5000000000,10000000000,20000000000").split(",")).mapToLong(new pf((byte) 1)).toArray();
        this.b4 = (int[][]) DesugarArrays.stream(this.d4.getString("stargiftsCraftAttributesPermilles", "90,,80,200,,70,190,460,,60,180,450,1000").split(",,")).map(new v10((byte) 11)).toArray(new nd7((byte) 0));
        ss ssVar = this.r4;
        SharedPreferences sharedPreferences2 = this.d4;
        ssVar.getClass();
        String[] strArr = ss.W3;
        int i4 = 0;
        SharedPreferences.Editor editor = null;
        for (int i5 = 5; i4 < i5; i5 = 5) {
            String str2 = strArr[i4];
            if (sharedPreferences2.contains(str2)) {
                SharedPreferences.Editor edit = editor == null ? sharedPreferences2.edit() : editor;
                edit.remove(str2);
                editor = edit;
            }
            i4++;
        }
        if (editor != null) {
            editor.apply();
        }
        for (au2 au2Var : ((HashMap) ssVar.a.b).values()) {
            au2Var.d(sharedPreferences2);
        }
        this.r4.R0.a(new sd7(this, (byte) 0));
        this.r4.J1.a(new sd7(this, (byte) 1));
        sd7 sd7Var = new sd7(this, (byte) 7);
        this.r4.O3.a(sd7Var);
        this.r4.P3.a(sd7Var);
        this.r4.Q3.a(new yt6((byte) 2));
        this.r4.I0.a(new sd7(this, (byte) 11));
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
        nm.h3(new sd7(this, (byte) 8));
        y21.h = this.d4.getString("googleAuthClientId", y21.h);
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
            for (int i6 = 0; i6 < split.length; i6++) {
                sparseIntArray.put(Integer.parseInt(split[i6]), i6);
            }
        }
        SparseIntArray sparseIntArray2 = this.K0;
        String string4 = this.d4.getString("businessFeaturesTypesToPosition", null);
        sparseIntArray2.clear();
        if (string4 != null) {
            String[] split2 = string4.split("_");
            for (int i7 = 0; i7 < split2.length; i7++) {
                sparseIntArray2.put(Integer.parseInt(split2[i7]), i7);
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
            this.G3.put("🎯", new ri7(62, 6));
        } else {
            try {
                byte[] decode = Base64.decode(string5, 0);
                if (decode != null) {
                    SerializedData serializedData = new SerializedData(decode);
                    int readInt32 = serializedData.readInt32(true);
                    for (int i8 = 0; i8 < readInt32; i8++) {
                        this.G3.put(serializedData.readString(true), new ri7(serializedData.readInt32(true), serializedData.readInt32(true)));
                    }
                    serializedData.cleanup();
                }
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
        }
        String string6 = this.d4.getString("emojiSounds", null);
        if (string6 != null) {
            try {
                byte[] decode2 = Base64.decode(string6, 0);
                if (decode2 != null) {
                    SerializedData serializedData2 = new SerializedData(decode2);
                    int readInt322 = serializedData2.readInt32(true);
                    for (int i9 = 0; i9 < readInt322; i9++) {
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
                tg4.g(e3, true);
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
                    for (int i10 = 0; i10 < readInt323; i10++) {
                        this.D3.add(serializedData3.readString(true));
                    }
                    serializedData3.cleanup();
                }
            } catch (Exception e4) {
                tg4.g(e4, true);
            }
        }
        nm.i3(new sd7(this, (byte) 12), 2000L);
        nm.i3(new yg7(this, (byte) 13), 2000L);
        nm.i3(new sd7(this, (byte) 13), 400L);
        ?? ph0Var = new ph0(i);
        ph0Var.a = new xo6();
        ph0Var.b = new xo6();
        ph0Var.c = new LongSparseIntArray();
        ph0Var.d = new LongSparseIntArray();
        ph0Var.e = new xo6();
        ph0Var.f = new xo6();
        ph0Var.h = new LongSparseLongArray();
        ph0Var.n = new LongSparseIntArray();
        new LongSparseIntArray();
        ph0Var.r = new LongSparseIntArray();
        ph0Var.s = new xo6();
        this.m4 = ph0Var;
        this.n4 = new p71(i);
        this.o4 = new i0f(this);
        Utilities.e.b(new sd7(this, (byte) 14));
    }

    public static ArrayList A0(ezc ezcVar, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (ezcVar != null) {
            if (cls.isInstance(ezcVar.update)) {
                zsc zscVar = ezcVar.update;
                ezcVar.update = null;
                arrayList.add((zsc) cls.cast(zscVar));
            }
            if (ezcVar.updates != null) {
                int i = 0;
                while (i < ezcVar.updates.size()) {
                    if (cls.isInstance(ezcVar.updates.get(i))) {
                        arrayList.add((zsc) cls.cast(ezcVar.updates.remove(i)));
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

    public static boolean J2(qzc qzcVar) {
        if (qzcVar != null && qzcVar.premium && !O2(qzcVar)) {
            return true;
        }
        return false;
    }

    public static int J3(ArrayList arrayList) {
        TLRPC.Message message;
        int i;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; arrayList != null && i3 < arrayList.size(); i3++) {
            xa7 xa7Var = (xa7) arrayList.get(i3);
            if (xa7Var != null && (message = xa7Var.k) != null && (i = message.date) > i2) {
                i2 = i;
            }
        }
        return i2;
    }

    public static boolean O2(qzc qzcVar) {
        if (qzcVar != null) {
            if (!qzcVar.support) {
                long j = qzcVar.id;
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

    public static boolean U2(rzc rzcVar) {
        if (rzcVar != null) {
            if (!rzcVar.noforwards_peer_enabled && !rzcVar.noforwards_my_enabled) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static long W1(zsc zscVar) {
        if (zscVar instanceof dwc) {
            return ((dwc) zscVar).message.peer_id.channel_id;
        }
        if (zscVar instanceof uuc) {
            return ((uuc) zscVar).message.peer_id.channel_id;
        }
        if (zscVar instanceof hxc) {
            return ((hxc) zscVar).channel_id;
        }
        if (zscVar instanceof otc) {
            return ((otc) zscVar).channel_id;
        }
        if (zscVar instanceof ntc) {
            return ((ntc) zscVar).channel_id;
        }
        if (zscVar instanceof rtc) {
            return ((rtc) zscVar).channel_id;
        }
        if (zscVar instanceof qtc) {
            return ((qtc) zscVar).channel_id;
        }
        if (zscVar instanceof mtc) {
            return ((mtc) zscVar).channel_id;
        }
        if (zscVar instanceof ltc) {
            return ((ltc) zscVar).channel_id;
        }
        if (zscVar instanceof utc) {
            return ((utc) zscVar).channel_id;
        }
        if (zscVar instanceof guc) {
            return ((guc) zscVar).channel_id;
        }
        if (zscVar instanceof kuc) {
            return ((kuc) zscVar).peer.channel_id;
        }
        if (zscVar instanceof gxc) {
            return ((gxc) zscVar).channel_id;
        }
        if (zscVar instanceof xwc) {
            return ((xwc) zscVar).peer.channel_id;
        }
        if (zscVar instanceof ywc) {
            return ((ywc) zscVar).peer.channel_id;
        }
        if (zscVar instanceof exc) {
            return ((exc) zscVar).channel_id;
        }
        if (zscVar instanceof fxc) {
            return ((fxc) zscVar).channel_id;
        }
        if (zscVar instanceof stc) {
            return ((stc) zscVar).channel_id;
        }
        if (zscVar instanceof vwc) {
            return ((vwc) zscVar).channel_id;
        }
        if (zscVar instanceof ttc) {
            return ((ttc) zscVar).channel_id;
        }
        if (y21.a) {
            tg4.d("trying to get unknown update channel_id for " + zscVar);
            return 0L;
        }
        return 0L;
    }

    public static int X1(zsc zscVar) {
        if (zscVar instanceof juc) {
            return ((juc) zscVar).pts;
        }
        if (zscVar instanceof kuc) {
            return ((kuc) zscVar).pts;
        }
        if (zscVar instanceof dwc) {
            return ((dwc) zscVar).pts;
        }
        if (zscVar instanceof mxc) {
            return ((mxc) zscVar).pts;
        }
        if (zscVar instanceof gwc) {
            return ((gwc) zscVar).pts;
        }
        if (zscVar instanceof xuc) {
            return ((xuc) zscVar).pts;
        }
        if (zscVar instanceof czc) {
            return ((czc) zscVar).pts;
        }
        if (zscVar instanceof lxc) {
            return ((lxc) zscVar).pts;
        }
        if (zscVar instanceof utc) {
            return ((utc) zscVar).pts;
        }
        if (zscVar instanceof guc) {
            return ((guc) zscVar).pts;
        }
        if (zscVar instanceof uuc) {
            return ((uuc) zscVar).pts;
        }
        if (zscVar instanceof nxc) {
            return ((nxc) zscVar).pts;
        }
        if (zscVar instanceof rtc) {
            return ((rtc) zscVar).pts;
        }
        if (zscVar instanceof evc) {
            return ((evc) zscVar).pts;
        }
        if (zscVar instanceof vwc) {
            return ((vwc) zscVar).pts;
        }
        if (zscVar instanceof zwc) {
            return ((zwc) zscVar).pts;
        }
        if (zscVar instanceof yvc) {
            return ((yvc) zscVar).pts;
        }
        return 0;
    }

    public static int Y1(zsc zscVar) {
        if (zscVar instanceof juc) {
            return ((juc) zscVar).pts_count;
        }
        if (zscVar instanceof kuc) {
            return ((kuc) zscVar).pts_count;
        }
        if (zscVar instanceof dwc) {
            return ((dwc) zscVar).pts_count;
        }
        if (zscVar instanceof mxc) {
            return ((mxc) zscVar).pts_count;
        }
        if (zscVar instanceof gwc) {
            return ((gwc) zscVar).pts_count;
        }
        if (zscVar instanceof xuc) {
            return ((xuc) zscVar).pts_count;
        }
        if (zscVar instanceof czc) {
            return ((czc) zscVar).pts_count;
        }
        if (zscVar instanceof lxc) {
            return ((lxc) zscVar).pts_count;
        }
        if (zscVar instanceof utc) {
            return ((utc) zscVar).pts_count;
        }
        if (zscVar instanceof guc) {
            return ((guc) zscVar).pts_count;
        }
        if (zscVar instanceof uuc) {
            return ((uuc) zscVar).pts_count;
        }
        if (zscVar instanceof nxc) {
            return ((nxc) zscVar).pts_count;
        }
        if (zscVar instanceof evc) {
            return ((evc) zscVar).pts_count;
        }
        if (zscVar instanceof vwc) {
            return ((vwc) zscVar).pts_count;
        }
        if (zscVar instanceof zwc) {
            return ((zwc) zscVar).pts_count;
        }
        if (zscVar instanceof yvc) {
            return ((yvc) zscVar).pts_count;
        }
        return 0;
    }

    public static int Z1(zsc zscVar) {
        if ((zscVar instanceof gwc) || (zscVar instanceof nxc) || (zscVar instanceof lxc) || (zscVar instanceof mxc) || (zscVar instanceof juc) || (zscVar instanceof czc) || (zscVar instanceof xuc) || (zscVar instanceof evc) || (zscVar instanceof zwc) || (zscVar instanceof yvc)) {
            return 0;
        }
        if (zscVar instanceof ewc) {
            return 1;
        }
        if ((zscVar instanceof dwc) || (zscVar instanceof guc) || (zscVar instanceof uuc) || (zscVar instanceof utc) || (zscVar instanceof vwc)) {
            return 2;
        }
        if (zscVar instanceof kuc) {
            if (!(((kuc) zscVar).peer instanceof pic)) {
                return 0;
            }
            return 2;
        }
        return 3;
    }

    public static String Z2(int[] iArr) {
        return (String) DesugarArrays.stream(iArr).mapToObj(new nd7((byte) 1)).collect(Collectors.joining(","));
    }

    public static String d2(qzc qzcVar) {
        String str = qzcVar.first_name;
        if (str != null && str.length() > 0) {
            return nm.E2(qzcVar.first_name);
        }
        String str2 = qzcVar.last_name;
        if (str2 != null && str2.length() > 0) {
            return nm.E2(qzcVar.last_name);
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

    public static u1d h2(vie vieVar) {
        ?? tLObject = new TLObject();
        tLObject.blur = vieVar.i;
        tLObject.motion = vieVar.j;
        int i = vieVar.d;
        if (i != 0) {
            tLObject.background_color = i & 16777215;
            int i2 = tLObject.flags;
            tLObject.intensity = (int) (vieVar.k * 100.0f);
            tLObject.flags = i2 | 9;
        } else {
            float f = vieVar.k;
            if (f > 0.0f) {
                tLObject.intensity = (int) (f * 100.0f);
                tLObject.flags |= 8;
            }
        }
        int i3 = vieVar.e;
        if (i3 != 0) {
            tLObject.second_background_color = i3 & 16777215;
            tLObject.rotation = nm.u1(vieVar.h, true);
            tLObject.flags |= 16;
        }
        int i4 = vieVar.f;
        if (i4 != 0) {
            tLObject.third_background_color = i4 & 16777215;
            tLObject.flags |= 32;
        }
        int i5 = vieVar.g;
        if (i5 != 0) {
            tLObject.fourth_background_color = i5 & 16777215;
            tLObject.flags |= 64;
        }
        return tLObject;
    }

    public static boolean i2(String str, ArrayList arrayList) {
        String lowerCase = str.toLowerCase();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            String lowerCase2 = ((i2d) arrayList.get(i)).domain.toLowerCase();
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

    public static h2c k1(tub tubVar) {
        if (pe2.T(tubVar)) {
            if (tubVar.access_hash == 0 && tubVar.fromMessageDialogId != 0 && tubVar.fromMessageId != 0) {
                ?? tLObject = new TLObject();
                tLObject.channel_id = tubVar.id;
                tLObject.peer = w1(b6f.w0).n1(tubVar.fromMessageDialogId);
                tLObject.msg_id = tubVar.fromMessageId;
                return tLObject;
            }
            ?? tLObject2 = new TLObject();
            tLObject2.channel_id = tubVar.id;
            tLObject2.access_hash = tubVar.access_hash;
            return tLObject2;
        }
        return new TLObject();
    }

    public static void l0(ArrayList arrayList, i2d i2dVar) {
        boolean z;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            i2d i2dVar2 = (i2d) arrayList.get(i);
            if (i2dVar2 == i2dVar) {
                z = true;
            } else if (i2dVar2 != null && i2dVar != null) {
                z = TextUtils.equals(i2dVar2.domain.toLowerCase(), i2dVar.domain.toLowerCase());
            } else {
                z = false;
            }
            if (z) {
                arrayList.remove(i);
                i--;
                size--;
            }
            i++;
        }
    }

    public static b5c l1(int i) {
        ?? tLObject = new TLObject();
        tLObject.id = i;
        return tLObject;
    }

    public static ArrayList m1(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(l1(((Integer) arrayList.get(i)).intValue()));
        }
        return arrayList2;
    }

    public static void m5(String str, e eVar) {
        if (eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getParentActivity());
            String M0 = ki6.M0(2131751377, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            HashMap hashMap = new HashMap();
            int i = aje.F5;
            hashMap.put("info1", Integer.valueOf(eVar.getThemedColor(i)));
            hashMap.put("info2", Integer.valueOf(eVar.getThemedColor(i)));
            alertDialog$Builder.l(2131624128, 52, eVar.getThemedColor(i), hashMap);
            zeVar.a0 = true;
            alertDialog$Builder.j(ki6.M0(2131751964, null), null);
            zeVar.X = str;
            eVar.showDialog(zeVar);
        }
    }

    public static p5c o1(tub tubVar) {
        if (pe2.T(tubVar)) {
            if (tubVar != null && tubVar.access_hash == 0 && tubVar.fromMessageDialogId != 0 && tubVar.fromMessageId != 0) {
                ?? tLObject = new TLObject();
                tLObject.channel_id = tubVar.id;
                tLObject.peer = w1(b6f.w0).n1(tubVar.fromMessageDialogId);
                tLObject.msg_id = tubVar.fromMessageId;
                return tLObject;
            }
            ?? tLObject2 = new TLObject();
            tLObject2.channel_id = tubVar.id;
            tLObject2.access_hash = tubVar.access_hash;
            return tLObject2;
        }
        ?? tLObject3 = new TLObject();
        tLObject3.chat_id = tubVar.id;
        return tLObject3;
    }

    public static TLRPC.TL_emojiStatusCollectible q0(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = new TLRPC.TL_emojiStatusCollectible();
        tL_emojiStatusCollectible.collectible_id = tL_starGiftUnique.id;
        tpc tpcVar = (tpc) o5b.i(tL_starGiftUnique.attributes, tpc.class);
        rpc rpcVar = (rpc) o5b.i(tL_starGiftUnique.attributes, rpc.class);
        xpc xpcVar = (xpc) o5b.i(tL_starGiftUnique.attributes, xpc.class);
        tL_emojiStatusCollectible.title = tL_starGiftUnique.title + " #" + tL_starGiftUnique.num;
        if (tpcVar != null) {
            tL_emojiStatusCollectible.document_id = tpcVar.document.id;
        }
        if (xpcVar != null) {
            tL_emojiStatusCollectible.pattern_document_id = xpcVar.document.id;
        }
        if (rpcVar != null) {
            tL_emojiStatusCollectible.center_color = rpcVar.center_color;
            tL_emojiStatusCollectible.edge_color = rpcVar.edge_color;
            tL_emojiStatusCollectible.text_color = rpcVar.text_color;
            tL_emojiStatusCollectible.pattern_color = rpcVar.pattern_color;
        }
        return tL_emojiStatusCollectible;
    }

    public static p5c q1(qzc qzcVar) {
        if (qzcVar != null && qzcVar.access_hash == 0 && qzcVar.fromMessageDialogId != 0 && qzcVar.fromMessageId != 0) {
            ?? tLObject = new TLObject();
            tLObject.user_id = qzcVar.id;
            tLObject.peer = w1(b6f.w0).n1(qzcVar.fromMessageDialogId);
            tLObject.msg_id = qzcVar.fromMessageId;
            return tLObject;
        }
        ?? tLObject2 = new TLObject();
        tLObject2.user_id = qzcVar.id;
        tLObject2.access_hash = qzcVar.access_hash;
        return tLObject2;
    }

    public static p5c r1(TLObject tLObject) {
        if (tLObject instanceof qzc) {
            return q1((qzc) tLObject);
        }
        if (tLObject instanceof tub) {
            return o1((tub) tLObject);
        }
        return null;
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

    public static void u0(long j, TLObject tLObject, ArrayList arrayList) {
        int i = 0;
        if (tLObject instanceof qzc) {
            qzc qzcVar = (qzc) tLObject;
            if (qzcVar.access_hash == 0 && qzcVar.fromMessageDialogId == 0 && arrayList != null) {
                while (i < arrayList.size()) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                    if (fj3.n(message.from_id) == qzcVar.id) {
                        qzcVar.fromMessageDialogId = j;
                        qzcVar.fromMessageId = message.id;
                        return;
                    }
                    i++;
                }
            }
        } else if (tLObject instanceof tub) {
            tub tubVar = (tub) tLObject;
            if (tubVar.access_hash == 0 && tubVar.fromMessageDialogId == 0 && arrayList != null) {
                while (i < arrayList.size()) {
                    TLRPC.Message message2 = (TLRPC.Message) arrayList.get(i);
                    if (fj3.n(message2.from_id) == (-tubVar.id)) {
                        tubVar.fromMessageDialogId = j;
                        tubVar.fromMessageId = message2.id;
                        return;
                    }
                    i++;
                }
            }
        }
    }

    public static TLRPC.InputMedia u5(TLRPC.MessageMedia messageMedia) {
        if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
            i3c i3cVar = new i3c((byte) 0);
            tL_inputMediaDocument.id = i3cVar;
            TLRPC.Document document = messageMedia.document;
            i3cVar.id = document.id;
            i3cVar.access_hash = document.access_hash;
            i3cVar.file_reference = document.file_reference;
            return tL_inputMediaDocument;
        } else if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
            TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
            f6c f6cVar = new f6c((byte) 0);
            tL_inputMediaPhoto.id = f6cVar;
            TLRPC.Photo photo = messageMedia.photo;
            f6cVar.id = photo.id;
            f6cVar.access_hash = photo.access_hash;
            f6cVar.file_reference = photo.file_reference;
            return tL_inputMediaPhoto;
        } else {
            return null;
        }
    }

    public static i9c v1(vie vieVar) {
        if (vieVar.l > 0) {
            ?? tLObject = new TLObject();
            tLObject.id = vieVar.l;
            tLObject.access_hash = vieVar.m;
            return tLObject;
        }
        ?? tLObject2 = new TLObject();
        tLObject2.slug = vieVar.c;
        return tLObject2;
    }

    public static gj7 w1(int i) {
        gj7 gj7Var;
        gj7 gj7Var2 = C5[i];
        if (gj7Var2 == null) {
            synchronized (D5[i]) {
                gj7Var = C5[i];
                if (gj7Var == null) {
                    gj7[] gj7VarArr = C5;
                    gj7 gj7Var3 = new gj7(i);
                    gj7VarArr[i] = gj7Var3;
                    gj7Var = gj7Var3;
                }
            }
            return gj7Var;
        }
        return gj7Var2;
    }

    public static ArrayList z0(ezc ezcVar, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (ezcVar != null) {
            if (cls.isInstance(ezcVar.update)) {
                arrayList.add((zsc) cls.cast(ezcVar.update));
            }
            if (ezcVar.updates != null) {
                for (int i = 0; i < ezcVar.updates.size(); i++) {
                    zsc zscVar = ezcVar.updates.get(i);
                    if (cls.isInstance(zscVar)) {
                        arrayList.add((zsc) cls.cast(zscVar));
                    }
                }
            }
        }
        return arrayList;
    }

    public final void A(long j, String str, op2 op2Var) {
        TLMethod<?> tLMethod;
        if (pe2.S(this.currentAccount, j)) {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.channel = j1(j);
            tLMethod2.title = str;
            tLMethod = tLMethod2;
        } else {
            ?? tLMethod3 = new TLMethod();
            tLMethod3.chat_id = j;
            tLMethod3.title = str;
            tLMethod = tLMethod3;
        }
        getConnectionsManager().sendRequest(tLMethod, new eh7(this, op2Var, (byte) 0), 64);
    }

    public final boolean A2(xa7 xa7Var) {
        if (xa7Var != null && z2(xa7.E0(xa7Var.k))) {
            return true;
        }
        return false;
    }

    public final void A3(long j, int i, long j2) {
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new lk7(messagesStorage, i, -j, j2, (byte) 0));
        if (j != 0) {
            frd frdVar = new frd();
            frdVar.channel = j1(j);
            frdVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(frdVar, new ag1((byte) 2));
            return;
        }
        i1e i1eVar = new i1e();
        i1eVar.id.add(Integer.valueOf(i));
        getConnectionsManager().sendRequest(i1eVar, new ld7(this, (byte) 16));
    }

    public final void A4(int i) {
        long j = i | 2305843009213693952L;
        xo6 xo6Var = this.W;
        yxb yxbVar = (yxb) xo6Var.f(j);
        if (yxbVar == null) {
            return;
        }
        xo6Var.l(j);
        this.y.remove(yxbVar);
        o5(null);
        getNotificationCenter().k(yv7.r, new Object[0]);
        getNotificationCenter().k(yv7.f0, Integer.valueOf(i));
    }

    public final void A5(Runnable runnable, long j) {
        tub O0;
        ?? tLMethod = new TLMethod();
        qzc qzcVar = null;
        if (j > 0) {
            qzc b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                qzcVar = b2;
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
        if (qzcVar != null) {
            tLMethod.id = q1(qzcVar);
        } else {
            tLMethod.id = o1(O0);
        }
        getNotificationCenter().k(yv7.i0, new Object[0]);
        getConnectionsManager().sendRequest(tLMethod, new wj5(runnable, (byte) 9));
    }

    public final void B() {
        if (!this.m0 && S1().h.isEmpty()) {
            A4(1);
        } else {
            boolean[] zArr = {false};
            r0(1, zArr);
            if (zArr[0]) {
                o5(null);
                getNotificationCenter().k(yv7.r, new Object[0]);
            }
        }
        getNotificationCenter().k(2, 0);
    }

    public final void B0() {
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.J();
        int i = messagesStorage.w;
        xl7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.J();
        int i2 = messagesStorage2.r;
        xl7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.J();
        int i3 = messagesStorage3.n;
        xl7 messagesStorage4 = getMessagesStorage();
        messagesStorage4.J();
        H4(true, i, i2, i3, messagesStorage4.s);
        xx7 notificationsController = getNotificationsController();
        notificationsController.getClass();
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        xx7.o0.b(new lx7(notificationsController, (byte) 7));
    }

    public final Long B1() {
        if (this.U3 == null && !this.l5) {
            this.l5 = true;
            getConnectionsManager().sendRequest(new wxd((byte) 3), null);
        }
        return this.U3;
    }

    public final boolean B2() {
        ss ssVar = this.r4;
        if (ssVar.n3.f() != 0 && ssVar.o3.f() != 0) {
            return true;
        }
        return false;
    }

    public final void B3(long j, long j2) {
        if (!fj3.B(j) && j != getUserConfig().e()) {
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new lk7(messagesStorage, j2, j, 0, (byte) 1));
            ?? tLMethod = new TLMethod();
            tLMethod.peer = n1(j);
            if (j2 != 0) {
                tLMethod.top_msg_id = (int) j2;
                tLMethod.flags |= 1;
            }
            getConnectionsManager().sendRequest(tLMethod, null);
        }
    }

    public final void B4() {
        yxb yxbVar = this.v2;
        if (yxbVar == null) {
            return;
        }
        long j = yxbVar.id;
        if (j < 0) {
            tub O0 = O0(Long.valueOf(-j));
            if (pe2.r0(O0) || O0.restricted) {
                x4(this.v2);
            }
        } else {
            x4(yxbVar);
        }
        this.v2 = null;
        o5(null);
        getNotificationCenter().k(yv7.r, new Object[0]);
    }

    public final void B5(long j, TLRPC.EmojiStatus emojiStatus, TL_stars.TL_starGiftUnique tL_starGiftUnique, wu7 wu7Var) {
        boolean z;
        TLRPC.EmojiStatus emojiStatus2;
        TLMethod<?> tLMethod;
        if (j != 0 && j != getUserConfig().e()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            this.D4++;
            this.E4++;
        }
        if ((emojiStatus instanceof TLRPC.TL_inputEmojiStatusCollectible) && vs8.B(tL_starGiftUnique)) {
            emojiStatus2 = q0(tL_starGiftUnique);
        } else {
            emojiStatus2 = emojiStatus;
        }
        if (z) {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.emoji_status = emojiStatus;
            qzc f = getUserConfig().f();
            tLMethod = tLMethod2;
            if (f != null) {
                f.emoji_status = emojiStatus2;
                getNotificationCenter().k(yv7.v5, f);
                tLMethod = tLMethod2;
            }
        } else {
            ?? tLMethod3 = new TLMethod();
            long j2 = -j;
            tLMethod3.channel = j1(j2);
            tLMethod3.emoji_status = emojiStatus;
            tub O0 = O0(Long.valueOf(j2));
            tLMethod = tLMethod3;
            if (O0 != null) {
                O0.flags |= 512;
                O0.emoji_status = emojiStatus2;
                h4(O0, true);
                tLMethod = tLMethod3;
            }
        }
        getMessagesController().E5(j, emojiStatus2);
        getNotificationCenter().k(2, 524288);
        getConnectionsManager().sendRequest(tLMethod, new lk1(this, z, wu7Var, (byte) 9));
    }

    public final boolean C(Bundle bundle, e eVar, xa7 xa7Var, lr1 lr1Var) {
        qzc qzcVar;
        tub tubVar;
        String I1;
        ze zeVar;
        bzd bzdVar;
        if (eVar != null) {
            long j = bundle.getLong("user_id", 0L);
            long j2 = bundle.getLong("chat_id", 0L);
            int i = bundle.getInt("message_id", 0);
            if (j != 0) {
                qzcVar = b2(Long.valueOf(j));
                tubVar = null;
            } else if (j2 != 0) {
                tubVar = O0(Long.valueOf(j2));
                qzcVar = null;
            } else {
                qzcVar = null;
                tubVar = null;
            }
            if (qzcVar != null || tubVar != null) {
                if (tubVar != null) {
                    I1 = I1(tubVar.restriction_reason);
                } else {
                    I1 = I1(qzcVar.restriction_reason);
                }
                if (I1 != null) {
                    m5(I1, eVar);
                    return false;
                } else if (i != 0 && xa7Var != null && tubVar != null && tubVar.access_hash == 0) {
                    long E0 = xa7.E0(xa7Var.k);
                    if (!fj3.B(E0)) {
                        if (lr1Var != null) {
                            lr1Var.d();
                            zeVar = null;
                        } else {
                            zeVar = new ze(3, null, eVar.getParentActivity());
                        }
                        int i2 = (E0 > 0L ? 1 : (E0 == 0L ? 0 : -1));
                        if (i2 < 0) {
                            tubVar = O0(Long.valueOf(-E0));
                        }
                        if (i2 <= 0 && pe2.T(tubVar)) {
                            tub O0 = O0(Long.valueOf(-E0));
                            xqd xqdVar = new xqd();
                            xqdVar.channel = k1(O0);
                            xqdVar.id.add(l1(xa7Var.j1()));
                            bzdVar = xqdVar;
                        } else {
                            bzd bzdVar2 = new bzd();
                            bzdVar2.id.add(l1(xa7Var.j1()));
                            bzdVar = bzdVar2;
                        }
                        int sendRequest = getConnectionsManager().sendRequest(bzdVar, new hp0(this, (Object) zeVar, (Object) lr1Var, (Object) eVar, (Object) bundle, (byte) 10));
                        if (zeVar != null) {
                            zeVar.setOnCancelListener(new wg(this, sendRequest, eVar, (byte) 2));
                            eVar.setVisibleDialog(zeVar);
                            zeVar.show();
                            return false;
                        }
                        lr1Var.b = new lb5(this, sendRequest, eVar, (byte) 14);
                        lr1Var.d();
                        return false;
                    }
                } else if (i != 0 && xa7Var != null && lr1Var != null) {
                    lr1Var.d();
                    lr1Var.b = s0(-j2, i, new wa7(lr1Var, eVar, bundle, (byte) 1));
                    return false;
                }
            }
        }
        return true;
    }

    public final void C0(long j, boolean z) {
        tub O0 = O0(Long.valueOf(j));
        if (O0 != null && pe2.S(this.currentAccount, j)) {
            if ((!pe2.r0(O0) || z) && !O0.creator && !pe2.p0(O0)) {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.flags = 256;
                int i = getUserConfig().i();
                tL_messageService.id = i;
                tL_messageService.local_id = i;
                if ((O0 instanceof xwb) && !z) {
                    tL_messageService.date = O0.date;
                } else {
                    tL_messageService.date = getConnectionsManager().getCurrentTime();
                }
                ?? tLObject = new TLObject();
                tL_messageService.from_id = tLObject;
                tLObject.user_id = getUserConfig().e();
                ?? tLObject2 = new TLObject();
                tL_messageService.peer_id = tLObject2;
                tLObject2.channel_id = j;
                tL_messageService.dialog_id = -j;
                tL_messageService.post = true;
                ibc ibcVar = new ibc();
                tL_messageService.action = ibcVar;
                ibcVar.users.add(Long.valueOf(getUserConfig().e()));
                getUserConfig().u(false);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(tL_messageService);
                arrayList.add(new xa7(this.currentAccount, tL_messageService, true, false));
                getMessagesStorage().o1(arrayList2, true, true, false, 0, false, 0, 0L);
                nm.h3(new vd7(this, j, arrayList, (byte) 4));
            }
        }
    }

    public final cic C1(long j) {
        if (j < 0) {
            long j2 = -j;
            if (pe2.T(O0(Long.valueOf(j2)))) {
                ?? tLObject = new TLObject();
                tLObject.channel_id = j2;
                return tLObject;
            }
            ?? tLObject2 = new TLObject();
            tLObject2.chat_id = j2;
            return tLObject2;
        }
        ?? tLObject3 = new TLObject();
        tLObject3.user_id = j;
        return tLObject3;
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
            if ((i > 0 || i == Integer.MIN_VALUE) && fj3.B(j) && (c1 = c1(Integer.valueOf((int) (j & 4294967295L)))) != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(j2));
                getSecretChatHelper().u(c1, arrayList, null);
                if (i > 0) {
                    int currentTime = getConnectionsManager().getCurrentTime();
                    xl7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new sj7(messagesStorage, c1.id, arrayList, 0, currentTime, currentTime));
                }
            }
        }
    }

    public final void C4(long j, String str) {
        if (!TextUtils.isEmpty(str)) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i == 0) {
                vic vicVar = this.C3;
                int i2 = yv7.u1;
                if (vicVar != null && TextUtils.equals(str, vicVar.suggestion)) {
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
            ?? tLMethod = new TLMethod();
            tLMethod.suggestion = str;
            if (i == 0) {
                tLMethod.peer = new TLObject();
            } else {
                tLMethod.peer = n1(j);
            }
            getConnectionsManager().sendRequest(tLMethod, new ag1((byte) 2));
        }
    }

    public final void C5(TLRPC.EmojiStatus emojiStatus, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        B5(0L, emojiStatus, tL_starGiftUnique, null);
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
        int i = yv7.W;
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
        xo6 xo6Var = (xo6) this.v1.f(j);
        if (xo6Var != null && (channelParticipant2 = (TLRPC.ChannelParticipant) xo6Var.f(j2)) != null) {
            String str = channelParticipant2.rank;
            if (str != null) {
                return str;
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) {
                return ki6.M0(2131752130, null);
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) {
                return ki6.M0(2131752131, null);
            }
        }
        vub P0 = P0(j);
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
                        return ki6.M0(2131752130, null);
                    }
                    if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                        return ki6.M0(2131752131, null);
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

    public final boolean D2(tub tubVar, qzc qzcVar) {
        lwb lwbVar;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        if (tubVar != null && qzcVar != null) {
            if (n6f.D(qzcVar)) {
                return !pe2.r0(tubVar);
            }
            vub P0 = P0(tubVar.id);
            if (P0 != null && (lwbVar = P0.participants) != null && (arrayList = lwbVar.participants) != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = arrayList.get(i);
                    if (chatParticipant != null && chatParticipant.user_id == qzcVar.id) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void D3(long r13, int r15, defpackage.h2c r16, int r17, long r18, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.D3(long, int, h2c, int, long, boolean):void");
    }

    public final void D4(id9 id9Var, String str) {
        int i;
        id9 id9Var2;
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
        xo6 xo6Var = this.Y4;
        if (xo6Var != null) {
            long j3 = 0;
            pdd pddVar = (pdd) xo6Var.f(0L);
            if (pddVar == null) {
                xo6 xo6Var2 = this.Y4;
                pdd pddVar2 = new pdd();
                xo6Var2.k(0L, pddVar2);
                pddVar = pddVar2;
            }
            int i7 = 0;
            int i8 = 0;
            while (true) {
                i = 1;
                if (i8 < pddVar.tags.size()) {
                    cmc cmcVar = pddVar.tags.get(i8);
                    id9Var2 = id9Var;
                    if (id9Var2.f(cmcVar.reaction)) {
                        boolean isEmpty = TextUtils.isEmpty(str);
                        String str3 = cmcVar.title;
                        if (isEmpty) {
                            if (str3 != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            cmcVar.flags &= -2;
                            cmcVar.title = null;
                        } else {
                            z = !TextUtils.equals(str3, str);
                            cmcVar.flags |= 1;
                            cmcVar.title = str;
                        }
                        z2 = true;
                    } else {
                        i8++;
                    }
                } else {
                    id9Var2 = id9Var;
                    z = false;
                    z2 = false;
                    break;
                }
            }
            if (!z2) {
                ?? tLObject = new TLObject();
                tLObject.reaction = id9Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    tLObject.title = str;
                }
                tLObject.count = 1;
                pddVar.tags.add(tLObject);
                z = true;
            }
            if (z) {
                ?? tLMethod = new TLMethod();
                tLMethod.reaction = id9Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    tLMethod.title = str;
                }
                getConnectionsManager().sendRequest(tLMethod, null);
                Collections.sort(pddVar.tags, new uf6(this, (byte) 21));
                long j4 = 0;
                int i9 = 0;
                while (i9 < pddVar.tags.size()) {
                    cmc cmcVar2 = pddVar.tags.get(i9);
                    if (cmcVar2.count <= 0) {
                        j = j3;
                    } else {
                        TLRPC.Reaction reaction = cmcVar2.reaction;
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
                                j2 = sy6.s(j5, j6);
                            } else {
                                throw new NumberFormatException("empty string");
                            }
                        } else {
                            long j7 = j4;
                            i2 = i;
                            if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                                j2 = sy6.s(j7, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                            } else {
                                j2 = j7;
                            }
                        }
                        if ((cmcVar2.flags & i2) != 0 && (str2 = cmcVar2.title) != null) {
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
                                j2 = sy6.s(j2, j8);
                            } else {
                                throw new NumberFormatException("empty string");
                            }
                        }
                        j4 = sy6.s(j2, cmcVar2.count);
                    }
                    i9++;
                    j3 = j;
                    i7 = 0;
                    i = 1;
                }
                pddVar.hash = j4;
                O4(j3, pddVar);
                getNotificationCenter().k(yv7.n3, Long.valueOf(j3));
            }
        }
    }

    public final void D5() {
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
                nm.r(this.k4);
                this.j4 = j;
                this.i4 = longValue2;
                sd7 sd7Var = new sd7(this, (byte) 10);
                this.k4 = sd7Var;
                nm.i3(sd7Var, longValue2 * 1000);
                return;
            }
            return;
        }
        sd7 sd7Var2 = this.k4;
        if (sd7Var2 != null) {
            this.j4 = -1L;
            this.i4 = -1L;
            nm.r(sd7Var2);
        }
    }

    public final void E(long j, boolean z) {
        tub O0 = O0(Long.valueOf(j));
        if (pe2.T(O0) && !O0.creator) {
            xo6 xo6Var = this.W0;
            if (xo6Var.h(j) < 0) {
                if (pe2.p0(O0)) {
                    z = false;
                }
                boolean z2 = z;
                xo6Var.k(j, Boolean.TRUE);
                ?? tLMethod = new TLMethod();
                tLMethod.channel = j1(j);
                tLMethod.participant = n1(getUserConfig().e());
                getConnectionsManager().sendRequest(tLMethod, new ke7((byte) 0, j, this, O0, z2));
            }
        }
    }

    public final nc E0() {
        nc ncVar = this.q4;
        if (ncVar == null) {
            nc ncVar2 = new nc(this.currentAccount);
            this.q4 = ncVar2;
            return ncVar2;
        }
        return ncVar;
    }

    public final String E1(long j, boolean z) {
        String str;
        if (j >= 0) {
            qzc b2 = b2(Long.valueOf(j));
            if (z) {
                return nm.G2(nm.E2(n6f.k(b2, true)));
            }
            return nm.G2(nm.E2(n6f.r(b2)));
        }
        tub O0 = O0(Long.valueOf(-j));
        if (O0 == null) {
            str = "";
        } else {
            str = O0.title;
        }
        return nm.G2(nm.E2(str));
    }

    public final boolean E2(yxb yxbVar, long j) {
        long j2;
        HashMap hashMap = this.v4;
        if (!hashMap.isEmpty()) {
            if (!hashMap.containsKey(Long.valueOf(yxbVar.id)) && !hashMap.containsKey(Long.valueOf(j))) {
                if (yxbVar instanceof jyb) {
                    for (Long l : hashMap.keySet()) {
                        if (l.longValue() > 0) {
                            qzc b2 = b2(l);
                            if (b2 != null) {
                                j2 = b2.linked_community_id;
                            }
                            j2 = 0;
                        } else {
                            tub O0 = O0(Long.valueOf(-l.longValue()));
                            if (O0 != null) {
                                j2 = O0.linked_community_id;
                            }
                            j2 = 0;
                        }
                        if (j2 != 0 && (-j2) == yxbVar.id) {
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

    public final void E3(xa7 xa7Var) {
        if (xa7Var.r1) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (xa7Var.k.mentioned) {
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new lk7(messagesStorage, xa7Var.j1(), -xa7Var.k.peer_id.channel_id, xa7.E0(xa7Var.k), (byte) 0));
        }
        arrayList.add(Integer.valueOf(xa7Var.j1()));
        long E0 = xa7.E0(xa7Var.k);
        getMessagesStorage().W0(0, 0, E0, arrayList);
        getNotificationCenter().k(yv7.E0, Long.valueOf(E0), arrayList);
        int j1 = xa7Var.j1();
        TLRPC.Message message = xa7Var.k;
        if (j1 < 0) {
            C3(xa7.E0(message), Integer.MIN_VALUE, xa7Var.k.random_id);
        } else if (message.peer_id.channel_id != 0) {
            frd frdVar = new frd();
            frdVar.channel = j1(xa7Var.k.peer_id.channel_id);
            frdVar.id.add(Integer.valueOf(xa7Var.j1()));
            getConnectionsManager().sendRequest(frdVar, new ag1((byte) 2));
        } else {
            i1e i1eVar = new i1e();
            i1eVar.id.add(Integer.valueOf(xa7Var.j1()));
            getConnectionsManager().sendRequest(i1eVar, new ld7(this, (byte) 1));
        }
    }

    public final void E4(int i, long j, ArrayList arrayList) {
        NativeByteBuffer nativeByteBuffer;
        int objectSize;
        ?? tLMethod = new TLMethod();
        tLMethod.order = new ArrayList<>();
        tLMethod.folder_id = i;
        tLMethod.force = true;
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
                yxb yxbVar = (yxb) Y0.get(i3);
                if (!(yxbVar instanceof kyb)) {
                    boolean z = yxbVar.pinned;
                    long j2 = yxbVar.id;
                    if (!z) {
                        if (j2 != this.x2) {
                            break;
                        }
                    } else {
                        arrayList2.add(Long.valueOf(j2));
                        arrayList3.add(Integer.valueOf(yxbVar.pinnedNum));
                        if (!fj3.B(yxbVar.id)) {
                            p5c n1 = n1(yxbVar.id);
                            tub O0 = getMessagesController().O0(Long.valueOf(-yxbVar.id));
                            if (pe2.Y(O0)) {
                                ?? tLObject = new TLObject();
                                tLObject.community = getMessagesController().j1(O0.id);
                                tLMethod.order.add(tLObject);
                                objectSize = tLObject.getObjectSize();
                            } else {
                                ?? tLObject2 = new TLObject();
                                tLObject2.peer = n1;
                                tLMethod.order.add(tLObject2);
                                objectSize = tLObject2.getObjectSize();
                            }
                            i2 += objectSize;
                        }
                    }
                }
            }
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new bk7(messagesStorage, arrayList2, arrayList3, (byte) 1));
            NativeByteBuffer nativeByteBuffer2 = null;
            try {
                nativeByteBuffer = new NativeByteBuffer(i2 + 12);
            } catch (Exception e) {
                e = e;
            }
            try {
                nativeByteBuffer.writeInt32(16);
                nativeByteBuffer.writeInt32(i);
                nativeByteBuffer.writeInt32(tLMethod.order.size());
                int size2 = tLMethod.order.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    tLMethod.order.get(i4).serializeToStream(nativeByteBuffer);
                }
            } catch (Exception e2) {
                e = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                tg4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j = getMessagesStorage().B(nativeByteBuffer);
                getConnectionsManager().sendRequest(tLMethod, new jd7(this, j, (byte) 7));
            }
            j = getMessagesStorage().B(nativeByteBuffer);
        } else {
            tLMethod.order = arrayList;
        }
        getConnectionsManager().sendRequest(tLMethod, new jd7(this, j, (byte) 7));
    }

    public final void E5(long j, TLRPC.EmojiStatus emojiStatus) {
        int g = fj3.g(emojiStatus);
        ConcurrentHashMap concurrentHashMap = this.l4;
        if (g != 0) {
            concurrentHashMap.put(Long.valueOf(j), Integer.valueOf(g));
        } else if (!concurrentHashMap.containsKey(Long.valueOf(j))) {
            return;
        } else {
            concurrentHashMap.remove(Long.valueOf(j));
        }
        D5();
    }

    public final void F(int i, boolean z) {
        if (i >= 0) {
            SparseArray sparseArray = this.i0;
            ji7 ji7Var = (ji7) sparseArray.get(i);
            if (ji7Var != 0) {
                if (!ji7Var.a) {
                    if (System.currentTimeMillis() - ji7Var.b <= this.r4.I1.f() * 1000 && !z) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (ji7Var == 0) {
                ji7Var = new Object();
                ji7Var.a = true;
                sparseArray.put(i, ji7Var);
            }
            ji7Var.a = false;
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLMethod.chatlist = tLObject;
            tLObject.filter_id = i;
            getConnectionsManager().sendRequest(tLMethod, new uh7(this, i, ji7Var, (byte) 10));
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

    public final kic F1(long j) {
        kic kicVar;
        rzc c2 = c2(j);
        if (c2 != null && (kicVar = c2.settings) != null) {
            return kicVar;
        }
        return (kic) this.l1.f(j);
    }

    public final boolean F2(long j) {
        tub O0 = O0(Long.valueOf(-j));
        if (O0 != null && O0.monoforum) {
            return true;
        }
        return false;
    }

    public final void F3(long j, long j2) {
        long j3;
        ArrayList m;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        tte tteVar = this.m4;
        if (i == 0) {
            yxb yxbVar = (yxb) this.W.f(j);
            if (yxbVar != null) {
                yxbVar.unread_poll_votes_count = 0;
            }
            if ((z2(j) || G2(j)) && (m = tteVar.m((j3 = -j))) != null) {
                for (int i2 = 0; i2 < m.size(); i2++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i2);
                    if (tL_forumTopic != null) {
                        tL_forumTopic.unread_poll_votes_count = 0;
                    }
                }
                tteVar.z(j3, true);
            }
        } else {
            long j4 = -j;
            TLRPC.TL_forumTopic g = tteVar.g(j4, j2);
            if (g != null && g.unread_poll_votes_count > 0) {
                g.unread_poll_votes_count = 0;
                tteVar.z(j4, true);
            }
        }
        getMessagesStorage().o2(0, j, j2, false);
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(j);
        if (i != 0 && !F2(j)) {
            tLMethod.top_msg_id = (int) j2;
            tLMethod.flags |= 1;
        }
        getConnectionsManager().sendRequest(tLMethod, new ag1((byte) 2));
        yv7.f(this.currentAccount).k(2, 1048576);
    }

    public final void F4(int i, long j, boolean z) {
        h5b h5bVar = new h5b(j, i);
        HashSet hashSet = this.m5;
        if (hashSet.contains(h5bVar)) {
            return;
        }
        hashSet.add(h5bVar);
        this.n5.add(new Pair(h5bVar, new AtomicBoolean(z)));
        sd7 sd7Var = this.o5;
        nm.r(sd7Var);
        nm.h3(sd7Var);
    }

    public final void F5(ni7 ni7Var) {
        ni7 ni7Var2;
        TLRPC.EncryptedChat c1;
        tub O0;
        ArrayList arrayList = this.y;
        if (ni7Var != null) {
            ArrayList arrayList2 = ni7Var.k;
            ArrayList arrayList3 = ni7Var.l;
            arrayList2.clear();
            arrayList3.clear();
            this.x4 = ni7Var;
            try {
                Collections.sort(arrayList, this.y4);
            } catch (Exception e) {
                tg4.g(e, true);
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                yxb yxbVar = (yxb) arrayList.get(i);
                boolean z = yxbVar instanceof jyb;
                if ((yxbVar instanceof iyb) || z) {
                    long j = yxbVar.id;
                    if (!z || (O0 = O0(Long.valueOf(-j))) == null || O0.collapsed_in_dialogs) {
                        if (fj3.B(j) && (c1 = c1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = c1.user_id;
                        }
                        long j2 = j;
                        ni7Var2 = ni7Var;
                        if (ni7Var2.b(getAccountInstance(), j2, yxbVar, false)) {
                            if (x(yxbVar)) {
                                arrayList3.add(yxbVar);
                            }
                            arrayList2.add(yxbVar);
                        }
                        i++;
                        ni7Var = ni7Var2;
                    }
                }
                ni7Var2 = ni7Var;
                i++;
                ni7Var = ni7Var2;
            }
            I3(ni7Var, arrayList2);
            try {
                Collections.sort(arrayList, this.z4);
            } catch (Exception unused) {
            }
        }
    }

    public final boolean G(boolean z) {
        xo6 xo6Var;
        int i;
        int currentTime = getConnectionsManager().getCurrentTime();
        if ((this.T1 == null && this.U1 == null) || (!z && ((i = this.S1) == 0 || i > currentTime))) {
            return false;
        }
        this.S1 = 0;
        if (this.V1 != null && !z) {
            Utilities.d.a(this.V1);
        }
        xo6 xo6Var2 = null;
        this.V1 = null;
        xo6 xo6Var3 = this.T1;
        if (xo6Var3 != null) {
            xo6Var = xo6Var3.clone();
        } else {
            xo6Var = null;
        }
        xo6 xo6Var4 = this.U1;
        if (xo6Var4 != null) {
            xo6Var2 = xo6Var4.clone();
        }
        nm.h3(new bi7(this, xo6Var, xo6Var2, (byte) 0));
        return true;
    }

    public final cad G0() {
        if (!this.e5) {
            this.e5 = true;
            this.g5.c(this.currentAccount, 0, new bh7(this, (byte) 0));
        }
        return this.f5;
    }

    public final CharSequence G1(long j, long j2, boolean z) {
        xo6 xo6Var;
        qzc b2;
        n0d n0dVar;
        if ((z && fj3.D(j) && (b2 = b2(Long.valueOf(j))) != null && (n0dVar = b2.status) != null && n0dVar.expires < 0) || (xo6Var = (xo6) this.c0.f(j)) == null) {
            return null;
        }
        return (CharSequence) xo6Var.f(j2);
    }

    public final boolean G2(long j) {
        tub O0 = O0(Long.valueOf(-j));
        if (pe2.p0(O0) && pe2.A(this.currentAccount, O0, 24)) {
            return true;
        }
        return false;
    }

    public final void G3(long j, long j2) {
        long j3;
        ArrayList m;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        tte tteVar = this.m4;
        if (i == 0) {
            yxb yxbVar = (yxb) this.W.f(j);
            if (yxbVar != null) {
                yxbVar.unread_reactions_count = 0;
            }
            if ((z2(j) || G2(j)) && (m = tteVar.m((j3 = -j))) != null) {
                for (int i2 = 0; i2 < m.size(); i2++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i2);
                    if (tL_forumTopic != null) {
                        tL_forumTopic.unread_reactions_count = 0;
                    }
                }
                tteVar.z(j3, true);
            }
        } else {
            long j4 = -j;
            TLRPC.TL_forumTopic g = tteVar.g(j4, j2);
            if (g != null && g.unread_reactions_count > 0) {
                g.unread_reactions_count = 0;
                tteVar.z(j4, true);
            }
        }
        getMessagesStorage().p2(0, j, j2, false);
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(j);
        if (i != 0) {
            if (F2(j)) {
                tLMethod.saved_peer_id = n1(j2);
                tLMethod.flags |= 2;
            } else {
                tLMethod.top_msg_id = (int) j2;
                tLMethod.flags |= 1;
            }
        }
        getConnectionsManager().sendRequest(tLMethod, new ag1((byte) 2));
        yv7.f(this.currentAccount).k(2, 1048576);
    }

    public final void G4(long j, qzc qzcVar, tub tubVar, TLRPC.EncryptedChat encryptedChat, boolean z) {
        if (qzcVar != null || tubVar != null || encryptedChat != null) {
            SharedPreferences.Editor edit = this.c4.edit();
            edit.putInt("dialog_bar_vis3" + j, 3);
            edit.commit();
            if (fj3.B(j)) {
                if (encryptedChat != null && encryptedChat.access_hash != 0) {
                    ?? tLMethod = new TLMethod();
                    ?? tLObject = new TLObject();
                    tLMethod.peer = tLObject;
                    tLObject.chat_id = encryptedChat.id;
                    tLObject.access_hash = encryptedChat.access_hash;
                    getConnectionsManager().sendRequest(tLMethod, new ag1((byte) 2), 2);
                }
            } else if (z) {
                ?? tLMethod2 = new TLMethod();
                if (tubVar != null) {
                    tLMethod2.peer = n1(-tubVar.id);
                } else if (qzcVar != null) {
                    tLMethod2.peer = n1(qzcVar.id);
                }
                tLMethod2.message = "";
                tLMethod2.reason = nlc.inputReportReasonGeoIrrelevant;
                getConnectionsManager().sendRequest(tLMethod2, new ag1((byte) 2), 2);
            } else {
                ?? tLMethod3 = new TLMethod();
                if (tubVar != null) {
                    tLMethod3.peer = n1(-tubVar.id);
                } else if (qzcVar != null) {
                    tLMethod3.peer = n1(qzcVar.id);
                }
                getConnectionsManager().sendRequest(tLMethod3, new ag1((byte) 2), 2);
            }
        }
    }

    public final boolean G5(int r30, long r31, java.util.ArrayList r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.G5(int, long, java.util.ArrayList):boolean");
    }

    public final void H(int i) {
        if (i == 0) {
            return;
        }
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new nj7(messagesStorage, i, (byte) 0));
    }

    public final void H0(boolean z) {
        int size;
        int i;
        if (getUserConfig().o() && !this.B0) {
            this.B0 = true;
            ?? tLMethod = new TLMethod();
            if (z) {
                size = 0;
            } else {
                size = this.C0.size();
            }
            tLMethod.offset = size;
            if (z) {
                i = 20;
            } else {
                i = 100;
            }
            tLMethod.limit = i;
            getConnectionsManager().sendRequest(tLMethod, new lk1(this, z, (Object) tLMethod, (byte) 8));
        }
    }

    public final Integer H1(long j, long j2) {
        xo6 xo6Var = (xo6) this.d0.f(j);
        if (xo6Var == null) {
            return null;
        }
        return (Integer) xo6Var.f(j2);
    }

    public final boolean H2(long j) {
        tub tubVar;
        if (j < 0) {
            tubVar = O0(Long.valueOf(-j));
        } else {
            tubVar = null;
        }
        if (pe2.V(tubVar) && tubVar.in_news) {
            return true;
        }
        return false;
    }

    public final boolean H3(tub tubVar, qzc qzcVar, TLRPC.TL_chatAdminRights tL_chatAdminRights) {
        lwb lwbVar;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        TLRPC.ChannelParticipant channelParticipant;
        if (tL_chatAdminRights != null) {
            TLRPC.TL_chatAdminRights tL_chatAdminRights2 = null;
            if (tubVar != null && qzcVar != null) {
                if (n6f.D(qzcVar)) {
                    tL_chatAdminRights2 = tubVar.admin_rights;
                } else {
                    vub P0 = P0(tubVar.id);
                    if (P0 != null && (lwbVar = P0.participants) != null && (arrayList = lwbVar.participants) != null) {
                        int i = 0;
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            TLRPC.ChatParticipant chatParticipant = arrayList.get(i);
                            if (chatParticipant != null && chatParticipant.user_id == qzcVar.id) {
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

    public final void H4(boolean r23, final int r24, final int r25, final int r26, final int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.H4(boolean, int, int, int, int):void");
    }

    public final void H5(boolean z) {
        if (this.L0.isEmpty()) {
            return;
        }
        if (!z) {
            if (!((ni7) this.L0.get(0)).d()) {
                int i = 1;
                while (true) {
                    if (i >= this.L0.size()) {
                        break;
                    } else if (((ni7) this.L0.get(i)).d()) {
                        this.L0.add(0, (ni7) this.L0.remove(i));
                        break;
                    } else {
                        i++;
                    }
                }
            }
            v3();
        } else {
            for (int i2 = 0; i2 < this.L0.size(); i2++) {
                ((ni7) this.L0.get(i2)).p = false;
            }
        }
        getMessagesStorage().D1();
        getNotificationCenter().k(yv7.P2, new Object[0]);
        S1().x.b();
    }

    public final void I(tub tubVar, qzc qzcVar, vi7 vi7Var) {
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        if (!tubVar.megagroup && !pe2.T(tubVar)) {
            vub P0 = P0(tubVar.id);
            boolean z = false;
            if (P0 != null) {
                lwb lwbVar = P0.participants;
                if (lwbVar != null && (arrayList = lwbVar.participants) != null) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        chatParticipant = P0.participants.participants.get(i);
                        if (chatParticipant != null && chatParticipant.user_id == qzcVar.id) {
                            break;
                        }
                    }
                }
                chatParticipant = null;
                if (chatParticipant != null) {
                    z = true;
                }
                lwb lwbVar2 = P0.participants;
                if (lwbVar2 != null && lwbVar2.admin_id == qzcVar.id) {
                    tL_chatAdminRights = lf2.m0(true);
                } else {
                    tL_chatAdminRights = null;
                }
                vi7Var.a(z, tL_chatAdminRights, null);
                return;
            }
            vi7Var.a(false, null, null);
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.channel = j1(tubVar.id);
        tLMethod.participant = q1(qzcVar);
        getConnectionsManager().sendRequest(tLMethod, new wj5(vi7Var, (byte) 10));
    }

    public final ki1 I0() {
        ki1 ki1Var = this.n0;
        if (ki1Var != null) {
            return ki1Var;
        }
        synchronized (D5[this.currentAccount]) {
            ki1 ki1Var2 = this.n0;
            if (ki1Var2 != null) {
                return ki1Var2;
            }
            ki1 ki1Var3 = new ki1(this.currentAccount);
            this.n0 = ki1Var3;
            return ki1Var3;
        }
    }

    public final String I1(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                wlc wlcVar = (wlc) arrayList.get(i);
                Set set = this.Q3;
                if ((set == null || !set.contains(wlcVar.reason)) && !"sensitive".equals(wlcVar.reason)) {
                    if (!"all".equals(wlcVar.platform)) {
                        if ("android".equals(wlcVar.platform) || "android-ios".equals(wlcVar.platform) || "ios-android".equals(wlcVar.platform)) {
                            a.t();
                            if (!y21.a()) {
                            }
                        }
                        if (!"android-all".equals(wlcVar.platform)) {
                        }
                    }
                    return wlcVar.text;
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

    public final void I3(ni7 ni7Var, ArrayList arrayList) {
        if (this.S && ni7Var != null && !ni7Var.d() && !arrayList.isEmpty()) {
            int min = Math.min(50, arrayList.size());
            long j = 1;
            for (int i = 0; i < min; i++) {
                j = (j * 31) + ((yxb) arrayList.get(i)).id;
            }
            int i2 = ni7Var.a;
            SparseArray sparseArray = this.T;
            Long l = (Long) sparseArray.get(i2);
            if (l == null || l.longValue() != j) {
                sparseArray.put(ni7Var.a, Long.valueOf(j));
                ArrayList arrayList2 = new ArrayList(min);
                for (int i3 = 0; i3 < min; i3++) {
                    yxb yxbVar = (yxb) arrayList.get(i3);
                    arrayList2.add(new Pair(Long.valueOf(yxbVar.id), Integer.valueOf(yxbVar.last_message_date)));
                }
                xl7 messagesStorage = getMessagesStorage();
                int i4 = ni7Var.a;
                messagesStorage.getClass();
                if (!arrayList2.isEmpty()) {
                    messagesStorage.a.b(new dk7(messagesStorage, i4, arrayList2, (byte) 3));
                }
            }
        }
    }

    public final boolean I4(long j) {
        if (j != 0 && nm.S1()) {
            Long valueOf = Long.valueOf(j);
            HashMap hashMap = this.v4;
            Integer num = (Integer) hashMap.get(valueOf);
            if (num != null) {
                hashMap.put(Long.valueOf(j), Integer.valueOf(num.intValue() + 1));
                return true;
            } else if (w2((yxb) this.W.f(j))) {
                hashMap.put(Long.valueOf(j), 1);
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public final void I5() {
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
        xo6 xo6Var = new xo6();
        xo6 xo6Var2 = new xo6();
        Iterator it3 = this.b0.entrySet().iterator();
        while (true) {
            int i4 = 1;
            if (it3.hasNext()) {
                Map.Entry entry = (Map.Entry) it3.next();
                Long l = (Long) entry.getKey();
                boolean B = fj3.B(l.longValue());
                Iterator it4 = ((ConcurrentHashMap) entry.getValue()).entrySet().iterator();
                while (it4.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it4.next();
                    Integer num = (Integer) entry2.getKey();
                    ArrayList arrayList = (ArrayList) entry2.getValue();
                    xo6 xo6Var3 = new xo6();
                    xo6 xo6Var4 = new xo6();
                    xo6Var.k(l.longValue(), xo6Var3);
                    xo6Var2.k(l.longValue(), xo6Var4);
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
                                qzc b2 = b2(Long.valueOf(((yi7) obj).b));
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
                                a0 = ki6.a0("IsTypingGroup", null, 2131748730, sb.toString());
                            } else if (arrayList.size() > 2) {
                                try {
                                    a0 = String.format(ki6.J0(arrayList.size() - 2, "AndMoreTypingGroup"), sb.toString(), Integer.valueOf(arrayList.size() - 2));
                                } catch (Exception unused) {
                                    a0 = "LOC_ERR: AndMoreTypingGroup";
                                }
                            } else {
                                a0 = ki6.a0("AreTypingGroup", null, 2131754074, sb.toString());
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
                        yi7 yi7Var = (yi7) arrayList.get(0);
                        qzc b22 = b2(Long.valueOf(yi7Var.b));
                        if (b22 != null) {
                            if (l.longValue() < 0 && !B) {
                                z = true;
                            } else {
                                z = false;
                            }
                            tnc tncVar = yi7Var.c;
                            if (tncVar instanceof coc) {
                                if (z) {
                                    M06 = ki6.a0("IsRecordingAudio", null, 2131748741, d2(b22));
                                } else {
                                    M06 = ki6.M0(2131745915, null);
                                }
                                str = M06;
                                i = 1;
                            } else {
                                if (tncVar instanceof doc) {
                                    if (z) {
                                        M05 = ki6.a0("IsRecordingRound", null, 2131748740, d2(b22));
                                    } else {
                                        M05 = ki6.M0(2131745914, null);
                                    }
                                    str = M05;
                                } else if (tncVar instanceof moc) {
                                    if (z) {
                                        str = ki6.a0("IsSendingVideo", null, 2131748732, d2(b22));
                                    } else {
                                        str = ki6.M0(2131745131, null);
                                    }
                                } else {
                                    if (tncVar instanceof joc) {
                                        if (z) {
                                            M04 = ki6.a0("IsSendingAudio", null, 2131748736, d2(b22));
                                        } else {
                                            M04 = ki6.M0(2131745138, null);
                                        }
                                    } else if (tncVar instanceof noc) {
                                        if (z) {
                                            M04 = ki6.a0("IsSendingVideo", null, 2131748732, d2(b22));
                                        } else {
                                            M04 = ki6.M0(2131745131, null);
                                        }
                                    } else if (tncVar instanceof eoc) {
                                        if (z) {
                                            M04 = ki6.a0("IsRecordingVideo", null, 2131748739, d2(b22));
                                        } else {
                                            M04 = ki6.M0(2131745911, null);
                                        }
                                    } else if (tncVar instanceof koc) {
                                        if (z) {
                                            M04 = ki6.a0("IsSendingFile", null, 2131748735, d2(b22));
                                        } else {
                                            M04 = ki6.M0(2131745137, null);
                                        }
                                    } else if (tncVar instanceof loc) {
                                        if (z) {
                                            M04 = ki6.a0("IsSendingPhoto", null, 2131748733, d2(b22));
                                        } else {
                                            M04 = ki6.M0(2131745134, null);
                                        }
                                    } else if (tncVar instanceof znc) {
                                        if (z) {
                                            M03 = ki6.a0("IsSendingGame", null, 2131748734, d2(b22));
                                        } else {
                                            M03 = ki6.M0(2131745136, null);
                                        }
                                        i = 3;
                                        str = M03;
                                    } else {
                                        if (tncVar instanceof aoc) {
                                            if (z) {
                                                M0 = ki6.a0("IsSelectingLocation", null, 2131748737, d2(b22));
                                            } else {
                                                M0 = ki6.M0(2131745202, null);
                                            }
                                        } else if (tncVar instanceof vnc) {
                                            if (z) {
                                                M0 = ki6.a0("IsSelectingContact", null, 2131748738, d2(b22));
                                            } else {
                                                M0 = ki6.M0(2131745203, null);
                                            }
                                        } else {
                                            if (tncVar instanceof ync) {
                                                String str2 = ((ync) tncVar).emoticon;
                                                if (z) {
                                                    M02 = ki6.a0("IsEnjoyngAnimations", null, 2131748742, d2(b22), str2);
                                                } else {
                                                    M02 = ki6.a0("EnjoyngAnimations", null, 2131751048, str2);
                                                }
                                            } else if (tncVar instanceof wnc) {
                                                if (z) {
                                                    M02 = ki6.a0("IsChoosingSticker", null, 2131748743, d2(b22));
                                                } else {
                                                    M02 = ki6.M0(2131752029, null);
                                                }
                                            } else if (z) {
                                                M0 = ki6.a0("IsTypingGroup", null, 2131748730, d2(b22));
                                            } else {
                                                M0 = ki6.M0(2131743367, null);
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
                        Paint paint = aje.D0;
                        if (paint == null) {
                            paint = new Paint();
                            paint.setTypeface(nm.o());
                            paint.setTextSize(nm.M(14.0f));
                        }
                        xo6Var3.k(num.intValue(), nz3.m(str, paint.getFontMetricsInt(), false, null, 0));
                        xo6Var4.k(num.intValue(), Integer.valueOf(i2));
                    }
                    it3 = it;
                    it4 = it2;
                    i4 = 1;
                }
            } else {
                this.h0 = xo6Var.m();
                nm.h3(new bi7(this, xo6Var, xo6Var2, (byte) 1));
                return;
            }
        }
    }

    public final void J(yxb yxbVar, p5c p5cVar, long j) {
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (!fj3.B(yxbVar.id)) {
            long j2 = yxbVar.id;
            xo6 xo6Var = this.Z0;
            if (xo6Var.h(j2) < 0) {
                ?? tLMethod = new TLMethod();
                if (p5cVar == null) {
                    p5cVar = n1(yxbVar.id);
                }
                tLMethod.peer = p5cVar;
                tLMethod.limit = 1;
                xo6Var.k(yxbVar.id, Boolean.TRUE);
                if (y21.a) {
                    vs8.r(yxbVar.id, new StringBuilder("checkLastDialogMessage for "));
                }
                if (j == 0) {
                    try {
                        nativeByteBuffer = new NativeByteBuffer(tLMethod.peer.getObjectSize() + 60);
                    } catch (Exception e) {
                        nativeByteBuffer = null;
                        exc = e;
                    }
                    try {
                        nativeByteBuffer.writeInt32(14);
                        nativeByteBuffer.writeInt64(yxbVar.id);
                        nativeByteBuffer.writeInt32(yxbVar.top_message);
                        nativeByteBuffer.writeInt32(yxbVar.read_inbox_max_id);
                        nativeByteBuffer.writeInt32(yxbVar.read_outbox_max_id);
                        nativeByteBuffer.writeInt32(yxbVar.unread_count);
                        nativeByteBuffer.writeInt32(yxbVar.last_message_date);
                        nativeByteBuffer.writeInt32(yxbVar.pts);
                        nativeByteBuffer.writeInt32(yxbVar.flags);
                        nativeByteBuffer.writeBool(yxbVar.pinned);
                        nativeByteBuffer.writeInt32(yxbVar.pinnedNum);
                        nativeByteBuffer.writeInt32(yxbVar.unread_mentions_count);
                        nativeByteBuffer.writeBool(yxbVar.unread_mark);
                        nativeByteBuffer.writeInt32(yxbVar.folder_id);
                        tLMethod.peer.serializeToStream(nativeByteBuffer);
                    } catch (Exception e2) {
                        exc = e2;
                        tg4.g(exc, true);
                        j = getMessagesStorage().B(nativeByteBuffer);
                        getConnectionsManager().sendRequest(tLMethod, new xe7(this, yxbVar, j, (byte) 13));
                    }
                    j = getMessagesStorage().B(nativeByteBuffer);
                }
                getConnectionsManager().sendRequest(tLMethod, new xe7(this, yxbVar, j, (byte) 13));
            }
        }
    }

    public final int J0() {
        fu2 fu2Var;
        boolean p = getUserConfig().p();
        ss ssVar = this.r4;
        if (p) {
            fu2Var = ssVar.x1;
        } else {
            fu2Var = ssVar.w1;
        }
        return fu2Var.f();
    }

    public final s1a J1() {
        s1a s1aVar = this.k0;
        if (s1aVar != null) {
            return s1aVar;
        }
        synchronized (D5[this.currentAccount]) {
            s1a s1aVar2 = this.k0;
            if (s1aVar2 != null) {
                return s1aVar2;
            }
            s1a s1aVar3 = new s1a(this.currentAccount);
            this.k0 = s1aVar3;
            return s1aVar3;
        }
    }

    public final void J4(xa7 xa7Var) {
        long j;
        if (xa7Var == null) {
            return;
        }
        xl7 messagesStorage = getMessagesStorage();
        long E0 = xa7.E0(xa7Var.k);
        int T0 = xa7Var.T0();
        messagesStorage.getClass();
        xo6 xo6Var = new xo6(1);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(T0));
        xo6Var.k(E0, arrayList);
        messagesStorage.K(new eg7((Object) messagesStorage, (Object) xo6Var, false, (byte) 2));
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(xa7.E0(xa7Var.k));
        TLRPC.Message message = xa7Var.k;
        if (message != null) {
            j = message.ephemeralReceiverBotId;
        } else {
            j = 0;
        }
        tLMethod.receiver_id = s1(j);
        tLMethod.id = xa7Var.T0();
        getConnectionsManager().sendRequestTyped(tLMethod, new lr0((byte) 0));
    }

    public final boolean J5(ArrayList arrayList, long j) {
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
                xa7 xa7Var = (xa7) obj;
                if (xa7Var.C3() && !arrayList2.contains(Long.valueOf(xa7Var.k.from_id.user_id))) {
                    arrayList2.add(Long.valueOf(xa7Var.k.from_id.user_id));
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
                        if (arrayList2.contains(Long.valueOf(((yi7) arrayList4.get(i3)).b))) {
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

    public final void K(boolean z) {
        int i;
        l01 l01Var;
        int i2;
        if (getUserConfig().f() != null) {
            if (!this.Z4 && ((l01Var = this.K3) == null || l01Var.k() || z)) {
                this.Z4 = true;
                ?? tLMethod = new TLMethod();
                l01 l01Var2 = this.K3;
                if (l01Var2 != null) {
                    i2 = l01Var2.c;
                } else {
                    i2 = 0;
                }
                tLMethod.hash = i2;
                if (l01Var2 != null && l01Var2.k()) {
                    tLMethod.hash = 0;
                }
                getConnectionsManager().sendRequest(tLMethod, new ld7(this, (byte) 20));
            }
            if (!this.a5) {
                l01 l01Var3 = this.L3;
                if (l01Var3 == null || l01Var3.k() || z) {
                    this.a5 = true;
                    ?? tLMethod2 = new TLMethod();
                    l01 l01Var4 = this.L3;
                    if (l01Var4 != null) {
                        i = l01Var4.c;
                    } else {
                        i = 0;
                    }
                    tLMethod2.hash = i;
                    if (l01Var4 != null && l01Var4.k()) {
                        tLMethod2.hash = 0;
                    }
                    getConnectionsManager().sendRequest(tLMethod2, new ld7(this, (byte) 21));
                }
            }
        }
    }

    public final void K0(long j) {
        L0(j, 0, 0L, null);
    }

    public final aj7 K1() {
        aj7 aj7Var = this.r5;
        if (aj7Var == null) {
            aj7 aj7Var2 = new aj7(this.currentAccount);
            this.r5 = aj7Var2;
            return aj7Var2;
        }
        return aj7Var;
    }

    public final boolean K2(long j, boolean z) {
        yxb yxbVar = this.v2;
        if (yxbVar != null && yxbVar.id == j) {
            if (!z || this.w2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean K3() {
        String str = (String) this.r4.t0.g;
        if (str == null) {
            return false;
        }
        int hashCode = str.hashCode();
        if (hashCode != -1609594047) {
            if (hashCode != -318452137) {
                if (hashCode == 270940796) {
                    str.equals("disabled");
                }
            } else if (str.equals("premium")) {
                return getUserConfig().p();
            }
        } else if (str.equals("enabled")) {
            return true;
        }
        return false;
    }

    public final boolean K4() {
        String str = (String) this.r4.r0.g;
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

    public final void K5(long j, long j2, String str) {
        TLRPC.ChannelParticipant channelParticipant;
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        String str2 = str;
        O0(Long.valueOf(j));
        xo6 xo6Var = (xo6) this.v1.f(j);
        if (xo6Var != null && (channelParticipant = (TLRPC.ChannelParticipant) xo6Var.f(j2)) != null) {
            channelParticipant.rank = str2;
        }
        vub P0 = P0(j);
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
        yv7.f(this.currentAccount).k(2, 0);
        yv7.f(this.currentAccount).k(yv7.d4, Long.valueOf(j), Long.valueOf(j2), str2);
        xl7 b0 = xl7.b0(this.currentAccount);
        b0.a.b(new vj7(b0, -j, j2, str2, (byte) 0));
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
            this.t2 = getConnectionsManager().sendRequest(new hkd((byte) 26), new vi(this, i, string, string2, (byte) 6));
            if (z2) {
                this.x2 = 0L;
                this.B2 = null;
                this.r2 = getConnectionsManager().getCurrentTime() + 3600;
                g1().edit().putLong("proxy_dialog", this.x2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", this.r2).commit();
                nm.h3(new yg7(this, (byte) 19));
            }
        }
    }

    public final void L0(final long r17, final int r19, long r20, defpackage.h2c r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.L0(long, int, long, h2c):void");
    }

    public final pdd L1(long j, boolean z) {
        HashSet hashSet = this.X4;
        if (hashSet != null && hashSet.contains(Long.valueOf(j)) && !z) {
            xo6 xo6Var = this.Y4;
            if (xo6Var == null) {
                return null;
            }
            return (pdd) xo6Var.f(j);
        }
        HashSet hashSet2 = this.X4;
        if (hashSet2 == null) {
            hashSet2 = new HashSet();
            this.X4 = hashSet2;
        }
        hashSet2.add(Long.valueOf(j));
        getMessagesStorage().a.b(new fh7(this, j, (byte) 9));
        return null;
    }

    public final boolean L2(int i, long j, boolean z) {
        Boolean bool = (Boolean) this.q5.get(j + "_" + i);
        if (bool != null && bool.booleanValue() == z) {
            return true;
        }
        return false;
    }

    public final boolean L3() {
        if (!getUserConfig().p() && !this.r4.u0.f) {
            return false;
        }
        return true;
    }

    public final void L4(Object obj, TLRPC.Document document) {
        if (obj != null && xa7.F3(document, false)) {
            ?? tLMethod = new TLMethod();
            i3c i3cVar = new i3c((byte) 0);
            tLMethod.id = i3cVar;
            i3cVar.id = document.id;
            i3cVar.access_hash = document.access_hash;
            byte[] bArr = document.file_reference;
            i3cVar.file_reference = bArr;
            if (bArr == null) {
                i3cVar.file_reference = new byte[0];
            }
            tLMethod.unsave = false;
            getConnectionsManager().sendRequest(tLMethod, new me5(this, obj, tLMethod, (byte) 18));
        }
    }

    public final void L5(long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.L5(long):void");
    }

    public final void M(long j, long j2, SparseBooleanArray sparseBooleanArray) {
        N(j, j2, sparseBooleanArray, false);
    }

    public final void M0(tub tubVar, qzc qzcVar, d8f d8fVar) {
        if (tubVar != null) {
            ?? tLMethod = new TLMethod();
            tLMethod.channel = j1(tubVar.id);
            tLMethod.participant = q1(qzcVar);
            getConnectionsManager().sendRequest(tLMethod, new hi1(d8fVar, (byte) 1));
            return;
        }
        d8fVar.a(null);
    }

    public final void M1() {
        L1(0L, false);
    }

    public final boolean M2(java.util.ArrayList r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.M2(java.util.ArrayList):boolean");
    }

    public final void M3(ni7 ni7Var) {
        for (int i = 0; i < 2; i++) {
            if (this.Q[i] == ni7Var) {
                o5(null);
                getNotificationCenter().k(yv7.r, Boolean.TRUE);
                return;
            }
        }
    }

    public final void M4(long j, kic kicVar) {
        Object[] objArr;
        boolean z;
        int i;
        if (kicVar == null) {
            return;
        }
        SharedPreferences sharedPreferences = this.c4;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        int i2 = 2;
        if (kicVar.business_bot_id != 0) {
            edit.putLong(ss6.n(j, "dialog_botid"), kicVar.business_bot_id);
            edit.putString("dialog_boturl" + j, kicVar.business_bot_manage_url);
            String str = "dialog_botflags" + j;
            boolean z2 = kicVar.business_bot_paused;
            if (kicVar.business_bot_can_reply) {
                i = 2;
            } else {
                i = 0;
            }
            edit.putInt(str, (z2 ? 1 : 0) + i);
        } else {
            edit.remove("dialog_botid" + j).remove("dialog_boturl" + j).remove("dialog_botflags" + j);
        }
        edit.putLong(ss6.n(j, "dialog_bar_paying_"), kicVar.charge_paid_message_stars);
        if (kicVar.spam && j > 0 && !v2(j)) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean k4 = k4(edit, j, kicVar.spam);
        int i3 = yv7.S0;
        int i4 = yv7.r;
        if (objArr == null) {
            if (sharedPreferences.getInt("dialog_bar_vis3" + j, 0) == 3) {
                edit.apply();
                if (k4) {
                    getNotificationCenter().k(i4, new Object[0]);
                }
                getNotificationCenter().k(i3, Long.valueOf(j));
                return;
            }
        }
        if (kicVar.flags == 0) {
            z = true;
        } else {
            z = false;
        }
        if (y21.a) {
            StringBuilder o = vs8.o(j, "peer settings loaded for ", " add = ");
            o.append(kicVar.add_contact);
            o.append(" block = ");
            o.append(kicVar.block_contact);
            o.append(" spam = ");
            o.append(kicVar.report_spam);
            o.append(" share = ");
            o.append(kicVar.share_contact);
            o.append(" geo = ");
            o.append(kicVar.report_geo);
            o.append(" hide = ");
            o.append(z);
            o.append(" distance = ");
            o.append(kicVar.geo_distance);
            o.append(" invite = ");
            o.append(kicVar.invite_members);
            tg4.b(o.toString());
        }
        String n = ss6.n(j, "dialog_bar_vis3");
        if (z) {
            i2 = 1;
        }
        edit.putInt(n, i2);
        edit.putBoolean("dialog_bar_share" + j, kicVar.share_contact);
        edit.putBoolean("dialog_bar_report" + j, kicVar.report_spam);
        edit.putBoolean("dialog_bar_add" + j, kicVar.add_contact);
        edit.putBoolean("dialog_bar_block" + j, kicVar.block_contact);
        edit.putBoolean("dialog_bar_exception" + j, kicVar.need_contacts_exception);
        edit.putBoolean("dialog_bar_location" + j, kicVar.report_geo);
        edit.putBoolean("dialog_bar_archived" + j, kicVar.autoarchived);
        edit.putBoolean("dialog_bar_invite" + j, kicVar.invite_members);
        edit.putString("dialog_bar_chat_with_admin_title" + j, kicVar.request_chat_title);
        edit.putBoolean("dialog_bar_chat_with_channel" + j, kicVar.request_chat_broadcast);
        edit.putInt("dialog_bar_chat_with_date" + j, kicVar.request_chat_date);
        if (sharedPreferences.getInt("dialog_bar_distance" + j, -1) != -2) {
            if ((kicVar.flags & 64) != 0) {
                edit.putInt(ss6.n(j, "dialog_bar_distance"), kicVar.geo_distance);
            } else {
                edit.remove("dialog_bar_distance" + j);
            }
        }
        if (j == getUserConfig().e()) {
            kicVar.business_bot_id = 1271266957L;
            kicVar.business_bot_manage_url = "https://telegram.org/";
        }
        edit.apply();
        this.l1.k(j, kicVar);
        if (k4) {
            getNotificationCenter().k(i4, new Object[0]);
        }
        getNotificationCenter().k(i3, Long.valueOf(j));
    }

    public final void M5(HashSet hashSet) {
        L5(0L);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            L5(((Long) it.next()).longValue());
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
                throw new UnsupportedOperationException("Method not decompiled: defpackage.kd7.run():void");
            }
        });
    }

    public final ii7 N0(long j) {
        ii7 ii7Var;
        TLMethod<?> tLMethod;
        if (this.W4 == null) {
            this.W4 = new HashMap();
        }
        boolean p = getUserConfig().p();
        if (this.W4.containsKey(Long.valueOf(j))) {
            ii7Var = (ii7) this.W4.get(Long.valueOf(j));
            if (ii7Var == null || ii7Var.a == p) {
                return ii7Var;
            }
        } else {
            ii7Var = null;
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i > 0) {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.bot = s1(j);
            tLMethod = tLMethod2;
        } else {
            ?? tLMethod3 = new TLMethod();
            if (i != 0) {
                tLMethod3.channel = j1(-j);
            }
            tLMethod = tLMethod3;
        }
        this.W4.put(Long.valueOf(j), null);
        getConnectionsManager().sendRequest(tLMethod, new wv6(this, p, j, (byte) 1));
        return ii7Var;
    }

    public final String N1(TLRPC.Reaction reaction) {
        pdd pddVar;
        boolean z;
        xo6 xo6Var = this.Y4;
        if (xo6Var == null || (pddVar = (pdd) xo6Var.f(0L)) == null) {
            return null;
        }
        for (int i = 0; i < pddVar.tags.size(); i++) {
            TLRPC.Reaction reaction2 = pddVar.tags.get(i).reaction;
            Paint paint = jd9.T;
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
                return pddVar.tags.get(i).title;
            }
        }
        return null;
    }

    public final boolean N2() {
        rzc c2 = c2(getUserConfig().e());
        if (c2 == null) {
            return false;
        }
        return !c2.sponsored_enabled;
    }

    public final void N3(e eVar, qzc qzcVar, String str, int i, d21 d21Var, boolean z, boolean z2) {
        if (qzcVar == null) {
            return;
        }
        boolean[] zArr = {false};
        if (d21Var != null) {
            d21Var.b = new yn1(zArr, (byte) 5);
            d21Var.d();
        }
        ve7 ve7Var = new ve7(this, eVar, d21Var, zArr, qzcVar, str, z, z2, r9);
        sy6 mediaDataController = getMediaDataController();
        long j = qzcVar.id;
        HashMap hashMap = mediaDataController.B1;
        oqb oqbVar = (oqb) hashMap.get(j + "_" + j);
        oqb[] oqbVarArr = {oqbVar};
        if (qzcVar.bot_has_main_app) {
            ve7Var.run();
        } else if (oqbVar == null) {
            sy6 mediaDataController2 = getMediaDataController();
            long j2 = qzcVar.id;
            mediaDataController2.K0(j2, j2, false, i, new we7(this, zArr, oqbVarArr, qzcVar, i, ve7Var));
        } else {
            ve7Var.run();
        }
    }

    public final boolean N4(String str, SparseIntArray sparseIntArray, SharedPreferences.Editor editor, ArrayList arrayList) {
        char c;
        StringBuilder sb = new StringBuilder();
        sparseIntArray.clear();
        int i = 0;
        while (true) {
            String str2 = null;
            int i2 = 1;
            if (i < arrayList.size()) {
                if (arrayList.get(i) instanceof eac) {
                    str2 = ((eac) arrayList.get(i)).value;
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

    public final boolean N5(long j, id9 id9Var, boolean z) {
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
                pdd pddVar = (pdd) this.Y4.f(j2);
                if (pddVar == null) {
                    if (j2 != 0) {
                        xo6 xo6Var = this.Y4;
                        pddVar = new pdd();
                        xo6Var.k(j2, pddVar);
                    }
                }
                int i3 = 0;
                boolean z3 = false;
                while (i3 < pddVar.tags.size()) {
                    cmc cmcVar = pddVar.tags.get(i3);
                    if (id9Var.f(cmcVar.reaction)) {
                        int i4 = cmcVar.count;
                        if (z) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        int max = Math.max(0, i + i4);
                        cmcVar.count = max;
                        if (max <= 0) {
                            pddVar.tags.remove(i3);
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
                    ?? tLObject = new TLObject();
                    tLObject.reaction = id9Var.g();
                    tLObject.count = 1;
                    pddVar.tags.add(tLObject);
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void O() {
        hx2 contactsController = getContactsController();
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
        Utilities.e.b(new mw2(contactsController, (byte) 4));
        MediaController.x().j();
        xx7 notificationsController = getNotificationsController();
        notificationsController.w.clear();
        notificationsController.x.clear();
        notificationsController.U = false;
        xx7.o0.b(new lx7(notificationsController, (byte) 2));
        vfa sendMessagesHelper = getSendMessagesHelper();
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
        sendMessagesHelper.K.q();
        y5a secretChatHelper = getSecretChatHelper();
        secretChatHelper.a.clear();
        secretChatHelper.e.clear();
        secretChatHelper.b.clear();
        secretChatHelper.c.clear();
        secretChatHelper.d.clear();
        secretChatHelper.f.clear();
        secretChatHelper.h.clear();
        secretChatHelper.n = false;
        ek6 locationController = getLocationController();
        locationController.M.clear();
        locationController.N.b();
        locationController.c.b();
        locationController.K.b();
        locationController.d.b();
        ek6.s();
        Utilities.d.b(new vj6(locationController, (byte) 2));
        sy6 mediaDataController = getMediaDataController();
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
            Utilities.e.b(new yt6((byte) 1));
        }
        mediaDataController.e0.clear();
        mediaDataController.r1 = false;
        mediaDataController.q1 = false;
        mediaDataController.m1.clear();
        mediaDataController.n1.clear();
        mediaDataController.o1.clear();
        mediaDataController.p1.clear();
        nm.h3(new fy6(mediaDataController, (byte) 5));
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
            db5.A(cVar.N);
            cVar.K.clear();
            cVar.R.clear();
            WalletEngine2 walletEngine2 = cVar.b;
            if (walletEngine2 != null) {
                walletEngine2.close();
                cVar.b = null;
                cVar.d = null;
            }
            ja5 ja5Var = cVar.o;
            if (ja5Var != null) {
                ja5Var.b();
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
            nb5 nb5Var = cVar.t;
            if (nb5Var != null) {
                nb5Var.h();
                cVar.t = null;
            }
            nm.r(cVar.I);
            nm.r(cVar.J);
            synchronized (c.class) {
                if (c.U[cVar.a] == cVar) {
                    c.U[cVar.a] = null;
                }
            }
        }
        int i4 = this.currentAccount;
        za5 za5Var = za5.y[i4];
        if (za5Var != null) {
            int i5 = za5Var.a;
            if (za5Var.e >= 0) {
                ConnectionsManager.getInstance(i5).cancelRequest(za5Var.e, true);
                za5Var.e = -1;
            }
            za5Var.b();
            nm.r(za5Var.h);
            nm.r(za5Var.i);
            za5Var.g = -1;
            za5Var.f = null;
            za5Var.r();
            za5Var.m = -1L;
            za5Var.j = 0;
            za5Var.l = false;
            za5Var.b = null;
            za5Var.c = 0L;
            za5Var.d = 0L;
            za5Var.k = 0;
            za5Var.v.clear();
            za5.m(i5).edit().clear().apply();
        }
        za5.m(i4).edit().clear().apply();
        deb debVar = this.j0;
        if (debVar != null) {
            debVar.p();
        }
        w3f w3fVar = this.l0;
        if (w3fVar != null) {
            w3fVar.a();
        }
        Utilities.d.b(new zsa(eta.n(this.currentAccount), (byte) 0));
        this.s3 = false;
        zm3.J4[this.currentAccount] = false;
        this.c4.edit().clear().commit();
        this.e4.edit().putLong("lastGifLoadTime", 0L).putLong("lastStickersLoadTime", 0L).putLong("lastStickersLoadTimeMask", 0L).putLong("lastStickersLoadTimeFavs", 0L).commit();
        ss6.j(this.d4.edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("gifhint"), "reminderhint", "soundHint", "dcDomainName2", "webFileDatacenterId").remove("themehint").remove("showFiltersTooltip").remove("transcribeButtonPressed").commit();
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("shortcut_widget", 0);
        SharedPreferences.Editor editor = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        AppWidgetManager appWidgetManager = null;
        for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
            String key = entry.getKey();
            if (key.startsWith("account") && ((Integer) entry.getValue()).intValue() == this.currentAccount) {
                Integer A = Utilities.A(key);
                int intValue = A.intValue();
                if (editor == null) {
                    editor = sharedPreferences.edit();
                    appWidgetManager = AppWidgetManager.getInstance(a.b);
                }
                editor.putBoolean("deleted" + intValue, true);
                if (sharedPreferences.getInt("type" + intValue, 0) == 0) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(A);
                } else {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(A);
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
        ni7[] ni7VarArr = this.Q;
        ni7VarArr[1] = null;
        ni7VarArr[0] = null;
        this.L0.clear();
        this.O0.clear();
        this.P0 = false;
        this.R0.clear();
        this.Q0 = false;
        this.f4 = false;
        Utilities.d.b(new yg7(this, (byte) 15));
        this.s0.clear();
        this.t0.clear();
        this.u0.clear();
        this.C0.clear();
        int i8 = 0;
        while (true) {
            xo6[] xo6VarArr = this.e0;
            if (i8 >= xo6VarArr.length) {
                break;
            }
            xo6 xo6Var = xo6VarArr[i8];
            if (xo6Var != null) {
                xo6Var.b();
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
        Utilities.d.b(new yg7(this, (byte) 16));
        if (this.V1 != null) {
            Utilities.d.a(this.V1);
            this.V1 = null;
        }
        h();
        nm.h3(new yg7(this, (byte) 17));
    }

    public final tub O0(Long l) {
        return (tub) this.b.get(l);
    }

    public final o6d O1(long j) {
        return P1(j, false);
    }

    public final void O3(String str, final e eVar, final int i, final d21 d21Var) {
        tub tubVar;
        qzc qzcVar;
        if (str != null && eVar != null) {
            TLObject g2 = g2(str);
            if (g2 instanceof qzc) {
                qzcVar = (qzc) g2;
                if (!qzcVar.min) {
                    tubVar = null;
                }
                qzcVar = null;
                tubVar = null;
            } else {
                if (g2 instanceof tub) {
                    tub tubVar2 = (tub) g2;
                    if (!tubVar2.min) {
                        tubVar = tubVar2;
                        qzcVar = null;
                    }
                }
                qzcVar = null;
                tubVar = null;
            }
            if (qzcVar != null) {
                P3(qzcVar, null, eVar, i);
            } else if (tubVar != null) {
                P3(null, tubVar, eVar, 1);
            } else if (eVar.getParentActivity() != null) {
                final ze[] zeVarArr = {new ze(3, null, eVar.getParentActivity())};
                final boolean[] zArr = {false};
                getMessagesController().e2().a(str, null, new d8f() {
                    @Override
                    public final void a(Object obj) {
                        Long l = (Long) obj;
                        d21 d21Var2 = d21Var;
                        ze[] zeVarArr2 = zeVarArr;
                        try {
                            if (d21Var2 != null) {
                                d21Var2.b();
                            } else {
                                zeVarArr2[0].dismiss();
                            }
                        } catch (Exception unused) {
                        }
                        zeVarArr2[0] = null;
                        e eVar2 = eVar;
                        eVar2.setVisibleDialog(null);
                        if (!zArr[0]) {
                            if (l != null) {
                                int i2 = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
                                gj7 gj7Var = gj7.this;
                                if (i2 < 0) {
                                    gj7Var.P3(null, gj7Var.O0(Long.valueOf(-l.longValue())), eVar2, 1);
                                } else {
                                    gj7Var.P3(gj7Var.b2(l), null, eVar2, i);
                                }
                            } else if (eVar2.getParentActivity() != null) {
                                try {
                                    if (eVar2 instanceof yv1) {
                                        ((yv1) eVar2).ec();
                                    }
                                    u41.b0(eVar2).t(ki6.M0(2131747703, null), null).j();
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                }
                            }
                        }
                    }
                });
                if (d21Var != null) {
                    d21Var.b = new yn1(zArr, (byte) 6);
                    d21Var.d();
                    return;
                }
                nm.i3(new in6(zeVarArr, zArr, eVar, (byte) 25), 500L);
            }
        }
    }

    public final void O4(long j, pdd pddVar) {
        getMessagesStorage().a.b(new ti6(this, j, pddVar, (byte) 8));
    }

    public final void O5() {
        int i;
        long j;
        int i2;
        long j2;
        int i3;
        long j3;
        int i4;
        xo6 xo6Var;
        boolean z;
        int i5;
        boolean z2;
        long currentTimeMillis = System.currentTimeMillis();
        int i6 = 0;
        G(false);
        ArrayList arrayList = this.P1;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList2 = this.N1;
        int size = arrayList2.size();
        int i7 = 0;
        while (true) {
            i = 1;
            if (i7 >= size) {
                break;
            }
            zi7 zi7Var = (zi7) arrayList2.get(i7);
            if (zi7Var.f <= elapsedRealtime) {
                P(zi7Var);
                arrayList2.remove(i7);
                this.O1.l(zi7Var.a);
                i7--;
                size--;
            }
            i7++;
        }
        int size2 = arrayList.size();
        int i8 = 0;
        while (i8 < size2) {
            zi7 zi7Var2 = (zi7) arrayList.get(i8);
            if (zi7Var2.f <= elapsedRealtime) {
                P(zi7Var2);
                arrayList.remove(i8);
                this.Q1.remove(zi7Var2.a + "_" + zi7Var2.b);
                i8 += -1;
                size2 += -1;
            }
            i8++;
        }
        eta n = eta.n(this.currentAccount);
        if (n.getUserConfig().o()) {
            gta gtaVar = n.R;
            if (!gtaVar.c || !gtaVar.b.isEmpty()) {
                gtaVar.l();
            }
            if (!n.x) {
                n.x = true;
                nm.h3(new yt6((byte) 26));
                n.v("launch: " + u4.q(a.b) + " primary=" + n.r() + " frozen=" + n.a + " state=" + eta.g(n.c));
                if (n.r()) {
                    if (!n.a && !n.p()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    n.d("launch", z2);
                } else {
                    l4d l4dVar = n.c;
                    if (n.getMessagesController().r4.B.f || n.a || (l4dVar != null && (l4dVar.required || l4dVar.restricted || l4dVar.limited))) {
                        n.u(null);
                    }
                }
            } else {
                int currentTime = n.getConnectionsManager().getCurrentTime();
                if (!n.f.isEmpty() && !n.y && currentTime >= n.s && currentTime >= n.w) {
                    n.m();
                }
                l4d l4dVar2 = n.c;
                if (n.r() && n.e() && (i5 = l4dVar2.next_check) != 0 && (l4dVar2.flags & 256) != 0 && currentTime >= i5 && n.r != i5) {
                    n.r = i5;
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
                        ?? tLMethod = new TLMethod();
                        tLMethod.offline = false;
                        this.I2 = getConnectionsManager().sendRequest(tLMethod, new ld7(this, (byte) 9));
                    }
                } else if (this.J2 != 2 && !this.K2 && Math.abs(System.currentTimeMillis() - getConnectionsManager().getPauseTime()) >= 2000) {
                    this.J2 = (byte) 2;
                    if (this.I2 != 0) {
                        getConnectionsManager().cancelRequest(this.I2, true);
                    }
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.offline = true;
                    this.I2 = getConnectionsManager().sendRequest(tLMethod2, new ld7(this, (byte) 10));
                }
                if (this.S0.m() != 0) {
                    for (int i9 = 0; i9 < this.S0.m(); i9++) {
                        long j6 = this.S0.j(i9);
                        if (Math.abs(currentTimeMillis - this.T0.valueAt(i9)) >= 1500) {
                            if (y21.a) {
                                tg4.b("QUEUE CHANNEL " + j6 + " UPDATES WAIT TIMEOUT - CHECK QUEUE");
                            }
                            W3(0, j6);
                        }
                    }
                }
                for (int i10 = 0; i10 < 3; i10++) {
                    if (a2(i10) != 0 && Math.abs(currentTimeMillis - a2(i10)) >= 1500) {
                        if (y21.a) {
                            tg4.b(i10 + " QUEUE UPDATES WAIT TIMEOUT - CHECK QUEUE");
                        }
                        g4(i10, 0);
                    }
                }
            }
            int currentTime2 = getConnectionsManager().getCurrentTime();
            if (Math.abs(System.currentTimeMillis() - this.I0) >= 5000) {
                this.I0 = System.currentTimeMillis();
                if (this.F0.m() != 0) {
                    int i11 = 0;
                    while (true) {
                        int m = this.F0.m();
                        xo6Var = this.F0;
                        if (i11 >= m) {
                            break;
                        }
                        long j7 = xo6Var.j(i11);
                        ?? tLMethod3 = new TLMethod();
                        tLMethod3.id = new ArrayList<>();
                        tLMethod3.peer = n1(j7);
                        tLMethod3.id = (ArrayList) this.F0.n(i11);
                        if (i11 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        tLMethod3.increment = z;
                        getConnectionsManager().sendRequest(tLMethod3, new xe7(this, j7, (Object) tLMethod3, (byte) 6));
                        i11++;
                        currentTime2 = currentTime2;
                        j4 = j4;
                    }
                    j = j4;
                    i2 = currentTime2;
                    xo6Var.b();
                } else {
                    j = 1000;
                    i2 = currentTime2;
                }
                if (this.H0 > 0) {
                    nm.h3(new ee7(this, i2, (byte) 2));
                }
            } else {
                j = 1000;
                i2 = currentTime2;
            }
            if (!this.f0.isEmpty()) {
                ArrayList arrayList3 = null;
                for (Map.Entry entry : this.f0.entrySet()) {
                    if (((Integer) entry.getValue()).intValue() < i2 - 30) {
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        arrayList3.add((Long) entry.getKey());
                    }
                }
                if (arrayList3 != null) {
                    int size3 = arrayList3.size();
                    int i12 = 0;
                    while (i12 < size3) {
                        Object obj = arrayList3.get(i12);
                        i12++;
                        this.f0.remove((Long) obj);
                    }
                    nm.h3(new sd7(this, (byte) 25));
                }
            }
            if (this.v0.size() != 0) {
                int i13 = 0;
                while (i13 < this.v0.size()) {
                    long keyAt = this.v0.keyAt(i13);
                    if (this.v0.valueAt(i13) < System.currentTimeMillis() / j) {
                        this.v0.delete(keyAt);
                        i13--;
                        if (this.w0.h(keyAt) >= 0) {
                            K0(keyAt);
                        }
                    }
                    i13++;
                }
            }
            if (this.x0.size() != 0) {
                long elapsedRealtime2 = SystemClock.elapsedRealtime() / j;
                int i14 = 0;
                while (i14 < this.x0.size()) {
                    long keyAt2 = this.x0.keyAt(i14);
                    if (this.x0.valueAt(i14) < elapsedRealtime2) {
                        int h = this.w0.h(keyAt2);
                        LongSparseIntArray longSparseIntArray = this.x0;
                        if (h >= 0) {
                            longSparseIntArray.put(keyAt2, (int) (300 + elapsedRealtime2));
                        } else {
                            longSparseIntArray.delete(keyAt2);
                            i14--;
                        }
                        ?? tLMethod4 = new TLMethod();
                        tLMethod4.peer = n1(-keyAt2);
                        getConnectionsManager().sendRequest(tLMethod4, new jd7(this, keyAt2, (byte) 12));
                    }
                    i14++;
                }
            }
            if (this.b0.isEmpty() && this.h0 == this.b0.size()) {
                j2 = currentTimeMillis;
                i3 = 1;
                j3 = 0;
            } else {
                ArrayList arrayList4 = new ArrayList(this.b0.keySet());
                int i15 = 0;
                int i16 = 0;
                while (i15 < arrayList4.size()) {
                    Long l = (Long) arrayList4.get(i15);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b0.get(l);
                    if (concurrentHashMap != null) {
                        ArrayList arrayList5 = new ArrayList(concurrentHashMap.keySet());
                        int i17 = i6;
                        while (i17 < arrayList5.size()) {
                            Integer num = (Integer) arrayList5.get(i17);
                            ArrayList arrayList6 = (ArrayList) concurrentHashMap.get(num);
                            long j8 = j5;
                            if (arrayList6 != null) {
                                int i18 = i6;
                                while (i18 < arrayList6.size()) {
                                    yi7 yi7Var = (yi7) arrayList6.get(i18);
                                    int i19 = i;
                                    if (yi7Var.c instanceof znc) {
                                        i4 = 30000;
                                    } else {
                                        i4 = 5900;
                                    }
                                    long j9 = currentTimeMillis;
                                    if (yi7Var.a + i4 < j9) {
                                        arrayList6.remove(yi7Var);
                                        i18--;
                                        i16 = i19;
                                    }
                                    i18++;
                                    i = i19;
                                    currentTimeMillis = j9;
                                }
                            }
                            long j10 = currentTimeMillis;
                            int i20 = i;
                            if (arrayList6 == null || arrayList6.isEmpty()) {
                                concurrentHashMap.remove(num);
                                arrayList5.remove(i17);
                                i17--;
                            }
                            i17++;
                            j5 = j8;
                            i = i20;
                            currentTimeMillis = j10;
                            i6 = 0;
                        }
                    }
                    long j11 = currentTimeMillis;
                    int i21 = i;
                    long j12 = j5;
                    if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                        this.b0.remove(l);
                        arrayList4.remove(i15);
                        i15--;
                    }
                    i15++;
                    j5 = j12;
                    i = i21;
                    currentTimeMillis = j11;
                    i6 = 0;
                }
                j2 = currentTimeMillis;
                i3 = i;
                j3 = j5;
                I5();
                if (i16 != 0) {
                    nm.h3(new sd7(this, (byte) 26));
                }
            }
            if (aje.o == i3 && Math.abs(j2 - y5) >= 60) {
                nm.h3(this.F2);
                y5 = j2;
            }
            if (getUserConfig().n0 != null && Math.abs(j2 - z5) >= 60) {
                nm.h3(this.G2);
                z5 = j2;
            }
            if (this.i2 != j3 && Math.abs(SystemClock.elapsedRealtime() - this.i2) >= 10800000) {
                PushListenerController.sendRegistrationToServer(fna.e, fna.f);
            }
            getLocationController().t();
            L(false);
            if (this.D2 <= getConnectionsManager().getCurrentTime() && !this.C2 && getUserConfig().o()) {
                this.C2 = true;
                getConnectionsManager().sendRequest(new hkd((byte) 28), new ld7(this, (byte) 0));
            }
        }
    }

    public final void P(zi7 zi7Var) {
        TLMethod<?> tLMethod;
        if (zi7Var.b != 0 && zi7Var.c == 0) {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.msg_id = (int) zi7Var.b;
            tLMethod2.peer = n1(zi7Var.a);
            tLMethod2.read_max_id = zi7Var.d;
            getConnectionsManager().sendRequest(tLMethod2, new ag1((byte) 2));
            return;
        }
        boolean B = fj3.B(zi7Var.a);
        long j = zi7Var.a;
        if (!B) {
            p5c n1 = n1(j);
            if (zi7Var.c != 0) {
                ?? tLMethod3 = new TLMethod();
                tLMethod3.parent_peer = n1(zi7Var.a);
                tLMethod3.peer = n1(zi7Var.c);
                tLMethod3.max_id = zi7Var.d;
                tLMethod = tLMethod3;
            } else if (n1 instanceof r5c) {
                ?? tLMethod4 = new TLMethod();
                tLMethod4.channel = j1(-zi7Var.a);
                tLMethod4.max_id = zi7Var.d;
                tLMethod = tLMethod4;
            } else {
                ?? tLMethod5 = new TLMethod();
                tLMethod5.peer = n1;
                tLMethod5.max_id = zi7Var.d;
                tLMethod = tLMethod5;
            }
            getConnectionsManager().sendRequest(tLMethod, new ld7(this, (byte) 26));
            return;
        }
        TLRPC.EncryptedChat c1 = c1(Integer.valueOf((int) (j & 4294967295L)));
        byte[] bArr = c1.auth_key;
        if (bArr != null && bArr.length > 1 && (c1 instanceof TLRPC.TL_encryptedChat)) {
            ?? tLMethod6 = new TLMethod();
            ?? tLObject = new TLObject();
            tLMethod6.peer = tLObject;
            tLObject.chat_id = c1.id;
            tLObject.access_hash = c1.access_hash;
            tLMethod6.max_date = zi7Var.e;
            getConnectionsManager().sendRequest(tLMethod6, new ag1((byte) 2));
        }
    }

    public final vub P0(long j) {
        return (vub) this.h1.f(j);
    }

    public final o6d P1(long j, boolean z) {
        xo6 xo6Var;
        tub O0;
        if (z) {
            xo6Var = this.A1;
        } else {
            xo6Var = this.z1;
        }
        xo6 xo6Var2 = xo6Var;
        cj7 cj7Var = (cj7) xo6Var2.f(j);
        if (cj7Var != null) {
            return cj7Var.a;
        }
        if (!z && ((O0 = O0(Long.valueOf(-j))) == null || !pe2.k(O0))) {
            return null;
        }
        ?? obj = new Object();
        xo6Var2.k(j, obj);
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(j);
        tLMethod.for_live_stories = z;
        getConnectionsManager().sendRequest(tLMethod, new ju0(this, xo6Var2, j, (cj7) obj, z));
        return null;
    }

    public final boolean P2(long j) {
        String str = "dialog_bar_vis3" + j;
        SharedPreferences sharedPreferences = this.c4;
        if (sharedPreferences.getInt(str, 0) != 2 || (!ss6.y("dialog_bar_report", j, sharedPreferences, false) && !ss6.y("dialog_bar_block", j, sharedPreferences, false))) {
            return false;
        }
        return true;
    }

    public final void P3(defpackage.qzc r8, defpackage.tub r9, org.telegram.ui.ActionBar.e r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.P3(qzc, tub, org.telegram.ui.ActionBar.e, int):void");
    }

    public final void P4(zie zieVar, yie yieVar, boolean z, boolean z2) {
        TLRPC.TL_theme tL_theme;
        if (yieVar != null) {
            tL_theme = yieVar.r;
        } else {
            tL_theme = zieVar.J;
        }
        if (tL_theme != null) {
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLObject.id = tL_theme.id;
            tLObject.access_hash = tL_theme.access_hash;
            tLMethod.theme = tLObject;
            tLMethod.unsave = z2;
            getConnectionsManager().sendRequest(tLMethod, new ag1((byte) 2));
            getConnectionsManager().resumeNetworkMaybe();
        }
        if (!z2) {
            l2(zieVar, yieVar, z);
        }
    }

    public final void P5(String str, TLObject tLObject, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            ConcurrentHashMap concurrentHashMap = this.e;
            concurrentHashMap.remove(str);
            if (z) {
                concurrentHashMap.put(str.toLowerCase(), tLObject);
            }
        }
    }

    public final void Q(Activity activity, tub tubVar, e eVar, ol7 ol7Var) {
        ze zeVar;
        ?? tLMethod = new TLMethod();
        tLMethod.channel = k1(tubVar);
        if (activity != null) {
            zeVar = new ze(3, null, activity);
        } else {
            zeVar = null;
        }
        int sendRequest = getConnectionsManager().sendRequest(tLMethod, new ip0(this, activity, zeVar, ol7Var, eVar, (Object) tLMethod, (byte) 3));
        if (zeVar != null) {
            zeVar.setOnCancelListener(new wf7(this, sendRequest, (byte) 1));
            try {
                zeVar.r(400L);
            } catch (Exception unused) {
            }
        }
    }

    public final int Q0(long j) {
        vub P0 = w1(this.currentAccount).P0(-j);
        if (P0 != null && (!(P0 instanceof qvb) ? (P0.flags2 & 8192) != 0 : (P0.flags & 1048576) != 0)) {
            return P0.reactions_limit;
        }
        return this.r4.z3.f();
    }

    public final long Q1(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i > 0) {
            if (j == getUserConfig().e()) {
                return 0L;
            }
            rzc c2 = c2(j);
            if (c2 != null) {
                return c2.send_paid_messages_stars;
            }
            qzc b2 = b2(Long.valueOf(j));
            if (b2 != null && b2.send_paid_messages_stars > 0) {
                return fj3.j(T2(b2.id));
            }
        } else if (i < 0) {
            long j2 = -j;
            tub O0 = O0(Long.valueOf(j2));
            if (pe2.N(O0)) {
                return 0L;
            }
            if (pe2.p0(O0) && pe2.A(this.currentAccount, O0, 24)) {
                return 0L;
            }
            vub P0 = P0(j2);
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
        return !"disabled".equals((String) this.r4.a3.g);
    }

    public final void Q3(int i) {
        boolean z;
        ArrayList arrayList;
        qzc f;
        if (i == 1) {
            Context context = a.b;
            int i2 = this.currentAccount;
            long e = getUserConfig().e();
            if (e == 0) {
                Object obj = db5.g;
            } else {
                synchronized (db5.g) {
                    ArrayList o = db5.o(context, e);
                    int size = o.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = o.get(i3);
                        i3++;
                        new db5(i2, context, (String) obj2).C();
                    }
                }
            }
            if (getUserConfig().d && fna.f.length() == 0) {
                ?? tLMethod = new TLMethod();
                tLMethod.other_uids = new ArrayList<>();
                tLMethod.token = fna.f;
                tLMethod.token_type = fna.e;
                for (int i4 = 0; i4 < 4; i4++) {
                    b6f h = b6f.h(i4);
                    if (i4 != this.currentAccount && h.o()) {
                        tLMethod.other_uids.add(Long.valueOf(h.e()));
                    }
                }
                getConnectionsManager().sendRequest(tLMethod, new ag1((byte) 2));
            }
            hkd hkdVar = new hkd((byte) 16);
            ConnectionsManager connectionsManager = getConnectionsManager();
            eta n = eta.n(this.currentAccount);
            Utilities.d.b(new dy6(n, n.R.f(), new d77(connectionsManager, hkdVar, (byte) 26), (byte) 25));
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
        ue4.a(ue4.k.d(this.currentAccount, 0, 0, false));
        nxh.a(this.currentAccount);
        ArrayList arrayList2 = (ArrayList) getNotificationCenter().a.get(yv7.J2);
        if (arrayList2 == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(arrayList2.size());
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                uv7 uv7Var = (uv7) arrayList2.get(i5);
                if (uv7Var instanceof xv7) {
                    uv7Var = (uv7) ((xv7) uv7Var).b.get();
                }
                if (uv7Var != null) {
                    arrayList.add(uv7Var);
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
        if (b6f.w0 == this.currentAccount) {
            int i7 = 0;
            while (true) {
                if (i7 < 4) {
                    if (b6f.h(i7).o()) {
                        break;
                    }
                    i7++;
                } else {
                    i7 = -1;
                    break;
                }
            }
            if (i7 != -1) {
                b6f.w0 = i7;
                b6f.h(0).u(false);
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null) {
                    launchActivity.J();
                }
            }
        }
        getNotificationCenter().k(yv7.J2, new Object[0]);
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new tk7(messagesStorage, false, (byte) 1));
        O();
        hx2 contactsController = getContactsController();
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
                        if (b6f.h(i9).f() != null) {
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

    public final void Q4(defpackage.zie r20, defpackage.yie r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.Q4(zie, yie):void");
    }

    public final void Q5(boolean z, boolean z2) {
        v4d v4dVar = this.w5;
        if (v4dVar != null) {
            v4dVar.open_external_browser = z;
            v4dVar.display_close_button = z2;
            l5(v4dVar);
        }
        ?? tLMethod = new TLMethod();
        tLMethod.open_external_browser = z;
        tLMethod.display_close_button = z2;
        getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new le7(this, (byte) 1));
    }

    public final void R(Context context, long j, e eVar, rl7 rl7Var, zb2 zb2Var) {
        ze zeVar;
        ?? tLMethod = new TLMethod();
        tLMethod.chat_id = j;
        if (context != null) {
            zeVar = new ze(3, null, context);
        } else {
            zeVar = null;
        }
        int sendRequest = getConnectionsManager().sendRequest(tLMethod, new vf7(this, context, zeVar, rl7Var, j, zb2Var, eVar, (a1e) tLMethod));
        if (zeVar != null) {
            zeVar.setOnCancelListener(new wf7(this, sendRequest, (byte) 0));
            try {
                zeVar.show();
            } catch (Exception unused) {
            }
        }
    }

    public final li7 R0(long j) {
        LongSparseArray longSparseArray = this.p5;
        li7 li7Var = (li7) longSparseArray.get(j);
        if (li7Var == null) {
            li7 li7Var2 = new li7(this.currentAccount, j);
            longSparseArray.put(j, li7Var2);
            return li7Var2;
        }
        return li7Var;
    }

    public final dj7 R1(long j) {
        xo6 xo6Var = this.y1;
        dj7 dj7Var = (dj7) xo6Var.f(j);
        if (dj7Var != null && (dj7Var.d || Math.abs(SystemClock.elapsedRealtime() - dj7Var.c) <= 300000)) {
            return dj7Var;
        }
        if (j >= 0 ? !n6f.v(b2(Long.valueOf(j))) : !pe2.T(O0(Long.valueOf(-j)))) {
            return null;
        }
        ?? obj = new Object();
        obj.d = true;
        xo6Var.k(j, obj);
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(j);
        getConnectionsManager().sendRequest(tLMethod, new xe7(this, j, (Object) obj, (byte) 0));
        return null;
    }

    public final boolean R2() {
        return !"disabled".equals((String) this.r4.Z2.g);
    }

    public final boolean R3(long j, boolean z, p5c p5cVar, long j2) {
        p5c p5cVar2;
        NativeByteBuffer nativeByteBuffer;
        long B;
        yxb yxbVar = (yxb) this.W.f(j);
        if (yxbVar != null) {
            if (yxbVar.pinned == z) {
                return true;
            }
            int i = yxbVar.folder_id;
            ArrayList Y0 = Y0(i);
            yxbVar.pinned = z;
            if (z) {
                int i2 = 0;
                for (int i3 = 0; i3 < Y0.size(); i3++) {
                    yxb yxbVar2 = (yxb) Y0.get(i3);
                    if (!(yxbVar2 instanceof kyb)) {
                        if (!yxbVar2.pinned) {
                            if (yxbVar2.id != this.x2) {
                                break;
                            }
                        } else {
                            i2 = Math.max(yxbVar2.pinnedNum, i2);
                        }
                    }
                }
                yxbVar.pinnedNum = i2 + 1;
            } else {
                yxbVar.pinnedNum = 0;
            }
            NativeByteBuffer nativeByteBuffer2 = null;
            o5(null);
            if (!z && !Y0.isEmpty() && h50.g(1, Y0) == yxbVar && !this.Z1.get(i)) {
                rh4.v(1, Y0);
            }
            getNotificationCenter().k(yv7.r, new Object[0]);
            if (!fj3.B(j) && j2 != -1) {
                ?? tLMethod = new TLMethod();
                tLMethod.pinned = z;
                if (p5cVar == null) {
                    p5cVar2 = n1(j);
                } else {
                    p5cVar2 = p5cVar;
                }
                if (!(p5cVar2 instanceof x5c)) {
                    ?? tLObject = new TLObject();
                    tLObject.peer = p5cVar2;
                    tLMethod.peer = tLObject;
                    if (j2 == 0) {
                        try {
                            nativeByteBuffer = new NativeByteBuffer(p5cVar2.getObjectSize() + 16);
                        } catch (Exception e) {
                            e = e;
                        }
                        try {
                            nativeByteBuffer.writeInt32(4);
                            nativeByteBuffer.writeInt64(j);
                            nativeByteBuffer.writeBool(z);
                            p5cVar2.serializeToStream(nativeByteBuffer);
                        } catch (Exception e2) {
                            e = e2;
                            nativeByteBuffer2 = nativeByteBuffer;
                            tg4.g(e, true);
                            nativeByteBuffer = nativeByteBuffer2;
                            B = getMessagesStorage().B(nativeByteBuffer);
                            getConnectionsManager().sendRequest(tLMethod, new jd7(this, B, (byte) 10));
                            xl7 messagesStorage = getMessagesStorage();
                            messagesStorage.a.b(new wj7(messagesStorage, yxbVar.pinnedNum, j, (byte) 3));
                            return true;
                        }
                        B = getMessagesStorage().B(nativeByteBuffer);
                    } else {
                        B = j2;
                    }
                    getConnectionsManager().sendRequest(tLMethod, new jd7(this, B, (byte) 10));
                }
            }
            xl7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new wj7(messagesStorage2, yxbVar.pinnedNum, j, (byte) 3));
            return true;
        }
        return false;
    }

    public final void R4() {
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

    public final int S(String str, ArrayList arrayList, String str2, int i, boolean z, Location location, String str3, int i2, e eVar) {
        boolean z2 = true;
        if (i == 0 && !z) {
            ?? tLMethod = new TLMethod();
            tLMethod.users = new ArrayList<>();
            tLMethod.title = str;
            if (i2 >= 0) {
                tLMethod.ttl_period = i2;
                tLMethod.flags |= 1;
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                qzc b2 = b2((Long) arrayList.get(i3));
                if (b2 != null) {
                    tLMethod.users.add(u1(b2));
                }
            }
            return getConnectionsManager().sendRequest(tLMethod, new me5(this, eVar, tLMethod, (byte) 16), 2);
        } else if (!z && i != 2 && i != 4 && i != 5) {
            return 0;
        } else {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.title = str;
            if (str2 == null) {
                str2 = "";
            }
            tLMethod2.about = str2;
            tLMethod2.for_import = z;
            if (!z && i != 4 && i != 5) {
                tLMethod2.broadcast = true;
            } else {
                tLMethod2.megagroup = true;
            }
            if (i != 5) {
                z2 = false;
            }
            tLMethod2.forum = z2;
            if (location != null) {
                g4c g4cVar = new g4c((byte) 0);
                tLMethod2.geo_point = g4cVar;
                g4cVar.lat = location.getLatitude();
                tLMethod2.geo_point._long = location.getLongitude();
                tLMethod2.address = str3;
                tLMethod2.flags |= 4;
            }
            return getConnectionsManager().sendRequest(tLMethod2, new me5(this, eVar, tLMethod2, (byte) 17), 2);
        }
    }

    public final bh6 S0(long j) {
        tub O0;
        ?? obj = new Object();
        ArrayList arrayList = (ArrayList) this.x.f(j);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                yxb yxbVar = (yxb) arrayList.get(i);
                long j2 = yxbVar.id;
                boolean z = true;
                if (j2 < 0 && (O0 = O0(Long.valueOf(-j2))) != null && (O0.forum || (O0.monoforum && pe2.A(this.currentAccount, O0, 24)))) {
                    w1(this.currentAccount).m4.i(O0.id);
                    int i2 = obj.a;
                    int[] iArr = tte.w;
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
                    int i5 = yxbVar.unread_count;
                    obj.a = i4 + i5;
                    obj.b += yxbVar.unread_mentions_count;
                    obj.c += yxbVar.unread_reactions_count;
                    obj.d += yxbVar.unread_poll_votes_count;
                    boolean z3 = obj.e;
                    if (!z3 && i5 > 0) {
                        obj.e = z3 | (!t2(yxbVar.id, 0L, null));
                    }
                }
            }
        }
        return obj;
    }

    public final deb S1() {
        deb debVar = this.j0;
        if (debVar != null) {
            return debVar;
        }
        synchronized (D5[this.currentAccount]) {
            deb debVar2 = this.j0;
            if (debVar2 != null) {
                return debVar2;
            }
            deb debVar3 = new deb(this.currentAccount);
            this.j0 = debVar3;
            return debVar3;
        }
    }

    public final boolean S2(long j) {
        if (j != 0 && !fj3.B(j) && j != getUserConfig().e()) {
            String str = "dialog_bar_vis3" + j;
            SharedPreferences sharedPreferences = this.c4;
            if (sharedPreferences.getInt(str, 0) == 2 && ss6.y("dialog_bar_report", j, sharedPreferences, false) && !ss6.y("dialog_bar_replied", j, sharedPreferences, false)) {
                return true;
            }
        }
        return false;
    }

    public final void S3(tub tubVar, qzc qzcVar, int i, boolean z, boolean z2, boolean z3) {
        long j;
        if (tubVar == null && qzcVar == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        if (tubVar != null) {
            j = -tubVar.id;
        } else {
            j = qzcVar.id;
        }
        tLMethod.peer = n1(j);
        tLMethod.id = i;
        tLMethod.unpin = z;
        tLMethod.silent = !z3;
        tLMethod.pm_oneside = z2;
        getConnectionsManager().sendRequest(tLMethod, new ih7(this, i, tubVar, qzcVar, z));
    }

    public final void S4(java.io.File r10, defpackage.vie r11, boolean r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.S4(java.io.File, vie, boolean, long):void");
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
            tg4.g(e, true);
            nativeByteBuffer = nativeByteBuffer2;
            return getMessagesStorage().B(nativeByteBuffer);
        }
        return getMessagesStorage().B(nativeByteBuffer);
    }

    public final void T0(d8f d8fVar) {
        if (this.k5 != null && System.currentTimeMillis() - this.j5 < 3600000) {
            if (d8fVar != null) {
                d8fVar.a(this.k5);
                return;
            }
            return;
        }
        ArrayList arrayList = this.i5;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.i5 = arrayList;
        }
        if (d8fVar != null) {
            arrayList.add(d8fVar);
        }
        if (this.h5) {
            return;
        }
        this.h5 = true;
        getConnectionsManager().sendRequest(new hkd((byte) 6), new ld7(this, (byte) 23));
    }

    public final slc T2(long j) {
        if (!getUserConfig().p() && getUserConfig().e() != j) {
            slc slcVar = (slc) this.b5.f(j);
            if (slcVar != null) {
                return slcVar;
            }
            qzc b2 = b2(Long.valueOf(j));
            if (b2 == null || b2.contact_require_premium || b2.send_paid_messages_stars != 0) {
                rzc c2 = c2(j);
                if (c2 != null) {
                    return n6f.q(c2);
                }
                s1(j);
                this.c5.add(Long.valueOf(j));
                sd7 sd7Var = this.d5;
                nm.r(sd7Var);
                nm.i3(sd7Var, 60L);
            }
        }
        return null;
    }

    public final boolean T3() {
        if (this.r4.q3.f && !getUserConfig().p()) {
            return true;
        }
        return false;
    }

    public final void T4(qzc qzcVar, String str) {
        if (qzcVar == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.bot = u1(qzcVar);
        tLMethod.peer = n1(qzcVar.id);
        tLMethod.start_param = str;
        tLMethod.random_id = Utilities.b.nextLong();
        getConnectionsManager().sendRequest(tLMethod, new ld7(this, (byte) 2));
    }

    public final void U(long j, long j2) {
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.K(new lk7(messagesStorage, 0, j, j2, (byte) 5));
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(j);
        tLMethod.participant = n1(j2);
        getConnectionsManager().sendRequestTyped(tLMethod, new lr0((byte) 0));
    }

    public final yxb U0(long j) {
        return (yxb) this.W.f(j);
    }

    public final rd U1() {
        rd rdVar = this.p4;
        if (rdVar == null) {
            rd rdVar2 = new rd(this.currentAccount);
            this.p4 = rdVar2;
            return rdVar2;
        }
        return rdVar;
    }

    public final boolean U3() {
        return this.r4.q3.f;
    }

    public final void U4(final TLMethod tLMethod, final ArrayList arrayList, final fbd fbdVar, final fbd fbdVar2, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final SparseArray sparseArray, final ArrayList arrayList5, final HashMap hashMap, final HashSet hashSet, final Runnable runnable) {
        getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z = tLObject instanceof vad;
                final ArrayList arrayList6 = arrayList3;
                final ArrayList arrayList7 = arrayList2;
                final fbd fbdVar3 = fbdVar;
                final fbd fbdVar4 = fbdVar2;
                if (z) {
                    arrayList6.addAll(((vad) tLObject).chats);
                } else if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        arrayList7.add((qzc) vector.objects.get(i));
                    }
                } else if (tLObject instanceof vcd) {
                    vcd vcdVar = (vcd) tLObject;
                    fbdVar3.dialogs.addAll(vcdVar.dialogs);
                    fbdVar3.messages.addAll(vcdVar.messages);
                    fbdVar4.dialogs.addAll(vcdVar.dialogs);
                    fbdVar4.messages.addAll(vcdVar.messages);
                    arrayList7.addAll(vcdVar.users);
                    arrayList6.addAll(vcdVar.chats);
                }
                ArrayList arrayList8 = arrayList;
                arrayList8.remove(tLMethod);
                if (arrayList8.isEmpty()) {
                    final xl7 messagesStorage = gj7.this.getMessagesStorage();
                    is3 is3Var = messagesStorage.a;
                    final ArrayList arrayList9 = arrayList4;
                    final SparseArray sparseArray2 = sparseArray;
                    final ArrayList arrayList10 = arrayList5;
                    final HashMap hashMap2 = hashMap;
                    final HashSet hashSet2 = hashSet;
                    final Runnable runnable2 = runnable;
                    is3Var.b(new Runnable() {
                        @Override
                        public final void run() {
                            xl7.this.d1(fbdVar3, fbdVar4, arrayList7, arrayList6, arrayList9, sparseArray2, arrayList10, hashMap2, hashSet2, runnable2);
                        }
                    });
                }
            }
        });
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

    public final w3f V1() {
        w3f w3fVar = this.l0;
        if (w3fVar != null) {
            return w3fVar;
        }
        synchronized (D5[this.currentAccount]) {
            w3f w3fVar2 = this.l0;
            if (w3fVar2 != null) {
                return w3fVar2;
            }
            w3f w3fVar3 = new w3f(this.currentAccount);
            this.l0 = w3fVar3;
            return w3fVar3;
        }
    }

    public final boolean V2(boolean z) {
        ArrayList<i2d> arrayList;
        int i;
        v4d v4dVar = this.w5;
        if (v4dVar == null) {
            return false;
        }
        if (z) {
            arrayList = v4dVar.external_exceptions;
        } else {
            arrayList = v4dVar.inapp_exceptions;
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

    public final void V3() {
        int i = this.g4;
        if (i < 2) {
            this.g4 = i + 1;
            SharedPreferences sharedPreferences = this.d4;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putInt("transcribeButtonPressed", this.g4).apply();
            }
        }
    }

    public final void V4(long j, long j2) {
        W4(2, 0, j, j2, null);
    }

    public final void W(long r33, int r35, int r36, int r37, boolean r38, defpackage.p5c r39, long r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.W(long, int, int, int, boolean, p5c, long):void");
    }

    public final qi7 W0(long j) {
        xo6 xo6Var = this.I4;
        qi7 qi7Var = (qi7) xo6Var.f(j);
        if (qi7Var == null) {
            qi7 qi7Var2 = new qi7(this, j);
            xo6Var.k(j, qi7Var2);
            return qi7Var2;
        }
        return qi7Var;
    }

    public final boolean W2() {
        v4d v4dVar = this.w5;
        if (v4dVar != null && !v4dVar.open_external_browser) {
            return true;
        }
        return false;
    }

    public final void W3(int r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.W3(int, long):void");
    }

    public final boolean W4(final int r17, int r18, final long r19, final long r21, java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.W4(int, int, long, long, java.lang.String):boolean");
    }

    public final void X(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, int i, boolean z, int i2) {
        Y(arrayList, arrayList2, encryptedChat, j, z, i2, false, 0L, null, i);
    }

    public final int X0(yxb yxbVar) {
        if (yxbVar == null) {
            return 0;
        }
        int i = yxbVar.unread_count;
        tub O0 = O0(Long.valueOf(-yxbVar.id));
        if (O0 != null && (O0.forum || O0.monoforum)) {
            this.m4.i(-yxbVar.id);
            return tte.w[0];
        }
        return i;
    }

    public final boolean X2(String str) {
        boolean i2;
        v4d v4dVar = this.w5;
        if (v4dVar != null && str != null) {
            String L0 = nm.L0(str, false);
            if (L0 == null) {
                L0 = nm.L0("//".concat(str), false);
            }
            if (v4dVar.open_external_browser) {
                i2 = !i2(L0, v4dVar.inapp_exceptions);
            } else {
                i2 = i2(L0, v4dVar.external_exceptions);
            }
            if (!i2) {
                return true;
            }
        }
        return false;
    }

    public final boolean X3(TLRPC.Message message) {
        qfc qfcVar;
        if (message == null || fj3.n(message.peer_id) != getUserConfig().e() || (qfcVar = message.reactions) == null || !qfcVar.reactions_as_tags || qfcVar.results == null) {
            return false;
        }
        long Y1 = xa7.Y1(getUserConfig().e(), message);
        boolean z = false;
        for (int i = 0; i < message.reactions.results.size(); i++) {
            if (N5(Y1, id9.e(message.reactions.results.get(i).reaction), false)) {
                z = true;
            }
        }
        return z;
    }

    public final void X4(int i, long j) {
        ?? tLMethod = new TLMethod();
        tLMethod.boosts = i;
        tLMethod.channel = j1(j);
        getConnectionsManager().sendRequest(tLMethod, new jd7(this, j, (byte) 15));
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
            v4d v4dVar = this.w5;
            if (v4dVar == null || v4dVar.display_close_button) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Y3(LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2) {
        nm.h3(new in6(this, longSparseIntArray, longSparseIntArray2, (byte) 27));
    }

    public final void Y4(int i, long j) {
        SharedPreferences.Editor edit = this.d4.edit();
        edit.putInt("chatPendingRequests" + j, i).apply();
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
        long B;
        hwd hwdVar;
        boolean z8;
        NativeByteBuffer nativeByteBuffer4;
        NativeByteBuffer nativeByteBuffer5;
        long B2;
        hqd hqdVar;
        boolean z9;
        NativeByteBuffer nativeByteBuffer6;
        NativeByteBuffer nativeByteBuffer7;
        long B3;
        mwd mwdVar;
        boolean z10;
        NativeByteBuffer nativeByteBuffer8;
        NativeByteBuffer nativeByteBuffer9;
        boolean z11;
        long B4;
        qwd qwdVar;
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
                if (j6 != 0 && fj3.y(j6)) {
                    tub O0 = O0(Long.valueOf(-j6));
                    if (pe2.T(O0)) {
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
                    getMessagesStorage().T0(j6, arrayList, true, false, 1, 0);
                    j6 = j;
                    i4 = i2;
                    c = 5;
                } else if (z6) {
                    if (i == 5) {
                        q99 f = q99.f(this.currentAccount);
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
                                    p99 p99Var = (p99) arrayList5.get(i7);
                                    c2 = c3;
                                    if (p99Var.h.contains(num2)) {
                                        p99Var.h.remove(num2);
                                        if (p99Var.a() <= 0) {
                                            arrayList5.remove(p99Var);
                                        }
                                        yv7.f(f.a).k(yv7.H1, new Object[0]);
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
                    getMessagesStorage().T0(j6, arrayList, true, false, 5, i4);
                } else {
                    c = 5;
                    if (z7) {
                        j6 = j;
                        i4 = i2;
                        getMessagesStorage().T0(j6, arrayList, true, false, 9, i4);
                    } else {
                        if (j4 == 0) {
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                xa7 xa7Var = (xa7) this.a0.get(((Integer) arrayList.get(i8)).intValue());
                                if (xa7Var != null) {
                                    xa7Var.Z = true;
                                }
                            }
                        } else {
                            y3(arrayList, j);
                        }
                        i4 = i2;
                        getMessagesStorage().T0(j, arrayList, true, z, 0, i4);
                        j6 = j;
                        j3 = j4;
                        getMessagesStorage().X1(j6, j3, arrayList, null);
                        yv7 notificationCenter = getNotificationCenter();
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
                        notificationCenter.k(yv7.v, objArr);
                    }
                }
                j3 = j4;
                yv7 notificationCenter2 = getNotificationCenter();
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
                notificationCenter2.k(yv7.v, objArr2);
            } else {
                i4 = i2;
                b = 3;
                if (tLMethod instanceof hqd) {
                    j3 = ((hqd) tLMethod).channel.channel_id;
                } else {
                    j3 = 0;
                }
                arrayList3 = null;
            }
            if (!z2) {
                if (z4) {
                    if (tLMethod instanceof qwd) {
                        qwdVar = (qwd) tLMethod;
                        B4 = j2;
                        b2 = 1;
                    } else {
                        qwd qwdVar2 = new qwd();
                        qwdVar2.id = arrayList3;
                        qwdVar2.peer = n1(j6);
                        try {
                            nativeByteBuffer9 = new NativeByteBuffer(qwdVar2.getObjectSize() + 12);
                        } catch (Exception e) {
                            e = e;
                            z10 = true;
                            nativeByteBuffer8 = null;
                        }
                        try {
                            nativeByteBuffer9.writeInt32(24);
                            nativeByteBuffer9.writeInt64(j6);
                            qwdVar2.serializeToStream(nativeByteBuffer9);
                            z11 = true;
                        } catch (Exception e2) {
                            e = e2;
                            nativeByteBuffer8 = nativeByteBuffer9;
                            z10 = true;
                            tg4.g(e, z10);
                            nativeByteBuffer9 = nativeByteBuffer8;
                            z11 = z10;
                            B4 = getMessagesStorage().B(nativeByteBuffer9);
                            qwdVar = qwdVar2;
                            b2 = z11;
                            getConnectionsManager().sendRequest(qwdVar, new jd7(this, B4, b2));
                        }
                        B4 = getMessagesStorage().B(nativeByteBuffer9);
                        qwdVar = qwdVar2;
                        b2 = z11;
                    }
                    getConnectionsManager().sendRequest(qwdVar, new jd7(this, B4, b2));
                } else if (z6) {
                    if (tLMethod instanceof mwd) {
                        mwdVar = (mwd) tLMethod;
                        B3 = j2;
                    } else {
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.id = new ArrayList<>();
                        tLMethod2.id = arrayList3;
                        tLMethod2.shortcut_id = i4;
                        try {
                            nativeByteBuffer7 = new NativeByteBuffer(tLMethod2.getObjectSize() + 16);
                            try {
                                nativeByteBuffer7.writeInt32(103);
                                nativeByteBuffer7.writeInt64(j6);
                                nativeByteBuffer7.writeInt32(i4);
                                tLMethod2.serializeToStream(nativeByteBuffer7);
                            } catch (Exception e3) {
                                e = e3;
                                nativeByteBuffer6 = nativeByteBuffer7;
                                z9 = true;
                                tg4.g(e, z9);
                                nativeByteBuffer7 = nativeByteBuffer6;
                                B3 = getMessagesStorage().B(nativeByteBuffer7);
                                mwdVar = tLMethod2;
                                getConnectionsManager().sendRequest(mwdVar, new jd7(this, B3, (byte) 2));
                            }
                        } catch (Exception e4) {
                            e = e4;
                            z9 = true;
                            nativeByteBuffer6 = null;
                        }
                        B3 = getMessagesStorage().B(nativeByteBuffer7);
                        mwdVar = tLMethod2;
                    }
                    getConnectionsManager().sendRequest(mwdVar, new jd7(this, B3, (byte) 2));
                } else if (j3 != 0) {
                    if (tLMethod != null) {
                        hqdVar = (hqd) tLMethod;
                        B2 = j2;
                    } else {
                        hqd hqdVar2 = new hqd();
                        hqdVar2.id = arrayList3;
                        hqdVar2.channel = j1(j3);
                        try {
                            nativeByteBuffer5 = new NativeByteBuffer(hqdVar2.getObjectSize() + 12);
                        } catch (Exception e5) {
                            e = e5;
                            z8 = true;
                            nativeByteBuffer4 = null;
                        }
                        try {
                            nativeByteBuffer5.writeInt32(24);
                            nativeByteBuffer5.writeInt64(j6);
                            hqdVar2.serializeToStream(nativeByteBuffer5);
                        } catch (Exception e6) {
                            e = e6;
                            nativeByteBuffer4 = nativeByteBuffer5;
                            z8 = true;
                            tg4.g(e, z8);
                            nativeByteBuffer5 = nativeByteBuffer4;
                            B2 = getMessagesStorage().B(nativeByteBuffer5);
                            hqdVar = hqdVar2;
                            getConnectionsManager().sendRequest(hqdVar, new be7(this, j3, B2, (byte) 0));
                        }
                        B2 = getMessagesStorage().B(nativeByteBuffer5);
                        hqdVar = hqdVar2;
                    }
                    getConnectionsManager().sendRequest(hqdVar, new be7(this, j3, B2, (byte) 0));
                } else {
                    if (arrayList2 != null && encryptedChat != null && !arrayList2.isEmpty()) {
                        nativeByteBuffer = null;
                        getSecretChatHelper().t(encryptedChat, arrayList2, null);
                    } else {
                        nativeByteBuffer = null;
                    }
                    if (tLMethod instanceof hwd) {
                        hwdVar = (hwd) tLMethod;
                        B = j2;
                    } else {
                        hwd hwdVar2 = new hwd();
                        hwdVar2.id = arrayList3;
                        hwdVar2.revoke = z;
                        try {
                            nativeByteBuffer3 = new NativeByteBuffer(hwdVar2.getObjectSize() + 12);
                            try {
                                nativeByteBuffer3.writeInt32(24);
                                nativeByteBuffer3.writeInt64(j6);
                                hwdVar2.serializeToStream(nativeByteBuffer3);
                            } catch (Exception e7) {
                                e = e7;
                                nativeByteBuffer2 = nativeByteBuffer3;
                                tg4.g(e, true);
                                nativeByteBuffer3 = nativeByteBuffer2;
                                B = getMessagesStorage().B(nativeByteBuffer3);
                                hwdVar = hwdVar2;
                                getConnectionsManager().sendRequest(hwdVar, new jd7(this, B, b));
                            }
                        } catch (Exception e8) {
                            e = e8;
                            nativeByteBuffer2 = nativeByteBuffer;
                        }
                        B = getMessagesStorage().B(nativeByteBuffer3);
                        hwdVar = hwdVar2;
                    }
                    getConnectionsManager().sendRequest(hwdVar, new jd7(this, B, b));
                }
            }
        }
    }

    public final void Z0() {
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.J();
        int i = messagesStorage.r;
        xl7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.J();
        int i2 = messagesStorage2.n;
        xl7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.J();
        a1(i, i2, messagesStorage3.s, false);
    }

    public final void Z3(long j, m6d m6dVar) {
        xo6 xo6Var = new xo6(m6dVar.participants.size());
        for (int i = 0; i < m6dVar.participants.size(); i++) {
            TLRPC.ChannelParticipant channelParticipant = m6dVar.participants.get(i);
            xo6Var.k(xa7.G1(channelParticipant.peer), channelParticipant);
        }
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new ti6(messagesStorage, j, xo6Var, (byte) 11));
        nm.h3(new b81((Object) this, j, (Object) xo6Var, false, (byte) 5));
    }

    public final void Z4(boolean z) {
        f3d f3dVar = this.k5;
        if (f3dVar != null) {
            if (!f3dVar.sensitive_can_change) {
                return;
            }
            f3dVar.sensitive_enabled = z;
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
        ?? tLMethod = new TLMethod();
        tLMethod.sensitive_enabled = z;
        getConnectionsManager().sendRequest(tLMethod, new ag1((byte) 4));
    }

    public final void a(long j, boolean z) {
        yxb yxbVar = (yxb) this.W.f(j);
        if (yxbVar == null) {
            return;
        }
        if (z) {
            this.A0.k(j, yxbVar);
        } else {
            this.z0.k(j, yxbVar);
            this.y.remove(yxbVar);
            o5(null);
        }
        getNotificationCenter().k(yv7.r, Boolean.TRUE);
    }

    public final void a0(long j, long j2, ArrayList arrayList) {
        getMessagesStorage().a.b(new wd7(this, arrayList, j2, j));
    }

    public final void a1(int i, int i2, int i3, boolean z) {
        if (!eta.n(this.currentAccount).a) {
            r4(fna.e, fna.f);
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.J();
            if (messagesStorage.r == 0) {
                h3();
            } else if (!z && this.d2) {
            } else {
                this.d2 = true;
                ?? tLMethod = new TLMethod();
                tLMethod.pts = i;
                tLMethod.date = i2;
                tLMethod.qts = i3;
                if (this.e2) {
                    tLMethod.flags |= 1;
                    if (a.n()) {
                        tLMethod.pts_total_limit = 5000;
                    } else {
                        tLMethod.pts_total_limit = 1000;
                    }
                    this.e2 = false;
                }
                if (tLMethod.date == 0) {
                    tLMethod.date = getConnectionsManager().getCurrentTime();
                }
                if (y21.a) {
                    StringBuilder p = du2.p("start getDifference with date = ", i2, " pts = ", i, " qts = ");
                    p.append(i3);
                    tg4.b(p.toString());
                    tg4.b("getDifference: isUpdating = true");
                }
                getConnectionsManager().setIsUpdating(true);
                getConnectionsManager().sendRequest(tLMethod, new du6(this, i2, i3, (byte) 1));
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

    public final void a3(defpackage.l8d r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.a3(l8d):void");
    }

    public final void a4(final ebd ebdVar, final ArrayList arrayList, final ArrayList arrayList2, final int i, final int i2, final int i3, final int i4, final boolean z, final boolean z2, final boolean z3) {
        Utilities.d.b(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.mf7.run():void");
            }
        });
    }

    public final void a5(long j, int i, ArrayList arrayList, int i2, Boolean bool, ea2 ea2Var, da2 da2Var) {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(-j);
        if (i != 2 && !arrayList.isEmpty()) {
            if (i == 0) {
                tLMethod.available_reactions = new TLObject();
            } else {
                twb twbVar = new twb();
                tLMethod.available_reactions = twbVar;
                twbVar.reactions.addAll(arrayList);
            }
        } else {
            tLMethod.available_reactions = new TLObject();
        }
        if (bool != null) {
            tLMethod.flags |= 2;
            tLMethod.paid_enabled = bool.booleanValue();
        }
        tLMethod.flags |= 1;
        tLMethod.reactions_limit = i2;
        getConnectionsManager().sendRequest(tLMethod, new tt2(this, j, tLMethod, da2Var, ea2Var, (byte) 1));
        vub P0 = P0(j);
        if (P0 != null) {
            if (P0 instanceof wub) {
                P0.flags2 |= 8192;
            } else {
                P0.flags |= 1048576;
            }
            P0.reactions_limit = i2;
            if (bool != null) {
                P0.paid_reactions_available = bool.booleanValue();
            }
            getMessagesStorage().T1(P0, false);
        }
    }

    public final int b(int i, int i2, long j) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Long.valueOf(j));
        return c(arrayList, i, i2, null, 0L);
    }

    public final void b0(long j, long j2, int i, int i2, boolean z, qo1 qo1Var) {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(j);
        tLMethod.flags = 12;
        tLMethod.min_date = i;
        tLMethod.max_date = i2;
        tLMethod.revoke = z;
        getConnectionsManager().sendRequest(tLMethod, new rg7(this, j, i, i2, j2, z, qo1Var));
    }

    public final cqb b1(long j) {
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

    public final qzc b2(Long l) {
        if (l.longValue() == 0) {
            return b6f.h(this.currentAccount).f();
        }
        return (qzc) this.d.get(l);
    }

    public final void b4(final defpackage.pcd r50, final int r51, long r52, final long r54, final int r56, final int r57, final int r58, final boolean r59, final int r60, final int r61, final int r62, final int r63, final int r64, final int r65, final boolean r66, final int r67, long r68, final int r70, final boolean r71, final int r72, final boolean r73, final boolean r74, final defpackage.wne r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.b4(pcd, int, long, long, int, int, int, boolean, int, int, int, int, int, int, boolean, int, long, int, boolean, int, boolean, boolean, wne):void");
    }

    public final void b5(long j, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar) {
        if (tL_chatBannedRights == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(-j);
        tLMethod.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequestTypedAndProcessUpdates(tLMethod, new lc((byte) 0), new hh7(this, j, eVar, (vwd) tLMethod, z));
    }

    public final int c(java.util.ArrayList r23, int r24, int r25, java.util.ArrayList r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.c(java.util.ArrayList, int, int, java.util.ArrayList, long):int");
    }

    public final void c0(int i, int i2, long j, long j2) {
        getMessagesStorage().a.b(new te7(this, j, j2, i, i2, (byte) 0));
    }

    public final TLRPC.EncryptedChat c1(Integer num) {
        return (TLRPC.EncryptedChat) this.c.get(num);
    }

    public final rzc c2(long j) {
        return (rzc) this.g1.f(j);
    }

    public final void c3(int r62, java.util.ArrayList r63, java.util.ArrayList r64, java.util.ArrayList r65, java.util.ArrayList r66, defpackage.xo6 r67, int r68, org.telegram.messenger.support.LongSparseIntArray r69, defpackage.xo6 r70, defpackage.xo6 r71, java.util.ArrayList r72, defpackage.xo6 r73, defpackage.xo6 r74, defpackage.t74 r75, defpackage.xo6 r76, boolean r77, java.util.ArrayList r78, java.util.ArrayList r79, defpackage.xo6 r80, defpackage.xo6 r81, defpackage.xo6 r82, java.util.ArrayList r83) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.c3(int, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, xo6, int, org.telegram.messenger.support.LongSparseIntArray, xo6, xo6, java.util.ArrayList, xo6, xo6, t74, xo6, boolean, java.util.ArrayList, java.util.ArrayList, xo6, xo6, xo6, java.util.ArrayList):void");
    }

    public final void c4(int i, int i2, long j) {
        if (y21.a) {
            vs8.r(j, du2.p("processNewChannelDifferenceParams pts = ", i, " pts_count = ", i2, " channeldId = "));
        }
        LongSparseIntArray longSparseIntArray = this.U0;
        int i3 = longSparseIntArray.get(j);
        if (i3 == 0) {
            i3 = getMessagesStorage().P(j);
            if (i3 == 0) {
                i3 = 1;
            }
            longSparseIntArray.put(j, i3);
        }
        if (i3 + i2 == i) {
            if (y21.a) {
                tg4.b("APPLY CHANNEL PTS");
            }
            longSparseIntArray.put(j, i);
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new wj7(messagesStorage, i, j, (byte) 5));
        } else if (i3 != i) {
            LongSparseLongArray longSparseLongArray = this.T0;
            long j2 = longSparseLongArray.get(j);
            if (!((Boolean) this.V0.g(j, Boolean.FALSE)).booleanValue() && j2 != 0 && Math.abs(System.currentTimeMillis() - j2) > 1500) {
                K0(j);
                return;
            }
            if (y21.a) {
                tg4.b("ADD CHANNEL UPDATE TO QUEUE pts = " + i + " pts_count = " + i2);
            }
            if (j2 == 0) {
                longSparseLongArray.put(j, System.currentTimeMillis());
            }
            ezc ezcVar = new ezc();
            ezcVar.pts = i;
            ezcVar.pts_count = i2;
            ezcVar.chat_id = j;
            xo6 xo6Var = this.S0;
            ArrayList arrayList = (ArrayList) xo6Var.f(j);
            if (arrayList == null) {
                arrayList = ss6.s(xo6Var, j);
            }
            arrayList.add(ezcVar);
        }
    }

    public final void c5(int i, long j) {
        rzc rzcVar;
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(j);
        tLMethod.period = i;
        getConnectionsManager().sendRequest(tLMethod, new ld7(this, (byte) 5));
        yxb yxbVar = (yxb) getMessagesController().W.f(j);
        if (yxbVar != null) {
            yxbVar.ttl_period = i;
        }
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new wj7(messagesStorage, i, j, (byte) 1));
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        vub vubVar = null;
        if (i2 > 0) {
            rzcVar = c2(j);
            if (rzcVar != null) {
                rzcVar.ttl_period = i;
                rzcVar.flags |= 16384;
            }
        } else {
            vub P0 = P0(-j);
            if (P0 != null) {
                P0.ttl_period = i;
                boolean z = P0 instanceof wub;
                int i3 = P0.flags;
                if (z) {
                    P0.flags = i3 | 16777216;
                } else {
                    P0.flags = i3 | 16384;
                }
            }
            vubVar = P0;
            rzcVar = null;
        }
        if (vubVar != null) {
            yv7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(yv7.V, vubVar, 0, bool, bool);
        } else if (rzcVar != null) {
            getNotificationCenter().k(yv7.G0, Long.valueOf(j), rzcVar);
        }
    }

    public final void d(int i, yxb yxbVar) {
        int i2;
        if (H2(yxbVar.id)) {
            return;
        }
        if (yxbVar instanceof kyb) {
            i2 = 0;
        } else {
            i2 = yxbVar.folder_id;
        }
        SparseArray sparseArray = this.w;
        ArrayList arrayList = (ArrayList) sparseArray.get(i2);
        if (arrayList == null) {
            arrayList = new ArrayList();
            sparseArray.put(i2, arrayList);
        }
        if (i == -1) {
            arrayList.add(yxbVar);
        } else if (i == -2) {
            if (!arrayList.isEmpty() && (arrayList.get(0) instanceof kyb)) {
                arrayList.add(1, yxbVar);
            } else {
                arrayList.add(0, yxbVar);
            }
        } else {
            arrayList.add(i, yxbVar);
        }
    }

    public final void d0(final long j, p5c p5cVar, boolean z, final ug1 ug1Var) {
        final boolean z2;
        TLMethod<?> tLMethod;
        tub O0 = O0(Long.valueOf(j));
        if ((p5cVar instanceof z5c) && n6f.D(getMessagesController().b2(Long.valueOf(p5cVar.user_id)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        final boolean T = pe2.T(O0);
        if (T) {
            if (z2) {
                boolean z3 = O0.creator;
                ?? tLMethod2 = new TLMethod();
                tLMethod2.channel = k1(O0);
                tLMethod = tLMethod2;
            } else {
                ?? tLMethod3 = new TLMethod();
                tLMethod3.channel = k1(O0);
                tLMethod3.participant = p5cVar;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = new TLRPC.TL_chatBannedRights();
                tLMethod3.banned_rights = tL_chatBannedRights;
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
                tLMethod = tLMethod3;
            }
        } else {
            ?? tLMethod4 = new TLMethod();
            tLMethod4.chat_id = j;
            tLMethod4.user_id = t1(p5cVar);
            tLMethod4.revoke_history = true;
            tLMethod = tLMethod4;
        }
        if (z2) {
            V(0, -j, z);
        }
        getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                if (tL_error == null) {
                    gj7 gj7Var = gj7.this;
                    gj7Var.f4((ezc) tLObject, false);
                    if (T && !z2) {
                        nm.i3(new fh7(gj7Var, j, (byte) 22), 1000L);
                    }
                    ug1 ug1Var2 = ug1Var;
                    if (ug1Var2 != null) {
                        nm.h3(ug1Var2);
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
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.a.b(new kg7(messagesStorage, i, arrayList, countDownLatch, (byte) 26));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        if (arrayList.size() == 2) {
            TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) arrayList.get(0);
            m4(encryptedChat2, false);
            p4((qzc) arrayList.get(1), true, false);
            return encryptedChat2;
        }
        return encryptedChat;
    }

    public final int d3(final long j, final long j2, final boolean z, boolean z2, final w7f w7fVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.community = j1(j2);
        tLMethod.peer = n1(j);
        tLMethod.deleted = z;
        tLMethod.visible = !z2;
        tLMethod.hidden = z2;
        return getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new w7f() {
            @Override
            public final void a(Object obj, Object obj2) {
                tub O0;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                gj7 gj7Var = gj7.this;
                long j3 = j;
                w7f w7fVar2 = w7fVar;
                if (tL_error != null && TextUtils.equals("CHANNEL_ALREADY_LINKED", tL_error.text) && (O0 = gj7Var.O0(Long.valueOf(-j3))) != null) {
                    gj7Var.d3(j3, O0.linked_community_id, true, false, w7fVar2);
                    return;
                }
                boolean d = emb.d(hqb.boolTrue, tLEnumObject);
                long j4 = j2;
                if (d) {
                    long j5 = 0;
                    int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                    boolean z3 = z;
                    if (i > 0) {
                        qzc b2 = gj7Var.b2(Long.valueOf(j3));
                        if (b2 != null) {
                            if (!z3) {
                                j5 = j4;
                            }
                            b2.linked_community_id = j5;
                            b2.flags2 = esg.b(b2.flags2, 2097152, !z3);
                        }
                    } else {
                        tub O02 = gj7Var.O0(Long.valueOf(-j3));
                        if (O02 != null) {
                            if (!z3) {
                                j5 = j4;
                            }
                            O02.linked_community_id = j5;
                            O02.flags2 = esg.b(O02.flags2, 1048576, !z3);
                        }
                    }
                }
                gj7Var.j3(0, j4, true);
                w7fVar2.a(tLEnumObject, tL_error);
            }
        });
    }

    public final void d4(int i, int i2, int i3) {
        if (y21.a) {
            h50.q(i3, du2.p("processNewDifferenceParams seq = -1 pts = ", i, " date = ", i2, " pts_count = "));
        }
        if (i != -1) {
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.J();
            if (messagesStorage.r + i3 == i) {
                if (y21.a) {
                    tg4.b("APPLY PTS");
                }
                getMessagesStorage().O1(i);
                xl7 messagesStorage2 = getMessagesStorage();
                xl7 messagesStorage3 = getMessagesStorage();
                messagesStorage3.J();
                int i4 = messagesStorage3.w;
                xl7 messagesStorage4 = getMessagesStorage();
                messagesStorage4.J();
                int i5 = messagesStorage4.r;
                xl7 messagesStorage5 = getMessagesStorage();
                messagesStorage5.J();
                int i6 = messagesStorage5.n;
                xl7 messagesStorage6 = getMessagesStorage();
                messagesStorage6.J();
                messagesStorage2.F1(i4, i5, i6, messagesStorage6.s);
                return;
            }
            xl7 messagesStorage7 = getMessagesStorage();
            messagesStorage7.J();
            if (messagesStorage7.r != i) {
                if (!this.d2 && this.e1 != 0 && Math.abs(System.currentTimeMillis() - this.e1) > 1500) {
                    Z0();
                    return;
                }
                if (y21.a) {
                    tg4.b("ADD UPDATE TO QUEUE pts = " + i + " pts_count = " + i3);
                }
                if (this.e1 == 0) {
                    this.e1 = System.currentTimeMillis();
                }
                ezc ezcVar = new ezc();
                ezcVar.pts = i;
                ezcVar.pts_count = i3;
                this.b1.add(ezcVar);
            }
        }
    }

    public final void d5(ni7 ni7Var, boolean z) {
        if (ni7Var != null) {
            Integer valueOf = Integer.valueOf(ni7Var.a);
            HashSet hashSet = this.u4;
            if (z != hashSet.contains(valueOf)) {
                int i = ni7Var.a;
                if (z) {
                    hashSet.add(Integer.valueOf(i));
                } else {
                    hashSet.remove(Integer.valueOf(i));
                }
                R4();
                o5(null);
                getNotificationCenter().k(yv7.Q2, Integer.valueOf(ni7Var.a));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        long j;
        xa7 xa7Var;
        zie zieVar;
        p3c p3cVar;
        yie yieVar;
        p3c p3cVar2;
        TLRPC.TL_theme tL_theme;
        Object obj;
        gj7 gj7Var = this;
        int i3 = yv7.W1;
        HashMap hashMap = gj7Var.N2;
        fqb fqbVar = null;
        if (i == i3) {
            String str = (String) objArr[0];
            p3c p3cVar3 = (p3c) objArr[1];
            String str2 = gj7Var.L2;
            if (str2 != null && str2.equals(str)) {
                ?? tLMethod = new TLMethod();
                tLMethod.file = p3cVar3;
                tLMethod.flags |= 1;
                gj7Var.getConnectionsManager().sendRequest(tLMethod, new ld7(gj7Var, (byte) 3));
            } else {
                String str3 = gj7Var.O2;
                if (str3 != null && str3.equals(str)) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.file = p3cVar3;
                    tLMethod2.mime_type = "image/jpeg";
                    vie vieVar = gj7Var.P2;
                    String str4 = gj7Var.O2;
                    ?? tLObject = new TLObject();
                    tLObject.blur = vieVar.i;
                    tLObject.motion = vieVar.j;
                    tLMethod2.settings = tLObject;
                    vie vieVar2 = gj7Var.P2;
                    vieVar2.r = 1.0f;
                    vieVar2.s = new ArrayList();
                    gj7Var.P2.s.add(Integer.valueOf(gj7Var.getConnectionsManager().sendRequest(tLMethod2, new rv0((Object) gj7Var, (Object) vieVar, (Object) tLObject, str4, (byte) 10))));
                } else {
                    Object obj2 = hashMap.get(str);
                    if (obj2 instanceof zie) {
                        zieVar = (zie) obj2;
                        if (str.equals(zieVar.L)) {
                            zieVar.N = p3cVar3;
                            zieVar.L = null;
                        } else if (str.equals(zieVar.M)) {
                            zieVar.O = p3cVar3;
                            zieVar.M = null;
                        }
                        p3cVar = zieVar.N;
                        p3cVar2 = zieVar.O;
                        yieVar = null;
                    } else if (obj2 instanceof yie) {
                        yie yieVar2 = (yie) obj2;
                        if (str.equals(yieVar2.u)) {
                            yieVar2.w = p3cVar3;
                            yieVar2.u = null;
                        } else if (str.equals(yieVar2.v)) {
                            yieVar2.x = p3cVar3;
                            yieVar2.v = null;
                        }
                        zie zieVar2 = yieVar2.b;
                        p3c p3cVar4 = yieVar2.w;
                        p3cVar2 = yieVar2.x;
                        yieVar = yieVar2;
                        zieVar = zieVar2;
                        p3cVar = p3cVar4;
                    } else {
                        zieVar = null;
                        p3cVar = null;
                        yieVar = null;
                        p3cVar2 = null;
                    }
                    hashMap.remove(str);
                    if (p3cVar2 != null && p3cVar != null) {
                        new File(str);
                        ?? tLMethod3 = new TLMethod();
                        tLMethod3.mime_type = "application/x-tgtheme-android";
                        tLMethod3.file_name = "theme.attheme";
                        tLMethod3.file = p3cVar2;
                        p3cVar2.name = "theme.attheme";
                        tLMethod3.thumb = p3cVar;
                        p3cVar.name = "theme-preview.jpg";
                        if (yieVar != null) {
                            yieVar.x = null;
                            yieVar.w = null;
                            tL_theme = yieVar.r;
                            ?? tLObject2 = new TLObject();
                            tLObject2.message_colors = new ArrayList<>();
                            String str5 = zieVar.a;
                            int i4 = aje.a;
                            if ("Blue".equals(str5)) {
                                fqbVar = fqb.baseThemeClassic;
                            } else if ("Day".equals(str5)) {
                                fqbVar = fqb.baseThemeDay;
                            } else if ("Dark Blue".equals(str5)) {
                                fqbVar = fqb.baseThemeTinted;
                            } else if ("Arctic Blue".equals(str5)) {
                                fqbVar = fqb.baseThemeArctic;
                            } else if ("Night".equals(str5)) {
                                fqbVar = fqb.baseThemeNight;
                            }
                            tLObject2.base_theme = fqbVar;
                            tLObject2.accent_color = yieVar.c;
                            int i5 = yieVar.d;
                            if (i5 != 0) {
                                tLObject2.flags |= 8;
                                tLObject2.outbox_accent_color = i5;
                            }
                            int i6 = yieVar.e;
                            if (i6 != 0) {
                                tLObject2.message_colors.add(Integer.valueOf(i6));
                                tLObject2.flags |= 1;
                                int i7 = yieVar.f;
                                if (i7 != 0) {
                                    tLObject2.message_colors.add(Integer.valueOf(i7));
                                    int i8 = yieVar.g;
                                    if (i8 != 0) {
                                        tLObject2.message_colors.add(Integer.valueOf(i8));
                                        int i9 = yieVar.h;
                                        if (i9 != 0) {
                                            tLObject2.message_colors.add(Integer.valueOf(i9));
                                        }
                                    }
                                }
                                tLObject2.message_colors_animated = yieVar.i;
                            }
                            tLObject2.flags |= 2;
                            tLObject2.wallpaper_settings = new TLObject();
                            if (!TextUtils.isEmpty(yieVar.o)) {
                                ?? tLObject3 = new TLObject();
                                tLObject3.slug = yieVar.o;
                                tLObject2.wallpaper = tLObject3;
                                t1d t1dVar = tLObject2.wallpaper_settings;
                                t1dVar.intensity = (int) (yieVar.p * 100.0f);
                                t1dVar.flags |= 8;
                            } else {
                                ?? tLObject4 = new TLObject();
                                tLObject4.id = 0L;
                                tLObject2.wallpaper = tLObject4;
                            }
                            t1d t1dVar2 = tLObject2.wallpaper_settings;
                            t1dVar2.motion = yieVar.q;
                            j = 0;
                            long j2 = yieVar.j;
                            if (j2 != 0) {
                                t1dVar2.background_color = (int) j2;
                                t1dVar2.flags |= 1;
                            }
                            long j3 = yieVar.k;
                            if (j3 != 0) {
                                t1dVar2.second_background_color = (int) j3;
                                t1dVar2.flags |= 16;
                                t1dVar2.rotation = nm.u1(yieVar.n, true);
                            }
                            long j4 = yieVar.l;
                            if (j4 != 0) {
                                t1d t1dVar3 = tLObject2.wallpaper_settings;
                                t1dVar3.third_background_color = (int) j4;
                                t1dVar3.flags |= 32;
                            }
                            long j5 = yieVar.m;
                            if (j5 != 0) {
                                t1d t1dVar4 = tLObject2.wallpaper_settings;
                                t1dVar4.fourth_background_color = (int) j5;
                                t1dVar4.flags |= 64;
                            }
                            obj = tLObject2;
                        } else {
                            j = 0;
                            zieVar.O = null;
                            zieVar.N = null;
                            tL_theme = zieVar.J;
                            obj = null;
                        }
                        zie zieVar3 = zieVar;
                        gj7Var = this;
                        getConnectionsManager().sendRequest(tLMethod3, new hp0(gj7Var, (Object) tL_theme, (Object) zieVar3, obj, (Object) yieVar, (byte) 9));
                    }
                }
                gj7Var = this;
            }
            j = 0;
        } else {
            j = 0;
            if (i == yv7.X1) {
                String str6 = (String) objArr[0];
                String str7 = gj7Var.L2;
                if (str7 != null && str7.equals(str6)) {
                    gj7Var.L2 = null;
                } else {
                    String str8 = gj7Var.O2;
                    if (str8 != null && str8.equals(str6)) {
                        gj7Var.O2 = null;
                        gj7Var.P2 = null;
                    } else {
                        Object remove = hashMap.remove(str6);
                        boolean z = remove instanceof zie;
                        int i10 = yv7.O2;
                        if (z) {
                            zie zieVar4 = (zie) remove;
                            zieVar4.O = null;
                            zieVar4.N = null;
                            gj7Var.getNotificationCenter().k(i10, zieVar4, 0);
                        } else if (remove instanceof yie) {
                            yie yieVar3 = (yie) remove;
                            yieVar3.u = null;
                            gj7Var.getNotificationCenter().k(i10, yieVar3.b, yieVar3);
                        }
                    }
                }
            }
        }
        if (i == yv7.Y1) {
            String str9 = (String) objArr[0];
            String str10 = gj7Var.O2;
            if (str10 != null && str10.equals(str9)) {
                gj7Var.P2.r = ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue());
                return;
            }
            return;
        }
        int i11 = yv7.J;
        SparseArray sparseArray = gj7Var.a0;
        if (i == i11) {
            if (!((Boolean) objArr[6]).booleanValue()) {
                Integer num = (Integer) objArr[0];
                Integer num2 = (Integer) objArr[1];
                Long l = (Long) objArr[3];
                ArrayList arrayList = (ArrayList) gj7Var.X.f(l.longValue());
                for (int i12 = 0; arrayList != null && i12 < arrayList.size(); i12++) {
                    xa7 xa7Var2 = (xa7) arrayList.get(i12);
                    if (xa7Var2 != null && (xa7Var2.j1() == num.intValue() || xa7Var2.k.local_id == num.intValue())) {
                        xa7Var2.k.id = num2.intValue();
                        xa7Var2.k.send_state = 0;
                    }
                    xa7 xa7Var3 = (xa7) sparseArray.get(num.intValue());
                    if (xa7Var3 != null) {
                        sparseArray.remove(num.intValue());
                        sparseArray.put(num2.intValue(), xa7Var3);
                    }
                }
                yxb yxbVar = (yxb) gj7Var.W.f(l.longValue());
                if (yxbVar != null && yxbVar.top_message == num.intValue()) {
                    yxbVar.top_message = num2.intValue();
                    gj7Var.getNotificationCenter().k(yv7.r, new Object[0]);
                }
                if (fj3.y(l.longValue())) {
                    vub vubVar = (vub) gj7Var.h1.f(-l.longValue());
                    tub O0 = gj7Var.O0(Long.valueOf(-l.longValue()));
                    if (O0 != null && !pe2.N(O0) && !xa7.s3(num2.intValue()) && vubVar != null && vubVar.slowmode_seconds != 0) {
                        vubVar.slowmode_next_send_date = gj7Var.getConnectionsManager().getCurrentTime() + vubVar.slowmode_seconds;
                        vubVar.flags |= 262144;
                        gj7Var.getMessagesStorage().T1(vubVar, false);
                    }
                }
            }
        } else if (i == yv7.n0) {
            TLRPC.Message message = (TLRPC.Message) objArr[0];
            if (message.peer_id.channel_id == j && (xa7Var = (xa7) sparseArray.get(message.id)) != null) {
                xa7Var.k.media = xa7.s1(message);
                if (xa7.s1(message).ttl_seconds != 0) {
                    if ((xa7.s1(message).photo instanceof TLRPC.TL_photoEmpty) || (xa7.s1(message).document instanceof TLRPC.TL_documentEmpty)) {
                        xa7Var.a6();
                        gj7Var.getNotificationCenter().k(yv7.h0, new Object[0]);
                    }
                }
            }
        } else if (i == yv7.o5) {
            gj7Var.e3(false);
            gj7Var.getContactsController().J(true);
            if ((gj7Var.W3 && !gj7Var.getUserConfig().p()) || gj7Var.getUserConfig().p()) {
                gj7Var.getNotificationCenter().k(yv7.s3, new Object[0]);
            }
        }
    }

    public final void e(xa7 xa7Var, gsc gscVar) {
        xa7 xa7Var2 = xa7Var;
        if (xa7Var2 != null && xa7Var2.k != null) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(xa7Var2);
            vfa sendMessagesHelper = getSendMessagesHelper();
            long E0 = xa7.E0(xa7Var2.k);
            boolean z = !xa7.y3(xa7Var2.k);
            TLRPC.Message message = xa7Var2.k;
            if (message.suggested_post == null) {
                xa7Var2 = null;
            }
            sendMessagesHelper.p0(arrayList, E0, z, false, true, 0, 0, xa7Var2, -1, 0L, fj3.n(message.saved_peer_id), hd7.b(gscVar));
        }
    }

    public final void e0(long j, qzc qzcVar) {
        f0(j, qzcVar, null, false, false);
    }

    public final String e1(long j) {
        if (j > 0) {
            qzc b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                return hx2.m(0, b2.first_name, b2.last_name);
            }
            return null;
        }
        tub O0 = O0(Long.valueOf(-j));
        if (O0 != null) {
            return O0.title;
        }
        return null;
    }

    public final m6f e2() {
        m6f m6fVar = this.Q2;
        if (m6fVar == null) {
            m6f m6fVar2 = new m6f(this.currentAccount);
            this.Q2 = m6fVar2;
            return m6fVar2;
        }
        return m6fVar;
    }

    public final void e3(boolean z) {
        nm.r(this.F4);
        ei7 ei7Var = this.R2;
        if (z) {
            ei7Var.d(this.currentAccount, 0);
        }
        ei7Var.c(this.currentAccount, 0, new bh7(this, (byte) 1));
    }

    public final boolean e4(java.util.ArrayList r98, final java.util.ArrayList r99, final java.util.ArrayList r100, boolean r101, final int r102) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.e4(java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, boolean, int):boolean");
    }

    public final void e5(long j, long j2) {
        this.d4.edit().putLong(ss6.n(j, "forumlasttopic"), j2).apply();
    }

    public final void f(tub tubVar) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            nm.h3(new he7(this, tubVar, (byte) 0));
        } else {
            g(tubVar);
        }
    }

    public final void f0(long j, qzc qzcVar, tub tubVar, boolean z, boolean z2) {
        p5c q1;
        TLMethod<?> tLMethod;
        TLMethod<?> tLMethod2;
        if (qzcVar == null) {
            if (tubVar == null) {
                return;
            }
            q1 = o1(tubVar);
        } else {
            q1 = q1(qzcVar);
        }
        tub O0 = O0(Long.valueOf(j));
        boolean T = pe2.T(O0);
        if (T) {
            if (n6f.D(qzcVar)) {
                if (O0.creator && z) {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.channel = k1(O0);
                    tLMethod = tLMethod3;
                } else {
                    ?? tLMethod4 = new TLMethod();
                    tLMethod4.channel = k1(O0);
                    tLMethod = tLMethod4;
                }
            } else {
                if (pe2.Y(O0)) {
                    ?? tLMethod5 = new TLMethod();
                    tLMethod5.participant = q1;
                    tLMethod5.community = k1(O0);
                    tLMethod2 = tLMethod5;
                } else {
                    ?? tLMethod6 = new TLMethod();
                    tLMethod6.channel = k1(O0);
                    tLMethod6.participant = q1;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights = new TLRPC.TL_chatBannedRights();
                    tLMethod6.banned_rights = tL_chatBannedRights;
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
                    tLMethod2 = tLMethod6;
                }
                tLMethod = tLMethod2;
            }
        } else if (z) {
            ?? tLMethod7 = new TLMethod();
            tLMethod7.chat_id = j;
            getConnectionsManager().sendRequest(tLMethod7, new ag1((byte) 2));
            return;
        } else {
            ?? tLMethod8 = new TLMethod();
            tLMethod8.chat_id = j;
            tLMethod8.user_id = u1(qzcVar);
            tLMethod8.revoke_history = true;
            tLMethod = tLMethod8;
        }
        if (n6f.D(qzcVar)) {
            V(0, -j, z2);
        }
        getConnectionsManager().sendRequest(tLMethod, new ke7(this, T, qzcVar, j), 64);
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
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new wk7(messagesStorage, j, (byte) 6));
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.channel = j1(j);
        tLMethod.limit = 100;
        tLMethod.filter = new oub((byte) 0);
        getConnectionsManager().sendRequest(tLMethod, new jd7(this, j, (byte) 0));
    }

    public final void f4(defpackage.ezc r37, boolean r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.f4(ezc, boolean):void");
    }

    public final void f5(long j, boolean z, boolean z2) {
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
                        ((xa7) sparseArray.valueAt(i)).v0 = false;
                    }
                }
            }
        }
        Utilities.d.b(new nn1(this, z, z2, j, (byte) 3));
    }

    public final void g(tub tubVar) {
        Long valueOf = Long.valueOf(tubVar.id);
        HashMap hashMap = this.h;
        tub tubVar2 = (tub) hashMap.get(valueOf);
        boolean z = tubVar.call_active;
        int i = yv7.B2;
        if (z && tubVar.call_not_empty && tubVar.migrated_to == null && !pe2.r0(tubVar)) {
            if (tubVar2 == null) {
                hashMap.put(Long.valueOf(tubVar.id), tubVar);
                getNotificationCenter().k(i, new Object[0]);
            }
        } else if (tubVar2 == null) {
        } else {
            hashMap.remove(Long.valueOf(tubVar.id));
            getNotificationCenter().k(i, new Object[0]);
        }
    }

    public final void g0(long j, int i, long j2) {
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.K(new lk7(messagesStorage, i, j, j2, (byte) 5));
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(j);
        tLMethod.participant = n1(j2);
        tLMethod.msg_id = i;
        getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new le7(this, (byte) 6));
    }

    public final TLObject g2(String str) {
        if (str != null && str.length() != 0) {
            return (TLObject) this.e.get(str.toLowerCase());
        }
        return null;
    }

    public final void g3(Long l, v24 v24Var, int i) {
        HashSet hashSet = this.s1;
        if (v24Var == null && (hashSet.contains(l) || this.t1.contains(l))) {
            return;
        }
        hashSet.add(l);
        ?? tLMethod = new TLMethod();
        l.getClass();
        tLMethod.channel = k1(O0(l));
        tLMethod.filter = new oub((byte) 3);
        tLMethod.offset = 0;
        tLMethod.limit = i;
        getConnectionsManager().sendRequest(tLMethod, new me5(this, l, v24Var, (byte) 19));
    }

    public final void g4(int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.g4(int, int):void");
    }

    public final void g5(long j, boolean z, boolean z2) {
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

    public final void h() {
        TLRPC.TL_userForeign_old2 tL_userForeign_old2 = new TLRPC.TL_userForeign_old2();
        tL_userForeign_old2.phone = "333";
        tL_userForeign_old2.id = 333000L;
        tL_userForeign_old2.first_name = "Telegram";
        tL_userForeign_old2.last_name = "";
        tL_userForeign_old2.status = null;
        tL_userForeign_old2.photo = new TLRPC.TL_userProfilePhotoEmpty();
        p4(tL_userForeign_old2, true, false);
        TLRPC.TL_userForeign_old2 tL_userForeign_old22 = new TLRPC.TL_userForeign_old2();
        tL_userForeign_old22.phone = "42777";
        tL_userForeign_old22.id = 777000L;
        tL_userForeign_old22.verified = true;
        tL_userForeign_old22.first_name = "Telegram";
        tL_userForeign_old22.last_name = "Notifications";
        tL_userForeign_old22.status = null;
        tL_userForeign_old22.photo = new TLRPC.TL_userProfilePhotoEmpty();
        p4(tL_userForeign_old22, true, false);
    }

    public final void h0(long j, int i, p5c p5cVar) {
        long m = fj3.m(p5cVar);
        int[] iArr = {i};
        be2 be2Var = new be2(this, m, j, p5cVar, i, iArr);
        if (iArr[0] <= 0 && m == 0) {
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ti6(messagesStorage, j, new zu1(iArr, be2Var, (byte) 1), (byte) 19));
            return;
        }
        be2Var.run();
    }

    public final void h3() {
        if (eta.n(this.currentAccount).a || this.f2) {
            return;
        }
        this.f2 = true;
        getConnectionsManager().sendRequest(new wxd((byte) 10), new ld7(this, (byte) 22));
    }

    public final void h4(tub tubVar, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (tubVar != null) {
            Long valueOf = Long.valueOf(tubVar.id);
            ConcurrentHashMap concurrentHashMap = this.b;
            tub tubVar2 = (tub) concurrentHashMap.get(valueOf);
            if (tubVar2 != tubVar) {
                ConcurrentHashMap concurrentHashMap2 = this.e;
                if (tubVar2 != null && !TextUtils.isEmpty(tubVar2.username)) {
                    concurrentHashMap2.remove(tubVar2.username.toLowerCase());
                }
                if (tubVar2 != null && tubVar2.usernames != null) {
                    for (int i9 = 0; i9 < tubVar2.usernames.size(); i9++) {
                        g1d g1dVar = tubVar2.usernames.get(i9);
                        if (g1dVar != null && !TextUtils.isEmpty(g1dVar.username)) {
                            concurrentHashMap2.remove(g1dVar.username.toLowerCase());
                        }
                    }
                }
                if (!TextUtils.isEmpty(tubVar.username)) {
                    concurrentHashMap2.put(tubVar.username.toLowerCase(), tubVar);
                }
                if (tubVar.usernames != null) {
                    for (int i10 = 0; i10 < tubVar.usernames.size(); i10++) {
                        g1d g1dVar2 = tubVar.usernames.get(i10);
                        if (g1dVar2 != null && !TextUtils.isEmpty(g1dVar2.username) && g1dVar2.active) {
                            concurrentHashMap2.put(g1dVar2.username.toLowerCase(), tubVar);
                        }
                    }
                }
                E5(-tubVar.id, tubVar.emoji_status);
                if (tubVar2 != null && tubVar2.access_hash == 0) {
                    long j = tubVar.fromMessageDialogId;
                    if (j != 0 && (i8 = tubVar.fromMessageId) != 0) {
                        tubVar2.fromMessageDialogId = j;
                        tubVar2.fromMessageId = i8;
                    }
                }
                if (tubVar.min) {
                    if (tubVar2 != null) {
                        if (!z) {
                            LruCache lruCache = e2().b;
                            String str = tubVar2.username;
                            if (str != null && !TextUtils.equals(str, tubVar.username)) {
                                lruCache.remove(tubVar2.username);
                                String str2 = tubVar.username;
                                if (str2 != null) {
                                    lruCache.put(str2, new l6f(-tubVar.id));
                                }
                            }
                            tubVar2.title = tubVar.title;
                            tubVar2.photo = tubVar.photo;
                            tubVar2.broadcast = tubVar.broadcast;
                            tubVar2.verified = tubVar.verified;
                            tubVar2.megagroup = tubVar.megagroup;
                            tubVar2.call_not_empty = tubVar.call_not_empty;
                            tubVar2.call_active = tubVar.call_active;
                            tubVar2.monoforum = tubVar.monoforum;
                            tubVar2.broadcast_messages_allowed = tubVar.broadcast_messages_allowed;
                            if ((tubVar.flags2 & 262144) != 0) {
                                tubVar2.linked_monoforum_id = tubVar.linked_monoforum_id;
                                tubVar2.flags2 |= 262144;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = tubVar.default_banned_rights;
                            if (tL_chatBannedRights != null) {
                                tubVar2.default_banned_rights = tL_chatBannedRights;
                                tubVar2.flags |= 262144;
                            }
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = tubVar.admin_rights;
                            if (tL_chatAdminRights != null) {
                                tubVar2.admin_rights = tL_chatAdminRights;
                                tubVar2.flags |= 16384;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = tubVar.banned_rights;
                            if (tL_chatBannedRights2 != null) {
                                tubVar2.banned_rights = tL_chatBannedRights2;
                                tubVar2.flags |= 32768;
                            }
                            String str3 = tubVar.username;
                            if (str3 != null) {
                                tubVar2.username = str3;
                                tubVar2.flags |= 64;
                            } else {
                                tubVar2.flags &= -65;
                                tubVar2.username = null;
                            }
                            int i11 = tubVar.participants_count;
                            if (i11 != 0) {
                                tubVar2.participants_count = i11;
                            }
                            f(tubVar2);
                            boolean z2 = tubVar2.forum;
                            boolean z3 = tubVar.forum;
                            if (z2 != z3) {
                                tubVar2.forum = z3;
                                int i12 = tubVar2.flags;
                                if (z3) {
                                    tubVar2.flags = i12 | 1073741824;
                                } else {
                                    tubVar2.flags = i12 & (-1073741825);
                                }
                                getNotificationCenter().k(yv7.A5, Long.valueOf(tubVar.id), Boolean.valueOf(tubVar.forum), Boolean.valueOf(tubVar.forum_tabs), Boolean.valueOf(tubVar.forum_sidebar));
                            }
                        }
                    } else {
                        concurrentHashMap.put(Long.valueOf(tubVar.id), tubVar);
                        f(tubVar);
                    }
                } else {
                    if (!z) {
                        if (tubVar2 != null) {
                            if (tubVar.version != tubVar2.version) {
                                this.u1.delete(tubVar.id);
                            }
                            int i13 = tubVar2.participants_count;
                            if (i13 != 0 && tubVar.participants_count == 0) {
                                tubVar.participants_count = i13;
                                tubVar.flags |= 131072;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = tubVar2.banned_rights;
                            if (tL_chatBannedRights3 != null) {
                                i2 = tL_chatBannedRights3.flags;
                            } else {
                                i2 = 0;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights4 = tubVar.banned_rights;
                            if (tL_chatBannedRights4 != null) {
                                i3 = tL_chatBannedRights4.flags;
                            } else {
                                i3 = 0;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights5 = tubVar2.default_banned_rights;
                            if (tL_chatBannedRights5 != null) {
                                i4 = tL_chatBannedRights5.flags;
                            } else {
                                i4 = 0;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights6 = tubVar.default_banned_rights;
                            if (tL_chatBannedRights6 != null) {
                                i5 = tL_chatBannedRights6.flags;
                            } else {
                                i5 = 0;
                            }
                            tubVar2.default_banned_rights = tL_chatBannedRights6;
                            int i14 = tubVar2.flags;
                            if (tL_chatBannedRights6 == null) {
                                i6 = i14 & (-262145);
                                tubVar2.flags = i6;
                            } else {
                                i6 = i14 | 262144;
                                tubVar2.flags = i6;
                            }
                            tubVar2.banned_rights = tL_chatBannedRights4;
                            if (tL_chatBannedRights4 == null) {
                                i7 = i6 & (-32769);
                                tubVar2.flags = i7;
                            } else {
                                i7 = i6 | 32768;
                                tubVar2.flags = i7;
                            }
                            TLRPC.TL_chatAdminRights tL_chatAdminRights2 = tubVar.admin_rights;
                            tubVar2.admin_rights = tL_chatAdminRights2;
                            if (tL_chatAdminRights2 == null) {
                                tubVar2.flags = i7 & (-16385);
                            } else {
                                tubVar2.flags = i7 | 16384;
                            }
                            if (tubVar.stories_hidden_min) {
                                tubVar.stories_hidden = tubVar2.stories_hidden;
                            }
                            if (i2 != i3 || i4 != i5) {
                                nm.h3(new he7(this, tubVar, (byte) 3));
                            }
                        }
                        concurrentHashMap.put(Long.valueOf(tubVar.id), tubVar);
                    } else if (tubVar2 == null) {
                        concurrentHashMap.put(Long.valueOf(tubVar.id), tubVar);
                    } else if (tubVar2.min) {
                        tubVar.title = tubVar2.title;
                        tubVar.photo = tubVar2.photo;
                        tubVar.broadcast = tubVar2.broadcast;
                        tubVar.verified = tubVar2.verified;
                        tubVar.megagroup = tubVar2.megagroup;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights7 = tubVar2.default_banned_rights;
                        if (tL_chatBannedRights7 != null) {
                            tubVar.default_banned_rights = tL_chatBannedRights7;
                            tubVar.flags |= 262144;
                        }
                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = tubVar2.admin_rights;
                        if (tL_chatAdminRights3 != null) {
                            tubVar.admin_rights = tL_chatAdminRights3;
                            tubVar.flags |= 16384;
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights8 = tubVar2.banned_rights;
                        if (tL_chatBannedRights8 != null) {
                            tubVar.banned_rights = tL_chatBannedRights8;
                            tubVar.flags |= 32768;
                        }
                        String str4 = tubVar2.username;
                        if (str4 != null) {
                            tubVar.username = str4;
                            i = tubVar.flags | 64;
                            tubVar.flags = i;
                        } else {
                            i = tubVar.flags & (-65);
                            tubVar.flags = i;
                            tubVar.username = null;
                        }
                        int i15 = tubVar2.participants_count;
                        if (i15 != 0 && tubVar.participants_count == 0) {
                            tubVar.participants_count = i15;
                            tubVar.flags = i | 131072;
                        }
                        concurrentHashMap.put(Long.valueOf(tubVar.id), tubVar);
                    }
                    f(tubVar);
                }
                if (tubVar2 != null && tubVar2.forum != tubVar.forum) {
                    nm.h3(new he7(this, tubVar, (byte) 4));
                }
                if (tubVar2 != null && tubVar2.collapsed_in_dialogs != tubVar.collapsed_in_dialogs) {
                    nm.h3(new he7(this, tubVar, (byte) 5));
                }
                if (tubVar instanceof jxb) {
                    long j2 = tubVar.id;
                    if (P0(j2) == null) {
                        getMessagesStorage().I0(j2, false, null, false, false, 0);
                        j3(0, j2, false);
                    }
                }
            }
        }
    }

    public final void h5(long j, qzc qzcVar, tub tubVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar, z11 z11Var) {
        if ((qzcVar == null && tubVar == null) || tL_chatBannedRights == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.channel = j1(j);
        if (qzcVar != null) {
            tLMethod.participant = q1(qzcVar);
        } else {
            tLMethod.participant = o1(tubVar);
        }
        tLMethod.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequest(tLMethod, new le5(this, j, z11Var, eVar, (kqd) tLMethod, z));
    }

    public final void i(ArrayList arrayList, long j) {
        int i;
        xo6 xo6Var = this.G0;
        SparseArray sparseArray = (SparseArray) xo6Var.f(j);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            xo6Var.k(j, sparseArray);
            this.H0++;
        }
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((xa7) sparseArray.valueAt(i2)).v0 = false;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        int size2 = arrayList.size();
        int i3 = Integer.MAX_VALUE;
        boolean z = false;
        for (int i4 = 0; i4 < size2; i4++) {
            xa7 xa7Var = (xa7) arrayList.get(i4);
            if (xa7Var.D == 17) {
                TLRPC.MessageMedia messageMedia = xa7Var.k.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                    ojc ojcVar = ((TLRPC.TL_messageMediaPoll) messageMedia).poll;
                    if (!ojcVar.closed && (i = ojcVar.close_date) != 0) {
                        if (i <= currentTime) {
                            z = true;
                        } else {
                            i3 = Math.min(i3, i - currentTime);
                        }
                    }
                    int j1 = xa7Var.j1();
                    xa7 xa7Var2 = (xa7) sparseArray.get(j1);
                    if (xa7Var2 != null) {
                        xa7Var2.v0 = true;
                    } else {
                        sparseArray.put(j1, xa7Var);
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

    public final void i0(tub tubVar, qzc qzcVar, tub tubVar2) {
        long j;
        if (qzcVar != null) {
            j = qzcVar.id;
        } else if (tubVar2 != null) {
            j = tubVar2.id;
        } else {
            j = 0;
        }
        U(-tubVar.id, j);
    }

    public final ne2 i1(long j, boolean z, r86 r86Var) {
        h4c h4cVar;
        vub P0 = P0(j);
        if (P0 != null && (h4cVar = P0.call) != null) {
            ne2 ne2Var = (ne2) this.i1.f(h4cVar.id);
            if (ne2Var == null && z) {
                Long valueOf = Long.valueOf(j);
                HashSet hashSet = this.r1;
                if (!hashSet.contains(valueOf)) {
                    hashSet.add(Long.valueOf(j));
                    if (P0.call != null) {
                        ?? tLMethod = new TLMethod();
                        tLMethod.call = P0.call;
                        tLMethod.limit = 20;
                        getConnectionsManager().sendRequest(tLMethod, new xe7(this, j, r86Var, (byte) 11));
                    }
                }
            }
            if (ne2Var == null || !(ne2Var.b instanceof k1c)) {
                return ne2Var;
            }
            return null;
        }
        return null;
    }

    public final void i3(int i, int i2, int i3, boolean z, ee7 ee7Var) {
        long j;
        p5c p5cVar;
        int i4;
        xo6 xo6Var;
        int m;
        SparseBooleanArray sparseBooleanArray = this.Y1;
        if (!sparseBooleanArray.get(i) && !this.j2) {
            boolean z2 = true;
            sparseBooleanArray.put(i, true);
            int i5 = yv7.r;
            getNotificationCenter().k(i5, new Object[0]);
            if (y21.a) {
                StringBuilder p = du2.p("folderId = ", i, " load cacheOffset = ", i2, " count = ");
                p.append(i3);
                p.append(" cache = ");
                p.append(z);
                tg4.b(p.toString());
            }
            long[] jArr = null;
            if (z) {
                xl7 messagesStorage = getMessagesStorage();
                if (i2 == 0) {
                    i4 = 0;
                } else {
                    i4 = this.X1.get(i, 0);
                }
                z2 = (i == 0 && i2 == 0) ? false : false;
                if (z2 && (m = (xo6Var = messagesStorage.getMediaDataController().x1).m()) > 0) {
                    jArr = new long[m];
                    for (int i6 = 0; i6 < m; i6++) {
                        if (((xo6) xo6Var.n(i6)).f(0L) != null) {
                            jArr[i6] = xo6Var.j(i6);
                        }
                    }
                }
                messagesStorage.a.b(new sj7(messagesStorage, i, i4, i3, jArr, z2));
                return;
            }
            ?? tLMethod = new TLMethod();
            tLMethod.limit = i3;
            tLMethod.exclude_pinned = true;
            if (i != 0) {
                tLMethod.flags |= 2;
                tLMethod.folder_id = i;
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
                tLMethod.offset_id = i7;
                tLMethod.offset_date = (int) g[1];
                if (i7 == 0) {
                    tLMethod.offset_peer = new TLObject();
                } else {
                    if (g[4] != 0) {
                        ?? tLObject = new TLObject();
                        tLMethod.offset_peer = tLObject;
                        tLObject.channel_id = g[4];
                        p5cVar = tLObject;
                    } else if (g[2] != 0) {
                        ?? tLObject2 = new TLObject();
                        tLMethod.offset_peer = tLObject2;
                        tLObject2.user_id = g[2];
                        p5cVar = tLObject2;
                    } else {
                        ?? tLObject3 = new TLObject();
                        tLMethod.offset_peer = tLObject3;
                        tLObject3.chat_id = g[3];
                        p5cVar = tLObject3;
                    }
                    p5cVar.access_hash = g[5];
                }
            } else {
                ArrayList Y0 = Y0(i);
                int size = Y0.size() - 1;
                while (true) {
                    if (size >= 0) {
                        yxb yxbVar = (yxb) Y0.get(size);
                        if (!yxbVar.pinned && !fj3.B(yxbVar.id) && yxbVar.top_message > 0) {
                            ArrayList arrayList = (ArrayList) this.X.f(yxbVar.id);
                            xa7 xa7Var = null;
                            if (arrayList != null) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    xa7 xa7Var2 = (xa7) arrayList.get(i8);
                                    if (xa7Var2 != null && (xa7Var == null || xa7Var2.j1() > xa7Var.j1())) {
                                        xa7Var = (xa7) arrayList.get(i8);
                                    }
                                }
                            }
                            if (xa7Var != null && xa7Var.j1() > 0) {
                                TLRPC.Message message = xa7Var.k;
                                tLMethod.offset_date = message.date;
                                tLMethod.offset_id = message.id;
                                cic cicVar = message.peer_id;
                                long j3 = cicVar.channel_id;
                                if (j3 == 0) {
                                    j3 = cicVar.chat_id;
                                    if (j3 == 0) {
                                        j = cicVar.user_id;
                                        tLMethod.offset_peer = n1(j);
                                    }
                                }
                                j = -j3;
                                tLMethod.offset_peer = n1(j);
                            }
                        }
                        size--;
                    } else {
                        tLMethod.offset_peer = new TLObject();
                        break;
                    }
                }
            }
            getConnectionsManager().sendRequest(tLMethod, new rf7(this, i, i3, ee7Var, (byte) 0));
        }
    }

    public final void i4(vub vubVar) {
        this.h1.k(vubVar.id, vubVar);
        this.o4.O(-vubVar.id);
    }

    public final void i5(boolean z) {
        if (this.V3 != z) {
            SharedPreferences.Editor edit = this.d4.edit();
            this.V3 = z;
            edit.putBoolean("savedViewAsChats", z).apply();
        }
    }

    public final void j(final long j, final qzc qzcVar, int i, String str, final e eVar, final boolean z, final Runnable runnable, final ti7 ti7Var, final d8f d8fVar, boolean z2) {
        boolean z3;
        final boolean z4;
        brd brdVar;
        if (qzcVar == null) {
            if (ti7Var != null) {
                ti7Var.b(null);
            }
            if (d8fVar != null) {
                d8fVar.a(null);
                return;
            }
            return;
        }
        final tub O0 = O0(Long.valueOf(j));
        final boolean T = pe2.T(O0);
        if (T && O0.megagroup) {
            z3 = true;
        } else {
            z3 = false;
        }
        final boolean z6 = z3;
        final b9c u1 = u1(qzcVar);
        if (str != null && (!T || z6)) {
            ?? tLMethod = new TLMethod();
            tLMethod.bot = u1;
            if (T) {
                tLMethod.peer = n1(-j);
            } else {
                ?? tLObject = new TLObject();
                tLMethod.peer = tLObject;
                tLObject.chat_id = j;
            }
            tLMethod.start_param = str;
            tLMethod.random_id = Utilities.b.nextLong();
            z4 = z2;
            brdVar = tLMethod;
        } else if (T) {
            if (u1 instanceof g9c) {
                Long valueOf = Long.valueOf(j);
                ArrayList arrayList = this.n;
                if (arrayList.contains(valueOf)) {
                    if (ti7Var != null) {
                        ti7Var.b(null);
                        return;
                    }
                    return;
                }
                ?? tLMethod2 = new TLMethod();
                tLMethod2.channel = j1(j);
                z4 = z2;
                tLMethod2.for_news = z4;
                arrayList.add(Long.valueOf(j));
                brdVar = tLMethod2;
            } else {
                z4 = z2;
                brd brdVar2 = new brd();
                brdVar2.channel = j1(j);
                brdVar2.users.add(u1);
                brdVar = brdVar2;
            }
        } else {
            z4 = z2;
            ?? tLMethod3 = new TLMethod();
            tLMethod3.chat_id = j;
            tLMethod3.fwd_limit = i;
            tLMethod3.user_id = u1;
            brdVar = tLMethod3;
        }
        final brd brdVar3 = brdVar;
        getConnectionsManager().sendRequest(brdVar3, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                ezc ezcVar;
                boolean z7;
                qzc qzcVar2;
                gj7 gj7Var;
                e eVar2;
                gj7 gj7Var2 = gj7.this;
                boolean z8 = T;
                b9c b9cVar = u1;
                long j2 = j;
                if (z8 && (b9cVar instanceof g9c)) {
                    nm.h3(new fh7(gj7Var2, j2, (byte) 11));
                }
                d8f d8fVar2 = d8fVar;
                Runnable runnable2 = runnable;
                qzc qzcVar3 = qzcVar;
                if (tL_error != null) {
                    if ("JOIN_GUARD_TIMEOUT".equals(tL_error.text)) {
                        nm.h3(new d77(d8fVar2, runnable2, (byte) 21));
                        return;
                    } else if ("PRIVACY_PREMIUM_REQUIRED".equals(tL_error.text)) {
                        kcd kcdVar = new kcd();
                        kcdVar.updates = new ezc();
                        ?? tLObject3 = new TLObject();
                        tLObject3.user_id = qzcVar3.id;
                        tLObject3.premium_would_allow_invite = true;
                        tLObject3.premium_required_for_pm = true;
                        kcdVar.missing_invitees.add(tLObject3);
                        nm.h3(new kg7(gj7Var2, d8fVar2, kcdVar, j2, (byte) 0));
                        return;
                    } else {
                        nm.h3(new gp0(d8fVar2, (byte) 10));
                        if ("USER_ALREADY_PARTICIPANT".equals(tL_error.text) && z) {
                            if (runnable2 != null) {
                                nm.h3(runnable2);
                                return;
                            }
                            return;
                        }
                        ti7 ti7Var2 = ti7Var;
                        e eVar3 = eVar;
                        TLMethod tLMethod4 = brdVar3;
                        boolean z9 = z6;
                        if (ti7Var2 != null) {
                            lx6 lx6Var = new lx6(gj7Var2, ti7Var2, tL_error, eVar3, tLMethod4, z8, z9);
                            gj7Var = gj7Var2;
                            eVar2 = eVar3;
                            nm.h3(lx6Var);
                        } else {
                            gj7Var = gj7Var2;
                            eVar2 = eVar3;
                        }
                        nm.h3(new lg7(gj7Var, ti7Var2, tL_error, eVar2, tLMethod4, z8, z9, b9cVar, (byte) 0));
                        return;
                    }
                }
                kcd kcdVar2 = null;
                if (tLObject2 instanceof sad) {
                    ezcVar = ((sad) tLObject2).updates;
                } else if (tLObject2 instanceof tad) {
                    nm.h3(new ng2(gj7Var2, (tad) tLObject2, j2, (byte) 3));
                    return;
                } else if (tLObject2 instanceof kcd) {
                    kcdVar2 = (kcd) tLObject2;
                    ezcVar = kcdVar2.updates;
                } else if (tLObject2 instanceof ezc) {
                    ezcVar = (ezc) tLObject2;
                } else {
                    tg4.d("unexpected " + tLObject2 + " in addUserToChat");
                    nm.h3(new gp0(d8fVar2, (byte) 11));
                    return;
                }
                int i2 = 0;
                while (true) {
                    if (i2 < ezcVar.updates.size()) {
                        zsc zscVar = ezcVar.updates.get(i2);
                        if ((zscVar instanceof dwc) && (((dwc) zscVar).message.action instanceof rbc)) {
                            z7 = true;
                            break;
                        }
                        i2++;
                    } else {
                        z7 = false;
                        break;
                    }
                }
                gj7Var2.f4(ezcVar, false);
                if (kcdVar2 != null && !kcdVar2.missing_invitees.isEmpty()) {
                    nm.h3(new mg7(gj7Var2, ezcVar, d8fVar2, kcdVar2, j2, (byte) 0));
                    return;
                }
                ezc ezcVar2 = ezcVar;
                if (z8) {
                    if (!z4 && !z7 && (b9cVar instanceof g9c)) {
                        gj7Var2.C0(j2, true);
                    }
                    nm.i3(new fh7(gj7Var2, j2, (byte) 14), 1000L);
                }
                if (z8 && (b9cVar instanceof g9c)) {
                    nm.h3(new fh7(gj7Var2, j2, (byte) 12));
                    qzcVar2 = qzcVar3;
                    gj7Var2.getMessagesStorage().X1(-j2, j2, new ArrayList(), null);
                } else {
                    qzcVar2 = qzcVar3;
                }
                if (runnable2 != null) {
                    nm.h3(new jg7(gj7Var2, ezcVar2, runnable2, (byte) 0));
                }
                if (d8fVar2 != null) {
                    nm.h3(new gp0(d8fVar2, (byte) 9));
                }
                if (n6f.D(qzcVar2) && !pe2.V(O0) && z7) {
                    nm.h3(new fh7(gj7Var2, j2, (byte) 13));
                }
            }
        });
    }

    public final void j0(tub tubVar, qzc qzcVar, tub tubVar2, int i) {
        long j;
        p5c o1;
        if (qzcVar != null) {
            j = qzcVar.id;
        } else if (tubVar2 != null) {
            j = tubVar2.id;
        } else {
            j = 0;
        }
        long j2 = j;
        if (i == 0) {
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new xj7(messagesStorage, -tubVar.id, j2, (byte) 3));
        }
        ?? tLMethod = new TLMethod();
        tLMethod.channel = k1(tubVar);
        if (qzcVar != null) {
            o1 = q1(qzcVar);
        } else {
            o1 = o1(tubVar2);
        }
        tLMethod.participant = o1;
        getConnectionsManager().sendRequest(tLMethod, new rv0(this, tubVar, qzcVar, tubVar2, (byte) 11));
    }

    public final h2c j1(long j) {
        return k1(O0(Long.valueOf(j)));
    }

    public final void j2(long j, qzc qzcVar, tub tubVar) {
        if (qzcVar != null || tubVar != null) {
            SharedPreferences.Editor edit = this.c4.edit();
            edit.putInt("dialog_bar_vis3" + j, 3);
            edit.remove("dialog_bar_invite" + j);
            edit.commit();
            if (!fj3.B(j)) {
                ?? tLMethod = new TLMethod();
                if (qzcVar != null) {
                    tLMethod.peer = n1(qzcVar.id);
                } else {
                    tLMethod.peer = n1(-tubVar.id);
                }
                getConnectionsManager().sendRequest(tLMethod, new ag1((byte) 2));
            }
        }
    }

    public final void j3(final int r11, final long r12, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.j3(int, long, boolean):void");
    }

    public final void j4(ArrayList arrayList, boolean z) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                h4((tub) arrayList.get(i), z);
            }
        }
    }

    public final void j5(int i, long j) {
        if (i == 0) {
            this.d1 = j;
        } else if (i == 1) {
            this.e1 = j;
        } else if (i == 2) {
            this.f1 = j;
        }
    }

    public final void k(long j, qzc qzcVar, String str, e eVar, boolean z, Runnable runnable, ti7 ti7Var) {
        j(j, qzcVar, 0, str, eVar, z, runnable, ti7Var, null, false);
    }

    public final void k0(f6c f6cVar) {
        TLRPC.Photo photo;
        long e = getUserConfig().e();
        if (f6cVar == null) {
            qi7 W0 = W0(e);
            ArrayList arrayList = W0.b;
            if (arrayList.size() > 0 && (photo = (TLRPC.Photo) arrayList.get(0)) != null) {
                W0.e(photo.id);
            }
            ?? tLMethod = new TLMethod();
            tLMethod.id = new f6c((byte) 1);
            qzc b2 = b2(Long.valueOf(getUserConfig().e()));
            if (b2 == null) {
                b2 = getUserConfig().f();
            }
            if (b2 == null) {
                return;
            }
            if (b2.photo != null) {
                xl7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new xj7(messagesStorage, b2.id, b2.photo.photo_id, (byte) 0));
            }
            getNotificationCenter().k(yv7.l0, new Object[0]);
            getNotificationCenter().k(2, Integer.valueOf(A5));
            getConnectionsManager().sendRequest(tLMethod, new jd7(this, e, (byte) 4));
            return;
        }
        ?? tLMethod2 = new TLMethod();
        tLMethod2.id = new ArrayList<>();
        tLMethod2.id.add(f6cVar);
        W0(e).e(f6cVar.id);
        getConnectionsManager().sendRequest(tLMethod2, null);
    }

    public final void k2() {
        if (this.v2 == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(this.v2.id);
        getConnectionsManager().sendRequest(tLMethod, new ag1((byte) 2));
        Utilities.d.b(new sd7(this, (byte) 27));
        B4();
    }

    public final void k3(qzc qzcVar, int i, boolean z, d8f d8fVar) {
        if (qzcVar != null) {
            HashSet hashSet = this.m1;
            if (d8fVar == null) {
                if (!hashSet.contains(Long.valueOf(qzcVar.id))) {
                    if (!z && this.n1.get(qzcVar.id) > 0) {
                        return;
                    }
                } else {
                    return;
                }
            }
            hashSet.add(Long.valueOf(qzcVar.id));
            ?? tLMethod = new TLMethod();
            tLMethod.id = u1(qzcVar);
            long j = qzcVar.id;
            if (this.U.get(Long.valueOf(j)) == null || this.V.get(Long.valueOf(j)) == null) {
                t4(null, j);
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new sf7(this, qzcVar, j, d8fVar, i)), i);
        }
    }

    public final boolean k4(SharedPreferences.Editor editor, long j, boolean z) {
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

    public final void k5(final long j, final qzc qzcVar, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, final boolean z, final e eVar, boolean z2, boolean z3, String str2, final Runnable runnable, final ti7 ti7Var) {
        boolean z4;
        if (qzcVar != null && tL_chatAdminRights != null) {
            final tub O0 = O0(Long.valueOf(j));
            final boolean Y = pe2.Y(O0);
            if (pe2.T(O0)) {
                final ?? tLMethod = new TLMethod();
                tLMethod.channel = k1(O0);
                tLMethod.user_id = u1(qzcVar);
                tLMethod.admin_rights = tL_chatAdminRights;
                if (!TextUtils.isEmpty(str)) {
                    tLMethod.rank = str;
                }
                RequestDelegate requestDelegate = new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        gj7 gj7Var = gj7.this;
                        if (tL_error == null) {
                            gj7Var.f4((ezc) tLObject, false);
                            nm.i3(new tg7(gj7Var, j, runnable, (byte) 0), 1000L);
                            return;
                        }
                        boolean equals = "USER_PRIVACY_RESTRICTED".equals(tL_error.text);
                        ti7 ti7Var2 = ti7Var;
                        if (equals) {
                            tub tubVar = O0;
                            if (!pe2.Y(tubVar) && pe2.y(3, tubVar)) {
                                nm.h3(new sg7((uv7) gj7Var, (Object) qzcVar, (Object) tubVar, (Object) ti7Var2, tL_error, (byte) 1));
                                return;
                            }
                        }
                        nm.h3(new ug7(gj7Var, tL_error, eVar, tLMethod, z, Y));
                        if (ti7Var2 != null) {
                            nm.h3(new vg7(ti7Var2, tL_error, (byte) 0));
                        }
                    }
                };
                if (!qzcVar.bot && z2) {
                    k(j, qzcVar, str2, eVar, true, new in6(this, (Object) tLMethod, requestDelegate, (byte) 28), ti7Var);
                    return;
                } else {
                    getConnectionsManager().sendRequest(tLMethod, requestDelegate);
                    return;
                }
            }
            ?? tLMethod2 = new TLMethod();
            tLMethod2.chat_id = j;
            tLMethod2.user_id = u1(qzcVar);
            if (!z3 && !tL_chatAdminRights.change_info && !tL_chatAdminRights.delete_messages && !tL_chatAdminRights.ban_users && !tL_chatAdminRights.invite_users && !tL_chatAdminRights.pin_messages && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.manage_call) {
                z4 = false;
            } else {
                z4 = true;
            }
            boolean z6 = z4;
            tLMethod2.is_admin = z6;
            yk3 yk3Var = new yk3(this, j, runnable, eVar, (uwd) tLMethod2, ti7Var);
            if (!z6 && !z2 && TextUtils.isEmpty(str2)) {
                getConnectionsManager().sendRequest(tLMethod2, yk3Var);
            } else {
                k(j, qzcVar, str2, eVar, true, new in6(this, (Object) tLMethod2, yk3Var, (byte) 29), ti7Var);
            }
        }
    }

    public final void l(tub tubVar, e eVar, ArrayList arrayList, int i, ov2 ov2Var, ov2 ov2Var2, o28 o28Var) {
        int size = arrayList.size();
        int[] iArr = {0};
        kcd kcdVar = new kcd();
        kcdVar.updates = new ezc();
        tub tubVar2 = tubVar;
        long j = tubVar2.id;
        for (int i2 = 0; i2 < size; i2++) {
            qzc qzcVar = (qzc) arrayList.get(i2);
            j(j, qzcVar, i, null, eVar, false, new d77(ov2Var, qzcVar, (byte) 24), new ln6(ov2Var2, qzcVar, (byte) 13), new we7(this, kcdVar, iArr, size, tubVar2, o28Var), false);
            p4(qzcVar, false, false);
            tubVar2 = tubVar;
        }
    }

    public final void l2(zie zieVar, yie yieVar, boolean z) {
        TLRPC.TL_theme tL_theme;
        String str;
        boolean z2;
        boolean z3;
        if (yieVar != null) {
            tL_theme = yieVar.r;
            str = yieVar.o;
        } else {
            tL_theme = zieVar.J;
            str = zieVar.e;
        }
        if (yieVar == null && zieVar.h) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (yieVar != null) {
            z3 = yieVar.q;
        } else {
            z3 = zieVar.n;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.dark = z;
        if (tL_theme != null) {
            tLMethod.format = "android";
            ?? tLObject = new TLObject();
            tLObject.id = tL_theme.id;
            tLObject.access_hash = tL_theme.access_hash;
            tLMethod.theme = tLObject;
        }
        getConnectionsManager().sendRequest(tLMethod, new ag1((byte) 2));
        if (!TextUtils.isEmpty(str)) {
            ?? tLMethod2 = new TLMethod();
            ?? tLObject2 = new TLObject();
            tLObject2.slug = str;
            tLMethod2.wallpaper = tLObject2;
            ?? tLObject3 = new TLObject();
            tLMethod2.settings = tLObject3;
            tLObject3.blur = z2;
            tLObject3.motion = z3;
            getConnectionsManager().sendRequest(tLMethod2, new ag1((byte) 2));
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

    public final void l4(long j, myb mybVar) {
        xo6 xo6Var = this.W;
        if (xo6Var.h(j) < 0) {
            if (!pe2.o0(this.currentAccount, j) || pe2.z(this.currentAccount, 24, j)) {
                sy6 mediaDataController = getMediaDataController();
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                int i = 1;
                if (size > 0) {
                    yxb yxbVar = (yxb) arrayList.get(size - 1);
                    if (mybVar.date < fj3.i(yxbVar, mediaDataController.U(yxbVar.id, 0L))) {
                        return;
                    }
                }
                ?? tLObject = new TLObject();
                tLObject.id = j;
                tLObject.draft = mybVar;
                tLObject.folder_id = ((Integer) mediaDataController.w1.g(j, 0)).intValue();
                if (j >= 0 || !pe2.T(O0(Long.valueOf(-j)))) {
                    i = 0;
                }
                tLObject.flags = i;
                xo6Var.k(j, tLObject);
                arrayList.add(tLObject);
                o5(null);
            }
        }
    }

    public final void l5(v4d v4dVar) {
        this.w5 = v4dVar;
        int i = this.currentAccount;
        long j = v4dVar.hash;
        this.x5.g(i, null, v4dVar);
        getNotificationCenter().k(yv7.a6, new Object[0]);
    }

    public final void m(String str, boolean z) {
        ?? tLMethod = new TLMethod();
        tLMethod.flags |= 1;
        tLMethod.open_external_browser = z;
        tLMethod.url = str;
        getConnectionsManager().sendRequestTyped(tLMethod, new le7(this, (byte) 3));
    }

    public final boolean m0() {
        int i = 0;
        while (true) {
            ni7[] ni7VarArr = this.Q;
            if (i < ni7VarArr.length) {
                if (w0(ni7VarArr[i])) {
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
        getNotificationCenter().k(yv7.I5, Integer.valueOf(i));
    }

    public final void m3(final long j, final long j2, final boolean z, final int i, final int i2, final int i3, boolean z2, final int i4, final int i5, final int i6, final int i7, final int i8, final long j3, final int i9, final int i10, final int i11, final int i12, final boolean z3, final int i13, boolean z4, final boolean z6, final boolean z7, wne wneVar, long j4) {
        int i14;
        wne wneVar2;
        TLRPC.TL_forumTopic g;
        if (y21.a) {
            StringBuilder o = vs8.o(j, "load messages in chat ", " topic_id ");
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
            tg4.b(o.toString());
        } else {
            i14 = i4;
        }
        if (y21.a && wneVar == null && i8 == 0) {
            wneVar2 = new wne("MessageLoaderLogger dialogId=" + j + " index=" + i9 + " count=" + i);
        } else {
            wneVar2 = wneVar;
        }
        int i15 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
        if ((i15 == 0 || z7 || i8 == 8 || i8 == 3 || i8 == 5 || i8 == 9) && i8 != 2 && (z2 || fj3.B(j))) {
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.getClass();
            messagesStorage.a.b(new ek7(messagesStorage, wne.d(wneVar2, "MessagesStorage.getMessages: storageQueue.postRunnable"), wneVar2, j, j2, i, i2, i3, i14, i5, i6, i8, j3, i9, z6, z7));
            return;
        }
        wne wneVar3 = wneVar2;
        int i16 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        tub O0 = i16 < 0 ? O0(Long.valueOf(-j)) : null;
        if (i8 == 9) {
            ?? tLMethod = new TLMethod();
            tLMethod.peer = n1(j);
            tLMethod.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequestTyped(tLMethod, new w7f() {
                @Override
                public final void a(Object obj, Object obj2) {
                    t7d t7dVar = (t7d) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    if (t7dVar != null && !(t7dVar instanceof v7d)) {
                        rcd rcdVar = new rcd();
                        ArrayList<tzb> arrayList = t7dVar.messages;
                        int size = arrayList.size();
                        int i17 = 0;
                        while (i17 < size) {
                            tzb tzbVar = arrayList.get(i17);
                            i17++;
                            rcdVar.messages.add(u74.b(tzbVar));
                        }
                        gj7.this.b4(rcdVar, rcdVar.messages.size(), j, j2, i, i2, i3, false, i5, i10, i7, i11, i12, i6, false, i8, j3, i9, z3, i13, z6, z7, null);
                    }
                }
            }), i5);
        } else if (i8 == 5) {
            pzd pzdVar = new pzd();
            pzdVar.shortcut_id = (int) j3;
            pzdVar.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(pzdVar, new of7(this, j, j2, i, i2, i3, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
        } else if (i15 == 0) {
            if (i8 == 2) {
                return;
            }
            if (i8 == 1) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.peer = n1(j);
                tLMethod2.hash = j4;
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod2, new of7(this, i2, i3, j, j2, i, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
                return;
            }
            boolean z8 = this.K4.contains(Integer.valueOf(i5)) && this.W.f(j) == null;
            if (!pe2.p0(O0) && z4 && !z8 && ((i6 == 3 || i6 == 2) && i7 == 0)) {
                final izd izdVar = new izd();
                p5c n1 = n1(j);
                ?? tLObject = new TLObject();
                tLObject.peer = n1;
                izdVar.peers.add(tLObject);
                getConnectionsManager().sendRequest(izdVar, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                        gj7 gj7Var = gj7.this;
                        int i17 = i5;
                        if (tLObject2 != null) {
                            vcd vcdVar = (vcd) tLObject2;
                            if (!vcdVar.dialogs.isEmpty()) {
                                yxb yxbVar = vcdVar.dialogs.get(0);
                                if (yxbVar.top_message != 0) {
                                    ebd ebdVar = new ebd();
                                    ebdVar.chats = vcdVar.chats;
                                    ebdVar.users = vcdVar.users;
                                    ebdVar.dialogs = vcdVar.dialogs;
                                    ebdVar.messages = vcdVar.messages;
                                    gj7Var.getMessagesStorage().i1(ebdVar, 2);
                                }
                                gj7Var.m3(j, j2, z, i, i2, i3, false, i4, i17, i6, yxbVar.top_message, 0, j3, i9, i10, yxbVar.unread_count, i12, z3, yxbVar.unread_mentions_count, false, z6, z7, null, 0L);
                                return;
                            }
                            return;
                        }
                        nm.h3(new ua6(gj7Var, i17, izdVar, tL_error, (byte) 9));
                    }
                });
                return;
            }
            ?? tLMethod3 = new TLMethod();
            tLMethod3.peer = n1(j);
            if (i6 == 4) {
                tLMethod3.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                tLMethod3.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                tLMethod3.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                tLMethod3.add_offset = (-i) + 6;
            } else if (i16 < 0 && i2 != 0 && pe2.T(O0)) {
                tLMethod3.add_offset = -1;
                tLMethod3.limit++;
            }
            tLMethod3.limit = i;
            tLMethod3.offset_id = i2;
            tLMethod3.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod3, new pf7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, tLMethod3, (byte) 2)), i5);
        } else if (i8 == 3 || pe2.p0(O0)) {
            ?? tLMethod4 = new TLMethod();
            tLMethod4.peer = n1(j3);
            if (pe2.p0(O0)) {
                tLMethod4.parent_peer = n1(j);
            }
            if (i6 == 4) {
                tLMethod4.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                tLMethod4.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                tLMethod4.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                tLMethod4.add_offset = (-i) + 6;
            } else if (i16 < 0 && i2 != 0 && pe2.T(O0)) {
                tLMethod4.add_offset = -1;
                tLMethod4.limit++;
            }
            tLMethod4.limit = i;
            tLMethod4.offset_id = i2;
            tLMethod4.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod4, new pf7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, tLMethod4, (byte) 0)), i5);
        } else if (z4 && z7 && i6 == 2 && i7 == 0 && (g = this.m4.g(-j, j3)) != null) {
            m3(j, j2, z, i, i2, i3, false, i4, i5, i6, g.top_message, i8, j3, i9, i10, g.unread_count, i12, z3, g.unread_mentions_count, false, z6, z7, wneVar3, 0L);
        } else if (i8 == 0) {
            ?? tLMethod5 = new TLMethod();
            tLMethod5.peer = n1(j);
            tLMethod5.msg_id = (int) j3;
            tLMethod5.offset_date = i3;
            if (i6 == 4) {
                tLMethod5.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                tLMethod5.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                tLMethod5.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                tLMethod5.add_offset = (-i) + 10;
            } else if (i16 < 0 && i2 != 0 && pe2.T(O0)) {
                tLMethod5.add_offset = -1;
                tLMethod5.limit++;
            }
            tLMethod5.limit = i;
            tLMethod5.offset_id = i2;
            tLMethod5.hash = j4;
            System.currentTimeMillis();
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod5, new pf7(this, i, i2, i3, i10, i6, j, j2, i5, i7, i11, i12, i8, j3, i9, z3, i13, z6, z7, tLMethod5)), i5);
        }
    }

    public final void m4(TLRPC.EncryptedChat encryptedChat, boolean z) {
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

    public final void n(ArrayList arrayList) {
        SharedPreferences.Editor edit = w1(this.currentAccount).c4.edit();
        for (int i = 0; i < arrayList.size(); i++) {
            yxb yxbVar = (yxb) arrayList.get(i);
            if (yxbVar.peer != null && (yxbVar.notify_settings instanceof iic)) {
                ly7 ly7Var = getNotificationsController().k0;
                ly7Var.getClass();
                long G1 = xa7.G1(yxbVar.peer);
                if ((yxbVar.notify_settings.flags & 2) != 0) {
                    edit.putBoolean(ss6.n(G1, "silent_"), yxbVar.notify_settings.silent);
                } else {
                    edit.remove("silent_" + G1);
                }
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ly7Var.a);
                hic hicVar = yxbVar.notify_settings;
                if ((hicVar.flags & 4) != 0) {
                    if (hicVar.mute_until > connectionsManager.getCurrentTime()) {
                        if (yxbVar.notify_settings.mute_until > connectionsManager.getCurrentTime() + 31536000) {
                            edit.putInt("notify2_" + G1, 2);
                            yxbVar.notify_settings.mute_until = Integer.MAX_VALUE;
                        } else {
                            edit.putInt("notify2_" + G1, 3);
                            edit.putInt(ss6.n(G1, "notifyuntil_"), yxbVar.notify_settings.mute_until);
                        }
                    } else {
                        edit.putInt("notify2_" + G1, 0);
                    }
                } else {
                    edit.remove("notify2_" + G1);
                }
            }
        }
        edit.apply();
    }

    public final void n0(int i, long j, SparseArray sparseArray) {
        Utilities.d.b(new ee7(this, i, (byte) 1));
        if (sparseArray != null) {
            nm.h3(new ti6(this, j, sparseArray, (byte) 4));
        }
    }

    public final p5c n1(long j) {
        if (j == getUserConfig().e()) {
            return new TLObject();
        }
        if (j < 0) {
            long j2 = -j;
            tub O0 = O0(Long.valueOf(j2));
            if (pe2.T(O0)) {
                if (O0 != null && O0.access_hash == 0) {
                    long j3 = O0.fromMessageDialogId;
                    if (j3 != 0 && j3 != j && O0.fromMessageId != 0) {
                        ?? tLObject = new TLObject();
                        tLObject.channel_id = j2;
                        tLObject.peer = n1(O0.fromMessageDialogId);
                        tLObject.msg_id = O0.fromMessageId;
                        return tLObject;
                    }
                }
                ?? tLObject2 = new TLObject();
                tLObject2.channel_id = j2;
                tLObject2.access_hash = O0.access_hash;
                return tLObject2;
            }
            ?? tLObject3 = new TLObject();
            tLObject3.chat_id = j2;
            return tLObject3;
        }
        qzc b2 = b2(Long.valueOf(j));
        if (b2 != null && b2.access_hash == 0) {
            long j4 = b2.fromMessageDialogId;
            if (j4 != 0 && j4 != j && b2.fromMessageId != 0) {
                ?? tLObject4 = new TLObject();
                tLObject4.user_id = j;
                tLObject4.peer = n1(b2.fromMessageDialogId);
                tLObject4.msg_id = b2.fromMessageId;
                return tLObject4;
            }
        }
        ?? tLObject5 = new TLObject();
        tLObject5.user_id = j;
        if (b2 != null) {
            tLObject5.access_hash = b2.access_hash;
        }
        return tLObject5;
    }

    public final void n2() {
        this.k5 = null;
        this.j5 = 0L;
    }

    public final void n3(qzc qzcVar, tub tubVar, boolean z) {
        long j;
        if (qzcVar == null) {
            if (tubVar != null) {
                j = -tubVar.id;
            } else {
                return;
            }
        } else {
            j = qzcVar.id;
        }
        xo6 xo6Var = this.p0;
        if (xo6Var.h(j) < 0) {
            if (y21.a) {
                tg4.b("request spam button for " + j);
            }
            int i = this.c4.getInt("dialog_bar_vis3" + j, 0);
            if (!z && (i == 1 || i == 3)) {
                if (y21.a) {
                    tg4.b("dialog bar already hidden for " + j);
                    return;
                }
                return;
            }
            xo6Var.k(j, Boolean.TRUE);
            ?? tLMethod = new TLMethod();
            if (qzcVar != null) {
                tLMethod.peer = n1(qzcVar.id);
            } else {
                tLMethod.peer = n1(-tubVar.id);
            }
            getConnectionsManager().sendRequest(tLMethod, new jd7(this, j, (byte) 17));
        }
    }

    public final void n4(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                m4((TLRPC.EncryptedChat) arrayList.get(i), true);
            }
        }
    }

    public final boolean n5() {
        if (this.k5 != null && System.currentTimeMillis() - this.j5 < 3600000) {
            return this.k5.sensitive_enabled;
        }
        Set set = this.Q3;
        if (set != null && !set.contains("sensitive")) {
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
                yxb yxbVar = (yxb) arrayList.get(i);
                if (yxbVar instanceof iyb) {
                    cic cicVar = yxbVar.peer;
                    if (cicVar instanceof tic) {
                        long j = cicVar.user_id;
                        if (v2(j) != yxbVar.spam) {
                            if (editor == null) {
                                editor = this.c4.edit();
                            }
                            k4(editor, j, yxbVar.spam);
                            if (yxbVar.spam) {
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
                nm.h3(new pd7(this, arrayList2, (byte) 3));
            }
        }
    }

    public final void o0(boolean z) {
        rzc c2 = c2(getUserConfig().e());
        if (c2 != null) {
            c2.sponsored_enabled = false;
            getMessagesStorage().q2(c2, false);
            if (z) {
                ?? tLMethod = new TLMethod();
                tLMethod.enabled = false;
                getConnectionsManager().sendRequest(tLMethod, null);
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
                ?? tLMethod = new TLMethod();
                tLMethod.folder_id = i;
                getConnectionsManager().sendRequest(tLMethod, new ie7(this, i, (byte) 0));
            }
        }
    }

    public final void o4(long j, ne2 ne2Var) {
        this.i1.k(ne2Var.b.id, ne2Var);
        this.j1.k(j, ne2Var);
        vub P0 = P0(j);
        if (P0 != null) {
            P0.call = ne2Var.h(ne2Var.a);
        }
        getNotificationCenter().k(yv7.x2, Long.valueOf(j), Long.valueOf(ne2Var.b.id), Boolean.FALSE);
        j3(0, j, true);
    }

    public final void o5(defpackage.xo6 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.o5(xo6):void");
    }

    public final boolean p(ArrayList arrayList) {
        if (arrayList == null) {
            return false;
        }
        int size = arrayList.size();
        int i = 0;
        boolean z = false;
        while (i < size) {
            evc evcVar = (evc) arrayList.get(i);
            int size2 = evcVar.folder_peers.size();
            for (int i2 = 0; i2 < size2; i2++) {
                q0c q0cVar = evcVar.folder_peers.get(i2);
                yxb yxbVar = (yxb) this.W.f(fj3.n(q0cVar.peer));
                if (yxbVar != null) {
                    int i3 = yxbVar.folder_id;
                    int i4 = q0cVar.folder_id;
                    if (i3 != i4) {
                        yxbVar.pinned = false;
                        yxbVar.pinnedNum = 0;
                        yxbVar.folder_id = i4;
                        this.m0 = true;
                        B();
                    }
                }
            }
            getMessagesStorage().M1(((evc) arrayList.get(i)).folder_peers, null, 0L, 0);
            i++;
            z = true;
        }
        return z;
    }

    public final void p0(long j, int i, long j2) {
        getMessagesStorage().v1(j);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i));
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new dl7(messagesStorage, arrayList, j2, (byte) 1));
    }

    public final p5c p1(cic cicVar) {
        if (cicVar instanceof ric) {
            ?? tLObject = new TLObject();
            tLObject.chat_id = cicVar.chat_id;
            return tLObject;
        } else if (cicVar instanceof pic) {
            tub O0 = O0(Long.valueOf(cicVar.channel_id));
            if (O0 != null && O0.access_hash == 0) {
                long j = O0.fromMessageDialogId;
                if (j != 0 && j != cicVar.channel_id && O0.fromMessageId != 0) {
                    ?? tLObject2 = new TLObject();
                    tLObject2.channel_id = cicVar.channel_id;
                    tLObject2.peer = n1(O0.fromMessageDialogId);
                    tLObject2.msg_id = O0.fromMessageId;
                    return tLObject2;
                }
            }
            ?? tLObject3 = new TLObject();
            tLObject3.channel_id = cicVar.channel_id;
            if (O0 != null) {
                tLObject3.access_hash = O0.access_hash;
            }
            return tLObject3;
        } else {
            qzc b2 = b2(Long.valueOf(cicVar.user_id));
            if (b2 != null && b2.access_hash == 0 && b2.fromMessageDialogId != 0 && b2.fromMessageId != 0) {
                ?? tLObject4 = new TLObject();
                tLObject4.user_id = cicVar.user_id;
                tLObject4.peer = n1(b2.fromMessageDialogId);
                tLObject4.msg_id = b2.fromMessageId;
                return tLObject4;
            }
            ?? tLObject5 = new TLObject();
            tLObject5.user_id = cicVar.user_id;
            if (b2 != null) {
                tLObject5.access_hash = b2.access_hash;
            }
            return tLObject5;
        }
    }

    public final boolean p2() {
        if (this.L0.size() <= 1 || !this.u4.contains(0)) {
            return false;
        }
        return true;
    }

    public final void p3(boolean z, a81 a81Var) {
        if (a81Var != null) {
            this.C4 = a81Var;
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
            getConnectionsManager().sendRequest(new wxd((byte) 1), new ld7(this, (byte) 19));
        }
    }

    public final boolean p4(defpackage.qzc r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.p4(qzc, boolean, boolean):boolean");
    }

    public final boolean p5() {
        return !this.r4.e3.f;
    }

    public final void q(ArrayList arrayList, ArrayList arrayList2, vic vicVar) {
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
        this.C3 = vicVar;
        getNotificationCenter().k(yv7.u1, new Object[0]);
        SharedPreferences.Editor edit = this.d4.edit();
        edit.putStringSet("pendingSuggestions", this.A3);
        edit.putStringSet("dismissedSuggestions", this.B3);
        edit.apply();
    }

    public final boolean q2(tub tubVar) {
        tub O0;
        if (tubVar == null) {
            return false;
        }
        h2c h2cVar = tubVar.migrated_to;
        if (h2cVar != null && (O0 = O0(Long.valueOf(h2cVar.channel_id))) != null) {
            return O0.noforwards;
        }
        return tubVar.noforwards;
    }

    public final void q3() {
        if (this.P0) {
            return;
        }
        this.P0 = true;
        getConnectionsManager().sendRequest(new TLMethod<>(), new ld7(this, (byte) 11));
    }

    public final void q4(ArrayList arrayList, boolean z) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                if (p4((qzc) arrayList.get(i), z, false)) {
                    z2 = true;
                }
            }
            if (z2) {
                nm.h3(new yg7(this, (byte) 12));
            }
        }
    }

    public final void q5(tub tubVar, int i, boolean z, co1 co1Var) {
        if (tubVar == null) {
            return;
        }
        Utilities.d.b(new mn3(this, tubVar, z, i, co1Var));
    }

    public final void r(azc azcVar) {
        v4d v4dVar = this.w5;
        if (v4dVar == null) {
            return;
        }
        if (azcVar.delete) {
            if (esg.a(azcVar.flags, 1)) {
                boolean z = azcVar.open_external_browser;
                v4d v4dVar2 = this.w5;
                if (z) {
                    l0(v4dVar2.external_exceptions, azcVar.exception);
                } else {
                    l0(v4dVar2.inapp_exceptions, azcVar.exception);
                }
            } else {
                l0(this.w5.external_exceptions, azcVar.exception);
                l0(this.w5.inapp_exceptions, azcVar.exception);
            }
        } else if (azcVar.open_external_browser) {
            ArrayList<i2d> arrayList = v4dVar.external_exceptions;
            i2d i2dVar = azcVar.exception;
            l0(arrayList, i2dVar);
            arrayList.add(i2dVar);
            l0(this.w5.inapp_exceptions, azcVar.exception);
        } else {
            ArrayList<i2d> arrayList2 = v4dVar.inapp_exceptions;
            i2d i2dVar2 = azcVar.exception;
            l0(arrayList2, i2dVar2);
            arrayList2.add(i2dVar2);
            l0(this.w5.external_exceptions, azcVar.exception);
        }
        l5(this.w5);
    }

    public final void r0(int i, boolean[] zArr) {
        ArrayList arrayList;
        if (i == 0) {
            return;
        }
        long j = i | 2305843009213693952L;
        xo6 xo6Var = this.W;
        if (((yxb) xo6Var.f(j)) instanceof kyb) {
            zArr[0] = false;
            return;
        }
        zArr[0] = true;
        kyb kybVar = new kyb();
        kybVar.id = j;
        kybVar.peer = new TLObject();
        ?? tLObject = new TLObject();
        kybVar.folder = tLObject;
        tLObject.id = i;
        tLObject.title = ki6.M0(2131754089, null);
        kybVar.pinned = true;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            arrayList = this.y;
            if (i2 >= arrayList.size()) {
                break;
            }
            yxb yxbVar = (yxb) arrayList.get(i2);
            if (!yxbVar.pinned) {
                if (yxbVar.id != this.x2) {
                    break;
                }
            } else {
                i3 = Math.max(yxbVar.pinnedNum, i3);
            }
            i2++;
        }
        kybVar.pinnedNum = i3 + 1;
        ebd ebdVar = new ebd();
        ebdVar.dialogs.add(kybVar);
        getMessagesStorage().i1(ebdVar, 1);
        xo6Var.k(j, kybVar);
        arrayList.add(0, kybVar);
    }

    public final boolean r2(long j) {
        if (j < 0) {
            return pe2.Y(O0(Long.valueOf(-j)));
        }
        return false;
    }

    public final void r3(long j, tub tubVar) {
        p5c p5cVar;
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (tubVar instanceof xwb) {
            long j2 = tubVar.id;
            xo6 xo6Var = this.X0;
            if (xo6Var.h(j2) < 0) {
                int i = (tubVar.access_hash > 0L ? 1 : (tubVar.access_hash == 0L ? 0 : -1));
                if (i == 0 && tubVar.fromMessageDialogId != 0 && tubVar.fromMessageId != 0) {
                    ?? tLObject = new TLObject();
                    tLObject.channel_id = tubVar.id;
                    tLObject.peer = n1(tubVar.fromMessageDialogId);
                    tLObject.msg_id = tubVar.fromMessageId;
                    p5cVar = tLObject;
                } else if (i == 0) {
                    if (j != 0) {
                        getMessagesStorage().v1(j);
                        return;
                    }
                    return;
                } else {
                    ?? tLObject2 = new TLObject();
                    tLObject2.channel_id = tubVar.id;
                    tLObject2.access_hash = tubVar.access_hash;
                    p5cVar = tLObject2;
                }
                xo6Var.k(tubVar.id, Boolean.TRUE);
                izd izdVar = new izd();
                ?? tLObject3 = new TLObject();
                tLObject3.peer = p5cVar;
                izdVar.peers.add(tLObject3);
                if (j == 0) {
                    try {
                        nativeByteBuffer = new NativeByteBuffer(tubVar.getObjectSize() + 4);
                    } catch (Exception e) {
                        nativeByteBuffer = null;
                        exc = e;
                    }
                    try {
                        nativeByteBuffer.writeInt32(0);
                        tubVar.serializeToStream(nativeByteBuffer);
                    } catch (Exception e2) {
                        exc = e2;
                        tg4.g(exc, true);
                        j = getMessagesStorage().B(nativeByteBuffer);
                        getConnectionsManager().sendRequest(izdVar, new xe7(this, j, tubVar, (byte) 5));
                    }
                    j = getMessagesStorage().B(nativeByteBuffer);
                }
                getConnectionsManager().sendRequest(izdVar, new xe7(this, j, tubVar, (byte) 5));
            }
        }
    }

    public final void r4(int i, String str) {
        if (!TextUtils.isEmpty(str) && !this.h2 && getUserConfig().e() != 0) {
            if (!getUserConfig().d || !str.equals(fna.f)) {
                this.h2 = true;
                this.i2 = SystemClock.elapsedRealtime();
                if (fna.k == null) {
                    fna.k = new byte[256];
                    Utilities.b.nextBytes(fna.k);
                    fna.z();
                }
                ?? tLMethod = new TLMethod();
                tLMethod.other_uids = new ArrayList<>();
                tLMethod.token_type = i;
                tLMethod.token = str;
                tLMethod.no_muted = false;
                tLMethod.secret = fna.k;
                for (int i2 = 0; i2 < 4; i2++) {
                    b6f h = b6f.h(i2);
                    if (i2 != this.currentAccount && h.o()) {
                        long e = h.e();
                        tLMethod.other_uids.add(Long.valueOf(e));
                        if (y21.a) {
                            h50.q(this.currentAccount, vs8.o(e, "add other uid = ", " for account "));
                        }
                    }
                }
                getConnectionsManager().sendRequest(tLMethod, new uh7(this, i, str, (byte) 0));
            }
        }
    }

    public final boolean r5() {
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

    public final void s(bzc bzcVar) {
        v4d v4dVar = this.w5;
        if (v4dVar == null) {
            return;
        }
        v4dVar.open_external_browser = bzcVar.open_external_browser;
        v4dVar.display_close_button = bzcVar.display_close_button;
        l5(v4dVar);
    }

    public final Runnable s0(long j, int i, wi7 wi7Var) {
        int i2;
        long j2;
        int i3;
        int i4;
        gj7 gj7Var;
        SharedPreferences sharedPreferences = w1(this.currentAccount).c4;
        if (i == 0) {
            i2 = sharedPreferences.getInt("diditem" + j, 0);
        } else {
            i2 = i;
        }
        int generateClassGuid = ConnectionsManager.generateClassGuid();
        if (fj3.y(j)) {
            j2 = -j;
        } else {
            j2 = 0;
        }
        if (j2 != 0 && getMessagesController().O0(Long.valueOf(j2)) == null) {
            boolean[] zArr = new boolean[1];
            Runnable[] runnableArr = new Runnable[1];
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ce7(this, zArr, messagesStorage, j2, runnableArr, j, i2, wi7Var));
            return new de7(zArr, runnableArr, (byte) 0);
        }
        if (nm.S1()) {
            i3 = 30;
        } else {
            i3 = 20;
        }
        int i5 = i3;
        int i6 = i2;
        fi7 fi7Var = new fi7(this, generateClassGuid, i5, i6, j, wi7Var);
        getNotificationCenter().a(fi7Var, yv7.G);
        getNotificationCenter().a(fi7Var, yv7.H);
        if (i6 != 0) {
            gj7Var = this;
            i4 = generateClassGuid;
            gj7Var.m3(j, 0L, true, i5, i6, 0, true, 0, i4, 3, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        } else {
            i4 = generateClassGuid;
            gj7Var = this;
            gj7Var.m3(j, 0L, true, i5, i6, 0, true, 0, i4, 2, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        }
        return new ee7(gj7Var, i4, (byte) 0);
    }

    public final b9c s1(long j) {
        return u1(b2(Long.valueOf(j)));
    }

    public final boolean s2(long j, long j2) {
        return t2(j, j2, null);
    }

    public final void s3(p5c p5cVar, long j) {
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        if (p5cVar != null) {
            long m = fj3.m(p5cVar);
            xo6 xo6Var = this.Y0;
            if (xo6Var.h(m) >= 0) {
                return;
            }
            xo6Var.k(m, Boolean.TRUE);
            if (y21.a) {
                tg4.b("load unknown dialog " + m);
            }
            izd izdVar = new izd();
            ?? tLObject = new TLObject();
            tLObject.peer = p5cVar;
            izdVar.peers.add(tLObject);
            if (j == 0) {
                NativeByteBuffer nativeByteBuffer2 = null;
                try {
                    nativeByteBuffer = new NativeByteBuffer(p5cVar.getObjectSize() + 4);
                } catch (Exception e) {
                    exc = e;
                }
                try {
                    nativeByteBuffer.writeInt32(15);
                    p5cVar.serializeToStream(nativeByteBuffer);
                } catch (Exception e2) {
                    exc = e2;
                    nativeByteBuffer2 = nativeByteBuffer;
                    tg4.g(exc, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j = getMessagesStorage().B(nativeByteBuffer);
                    getConnectionsManager().sendRequest(izdVar, new be7(this, j, m, (byte) 1));
                }
                j = getMessagesStorage().B(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(izdVar, new be7(this, j, m, (byte) 1));
        }
    }

    public final void s4(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.v4;
        Integer num = (Integer) hashMap.get(valueOf);
        if (num != null) {
            if (num.intValue() > 1) {
                hashMap.put(Long.valueOf(j), Integer.valueOf(num.intValue() - 1));
                return;
            }
            hashMap.remove(Long.valueOf(j));
            if (!w2((yxb) this.W.f(j)) && m0()) {
                o5(null);
                getNotificationCenter().k(yv7.R2, Long.valueOf(j));
            }
        }
    }

    public final boolean s5() {
        String str = (String) this.r4.c2.g;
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

    public final void t(int i, int i2, long j, String str, boolean z) {
        String str2 = j + "_" + i;
        HashMap hashMap = this.q5;
        if (hashMap.containsKey(str2)) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.reject = z;
        tLMethod.peer = getMessagesController().n1(j);
        tLMethod.msg_id = i;
        if (i2 > 0) {
            tLMethod.schedule_date = i2;
            tLMethod.flags |= 1;
        }
        if (z && !TextUtils.isEmpty(str)) {
            tLMethod.reject_comment = str;
        }
        hashMap.put(j + "_" + i, Boolean.valueOf(!z));
        getConnectionsManager().sendRequest(tLMethod, new wu(this, j, i));
    }

    public final b9c t1(p5c p5cVar) {
        if (p5cVar == null) {
            return new TLObject();
        }
        if (p5cVar instanceof y5c) {
            return new TLObject();
        }
        if (p5cVar.access_hash == 0) {
            qzc b2 = b2(Long.valueOf(p5cVar.user_id));
            if (b2.access_hash == 0 && b2.fromMessageDialogId != 0 && b2.fromMessageId != 0) {
                ?? tLObject = new TLObject();
                tLObject.user_id = p5cVar.user_id;
                tLObject.peer = n1(b2.fromMessageDialogId);
                tLObject.msg_id = b2.fromMessageId;
                return tLObject;
            }
        }
        ?? tLObject2 = new TLObject();
        tLObject2.user_id = p5cVar.user_id;
        tLObject2.access_hash = p5cVar.access_hash;
        return tLObject2;
    }

    public final boolean t2(long j, long j2, tub tubVar) {
        Boolean bool;
        StringBuilder sb = new StringBuilder("notify2_");
        boolean z = false;
        sb.append(xx7.p(j, j2, false));
        String sb2 = sb.toString();
        SharedPreferences sharedPreferences = this.c4;
        int i = sharedPreferences.getInt(sb2, -1);
        if (i == -1) {
            if (tubVar != null) {
                if (pe2.T(tubVar) && !tubVar.megagroup) {
                    z = true;
                }
                bool = Boolean.valueOf(z);
            } else {
                bool = null;
            }
            Boolean bool2 = bool;
            if (j2 != 0) {
                return t2(j, 0L, tubVar);
            }
            return !getNotificationsController().x(j, bool2, false, false);
        } else if (i == 2) {
            return true;
        } else {
            if (i == 3) {
                if (sharedPreferences.getInt("notifyuntil_" + xx7.p(j, j2, false), 0) >= getConnectionsManager().getCurrentTime()) {
                    return true;
                }
            }
            return false;
        }
    }

    public final void t3(int i, qzc qzcVar, boolean z) {
        xl7 messagesStorage = getMessagesStorage();
        if (qzcVar == null) {
            messagesStorage.getClass();
        } else {
            messagesStorage.a.b(new rt1(messagesStorage, qzcVar, z, i, (byte) 9));
        }
    }

    public final void t4(ArrayList arrayList, long j) {
        if (j != 0 || (arrayList != null && !arrayList.isEmpty())) {
            izd izdVar = new izd();
            xo6 xo6Var = this.H4;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    p5c n1 = n1(((yxb) arrayList.get(i)).id);
                    if (!(n1 instanceof r5c) || n1.access_hash != 0) {
                        ?? tLObject = new TLObject();
                        tLObject.peer = n1;
                        long m = fj3.m(n1);
                        Long l = (Long) xo6Var.f(m);
                        if (l == null || System.currentTimeMillis() - l.longValue() > 240000) {
                            izdVar.peers.add(tLObject);
                            xo6Var.k(m, Long.valueOf(System.currentTimeMillis()));
                        }
                    }
                }
            } else {
                p5c n12 = n1(j);
                if (!(n12 instanceof r5c) || n12.access_hash != 0) {
                    ?? tLObject2 = new TLObject();
                    tLObject2.peer = n12;
                    long m2 = fj3.m(n12);
                    Long l2 = (Long) xo6Var.f(m2);
                    if (l2 == null || System.currentTimeMillis() - l2.longValue() > 240000) {
                        izdVar.peers.add(tLObject2);
                        xo6Var.k(m2, Long.valueOf(System.currentTimeMillis()));
                    }
                } else {
                    return;
                }
            }
            if (izdVar.peers.isEmpty()) {
                return;
            }
            getConnectionsManager().sendRequest(izdVar, new ld7(this, (byte) 24));
        }
    }

    public final boolean t5(qzc qzcVar) {
        if (qzcVar != null && qzcVar.id == this.r4.s3.f()) {
            return true;
        }
        String str = (String) this.r4.c2.g;
        int hashCode = str.hashCode();
        if (hashCode != -1609594047) {
            if (hashCode != -318452137) {
                if (hashCode == 270940796) {
                    str.equals("disabled");
                }
            } else if (str.equals("premium") && qzcVar != null && qzcVar.premium) {
                return true;
            } else {
                return false;
            }
        } else if (str.equals("enabled")) {
            return true;
        }
        return false;
    }

    public final void u(long j) {
        tub O0;
        qzc qzcVar = null;
        if (j > 0) {
            qzc b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                qzcVar = b2;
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
        if (qzcVar != null) {
            if (qzcVar.bot) {
                getMediaDataController().Q1(j);
            } else {
                getMediaDataController().S1(j);
            }
        }
        int i = this.D0;
        if (i >= 0) {
            this.D0 = i + 1;
        }
        getNotificationCenter().k(yv7.i0, new Object[0]);
        ?? tLMethod = new TLMethod();
        if (qzcVar != null) {
            tLMethod.id = q1(qzcVar);
        } else {
            tLMethod.id = o1(O0);
        }
        getConnectionsManager().sendRequest(tLMethod, new ag1((byte) 2));
    }

    public final b9c u1(qzc qzcVar) {
        if (qzcVar == null) {
            return new TLObject();
        }
        if (qzcVar.id == getUserConfig().e()) {
            return new TLObject();
        }
        if (qzcVar.access_hash == 0 && qzcVar.fromMessageDialogId != 0 && qzcVar.fromMessageId != 0) {
            ?? tLObject = new TLObject();
            tLObject.user_id = qzcVar.id;
            tLObject.peer = n1(qzcVar.fromMessageDialogId);
            tLObject.msg_id = qzcVar.fromMessageId;
            return tLObject;
        }
        ?? tLObject2 = new TLObject();
        tLObject2.user_id = qzcVar.id;
        tLObject2.access_hash = qzcVar.access_hash;
        return tLObject2;
    }

    public final boolean u2(long j, long j2) {
        return this.c4.getBoolean("sound_enabled_" + xx7.p(j, j2, false), true);
    }

    public final void u3() {
        nm.r(this.v5);
        v4d v4dVar = this.w5;
        hi7 hi7Var = this.x5;
        if (v4dVar == null) {
            hi7Var.e(this.currentAccount, null, new le7(this, (byte) 0));
        }
        hi7Var.d(this.currentAccount, null);
        hi7Var.c(this.currentAccount, null, new bh7(this, (byte) 2));
    }

    public final void u4(p5c p5cVar, long j) {
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (j == 0) {
            try {
                nativeByteBuffer = new NativeByteBuffer(p5cVar.getObjectSize() + 4);
            } catch (Exception e) {
                nativeByteBuffer = null;
                exc = e;
            }
            try {
                nativeByteBuffer.writeInt32(22);
                p5cVar.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                exc = e2;
                tg4.g(exc, true);
                j = getMessagesStorage().B(nativeByteBuffer);
                long j2 = j;
                ?? tLMethod = new TLMethod();
                tLMethod.peer = p5cVar;
                tLMethod.limit = 1;
                getConnectionsManager().sendRequest(tLMethod, new xe7(this, p5cVar, j2, (byte) 12));
            }
            j = getMessagesStorage().B(nativeByteBuffer);
        }
        long j22 = j;
        ?? tLMethod2 = new TLMethod();
        tLMethod2.peer = p5cVar;
        tLMethod2.limit = 1;
        getConnectionsManager().sendRequest(tLMethod2, new xe7(this, p5cVar, j22, (byte) 12));
    }

    public final fha v(long j) {
        ArrayList<mxb> arrayList;
        vub P0 = P0(j);
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        if (P0 != null && (arrayList = P0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                mxb mxbVar = arrayList.get(i2);
                i2++;
                mxb mxbVar2 = mxbVar;
                long n = fj3.n(mxbVar2.peer);
                tub O0 = O0(Long.valueOf(-n));
                qzc b2 = b2(Long.valueOf(n));
                if (O0 != null || b2 != null) {
                    arrayList2.add(new mi7(O0, mxbVar2, U0(n), b2));
                }
            }
        }
        fha fhaVar = new fha((byte) 10);
        ArrayList arrayList3 = (ArrayList) fhaVar.d;
        ArrayList arrayList4 = (ArrayList) fhaVar.e;
        ArrayList arrayList5 = (ArrayList) fhaVar.c;
        ArrayList arrayList6 = (ArrayList) fhaVar.b;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            mi7 mi7Var = (mi7) obj;
            int c = cr2.c(mi7Var.b, mi7Var.a, mi7Var.d, mi7Var.c);
            if (c == 1) {
                arrayList6.add(mi7Var);
            } else if (c == 2) {
                arrayList5.add(mi7Var);
            } else if (c == 4) {
                arrayList4.add(mi7Var);
            } else if (c == 3) {
                arrayList3.add(mi7Var);
            }
        }
        ye7 ye7Var = this.A4;
        Collections.sort(arrayList6, ye7Var);
        Collections.sort(arrayList5, ye7Var);
        Collections.sort(arrayList3, ye7Var);
        Collections.sort(arrayList4, ye7Var);
        return fhaVar;
    }

    public final void v0(vcd vcdVar) {
        ?? tLObject;
        int size = vcdVar.dialogs.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            yxb yxbVar = vcdVar.dialogs.get(i2);
            if (yxbVar instanceof kyb) {
                kyb kybVar = (kyb) yxbVar;
                long n = fj3.n(yxbVar.peer);
                if (kybVar.top_message != 0 && n != 0) {
                    int size2 = vcdVar.messages.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        TLRPC.Message message = vcdVar.messages.get(i3);
                        if (n == xa7.E0(message) && yxbVar.top_message == message.id) {
                            ?? tLObject2 = new TLObject();
                            tLObject2.peer = yxbVar.peer;
                            tLObject2.top_message = yxbVar.top_message;
                            tLObject2.folder_id = kybVar.folder.id;
                            tLObject2.flags |= 16;
                            vcdVar.dialogs.add(tLObject2);
                            cic cicVar = yxbVar.peer;
                            if (cicVar instanceof pic) {
                                tLObject = new TLObject();
                                tLObject.channel_id = yxbVar.peer.channel_id;
                                int size3 = vcdVar.chats.size();
                                while (true) {
                                    if (i >= size3) {
                                        break;
                                    }
                                    tub tubVar = vcdVar.chats.get(i);
                                    if (tubVar.id == tLObject.channel_id) {
                                        tLObject.access_hash = tubVar.access_hash;
                                        break;
                                    }
                                    i++;
                                }
                            } else if (cicVar instanceof ric) {
                                tLObject = new TLObject();
                                tLObject.chat_id = yxbVar.peer.chat_id;
                            } else {
                                tLObject = new TLObject();
                                tLObject.user_id = yxbVar.peer.user_id;
                                int size4 = vcdVar.users.size();
                                while (true) {
                                    if (i >= size4) {
                                        break;
                                    }
                                    qzc qzcVar = vcdVar.users.get(i);
                                    if (qzcVar.id == tLObject.user_id) {
                                        tLObject.access_hash = qzcVar.access_hash;
                                        break;
                                    }
                                    i++;
                                }
                            }
                            s3(tLObject, 0L);
                            return;
                        }
                    }
                    return;
                }
                vcdVar.dialogs.remove(kybVar);
            }
        }
    }

    public final boolean v2(long j) {
        if (j <= 0 || !ss6.y("dialog_bar_spam", j, this.c4, false)) {
            return false;
        }
        return true;
    }

    public final void v3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.v3():void");
    }

    public final void v4(long j, HashMap hashMap, int i) {
        boolean z;
        HashMap hashMap2;
        xo6 xo6Var;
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
            xo6Var = this.E1;
        } else if (z2) {
            hashMap2 = this.F1;
            xo6Var = this.G1;
        } else {
            hashMap2 = this.B1;
            xo6Var = this.C1;
        }
        HashMap hashMap3 = hashMap2;
        xo6 xo6Var2 = xo6Var;
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            ArrayList arrayList = (ArrayList) entry.getValue();
            ArrayList arrayList2 = (ArrayList) hashMap3.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                hashMap3.put(str, arrayList2);
            }
            arrayList2.addAll(arrayList);
            r0e r0eVar = new r0e();
            r0eVar.message = str;
            getConnectionsManager().sendRequest(r0eVar, new f95(this, hashMap3, str, xo6Var2, j, i));
        }
    }

    public final void v5(long j, boolean z, boolean z2, boolean z3) {
        ?? tLMethod = new TLMethod();
        tLMethod.channel = j1(j);
        tLMethod.enabled = z;
        tLMethod.tabs = z2;
        tLMethod.sidebar = z3;
        getConnectionsManager().sendRequest(tLMethod, new ld7(this, (byte) 17), 64);
        getNotificationCenter().k(yv7.A5, Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3));
    }

    public final boolean w() {
        if (getUserConfig().a0 && !K3()) {
            return true;
        }
        return false;
    }

    public final boolean w0(ni7 ni7Var) {
        if (ni7Var != null) {
            if ((ni7Var.g & 64) == 0) {
                if (this.u4.contains(Integer.valueOf(ni7Var.a))) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean w2(yxb yxbVar) {
        tub tubVar;
        if (yxbVar != null) {
            if (!yxbVar.unread_mark) {
                boolean z = yxbVar instanceof jyb;
                long j = yxbVar.id;
                if (z) {
                    bh6 S0 = S0(-j);
                    if (S0.a > 0 || S0.b > 0) {
                    }
                } else {
                    if (j < 0) {
                        tubVar = O0(Long.valueOf(-j));
                    } else {
                        tubVar = null;
                    }
                    if (tubVar != null && (tubVar.forum || (tubVar.monoforum && pe2.A(this.currentAccount, tubVar, 24)))) {
                        long j2 = tubVar.id;
                        tte tteVar = this.m4;
                        if (tteVar.m(j2) == null) {
                            if (yxbVar.unread_count > 0 || (yxbVar.unread_mentions_count > 0 && !tubVar.monoforum)) {
                            }
                        } else {
                            tteVar.i(tubVar.id);
                            int[] iArr = tte.w;
                            if (iArr[0] > 0 || (iArr[1] > 0 && !tubVar.monoforum)) {
                            }
                        }
                    } else if (yxbVar.unread_count > 0 || (yxbVar.unread_mentions_count > 0 && !pe2.p0(tubVar))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void w3(long r18, int r20, int r21, int r22, boolean r23, long r24, int r26, boolean r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.w3(long, int, int, int, boolean, long, int, boolean, int):void");
    }

    public final void w4(ArrayList arrayList, long j) {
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

    public final void w5(long j, boolean z) {
        ?? tLMethod = new TLMethod();
        tLMethod.channel = j1(j);
        tLMethod.enabled = z;
        getConnectionsManager().sendRequest(tLMethod, new ld7(this, (byte) 12), 64);
    }

    public final boolean x(yxb yxbVar) {
        if (yxbVar != null) {
            if (!fj3.B(yxbVar.id)) {
                boolean x = fj3.x(yxbVar);
                long j = yxbVar.id;
                if (x) {
                    tub O0 = O0(Long.valueOf(-j));
                    if (!pe2.X(this.currentAccount, O0)) {
                        if (O0 != null && O0.megagroup) {
                            if (O0.gigagroup && !pe2.N(O0)) {
                                return false;
                            }
                            return true;
                        } else if (!pe2.N(O0) || !pe2.w(5, O0)) {
                            return false;
                        } else {
                            return true;
                        }
                    }
                    return false;
                } else if (j > 0) {
                    if (pe2.v0(this.currentAccount, b2(Long.valueOf(j)))) {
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
        if (!T3()) {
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
        fu2 fu2Var;
        boolean p = getUserConfig().p();
        ss ssVar = this.r4;
        if (p) {
            fu2Var = ssVar.x0;
        } else {
            fu2Var = ssVar.w0;
        }
        return fu2Var.f();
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

    public final void x3(long j, p5c p5cVar, long j2) {
        gj7 gj7Var;
        long j3;
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        yxb yxbVar = (yxb) this.W.f(j);
        NativeByteBuffer nativeByteBuffer2 = null;
        if (yxbVar != null) {
            yxbVar.unread_mark = true;
            if (yxbVar.unread_count == 0) {
                gj7Var = this;
                j3 = j;
                gj7Var.t2(j3, 0L, null);
            } else {
                gj7Var = this;
                j3 = j;
            }
            gj7Var.getNotificationCenter().k(2, 256);
            gj7Var.getMessagesStorage().L1(j3, true);
            if (gj7Var.m0()) {
                gj7Var.o5(null);
                gj7Var.getNotificationCenter().k(yv7.r, new Object[0]);
            }
        } else {
            gj7Var = this;
            j3 = j;
        }
        if (!fj3.B(j3)) {
            ?? tLMethod = new TLMethod();
            tLMethod.unread = true;
            if (p5cVar == null) {
                p5cVar = gj7Var.n1(j3);
            }
            if (!(p5cVar instanceof x5c)) {
                ?? tLObject = new TLObject();
                tLObject.peer = p5cVar;
                tLMethod.peer = tLObject;
                if (j2 == 0) {
                    try {
                        nativeByteBuffer = new NativeByteBuffer(p5cVar.getObjectSize() + 12);
                    } catch (Exception e) {
                        exc = e;
                    }
                    try {
                        nativeByteBuffer.writeInt32(9);
                        nativeByteBuffer.writeInt64(j3);
                        p5cVar.serializeToStream(nativeByteBuffer);
                    } catch (Exception e2) {
                        exc = e2;
                        nativeByteBuffer2 = nativeByteBuffer;
                        tg4.g(exc, true);
                        nativeByteBuffer = nativeByteBuffer2;
                        j2 = gj7Var.getMessagesStorage().B(nativeByteBuffer);
                        gj7Var.getConnectionsManager().sendRequest(tLMethod, new jd7(gj7Var, j2, (byte) 8));
                    }
                    j2 = gj7Var.getMessagesStorage().B(nativeByteBuffer);
                }
                gj7Var.getConnectionsManager().sendRequest(tLMethod, new jd7(gj7Var, j2, (byte) 8));
            }
        }
    }

    public final void x4(yxb yxbVar) {
        if (yxbVar == null) {
            return;
        }
        long j = yxbVar.id;
        if (this.I.remove(yxbVar) && fj3.x(yxbVar)) {
            Utilities.d.b(new fh7(this, j, (byte) 7));
        }
        this.y.remove(yxbVar);
        this.K.remove(yxbVar);
        this.L.remove(yxbVar);
        this.J.remove(yxbVar);
        this.M.remove(yxbVar);
        this.P.remove(yxbVar);
        this.N.remove(yxbVar);
        this.O.remove(yxbVar);
        this.H.remove(yxbVar);
        int i = 0;
        while (true) {
            ni7[] ni7VarArr = this.Q;
            if (i >= ni7VarArr.length) {
                break;
            }
            ni7 ni7Var = ni7VarArr[i];
            if (ni7Var != null) {
                ni7Var.k.remove(yxbVar);
                this.Q[i].l.remove(yxbVar);
            }
            i++;
        }
        this.w4.remove(yxbVar);
        this.W.l(j);
        ArrayList arrayList = (ArrayList) this.w.get(yxbVar.folder_id);
        if (arrayList != null) {
            arrayList.remove(yxbVar);
        }
        y4(yxbVar);
    }

    public final void x5(final long j, final long j2, boolean z, boolean z2, final boolean z3, final Runnable runnable, final Runnable runnable2) {
        b9c b9cVar;
        ?? tLMethod = new TLMethod();
        tLMethod.channel = j1(j);
        tLMethod.enabled = z;
        tLMethod.apply_to_invites = z2;
        if (z3) {
            if (j2 != 0) {
                b9cVar = s1(j2);
            } else {
                b9cVar = new TLObject();
            }
            tLMethod.guard_bot = b9cVar;
        }
        getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                Runnable runnable3 = runnable;
                if (tLObject != null) {
                    gj7 gj7Var = gj7.this;
                    gj7Var.f4((ezc) tLObject, false);
                    nm.i3(new mh7(gj7Var, z3, j, j2, (byte) 0), 100L);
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

    public final void y(long j, int i, long j2) {
        xo6 xo6Var;
        xo6 xo6Var2;
        if (i >= 0) {
            xo6[] xo6VarArr = this.e0;
            if (i < xo6VarArr.length && (xo6Var = xo6VarArr[i]) != null && (xo6Var2 = (xo6) xo6Var.f(j)) != null) {
                xo6Var2.l(j2);
                if (xo6Var2.m() == 0) {
                    xo6Var.l(j);
                }
            }
        }
    }

    public final TLRPC.TL_messages_stickerSet y0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        if (T3() && tL_messages_stickerSet != null) {
            int i = 0;
            for (int i2 = 0; i2 < tL_messages_stickerSet.documents.size(); i2++) {
                try {
                    if (xa7.j4(tL_messages_stickerSet.documents.get(i2))) {
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_messages_stickerSet.getObjectSize());
                        tL_messages_stickerSet.serializeToStream(nativeByteBuffer);
                        nativeByteBuffer.position(0);
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = new TLRPC.TL_messages_stickerSet();
                        nativeByteBuffer.readInt32(true);
                        tL_messages_stickerSet2.readParams(nativeByteBuffer, true);
                        nativeByteBuffer.reuse();
                        while (i < tL_messages_stickerSet2.documents.size()) {
                            try {
                                if (xa7.j4(tL_messages_stickerSet2.documents.get(i))) {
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

    public final tub y1(long j) {
        tub O0;
        tub O02;
        tub O03 = O0(Long.valueOf(j));
        if (O03 != null && (O02 = O0(Long.valueOf(O03.linked_monoforum_id))) != null) {
            return O02;
        }
        Long l = (Long) this.f.get(Long.valueOf(j));
        if (l != null && (O0 = O0(l)) != null) {
            return O0;
        }
        return null;
    }

    public final boolean y2(ni7 ni7Var) {
        if (ni7Var != null && (ni7Var.g & 64) == 0) {
            if (this.u4.contains(Integer.valueOf(ni7Var.a))) {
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
                xa7 xa7Var = (xa7) arrayList2.get(i);
                if (xa7Var != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        } else if (xa7Var.j1() == ((Integer) arrayList.get(i2)).intValue()) {
                            xa7Var.Z = true;
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
    }

    public final void y4(yxb yxbVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        long j = yxbVar.id;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        xo6 xo6Var = this.x;
        if (i > 0) {
            qzc b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                long j2 = b2.linked_community_id;
                if (j2 != 0 && (arrayList2 = (ArrayList) xo6Var.f(j2)) != null) {
                    arrayList2.remove(yxbVar);
                    return;
                }
                return;
            }
            return;
        }
        tub O0 = O0(Long.valueOf(-j));
        if (O0 != null) {
            long j3 = O0.linked_community_id;
            if (j3 != 0 && (arrayList = (ArrayList) xo6Var.f(j3)) != null) {
                arrayList.remove(yxbVar);
            }
        }
    }

    public final void y5(long j, int i, boolean z, lq2 lq2Var) {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(j);
        tLMethod.enabled = z;
        if (i > 0) {
            tLMethod.request_msg_id = i;
            tLMethod.flags |= 1;
        }
        getConnectionsManager().sendRequestTyped(tLMethod, null, new yf7(this, lq2Var, (byte) 0), 64);
    }

    public final void z(long j, o2c o2cVar, p3c p3cVar, p3c p3cVar2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, r45 r45Var) {
        o2c o2cVar2;
        TLMethod<?> tLMethod;
        if (o2cVar != null) {
            o2cVar2 = o2cVar;
        } else if (p3cVar == null && p3cVar2 == null && videoSize == null) {
            o2cVar2 = new TLObject();
        } else {
            ?? tLObject = new TLObject();
            if (p3cVar != null) {
                tLObject.file = p3cVar;
                tLObject.flags |= 1;
            }
            if (p3cVar2 != null) {
                tLObject.video = p3cVar2;
                int i = tLObject.flags;
                tLObject.video_start_ts = d;
                tLObject.flags = i | 6;
            }
            if (videoSize != null) {
                tLObject.video_emoji_markup = videoSize;
                tLObject.flags |= 8;
            }
            o2cVar2 = tLObject;
        }
        if (pe2.S(this.currentAccount, j)) {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.channel = j1(j);
            tLMethod2.photo = o2cVar2;
            tLMethod = tLMethod2;
        } else {
            ?? tLMethod3 = new TLMethod();
            tLMethod3.chat_id = j;
            tLMethod3.photo = o2cVar2;
            tLMethod = tLMethod3;
        }
        getConnectionsManager().sendRequest(tLMethod, new fe7(this, o2cVar, fileLocation, fileLocation2, str, j, r45Var), 64);
    }

    public final void z1(final long j, final long j2, final int i, final boolean z, final ov2 ov2Var) {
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
                throw new UnsupportedOperationException("Method not decompiled: defpackage.xf7.run():void");
            }
        });
    }

    public final boolean z2(long j) {
        if (j < 0) {
            tub O0 = O0(Long.valueOf(-j));
            if (O0 != null && O0.forum) {
                return true;
            }
            return false;
        }
        return n6f.w(b2(Long.valueOf(j)));
    }

    public final void z3(long j) {
        SharedPreferences.Editor edit = this.c4.edit();
        edit.putBoolean("dialog_bar_replied" + j, true).apply();
        nm.h3(new fh7(this, j, (byte) 8));
    }

    public final void z4(ni7 ni7Var) {
        this.L0.remove(ni7Var);
        this.O0.remove(ni7Var.a);
        Integer valueOf = Integer.valueOf(ni7Var.a);
        HashSet hashSet = this.u4;
        if (hashSet.remove(valueOf)) {
            R4();
        }
        if (hashSet.contains(0)) {
            o5(null);
        }
        getNotificationCenter().k(yv7.P2, new Object[0]);
    }

    public final void z5(long j, boolean z) {
        ?? tLMethod = new TLMethod();
        tLMethod.community = j1(j);
        tLMethod.collapsed = z;
        tub O0 = O0(Long.valueOf(j));
        if (O0 != null) {
            O0.collapsed_in_dialogs = z;
            h4(O0, true);
            o5(null);
            getNotificationCenter().k(yv7.c6, Long.valueOf(j), Boolean.valueOf(z));
            getNotificationCenter().k(yv7.r, new Object[0]);
        }
        getConnectionsManager().sendRequestTypedAndProcessUpdates(tLMethod, new lc((byte) 0), new lr0((byte) 2));
    }
}
