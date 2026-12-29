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
public final class mk7 extends ph0 implements ax7 {
    public static final int A5 = 1050111;
    public static final int B5 = 31;
    public static volatile mk7[] C5 = new mk7[4];
    public static final Object[] D5 = new Object[4];
    public static volatile long y5;
    public static volatile long z5;
    public final sp6 A0;
    public final sp6 A1;
    public String A2;
    public Set A3;
    public final fg7 A4;
    public boolean B0;
    public final HashMap B1;
    public String B2;
    public Set B3;
    public final wf6 B4;
    public final LongSparseIntArray C0;
    public final sp6 C1;
    public boolean C2;
    public nlc C3;
    public b81 C4;
    public int D0;
    public final HashMap D1;
    public int D2;
    public ArrayList D3;
    public int D4;
    public boolean E0;
    public final sp6 E1;
    public int E2;
    public HashSet E3;
    public int E4;
    public final sp6 F0;
    public final HashMap F1;
    public final ln6 F2;
    public String F3;
    public final ze7 F4;
    public final sp6 G0;
    public final sp6 G1;
    public final ze7 G2;
    public HashMap G3;
    public final ze7 G4;
    public final ArrayList H;
    public int H0;
    public final sp6 H1;
    public long H2;
    public HashMap H3;
    public final sp6 H4;
    public final ArrayList I;
    public long I0;
    public final sp6 I1;
    public int I2;
    public boolean I3;
    public final sp6 I4;
    public final ArrayList J;
    public final SparseIntArray J0;
    public final sp6 J1;
    public byte J2;
    public boolean J3;
    public long J4;
    public final ArrayList K;
    public final SparseIntArray K0;
    public final sp6 K1;
    public boolean K2;
    public l01 K3;
    public final Set K4;
    public final ArrayList L;
    public ArrayList L0;
    public final sp6 L1;
    public String L2;
    public l01 L3;
    public final boolean L4;
    public final ArrayList M;
    public ArrayList M0;
    public final sp6 M1;
    public final sp6 M2;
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
    public final sp6 O1;
    public String O2;
    public int O3;
    public ArrayList O4;
    public final ArrayList P;
    public boolean P0;
    public final ArrayList P1;
    public tle P2;
    public Set P3;
    public final LongSparseIntArray P4;
    public final sj7[] Q;
    public boolean Q0;
    public final HashMap Q1;
    public eaf Q2;
    public Set Q3;
    public final LongSparseIntArray Q4;
    public int R;
    public final ArrayList R0;
    public boolean R1;
    public final jj7 R2;
    public long R3;
    public final LongSparseIntArray R4;
    public boolean S;
    public final sp6 S0;
    public int S1;
    public String S2;
    public Set S3;
    public final sp6 S4;
    public final SparseArray T;
    public final LongSparseLongArray T0;
    public sp6 T1;
    public int T2;
    public long T3;
    public final HashSet T4;
    public final ConcurrentHashMap U;
    public final LongSparseIntArray U0;
    public sp6 U1;
    public final byte U2;
    public Long U3;
    public boolean U4;
    public final ConcurrentHashMap V;
    public final sp6 V0;
    public ei7 V1;
    public int V2;
    public boolean V3;
    public s2c V4;
    public final sp6 W;
    public final sp6 W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public HashMap W4;
    public final sp6 X;
    public final sp6 X0;
    public final SparseIntArray X1;
    public int X2;
    public String X3;
    public HashSet X4;
    public final sp6 Y;
    public final sp6 Y0;
    public final SparseBooleanArray Y1;
    public int Y2;
    public HashSet Y3;
    public sp6 Y4;
    public final LongSparseIntArray Z;
    public final sp6 Z0;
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
    public final sp6 b5;
    public final ConcurrentHashMap c;
    public sp6 c0;
    public final ArrayList c1;
    public boolean c2;
    public final int c3;
    public final SharedPreferences c4;
    public final HashSet c5;
    public final ConcurrentHashMap d;
    public sp6 d0;
    public long d1;
    public boolean d2;
    public final int d3;
    public final SharedPreferences d4;
    public final ze7 d5;
    public final ConcurrentHashMap e;
    public final sp6[] e0;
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
    public wcd f5;
    public final LongSparseIntArray g0;
    public final sp6 g1;
    public boolean g2;
    public int g3;
    public int g4;
    public final lj7 g5;
    public final HashMap h;
    public int h0;
    public final sp6 h1;
    public boolean h2;
    public int h3;
    public fw2 h4;
    public boolean h5;
    public final SparseArray i0;
    public final sp6 i1;
    public long i2;
    public final int i3;
    public long i4;
    public ArrayList i5;
    public xfb j0;
    public final sp6 j1;
    public boolean j2;
    public final int j3;
    public long j4;
    public long j5;
    public n3a k0;
    public VoIPDebugToSend k1;
    public ofd k2;
    public int k3;
    public ze7 k4;
    public z5d k5;
    public o7f l0;
    public final sp6 l1;
    public ydd l2;
    public int l3;
    public final ConcurrentHashMap l4;
    public boolean l5;
    public boolean m0;
    public final HashSet m1;
    public final SparseIntArray m2;
    public int m3;
    public final wwe m4;
    public final HashSet m5;
    public final ArrayList n;
    public li1 n0;
    public final LongSparseLongArray n1;
    public ArrayList n2;
    public String n3;
    public final q71 n4;
    public final HashSet n5;
    public boolean o0;
    public final ConcurrentHashMap o1;
    public d5d o2;
    public int o3;
    public final x3f o4;
    public final ze7 o5;
    public final sp6 p0;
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
    public final sp6 r;
    public final ArrayList r0;
    public final HashSet r1;
    public int r2;
    public boolean r3;
    public final ss r4;
    public gk7 r5;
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
    public ded u5;
    public final LongSparseIntArray v0;
    public final sp6 v1;
    public g0c v2;
    public String v3;
    public final HashMap v4;
    public final ei7 v5;
    public final SparseArray w;
    public final sp6 w0;
    public final LongSparseIntArray w1;
    public boolean w2;
    public String w3;
    public final ArrayList w4;
    public p7d w5;
    public final sp6 x;
    public final LongSparseIntArray x0;
    public final SparseIntArray x1;
    public long x2;
    public int x3;
    public sj7 x4;
    public final mj7 x5;
    public final ArrayList y;
    public final sp6 y0;
    public final sp6 y1;
    public int y2;
    public String y3;
    public final fg7 y4;
    public final sp6 z0;
    public final sp6 z1;
    public String z2;
    public String z3;
    public final fg7 z4;

    static {
        for (int i = 0; i < 4; i++) {
            D5[i] = new Object();
        }
    }

    public mk7(int i) {
        super(i);
        SharedPreferences l;
        int[] a;
        this.b = new ConcurrentHashMap(100, 1.0f, 2);
        this.c = new ConcurrentHashMap(10, 1.0f, 2);
        this.d = new ConcurrentHashMap(100, 1.0f, 3);
        this.e = new ConcurrentHashMap(100, 1.0f, 2);
        this.f = new ConcurrentHashMap(3, 1.0f, 2);
        this.h = new HashMap();
        this.n = new ArrayList();
        this.r = new sp6();
        this.s = new ArrayList();
        this.w = new SparseArray();
        this.x = new sp6();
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
        this.Q = new sj7[2];
        this.R = Integer.MAX_VALUE;
        this.T = new SparseArray();
        this.U = new ConcurrentHashMap(100, 1.0f, 2);
        this.V = new ConcurrentHashMap(100, 1.0f, 2);
        this.W = new sp6();
        this.X = new sp6();
        this.Y = new sp6();
        this.Z = new LongSparseIntArray();
        this.a0 = new SparseArray();
        this.b0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.c0 = new sp6();
        this.d0 = new sp6();
        this.e0 = new sp6[12];
        this.f0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.g0 = new LongSparseIntArray();
        this.i0 = new SparseArray();
        this.p0 = new sp6();
        this.q0 = new ArrayList();
        this.r0 = new ArrayList();
        this.s0 = new ArrayList();
        this.t0 = new ArrayList();
        this.u0 = new ArrayList();
        this.v0 = new LongSparseIntArray();
        this.w0 = new sp6();
        this.x0 = new LongSparseIntArray();
        this.y0 = new sp6();
        this.z0 = new sp6();
        this.A0 = new sp6();
        this.B0 = false;
        this.C0 = new LongSparseIntArray();
        this.D0 = -1;
        this.F0 = new sp6();
        this.G0 = new sp6();
        this.J0 = new SparseIntArray();
        this.K0 = new SparseIntArray();
        this.L0 = new ArrayList();
        this.M0 = null;
        this.N0 = new ArrayList();
        this.O0 = new SparseArray();
        this.R0 = new ArrayList();
        this.S0 = new sp6();
        this.T0 = new LongSparseLongArray();
        this.U0 = new LongSparseIntArray();
        this.V0 = new sp6();
        this.W0 = new sp6();
        this.X0 = new sp6();
        this.Y0 = new sp6();
        this.Z0 = new sp6();
        this.a1 = new ArrayList();
        this.b1 = new ArrayList();
        this.c1 = new ArrayList();
        this.g1 = new sp6();
        this.h1 = new sp6();
        this.i1 = new sp6();
        this.j1 = new sp6();
        this.l1 = new sp6();
        this.m1 = new HashSet();
        this.n1 = new LongSparseLongArray();
        this.o1 = new ConcurrentHashMap();
        this.p1 = ConnectionsManager.generateClassGuid();
        this.q1 = new HashSet();
        this.r1 = new HashSet();
        this.s1 = new HashSet();
        this.t1 = new HashSet();
        this.u1 = new LongSparseLongArray();
        this.v1 = new sp6();
        this.w1 = new LongSparseIntArray();
        this.x1 = new SparseIntArray();
        this.y1 = new sp6();
        this.z1 = new sp6();
        this.A1 = new sp6();
        this.B1 = new HashMap();
        this.C1 = new sp6();
        this.D1 = new HashMap();
        this.E1 = new sp6();
        this.F1 = new HashMap();
        this.G1 = new sp6();
        this.H1 = new sp6();
        this.I1 = new sp6();
        this.J1 = new sp6();
        this.K1 = new sp6();
        this.L1 = new sp6();
        this.M1 = new sp6();
        this.N1 = new ArrayList();
        this.O1 = new sp6();
        this.P1 = new ArrayList();
        this.Q1 = new HashMap();
        this.X1 = new SparseIntArray();
        this.Y1 = new SparseBooleanArray();
        this.Z1 = new SparseBooleanArray();
        this.a2 = new SparseBooleanArray();
        this.e2 = true;
        this.m2 = new SparseIntArray();
        this.n2 = new ArrayList();
        this.F2 = new ln6((byte) 7);
        this.G2 = new ze7(this, (byte) 9);
        this.M2 = new sp6();
        this.N2 = new HashMap();
        this.R2 = new jj7(this);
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
        this.y4 = new fg7(this, (byte) 0);
        this.z4 = new fg7(this, (byte) 1);
        this.A4 = new fg7(this, (byte) 2);
        this.B4 = new wf6(this, (byte) 20);
        this.F4 = new ze7(this, (byte) 12);
        this.G4 = new ze7(this, (byte) 16);
        this.H4 = new sp6();
        this.I4 = new sp6();
        this.K4 = DesugarCollections.synchronizedSet(new HashSet());
        this.L4 = true;
        this.M4 = (byte) 2;
        this.N4 = (byte) 3;
        this.O4 = new ArrayList();
        this.P4 = new LongSparseIntArray();
        this.Q4 = new LongSparseIntArray();
        this.R4 = new LongSparseIntArray();
        this.S4 = new sp6();
        this.T4 = new HashSet();
        this.b5 = new sp6();
        this.c5 = new HashSet();
        this.d5 = new ze7(this, (byte) 17);
        this.g5 = new lj7(this);
        this.m5 = new HashSet();
        this.n5 = new HashSet();
        this.o5 = new ze7(this, (byte) 18);
        this.p5 = new LongSparseArray();
        this.q5 = new HashMap();
        this.v5 = new ei7(this, (byte) 13);
        this.x5 = new mj7(this);
        zt5.z();
        getMessagesStorage();
        getLocationController();
        nm.h3(new ei7(this, (byte) 18));
        h();
        if (this.currentAccount == 0) {
            this.c4 = a.b.getSharedPreferences("Notifications", 0);
            l = a.b.getSharedPreferences("mainconfig", 0);
            this.d4 = l;
            this.e4 = a.b.getSharedPreferences("emoji", 0);
        } else {
            this.c4 = oq1.l(new StringBuilder("Notifications"), this.currentAccount, a.b, 0);
            l = oq1.l(new StringBuilder("mainconfig"), this.currentAccount, a.b, 0);
            this.d4 = l;
            this.e4 = oq1.l(new StringBuilder("emoji"), this.currentAccount, a.b, 0);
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
        boolean z = ConnectionsManager.native_isTestBackend(this.currentAccount) != 0;
        this.Y3 = (HashSet) Collection.EL.stream(this.d4.getStringSet("whitelistedBots", new HashSet())).map(new v10((byte) 14)).collect(Collectors.toCollection(new ln1((byte) 1)));
        String string2 = this.d4.getString("starsGroupcallMessageLimits", null);
        if (string2 != null && string2.length() != 0) {
            try {
                a = DesugarArrays.stream(string2.split(",")).mapToInt(new tn((byte) 8)).toArray();
            } catch (Exception e) {
                ug4.g(e, true);
                a = tm5.a();
            }
        } else {
            a = tm5.a();
        }
        this.Z3 = a;
        this.X3 = this.d4.getString("storiesPosting", "enabled");
        this.K3 = l01.e(0, this.d4.getString("peerColors", ""));
        this.L3 = l01.e(1, this.d4.getString("profilePeerColors", ""));
        SharedPreferences sharedPreferences = this.d4;
        boolean z2 = z21.a;
        int i2 = sharedPreferences.getInt("transcribeAudioTrialWeeklyNumber", 0);
        this.M3 = i2;
        this.O3 = this.d4.getInt("transcribeAudioTrialCurrentNumber", i2);
        this.N3 = this.d4.getInt("transcribeAudioTrialCooldownUntil", 0);
        this.W3 = this.d4.getBoolean("storyQualityFull", true);
        this.V3 = this.d4.getBoolean("savedViewAsChats", false);
        this.s4 = this.d4.getBoolean("folderTags", false);
        this.P3 = this.d4.getStringSet("webAppAllowedProtocols", new HashSet(Arrays.asList("http", "https")));
        this.Q3 = this.d4.getStringSet("ignoreRestrictionReasons", new HashSet(Arrays.asList(new String[0])));
        this.S3 = this.d4.getStringSet("starrefStartParamPrefixes", new HashSet(Arrays.asList("_tgr_")));
        this.T3 = this.d4.getLong("paidReactionsAnonymousTime", 0L);
        this.a4 = DesugarArrays.stream(this.d4.getString("tonStakediceStakeSuggestedAmounts", "100000000,1000000000,2000000000,5000000000,10000000000,20000000000").split(",")).mapToLong(new pf((byte) 1)).toArray();
        this.b4 = (int[][]) DesugarArrays.stream(this.d4.getString("stargiftsCraftAttributesPermilles", "90,,80,200,,70,190,460,,60,180,450,1000").split(",,")).map(new v10((byte) 11)).toArray(new ue7((byte) 0));
        ss ssVar = this.r4;
        SharedPreferences sharedPreferences2 = this.d4;
        ssVar.getClass();
        String[] strArr = ss.Y3;
        int i3 = 0;
        SharedPreferences.Editor editor = null;
        for (int i4 = 5; i3 < i4; i4 = 5) {
            String str2 = strArr[i3];
            if (sharedPreferences2.contains(str2)) {
                SharedPreferences.Editor edit = editor == null ? sharedPreferences2.edit() : editor;
                edit.remove(str2);
                editor = edit;
            }
            i3++;
        }
        if (editor != null) {
            editor.apply();
        }
        for (bu2 bu2Var : ((HashMap) ssVar.a.b).values()) {
            bu2Var.d(sharedPreferences2);
        }
        this.r4.T0.a(new ze7(this, (byte) 0));
        this.r4.L1.a(new ze7(this, (byte) 1));
        ze7 ze7Var = new ze7(this, (byte) 7);
        this.r4.Q3.a(ze7Var);
        this.r4.R3.a(ze7Var);
        this.r4.S3.a(new ln6((byte) 6));
        this.r4.J0.a(new ze7(this, (byte) 11));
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
        nm.h3(new ze7(this, (byte) 8));
        z21.h = this.d4.getString("googleAuthClientId", z21.h);
        if (this.d4.contains("dcDomainName2")) {
            this.w3 = this.d4.getString("dcDomainName2", "apv3.stel.com");
        } else {
            this.w3 = z ? "tapv3.stel.com" : "apv3.stel.com";
        }
        if (this.d4.contains("webFileDatacenterId")) {
            this.x3 = this.d4.getInt("webFileDatacenterId", 4);
        } else {
            this.x3 = z ? 2 : 4;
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
            this.G3.put("🎯", new wj7(62, 6));
        } else {
            try {
                byte[] decode = Base64.decode(string5, 0);
                if (decode != null) {
                    SerializedData serializedData = new SerializedData(decode);
                    int readInt32 = serializedData.readInt32(true);
                    for (int i7 = 0; i7 < readInt32; i7++) {
                        this.G3.put(serializedData.readString(true), new wj7(serializedData.readInt32(true), serializedData.readInt32(true)));
                    }
                    serializedData.cleanup();
                }
            } catch (Exception e2) {
                ug4.g(e2, true);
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
                ug4.g(e3, true);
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
                ug4.g(e4, true);
            }
        }
        nm.i3(new ze7(this, (byte) 12), 2000L);
        nm.i3(new ei7(this, (byte) 13), 2000L);
        nm.i3(new ze7(this, (byte) 13), 400L);
        ?? ph0Var = new ph0(i);
        ph0Var.a = new sp6();
        ph0Var.b = new sp6();
        ph0Var.c = new LongSparseIntArray();
        ph0Var.d = new LongSparseIntArray();
        ph0Var.e = new sp6();
        ph0Var.f = new sp6();
        ph0Var.h = new LongSparseLongArray();
        ph0Var.n = new LongSparseIntArray();
        new LongSparseIntArray();
        ph0Var.r = new LongSparseIntArray();
        ph0Var.s = new sp6();
        this.m4 = ph0Var;
        this.n4 = new q71(i);
        this.o4 = new x3f(this);
        Utilities.e.b(new ze7(this, (byte) 14));
    }

    public static ArrayList A0(y1d y1dVar, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (y1dVar != null) {
            if (cls.isInstance(y1dVar.update)) {
                rvc rvcVar = y1dVar.update;
                y1dVar.update = null;
                arrayList.add((rvc) cls.cast(rvcVar));
            }
            if (y1dVar.updates != null) {
                int i = 0;
                while (i < y1dVar.updates.size()) {
                    if (cls.isInstance(y1dVar.updates.get(i))) {
                        arrayList.add((rvc) cls.cast(y1dVar.updates.remove(i)));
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

    public static int H3(ArrayList arrayList) {
        TLRPC.Message message;
        int i;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; arrayList != null && i3 < arrayList.size(); i3++) {
            dc7 dc7Var = (dc7) arrayList.get(i3);
            if (dc7Var != null && (message = dc7Var.k) != null && (i = message.date) > i2) {
                i2 = i;
            }
        }
        return i2;
    }

    public static boolean J2(k2d k2dVar) {
        if (k2dVar != null && k2dVar.premium && !O2(k2dVar)) {
            return true;
        }
        return false;
    }

    public static boolean O2(k2d k2dVar) {
        if (k2dVar != null) {
            if (!k2dVar.support) {
                long j = k2dVar.id;
                if (j == 777000 || j == 333000 || j == 4240000 || j == 4244000 || j == 4245000 || j == 4246000 || j == 410000 || j == 420000 || j == 431000 || j == 431415000 || j == 434000 || j == 4243000 || j == 439000 || j == 449000 || j == 450000 || j == 452000 || j == 454000 || j == 4254000 || j == 455000 || j == 460000 || j == 470000 || j == 479000 || j == 796000 || j == 482000 || j == 490000 || j == 496000 || j == 497000 || j == 498000 || j == 4298000) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static boolean S2(l2d l2dVar) {
        if (l2dVar != null) {
            if (!l2dVar.noforwards_peer_enabled && !l2dVar.noforwards_my_enabled) {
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

    public static long W1(rvc rvcVar) {
        if (rvcVar instanceof wyc) {
            return ((wyc) rvcVar).message.peer_id.channel_id;
        }
        if (rvcVar instanceof mxc) {
            return ((mxc) rvcVar).message.peer_id.channel_id;
        }
        if (rvcVar instanceof a0d) {
            return ((a0d) rvcVar).channel_id;
        }
        if (rvcVar instanceof gwc) {
            return ((gwc) rvcVar).channel_id;
        }
        if (rvcVar instanceof fwc) {
            return ((fwc) rvcVar).channel_id;
        }
        if (rvcVar instanceof jwc) {
            return ((jwc) rvcVar).channel_id;
        }
        if (rvcVar instanceof iwc) {
            return ((iwc) rvcVar).channel_id;
        }
        if (rvcVar instanceof ewc) {
            return ((ewc) rvcVar).channel_id;
        }
        if (rvcVar instanceof dwc) {
            return ((dwc) rvcVar).channel_id;
        }
        if (rvcVar instanceof mwc) {
            return ((mwc) rvcVar).channel_id;
        }
        if (rvcVar instanceof ywc) {
            return ((ywc) rvcVar).channel_id;
        }
        if (rvcVar instanceof cxc) {
            return ((cxc) rvcVar).peer.channel_id;
        }
        if (rvcVar instanceof zzc) {
            return ((zzc) rvcVar).channel_id;
        }
        if (rvcVar instanceof qzc) {
            return ((qzc) rvcVar).peer.channel_id;
        }
        if (rvcVar instanceof rzc) {
            return ((rzc) rvcVar).peer.channel_id;
        }
        if (rvcVar instanceof xzc) {
            return ((xzc) rvcVar).channel_id;
        }
        if (rvcVar instanceof yzc) {
            return ((yzc) rvcVar).channel_id;
        }
        if (rvcVar instanceof kwc) {
            return ((kwc) rvcVar).channel_id;
        }
        if (rvcVar instanceof ozc) {
            return ((ozc) rvcVar).channel_id;
        }
        if (rvcVar instanceof lwc) {
            return ((lwc) rvcVar).channel_id;
        }
        if (z21.a) {
            ug4.d("trying to get unknown update channel_id for " + rvcVar);
            return 0L;
        }
        return 0L;
    }

    public static int X1(rvc rvcVar) {
        if (rvcVar instanceof bxc) {
            return ((bxc) rvcVar).pts;
        }
        if (rvcVar instanceof cxc) {
            return ((cxc) rvcVar).pts;
        }
        if (rvcVar instanceof wyc) {
            return ((wyc) rvcVar).pts;
        }
        if (rvcVar instanceof f0d) {
            return ((f0d) rvcVar).pts;
        }
        if (rvcVar instanceof zyc) {
            return ((zyc) rvcVar).pts;
        }
        if (rvcVar instanceof pxc) {
            return ((pxc) rvcVar).pts;
        }
        if (rvcVar instanceof w1d) {
            return ((w1d) rvcVar).pts;
        }
        if (rvcVar instanceof e0d) {
            return ((e0d) rvcVar).pts;
        }
        if (rvcVar instanceof mwc) {
            return ((mwc) rvcVar).pts;
        }
        if (rvcVar instanceof ywc) {
            return ((ywc) rvcVar).pts;
        }
        if (rvcVar instanceof mxc) {
            return ((mxc) rvcVar).pts;
        }
        if (rvcVar instanceof g0d) {
            return ((g0d) rvcVar).pts;
        }
        if (rvcVar instanceof jwc) {
            return ((jwc) rvcVar).pts;
        }
        if (rvcVar instanceof xxc) {
            return ((xxc) rvcVar).pts;
        }
        if (rvcVar instanceof ozc) {
            return ((ozc) rvcVar).pts;
        }
        if (rvcVar instanceof szc) {
            return ((szc) rvcVar).pts;
        }
        if (rvcVar instanceof ryc) {
            return ((ryc) rvcVar).pts;
        }
        return 0;
    }

    public static String X2(int[] iArr) {
        return (String) DesugarArrays.stream(iArr).mapToObj(new ue7((byte) 1)).collect(Collectors.joining(","));
    }

    public static int Y1(rvc rvcVar) {
        if (rvcVar instanceof bxc) {
            return ((bxc) rvcVar).pts_count;
        }
        if (rvcVar instanceof cxc) {
            return ((cxc) rvcVar).pts_count;
        }
        if (rvcVar instanceof wyc) {
            return ((wyc) rvcVar).pts_count;
        }
        if (rvcVar instanceof f0d) {
            return ((f0d) rvcVar).pts_count;
        }
        if (rvcVar instanceof zyc) {
            return ((zyc) rvcVar).pts_count;
        }
        if (rvcVar instanceof pxc) {
            return ((pxc) rvcVar).pts_count;
        }
        if (rvcVar instanceof w1d) {
            return ((w1d) rvcVar).pts_count;
        }
        if (rvcVar instanceof e0d) {
            return ((e0d) rvcVar).pts_count;
        }
        if (rvcVar instanceof mwc) {
            return ((mwc) rvcVar).pts_count;
        }
        if (rvcVar instanceof ywc) {
            return ((ywc) rvcVar).pts_count;
        }
        if (rvcVar instanceof mxc) {
            return ((mxc) rvcVar).pts_count;
        }
        if (rvcVar instanceof g0d) {
            return ((g0d) rvcVar).pts_count;
        }
        if (rvcVar instanceof xxc) {
            return ((xxc) rvcVar).pts_count;
        }
        if (rvcVar instanceof ozc) {
            return ((ozc) rvcVar).pts_count;
        }
        if (rvcVar instanceof szc) {
            return ((szc) rvcVar).pts_count;
        }
        if (rvcVar instanceof ryc) {
            return ((ryc) rvcVar).pts_count;
        }
        return 0;
    }

    public static int Z1(rvc rvcVar) {
        if ((rvcVar instanceof zyc) || (rvcVar instanceof g0d) || (rvcVar instanceof e0d) || (rvcVar instanceof f0d) || (rvcVar instanceof bxc) || (rvcVar instanceof w1d) || (rvcVar instanceof pxc) || (rvcVar instanceof xxc) || (rvcVar instanceof szc) || (rvcVar instanceof ryc)) {
            return 0;
        }
        if (rvcVar instanceof xyc) {
            return 1;
        }
        if ((rvcVar instanceof wyc) || (rvcVar instanceof ywc) || (rvcVar instanceof mxc) || (rvcVar instanceof mwc) || (rvcVar instanceof ozc)) {
            return 2;
        }
        if (rvcVar instanceof cxc) {
            if (!(((cxc) rvcVar).peer instanceof hlc)) {
                return 0;
            }
            return 2;
        }
        return 3;
    }

    public static String d2(k2d k2dVar) {
        String str = k2dVar.first_name;
        if (str != null && str.length() > 0) {
            return nm.E2(k2dVar.first_name);
        }
        String str2 = k2dVar.last_name;
        if (str2 != null && str2.length() > 0) {
            return nm.E2(k2dVar.last_name);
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

    public static o4d h2(tle tleVar) {
        ?? tLObject = new TLObject();
        tLObject.blur = tleVar.i;
        tLObject.motion = tleVar.j;
        int i = tleVar.d;
        if (i != 0) {
            tLObject.background_color = i & 16777215;
            int i2 = tLObject.flags;
            tLObject.intensity = (int) (tleVar.k * 100.0f);
            tLObject.flags = i2 | 9;
        } else {
            float f = tleVar.k;
            if (f > 0.0f) {
                tLObject.intensity = (int) (f * 100.0f);
                tLObject.flags |= 8;
            }
        }
        int i3 = tleVar.e;
        if (i3 != 0) {
            tLObject.second_background_color = i3 & 16777215;
            tLObject.rotation = nm.u1(tleVar.h, true);
            tLObject.flags |= 16;
        }
        int i4 = tleVar.f;
        if (i4 != 0) {
            tLObject.third_background_color = i4 & 16777215;
            tLObject.flags |= 32;
        }
        int i5 = tleVar.g;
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
            String lowerCase2 = ((c5d) arrayList.get(i)).domain.toLowerCase();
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

    public static y4c k1(bxb bxbVar) {
        if (qe2.T(bxbVar)) {
            if (bxbVar.access_hash == 0 && bxbVar.fromMessageDialogId != 0 && bxbVar.fromMessageId != 0) {
                ?? tLObject = new TLObject();
                tLObject.channel_id = bxbVar.id;
                tLObject.peer = w1(t9f.w0).n1(bxbVar.fromMessageDialogId);
                tLObject.msg_id = bxbVar.fromMessageId;
                return tLObject;
            }
            ?? tLObject2 = new TLObject();
            tLObject2.channel_id = bxbVar.id;
            tLObject2.access_hash = bxbVar.access_hash;
            return tLObject2;
        }
        return new TLObject();
    }

    public static void k5(String str, e eVar) {
        if (eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getParentActivity());
            String M0 = fj6.M0(2131751377, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            HashMap hashMap = new HashMap();
            int i = yle.F5;
            hashMap.put("info1", Integer.valueOf(eVar.getThemedColor(i)));
            hashMap.put("info2", Integer.valueOf(eVar.getThemedColor(i)));
            alertDialog$Builder.l(2131624128, 52, eVar.getThemedColor(i), hashMap);
            zeVar.a0 = true;
            alertDialog$Builder.j(fj6.M0(2131751964, null), null);
            zeVar.X = str;
            eVar.showDialog(zeVar);
        }
    }

    public static void l0(ArrayList arrayList, c5d c5dVar) {
        boolean z;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            c5d c5dVar2 = (c5d) arrayList.get(i);
            if (c5dVar2 == c5dVar) {
                z = true;
            } else if (c5dVar2 != null && c5dVar != null) {
                z = TextUtils.equals(c5dVar2.domain.toLowerCase(), c5dVar.domain.toLowerCase());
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

    public static s7c l1(int i) {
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

    public static g8c o1(bxb bxbVar) {
        if (qe2.T(bxbVar)) {
            if (bxbVar != null && bxbVar.access_hash == 0 && bxbVar.fromMessageDialogId != 0 && bxbVar.fromMessageId != 0) {
                ?? tLObject = new TLObject();
                tLObject.channel_id = bxbVar.id;
                tLObject.peer = w1(t9f.w0).n1(bxbVar.fromMessageDialogId);
                tLObject.msg_id = bxbVar.fromMessageId;
                return tLObject;
            }
            ?? tLObject2 = new TLObject();
            tLObject2.channel_id = bxbVar.id;
            tLObject2.access_hash = bxbVar.access_hash;
            return tLObject2;
        }
        ?? tLObject3 = new TLObject();
        tLObject3.chat_id = bxbVar.id;
        return tLObject3;
    }

    public static TLRPC.TL_emojiStatusCollectible q0(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = new TLRPC.TL_emojiStatusCollectible();
        tL_emojiStatusCollectible.collectible_id = tL_starGiftUnique.id;
        lsc lscVar = (lsc) h7b.i(tL_starGiftUnique.attributes, lsc.class);
        jsc jscVar = (jsc) h7b.i(tL_starGiftUnique.attributes, jsc.class);
        psc pscVar = (psc) h7b.i(tL_starGiftUnique.attributes, psc.class);
        tL_emojiStatusCollectible.title = tL_starGiftUnique.title + " #" + tL_starGiftUnique.num;
        if (lscVar != null) {
            tL_emojiStatusCollectible.document_id = lscVar.document.id;
        }
        if (pscVar != null) {
            tL_emojiStatusCollectible.pattern_document_id = pscVar.document.id;
        }
        if (jscVar != null) {
            tL_emojiStatusCollectible.center_color = jscVar.center_color;
            tL_emojiStatusCollectible.edge_color = jscVar.edge_color;
            tL_emojiStatusCollectible.text_color = jscVar.text_color;
            tL_emojiStatusCollectible.pattern_color = jscVar.pattern_color;
        }
        return tL_emojiStatusCollectible;
    }

    public static g8c q1(k2d k2dVar) {
        if (k2dVar != null && k2dVar.access_hash == 0 && k2dVar.fromMessageDialogId != 0 && k2dVar.fromMessageId != 0) {
            ?? tLObject = new TLObject();
            tLObject.user_id = k2dVar.id;
            tLObject.peer = w1(t9f.w0).n1(k2dVar.fromMessageDialogId);
            tLObject.msg_id = k2dVar.fromMessageId;
            return tLObject;
        }
        ?? tLObject2 = new TLObject();
        tLObject2.user_id = k2dVar.id;
        tLObject2.access_hash = k2dVar.access_hash;
        return tLObject2;
    }

    public static g8c r1(TLObject tLObject) {
        if (tLObject instanceof k2d) {
            return q1((k2d) tLObject);
        }
        if (tLObject instanceof bxb) {
            return o1((bxb) tLObject);
        }
        return null;
    }

    public static TLRPC.InputMedia s5(TLRPC.MessageMedia messageMedia) {
        if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
            z5c z5cVar = new z5c((byte) 0);
            tL_inputMediaDocument.id = z5cVar;
            TLRPC.Document document = messageMedia.document;
            z5cVar.id = document.id;
            z5cVar.access_hash = document.access_hash;
            z5cVar.file_reference = document.file_reference;
            return tL_inputMediaDocument;
        } else if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
            TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
            w8c w8cVar = new w8c((byte) 0);
            tL_inputMediaPhoto.id = w8cVar;
            TLRPC.Photo photo = messageMedia.photo;
            w8cVar.id = photo.id;
            w8cVar.access_hash = photo.access_hash;
            w8cVar.file_reference = photo.file_reference;
            return tL_inputMediaPhoto;
        } else {
            return null;
        }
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
        if (tLObject instanceof k2d) {
            k2d k2dVar = (k2d) tLObject;
            if (k2dVar.access_hash == 0 && k2dVar.fromMessageDialogId == 0 && arrayList != null) {
                while (i < arrayList.size()) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                    if (gj3.n(message.from_id) == k2dVar.id) {
                        k2dVar.fromMessageDialogId = j;
                        k2dVar.fromMessageId = message.id;
                        return;
                    }
                    i++;
                }
            }
        } else if (tLObject instanceof bxb) {
            bxb bxbVar = (bxb) tLObject;
            if (bxbVar.access_hash == 0 && bxbVar.fromMessageDialogId == 0 && arrayList != null) {
                while (i < arrayList.size()) {
                    TLRPC.Message message2 = (TLRPC.Message) arrayList.get(i);
                    if (gj3.n(message2.from_id) == (-bxbVar.id)) {
                        bxbVar.fromMessageDialogId = j;
                        bxbVar.fromMessageId = message2.id;
                        return;
                    }
                    i++;
                }
            }
        }
    }

    public static zbc v1(tle tleVar) {
        if (tleVar.l > 0) {
            ?? tLObject = new TLObject();
            tLObject.id = tleVar.l;
            tLObject.access_hash = tleVar.m;
            return tLObject;
        }
        ?? tLObject2 = new TLObject();
        tLObject2.slug = tleVar.c;
        return tLObject2;
    }

    public static mk7 w1(int i) {
        mk7 mk7Var;
        mk7 mk7Var2 = C5[i];
        if (mk7Var2 == null) {
            synchronized (D5[i]) {
                mk7Var = C5[i];
                if (mk7Var == null) {
                    mk7[] mk7VarArr = C5;
                    mk7 mk7Var3 = new mk7(i);
                    mk7VarArr[i] = mk7Var3;
                    mk7Var = mk7Var3;
                }
            }
            return mk7Var;
        }
        return mk7Var2;
    }

    public static ArrayList z0(y1d y1dVar, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (y1dVar != null) {
            if (cls.isInstance(y1dVar.update)) {
                arrayList.add((rvc) cls.cast(y1dVar.update));
            }
            if (y1dVar.updates != null) {
                for (int i = 0; i < y1dVar.updates.size(); i++) {
                    rvc rvcVar = y1dVar.updates.get(i);
                    if (cls.isInstance(rvcVar)) {
                        arrayList.add((rvc) cls.cast(rvcVar));
                    }
                }
            }
        }
        return arrayList;
    }

    public final void A(long j, String str, pp2 pp2Var) {
        TLMethod<?> tLMethod;
        if (qe2.S(this.currentAccount, j)) {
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
        getConnectionsManager().sendRequest(tLMethod, new se7(this, pp2Var, (byte) 1), 64);
    }

    public final boolean A2(dc7 dc7Var) {
        if (dc7Var != null && z2(dc7.E0(dc7Var.k))) {
            return true;
        }
        return false;
    }

    public final void A3(long j, int i, long j2) {
        TLRPC.EncryptedChat c1;
        if (j2 != 0 && j != 0) {
            if ((i > 0 || i == Integer.MIN_VALUE) && gj3.B(j) && (c1 = c1(Integer.valueOf((int) (j & 4294967295L)))) != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(j2));
                getSecretChatHelper().u(c1, arrayList, null);
                if (i > 0) {
                    int currentTime = getConnectionsManager().getCurrentTime();
                    cn7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new yk7(messagesStorage, c1.id, arrayList, 0, currentTime, currentTime));
                }
            }
        }
    }

    public final void A4(long j, String str) {
        if (!TextUtils.isEmpty(str)) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i == 0) {
                nlc nlcVar = this.C3;
                int i2 = ex7.u1;
                if (nlcVar != null && TextUtils.equals(str, nlcVar.suggestion)) {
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
            getConnectionsManager().sendRequest(tLMethod, new bg1((byte) 2));
        }
    }

    public final void A5(TLRPC.EmojiStatus emojiStatus, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        z5(0L, emojiStatus, tL_starGiftUnique, null);
    }

    public final void B() {
        if (!this.m0 && S1().h.isEmpty()) {
            y4(1);
        } else {
            boolean[] zArr = {false};
            r0(1, zArr);
            if (zArr[0]) {
                m5(null);
                getNotificationCenter().k(ex7.r, new Object[0]);
            }
        }
        getNotificationCenter().k(2, 0);
    }

    public final void B0() {
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.K();
        int i = messagesStorage.w;
        cn7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.K();
        int i2 = messagesStorage2.r;
        cn7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.K();
        int i3 = messagesStorage3.n;
        cn7 messagesStorage4 = getMessagesStorage();
        messagesStorage4.K();
        F4(true, i, i2, i3, messagesStorage4.s);
        dz7 notificationsController = getNotificationsController();
        notificationsController.getClass();
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        dz7.o0.b(new ry7(notificationsController, (byte) 7));
    }

    public final Long B1() {
        if (this.U3 == null && !this.l5) {
            this.l5 = true;
            getConnectionsManager().sendRequest(new r0e((byte) 3), null);
        }
        return this.U3;
    }

    public final boolean B2() {
        ss ssVar = this.r4;
        if (ssVar.p3.f() != 0 && ssVar.q3.f() != 0) {
            return true;
        }
        return false;
    }

    public final void B3(long r13, int r15, defpackage.y4c r16, int r17, long r18, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk7.B3(long, int, y4c, int, long, boolean):void");
    }

    public final void B4(af9 af9Var, String str) {
        int i;
        af9 af9Var2;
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
        sp6 sp6Var = this.Y4;
        if (sp6Var != null) {
            long j3 = 0;
            jgd jgdVar = (jgd) sp6Var.f(0L);
            if (jgdVar == null) {
                sp6 sp6Var2 = this.Y4;
                jgd jgdVar2 = new jgd();
                sp6Var2.k(0L, jgdVar2);
                jgdVar = jgdVar2;
            }
            int i7 = 0;
            int i8 = 0;
            while (true) {
                i = 1;
                if (i8 < jgdVar.tags.size()) {
                    uoc uocVar = jgdVar.tags.get(i8);
                    af9Var2 = af9Var;
                    if (af9Var2.f(uocVar.reaction)) {
                        boolean isEmpty = TextUtils.isEmpty(str);
                        String str3 = uocVar.title;
                        if (isEmpty) {
                            if (str3 != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            uocVar.flags &= -2;
                            uocVar.title = null;
                        } else {
                            z = !TextUtils.equals(str3, str);
                            uocVar.flags |= 1;
                            uocVar.title = str;
                        }
                        z2 = true;
                    } else {
                        i8++;
                    }
                } else {
                    af9Var2 = af9Var;
                    z = false;
                    z2 = false;
                    break;
                }
            }
            if (!z2) {
                ?? tLObject = new TLObject();
                tLObject.reaction = af9Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    tLObject.title = str;
                }
                tLObject.count = 1;
                jgdVar.tags.add(tLObject);
                z = true;
            }
            if (z) {
                ?? tLMethod = new TLMethod();
                tLMethod.reaction = af9Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    tLMethod.title = str;
                }
                getConnectionsManager().sendRequest(tLMethod, null);
                Collections.sort(jgdVar.tags, new wf6(this, (byte) 24));
                long j4 = 0;
                int i9 = 0;
                while (i9 < jgdVar.tags.size()) {
                    uoc uocVar2 = jgdVar.tags.get(i9);
                    if (uocVar2.count <= 0) {
                        j = j3;
                    } else {
                        TLRPC.Reaction reaction = uocVar2.reaction;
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
                                j2 = zz6.s(j5, j6);
                            } else {
                                throw new NumberFormatException("empty string");
                            }
                        } else {
                            long j7 = j4;
                            i2 = i;
                            if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                                j2 = zz6.s(j7, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                            } else {
                                j2 = j7;
                            }
                        }
                        if ((uocVar2.flags & i2) != 0 && (str2 = uocVar2.title) != null) {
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
                                j2 = zz6.s(j2, j8);
                            } else {
                                throw new NumberFormatException("empty string");
                            }
                        }
                        j4 = zz6.s(j2, uocVar2.count);
                    }
                    i9++;
                    j3 = j;
                    i7 = 0;
                    i = 1;
                }
                jgdVar.hash = j4;
                M4(j3, jgdVar);
                getNotificationCenter().k(ex7.n3, Long.valueOf(j3));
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
                nm.r(this.k4);
                this.j4 = j;
                this.i4 = longValue2;
                ze7 ze7Var = new ze7(this, (byte) 10);
                this.k4 = ze7Var;
                nm.i3(ze7Var, longValue2 * 1000);
                return;
            }
            return;
        }
        ze7 ze7Var2 = this.k4;
        if (ze7Var2 != null) {
            this.j4 = -1L;
            this.i4 = -1L;
            nm.r(ze7Var2);
        }
    }

    public final boolean C(Bundle bundle, e eVar, dc7 dc7Var, nr1 nr1Var) {
        k2d k2dVar;
        bxb bxbVar;
        String I1;
        ze zeVar;
        y1e y1eVar;
        if (eVar != null) {
            long j = bundle.getLong("user_id", 0L);
            long j2 = bundle.getLong("chat_id", 0L);
            int i = bundle.getInt("message_id", 0);
            if (j != 0) {
                k2dVar = b2(Long.valueOf(j));
                bxbVar = null;
            } else if (j2 != 0) {
                bxbVar = O0(Long.valueOf(j2));
                k2dVar = null;
            } else {
                k2dVar = null;
                bxbVar = null;
            }
            if (k2dVar != null || bxbVar != null) {
                if (bxbVar != null) {
                    I1 = I1(bxbVar.restriction_reason);
                } else {
                    I1 = I1(k2dVar.restriction_reason);
                }
                if (I1 != null) {
                    k5(I1, eVar);
                    return false;
                } else if (i != 0 && dc7Var != null && bxbVar != null && bxbVar.access_hash == 0) {
                    long E0 = dc7.E0(dc7Var.k);
                    if (!gj3.B(E0)) {
                        if (nr1Var != null) {
                            nr1Var.d();
                            zeVar = null;
                        } else {
                            zeVar = new ze(3, null, eVar.getParentActivity());
                        }
                        int i2 = (E0 > 0L ? 1 : (E0 == 0L ? 0 : -1));
                        if (i2 < 0) {
                            bxbVar = O0(Long.valueOf(-E0));
                        }
                        if (i2 <= 0 && qe2.T(bxbVar)) {
                            bxb O0 = O0(Long.valueOf(-E0));
                            std stdVar = new std();
                            stdVar.channel = k1(O0);
                            stdVar.id.add(l1(dc7Var.j1()));
                            y1eVar = stdVar;
                        } else {
                            y1e y1eVar2 = new y1e();
                            y1eVar2.id.add(l1(dc7Var.j1()));
                            y1eVar = y1eVar2;
                        }
                        int sendRequest = getConnectionsManager().sendRequest(y1eVar, new hp0(this, (Object) zeVar, (Object) nr1Var, (Object) eVar, (Object) bundle, (byte) 10));
                        if (zeVar != null) {
                            zeVar.setOnCancelListener(new wg(this, sendRequest, eVar, (byte) 2));
                            eVar.setVisibleDialog(zeVar);
                            zeVar.show();
                            return false;
                        }
                        nr1Var.b = new nb5(this, sendRequest, eVar, (byte) 14);
                        nr1Var.d();
                        return false;
                    }
                } else if (i != 0 && dc7Var != null && nr1Var != null) {
                    nr1Var.d();
                    nr1Var.b = s0(-j2, i, new cc7(nr1Var, eVar, bundle, (byte) 1));
                    return false;
                }
            }
        }
        return true;
    }

    public final void C0(long j, boolean z) {
        bxb O0 = O0(Long.valueOf(j));
        if (O0 != null && qe2.S(this.currentAccount, j)) {
            if ((!qe2.r0(O0) || z) && !O0.creator && !qe2.p0(O0)) {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.flags = 256;
                int i = getUserConfig().i();
                tL_messageService.id = i;
                tL_messageService.local_id = i;
                if ((O0 instanceof fzb) && !z) {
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
                aec aecVar = new aec();
                tL_messageService.action = aecVar;
                aecVar.users.add(Long.valueOf(getUserConfig().e()));
                getUserConfig().u(false);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(tL_messageService);
                arrayList.add(new dc7(this.currentAccount, tL_messageService, true, false));
                getMessagesStorage().p1(arrayList2, true, true, false, 0, false, 0, 0L);
                nm.h3(new cf7(this, j, arrayList, (byte) 4));
            }
        }
    }

    public final ukc C1(long j) {
        if (j < 0) {
            long j2 = -j;
            if (qe2.T(O0(Long.valueOf(j2)))) {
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

    public final void C3(dc7 dc7Var) {
        if (dc7Var.r1) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (dc7Var.k.mentioned) {
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ql7(messagesStorage, dc7Var.j1(), -dc7Var.k.peer_id.channel_id, dc7.E0(dc7Var.k), (byte) 0));
        }
        arrayList.add(Integer.valueOf(dc7Var.j1()));
        long E0 = dc7.E0(dc7Var.k);
        getMessagesStorage().X0(0, 0, E0, arrayList);
        getNotificationCenter().k(ex7.E0, Long.valueOf(E0), arrayList);
        int j1 = dc7Var.j1();
        TLRPC.Message message = dc7Var.k;
        if (j1 < 0) {
            A3(dc7.E0(message), Integer.MIN_VALUE, dc7Var.k.random_id);
        } else if (message.peer_id.channel_id != 0) {
            aud audVar = new aud();
            audVar.channel = j1(dc7Var.k.peer_id.channel_id);
            audVar.id.add(Integer.valueOf(dc7Var.j1()));
            getConnectionsManager().sendRequest(audVar, new bg1((byte) 2));
        } else {
            f4e f4eVar = new f4e();
            f4eVar.id.add(Integer.valueOf(dc7Var.j1()));
            getConnectionsManager().sendRequest(f4eVar, new re7(this, (byte) 1));
        }
    }

    public final void C4(int i, long j, ArrayList arrayList) {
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
                g0c g0cVar = (g0c) Y0.get(i3);
                if (!(g0cVar instanceof s0c)) {
                    boolean z = g0cVar.pinned;
                    long j2 = g0cVar.id;
                    if (!z) {
                        if (j2 != this.x2) {
                            break;
                        }
                    } else {
                        arrayList2.add(Long.valueOf(j2));
                        arrayList3.add(Integer.valueOf(g0cVar.pinnedNum));
                        if (!gj3.B(g0cVar.id)) {
                            g8c n1 = n1(g0cVar.id);
                            bxb O0 = getMessagesController().O0(Long.valueOf(-g0cVar.id));
                            if (qe2.Y(O0)) {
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
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new gl7(messagesStorage, arrayList2, arrayList3, (byte) 1));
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
                ug4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j = getMessagesStorage().B(nativeByteBuffer);
                getConnectionsManager().sendRequest(tLMethod, new pe7(this, j, (byte) 7));
            }
            j = getMessagesStorage().B(nativeByteBuffer);
        } else {
            tLMethod.order = arrayList;
        }
        getConnectionsManager().sendRequest(tLMethod, new pe7(this, j, (byte) 7));
    }

    public final void C5(long j, TLRPC.EmojiStatus emojiStatus) {
        int g = gj3.g(emojiStatus);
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
        int i = ex7.W;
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
        sp6 sp6Var = (sp6) this.v1.f(j);
        if (sp6Var != null && (channelParticipant2 = (TLRPC.ChannelParticipant) sp6Var.f(j2)) != null) {
            String str = channelParticipant2.rank;
            if (str != null) {
                return str;
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) {
                return fj6.M0(2131752130, null);
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) {
                return fj6.M0(2131752131, null);
            }
        }
        dxb P0 = P0(j);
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
                        return fj6.M0(2131752130, null);
                    }
                    if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                        return fj6.M0(2131752131, null);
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

    public final boolean D2(bxb bxbVar, k2d k2dVar) {
        tyb tybVar;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        if (bxbVar != null && k2dVar != null) {
            if (faf.D(k2dVar)) {
                return !qe2.r0(bxbVar);
            }
            dxb P0 = P0(bxbVar.id);
            if (P0 != null && (tybVar = P0.participants) != null && (arrayList = tybVar.participants) != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = arrayList.get(i);
                    if (chatParticipant != null && chatParticipant.user_id == k2dVar.id) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void D3(long j, long j2) {
        long j3;
        ArrayList m;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        wwe wweVar = this.m4;
        if (i == 0) {
            g0c g0cVar = (g0c) this.W.f(j);
            if (g0cVar != null) {
                g0cVar.unread_poll_votes_count = 0;
            }
            if ((z2(j) || G2(j)) && (m = wweVar.m((j3 = -j))) != null) {
                for (int i2 = 0; i2 < m.size(); i2++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i2);
                    if (tL_forumTopic != null) {
                        tL_forumTopic.unread_poll_votes_count = 0;
                    }
                }
                wweVar.z(j3, true);
            }
        } else {
            long j4 = -j;
            TLRPC.TL_forumTopic g = wweVar.g(j4, j2);
            if (g != null && g.unread_poll_votes_count > 0) {
                g.unread_poll_votes_count = 0;
                wweVar.z(j4, true);
            }
        }
        getMessagesStorage().p2(0, j, j2, false);
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(j);
        if (i != 0 && !F2(j)) {
            tLMethod.top_msg_id = (int) j2;
            tLMethod.flags |= 1;
        }
        getConnectionsManager().sendRequest(tLMethod, new bg1((byte) 2));
        ex7.f(this.currentAccount).k(2, 1048576);
    }

    public final void D4(int i, long j, boolean z) {
        a7b a7bVar = new a7b(j, i);
        HashSet hashSet = this.m5;
        if (hashSet.contains(a7bVar)) {
            return;
        }
        hashSet.add(a7bVar);
        this.n5.add(new Pair(a7bVar, new AtomicBoolean(z)));
        ze7 ze7Var = this.o5;
        nm.r(ze7Var);
        nm.h3(ze7Var);
    }

    public final void D5(sj7 sj7Var) {
        sj7 sj7Var2;
        TLRPC.EncryptedChat c1;
        bxb O0;
        ArrayList arrayList = this.y;
        if (sj7Var != null) {
            ArrayList arrayList2 = sj7Var.k;
            ArrayList arrayList3 = sj7Var.l;
            arrayList2.clear();
            arrayList3.clear();
            this.x4 = sj7Var;
            try {
                Collections.sort(arrayList, this.y4);
            } catch (Exception e) {
                ug4.g(e, true);
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                g0c g0cVar = (g0c) arrayList.get(i);
                boolean z = g0cVar instanceof r0c;
                if ((g0cVar instanceof q0c) || z) {
                    long j = g0cVar.id;
                    if (!z || (O0 = O0(Long.valueOf(-j))) == null || O0.collapsed_in_dialogs) {
                        if (gj3.B(j) && (c1 = c1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = c1.user_id;
                        }
                        long j2 = j;
                        sj7Var2 = sj7Var;
                        if (sj7Var2.b(getAccountInstance(), j2, g0cVar, false)) {
                            if (x(g0cVar)) {
                                arrayList3.add(g0cVar);
                            }
                            arrayList2.add(g0cVar);
                        }
                        i++;
                        sj7Var = sj7Var2;
                    }
                }
                sj7Var2 = sj7Var;
                i++;
                sj7Var = sj7Var2;
            }
            G3(sj7Var, arrayList2);
            try {
                Collections.sort(arrayList, this.z4);
            } catch (Exception unused) {
            }
        }
    }

    public final void E(long j, boolean z) {
        bxb O0 = O0(Long.valueOf(j));
        if (qe2.T(O0) && !O0.creator) {
            sp6 sp6Var = this.W0;
            if (sp6Var.h(j) < 0) {
                if (qe2.p0(O0)) {
                    z = false;
                }
                boolean z2 = z;
                sp6Var.k(j, Boolean.TRUE);
                ?? tLMethod = new TLMethod();
                tLMethod.channel = j1(j);
                tLMethod.participant = n1(getUserConfig().e());
                getConnectionsManager().sendRequest(tLMethod, new rf7((byte) 0, j, this, O0, z2));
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
            k2d b2 = b2(Long.valueOf(j));
            if (z) {
                return nm.G2(nm.E2(faf.k(b2, true)));
            }
            return nm.G2(nm.E2(faf.r(b2)));
        }
        bxb O0 = O0(Long.valueOf(-j));
        if (O0 == null) {
            str = "";
        } else {
            str = O0.title;
        }
        return nm.G2(nm.E2(str));
    }

    public final boolean E2(g0c g0cVar, long j) {
        long j2;
        HashMap hashMap = this.v4;
        if (!hashMap.isEmpty()) {
            if (!hashMap.containsKey(Long.valueOf(g0cVar.id)) && !hashMap.containsKey(Long.valueOf(j))) {
                if (g0cVar instanceof r0c) {
                    for (Long l : hashMap.keySet()) {
                        if (l.longValue() > 0) {
                            k2d b2 = b2(l);
                            if (b2 != null) {
                                j2 = b2.linked_community_id;
                            }
                            j2 = 0;
                        } else {
                            bxb O0 = O0(Long.valueOf(-l.longValue()));
                            if (O0 != null) {
                                j2 = O0.linked_community_id;
                            }
                            j2 = 0;
                        }
                        if (j2 != 0 && (-j2) == g0cVar.id) {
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

    public final void E3(long j, long j2) {
        long j3;
        ArrayList m;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        wwe wweVar = this.m4;
        if (i == 0) {
            g0c g0cVar = (g0c) this.W.f(j);
            if (g0cVar != null) {
                g0cVar.unread_reactions_count = 0;
            }
            if ((z2(j) || G2(j)) && (m = wweVar.m((j3 = -j))) != null) {
                for (int i2 = 0; i2 < m.size(); i2++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i2);
                    if (tL_forumTopic != null) {
                        tL_forumTopic.unread_reactions_count = 0;
                    }
                }
                wweVar.z(j3, true);
            }
        } else {
            long j4 = -j;
            TLRPC.TL_forumTopic g = wweVar.g(j4, j2);
            if (g != null && g.unread_reactions_count > 0) {
                g.unread_reactions_count = 0;
                wweVar.z(j4, true);
            }
        }
        getMessagesStorage().q2(0, j, j2, false);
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
        getConnectionsManager().sendRequest(tLMethod, new bg1((byte) 2));
        ex7.f(this.currentAccount).k(2, 1048576);
    }

    public final void E4(long j, k2d k2dVar, bxb bxbVar, TLRPC.EncryptedChat encryptedChat, boolean z) {
        if (k2dVar != null || bxbVar != null || encryptedChat != null) {
            SharedPreferences.Editor edit = this.c4.edit();
            edit.putInt("dialog_bar_vis3" + j, 3);
            edit.commit();
            if (gj3.B(j)) {
                if (encryptedChat != null && encryptedChat.access_hash != 0) {
                    ?? tLMethod = new TLMethod();
                    ?? tLObject = new TLObject();
                    tLMethod.peer = tLObject;
                    tLObject.chat_id = encryptedChat.id;
                    tLObject.access_hash = encryptedChat.access_hash;
                    getConnectionsManager().sendRequest(tLMethod, new bg1((byte) 2), 2);
                }
            } else if (z) {
                ?? tLMethod2 = new TLMethod();
                if (bxbVar != null) {
                    tLMethod2.peer = n1(-bxbVar.id);
                } else if (k2dVar != null) {
                    tLMethod2.peer = n1(k2dVar.id);
                }
                tLMethod2.message = "";
                tLMethod2.reason = foc.inputReportReasonGeoIrrelevant;
                getConnectionsManager().sendRequest(tLMethod2, new bg1((byte) 2), 2);
            } else {
                ?? tLMethod3 = new TLMethod();
                if (bxbVar != null) {
                    tLMethod3.peer = n1(-bxbVar.id);
                } else if (k2dVar != null) {
                    tLMethod3.peer = n1(k2dVar.id);
                }
                getConnectionsManager().sendRequest(tLMethod3, new bg1((byte) 2), 2);
            }
        }
    }

    public final boolean E5(int r30, long r31, java.util.ArrayList r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk7.E5(int, long, java.util.ArrayList):boolean");
    }

    public final void F(int i, boolean z) {
        if (i >= 0) {
            SparseArray sparseArray = this.i0;
            oj7 oj7Var = (oj7) sparseArray.get(i);
            if (oj7Var != 0) {
                if (!oj7Var.a) {
                    if (System.currentTimeMillis() - oj7Var.b <= this.r4.K1.f() * 1000 && !z) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (oj7Var == 0) {
                oj7Var = new Object();
                oj7Var.a = true;
                sparseArray.put(i, oj7Var);
            }
            oj7Var.a = false;
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLMethod.chatlist = tLObject;
            tLObject.filter_id = i;
            getConnectionsManager().sendRequest(tLMethod, new zi7(this, i, oj7Var, (byte) 10));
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

    public final clc F1(long j) {
        clc clcVar;
        l2d c2 = c2(j);
        if (c2 != null && (clcVar = c2.settings) != null) {
            return clcVar;
        }
        return (clc) this.l1.f(j);
    }

    public final boolean F2(long j) {
        bxb O0 = O0(Long.valueOf(-j));
        if (O0 != null && O0.monoforum) {
            return true;
        }
        return false;
    }

    public final boolean F3(bxb bxbVar, k2d k2dVar, TLRPC.TL_chatAdminRights tL_chatAdminRights) {
        tyb tybVar;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        TLRPC.ChannelParticipant channelParticipant;
        if (tL_chatAdminRights != null) {
            TLRPC.TL_chatAdminRights tL_chatAdminRights2 = null;
            if (bxbVar != null && k2dVar != null) {
                if (faf.D(k2dVar)) {
                    tL_chatAdminRights2 = bxbVar.admin_rights;
                } else {
                    dxb P0 = P0(bxbVar.id);
                    if (P0 != null && (tybVar = P0.participants) != null && (arrayList = tybVar.participants) != null) {
                        int i = 0;
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            TLRPC.ChatParticipant chatParticipant = arrayList.get(i);
                            if (chatParticipant != null && chatParticipant.user_id == k2dVar.id) {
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

    public final void F4(boolean r23, final int r24, final int r25, final int r26, final int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk7.F4(boolean, int, int, int, int):void");
    }

    public final void F5(boolean z) {
        if (this.L0.isEmpty()) {
            return;
        }
        if (!z) {
            if (!((sj7) this.L0.get(0)).d()) {
                int i = 1;
                while (true) {
                    if (i >= this.L0.size()) {
                        break;
                    } else if (((sj7) this.L0.get(i)).d()) {
                        this.L0.add(0, (sj7) this.L0.remove(i));
                        break;
                    } else {
                        i++;
                    }
                }
            }
            t3();
        } else {
            for (int i2 = 0; i2 < this.L0.size(); i2++) {
                ((sj7) this.L0.get(i2)).p = false;
            }
        }
        getMessagesStorage().E1();
        getNotificationCenter().k(ex7.P2, new Object[0]);
        S1().x.b();
    }

    public final boolean G(boolean z) {
        sp6 sp6Var;
        int i;
        int currentTime = getConnectionsManager().getCurrentTime();
        if ((this.T1 == null && this.U1 == null) || (!z && ((i = this.S1) == 0 || i > currentTime))) {
            return false;
        }
        this.S1 = 0;
        if (this.V1 != null && !z) {
            Utilities.d.a(this.V1);
        }
        sp6 sp6Var2 = null;
        this.V1 = null;
        sp6 sp6Var3 = this.T1;
        if (sp6Var3 != null) {
            sp6Var = sp6Var3.clone();
        } else {
            sp6Var = null;
        }
        sp6 sp6Var4 = this.U1;
        if (sp6Var4 != null) {
            sp6Var2 = sp6Var4.clone();
        }
        nm.h3(new gj7(this, sp6Var, sp6Var2, (byte) 0));
        return true;
    }

    public final wcd G0() {
        if (!this.e5) {
            this.e5 = true;
            this.g5.c(this.currentAccount, 0, new hi7(this, (byte) 0));
        }
        return this.f5;
    }

    public final CharSequence G1(long j, long j2, boolean z) {
        sp6 sp6Var;
        k2d b2;
        h3d h3dVar;
        if ((z && gj3.D(j) && (b2 = b2(Long.valueOf(j))) != null && (h3dVar = b2.status) != null && h3dVar.expires < 0) || (sp6Var = (sp6) this.c0.f(j)) == null) {
            return null;
        }
        return (CharSequence) sp6Var.f(j2);
    }

    public final boolean G2(long j) {
        bxb O0 = O0(Long.valueOf(-j));
        if (qe2.p0(O0) && qe2.A(this.currentAccount, O0, 24)) {
            return true;
        }
        return false;
    }

    public final void G3(sj7 sj7Var, ArrayList arrayList) {
        if (this.S && sj7Var != null && !sj7Var.d() && !arrayList.isEmpty()) {
            int min = Math.min(50, arrayList.size());
            long j = 1;
            for (int i = 0; i < min; i++) {
                j = (j * 31) + ((g0c) arrayList.get(i)).id;
            }
            int i2 = sj7Var.a;
            SparseArray sparseArray = this.T;
            Long l = (Long) sparseArray.get(i2);
            if (l == null || l.longValue() != j) {
                sparseArray.put(sj7Var.a, Long.valueOf(j));
                ArrayList arrayList2 = new ArrayList(min);
                for (int i3 = 0; i3 < min; i3++) {
                    g0c g0cVar = (g0c) arrayList.get(i3);
                    arrayList2.add(new Pair(Long.valueOf(g0cVar.id), Integer.valueOf(g0cVar.last_message_date)));
                }
                cn7 messagesStorage = getMessagesStorage();
                int i4 = sj7Var.a;
                messagesStorage.getClass();
                if (!arrayList2.isEmpty()) {
                    messagesStorage.a.b(new jl7(messagesStorage, i4, arrayList2, (byte) 3));
                }
            }
        }
    }

    public final boolean G4(long j) {
        if (j != 0 && nm.S1()) {
            Long valueOf = Long.valueOf(j);
            HashMap hashMap = this.v4;
            Integer num = (Integer) hashMap.get(valueOf);
            if (num != null) {
                hashMap.put(Long.valueOf(j), Integer.valueOf(num.intValue() + 1));
                return true;
            } else if (w2((g0c) this.W.f(j))) {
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
        sp6 sp6Var = new sp6();
        sp6 sp6Var2 = new sp6();
        Iterator it3 = this.b0.entrySet().iterator();
        while (true) {
            int i4 = 1;
            if (it3.hasNext()) {
                Map.Entry entry = (Map.Entry) it3.next();
                Long l = (Long) entry.getKey();
                boolean B = gj3.B(l.longValue());
                Iterator it4 = ((ConcurrentHashMap) entry.getValue()).entrySet().iterator();
                while (it4.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it4.next();
                    Integer num = (Integer) entry2.getKey();
                    ArrayList arrayList = (ArrayList) entry2.getValue();
                    sp6 sp6Var3 = new sp6();
                    sp6 sp6Var4 = new sp6();
                    sp6Var.k(l.longValue(), sp6Var3);
                    sp6Var2.k(l.longValue(), sp6Var4);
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
                                k2d b2 = b2(Long.valueOf(((dk7) obj).b));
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
                                a0 = fj6.a0("IsTypingGroup", null, 2131748730, sb.toString());
                            } else if (arrayList.size() > 2) {
                                try {
                                    a0 = String.format(fj6.J0(arrayList.size() - 2, "AndMoreTypingGroup"), sb.toString(), Integer.valueOf(arrayList.size() - 2));
                                } catch (Exception unused) {
                                    a0 = "LOC_ERR: AndMoreTypingGroup";
                                }
                            } else {
                                a0 = fj6.a0("AreTypingGroup", null, 2131754074, sb.toString());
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
                        dk7 dk7Var = (dk7) arrayList.get(0);
                        k2d b22 = b2(Long.valueOf(dk7Var.b));
                        if (b22 != null) {
                            if (l.longValue() < 0 && !B) {
                                z = true;
                            } else {
                                z = false;
                            }
                            lqc lqcVar = dk7Var.c;
                            if (lqcVar instanceof uqc) {
                                if (z) {
                                    M06 = fj6.a0("IsRecordingAudio", null, 2131748741, d2(b22));
                                } else {
                                    M06 = fj6.M0(2131745882, null);
                                }
                                str = M06;
                                i = 1;
                            } else {
                                if (lqcVar instanceof vqc) {
                                    if (z) {
                                        M05 = fj6.a0("IsRecordingRound", null, 2131748740, d2(b22));
                                    } else {
                                        M05 = fj6.M0(2131745881, null);
                                    }
                                    str = M05;
                                } else if (lqcVar instanceof erc) {
                                    if (z) {
                                        str = fj6.a0("IsSendingVideo", null, 2131748732, d2(b22));
                                    } else {
                                        str = fj6.M0(2131745098, null);
                                    }
                                } else {
                                    if (lqcVar instanceof brc) {
                                        if (z) {
                                            M04 = fj6.a0("IsSendingAudio", null, 2131748736, d2(b22));
                                        } else {
                                            M04 = fj6.M0(2131745105, null);
                                        }
                                    } else if (lqcVar instanceof frc) {
                                        if (z) {
                                            M04 = fj6.a0("IsSendingVideo", null, 2131748732, d2(b22));
                                        } else {
                                            M04 = fj6.M0(2131745098, null);
                                        }
                                    } else if (lqcVar instanceof wqc) {
                                        if (z) {
                                            M04 = fj6.a0("IsRecordingVideo", null, 2131748739, d2(b22));
                                        } else {
                                            M04 = fj6.M0(2131745878, null);
                                        }
                                    } else if (lqcVar instanceof crc) {
                                        if (z) {
                                            M04 = fj6.a0("IsSendingFile", null, 2131748735, d2(b22));
                                        } else {
                                            M04 = fj6.M0(2131745104, null);
                                        }
                                    } else if (lqcVar instanceof drc) {
                                        if (z) {
                                            M04 = fj6.a0("IsSendingPhoto", null, 2131748733, d2(b22));
                                        } else {
                                            M04 = fj6.M0(2131745101, null);
                                        }
                                    } else if (lqcVar instanceof rqc) {
                                        if (z) {
                                            M03 = fj6.a0("IsSendingGame", null, 2131748734, d2(b22));
                                        } else {
                                            M03 = fj6.M0(2131745103, null);
                                        }
                                        i = 3;
                                        str = M03;
                                    } else {
                                        if (lqcVar instanceof sqc) {
                                            if (z) {
                                                M0 = fj6.a0("IsSelectingLocation", null, 2131748737, d2(b22));
                                            } else {
                                                M0 = fj6.M0(2131745169, null);
                                            }
                                        } else if (lqcVar instanceof nqc) {
                                            if (z) {
                                                M0 = fj6.a0("IsSelectingContact", null, 2131748738, d2(b22));
                                            } else {
                                                M0 = fj6.M0(2131745170, null);
                                            }
                                        } else {
                                            if (lqcVar instanceof qqc) {
                                                String str2 = ((qqc) lqcVar).emoticon;
                                                if (z) {
                                                    M02 = fj6.a0("IsEnjoyngAnimations", null, 2131748742, d2(b22), str2);
                                                } else {
                                                    M02 = fj6.a0("EnjoyngAnimations", null, 2131751048, str2);
                                                }
                                            } else if (lqcVar instanceof oqc) {
                                                if (z) {
                                                    M02 = fj6.a0("IsChoosingSticker", null, 2131748743, d2(b22));
                                                } else {
                                                    M02 = fj6.M0(2131752029, null);
                                                }
                                            } else if (z) {
                                                M0 = fj6.a0("IsTypingGroup", null, 2131748730, d2(b22));
                                            } else {
                                                M0 = fj6.M0(2131743333, null);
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
                        Paint paint = yle.D0;
                        if (paint == null) {
                            paint = new Paint();
                            paint.setTypeface(nm.o());
                            paint.setTextSize(nm.M(14.0f));
                        }
                        sp6Var3.k(num.intValue(), oz3.m(str, paint.getFontMetricsInt(), false, null, 0));
                        sp6Var4.k(num.intValue(), Integer.valueOf(i2));
                    }
                    it3 = it;
                    it4 = it2;
                    i4 = 1;
                }
            } else {
                this.h0 = sp6Var.m();
                nm.h3(new gj7(this, sp6Var, sp6Var2, (byte) 1));
                return;
            }
        }
    }

    public final void H(int i) {
        if (i == 0) {
            return;
        }
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new tk7(messagesStorage, i, (byte) 0));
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
            getConnectionsManager().sendRequest(tLMethod, new mk1(this, z, (Object) tLMethod, (byte) 8));
        }
    }

    public final Integer H1(long j, long j2) {
        sp6 sp6Var = (sp6) this.d0.f(j);
        if (sp6Var == null) {
            return null;
        }
        return (Integer) sp6Var.f(j2);
    }

    public final boolean H2(long j) {
        bxb bxbVar;
        if (j < 0) {
            bxbVar = O0(Long.valueOf(-j));
        } else {
            bxbVar = null;
        }
        if (qe2.V(bxbVar) && bxbVar.in_news) {
            return true;
        }
        return false;
    }

    public final void H4(dc7 dc7Var) {
        long j;
        if (dc7Var == null) {
            return;
        }
        cn7 messagesStorage = getMessagesStorage();
        long E0 = dc7.E0(dc7Var.k);
        int T0 = dc7Var.T0();
        messagesStorage.getClass();
        sp6 sp6Var = new sp6(1);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(T0));
        sp6Var.k(E0, arrayList);
        messagesStorage.L(new lh7((Object) messagesStorage, (Object) sp6Var, false, (byte) 2));
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(dc7.E0(dc7Var.k));
        TLRPC.Message message = dc7Var.k;
        if (message != null) {
            j = message.ephemeralReceiverBotId;
        } else {
            j = 0;
        }
        tLMethod.receiver_id = s1(j);
        tLMethod.id = dc7Var.T0();
        getConnectionsManager().sendRequestTyped(tLMethod, new lr0((byte) 0));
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
                dc7 dc7Var = (dc7) obj;
                if (dc7Var.D3() && !arrayList2.contains(Long.valueOf(dc7Var.k.from_id.user_id))) {
                    arrayList2.add(Long.valueOf(dc7Var.k.from_id.user_id));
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
                        if (arrayList2.contains(Long.valueOf(((dk7) arrayList4.get(i3)).b))) {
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

    public final void I(bxb bxbVar, k2d k2dVar, ak7 ak7Var) {
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        if (!bxbVar.megagroup && !qe2.T(bxbVar)) {
            dxb P0 = P0(bxbVar.id);
            boolean z = false;
            if (P0 != null) {
                tyb tybVar = P0.participants;
                if (tybVar != null && (arrayList = tybVar.participants) != null) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        chatParticipant = P0.participants.participants.get(i);
                        if (chatParticipant != null && chatParticipant.user_id == k2dVar.id) {
                            break;
                        }
                    }
                }
                chatParticipant = null;
                if (chatParticipant != null) {
                    z = true;
                }
                tyb tybVar2 = P0.participants;
                if (tybVar2 != null && tybVar2.admin_id == k2dVar.id) {
                    tL_chatAdminRights = mf2.m0(true);
                } else {
                    tL_chatAdminRights = null;
                }
                ak7Var.a(z, tL_chatAdminRights, null);
                return;
            }
            ak7Var.a(false, null, null);
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.channel = j1(bxbVar.id);
        tLMethod.participant = q1(k2dVar);
        getConnectionsManager().sendRequest(tLMethod, new yj5(ak7Var, (byte) 10));
    }

    public final li1 I0() {
        li1 li1Var = this.n0;
        if (li1Var != null) {
            return li1Var;
        }
        synchronized (D5[this.currentAccount]) {
            li1 li1Var2 = this.n0;
            if (li1Var2 != null) {
                return li1Var2;
            }
            li1 li1Var3 = new li1(this.currentAccount);
            this.n0 = li1Var3;
            return li1Var3;
        }
    }

    public final String I1(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ooc oocVar = (ooc) arrayList.get(i);
                Set set = this.Q3;
                if ((set == null || !set.contains(oocVar.reason)) && !"sensitive".equals(oocVar.reason)) {
                    if (!"all".equals(oocVar.platform)) {
                        if ("android".equals(oocVar.platform) || "android-ios".equals(oocVar.platform) || "ios-android".equals(oocVar.platform)) {
                            a.t();
                            if (!z21.a()) {
                            }
                        }
                        if (!"android-all".equals(oocVar.platform)) {
                        }
                    }
                    return oocVar.text;
                }
            }
            return null;
        }
        return null;
    }

    public final boolean I2(long j) {
        if (j > 0) {
            return S2(c2(j));
        }
        return q2(O0(Long.valueOf(-j)));
    }

    public final boolean I3() {
        String str = (String) this.r4.u0.g;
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

    public final boolean I4() {
        String str = (String) this.r4.s0.g;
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
        O0(Long.valueOf(j));
        sp6 sp6Var = (sp6) this.v1.f(j);
        if (sp6Var != null && (channelParticipant = (TLRPC.ChannelParticipant) sp6Var.f(j2)) != null) {
            channelParticipant.rank = str2;
        }
        dxb P0 = P0(j);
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
        ex7.f(this.currentAccount).k(2, 0);
        ex7.f(this.currentAccount).k(ex7.d4, Long.valueOf(j), Long.valueOf(j2), str2);
        cn7 c0 = cn7.c0(this.currentAccount);
        c0.a.b(new bl7(c0, -j, j2, str2, (byte) 0));
    }

    public final void J(g0c g0cVar, g8c g8cVar, long j) {
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (!gj3.B(g0cVar.id)) {
            long j2 = g0cVar.id;
            sp6 sp6Var = this.Z0;
            if (sp6Var.h(j2) < 0) {
                ?? tLMethod = new TLMethod();
                if (g8cVar == null) {
                    g8cVar = n1(g0cVar.id);
                }
                tLMethod.peer = g8cVar;
                tLMethod.limit = 1;
                sp6Var.k(g0cVar.id, Boolean.TRUE);
                if (z21.a) {
                    nu8.r(g0cVar.id, new StringBuilder("checkLastDialogMessage for "));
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
                        nativeByteBuffer.writeInt64(g0cVar.id);
                        nativeByteBuffer.writeInt32(g0cVar.top_message);
                        nativeByteBuffer.writeInt32(g0cVar.read_inbox_max_id);
                        nativeByteBuffer.writeInt32(g0cVar.read_outbox_max_id);
                        nativeByteBuffer.writeInt32(g0cVar.unread_count);
                        nativeByteBuffer.writeInt32(g0cVar.last_message_date);
                        nativeByteBuffer.writeInt32(g0cVar.pts);
                        nativeByteBuffer.writeInt32(g0cVar.flags);
                        nativeByteBuffer.writeBool(g0cVar.pinned);
                        nativeByteBuffer.writeInt32(g0cVar.pinnedNum);
                        nativeByteBuffer.writeInt32(g0cVar.unread_mentions_count);
                        nativeByteBuffer.writeBool(g0cVar.unread_mark);
                        nativeByteBuffer.writeInt32(g0cVar.folder_id);
                        tLMethod.peer.serializeToStream(nativeByteBuffer);
                    } catch (Exception e2) {
                        exc = e2;
                        ug4.g(exc, true);
                        j = getMessagesStorage().B(nativeByteBuffer);
                        getConnectionsManager().sendRequest(tLMethod, new eg7(this, g0cVar, j, (byte) 13));
                    }
                    j = getMessagesStorage().B(nativeByteBuffer);
                }
                getConnectionsManager().sendRequest(tLMethod, new eg7(this, g0cVar, j, (byte) 13));
            }
        }
    }

    public final int J0() {
        gu2 gu2Var;
        boolean p = getUserConfig().p();
        ss ssVar = this.r4;
        if (p) {
            gu2Var = ssVar.z1;
        } else {
            gu2Var = ssVar.y1;
        }
        return gu2Var.f();
    }

    public final n3a J1() {
        n3a n3aVar = this.k0;
        if (n3aVar != null) {
            return n3aVar;
        }
        synchronized (D5[this.currentAccount]) {
            n3a n3aVar2 = this.k0;
            if (n3aVar2 != null) {
                return n3aVar2;
            }
            n3a n3aVar3 = new n3a(this.currentAccount);
            this.k0 = n3aVar3;
            return n3aVar3;
        }
    }

    public final boolean J3() {
        if (!getUserConfig().p() && !this.r4.v0.f) {
            return false;
        }
        return true;
    }

    public final void J4(Object obj, TLRPC.Document document) {
        if (obj != null && dc7.G3(document, false)) {
            ?? tLMethod = new TLMethod();
            z5c z5cVar = new z5c((byte) 0);
            tLMethod.id = z5cVar;
            z5cVar.id = document.id;
            z5cVar.access_hash = document.access_hash;
            byte[] bArr = document.file_reference;
            z5cVar.file_reference = bArr;
            if (bArr == null) {
                z5cVar.file_reference = new byte[0];
            }
            tLMethod.unsave = false;
            getConnectionsManager().sendRequest(tLMethod, new oe5(this, obj, tLMethod, (byte) 21));
        }
    }

    public final void J5(long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk7.J5(long):void");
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
                getConnectionsManager().sendRequest(tLMethod, new re7(this, (byte) 20));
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
                    getConnectionsManager().sendRequest(tLMethod2, new re7(this, (byte) 21));
                }
            }
        }
    }

    public final void K0(long j) {
        L0(j, 0, 0L, null);
    }

    public final gk7 K1() {
        gk7 gk7Var = this.r5;
        if (gk7Var == null) {
            gk7 gk7Var2 = new gk7(this.currentAccount);
            this.r5 = gk7Var2;
            return gk7Var2;
        }
        return gk7Var;
    }

    public final boolean K2(long j, boolean z) {
        g0c g0cVar = this.v2;
        if (g0cVar != null && g0cVar.id == j) {
            if (!z || this.w2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void K3(sj7 sj7Var) {
        for (int i = 0; i < 2; i++) {
            if (this.Q[i] == sj7Var) {
                m5(null);
                getNotificationCenter().k(ex7.r, Boolean.TRUE);
                return;
            }
        }
    }

    public final void K4(long j, clc clcVar) {
        Object[] objArr;
        boolean z;
        int i;
        if (clcVar == null) {
            return;
        }
        SharedPreferences sharedPreferences = this.c4;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        int i2 = 2;
        if (clcVar.business_bot_id != 0) {
            edit.putLong(zt6.n(j, "dialog_botid"), clcVar.business_bot_id);
            edit.putString("dialog_boturl" + j, clcVar.business_bot_manage_url);
            String str = "dialog_botflags" + j;
            boolean z2 = clcVar.business_bot_paused;
            if (clcVar.business_bot_can_reply) {
                i = 2;
            } else {
                i = 0;
            }
            edit.putInt(str, (z2 ? 1 : 0) + i);
        } else {
            edit.remove("dialog_botid" + j).remove("dialog_boturl" + j).remove("dialog_botflags" + j);
        }
        edit.putLong(zt6.n(j, "dialog_bar_paying_"), clcVar.charge_paid_message_stars);
        if (clcVar.spam && j > 0 && !v2(j)) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean i4 = i4(edit, j, clcVar.spam);
        int i3 = ex7.S0;
        int i5 = ex7.r;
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
        if (clcVar.flags == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z21.a) {
            StringBuilder o = nu8.o(j, "peer settings loaded for ", " add = ");
            o.append(clcVar.add_contact);
            o.append(" block = ");
            o.append(clcVar.block_contact);
            o.append(" spam = ");
            o.append(clcVar.report_spam);
            o.append(" share = ");
            o.append(clcVar.share_contact);
            o.append(" geo = ");
            o.append(clcVar.report_geo);
            o.append(" hide = ");
            o.append(z);
            o.append(" distance = ");
            o.append(clcVar.geo_distance);
            o.append(" invite = ");
            o.append(clcVar.invite_members);
            ug4.b(o.toString());
        }
        String n = zt6.n(j, "dialog_bar_vis3");
        if (z) {
            i2 = 1;
        }
        edit.putInt(n, i2);
        edit.putBoolean("dialog_bar_share" + j, clcVar.share_contact);
        edit.putBoolean("dialog_bar_report" + j, clcVar.report_spam);
        edit.putBoolean("dialog_bar_add" + j, clcVar.add_contact);
        edit.putBoolean("dialog_bar_block" + j, clcVar.block_contact);
        edit.putBoolean("dialog_bar_exception" + j, clcVar.need_contacts_exception);
        edit.putBoolean("dialog_bar_location" + j, clcVar.report_geo);
        edit.putBoolean("dialog_bar_archived" + j, clcVar.autoarchived);
        edit.putBoolean("dialog_bar_invite" + j, clcVar.invite_members);
        edit.putString("dialog_bar_chat_with_admin_title" + j, clcVar.request_chat_title);
        edit.putBoolean("dialog_bar_chat_with_channel" + j, clcVar.request_chat_broadcast);
        edit.putInt("dialog_bar_chat_with_date" + j, clcVar.request_chat_date);
        if (sharedPreferences.getInt("dialog_bar_distance" + j, -1) != -2) {
            if ((clcVar.flags & 64) != 0) {
                edit.putInt(zt6.n(j, "dialog_bar_distance"), clcVar.geo_distance);
            } else {
                edit.remove("dialog_bar_distance" + j);
            }
        }
        if (j == getUserConfig().e()) {
            clcVar.business_bot_id = 1271266957L;
            clcVar.business_bot_manage_url = "https://telegram.org/";
        }
        edit.apply();
        this.l1.k(j, clcVar);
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
            this.t2 = getConnectionsManager().sendRequest(new cnd((byte) 26), new vi(this, i, string, string2, (byte) 6));
            if (z2) {
                this.x2 = 0L;
                this.B2 = null;
                this.r2 = getConnectionsManager().getCurrentTime() + 3600;
                g1().edit().putLong("proxy_dialog", this.x2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", this.r2).commit();
                nm.h3(new ei7(this, (byte) 19));
            }
        }
    }

    public final void L0(final long r17, final int r19, long r20, defpackage.y4c r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk7.L0(long, int, long, y4c):void");
    }

    public final jgd L1(long j, boolean z) {
        HashSet hashSet = this.X4;
        if (hashSet != null && hashSet.contains(Long.valueOf(j)) && !z) {
            sp6 sp6Var = this.Y4;
            if (sp6Var == null) {
                return null;
            }
            return (jgd) sp6Var.f(j);
        }
        HashSet hashSet2 = this.X4;
        if (hashSet2 == null) {
            hashSet2 = new HashSet();
            this.X4 = hashSet2;
        }
        hashSet2.add(Long.valueOf(j));
        getMessagesStorage().a.b(new ki7(this, j, (byte) 9));
        return null;
    }

    public final boolean L2(int i, long j, boolean z) {
        Boolean bool = (Boolean) this.q5.get(j + "_" + i);
        if (bool != null && bool.booleanValue() == z) {
            return true;
        }
        return false;
    }

    public final void L3(e eVar, k2d k2dVar, String str, int i, e21 e21Var, boolean z, boolean z2) {
        if (k2dVar == null) {
            return;
        }
        boolean[] zArr = {false};
        if (e21Var != null) {
            e21Var.b = new zn1(zArr, (byte) 5);
            e21Var.d();
        }
        cg7 cg7Var = new cg7(this, eVar, e21Var, zArr, k2dVar, str, z, z2, r9);
        zz6 mediaDataController = getMediaDataController();
        long j = k2dVar.id;
        HashMap hashMap = mediaDataController.B1;
        wsb wsbVar = (wsb) hashMap.get(j + "_" + j);
        wsb[] wsbVarArr = {wsbVar};
        if (k2dVar.bot_has_main_app) {
            cg7Var.run();
        } else if (wsbVar == null) {
            zz6 mediaDataController2 = getMediaDataController();
            long j2 = k2dVar.id;
            mediaDataController2.K0(j2, j2, false, i, new dg7(this, zArr, wsbVarArr, k2dVar, i, cg7Var));
        } else {
            cg7Var.run();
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
                if (arrayList.get(i) instanceof vcc) {
                    str2 = ((vcc) arrayList.get(i)).value;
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

    public final boolean L5(long j, af9 af9Var, boolean z) {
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
                jgd jgdVar = (jgd) this.Y4.f(j2);
                if (jgdVar == null) {
                    if (j2 != 0) {
                        sp6 sp6Var = this.Y4;
                        jgdVar = new jgd();
                        sp6Var.k(j2, jgdVar);
                    }
                }
                int i3 = 0;
                boolean z3 = false;
                while (i3 < jgdVar.tags.size()) {
                    uoc uocVar = jgdVar.tags.get(i3);
                    if (af9Var.f(uocVar.reaction)) {
                        int i4 = uocVar.count;
                        if (z) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        int max = Math.max(0, i + i4);
                        uocVar.count = max;
                        if (max <= 0) {
                            jgdVar.tags.remove(i3);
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
                    tLObject.reaction = af9Var.g();
                    tLObject.count = 1;
                    jgdVar.tags.add(tLObject);
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void M(long j, long j2, SparseBooleanArray sparseBooleanArray) {
        N(j, j2, sparseBooleanArray, false);
    }

    public final void M0(bxb bxbVar, k2d k2dVar, ubf ubfVar) {
        if (bxbVar != null) {
            ?? tLMethod = new TLMethod();
            tLMethod.channel = j1(bxbVar.id);
            tLMethod.participant = q1(k2dVar);
            getConnectionsManager().sendRequest(tLMethod, new ii1(ubfVar, (byte) 1));
            return;
        }
        ubfVar.a(null);
    }

    public final void M1() {
        L1(0L, false);
    }

    public final boolean M2(java.util.ArrayList r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk7.M2(java.util.ArrayList):boolean");
    }

    public final void M3(String str, final e eVar, final int i, final e21 e21Var) {
        bxb bxbVar;
        k2d k2dVar;
        if (str != null && eVar != null) {
            TLObject g2 = g2(str);
            if (g2 instanceof k2d) {
                k2dVar = (k2d) g2;
                if (!k2dVar.min) {
                    bxbVar = null;
                }
                k2dVar = null;
                bxbVar = null;
            } else {
                if (g2 instanceof bxb) {
                    bxb bxbVar2 = (bxb) g2;
                    if (!bxbVar2.min) {
                        bxbVar = bxbVar2;
                        k2dVar = null;
                    }
                }
                k2dVar = null;
                bxbVar = null;
            }
            if (k2dVar != null) {
                N3(k2dVar, null, eVar, i);
            } else if (bxbVar != null) {
                N3(null, bxbVar, eVar, 1);
            } else if (eVar.getParentActivity() != null) {
                final ze[] zeVarArr = {new ze(3, null, eVar.getParentActivity())};
                final boolean[] zArr = {false};
                getMessagesController().e2().a(str, null, new ubf() {
                    @Override
                    public final void a(Object obj) {
                        Long l = (Long) obj;
                        e21 e21Var2 = e21Var;
                        ze[] zeVarArr2 = zeVarArr;
                        try {
                            if (e21Var2 != null) {
                                e21Var2.b();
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
                                mk7 mk7Var = mk7.this;
                                if (i2 < 0) {
                                    mk7Var.N3(null, mk7Var.O0(Long.valueOf(-l.longValue())), eVar2, 1);
                                } else {
                                    mk7Var.N3(mk7Var.b2(l), null, eVar2, i);
                                }
                            } else if (eVar2.getParentActivity() != null) {
                                try {
                                    if (eVar2 instanceof yv1) {
                                        ((yv1) eVar2).gc();
                                    }
                                    v41.b0(eVar2).t(fj6.M0(2131747670, null), null).j();
                                } catch (Exception e) {
                                    ug4.g(e, true);
                                }
                            }
                        }
                    }
                });
                if (e21Var != null) {
                    e21Var.b = new zn1(zArr, (byte) 6);
                    e21Var.d();
                    return;
                }
                nm.i3(new un6(zeVarArr, zArr, eVar, (byte) 26), 500L);
            }
        }
    }

    public final void M4(long j, jgd jgdVar) {
        getMessagesStorage().a.b(new oj6(this, j, jgdVar, (byte) 8));
    }

    public final void M5() {
        int i;
        long j;
        int i2;
        long j2;
        int i3;
        long j3;
        int i4;
        int i5;
        sp6 sp6Var;
        boolean z;
        int i6;
        boolean z2;
        long currentTimeMillis = System.currentTimeMillis();
        int i7 = 0;
        G(false);
        ArrayList arrayList = this.P1;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList2 = this.N1;
        int size = arrayList2.size();
        int i8 = 0;
        while (true) {
            i = 1;
            if (i8 >= size) {
                break;
            }
            ek7 ek7Var = (ek7) arrayList2.get(i8);
            if (ek7Var.f <= elapsedRealtime) {
                P(ek7Var);
                arrayList2.remove(i8);
                this.O1.l(ek7Var.a);
                i8--;
                size--;
            }
            i8++;
        }
        int size2 = arrayList.size();
        int i9 = 0;
        while (i9 < size2) {
            ek7 ek7Var2 = (ek7) arrayList.get(i9);
            if (ek7Var2.f <= elapsedRealtime) {
                P(ek7Var2);
                arrayList.remove(i9);
                this.Q1.remove(ek7Var2.a + "_" + ek7Var2.b);
                i9 += -1;
                size2 += -1;
            }
            i9++;
        }
        yua n = yua.n(this.currentAccount);
        if (n.getUserConfig().o()) {
            ava avaVar = n.R;
            if (!avaVar.c || !avaVar.b.isEmpty()) {
                avaVar.l();
            }
            if (!n.x) {
                n.x = true;
                nm.h3(new uua((byte) 0));
                n.v("launch: " + u4.q(a.b) + " primary=" + n.r() + " frozen=" + n.a + " state=" + yua.g(n.c));
                if (n.r()) {
                    if (!n.a && !n.p()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    n.d("launch", z2);
                } else {
                    f7d f7dVar = n.c;
                    if (n.getMessagesController().r4.C.f || n.a || (f7dVar != null && (f7dVar.required || f7dVar.restricted || f7dVar.limited))) {
                        n.u(null);
                    }
                }
            } else {
                int currentTime = n.getConnectionsManager().getCurrentTime();
                if (!n.f.isEmpty() && !n.y && currentTime >= n.s && currentTime >= n.w) {
                    n.m();
                }
                f7d f7dVar2 = n.c;
                if (n.r() && n.e() && (i6 = f7dVar2.next_check) != 0 && (f7dVar2.flags & 256) != 0 && currentTime >= i6 && n.r != i6) {
                    n.r = i6;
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
                        this.I2 = getConnectionsManager().sendRequest(tLMethod, new re7(this, (byte) 9));
                    }
                } else if (this.J2 != 2 && !this.K2 && Math.abs(System.currentTimeMillis() - getConnectionsManager().getPauseTime()) >= 2000) {
                    this.J2 = (byte) 2;
                    if (this.I2 != 0) {
                        getConnectionsManager().cancelRequest(this.I2, true);
                    }
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.offline = true;
                    this.I2 = getConnectionsManager().sendRequest(tLMethod2, new re7(this, (byte) 10));
                }
                if (this.S0.m() != 0) {
                    for (int i10 = 0; i10 < this.S0.m(); i10++) {
                        long j6 = this.S0.j(i10);
                        if (Math.abs(currentTimeMillis - this.T0.valueAt(i10)) >= 1500) {
                            if (z21.a) {
                                ug4.b("QUEUE CHANNEL " + j6 + " UPDATES WAIT TIMEOUT - CHECK QUEUE");
                            }
                            U3(0, j6);
                        }
                    }
                }
                for (int i11 = 0; i11 < 3; i11++) {
                    if (a2(i11) != 0 && Math.abs(currentTimeMillis - a2(i11)) >= 1500) {
                        if (z21.a) {
                            ug4.b(i11 + " QUEUE UPDATES WAIT TIMEOUT - CHECK QUEUE");
                        }
                        e4(i11, 0);
                    }
                }
            }
            int currentTime2 = getConnectionsManager().getCurrentTime();
            if (Math.abs(System.currentTimeMillis() - this.I0) >= 5000) {
                this.I0 = System.currentTimeMillis();
                if (this.F0.m() != 0) {
                    int i12 = 0;
                    while (true) {
                        int m = this.F0.m();
                        sp6Var = this.F0;
                        if (i12 >= m) {
                            break;
                        }
                        long j7 = sp6Var.j(i12);
                        ?? tLMethod3 = new TLMethod();
                        tLMethod3.id = new ArrayList<>();
                        tLMethod3.peer = n1(j7);
                        tLMethod3.id = (ArrayList) this.F0.n(i12);
                        if (i12 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        tLMethod3.increment = z;
                        getConnectionsManager().sendRequest(tLMethod3, new eg7(this, j7, (Object) tLMethod3, (byte) 6));
                        i12++;
                        currentTime2 = currentTime2;
                        j4 = j4;
                    }
                    j = j4;
                    i2 = currentTime2;
                    sp6Var.b();
                } else {
                    j = 1000;
                    i2 = currentTime2;
                }
                if (this.H0 > 0) {
                    nm.h3(new lf7(this, i2, (byte) 2));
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
                    int i13 = 0;
                    while (i13 < size3) {
                        Object obj = arrayList3.get(i13);
                        i13++;
                        this.f0.remove((Long) obj);
                    }
                    nm.h3(new ze7(this, (byte) 25));
                }
            }
            if (this.v0.size() != 0) {
                int i14 = 0;
                while (i14 < this.v0.size()) {
                    long keyAt = this.v0.keyAt(i14);
                    if (this.v0.valueAt(i14) < System.currentTimeMillis() / j) {
                        this.v0.delete(keyAt);
                        i14--;
                        if (this.w0.h(keyAt) >= 0) {
                            K0(keyAt);
                        }
                    }
                    i14++;
                }
            }
            if (this.x0.size() != 0) {
                long elapsedRealtime2 = SystemClock.elapsedRealtime() / j;
                int i15 = 0;
                while (i15 < this.x0.size()) {
                    long keyAt2 = this.x0.keyAt(i15);
                    if (this.x0.valueAt(i15) < elapsedRealtime2) {
                        int h = this.w0.h(keyAt2);
                        LongSparseIntArray longSparseIntArray = this.x0;
                        if (h >= 0) {
                            longSparseIntArray.put(keyAt2, (int) (300 + elapsedRealtime2));
                        } else {
                            longSparseIntArray.delete(keyAt2);
                            i15--;
                        }
                        ?? tLMethod4 = new TLMethod();
                        tLMethod4.peer = n1(-keyAt2);
                        getConnectionsManager().sendRequest(tLMethod4, new pe7(this, keyAt2, (byte) 12));
                    }
                    i15++;
                }
            }
            if (this.b0.isEmpty() && this.h0 == this.b0.size()) {
                j2 = currentTimeMillis;
                i3 = 1;
                j3 = 0;
            } else {
                ArrayList arrayList4 = new ArrayList(this.b0.keySet());
                int i16 = 0;
                int i17 = 0;
                while (i16 < arrayList4.size()) {
                    Long l = (Long) arrayList4.get(i16);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b0.get(l);
                    if (concurrentHashMap != null) {
                        ArrayList arrayList5 = new ArrayList(concurrentHashMap.keySet());
                        int i18 = i7;
                        while (i18 < arrayList5.size()) {
                            Integer num = (Integer) arrayList5.get(i18);
                            ArrayList arrayList6 = (ArrayList) concurrentHashMap.get(num);
                            long j8 = j5;
                            if (arrayList6 != null) {
                                int i19 = i7;
                                while (i19 < arrayList6.size()) {
                                    dk7 dk7Var = (dk7) arrayList6.get(i19);
                                    if (dk7Var.c instanceof rqc) {
                                        i5 = 30000;
                                    } else {
                                        i5 = 5900;
                                    }
                                    int i20 = i;
                                    int i21 = i18;
                                    long j9 = currentTimeMillis;
                                    if (dk7Var.a + i5 < j9) {
                                        arrayList6.remove(dk7Var);
                                        i19--;
                                        i17 = i20;
                                    }
                                    i19++;
                                    i = i20;
                                    i18 = i21;
                                    currentTimeMillis = j9;
                                }
                            }
                            long j10 = currentTimeMillis;
                            int i22 = i;
                            int i23 = i18;
                            if (arrayList6 != null && !arrayList6.isEmpty()) {
                                i4 = i23;
                            } else {
                                concurrentHashMap.remove(num);
                                arrayList5.remove(i23);
                                i4 = i23 - 1;
                            }
                            i18 = i4 + 1;
                            j5 = j8;
                            i = i22;
                            currentTimeMillis = j10;
                            i7 = 0;
                        }
                    }
                    long j11 = currentTimeMillis;
                    int i24 = i;
                    long j12 = j5;
                    if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                        this.b0.remove(l);
                        arrayList4.remove(i16);
                        i16--;
                    }
                    i16++;
                    j5 = j12;
                    i = i24;
                    currentTimeMillis = j11;
                    i7 = 0;
                }
                j2 = currentTimeMillis;
                i3 = i;
                j3 = j5;
                G5();
                if (i17 != 0) {
                    nm.h3(new ze7(this, (byte) 26));
                }
            }
            if (yle.o == i3 && Math.abs(j2 - y5) >= 60) {
                nm.h3(this.F2);
                y5 = j2;
            }
            if (getUserConfig().n0 != null && Math.abs(j2 - z5) >= 60) {
                nm.h3(this.G2);
                z5 = j2;
            }
            if (this.i2 != j3 && Math.abs(SystemClock.elapsedRealtime() - this.i2) >= 10800000) {
                PushListenerController.sendRegistrationToServer(apa.e, apa.f);
            }
            getLocationController().t();
            L(false);
            if (this.D2 <= getConnectionsManager().getCurrentTime() && !this.C2 && getUserConfig().o()) {
                this.C2 = true;
                getConnectionsManager().sendRequest(new cnd((byte) 28), new re7(this, (byte) 0));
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
                throw new UnsupportedOperationException("Method not decompiled: defpackage.qe7.run():void");
            }
        });
    }

    public final nj7 N0(long j) {
        nj7 nj7Var;
        TLMethod<?> tLMethod;
        if (this.W4 == null) {
            this.W4 = new HashMap();
        }
        boolean p = getUserConfig().p();
        if (this.W4.containsKey(Long.valueOf(j))) {
            nj7Var = (nj7) this.W4.get(Long.valueOf(j));
            if (nj7Var == null || nj7Var.a == p) {
                return nj7Var;
            }
        } else {
            nj7Var = null;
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
        getConnectionsManager().sendRequest(tLMethod, new cx6(this, p, j, (byte) 1));
        return nj7Var;
    }

    public final String N1(TLRPC.Reaction reaction) {
        jgd jgdVar;
        boolean z;
        sp6 sp6Var = this.Y4;
        if (sp6Var == null || (jgdVar = (jgd) sp6Var.f(0L)) == null) {
            return null;
        }
        for (int i = 0; i < jgdVar.tags.size(); i++) {
            TLRPC.Reaction reaction2 = jgdVar.tags.get(i).reaction;
            Paint paint = bf9.T;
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
                return jgdVar.tags.get(i).title;
            }
        }
        return null;
    }

    public final boolean N2() {
        l2d c2 = c2(getUserConfig().e());
        if (c2 == null) {
            return false;
        }
        return !c2.sponsored_enabled;
    }

    public final void N3(defpackage.k2d r8, defpackage.bxb r9, org.telegram.ui.ActionBar.e r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk7.N3(k2d, bxb, org.telegram.ui.ActionBar.e, int):void");
    }

    public final void N4(xle xleVar, wle wleVar, boolean z, boolean z2) {
        TLRPC.TL_theme tL_theme;
        if (wleVar != null) {
            tL_theme = wleVar.r;
        } else {
            tL_theme = xleVar.J;
        }
        if (tL_theme != null) {
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLObject.id = tL_theme.id;
            tLObject.access_hash = tL_theme.access_hash;
            tLMethod.theme = tLObject;
            tLMethod.unsave = z2;
            getConnectionsManager().sendRequest(tLMethod, new bg1((byte) 2));
            getConnectionsManager().resumeNetworkMaybe();
        }
        if (!z2) {
            l2(xleVar, wleVar, z);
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
        jx2 contactsController = getContactsController();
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
        Utilities.e.b(new nw2(contactsController, (byte) 4));
        MediaController.x().j();
        dz7 notificationsController = getNotificationsController();
        notificationsController.w.clear();
        notificationsController.x.clear();
        notificationsController.U = false;
        dz7.o0.b(new ry7(notificationsController, (byte) 2));
        oha sendMessagesHelper = getSendMessagesHelper();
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
        t7a secretChatHelper = getSecretChatHelper();
        secretChatHelper.a.clear();
        secretChatHelper.e.clear();
        secretChatHelper.b.clear();
        secretChatHelper.c.clear();
        secretChatHelper.d.clear();
        secretChatHelper.f.clear();
        secretChatHelper.h.clear();
        secretChatHelper.n = false;
        zk6 locationController = getLocationController();
        locationController.M.clear();
        locationController.N.b();
        locationController.c.b();
        locationController.K.b();
        locationController.d.b();
        zk6.s();
        Utilities.d.b(new qk6(locationController, (byte) 2));
        zz6 mediaDataController = getMediaDataController();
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
            Utilities.e.b(new ln6((byte) 5));
        }
        mediaDataController.e0.clear();
        mediaDataController.r1 = false;
        mediaDataController.q1 = false;
        mediaDataController.m1.clear();
        mediaDataController.n1.clear();
        mediaDataController.o1.clear();
        mediaDataController.p1.clear();
        nm.h3(new mz6(mediaDataController, (byte) 5));
        mediaDataController.x1.b();
        mediaDataController.y1.b();
        mediaDataController.z1.edit().clear().apply();
        mediaDataController.u1.b();
        mediaDataController.l().edit().clear().apply();
        mediaDataController.B1.clear();
        mediaDataController.D1.clear();
        mediaDataController.E1.b();
        getColorPalette().a();
        this.o4.k();
        J1().a();
        c cVar = c.U[this.currentAccount];
        if (cVar != null) {
            fb5.A(cVar.N);
            cVar.K.clear();
            cVar.R.clear();
            WalletEngine2 walletEngine2 = cVar.b;
            if (walletEngine2 != null) {
                walletEngine2.close();
                cVar.b = null;
                cVar.d = null;
            }
            ka5 ka5Var = cVar.o;
            if (ka5Var != null) {
                ka5Var.b();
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
            pb5 pb5Var = cVar.t;
            if (pb5Var != null) {
                pb5Var.h();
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
        bb5 bb5Var = bb5.y[i4];
        if (bb5Var != null) {
            int i5 = bb5Var.a;
            if (bb5Var.e >= 0) {
                ConnectionsManager.getInstance(i5).cancelRequest(bb5Var.e, true);
                bb5Var.e = -1;
            }
            bb5Var.b();
            nm.r(bb5Var.h);
            nm.r(bb5Var.i);
            bb5Var.g = -1;
            bb5Var.f = null;
            bb5Var.r();
            bb5Var.m = -1L;
            bb5Var.j = 0;
            bb5Var.l = false;
            bb5Var.b = null;
            bb5Var.c = 0L;
            bb5Var.d = 0L;
            bb5Var.k = 0;
            bb5Var.v.clear();
            bb5.m(i5).edit().clear().apply();
        }
        bb5.m(i4).edit().clear().apply();
        xfb xfbVar = this.j0;
        if (xfbVar != null) {
            xfbVar.p();
        }
        o7f o7fVar = this.l0;
        if (o7fVar != null) {
            o7fVar.a();
        }
        Utilities.d.b(new tua(yua.n(this.currentAccount), (byte) 0));
        this.s3 = false;
        an3.J4[this.currentAccount] = false;
        this.c4.edit().clear().commit();
        this.e4.edit().putLong("lastGifLoadTime", 0L).putLong("lastStickersLoadTime", 0L).putLong("lastStickersLoadTimeMask", 0L).putLong("lastStickersLoadTimeFavs", 0L).commit();
        zt6.j(this.d4.edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("gifhint"), "reminderhint", "soundHint", "dcDomainName2", "webFileDatacenterId").remove("themehint").remove("showFiltersTooltip").remove("transcribeButtonPressed").commit();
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
        sj7[] sj7VarArr = this.Q;
        sj7VarArr[1] = null;
        sj7VarArr[0] = null;
        this.L0.clear();
        this.O0.clear();
        this.P0 = false;
        this.R0.clear();
        this.Q0 = false;
        this.f4 = false;
        Utilities.d.b(new ei7(this, (byte) 15));
        this.s0.clear();
        this.t0.clear();
        this.u0.clear();
        this.C0.clear();
        int i8 = 0;
        while (true) {
            sp6[] sp6VarArr = this.e0;
            if (i8 >= sp6VarArr.length) {
                break;
            }
            sp6 sp6Var = sp6VarArr[i8];
            if (sp6Var != null) {
                sp6Var.b();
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
        Utilities.d.b(new ei7(this, (byte) 16));
        if (this.V1 != null) {
            Utilities.d.a(this.V1);
            this.V1 = null;
        }
        h();
        nm.h3(new ei7(this, (byte) 17));
    }

    public final bxb O0(Long l) {
        return (bxb) this.b.get(l);
    }

    public final i9d O1(long j) {
        return P1(j, false);
    }

    public final void O3(int i) {
        boolean z;
        ArrayList arrayList;
        k2d f;
        if (i == 1) {
            Context context = a.b;
            int i2 = this.currentAccount;
            long e = getUserConfig().e();
            if (e == 0) {
                Object obj = fb5.g;
            } else {
                synchronized (fb5.g) {
                    ArrayList o = fb5.o(context, e);
                    int size = o.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = o.get(i3);
                        i3++;
                        new fb5(i2, context, (String) obj2).C();
                    }
                }
            }
            if (getUserConfig().d && apa.f.length() == 0) {
                ?? tLMethod = new TLMethod();
                tLMethod.other_uids = new ArrayList<>();
                tLMethod.token = apa.f;
                tLMethod.token_type = apa.e;
                for (int i4 = 0; i4 < 4; i4++) {
                    t9f h = t9f.h(i4);
                    if (i4 != this.currentAccount && h.o()) {
                        tLMethod.other_uids.add(Long.valueOf(h.e()));
                    }
                }
                getConnectionsManager().sendRequest(tLMethod, new bg1((byte) 2));
            }
            cnd cndVar = new cnd((byte) 16);
            ConnectionsManager connectionsManager = getConnectionsManager();
            yua n = yua.n(this.currentAccount);
            Utilities.d.b(new kz6(n, n.R.f(), new y57(connectionsManager, cndVar, (byte) 29), (byte) 25));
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
        ve4.a(ve4.k.d(this.currentAccount, 0, 0, false));
        f1i.a(this.currentAccount);
        ArrayList arrayList2 = (ArrayList) getNotificationCenter().a.get(ex7.J2);
        if (arrayList2 == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(arrayList2.size());
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ax7 ax7Var = (ax7) arrayList2.get(i5);
                if (ax7Var instanceof dx7) {
                    ax7Var = (ax7) ((dx7) ax7Var).b.get();
                }
                if (ax7Var != null) {
                    arrayList.add(ax7Var);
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
        if (t9f.w0 == this.currentAccount) {
            int i7 = 0;
            while (true) {
                if (i7 < 4) {
                    if (t9f.h(i7).o()) {
                        break;
                    }
                    i7++;
                } else {
                    i7 = -1;
                    break;
                }
            }
            if (i7 != -1) {
                t9f.w0 = i7;
                t9f.h(0).u(false);
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null) {
                    launchActivity.J();
                }
            }
        }
        getNotificationCenter().k(ex7.J2, new Object[0]);
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new zl7(messagesStorage, false, (byte) 1));
        O();
        jx2 contactsController = getContactsController();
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
                        if (t9f.h(i9).f() != null) {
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

    public final void O4(defpackage.xle r20, defpackage.wle r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk7.O4(xle, wle):void");
    }

    public final void O5(boolean z, boolean z2) {
        p7d p7dVar = this.w5;
        if (p7dVar != null) {
            p7dVar.open_external_browser = z;
            p7dVar.display_close_button = z2;
            j5(p7dVar);
        }
        ?? tLMethod = new TLMethod();
        tLMethod.open_external_browser = z;
        tLMethod.display_close_button = z2;
        getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new sf7(this, (byte) 1));
    }

    public final void P(ek7 ek7Var) {
        TLMethod<?> tLMethod;
        if (ek7Var.b != 0 && ek7Var.c == 0) {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.msg_id = (int) ek7Var.b;
            tLMethod2.peer = n1(ek7Var.a);
            tLMethod2.read_max_id = ek7Var.d;
            getConnectionsManager().sendRequest(tLMethod2, new bg1((byte) 2));
            return;
        }
        boolean B = gj3.B(ek7Var.a);
        long j = ek7Var.a;
        if (!B) {
            g8c n1 = n1(j);
            if (ek7Var.c != 0) {
                ?? tLMethod3 = new TLMethod();
                tLMethod3.parent_peer = n1(ek7Var.a);
                tLMethod3.peer = n1(ek7Var.c);
                tLMethod3.max_id = ek7Var.d;
                tLMethod = tLMethod3;
            } else if (n1 instanceof i8c) {
                ?? tLMethod4 = new TLMethod();
                tLMethod4.channel = j1(-ek7Var.a);
                tLMethod4.max_id = ek7Var.d;
                tLMethod = tLMethod4;
            } else {
                ?? tLMethod5 = new TLMethod();
                tLMethod5.peer = n1;
                tLMethod5.max_id = ek7Var.d;
                tLMethod = tLMethod5;
            }
            getConnectionsManager().sendRequest(tLMethod, new re7(this, (byte) 26));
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
            tLMethod6.max_date = ek7Var.e;
            getConnectionsManager().sendRequest(tLMethod6, new bg1((byte) 2));
        }
    }

    public final dxb P0(long j) {
        return (dxb) this.h1.f(j);
    }

    public final i9d P1(long j, boolean z) {
        sp6 sp6Var;
        bxb O0;
        if (z) {
            sp6Var = this.A1;
        } else {
            sp6Var = this.z1;
        }
        sp6 sp6Var2 = sp6Var;
        ik7 ik7Var = (ik7) sp6Var2.f(j);
        if (ik7Var != null) {
            return ik7Var.a;
        }
        if (!z && ((O0 = O0(Long.valueOf(-j))) == null || !qe2.k(O0))) {
            return null;
        }
        ?? obj = new Object();
        sp6Var2.k(j, obj);
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(j);
        tLMethod.for_live_stories = z;
        getConnectionsManager().sendRequest(tLMethod, new ju0(this, sp6Var2, j, (ik7) obj, z));
        return null;
    }

    public final boolean P2(long j) {
        String str = "dialog_bar_vis3" + j;
        SharedPreferences sharedPreferences = this.c4;
        if (sharedPreferences.getInt(str, 0) != 2 || (!zt6.y("dialog_bar_report", j, sharedPreferences, false) && !zt6.y("dialog_bar_block", j, sharedPreferences, false))) {
            return false;
        }
        return true;
    }

    public final boolean P3(long j, boolean z, g8c g8cVar, long j2) {
        g8c g8cVar2;
        NativeByteBuffer nativeByteBuffer;
        long B;
        g0c g0cVar = (g0c) this.W.f(j);
        if (g0cVar != null) {
            if (g0cVar.pinned == z) {
                return true;
            }
            int i = g0cVar.folder_id;
            ArrayList Y0 = Y0(i);
            g0cVar.pinned = z;
            if (z) {
                int i2 = 0;
                for (int i3 = 0; i3 < Y0.size(); i3++) {
                    g0c g0cVar2 = (g0c) Y0.get(i3);
                    if (!(g0cVar2 instanceof s0c)) {
                        if (!g0cVar2.pinned) {
                            if (g0cVar2.id != this.x2) {
                                break;
                            }
                        } else {
                            i2 = Math.max(g0cVar2.pinnedNum, i2);
                        }
                    }
                }
                g0cVar.pinnedNum = i2 + 1;
            } else {
                g0cVar.pinnedNum = 0;
            }
            NativeByteBuffer nativeByteBuffer2 = null;
            m5(null);
            if (!z && !Y0.isEmpty() && h50.g(1, Y0) == g0cVar && !this.Z1.get(i)) {
                sh4.v(1, Y0);
            }
            getNotificationCenter().k(ex7.r, new Object[0]);
            if (!gj3.B(j) && j2 != -1) {
                ?? tLMethod = new TLMethod();
                tLMethod.pinned = z;
                if (g8cVar == null) {
                    g8cVar2 = n1(j);
                } else {
                    g8cVar2 = g8cVar;
                }
                if (!(g8cVar2 instanceof o8c)) {
                    ?? tLObject = new TLObject();
                    tLObject.peer = g8cVar2;
                    tLMethod.peer = tLObject;
                    if (j2 == 0) {
                        try {
                            nativeByteBuffer = new NativeByteBuffer(g8cVar2.getObjectSize() + 16);
                        } catch (Exception e) {
                            e = e;
                        }
                        try {
                            nativeByteBuffer.writeInt32(4);
                            nativeByteBuffer.writeInt64(j);
                            nativeByteBuffer.writeBool(z);
                            g8cVar2.serializeToStream(nativeByteBuffer);
                        } catch (Exception e2) {
                            e = e2;
                            nativeByteBuffer2 = nativeByteBuffer;
                            ug4.g(e, true);
                            nativeByteBuffer = nativeByteBuffer2;
                            B = getMessagesStorage().B(nativeByteBuffer);
                            getConnectionsManager().sendRequest(tLMethod, new pe7(this, B, (byte) 10));
                            cn7 messagesStorage = getMessagesStorage();
                            messagesStorage.a.b(new cl7(messagesStorage, g0cVar.pinnedNum, j, (byte) 3));
                            return true;
                        }
                        B = getMessagesStorage().B(nativeByteBuffer);
                    } else {
                        B = j2;
                    }
                    getConnectionsManager().sendRequest(tLMethod, new pe7(this, B, (byte) 10));
                }
            }
            cn7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new cl7(messagesStorage2, g0cVar.pinnedNum, j, (byte) 3));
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

    public final void Q(Activity activity, bxb bxbVar, e eVar, tm7 tm7Var) {
        ze zeVar;
        ?? tLMethod = new TLMethod();
        tLMethod.channel = k1(bxbVar);
        if (activity != null) {
            zeVar = new ze(3, null, activity);
        } else {
            zeVar = null;
        }
        int sendRequest = getConnectionsManager().sendRequest(tLMethod, new ip0(this, activity, zeVar, tm7Var, eVar, (Object) tLMethod, (byte) 3));
        if (zeVar != null) {
            zeVar.setOnCancelListener(new dh7(this, sendRequest, (byte) 1));
            try {
                zeVar.r(400L);
            } catch (Exception unused) {
            }
        }
    }

    public final int Q0(long j) {
        dxb P0 = w1(this.currentAccount).P0(-j);
        if (P0 != null && (!(P0 instanceof yxb) ? (P0.flags2 & 8192) != 0 : (P0.flags & 1048576) != 0)) {
            return P0.reactions_limit;
        }
        return this.r4.B3.f();
    }

    public final long Q1(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i > 0) {
            if (j == getUserConfig().e()) {
                return 0L;
            }
            l2d c2 = c2(j);
            if (c2 != null) {
                return c2.send_paid_messages_stars;
            }
            k2d b2 = b2(Long.valueOf(j));
            if (b2 != null && b2.send_paid_messages_stars > 0) {
                return gj3.j(R2(b2.id));
            }
        } else if (i < 0) {
            long j2 = -j;
            bxb O0 = O0(Long.valueOf(j2));
            if (qe2.N(O0)) {
                return 0L;
            }
            if (qe2.p0(O0) && qe2.A(this.currentAccount, O0, 24)) {
                return 0L;
            }
            dxb P0 = P0(j2);
            if (P0 != null) {
                return P0.send_paid_messages_stars;
            }
            if (O0 != null) {
                return O0.send_paid_messages_stars;
            }
        }
        return 0L;
    }

    public final boolean Q2(long j) {
        if (j != 0 && !gj3.B(j) && j != getUserConfig().e()) {
            String str = "dialog_bar_vis3" + j;
            SharedPreferences sharedPreferences = this.c4;
            if (sharedPreferences.getInt(str, 0) == 2 && zt6.y("dialog_bar_report", j, sharedPreferences, false) && !zt6.y("dialog_bar_replied", j, sharedPreferences, false)) {
                return true;
            }
        }
        return false;
    }

    public final void Q3(bxb bxbVar, k2d k2dVar, int i, boolean z, boolean z2, boolean z3) {
        long j;
        if (bxbVar == null && k2dVar == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        if (bxbVar != null) {
            j = -bxbVar.id;
        } else {
            j = k2dVar.id;
        }
        tLMethod.peer = n1(j);
        tLMethod.id = i;
        tLMethod.unpin = z;
        tLMethod.silent = !z3;
        tLMethod.pm_oneside = z2;
        getConnectionsManager().sendRequest(tLMethod, new ni7(this, i, bxbVar, k2dVar, z));
    }

    public final void Q4(java.io.File r10, defpackage.tle r11, boolean r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk7.Q4(java.io.File, tle, boolean, long):void");
    }

    public final void R(Context context, long j, e eVar, wm7 wm7Var, ac2 ac2Var) {
        ze zeVar;
        ?? tLMethod = new TLMethod();
        tLMethod.chat_id = j;
        if (context != null) {
            zeVar = new ze(3, null, context);
        } else {
            zeVar = null;
        }
        int sendRequest = getConnectionsManager().sendRequest(tLMethod, new ch7(this, context, zeVar, wm7Var, j, ac2Var, eVar, (x3e) tLMethod));
        if (zeVar != null) {
            zeVar.setOnCancelListener(new dh7(this, sendRequest, (byte) 0));
            try {
                zeVar.show();
            } catch (Exception unused) {
            }
        }
    }

    public final qj7 R0(long j) {
        LongSparseArray longSparseArray = this.p5;
        qj7 qj7Var = (qj7) longSparseArray.get(j);
        if (qj7Var == null) {
            qj7 qj7Var2 = new qj7(this.currentAccount, j);
            longSparseArray.put(j, qj7Var2);
            return qj7Var2;
        }
        return qj7Var;
    }

    public final jk7 R1(long j) {
        sp6 sp6Var = this.y1;
        jk7 jk7Var = (jk7) sp6Var.f(j);
        if (jk7Var != null && (jk7Var.d || Math.abs(SystemClock.elapsedRealtime() - jk7Var.c) <= 300000)) {
            return jk7Var;
        }
        if (j >= 0 ? !faf.v(b2(Long.valueOf(j))) : !qe2.T(O0(Long.valueOf(-j)))) {
            return null;
        }
        ?? obj = new Object();
        obj.d = true;
        sp6Var.k(j, obj);
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(j);
        getConnectionsManager().sendRequest(tLMethod, new eg7(this, j, (Object) obj, (byte) 0));
        return null;
    }

    public final koc R2(long j) {
        if (!getUserConfig().p() && getUserConfig().e() != j) {
            koc kocVar = (koc) this.b5.f(j);
            if (kocVar != null) {
                return kocVar;
            }
            k2d b2 = b2(Long.valueOf(j));
            if (b2 == null || b2.contact_require_premium || b2.send_paid_messages_stars != 0) {
                l2d c2 = c2(j);
                if (c2 != null) {
                    return faf.q(c2);
                }
                s1(j);
                this.c5.add(Long.valueOf(j));
                ze7 ze7Var = this.d5;
                nm.r(ze7Var);
                nm.i3(ze7Var, 60L);
            }
        }
        return null;
    }

    public final boolean R3() {
        if (this.r4.s3.f && !getUserConfig().p()) {
            return true;
        }
        return false;
    }

    public final void R4(k2d k2dVar, String str) {
        if (k2dVar == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.bot = u1(k2dVar);
        tLMethod.peer = n1(k2dVar.id);
        tLMethod.start_param = str;
        tLMethod.random_id = Utilities.b.nextLong();
        getConnectionsManager().sendRequest(tLMethod, new re7(this, (byte) 2));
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
                k2d b2 = b2((Long) arrayList.get(i3));
                if (b2 != null) {
                    tLMethod.users.add(u1(b2));
                }
            }
            return getConnectionsManager().sendRequest(tLMethod, new oe5(this, eVar, tLMethod, (byte) 19), 2);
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
                x6c x6cVar = new x6c((byte) 0);
                tLMethod2.geo_point = x6cVar;
                x6cVar.lat = location.getLatitude();
                tLMethod2.geo_point._long = location.getLongitude();
                tLMethod2.address = str3;
                tLMethod2.flags |= 4;
            }
            return getConnectionsManager().sendRequest(tLMethod2, new oe5(this, eVar, tLMethod2, (byte) 20), 2);
        }
    }

    public final fh6 S0(long j) {
        bxb O0;
        ?? obj = new Object();
        ArrayList arrayList = (ArrayList) this.x.f(j);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                g0c g0cVar = (g0c) arrayList.get(i);
                long j2 = g0cVar.id;
                boolean z = true;
                if (j2 < 0 && (O0 = O0(Long.valueOf(-j2))) != null && (O0.forum || (O0.monoforum && qe2.A(this.currentAccount, O0, 24)))) {
                    w1(this.currentAccount).m4.i(O0.id);
                    int i2 = obj.a;
                    int[] iArr = wwe.w;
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
                    int i5 = g0cVar.unread_count;
                    obj.a = i4 + i5;
                    obj.b += g0cVar.unread_mentions_count;
                    obj.c += g0cVar.unread_reactions_count;
                    obj.d += g0cVar.unread_poll_votes_count;
                    boolean z3 = obj.e;
                    if (!z3 && i5 > 0) {
                        obj.e = z3 | (!t2(g0cVar.id, 0L, null));
                    }
                }
            }
        }
        return obj;
    }

    public final xfb S1() {
        xfb xfbVar = this.j0;
        if (xfbVar != null) {
            return xfbVar;
        }
        synchronized (D5[this.currentAccount]) {
            xfb xfbVar2 = this.j0;
            if (xfbVar2 != null) {
                return xfbVar2;
            }
            xfb xfbVar3 = new xfb(this.currentAccount);
            this.j0 = xfbVar3;
            return xfbVar3;
        }
    }

    public final boolean S3() {
        return this.r4.s3.f;
    }

    public final void S4(final TLMethod tLMethod, final ArrayList arrayList, final zdd zddVar, final zdd zddVar2, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final SparseArray sparseArray, final ArrayList arrayList5, final HashMap hashMap, final HashSet hashSet, final Runnable runnable) {
        getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z = tLObject instanceof pdd;
                final ArrayList arrayList6 = arrayList3;
                final ArrayList arrayList7 = arrayList2;
                final zdd zddVar3 = zddVar;
                final zdd zddVar4 = zddVar2;
                if (z) {
                    arrayList6.addAll(((pdd) tLObject).chats);
                } else if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        arrayList7.add((k2d) vector.objects.get(i));
                    }
                } else if (tLObject instanceof ofd) {
                    ofd ofdVar = (ofd) tLObject;
                    zddVar3.dialogs.addAll(ofdVar.dialogs);
                    zddVar3.messages.addAll(ofdVar.messages);
                    zddVar4.dialogs.addAll(ofdVar.dialogs);
                    zddVar4.messages.addAll(ofdVar.messages);
                    arrayList7.addAll(ofdVar.users);
                    arrayList6.addAll(ofdVar.chats);
                }
                ArrayList arrayList8 = arrayList;
                arrayList8.remove(tLMethod);
                if (arrayList8.isEmpty()) {
                    final cn7 messagesStorage = mk7.this.getMessagesStorage();
                    js3 js3Var = messagesStorage.a;
                    final ArrayList arrayList9 = arrayList4;
                    final SparseArray sparseArray2 = sparseArray;
                    final ArrayList arrayList10 = arrayList5;
                    final HashMap hashMap2 = hashMap;
                    final HashSet hashSet2 = hashSet;
                    final Runnable runnable2 = runnable;
                    js3Var.b(new Runnable() {
                        @Override
                        public final void run() {
                            cn7.this.e1(zddVar3, zddVar4, arrayList7, arrayList6, arrayList9, sparseArray2, arrayList10, hashMap2, hashSet2, runnable2);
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
            ug4.g(e, true);
            nativeByteBuffer = nativeByteBuffer2;
            return getMessagesStorage().B(nativeByteBuffer);
        }
        return getMessagesStorage().B(nativeByteBuffer);
    }

    public final void T0(ubf ubfVar) {
        if (this.k5 != null && System.currentTimeMillis() - this.j5 < 3600000) {
            if (ubfVar != null) {
                ubfVar.a(this.k5);
                return;
            }
            return;
        }
        ArrayList arrayList = this.i5;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.i5 = arrayList;
        }
        if (ubfVar != null) {
            arrayList.add(ubfVar);
        }
        if (this.h5) {
            return;
        }
        this.h5 = true;
        getConnectionsManager().sendRequest(new cnd((byte) 6), new re7(this, (byte) 23));
    }

    public final boolean T2(boolean z) {
        ArrayList<c5d> arrayList;
        int i;
        p7d p7dVar = this.w5;
        if (p7dVar == null) {
            return false;
        }
        if (z) {
            arrayList = p7dVar.external_exceptions;
        } else {
            arrayList = p7dVar.inapp_exceptions;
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
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.L(new ql7(messagesStorage, 0, j, j2, (byte) 5));
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(j);
        tLMethod.participant = n1(j2);
        getConnectionsManager().sendRequestTyped(tLMethod, new lr0((byte) 0));
    }

    public final g0c U0(long j) {
        return (g0c) this.W.f(j);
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

    public final boolean U2() {
        p7d p7dVar = this.w5;
        if (p7dVar != null && !p7dVar.open_external_browser) {
            return true;
        }
        return false;
    }

    public final void U3(int r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk7.U3(int, long):void");
    }

    public final boolean U4(final int r17, int r18, final long r19, final long r21, java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk7.U4(int, int, long, long, java.lang.String):boolean");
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

    public final o7f V1() {
        o7f o7fVar = this.l0;
        if (o7fVar != null) {
            return o7fVar;
        }
        synchronized (D5[this.currentAccount]) {
            o7f o7fVar2 = this.l0;
            if (o7fVar2 != null) {
                return o7fVar2;
            }
            o7f o7fVar3 = new o7f(this.currentAccount);
            this.l0 = o7fVar3;
            return o7fVar3;
        }
    }

    public final boolean V2(String str) {
        boolean i2;
        p7d p7dVar = this.w5;
        if (p7dVar != null && str != null) {
            String L0 = nm.L0(str, false);
            if (L0 == null) {
                L0 = nm.L0("//".concat(str), false);
            }
            if (p7dVar.open_external_browser) {
                i2 = !i2(L0, p7dVar.inapp_exceptions);
            } else {
                i2 = i2(L0, p7dVar.external_exceptions);
            }
            if (!i2) {
                return true;
            }
        }
        return false;
    }

    public final boolean V3(TLRPC.Message message) {
        iic iicVar;
        if (message == null || gj3.n(message.peer_id) != getUserConfig().e() || (iicVar = message.reactions) == null || !iicVar.reactions_as_tags || iicVar.results == null) {
            return false;
        }
        long Y1 = dc7.Y1(getUserConfig().e(), message);
        boolean z = false;
        for (int i = 0; i < message.reactions.results.size(); i++) {
            if (L5(Y1, af9.e(message.reactions.results.get(i).reaction), false)) {
                z = true;
            }
        }
        return z;
    }

    public final void V4(int i, long j) {
        ?? tLMethod = new TLMethod();
        tLMethod.boosts = i;
        tLMethod.channel = j1(j);
        getConnectionsManager().sendRequest(tLMethod, new pe7(this, j, (byte) 15));
    }

    public final void W(long r33, int r35, int r36, int r37, boolean r38, defpackage.g8c r39, long r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk7.W(long, int, int, int, boolean, g8c, long):void");
    }

    public final vj7 W0(long j) {
        sp6 sp6Var = this.I4;
        vj7 vj7Var = (vj7) sp6Var.f(j);
        if (vj7Var == null) {
            vj7 vj7Var2 = new vj7(this, j);
            sp6Var.k(j, vj7Var2);
            return vj7Var2;
        }
        return vj7Var;
    }

    public final boolean W2() {
        if (!U2()) {
            p7d p7dVar = this.w5;
            if (p7dVar == null || p7dVar.display_close_button) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void W3(LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2) {
        nm.h3(new un6(this, longSparseIntArray, longSparseIntArray2, (byte) 28));
    }

    public final void W4(int i, long j) {
        SharedPreferences.Editor edit = this.d4.edit();
        edit.putInt("chatPendingRequests" + j, i).apply();
    }

    public final void X(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, int i, boolean z, int i2) {
        Y(arrayList, arrayList2, encryptedChat, j, z, i2, false, 0L, null, i);
    }

    public final int X0(g0c g0cVar) {
        if (g0cVar == null) {
            return 0;
        }
        int i = g0cVar.unread_count;
        bxb O0 = O0(Long.valueOf(-g0cVar.id));
        if (O0 != null && (O0.forum || O0.monoforum)) {
            this.m4.i(-g0cVar.id);
            return wwe.w[0];
        }
        return i;
    }

    public final void X3(long j, g9d g9dVar) {
        sp6 sp6Var = new sp6(g9dVar.participants.size());
        for (int i = 0; i < g9dVar.participants.size(); i++) {
            TLRPC.ChannelParticipant channelParticipant = g9dVar.participants.get(i);
            sp6Var.k(dc7.G1(channelParticipant.peer), channelParticipant);
        }
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new oj6(messagesStorage, j, sp6Var, (byte) 11));
        nm.h3(new c81((Object) this, j, (Object) sp6Var, false, (byte) 5));
    }

    public final void X4(boolean z) {
        z5d z5dVar = this.k5;
        if (z5dVar != null) {
            if (!z5dVar.sensitive_can_change) {
                return;
            }
            z5dVar.sensitive_enabled = z;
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
        getConnectionsManager().sendRequest(tLMethod, new bg1((byte) 4));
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

    public final void Y2(defpackage.fbd r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk7.Y2(fbd):void");
    }

    public final void Y3(final ydd yddVar, final ArrayList arrayList, final ArrayList arrayList2, final int i, final int i2, final int i3, final int i4, final boolean z, final boolean z2, final boolean z3) {
        Utilities.d.b(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.tg7.run():void");
            }
        });
    }

    public final void Y4(long j, int i, ArrayList arrayList, int i2, Boolean bool, fa2 fa2Var, ea2 ea2Var) {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(-j);
        if (i != 2 && !arrayList.isEmpty()) {
            if (i == 0) {
                tLMethod.available_reactions = new TLObject();
            } else {
                bzb bzbVar = new bzb();
                tLMethod.available_reactions = bzbVar;
                bzbVar.reactions.addAll(arrayList);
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
        getConnectionsManager().sendRequest(tLMethod, new ut2(this, j, tLMethod, ea2Var, fa2Var, (byte) 1));
        dxb P0 = P0(j);
        if (P0 != null) {
            if (P0 instanceof exb) {
                P0.flags2 |= 8192;
            } else {
                P0.flags |= 1048576;
            }
            P0.reactions_limit = i2;
            if (bool != null) {
                P0.paid_reactions_available = bool.booleanValue();
            }
            getMessagesStorage().U1(P0, false);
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
        long B;
        czd czdVar;
        boolean z8;
        NativeByteBuffer nativeByteBuffer4;
        NativeByteBuffer nativeByteBuffer5;
        long B2;
        ctd ctdVar;
        boolean z9;
        NativeByteBuffer nativeByteBuffer6;
        NativeByteBuffer nativeByteBuffer7;
        long B3;
        hzd hzdVar;
        boolean z10;
        NativeByteBuffer nativeByteBuffer8;
        NativeByteBuffer nativeByteBuffer9;
        boolean z11;
        long B4;
        lzd lzdVar;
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
                if (j6 != 0 && gj3.y(j6)) {
                    bxb O0 = O0(Long.valueOf(-j6));
                    if (qe2.T(O0)) {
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
                    getMessagesStorage().U0(j6, arrayList, true, false, 1, 0);
                    j6 = j;
                    i4 = i2;
                    c = 5;
                } else if (z6) {
                    if (i == 5) {
                        jb9 f = jb9.f(this.currentAccount);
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
                                    ib9 ib9Var = (ib9) arrayList5.get(i7);
                                    c2 = c3;
                                    if (ib9Var.h.contains(num2)) {
                                        ib9Var.h.remove(num2);
                                        if (ib9Var.a() <= 0) {
                                            arrayList5.remove(ib9Var);
                                        }
                                        ex7.f(f.a).k(ex7.H1, new Object[0]);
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
                    getMessagesStorage().U0(j6, arrayList, true, false, 5, i4);
                } else {
                    c = 5;
                    if (z7) {
                        j6 = j;
                        i4 = i2;
                        getMessagesStorage().U0(j6, arrayList, true, false, 9, i4);
                    } else {
                        if (j4 == 0) {
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                dc7 dc7Var = (dc7) this.a0.get(((Integer) arrayList.get(i8)).intValue());
                                if (dc7Var != null) {
                                    dc7Var.Z = true;
                                }
                            }
                        } else {
                            w3(arrayList, j);
                        }
                        i4 = i2;
                        getMessagesStorage().U0(j, arrayList, true, z, 0, i4);
                        j6 = j;
                        j3 = j4;
                        getMessagesStorage().Y1(j6, j3, arrayList, null);
                        ex7 notificationCenter = getNotificationCenter();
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
                        notificationCenter.k(ex7.v, objArr);
                    }
                }
                j3 = j4;
                ex7 notificationCenter2 = getNotificationCenter();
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
                notificationCenter2.k(ex7.v, objArr2);
            } else {
                i4 = i2;
                b = 3;
                if (tLMethod instanceof ctd) {
                    j3 = ((ctd) tLMethod).channel.channel_id;
                } else {
                    j3 = 0;
                }
                arrayList3 = null;
            }
            if (!z2) {
                if (z4) {
                    if (tLMethod instanceof lzd) {
                        lzdVar = (lzd) tLMethod;
                        B4 = j2;
                        b2 = 1;
                    } else {
                        lzd lzdVar2 = new lzd();
                        lzdVar2.id = arrayList3;
                        lzdVar2.peer = n1(j6);
                        try {
                            nativeByteBuffer9 = new NativeByteBuffer(lzdVar2.getObjectSize() + 12);
                        } catch (Exception e) {
                            e = e;
                            z10 = true;
                            nativeByteBuffer8 = null;
                        }
                        try {
                            nativeByteBuffer9.writeInt32(24);
                            nativeByteBuffer9.writeInt64(j6);
                            lzdVar2.serializeToStream(nativeByteBuffer9);
                            z11 = true;
                        } catch (Exception e2) {
                            e = e2;
                            nativeByteBuffer8 = nativeByteBuffer9;
                            z10 = true;
                            ug4.g(e, z10);
                            nativeByteBuffer9 = nativeByteBuffer8;
                            z11 = z10;
                            B4 = getMessagesStorage().B(nativeByteBuffer9);
                            lzdVar = lzdVar2;
                            b2 = z11;
                            getConnectionsManager().sendRequest(lzdVar, new pe7(this, B4, b2));
                        }
                        B4 = getMessagesStorage().B(nativeByteBuffer9);
                        lzdVar = lzdVar2;
                        b2 = z11;
                    }
                    getConnectionsManager().sendRequest(lzdVar, new pe7(this, B4, b2));
                } else if (z6) {
                    if (tLMethod instanceof hzd) {
                        hzdVar = (hzd) tLMethod;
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
                                ug4.g(e, z9);
                                nativeByteBuffer7 = nativeByteBuffer6;
                                B3 = getMessagesStorage().B(nativeByteBuffer7);
                                hzdVar = tLMethod2;
                                getConnectionsManager().sendRequest(hzdVar, new pe7(this, B3, (byte) 2));
                            }
                        } catch (Exception e4) {
                            e = e4;
                            z9 = true;
                            nativeByteBuffer6 = null;
                        }
                        B3 = getMessagesStorage().B(nativeByteBuffer7);
                        hzdVar = tLMethod2;
                    }
                    getConnectionsManager().sendRequest(hzdVar, new pe7(this, B3, (byte) 2));
                } else if (j3 != 0) {
                    if (tLMethod != null) {
                        ctdVar = (ctd) tLMethod;
                        B2 = j2;
                    } else {
                        ctd ctdVar2 = new ctd();
                        ctdVar2.id = arrayList3;
                        ctdVar2.channel = j1(j3);
                        try {
                            nativeByteBuffer5 = new NativeByteBuffer(ctdVar2.getObjectSize() + 12);
                        } catch (Exception e5) {
                            e = e5;
                            z8 = true;
                            nativeByteBuffer4 = null;
                        }
                        try {
                            nativeByteBuffer5.writeInt32(24);
                            nativeByteBuffer5.writeInt64(j6);
                            ctdVar2.serializeToStream(nativeByteBuffer5);
                        } catch (Exception e6) {
                            e = e6;
                            nativeByteBuffer4 = nativeByteBuffer5;
                            z8 = true;
                            ug4.g(e, z8);
                            nativeByteBuffer5 = nativeByteBuffer4;
                            B2 = getMessagesStorage().B(nativeByteBuffer5);
                            ctdVar = ctdVar2;
                            getConnectionsManager().sendRequest(ctdVar, new if7(this, j3, B2, (byte) 0));
                        }
                        B2 = getMessagesStorage().B(nativeByteBuffer5);
                        ctdVar = ctdVar2;
                    }
                    getConnectionsManager().sendRequest(ctdVar, new if7(this, j3, B2, (byte) 0));
                } else {
                    if (arrayList2 != null && encryptedChat != null && !arrayList2.isEmpty()) {
                        nativeByteBuffer = null;
                        getSecretChatHelper().t(encryptedChat, arrayList2, null);
                    } else {
                        nativeByteBuffer = null;
                    }
                    if (tLMethod instanceof czd) {
                        czdVar = (czd) tLMethod;
                        B = j2;
                    } else {
                        czd czdVar2 = new czd();
                        czdVar2.id = arrayList3;
                        czdVar2.revoke = z;
                        try {
                            nativeByteBuffer3 = new NativeByteBuffer(czdVar2.getObjectSize() + 12);
                            try {
                                nativeByteBuffer3.writeInt32(24);
                                nativeByteBuffer3.writeInt64(j6);
                                czdVar2.serializeToStream(nativeByteBuffer3);
                            } catch (Exception e7) {
                                e = e7;
                                nativeByteBuffer2 = nativeByteBuffer3;
                                ug4.g(e, true);
                                nativeByteBuffer3 = nativeByteBuffer2;
                                B = getMessagesStorage().B(nativeByteBuffer3);
                                czdVar = czdVar2;
                                getConnectionsManager().sendRequest(czdVar, new pe7(this, B, b));
                            }
                        } catch (Exception e8) {
                            e = e8;
                            nativeByteBuffer2 = nativeByteBuffer;
                        }
                        B = getMessagesStorage().B(nativeByteBuffer3);
                        czdVar = czdVar2;
                    }
                    getConnectionsManager().sendRequest(czdVar, new pe7(this, B, b));
                }
            }
        }
    }

    public final void Z0() {
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.K();
        int i = messagesStorage.r;
        cn7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.K();
        int i2 = messagesStorage2.n;
        cn7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.K();
        a1(i, i2, messagesStorage3.s, false);
    }

    public final void Z3(final defpackage.ifd r50, final int r51, long r52, final long r54, final int r56, final int r57, final int r58, final boolean r59, final int r60, final int r61, final int r62, final int r63, final int r64, final int r65, final boolean r66, final int r67, long r68, final int r70, final boolean r71, final int r72, final boolean r73, final boolean r74, final defpackage.xqe r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk7.Z3(ifd, int, long, long, int, int, int, boolean, int, int, int, int, int, int, boolean, int, long, int, boolean, int, boolean, boolean, xqe):void");
    }

    public final void Z4(long j, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar) {
        if (tL_chatBannedRights == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(-j);
        tLMethod.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequestTypedAndProcessUpdates(tLMethod, new lc((byte) 0), new mi7(this, j, eVar, (qzd) tLMethod, z));
    }

    public final void a(long j, boolean z) {
        g0c g0cVar = (g0c) this.W.f(j);
        if (g0cVar == null) {
            return;
        }
        if (z) {
            this.A0.k(j, g0cVar);
        } else {
            this.z0.k(j, g0cVar);
            this.y.remove(g0cVar);
            m5(null);
        }
        getNotificationCenter().k(ex7.r, Boolean.TRUE);
    }

    public final void a0(long j, long j2, ArrayList arrayList) {
        getMessagesStorage().a.b(new df7(this, arrayList, j2, j));
    }

    public final void a1(int i, int i2, int i3, boolean z) {
        if (!yua.n(this.currentAccount).a) {
            p4(apa.e, apa.f);
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.K();
            if (messagesStorage.r == 0) {
                f3();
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
                if (z21.a) {
                    StringBuilder p = eu2.p("start getDifference with date = ", i2, " pts = ", i, " qts = ");
                    p.append(i3);
                    ug4.b(p.toString());
                    ug4.b("getDifference: isUpdating = true");
                }
                getConnectionsManager().setIsUpdating(true);
                getConnectionsManager().sendRequest(tLMethod, new jv6(this, i2, i3, (byte) 1));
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

    public final void a3(int r64, java.util.ArrayList r65, java.util.ArrayList r66, java.util.ArrayList r67, java.util.ArrayList r68, defpackage.sp6 r69, int r70, org.telegram.messenger.support.LongSparseIntArray r71, defpackage.sp6 r72, defpackage.sp6 r73, java.util.ArrayList r74, defpackage.sp6 r75, defpackage.sp6 r76, defpackage.u74 r77, defpackage.sp6 r78, boolean r79, java.util.ArrayList r80, java.util.ArrayList r81, defpackage.sp6 r82, defpackage.sp6 r83, defpackage.sp6 r84, java.util.ArrayList r85) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk7.a3(int, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, sp6, int, org.telegram.messenger.support.LongSparseIntArray, sp6, sp6, java.util.ArrayList, sp6, sp6, u74, sp6, boolean, java.util.ArrayList, java.util.ArrayList, sp6, sp6, sp6, java.util.ArrayList):void");
    }

    public final void a4(int i, int i2, long j) {
        if (z21.a) {
            nu8.r(j, eu2.p("processNewChannelDifferenceParams pts = ", i, " pts_count = ", i2, " channeldId = "));
        }
        LongSparseIntArray longSparseIntArray = this.U0;
        int i3 = longSparseIntArray.get(j);
        if (i3 == 0) {
            i3 = getMessagesStorage().Q(j);
            if (i3 == 0) {
                i3 = 1;
            }
            longSparseIntArray.put(j, i3);
        }
        if (i3 + i2 == i) {
            if (z21.a) {
                ug4.b("APPLY CHANNEL PTS");
            }
            longSparseIntArray.put(j, i);
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new cl7(messagesStorage, i, j, (byte) 5));
        } else if (i3 != i) {
            LongSparseLongArray longSparseLongArray = this.T0;
            long j2 = longSparseLongArray.get(j);
            if (!((Boolean) this.V0.g(j, Boolean.FALSE)).booleanValue() && j2 != 0 && Math.abs(System.currentTimeMillis() - j2) > 1500) {
                K0(j);
                return;
            }
            if (z21.a) {
                ug4.b("ADD CHANNEL UPDATE TO QUEUE pts = " + i + " pts_count = " + i2);
            }
            if (j2 == 0) {
                longSparseLongArray.put(j, System.currentTimeMillis());
            }
            y1d y1dVar = new y1d();
            y1dVar.pts = i;
            y1dVar.pts_count = i2;
            y1dVar.chat_id = j;
            sp6 sp6Var = this.S0;
            ArrayList arrayList = (ArrayList) sp6Var.f(j);
            if (arrayList == null) {
                arrayList = zt6.s(sp6Var, j);
            }
            arrayList.add(y1dVar);
        }
    }

    public final void a5(int i, long j) {
        l2d l2dVar;
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(j);
        tLMethod.period = i;
        getConnectionsManager().sendRequest(tLMethod, new re7(this, (byte) 5));
        g0c g0cVar = (g0c) getMessagesController().W.f(j);
        if (g0cVar != null) {
            g0cVar.ttl_period = i;
        }
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new cl7(messagesStorage, i, j, (byte) 1));
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        dxb dxbVar = null;
        if (i2 > 0) {
            l2dVar = c2(j);
            if (l2dVar != null) {
                l2dVar.ttl_period = i;
                l2dVar.flags |= 16384;
            }
        } else {
            dxb P0 = P0(-j);
            if (P0 != null) {
                P0.ttl_period = i;
                boolean z = P0 instanceof exb;
                int i3 = P0.flags;
                if (z) {
                    P0.flags = i3 | 16777216;
                } else {
                    P0.flags = i3 | 16384;
                }
            }
            dxbVar = P0;
            l2dVar = null;
        }
        if (dxbVar != null) {
            ex7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(ex7.V, dxbVar, 0, bool, bool);
        } else if (l2dVar != null) {
            getNotificationCenter().k(ex7.G0, Long.valueOf(j), l2dVar);
        }
    }

    public final int b(int i, int i2, long j) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Long.valueOf(j));
        return c(arrayList, i, i2, null, 0L);
    }

    public final void b0(long j, long j2, int i, int i2, boolean z, so1 so1Var) {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(j);
        tLMethod.flags = 12;
        tLMethod.min_date = i;
        tLMethod.max_date = i2;
        tLMethod.revoke = z;
        getConnectionsManager().sendRequest(tLMethod, new xh7(this, j, i, i2, j2, z, so1Var));
    }

    public final ksb b1(long j) {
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

    public final k2d b2(Long l) {
        if (l.longValue() == 0) {
            return t9f.h(this.currentAccount).f();
        }
        return (k2d) this.d.get(l);
    }

    public final int b3(final long j, final long j2, final boolean z, boolean z2, final nbf nbfVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.community = j1(j2);
        tLMethod.peer = n1(j);
        tLMethod.deleted = z;
        tLMethod.visible = !z2;
        tLMethod.hidden = z2;
        return getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new nbf() {
            @Override
            public final void a(Object obj, Object obj2) {
                bxb O0;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                mk7 mk7Var = mk7.this;
                long j3 = j;
                nbf nbfVar2 = nbfVar;
                if (tL_error != null && TextUtils.equals("CHANNEL_ALREADY_LINKED", tL_error.text) && (O0 = mk7Var.O0(Long.valueOf(-j3))) != null) {
                    mk7Var.b3(j3, O0.linked_community_id, true, false, nbfVar2);
                    return;
                }
                boolean d = mob.d(psb.boolTrue, tLEnumObject);
                long j4 = j2;
                if (d) {
                    long j5 = 0;
                    int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                    boolean z3 = z;
                    if (i > 0) {
                        k2d b2 = mk7Var.b2(Long.valueOf(j3));
                        if (b2 != null) {
                            if (!z3) {
                                j5 = j4;
                            }
                            b2.linked_community_id = j5;
                            b2.flags2 = uvg.b(b2.flags2, 2097152, !z3);
                        }
                    } else {
                        bxb O02 = mk7Var.O0(Long.valueOf(-j3));
                        if (O02 != null) {
                            if (!z3) {
                                j5 = j4;
                            }
                            O02.linked_community_id = j5;
                            O02.flags2 = uvg.b(O02.flags2, 1048576, !z3);
                        }
                    }
                }
                mk7Var.h3(0, j4, true);
                nbfVar2.a(tLEnumObject, tL_error);
            }
        });
    }

    public final void b4(int i, int i2, int i3) {
        if (z21.a) {
            h50.q(i3, eu2.p("processNewDifferenceParams seq = -1 pts = ", i, " date = ", i2, " pts_count = "));
        }
        if (i != -1) {
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.K();
            if (messagesStorage.r + i3 == i) {
                if (z21.a) {
                    ug4.b("APPLY PTS");
                }
                getMessagesStorage().P1(i);
                cn7 messagesStorage2 = getMessagesStorage();
                cn7 messagesStorage3 = getMessagesStorage();
                messagesStorage3.K();
                int i4 = messagesStorage3.w;
                cn7 messagesStorage4 = getMessagesStorage();
                messagesStorage4.K();
                int i5 = messagesStorage4.r;
                cn7 messagesStorage5 = getMessagesStorage();
                messagesStorage5.K();
                int i6 = messagesStorage5.n;
                cn7 messagesStorage6 = getMessagesStorage();
                messagesStorage6.K();
                messagesStorage2.G1(i4, i5, i6, messagesStorage6.s);
                return;
            }
            cn7 messagesStorage7 = getMessagesStorage();
            messagesStorage7.K();
            if (messagesStorage7.r != i) {
                if (!this.d2 && this.e1 != 0 && Math.abs(System.currentTimeMillis() - this.e1) > 1500) {
                    Z0();
                    return;
                }
                if (z21.a) {
                    ug4.b("ADD UPDATE TO QUEUE pts = " + i + " pts_count = " + i3);
                }
                if (this.e1 == 0) {
                    this.e1 = System.currentTimeMillis();
                }
                y1d y1dVar = new y1d();
                y1dVar.pts = i;
                y1dVar.pts_count = i3;
                this.b1.add(y1dVar);
            }
        }
    }

    public final void b5(sj7 sj7Var, boolean z) {
        if (sj7Var != null) {
            Integer valueOf = Integer.valueOf(sj7Var.a);
            HashSet hashSet = this.u4;
            if (z != hashSet.contains(valueOf)) {
                int i = sj7Var.a;
                if (z) {
                    hashSet.add(Integer.valueOf(i));
                } else {
                    hashSet.remove(Integer.valueOf(i));
                }
                P4();
                m5(null);
                getNotificationCenter().k(ex7.Q2, Integer.valueOf(sj7Var.a));
            }
        }
    }

    public final int c(java.util.ArrayList r23, int r24, int r25, java.util.ArrayList r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk7.c(java.util.ArrayList, int, int, java.util.ArrayList, long):int");
    }

    public final void c0(int i, int i2, long j, long j2) {
        getMessagesStorage().a.b(new ag7(this, j, j2, i, i2, (byte) 0));
    }

    public final TLRPC.EncryptedChat c1(Integer num) {
        return (TLRPC.EncryptedChat) this.c.get(num);
    }

    public final l2d c2(long j) {
        return (l2d) this.g1.f(j);
    }

    public final void c3(boolean z) {
        nm.r(this.F4);
        jj7 jj7Var = this.R2;
        if (z) {
            jj7Var.d(this.currentAccount, 0);
        }
        jj7Var.c(this.currentAccount, 0, new hi7(this, (byte) 1));
    }

    public final boolean c4(java.util.ArrayList r110, final java.util.ArrayList r111, final java.util.ArrayList r112, boolean r113, final int r114) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk7.c4(java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, boolean, int):boolean");
    }

    public final void c5(long j, long j2) {
        this.d4.edit().putLong(zt6.n(j, "forumlasttopic"), j2).apply();
    }

    public final void d(int i, g0c g0cVar) {
        int i2;
        if (H2(g0cVar.id)) {
            return;
        }
        if (g0cVar instanceof s0c) {
            i2 = 0;
        } else {
            i2 = g0cVar.folder_id;
        }
        SparseArray sparseArray = this.w;
        ArrayList arrayList = (ArrayList) sparseArray.get(i2);
        if (arrayList == null) {
            arrayList = new ArrayList();
            sparseArray.put(i2, arrayList);
        }
        if (i == -1) {
            arrayList.add(g0cVar);
        } else if (i == -2) {
            if (!arrayList.isEmpty() && (arrayList.get(0) instanceof s0c)) {
                arrayList.add(1, g0cVar);
            } else {
                arrayList.add(0, g0cVar);
            }
        } else {
            arrayList.add(i, g0cVar);
        }
    }

    public final void d0(final long j, g8c g8cVar, boolean z, final vg1 vg1Var) {
        final boolean z2;
        TLMethod<?> tLMethod;
        bxb O0 = O0(Long.valueOf(j));
        if ((g8cVar instanceof q8c) && faf.D(getMessagesController().b2(Long.valueOf(g8cVar.user_id)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        final boolean T = qe2.T(O0);
        if (T) {
            if (z2) {
                boolean z3 = O0.creator;
                ?? tLMethod2 = new TLMethod();
                tLMethod2.channel = k1(O0);
                tLMethod = tLMethod2;
            } else {
                ?? tLMethod3 = new TLMethod();
                tLMethod3.channel = k1(O0);
                tLMethod3.participant = g8cVar;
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
            tLMethod4.user_id = t1(g8cVar);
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
                    mk7 mk7Var = mk7.this;
                    mk7Var.d4((y1d) tLObject, false);
                    if (T && !z2) {
                        nm.i3(new ki7(mk7Var, j, (byte) 22), 1000L);
                    }
                    vg1 vg1Var2 = vg1Var;
                    if (vg1Var2 != null) {
                        nm.h3(vg1Var2);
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
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.a.b(new qh7(messagesStorage, i, arrayList, countDownLatch, (byte) 26));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        if (arrayList.size() == 2) {
            TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) arrayList.get(0);
            k4(encryptedChat2, false);
            n4((k2d) arrayList.get(1), true, false);
            return encryptedChat2;
        }
        return encryptedChat;
    }

    public final void d3(long j, boolean z) {
        LongSparseIntArray longSparseIntArray = this.w1;
        if ((SystemClock.elapsedRealtime() / 1000) - longSparseIntArray.get(j) < 60) {
            return;
        }
        longSparseIntArray.put(j, (int) (SystemClock.elapsedRealtime() / 1000));
        if (z) {
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new cm7(messagesStorage, j, (byte) 6));
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.channel = j1(j);
        tLMethod.limit = 100;
        tLMethod.filter = new wwb((byte) 0);
        getConnectionsManager().sendRequest(tLMethod, new pe7(this, j, (byte) 0));
    }

    public final void d4(defpackage.y1d r36, boolean r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk7.d4(y1d, boolean):void");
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
                        ((dc7) sparseArray.valueAt(i)).v0 = false;
                    }
                }
            }
        }
        Utilities.d.b(new on1(this, z, z2, j, (byte) 3));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        long j;
        dc7 dc7Var;
        xle xleVar;
        g6c g6cVar;
        wle wleVar;
        g6c g6cVar2;
        TLRPC.TL_theme tL_theme;
        Object obj;
        mk7 mk7Var = this;
        int i3 = ex7.W1;
        HashMap hashMap = mk7Var.N2;
        nsb nsbVar = null;
        if (i == i3) {
            String str = (String) objArr[0];
            g6c g6cVar3 = (g6c) objArr[1];
            String str2 = mk7Var.L2;
            if (str2 != null && str2.equals(str)) {
                ?? tLMethod = new TLMethod();
                tLMethod.file = g6cVar3;
                tLMethod.flags |= 1;
                mk7Var.getConnectionsManager().sendRequest(tLMethod, new re7(mk7Var, (byte) 3));
            } else {
                String str3 = mk7Var.O2;
                if (str3 != null && str3.equals(str)) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.file = g6cVar3;
                    tLMethod2.mime_type = "image/jpeg";
                    tle tleVar = mk7Var.P2;
                    String str4 = mk7Var.O2;
                    ?? tLObject = new TLObject();
                    tLObject.blur = tleVar.i;
                    tLObject.motion = tleVar.j;
                    tLMethod2.settings = tLObject;
                    tle tleVar2 = mk7Var.P2;
                    tleVar2.r = 1.0f;
                    tleVar2.s = new ArrayList();
                    mk7Var.P2.s.add(Integer.valueOf(mk7Var.getConnectionsManager().sendRequest(tLMethod2, new rv0((Object) mk7Var, (Object) tleVar, (Object) tLObject, str4, (byte) 10))));
                } else {
                    Object obj2 = hashMap.get(str);
                    if (obj2 instanceof xle) {
                        xleVar = (xle) obj2;
                        if (str.equals(xleVar.L)) {
                            xleVar.N = g6cVar3;
                            xleVar.L = null;
                        } else if (str.equals(xleVar.M)) {
                            xleVar.O = g6cVar3;
                            xleVar.M = null;
                        }
                        g6cVar = xleVar.N;
                        g6cVar2 = xleVar.O;
                        wleVar = null;
                    } else if (obj2 instanceof wle) {
                        wle wleVar2 = (wle) obj2;
                        if (str.equals(wleVar2.u)) {
                            wleVar2.w = g6cVar3;
                            wleVar2.u = null;
                        } else if (str.equals(wleVar2.v)) {
                            wleVar2.x = g6cVar3;
                            wleVar2.v = null;
                        }
                        xle xleVar2 = wleVar2.b;
                        g6c g6cVar4 = wleVar2.w;
                        g6cVar2 = wleVar2.x;
                        wleVar = wleVar2;
                        xleVar = xleVar2;
                        g6cVar = g6cVar4;
                    } else {
                        xleVar = null;
                        g6cVar = null;
                        wleVar = null;
                        g6cVar2 = null;
                    }
                    hashMap.remove(str);
                    if (g6cVar2 != null && g6cVar != null) {
                        new File(str);
                        ?? tLMethod3 = new TLMethod();
                        tLMethod3.mime_type = "application/x-tgtheme-android";
                        tLMethod3.file_name = "theme.attheme";
                        tLMethod3.file = g6cVar2;
                        g6cVar2.name = "theme.attheme";
                        tLMethod3.thumb = g6cVar;
                        g6cVar.name = "theme-preview.jpg";
                        if (wleVar != null) {
                            wleVar.x = null;
                            wleVar.w = null;
                            tL_theme = wleVar.r;
                            ?? tLObject2 = new TLObject();
                            tLObject2.message_colors = new ArrayList<>();
                            String str5 = xleVar.a;
                            int i4 = yle.a;
                            if ("Blue".equals(str5)) {
                                nsbVar = nsb.baseThemeClassic;
                            } else if ("Day".equals(str5)) {
                                nsbVar = nsb.baseThemeDay;
                            } else if ("Dark Blue".equals(str5)) {
                                nsbVar = nsb.baseThemeTinted;
                            } else if ("Arctic Blue".equals(str5)) {
                                nsbVar = nsb.baseThemeArctic;
                            } else if ("Night".equals(str5)) {
                                nsbVar = nsb.baseThemeNight;
                            }
                            tLObject2.base_theme = nsbVar;
                            tLObject2.accent_color = wleVar.c;
                            int i5 = wleVar.d;
                            if (i5 != 0) {
                                tLObject2.flags |= 8;
                                tLObject2.outbox_accent_color = i5;
                            }
                            int i6 = wleVar.e;
                            if (i6 != 0) {
                                tLObject2.message_colors.add(Integer.valueOf(i6));
                                tLObject2.flags |= 1;
                                int i7 = wleVar.f;
                                if (i7 != 0) {
                                    tLObject2.message_colors.add(Integer.valueOf(i7));
                                    int i8 = wleVar.g;
                                    if (i8 != 0) {
                                        tLObject2.message_colors.add(Integer.valueOf(i8));
                                        int i9 = wleVar.h;
                                        if (i9 != 0) {
                                            tLObject2.message_colors.add(Integer.valueOf(i9));
                                        }
                                    }
                                }
                                tLObject2.message_colors_animated = wleVar.i;
                            }
                            tLObject2.flags |= 2;
                            tLObject2.wallpaper_settings = new TLObject();
                            if (!TextUtils.isEmpty(wleVar.o)) {
                                ?? tLObject3 = new TLObject();
                                tLObject3.slug = wleVar.o;
                                tLObject2.wallpaper = tLObject3;
                                n4d n4dVar = tLObject2.wallpaper_settings;
                                n4dVar.intensity = (int) (wleVar.p * 100.0f);
                                n4dVar.flags |= 8;
                            } else {
                                ?? tLObject4 = new TLObject();
                                tLObject4.id = 0L;
                                tLObject2.wallpaper = tLObject4;
                            }
                            n4d n4dVar2 = tLObject2.wallpaper_settings;
                            n4dVar2.motion = wleVar.q;
                            j = 0;
                            long j2 = wleVar.j;
                            if (j2 != 0) {
                                n4dVar2.background_color = (int) j2;
                                n4dVar2.flags |= 1;
                            }
                            long j3 = wleVar.k;
                            if (j3 != 0) {
                                n4dVar2.second_background_color = (int) j3;
                                n4dVar2.flags |= 16;
                                n4dVar2.rotation = nm.u1(wleVar.n, true);
                            }
                            long j4 = wleVar.l;
                            if (j4 != 0) {
                                n4d n4dVar3 = tLObject2.wallpaper_settings;
                                n4dVar3.third_background_color = (int) j4;
                                n4dVar3.flags |= 32;
                            }
                            long j5 = wleVar.m;
                            if (j5 != 0) {
                                n4d n4dVar4 = tLObject2.wallpaper_settings;
                                n4dVar4.fourth_background_color = (int) j5;
                                n4dVar4.flags |= 64;
                            }
                            obj = tLObject2;
                        } else {
                            j = 0;
                            xleVar.O = null;
                            xleVar.N = null;
                            tL_theme = xleVar.J;
                            obj = null;
                        }
                        xle xleVar3 = xleVar;
                        mk7Var = this;
                        getConnectionsManager().sendRequest(tLMethod3, new hp0(mk7Var, (Object) tL_theme, (Object) xleVar3, obj, (Object) wleVar, (byte) 9));
                    }
                }
                mk7Var = this;
            }
            j = 0;
        } else {
            j = 0;
            if (i == ex7.X1) {
                String str6 = (String) objArr[0];
                String str7 = mk7Var.L2;
                if (str7 != null && str7.equals(str6)) {
                    mk7Var.L2 = null;
                } else {
                    String str8 = mk7Var.O2;
                    if (str8 != null && str8.equals(str6)) {
                        mk7Var.O2 = null;
                        mk7Var.P2 = null;
                    } else {
                        Object remove = hashMap.remove(str6);
                        boolean z = remove instanceof xle;
                        int i10 = ex7.O2;
                        if (z) {
                            xle xleVar4 = (xle) remove;
                            xleVar4.O = null;
                            xleVar4.N = null;
                            mk7Var.getNotificationCenter().k(i10, xleVar4, 0);
                        } else if (remove instanceof wle) {
                            wle wleVar3 = (wle) remove;
                            wleVar3.u = null;
                            mk7Var.getNotificationCenter().k(i10, wleVar3.b, wleVar3);
                        }
                    }
                }
            }
        }
        if (i == ex7.Y1) {
            String str9 = (String) objArr[0];
            String str10 = mk7Var.O2;
            if (str10 != null && str10.equals(str9)) {
                mk7Var.P2.r = ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue());
                return;
            }
            return;
        }
        int i11 = ex7.J;
        SparseArray sparseArray = mk7Var.a0;
        if (i == i11) {
            if (!((Boolean) objArr[6]).booleanValue()) {
                Integer num = (Integer) objArr[0];
                Integer num2 = (Integer) objArr[1];
                Long l = (Long) objArr[3];
                ArrayList arrayList = (ArrayList) mk7Var.X.f(l.longValue());
                for (int i12 = 0; arrayList != null && i12 < arrayList.size(); i12++) {
                    dc7 dc7Var2 = (dc7) arrayList.get(i12);
                    if (dc7Var2 != null && (dc7Var2.j1() == num.intValue() || dc7Var2.k.local_id == num.intValue())) {
                        dc7Var2.k.id = num2.intValue();
                        dc7Var2.k.send_state = 0;
                    }
                    dc7 dc7Var3 = (dc7) sparseArray.get(num.intValue());
                    if (dc7Var3 != null) {
                        sparseArray.remove(num.intValue());
                        sparseArray.put(num2.intValue(), dc7Var3);
                    }
                }
                g0c g0cVar = (g0c) mk7Var.W.f(l.longValue());
                if (g0cVar != null && g0cVar.top_message == num.intValue()) {
                    g0cVar.top_message = num2.intValue();
                    mk7Var.getNotificationCenter().k(ex7.r, new Object[0]);
                }
                if (gj3.y(l.longValue())) {
                    dxb dxbVar = (dxb) mk7Var.h1.f(-l.longValue());
                    bxb O0 = mk7Var.O0(Long.valueOf(-l.longValue()));
                    if (O0 != null && !qe2.N(O0) && !dc7.t3(num2.intValue()) && dxbVar != null && dxbVar.slowmode_seconds != 0) {
                        dxbVar.slowmode_next_send_date = mk7Var.getConnectionsManager().getCurrentTime() + dxbVar.slowmode_seconds;
                        dxbVar.flags |= 262144;
                        mk7Var.getMessagesStorage().U1(dxbVar, false);
                    }
                }
            }
        } else if (i == ex7.n0) {
            TLRPC.Message message = (TLRPC.Message) objArr[0];
            if (message.peer_id.channel_id == j && (dc7Var = (dc7) sparseArray.get(message.id)) != null) {
                dc7Var.k.media = dc7.s1(message);
                if (dc7.s1(message).ttl_seconds != 0) {
                    if ((dc7.s1(message).photo instanceof TLRPC.TL_photoEmpty) || (dc7.s1(message).document instanceof TLRPC.TL_documentEmpty)) {
                        dc7Var.b6();
                        mk7Var.getNotificationCenter().k(ex7.h0, new Object[0]);
                    }
                }
            }
        } else if (i == ex7.o5) {
            mk7Var.c3(false);
            mk7Var.getContactsController().J(true);
            if ((mk7Var.W3 && !mk7Var.getUserConfig().p()) || mk7Var.getUserConfig().p()) {
                mk7Var.getNotificationCenter().k(ex7.s3, new Object[0]);
            }
        }
    }

    public final void e(dc7 dc7Var, zuc zucVar) {
        dc7 dc7Var2 = dc7Var;
        if (dc7Var2 != null && dc7Var2.k != null) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(dc7Var2);
            oha sendMessagesHelper = getSendMessagesHelper();
            long E0 = dc7.E0(dc7Var2.k);
            boolean z = !dc7.z3(dc7Var2.k);
            TLRPC.Message message = dc7Var2.k;
            if (message.suggested_post == null) {
                dc7Var2 = null;
            }
            sendMessagesHelper.p0(arrayList, E0, z, false, true, 0, 0, dc7Var2, -1, 0L, gj3.n(message.saved_peer_id), ne7.b(zucVar));
        }
    }

    public final void e0(long j, k2d k2dVar) {
        f0(j, k2dVar, null, false, false);
    }

    public final String e1(long j) {
        if (j > 0) {
            k2d b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                return jx2.m(0, b2.first_name, b2.last_name);
            }
            return null;
        }
        bxb O0 = O0(Long.valueOf(-j));
        if (O0 != null) {
            return O0.title;
        }
        return null;
    }

    public final eaf e2() {
        eaf eafVar = this.Q2;
        if (eafVar == null) {
            eaf eafVar2 = new eaf(this.currentAccount);
            this.Q2 = eafVar2;
            return eafVar2;
        }
        return eafVar;
    }

    public final void e3(Long l, w24 w24Var, int i) {
        HashSet hashSet = this.s1;
        if (w24Var == null && (hashSet.contains(l) || this.t1.contains(l))) {
            return;
        }
        hashSet.add(l);
        ?? tLMethod = new TLMethod();
        l.getClass();
        tLMethod.channel = k1(O0(l));
        tLMethod.filter = new wwb((byte) 3);
        tLMethod.offset = 0;
        tLMethod.limit = i;
        getConnectionsManager().sendRequest(tLMethod, new oe5(this, l, w24Var, (byte) 22));
    }

    public final void e4(int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk7.e4(int, int):void");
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

    public final void f(bxb bxbVar) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            nm.h3(new of7(this, bxbVar, (byte) 0));
        } else {
            g(bxbVar);
        }
    }

    public final void f0(long j, k2d k2dVar, bxb bxbVar, boolean z, boolean z2) {
        g8c q1;
        TLMethod<?> tLMethod;
        TLMethod<?> tLMethod2;
        if (k2dVar == null) {
            if (bxbVar == null) {
                return;
            }
            q1 = o1(bxbVar);
        } else {
            q1 = q1(k2dVar);
        }
        bxb O0 = O0(Long.valueOf(j));
        boolean T = qe2.T(O0);
        if (T) {
            if (faf.D(k2dVar)) {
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
                if (qe2.Y(O0)) {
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
            getConnectionsManager().sendRequest(tLMethod7, new bg1((byte) 2));
            return;
        } else {
            ?? tLMethod8 = new TLMethod();
            tLMethod8.chat_id = j;
            tLMethod8.user_id = u1(k2dVar);
            tLMethod8.revoke_history = true;
            tLMethod = tLMethod8;
        }
        if (faf.D(k2dVar)) {
            V(0, -j, z2);
        }
        getConnectionsManager().sendRequest(tLMethod, new rf7(this, T, k2dVar, j), 64);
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

    public final void f3() {
        if (yua.n(this.currentAccount).a || this.f2) {
            return;
        }
        this.f2 = true;
        getConnectionsManager().sendRequest(new r0e((byte) 10), new re7(this, (byte) 22));
    }

    public final void f4(bxb bxbVar, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (bxbVar != null) {
            Long valueOf = Long.valueOf(bxbVar.id);
            ConcurrentHashMap concurrentHashMap = this.b;
            bxb bxbVar2 = (bxb) concurrentHashMap.get(valueOf);
            if (bxbVar2 != bxbVar) {
                ConcurrentHashMap concurrentHashMap2 = this.e;
                if (bxbVar2 != null && !TextUtils.isEmpty(bxbVar2.username)) {
                    concurrentHashMap2.remove(bxbVar2.username.toLowerCase());
                }
                if (bxbVar2 != null && bxbVar2.usernames != null) {
                    for (int i9 = 0; i9 < bxbVar2.usernames.size(); i9++) {
                        a4d a4dVar = bxbVar2.usernames.get(i9);
                        if (a4dVar != null && !TextUtils.isEmpty(a4dVar.username)) {
                            concurrentHashMap2.remove(a4dVar.username.toLowerCase());
                        }
                    }
                }
                if (!TextUtils.isEmpty(bxbVar.username)) {
                    concurrentHashMap2.put(bxbVar.username.toLowerCase(), bxbVar);
                }
                if (bxbVar.usernames != null) {
                    for (int i10 = 0; i10 < bxbVar.usernames.size(); i10++) {
                        a4d a4dVar2 = bxbVar.usernames.get(i10);
                        if (a4dVar2 != null && !TextUtils.isEmpty(a4dVar2.username) && a4dVar2.active) {
                            concurrentHashMap2.put(a4dVar2.username.toLowerCase(), bxbVar);
                        }
                    }
                }
                C5(-bxbVar.id, bxbVar.emoji_status);
                if (bxbVar2 != null && bxbVar2.access_hash == 0) {
                    long j = bxbVar.fromMessageDialogId;
                    if (j != 0 && (i8 = bxbVar.fromMessageId) != 0) {
                        bxbVar2.fromMessageDialogId = j;
                        bxbVar2.fromMessageId = i8;
                    }
                }
                if (bxbVar.min) {
                    if (bxbVar2 != null) {
                        if (!z) {
                            LruCache lruCache = e2().b;
                            String str = bxbVar2.username;
                            if (str != null && !TextUtils.equals(str, bxbVar.username)) {
                                lruCache.remove(bxbVar2.username);
                                String str2 = bxbVar.username;
                                if (str2 != null) {
                                    lruCache.put(str2, new daf(-bxbVar.id));
                                }
                            }
                            bxbVar2.title = bxbVar.title;
                            bxbVar2.photo = bxbVar.photo;
                            bxbVar2.broadcast = bxbVar.broadcast;
                            bxbVar2.verified = bxbVar.verified;
                            bxbVar2.megagroup = bxbVar.megagroup;
                            bxbVar2.call_not_empty = bxbVar.call_not_empty;
                            bxbVar2.call_active = bxbVar.call_active;
                            bxbVar2.monoforum = bxbVar.monoforum;
                            bxbVar2.broadcast_messages_allowed = bxbVar.broadcast_messages_allowed;
                            if ((bxbVar.flags2 & 262144) != 0) {
                                bxbVar2.linked_monoforum_id = bxbVar.linked_monoforum_id;
                                bxbVar2.flags2 |= 262144;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = bxbVar.default_banned_rights;
                            if (tL_chatBannedRights != null) {
                                bxbVar2.default_banned_rights = tL_chatBannedRights;
                                bxbVar2.flags |= 262144;
                            }
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = bxbVar.admin_rights;
                            if (tL_chatAdminRights != null) {
                                bxbVar2.admin_rights = tL_chatAdminRights;
                                bxbVar2.flags |= 16384;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = bxbVar.banned_rights;
                            if (tL_chatBannedRights2 != null) {
                                bxbVar2.banned_rights = tL_chatBannedRights2;
                                bxbVar2.flags |= 32768;
                            }
                            String str3 = bxbVar.username;
                            if (str3 != null) {
                                bxbVar2.username = str3;
                                bxbVar2.flags |= 64;
                            } else {
                                bxbVar2.flags &= -65;
                                bxbVar2.username = null;
                            }
                            int i11 = bxbVar.participants_count;
                            if (i11 != 0) {
                                bxbVar2.participants_count = i11;
                            }
                            f(bxbVar2);
                            boolean z2 = bxbVar2.forum;
                            boolean z3 = bxbVar.forum;
                            if (z2 != z3) {
                                bxbVar2.forum = z3;
                                int i12 = bxbVar2.flags;
                                if (z3) {
                                    bxbVar2.flags = i12 | 1073741824;
                                } else {
                                    bxbVar2.flags = i12 & (-1073741825);
                                }
                                getNotificationCenter().k(ex7.A5, Long.valueOf(bxbVar.id), Boolean.valueOf(bxbVar.forum), Boolean.valueOf(bxbVar.forum_tabs), Boolean.valueOf(bxbVar.forum_sidebar));
                            }
                        }
                    } else {
                        concurrentHashMap.put(Long.valueOf(bxbVar.id), bxbVar);
                        f(bxbVar);
                    }
                } else {
                    if (!z) {
                        if (bxbVar2 != null) {
                            if (bxbVar.version != bxbVar2.version) {
                                this.u1.delete(bxbVar.id);
                            }
                            int i13 = bxbVar2.participants_count;
                            if (i13 != 0 && bxbVar.participants_count == 0) {
                                bxbVar.participants_count = i13;
                                bxbVar.flags |= 131072;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = bxbVar2.banned_rights;
                            if (tL_chatBannedRights3 != null) {
                                i2 = tL_chatBannedRights3.flags;
                            } else {
                                i2 = 0;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights4 = bxbVar.banned_rights;
                            if (tL_chatBannedRights4 != null) {
                                i3 = tL_chatBannedRights4.flags;
                            } else {
                                i3 = 0;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights5 = bxbVar2.default_banned_rights;
                            if (tL_chatBannedRights5 != null) {
                                i4 = tL_chatBannedRights5.flags;
                            } else {
                                i4 = 0;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights6 = bxbVar.default_banned_rights;
                            if (tL_chatBannedRights6 != null) {
                                i5 = tL_chatBannedRights6.flags;
                            } else {
                                i5 = 0;
                            }
                            bxbVar2.default_banned_rights = tL_chatBannedRights6;
                            int i14 = bxbVar2.flags;
                            if (tL_chatBannedRights6 == null) {
                                i6 = i14 & (-262145);
                                bxbVar2.flags = i6;
                            } else {
                                i6 = i14 | 262144;
                                bxbVar2.flags = i6;
                            }
                            bxbVar2.banned_rights = tL_chatBannedRights4;
                            if (tL_chatBannedRights4 == null) {
                                i7 = i6 & (-32769);
                                bxbVar2.flags = i7;
                            } else {
                                i7 = i6 | 32768;
                                bxbVar2.flags = i7;
                            }
                            TLRPC.TL_chatAdminRights tL_chatAdminRights2 = bxbVar.admin_rights;
                            bxbVar2.admin_rights = tL_chatAdminRights2;
                            if (tL_chatAdminRights2 == null) {
                                bxbVar2.flags = i7 & (-16385);
                            } else {
                                bxbVar2.flags = i7 | 16384;
                            }
                            if (bxbVar.stories_hidden_min) {
                                bxbVar.stories_hidden = bxbVar2.stories_hidden;
                            }
                            if (i2 != i3 || i4 != i5) {
                                nm.h3(new of7(this, bxbVar, (byte) 3));
                            }
                        }
                        concurrentHashMap.put(Long.valueOf(bxbVar.id), bxbVar);
                    } else if (bxbVar2 == null) {
                        concurrentHashMap.put(Long.valueOf(bxbVar.id), bxbVar);
                    } else if (bxbVar2.min) {
                        bxbVar.title = bxbVar2.title;
                        bxbVar.photo = bxbVar2.photo;
                        bxbVar.broadcast = bxbVar2.broadcast;
                        bxbVar.verified = bxbVar2.verified;
                        bxbVar.megagroup = bxbVar2.megagroup;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights7 = bxbVar2.default_banned_rights;
                        if (tL_chatBannedRights7 != null) {
                            bxbVar.default_banned_rights = tL_chatBannedRights7;
                            bxbVar.flags |= 262144;
                        }
                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = bxbVar2.admin_rights;
                        if (tL_chatAdminRights3 != null) {
                            bxbVar.admin_rights = tL_chatAdminRights3;
                            bxbVar.flags |= 16384;
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights8 = bxbVar2.banned_rights;
                        if (tL_chatBannedRights8 != null) {
                            bxbVar.banned_rights = tL_chatBannedRights8;
                            bxbVar.flags |= 32768;
                        }
                        String str4 = bxbVar2.username;
                        if (str4 != null) {
                            bxbVar.username = str4;
                            i = bxbVar.flags | 64;
                            bxbVar.flags = i;
                        } else {
                            i = bxbVar.flags & (-65);
                            bxbVar.flags = i;
                            bxbVar.username = null;
                        }
                        int i15 = bxbVar2.participants_count;
                        if (i15 != 0 && bxbVar.participants_count == 0) {
                            bxbVar.participants_count = i15;
                            bxbVar.flags = i | 131072;
                        }
                        concurrentHashMap.put(Long.valueOf(bxbVar.id), bxbVar);
                    }
                    f(bxbVar);
                }
                if (bxbVar2 != null && bxbVar2.forum != bxbVar.forum) {
                    nm.h3(new of7(this, bxbVar, (byte) 4));
                }
                if (bxbVar2 != null && bxbVar2.collapsed_in_dialogs != bxbVar.collapsed_in_dialogs) {
                    nm.h3(new of7(this, bxbVar, (byte) 5));
                }
                if (bxbVar instanceof rzb) {
                    long j2 = bxbVar.id;
                    if (P0(j2) == null) {
                        getMessagesStorage().J0(j2, false, null, false, false, 0);
                        h3(0, j2, false);
                    }
                }
            }
        }
    }

    public final void f5(long j, k2d k2dVar, bxb bxbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar, a21 a21Var) {
        if ((k2dVar == null && bxbVar == null) || tL_chatBannedRights == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.channel = j1(j);
        if (k2dVar != null) {
            tLMethod.participant = q1(k2dVar);
        } else {
            tLMethod.participant = o1(bxbVar);
        }
        tLMethod.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequest(tLMethod, new ne5(this, j, a21Var, eVar, (ftd) tLMethod, z));
    }

    public final void g(bxb bxbVar) {
        Long valueOf = Long.valueOf(bxbVar.id);
        HashMap hashMap = this.h;
        bxb bxbVar2 = (bxb) hashMap.get(valueOf);
        boolean z = bxbVar.call_active;
        int i = ex7.B2;
        if (z && bxbVar.call_not_empty && bxbVar.migrated_to == null && !qe2.r0(bxbVar)) {
            if (bxbVar2 == null) {
                hashMap.put(Long.valueOf(bxbVar.id), bxbVar);
                getNotificationCenter().k(i, new Object[0]);
            }
        } else if (bxbVar2 == null) {
        } else {
            hashMap.remove(Long.valueOf(bxbVar.id));
            getNotificationCenter().k(i, new Object[0]);
        }
    }

    public final void g0(long j, int i, long j2) {
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.L(new ql7(messagesStorage, i, j, j2, (byte) 5));
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(j);
        tLMethod.participant = n1(j2);
        tLMethod.msg_id = i;
        getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new sf7(this, (byte) 6));
    }

    public final TLObject g2(String str) {
        if (str != null && str.length() != 0) {
            return (TLObject) this.e.get(str.toLowerCase());
        }
        return null;
    }

    public final void g3(int i, int i2, int i3, boolean z, lf7 lf7Var) {
        long j;
        g8c g8cVar;
        int i4;
        sp6 sp6Var;
        int m;
        SparseBooleanArray sparseBooleanArray = this.Y1;
        if (!sparseBooleanArray.get(i) && !this.j2) {
            boolean z2 = true;
            sparseBooleanArray.put(i, true);
            int i5 = ex7.r;
            getNotificationCenter().k(i5, new Object[0]);
            if (z21.a) {
                StringBuilder p = eu2.p("folderId = ", i, " load cacheOffset = ", i2, " count = ");
                p.append(i3);
                p.append(" cache = ");
                p.append(z);
                ug4.b(p.toString());
            }
            long[] jArr = null;
            if (z) {
                cn7 messagesStorage = getMessagesStorage();
                if (i2 == 0) {
                    i4 = 0;
                } else {
                    i4 = this.X1.get(i, 0);
                }
                z2 = (i == 0 && i2 == 0) ? false : false;
                if (z2 && (m = (sp6Var = messagesStorage.getMediaDataController().x1).m()) > 0) {
                    jArr = new long[m];
                    for (int i6 = 0; i6 < m; i6++) {
                        if (((sp6) sp6Var.n(i6)).f(0L) != null) {
                            jArr[i6] = sp6Var.j(i6);
                        }
                    }
                }
                messagesStorage.a.b(new yk7(messagesStorage, i, i4, i3, jArr, z2));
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
                        g8cVar = tLObject;
                    } else if (g[2] != 0) {
                        ?? tLObject2 = new TLObject();
                        tLMethod.offset_peer = tLObject2;
                        tLObject2.user_id = g[2];
                        g8cVar = tLObject2;
                    } else {
                        ?? tLObject3 = new TLObject();
                        tLMethod.offset_peer = tLObject3;
                        tLObject3.chat_id = g[3];
                        g8cVar = tLObject3;
                    }
                    g8cVar.access_hash = g[5];
                }
            } else {
                ArrayList Y0 = Y0(i);
                int size = Y0.size() - 1;
                while (true) {
                    if (size >= 0) {
                        g0c g0cVar = (g0c) Y0.get(size);
                        if (!g0cVar.pinned && !gj3.B(g0cVar.id) && g0cVar.top_message > 0) {
                            ArrayList arrayList = (ArrayList) this.X.f(g0cVar.id);
                            dc7 dc7Var = null;
                            if (arrayList != null) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    dc7 dc7Var2 = (dc7) arrayList.get(i8);
                                    if (dc7Var2 != null && (dc7Var == null || dc7Var2.j1() > dc7Var.j1())) {
                                        dc7Var = (dc7) arrayList.get(i8);
                                    }
                                }
                            }
                            if (dc7Var != null && dc7Var.j1() > 0) {
                                TLRPC.Message message = dc7Var.k;
                                tLMethod.offset_date = message.date;
                                tLMethod.offset_id = message.id;
                                ukc ukcVar = message.peer_id;
                                long j3 = ukcVar.channel_id;
                                if (j3 == 0) {
                                    j3 = ukcVar.chat_id;
                                    if (j3 == 0) {
                                        j = ukcVar.user_id;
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
            getConnectionsManager().sendRequest(tLMethod, new yg7(this, i, i3, lf7Var, (byte) 0));
        }
    }

    public final void g4(dxb dxbVar) {
        this.h1.k(dxbVar.id, dxbVar);
        this.o4.X(-dxbVar.id);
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

    public final void h0(long j, int i, g8c g8cVar) {
        long m = gj3.m(g8cVar);
        int[] iArr = {i};
        ce2 ce2Var = new ce2(this, m, j, g8cVar, i, iArr);
        if (iArr[0] <= 0 && m == 0) {
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new oj6(messagesStorage, j, new av1(iArr, ce2Var, (byte) 1), (byte) 19));
            return;
        }
        ce2Var.run();
    }

    public final void h3(final int r11, final long r12, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk7.h3(int, long, boolean):void");
    }

    public final void h4(ArrayList arrayList, boolean z) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                f4((bxb) arrayList.get(i), z);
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
        sp6 sp6Var = this.G0;
        SparseArray sparseArray = (SparseArray) sp6Var.f(j);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            sp6Var.k(j, sparseArray);
            this.H0++;
        }
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((dc7) sparseArray.valueAt(i2)).v0 = false;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        int size2 = arrayList.size();
        int i3 = Integer.MAX_VALUE;
        boolean z = false;
        for (int i4 = 0; i4 < size2; i4++) {
            dc7 dc7Var = (dc7) arrayList.get(i4);
            if (dc7Var.D == 17) {
                TLRPC.MessageMedia messageMedia = dc7Var.k.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                    gmc gmcVar = ((TLRPC.TL_messageMediaPoll) messageMedia).poll;
                    if (!gmcVar.closed && (i = gmcVar.close_date) != 0) {
                        if (i <= currentTime) {
                            z = true;
                        } else {
                            i3 = Math.min(i3, i - currentTime);
                        }
                    }
                    int j1 = dc7Var.j1();
                    dc7 dc7Var2 = (dc7) sparseArray.get(j1);
                    if (dc7Var2 != null) {
                        dc7Var2.v0 = true;
                    } else {
                        sparseArray.put(j1, dc7Var);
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

    public final void i0(bxb bxbVar, k2d k2dVar, bxb bxbVar2) {
        long j;
        if (k2dVar != null) {
            j = k2dVar.id;
        } else if (bxbVar2 != null) {
            j = bxbVar2.id;
        } else {
            j = 0;
        }
        U(-bxbVar.id, j);
    }

    public final oe2 i1(long j, boolean z, u86 u86Var) {
        y6c y6cVar;
        dxb P0 = P0(j);
        if (P0 != null && (y6cVar = P0.call) != null) {
            oe2 oe2Var = (oe2) this.i1.f(y6cVar.id);
            if (oe2Var == null && z) {
                Long valueOf = Long.valueOf(j);
                HashSet hashSet = this.r1;
                if (!hashSet.contains(valueOf)) {
                    hashSet.add(Long.valueOf(j));
                    if (P0.call != null) {
                        ?? tLMethod = new TLMethod();
                        tLMethod.call = P0.call;
                        tLMethod.limit = 20;
                        getConnectionsManager().sendRequest(tLMethod, new eg7(this, j, u86Var, (byte) 11));
                    }
                }
            }
            if (oe2Var == null || !(oe2Var.b instanceof b4c)) {
                return oe2Var;
            }
            return null;
        }
        return null;
    }

    public final void i3(k2d k2dVar, int i, boolean z, ubf ubfVar) {
        if (k2dVar != null) {
            HashSet hashSet = this.m1;
            if (ubfVar == null) {
                if (!hashSet.contains(Long.valueOf(k2dVar.id))) {
                    if (!z && this.n1.get(k2dVar.id) > 0) {
                        return;
                    }
                } else {
                    return;
                }
            }
            hashSet.add(Long.valueOf(k2dVar.id));
            ?? tLMethod = new TLMethod();
            tLMethod.id = u1(k2dVar);
            long j = k2dVar.id;
            if (this.U.get(Long.valueOf(j)) == null || this.V.get(Long.valueOf(j)) == null) {
                r4(null, j);
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new zg7(this, k2dVar, j, ubfVar, i)), i);
        }
    }

    public final boolean i4(SharedPreferences.Editor editor, long j, boolean z) {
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

    public final void i5(final long j, final k2d k2dVar, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, final boolean z, final e eVar, boolean z2, boolean z3, String str2, final Runnable runnable, final yj7 yj7Var) {
        boolean z4;
        if (k2dVar != null && tL_chatAdminRights != null) {
            final bxb O0 = O0(Long.valueOf(j));
            final boolean Y = qe2.Y(O0);
            if (qe2.T(O0)) {
                final ?? tLMethod = new TLMethod();
                tLMethod.channel = k1(O0);
                tLMethod.user_id = u1(k2dVar);
                tLMethod.admin_rights = tL_chatAdminRights;
                if (!TextUtils.isEmpty(str)) {
                    tLMethod.rank = str;
                }
                RequestDelegate requestDelegate = new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        mk7 mk7Var = mk7.this;
                        if (tL_error == null) {
                            mk7Var.d4((y1d) tLObject, false);
                            nm.i3(new zh7(mk7Var, j, runnable, (byte) 0), 1000L);
                            return;
                        }
                        boolean equals = "USER_PRIVACY_RESTRICTED".equals(tL_error.text);
                        yj7 yj7Var2 = yj7Var;
                        if (equals) {
                            bxb bxbVar = O0;
                            if (!qe2.Y(bxbVar) && qe2.y(3, bxbVar)) {
                                nm.h3(new yh7((ax7) mk7Var, (Object) k2dVar, (Object) bxbVar, (Object) yj7Var2, tL_error, (byte) 1));
                                return;
                            }
                        }
                        nm.h3(new ai7(mk7Var, tL_error, eVar, tLMethod, z, Y));
                        if (yj7Var2 != null) {
                            nm.h3(new bi7(yj7Var2, tL_error, (byte) 0));
                        }
                    }
                };
                if (!k2dVar.bot && z2) {
                    k(j, k2dVar, str2, eVar, true, new un6(this, tLMethod, requestDelegate, (byte) 29), yj7Var);
                    return;
                } else {
                    getConnectionsManager().sendRequest(tLMethod, requestDelegate);
                    return;
                }
            }
            ?? tLMethod2 = new TLMethod();
            tLMethod2.chat_id = j;
            tLMethod2.user_id = u1(k2dVar);
            if (!z3 && !tL_chatAdminRights.change_info && !tL_chatAdminRights.delete_messages && !tL_chatAdminRights.ban_users && !tL_chatAdminRights.invite_users && !tL_chatAdminRights.pin_messages && !tL_chatAdminRights.add_admins && !tL_chatAdminRights.manage_call) {
                z4 = false;
            } else {
                z4 = true;
            }
            tLMethod2.is_admin = z4;
            zk3 zk3Var = new zk3(this, j, runnable, eVar, (pzd) tLMethod2, yj7Var);
            if (!z4 && !z2 && TextUtils.isEmpty(str2)) {
                getConnectionsManager().sendRequest(tLMethod2, zk3Var);
            } else {
                k(j, k2dVar, str2, eVar, true, new kh7(this, tLMethod2, zk3Var, (byte) 0), yj7Var);
            }
        }
    }

    public final void j(final long j, final k2d k2dVar, int i, String str, final e eVar, final boolean z, final Runnable runnable, final yj7 yj7Var, final ubf ubfVar, boolean z2) {
        boolean z3;
        final boolean z4;
        wtd wtdVar;
        if (k2dVar == null) {
            if (yj7Var != null) {
                yj7Var.b(null);
            }
            if (ubfVar != null) {
                ubfVar.a(null);
                return;
            }
            return;
        }
        final bxb O0 = O0(Long.valueOf(j));
        final boolean T = qe2.T(O0);
        if (T && O0.megagroup) {
            z3 = true;
        } else {
            z3 = false;
        }
        final boolean z6 = z3;
        final sbc u1 = u1(k2dVar);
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
            wtdVar = tLMethod;
        } else if (T) {
            if (u1 instanceof xbc) {
                Long valueOf = Long.valueOf(j);
                ArrayList arrayList = this.n;
                if (arrayList.contains(valueOf)) {
                    if (yj7Var != null) {
                        yj7Var.b(null);
                        return;
                    }
                    return;
                }
                ?? tLMethod2 = new TLMethod();
                tLMethod2.channel = j1(j);
                z4 = z2;
                tLMethod2.for_news = z4;
                arrayList.add(Long.valueOf(j));
                wtdVar = tLMethod2;
            } else {
                z4 = z2;
                wtd wtdVar2 = new wtd();
                wtdVar2.channel = j1(j);
                wtdVar2.users.add(u1);
                wtdVar = wtdVar2;
            }
        } else {
            z4 = z2;
            ?? tLMethod3 = new TLMethod();
            tLMethod3.chat_id = j;
            tLMethod3.fwd_limit = i;
            tLMethod3.user_id = u1;
            wtdVar = tLMethod3;
        }
        final wtd wtdVar3 = wtdVar;
        getConnectionsManager().sendRequest(wtdVar3, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                y1d y1dVar;
                boolean z7;
                k2d k2dVar2;
                byte b;
                mk7 mk7Var;
                e eVar2;
                mk7 mk7Var2 = mk7.this;
                boolean z8 = T;
                sbc sbcVar = u1;
                long j2 = j;
                if (z8 && (sbcVar instanceof xbc)) {
                    nm.h3(new ki7(mk7Var2, j2, (byte) 11));
                }
                ubf ubfVar2 = ubfVar;
                Runnable runnable2 = runnable;
                k2d k2dVar3 = k2dVar;
                if (tL_error != null) {
                    if ("JOIN_GUARD_TIMEOUT".equals(tL_error.text)) {
                        nm.h3(new y57(ubfVar2, runnable2, (byte) 24));
                        return;
                    } else if ("PRIVACY_PREMIUM_REQUIRED".equals(tL_error.text)) {
                        efd efdVar = new efd();
                        efdVar.updates = new y1d();
                        ?? tLObject3 = new TLObject();
                        tLObject3.user_id = k2dVar3.id;
                        tLObject3.premium_would_allow_invite = true;
                        tLObject3.premium_required_for_pm = true;
                        efdVar.missing_invitees.add(tLObject3);
                        nm.h3(new qh7(mk7Var2, ubfVar2, efdVar, j2, (byte) 0));
                        return;
                    } else {
                        nm.h3(new gp0(ubfVar2, (byte) 10));
                        if ("USER_ALREADY_PARTICIPANT".equals(tL_error.text) && z) {
                            if (runnable2 != null) {
                                nm.h3(runnable2);
                                return;
                            }
                            return;
                        }
                        yj7 yj7Var2 = yj7Var;
                        e eVar3 = eVar;
                        TLMethod tLMethod4 = wtdVar3;
                        boolean z9 = z6;
                        if (yj7Var2 != null) {
                            ry6 ry6Var = new ry6(mk7Var2, yj7Var2, tL_error, eVar3, tLMethod4, z8, z9);
                            mk7Var = mk7Var2;
                            eVar2 = eVar3;
                            nm.h3(ry6Var);
                        } else {
                            mk7Var = mk7Var2;
                            eVar2 = eVar3;
                        }
                        nm.h3(new rh7(mk7Var, yj7Var2, tL_error, eVar2, tLMethod4, z8, z9, sbcVar, (byte) 0));
                        return;
                    }
                }
                efd efdVar2 = null;
                if (tLObject2 instanceof mdd) {
                    y1dVar = ((mdd) tLObject2).updates;
                } else if (tLObject2 instanceof ndd) {
                    nm.h3(new og2(mk7Var2, (ndd) tLObject2, j2, (byte) 3));
                    return;
                } else if (tLObject2 instanceof efd) {
                    efdVar2 = (efd) tLObject2;
                    y1dVar = efdVar2.updates;
                } else if (tLObject2 instanceof y1d) {
                    y1dVar = (y1d) tLObject2;
                } else {
                    ug4.d("unexpected " + tLObject2 + " in addUserToChat");
                    nm.h3(new gp0(ubfVar2, (byte) 11));
                    return;
                }
                int i2 = 0;
                while (true) {
                    if (i2 < y1dVar.updates.size()) {
                        rvc rvcVar = y1dVar.updates.get(i2);
                        if ((rvcVar instanceof wyc) && (((wyc) rvcVar).message.action instanceof jec)) {
                            z7 = true;
                            break;
                        }
                        i2++;
                    } else {
                        z7 = false;
                        break;
                    }
                }
                mk7Var2.d4(y1dVar, false);
                if (efdVar2 != null && !efdVar2.missing_invitees.isEmpty()) {
                    nm.h3(new sh7(mk7Var2, y1dVar, ubfVar2, efdVar2, j2, (byte) 0));
                    return;
                }
                y1d y1dVar2 = y1dVar;
                if (z8) {
                    if (!z4 && !z7 && (sbcVar instanceof xbc)) {
                        mk7Var2.C0(j2, true);
                    }
                    nm.i3(new ki7(mk7Var2, j2, (byte) 14), 1000L);
                }
                if (z8 && (sbcVar instanceof xbc)) {
                    nm.h3(new ki7(mk7Var2, j2, (byte) 12));
                    k2dVar2 = k2dVar3;
                    b = 1;
                    mk7Var2.getMessagesStorage().Y1(-j2, j2, new ArrayList(), null);
                } else {
                    k2dVar2 = k2dVar3;
                    b = 1;
                }
                if (runnable2 != null) {
                    nm.h3(new kh7(mk7Var2, y1dVar2, runnable2, b));
                }
                if (ubfVar2 != null) {
                    nm.h3(new gp0(ubfVar2, (byte) 9));
                }
                if (faf.D(k2dVar2) && !qe2.V(O0) && z7) {
                    nm.h3(new ki7(mk7Var2, j2, (byte) 13));
                }
            }
        });
    }

    public final void j0(bxb bxbVar, k2d k2dVar, bxb bxbVar2, int i) {
        long j;
        g8c o1;
        if (k2dVar != null) {
            j = k2dVar.id;
        } else if (bxbVar2 != null) {
            j = bxbVar2.id;
        } else {
            j = 0;
        }
        long j2 = j;
        if (i == 0) {
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new dl7(messagesStorage, -bxbVar.id, j2, (byte) 3));
        }
        ?? tLMethod = new TLMethod();
        tLMethod.channel = k1(bxbVar);
        if (k2dVar != null) {
            o1 = q1(k2dVar);
        } else {
            o1 = o1(bxbVar2);
        }
        tLMethod.participant = o1;
        getConnectionsManager().sendRequest(tLMethod, new rv0(this, bxbVar, k2dVar, bxbVar2, (byte) 11));
    }

    public final y4c j1(long j) {
        return k1(O0(Long.valueOf(j)));
    }

    public final void j2(long j, k2d k2dVar, bxb bxbVar) {
        if (k2dVar != null || bxbVar != null) {
            SharedPreferences.Editor edit = this.c4.edit();
            edit.putInt("dialog_bar_vis3" + j, 3);
            edit.remove("dialog_bar_invite" + j);
            edit.commit();
            if (!gj3.B(j)) {
                ?? tLMethod = new TLMethod();
                if (k2dVar != null) {
                    tLMethod.peer = n1(k2dVar.id);
                } else {
                    tLMethod.peer = n1(-bxbVar.id);
                }
                getConnectionsManager().sendRequest(tLMethod, new bg1((byte) 2));
            }
        }
    }

    public final void j3(long j, long j2, boolean z, int i, int i2, int i3, boolean z2, int i4, int i5, int i6, int i7, long j3, int i8, int i9, boolean z3) {
        int i10;
        if (j3 != 0) {
            i10 = i8;
        } else {
            i10 = 0;
        }
        k3(j, j2, z, i, i2, i3, z2, i4, i5, i6, 0, i7, j3, i9, i10, 0, 0, false, 0, true, true, z3, null, 0L);
    }

    public final void j4(long j, d1c d1cVar) {
        sp6 sp6Var = this.W;
        if (sp6Var.h(j) < 0) {
            if (!qe2.o0(this.currentAccount, j) || qe2.z(this.currentAccount, 24, j)) {
                zz6 mediaDataController = getMediaDataController();
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                int i = 1;
                if (size > 0) {
                    g0c g0cVar = (g0c) arrayList.get(size - 1);
                    if (d1cVar.date < gj3.i(g0cVar, mediaDataController.U(g0cVar.id, 0L))) {
                        return;
                    }
                }
                ?? tLObject = new TLObject();
                tLObject.id = j;
                tLObject.draft = d1cVar;
                tLObject.folder_id = ((Integer) mediaDataController.w1.g(j, 0)).intValue();
                if (j >= 0 || !qe2.T(O0(Long.valueOf(-j)))) {
                    i = 0;
                }
                tLObject.flags = i;
                sp6Var.k(j, tLObject);
                arrayList.add(tLObject);
                m5(null);
            }
        }
    }

    public final void j5(p7d p7dVar) {
        this.w5 = p7dVar;
        int i = this.currentAccount;
        long j = p7dVar.hash;
        this.x5.g(i, null, p7dVar);
        getNotificationCenter().k(ex7.a6, new Object[0]);
    }

    public final void k(long j, k2d k2dVar, String str, e eVar, boolean z, Runnable runnable, yj7 yj7Var) {
        j(j, k2dVar, 0, str, eVar, z, runnable, yj7Var, null, false);
    }

    public final void k0(w8c w8cVar) {
        TLRPC.Photo photo;
        long e = getUserConfig().e();
        if (w8cVar == null) {
            vj7 W0 = W0(e);
            ArrayList arrayList = W0.b;
            if (arrayList.size() > 0 && (photo = (TLRPC.Photo) arrayList.get(0)) != null) {
                W0.e(photo.id);
            }
            ?? tLMethod = new TLMethod();
            tLMethod.id = new w8c((byte) 1);
            k2d b2 = b2(Long.valueOf(getUserConfig().e()));
            if (b2 == null) {
                b2 = getUserConfig().f();
            }
            if (b2 == null) {
                return;
            }
            if (b2.photo != null) {
                cn7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new dl7(messagesStorage, b2.id, b2.photo.photo_id, (byte) 0));
            }
            getNotificationCenter().k(ex7.l0, new Object[0]);
            getNotificationCenter().k(2, Integer.valueOf(A5));
            getConnectionsManager().sendRequest(tLMethod, new pe7(this, e, (byte) 4));
            return;
        }
        ?? tLMethod2 = new TLMethod();
        tLMethod2.id = new ArrayList<>();
        tLMethod2.id.add(w8cVar);
        W0(e).e(w8cVar.id);
        getConnectionsManager().sendRequest(tLMethod2, null);
    }

    public final void k2() {
        if (this.v2 == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(this.v2.id);
        getConnectionsManager().sendRequest(tLMethod, new bg1((byte) 2));
        Utilities.d.b(new ze7(this, (byte) 27));
        z4();
    }

    public final void k3(final long j, final long j2, final boolean z, final int i, final int i2, final int i3, boolean z2, final int i4, final int i5, final int i6, final int i7, final int i8, final long j3, final int i9, final int i10, final int i11, final int i12, final boolean z3, final int i13, boolean z4, final boolean z6, final boolean z7, xqe xqeVar, long j4) {
        int i14;
        xqe xqeVar2;
        TLRPC.TL_forumTopic g;
        if (z21.a) {
            StringBuilder o = nu8.o(j, "load messages in chat ", " topic_id ");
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
            ug4.b(o.toString());
        } else {
            i14 = i4;
        }
        if (z21.a && xqeVar == null && i8 == 0) {
            xqeVar2 = new xqe("MessageLoaderLogger dialogId=" + j + " index=" + i9 + " count=" + i);
        } else {
            xqeVar2 = xqeVar;
        }
        int i15 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
        if ((i15 == 0 || z7 || i8 == 8 || i8 == 3 || i8 == 5 || i8 == 9) && i8 != 2 && (z2 || gj3.B(j))) {
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.getClass();
            messagesStorage.a.b(new kl7(messagesStorage, xqe.d(xqeVar2, "MessagesStorage.getMessages: storageQueue.postRunnable"), xqeVar2, j, j2, i, i2, i3, i14, i5, i6, i8, j3, i9, z6, z7));
            return;
        }
        xqe xqeVar3 = xqeVar2;
        int i16 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        bxb O0 = i16 < 0 ? O0(Long.valueOf(-j)) : null;
        if (i8 == 9) {
            ?? tLMethod = new TLMethod();
            tLMethod.peer = n1(j);
            tLMethod.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequestTyped(tLMethod, new nbf() {
                @Override
                public final void a(Object obj, Object obj2) {
                    nad nadVar = (nad) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    if (nadVar != null && !(nadVar instanceof pad)) {
                        kfd kfdVar = new kfd();
                        ArrayList<k2c> arrayList = nadVar.messages;
                        int size = arrayList.size();
                        int i17 = 0;
                        while (i17 < size) {
                            k2c k2cVar = arrayList.get(i17);
                            i17++;
                            kfdVar.messages.add(v74.b(k2cVar));
                        }
                        mk7.this.Z3(kfdVar, kfdVar.messages.size(), j, j2, i, i2, i3, false, i5, i10, i7, i11, i12, i6, false, i8, j3, i9, z3, i13, z6, z7, null);
                    }
                }
            }), i5);
        } else if (i8 == 5) {
            m2e m2eVar = new m2e();
            m2eVar.shortcut_id = (int) j3;
            m2eVar.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(m2eVar, new vg7(this, j, j2, i, i2, i3, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
        } else if (i15 == 0) {
            if (i8 == 2) {
                return;
            }
            if (i8 == 1) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.peer = n1(j);
                tLMethod2.hash = j4;
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod2, new vg7(this, i2, i3, j, j2, i, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
                return;
            }
            boolean z8 = this.K4.contains(Integer.valueOf(i5)) && this.W.f(j) == null;
            if (!qe2.p0(O0) && z4 && !z8 && ((i6 == 3 || i6 == 2) && i7 == 0)) {
                final f2e f2eVar = new f2e();
                g8c n1 = n1(j);
                ?? tLObject = new TLObject();
                tLObject.peer = n1;
                f2eVar.peers.add(tLObject);
                getConnectionsManager().sendRequest(f2eVar, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                        mk7 mk7Var = mk7.this;
                        int i17 = i5;
                        if (tLObject2 != null) {
                            ofd ofdVar = (ofd) tLObject2;
                            if (!ofdVar.dialogs.isEmpty()) {
                                g0c g0cVar = ofdVar.dialogs.get(0);
                                if (g0cVar.top_message != 0) {
                                    ydd yddVar = new ydd();
                                    yddVar.chats = ofdVar.chats;
                                    yddVar.users = ofdVar.users;
                                    yddVar.dialogs = ofdVar.dialogs;
                                    yddVar.messages = ofdVar.messages;
                                    mk7Var.getMessagesStorage().j1(yddVar, 2);
                                }
                                mk7Var.k3(j, j2, z, i, i2, i3, false, i4, i17, i6, g0cVar.top_message, 0, j3, i9, i10, g0cVar.unread_count, i12, z3, g0cVar.unread_mentions_count, false, z6, z7, null, 0L);
                                return;
                            }
                            return;
                        }
                        nm.h3(new ya6(mk7Var, i17, f2eVar, tL_error, (byte) 9));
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
            } else if (i16 < 0 && i2 != 0 && qe2.T(O0)) {
                tLMethod3.add_offset = -1;
                tLMethod3.limit++;
            }
            tLMethod3.limit = i;
            tLMethod3.offset_id = i2;
            tLMethod3.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod3, new wg7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, tLMethod3, (byte) 2)), i5);
        } else if (i8 == 3 || qe2.p0(O0)) {
            ?? tLMethod4 = new TLMethod();
            tLMethod4.peer = n1(j3);
            if (qe2.p0(O0)) {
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
            } else if (i16 < 0 && i2 != 0 && qe2.T(O0)) {
                tLMethod4.add_offset = -1;
                tLMethod4.limit++;
            }
            tLMethod4.limit = i;
            tLMethod4.offset_id = i2;
            tLMethod4.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod4, new wg7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, tLMethod4, (byte) 0)), i5);
        } else if (z4 && z7 && i6 == 2 && i7 == 0 && (g = this.m4.g(-j, j3)) != null) {
            k3(j, j2, z, i, i2, i3, false, i4, i5, i6, g.top_message, i8, j3, i9, i10, g.unread_count, i12, z3, g.unread_mentions_count, false, z6, z7, xqeVar3, 0L);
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
            } else if (i16 < 0 && i2 != 0 && qe2.T(O0)) {
                tLMethod5.add_offset = -1;
                tLMethod5.limit++;
            }
            tLMethod5.limit = i;
            tLMethod5.offset_id = i2;
            tLMethod5.hash = j4;
            System.currentTimeMillis();
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod5, new wg7(this, i, i2, i3, i10, i6, j, j2, i5, i7, i11, i12, i8, j3, i9, z3, i13, z6, z7, tLMethod5)), i5);
        }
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

    public final void l(bxb bxbVar, e eVar, ArrayList arrayList, int i, pv2 pv2Var, pv2 pv2Var2, s28 s28Var) {
        int size = arrayList.size();
        int[] iArr = {0};
        efd efdVar = new efd();
        efdVar.updates = new y1d();
        bxb bxbVar2 = bxbVar;
        long j = bxbVar2.id;
        for (int i2 = 0; i2 < size; i2++) {
            k2d k2dVar = (k2d) arrayList.get(i2);
            j(j, k2dVar, i, null, eVar, false, new y57(pv2Var, k2dVar, (byte) 27), new ao6(pv2Var2, k2dVar, (byte) 14), new dg7(this, efdVar, iArr, size, bxbVar2, s28Var), false);
            n4(k2dVar, false, false);
            bxbVar2 = bxbVar;
        }
    }

    public final void l2(xle xleVar, wle wleVar, boolean z) {
        TLRPC.TL_theme tL_theme;
        String str;
        boolean z2;
        boolean z3;
        if (wleVar != null) {
            tL_theme = wleVar.r;
            str = wleVar.o;
        } else {
            tL_theme = xleVar.J;
            str = xleVar.e;
        }
        if (wleVar == null && xleVar.h) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wleVar != null) {
            z3 = wleVar.q;
        } else {
            z3 = xleVar.n;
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
        getConnectionsManager().sendRequest(tLMethod, new bg1((byte) 2));
        if (!TextUtils.isEmpty(str)) {
            ?? tLMethod2 = new TLMethod();
            ?? tLObject2 = new TLObject();
            tLObject2.slug = str;
            tLMethod2.wallpaper = tLObject2;
            ?? tLObject3 = new TLObject();
            tLMethod2.settings = tLObject3;
            tLObject3.blur = z2;
            tLObject3.motion = z3;
            getConnectionsManager().sendRequest(tLMethod2, new bg1((byte) 2));
        }
    }

    public final void l3(k2d k2dVar, bxb bxbVar, boolean z) {
        long j;
        if (k2dVar == null) {
            if (bxbVar != null) {
                j = -bxbVar.id;
            } else {
                return;
            }
        } else {
            j = k2dVar.id;
        }
        sp6 sp6Var = this.p0;
        if (sp6Var.h(j) < 0) {
            if (z21.a) {
                ug4.b("request spam button for " + j);
            }
            int i = this.c4.getInt("dialog_bar_vis3" + j, 0);
            if (!z && (i == 1 || i == 3)) {
                if (z21.a) {
                    ug4.b("dialog bar already hidden for " + j);
                    return;
                }
                return;
            }
            sp6Var.k(j, Boolean.TRUE);
            ?? tLMethod = new TLMethod();
            if (k2dVar != null) {
                tLMethod.peer = n1(k2dVar.id);
            } else {
                tLMethod.peer = n1(-bxbVar.id);
            }
            getConnectionsManager().sendRequest(tLMethod, new pe7(this, j, (byte) 17));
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
        ?? tLMethod = new TLMethod();
        tLMethod.flags |= 1;
        tLMethod.open_external_browser = z;
        tLMethod.url = str;
        getConnectionsManager().sendRequestTyped(tLMethod, new sf7(this, (byte) 3));
    }

    public final boolean m0() {
        int i = 0;
        while (true) {
            sj7[] sj7VarArr = this.Q;
            if (i < sj7VarArr.length) {
                if (w0(sj7VarArr[i])) {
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
        getNotificationCenter().k(ex7.I5, Integer.valueOf(i));
    }

    public final void m3(int i) {
        SparseIntArray sparseIntArray = this.m2;
        if (sparseIntArray.indexOfKey(i) < 0) {
            SharedPreferences j = getUserConfig().j();
            if (!j.getBoolean("2pinnedDialogsLoaded" + i, false)) {
                sparseIntArray.put(i, 1);
                ?? tLMethod = new TLMethod();
                tLMethod.folder_id = i;
                getConnectionsManager().sendRequest(tLMethod, new pf7(this, i, (byte) 0));
            }
        }
    }

    public final void m4(long j, oe2 oe2Var) {
        this.i1.k(oe2Var.b.id, oe2Var);
        this.j1.k(j, oe2Var);
        dxb P0 = P0(j);
        if (P0 != null) {
            P0.call = oe2Var.h(oe2Var.a);
        }
        getNotificationCenter().k(ex7.x2, Long.valueOf(j), Long.valueOf(oe2Var.b.id), Boolean.FALSE);
        h3(0, j, true);
    }

    public final void m5(defpackage.sp6 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk7.m5(sp6):void");
    }

    public final void n(ArrayList arrayList) {
        SharedPreferences.Editor edit = w1(this.currentAccount).c4.edit();
        for (int i = 0; i < arrayList.size(); i++) {
            g0c g0cVar = (g0c) arrayList.get(i);
            if (g0cVar.peer != null && (g0cVar.notify_settings instanceof alc)) {
                rz7 rz7Var = getNotificationsController().k0;
                rz7Var.getClass();
                long G1 = dc7.G1(g0cVar.peer);
                if ((g0cVar.notify_settings.flags & 2) != 0) {
                    edit.putBoolean(zt6.n(G1, "silent_"), g0cVar.notify_settings.silent);
                } else {
                    edit.remove("silent_" + G1);
                }
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(rz7Var.a);
                zkc zkcVar = g0cVar.notify_settings;
                if ((zkcVar.flags & 4) != 0) {
                    if (zkcVar.mute_until > connectionsManager.getCurrentTime()) {
                        if (g0cVar.notify_settings.mute_until > connectionsManager.getCurrentTime() + 31536000) {
                            edit.putInt("notify2_" + G1, 2);
                            g0cVar.notify_settings.mute_until = Integer.MAX_VALUE;
                        } else {
                            edit.putInt("notify2_" + G1, 3);
                            edit.putInt(zt6.n(G1, "notifyuntil_"), g0cVar.notify_settings.mute_until);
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
        Utilities.d.b(new lf7(this, i, (byte) 1));
        if (sparseArray != null) {
            nm.h3(new oj6(this, j, sparseArray, (byte) 4));
        }
    }

    public final g8c n1(long j) {
        if (j == getUserConfig().e()) {
            return new TLObject();
        }
        if (j < 0) {
            long j2 = -j;
            bxb O0 = O0(Long.valueOf(j2));
            if (qe2.T(O0)) {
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
        k2d b2 = b2(Long.valueOf(j));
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

    public final void n3(boolean z, b81 b81Var) {
        if (b81Var != null) {
            this.C4 = b81Var;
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
            getConnectionsManager().sendRequest(new r0e((byte) 1), new re7(this, (byte) 19));
        }
    }

    public final boolean n4(defpackage.k2d r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk7.n4(k2d, boolean, boolean):boolean");
    }

    public final boolean n5() {
        return !this.r4.g3.f;
    }

    public final void o(ArrayList arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            SharedPreferences.Editor editor = null;
            ArrayList arrayList2 = null;
            for (int i = 0; i < size; i++) {
                g0c g0cVar = (g0c) arrayList.get(i);
                if (g0cVar instanceof q0c) {
                    ukc ukcVar = g0cVar.peer;
                    if (ukcVar instanceof llc) {
                        long j = ukcVar.user_id;
                        if (v2(j) != g0cVar.spam) {
                            if (editor == null) {
                                editor = this.c4.edit();
                            }
                            i4(editor, j, g0cVar.spam);
                            if (g0cVar.spam) {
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
                nm.h3(new we7(this, arrayList2, (byte) 3));
            }
        }
    }

    public final void o0(boolean z) {
        l2d c2 = c2(getUserConfig().e());
        if (c2 != null) {
            c2.sponsored_enabled = false;
            getMessagesStorage().r2(c2, false);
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
        i3(b2(Long.valueOf(j)), i, true, null);
    }

    public final void o3() {
        if (this.P0) {
            return;
        }
        this.P0 = true;
        getConnectionsManager().sendRequest(new TLMethod<>(), new re7(this, (byte) 11));
    }

    public final void o4(ArrayList arrayList, boolean z) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                if (n4((k2d) arrayList.get(i), z, false)) {
                    z2 = true;
                }
            }
            if (z2) {
                nm.h3(new ei7(this, (byte) 12));
            }
        }
    }

    public final void o5(bxb bxbVar, int i, boolean z, do1 do1Var) {
        if (bxbVar == null) {
            return;
        }
        Utilities.d.b(new nn3(this, bxbVar, z, i, do1Var));
    }

    public final boolean p(ArrayList arrayList) {
        if (arrayList == null) {
            return false;
        }
        int size = arrayList.size();
        int i = 0;
        boolean z = false;
        while (i < size) {
            xxc xxcVar = (xxc) arrayList.get(i);
            int size2 = xxcVar.folder_peers.size();
            for (int i2 = 0; i2 < size2; i2++) {
                h3c h3cVar = xxcVar.folder_peers.get(i2);
                g0c g0cVar = (g0c) this.W.f(gj3.n(h3cVar.peer));
                if (g0cVar != null) {
                    int i3 = g0cVar.folder_id;
                    int i4 = h3cVar.folder_id;
                    if (i3 != i4) {
                        g0cVar.pinned = false;
                        g0cVar.pinnedNum = 0;
                        g0cVar.folder_id = i4;
                        this.m0 = true;
                        B();
                    }
                }
            }
            getMessagesStorage().N1(((xxc) arrayList.get(i)).folder_peers, null, 0L, 0);
            i++;
            z = true;
        }
        return z;
    }

    public final void p0(long j, int i, long j2) {
        getMessagesStorage().w1(j);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i));
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new im7(messagesStorage, arrayList, j2, (byte) 1));
    }

    public final g8c p1(ukc ukcVar) {
        if (ukcVar instanceof jlc) {
            ?? tLObject = new TLObject();
            tLObject.chat_id = ukcVar.chat_id;
            return tLObject;
        } else if (ukcVar instanceof hlc) {
            bxb O0 = O0(Long.valueOf(ukcVar.channel_id));
            if (O0 != null && O0.access_hash == 0) {
                long j = O0.fromMessageDialogId;
                if (j != 0 && j != ukcVar.channel_id && O0.fromMessageId != 0) {
                    ?? tLObject2 = new TLObject();
                    tLObject2.channel_id = ukcVar.channel_id;
                    tLObject2.peer = n1(O0.fromMessageDialogId);
                    tLObject2.msg_id = O0.fromMessageId;
                    return tLObject2;
                }
            }
            ?? tLObject3 = new TLObject();
            tLObject3.channel_id = ukcVar.channel_id;
            if (O0 != null) {
                tLObject3.access_hash = O0.access_hash;
            }
            return tLObject3;
        } else {
            k2d b2 = b2(Long.valueOf(ukcVar.user_id));
            if (b2 != null && b2.access_hash == 0 && b2.fromMessageDialogId != 0 && b2.fromMessageId != 0) {
                ?? tLObject4 = new TLObject();
                tLObject4.user_id = ukcVar.user_id;
                tLObject4.peer = n1(b2.fromMessageDialogId);
                tLObject4.msg_id = b2.fromMessageId;
                return tLObject4;
            }
            ?? tLObject5 = new TLObject();
            tLObject5.user_id = ukcVar.user_id;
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

    public final void p3(long j, bxb bxbVar) {
        g8c g8cVar;
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (bxbVar instanceof fzb) {
            long j2 = bxbVar.id;
            sp6 sp6Var = this.X0;
            if (sp6Var.h(j2) < 0) {
                int i = (bxbVar.access_hash > 0L ? 1 : (bxbVar.access_hash == 0L ? 0 : -1));
                if (i == 0 && bxbVar.fromMessageDialogId != 0 && bxbVar.fromMessageId != 0) {
                    ?? tLObject = new TLObject();
                    tLObject.channel_id = bxbVar.id;
                    tLObject.peer = n1(bxbVar.fromMessageDialogId);
                    tLObject.msg_id = bxbVar.fromMessageId;
                    g8cVar = tLObject;
                } else if (i == 0) {
                    if (j != 0) {
                        getMessagesStorage().w1(j);
                        return;
                    }
                    return;
                } else {
                    ?? tLObject2 = new TLObject();
                    tLObject2.channel_id = bxbVar.id;
                    tLObject2.access_hash = bxbVar.access_hash;
                    g8cVar = tLObject2;
                }
                sp6Var.k(bxbVar.id, Boolean.TRUE);
                f2e f2eVar = new f2e();
                ?? tLObject3 = new TLObject();
                tLObject3.peer = g8cVar;
                f2eVar.peers.add(tLObject3);
                if (j == 0) {
                    try {
                        nativeByteBuffer = new NativeByteBuffer(bxbVar.getObjectSize() + 4);
                    } catch (Exception e) {
                        nativeByteBuffer = null;
                        exc = e;
                    }
                    try {
                        nativeByteBuffer.writeInt32(0);
                        bxbVar.serializeToStream(nativeByteBuffer);
                    } catch (Exception e2) {
                        exc = e2;
                        ug4.g(exc, true);
                        j = getMessagesStorage().B(nativeByteBuffer);
                        getConnectionsManager().sendRequest(f2eVar, new eg7(this, j, bxbVar, (byte) 5));
                    }
                    j = getMessagesStorage().B(nativeByteBuffer);
                }
                getConnectionsManager().sendRequest(f2eVar, new eg7(this, j, bxbVar, (byte) 5));
            }
        }
    }

    public final void p4(int i, String str) {
        if (!TextUtils.isEmpty(str) && !this.h2 && getUserConfig().e() != 0) {
            if (!getUserConfig().d || !str.equals(apa.f)) {
                this.h2 = true;
                this.i2 = SystemClock.elapsedRealtime();
                if (apa.k == null) {
                    apa.k = new byte[256];
                    Utilities.b.nextBytes(apa.k);
                    apa.z();
                }
                ?? tLMethod = new TLMethod();
                tLMethod.other_uids = new ArrayList<>();
                tLMethod.token_type = i;
                tLMethod.token = str;
                tLMethod.no_muted = false;
                tLMethod.secret = apa.k;
                for (int i2 = 0; i2 < 4; i2++) {
                    t9f h = t9f.h(i2);
                    if (i2 != this.currentAccount && h.o()) {
                        long e = h.e();
                        tLMethod.other_uids.add(Long.valueOf(e));
                        if (z21.a) {
                            h50.q(this.currentAccount, nu8.o(e, "add other uid = ", " for account "));
                        }
                    }
                }
                getConnectionsManager().sendRequest(tLMethod, new zi7(this, i, str, (byte) 0));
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

    public final void q(ArrayList arrayList, ArrayList arrayList2, nlc nlcVar) {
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
        this.C3 = nlcVar;
        getNotificationCenter().k(ex7.u1, new Object[0]);
        SharedPreferences.Editor edit = this.d4.edit();
        edit.putStringSet("pendingSuggestions", this.A3);
        edit.putStringSet("dismissedSuggestions", this.B3);
        edit.apply();
    }

    public final boolean q2(bxb bxbVar) {
        bxb O0;
        if (bxbVar == null) {
            return false;
        }
        y4c y4cVar = bxbVar.migrated_to;
        if (y4cVar != null && (O0 = O0(Long.valueOf(y4cVar.channel_id))) != null) {
            return O0.noforwards;
        }
        return bxbVar.noforwards;
    }

    public final void q3(g8c g8cVar, long j) {
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        if (g8cVar != null) {
            long m = gj3.m(g8cVar);
            sp6 sp6Var = this.Y0;
            if (sp6Var.h(m) >= 0) {
                return;
            }
            sp6Var.k(m, Boolean.TRUE);
            if (z21.a) {
                ug4.b("load unknown dialog " + m);
            }
            f2e f2eVar = new f2e();
            ?? tLObject = new TLObject();
            tLObject.peer = g8cVar;
            f2eVar.peers.add(tLObject);
            if (j == 0) {
                NativeByteBuffer nativeByteBuffer2 = null;
                try {
                    nativeByteBuffer = new NativeByteBuffer(g8cVar.getObjectSize() + 4);
                } catch (Exception e) {
                    exc = e;
                }
                try {
                    nativeByteBuffer.writeInt32(15);
                    g8cVar.serializeToStream(nativeByteBuffer);
                } catch (Exception e2) {
                    exc = e2;
                    nativeByteBuffer2 = nativeByteBuffer;
                    ug4.g(exc, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j = getMessagesStorage().B(nativeByteBuffer);
                    getConnectionsManager().sendRequest(f2eVar, new if7(this, j, m, (byte) 1));
                }
                j = getMessagesStorage().B(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(f2eVar, new if7(this, j, m, (byte) 1));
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
            if (!w2((g0c) this.W.f(j)) && m0()) {
                m5(null);
                getNotificationCenter().k(ex7.R2, Long.valueOf(j));
            }
        }
    }

    public final boolean q5() {
        String str = (String) this.r4.e2.g;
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

    public final void r(u1d u1dVar) {
        p7d p7dVar = this.w5;
        if (p7dVar == null) {
            return;
        }
        if (u1dVar.delete) {
            if (uvg.a(u1dVar.flags, 1)) {
                boolean z = u1dVar.open_external_browser;
                p7d p7dVar2 = this.w5;
                if (z) {
                    l0(p7dVar2.external_exceptions, u1dVar.exception);
                } else {
                    l0(p7dVar2.inapp_exceptions, u1dVar.exception);
                }
            } else {
                l0(this.w5.external_exceptions, u1dVar.exception);
                l0(this.w5.inapp_exceptions, u1dVar.exception);
            }
        } else if (u1dVar.open_external_browser) {
            ArrayList<c5d> arrayList = p7dVar.external_exceptions;
            c5d c5dVar = u1dVar.exception;
            l0(arrayList, c5dVar);
            arrayList.add(c5dVar);
            l0(this.w5.inapp_exceptions, u1dVar.exception);
        } else {
            ArrayList<c5d> arrayList2 = p7dVar.inapp_exceptions;
            c5d c5dVar2 = u1dVar.exception;
            l0(arrayList2, c5dVar2);
            arrayList2.add(c5dVar2);
            l0(this.w5.external_exceptions, u1dVar.exception);
        }
        j5(this.w5);
    }

    public final void r0(int i, boolean[] zArr) {
        ArrayList arrayList;
        if (i == 0) {
            return;
        }
        long j = i | 2305843009213693952L;
        sp6 sp6Var = this.W;
        if (((g0c) sp6Var.f(j)) instanceof s0c) {
            zArr[0] = false;
            return;
        }
        zArr[0] = true;
        s0c s0cVar = new s0c();
        s0cVar.id = j;
        s0cVar.peer = new TLObject();
        ?? tLObject = new TLObject();
        s0cVar.folder = tLObject;
        tLObject.id = i;
        tLObject.title = fj6.M0(2131754089, null);
        s0cVar.pinned = true;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            arrayList = this.y;
            if (i2 >= arrayList.size()) {
                break;
            }
            g0c g0cVar = (g0c) arrayList.get(i2);
            if (!g0cVar.pinned) {
                if (g0cVar.id != this.x2) {
                    break;
                }
            } else {
                i3 = Math.max(g0cVar.pinnedNum, i3);
            }
            i2++;
        }
        s0cVar.pinnedNum = i3 + 1;
        ydd yddVar = new ydd();
        yddVar.dialogs.add(s0cVar);
        getMessagesStorage().j1(yddVar, 1);
        sp6Var.k(j, s0cVar);
        arrayList.add(0, s0cVar);
    }

    public final boolean r2(long j) {
        if (j < 0) {
            return qe2.Y(O0(Long.valueOf(-j)));
        }
        return false;
    }

    public final void r3(int i, k2d k2dVar, boolean z) {
        cn7 messagesStorage = getMessagesStorage();
        if (k2dVar == null) {
            messagesStorage.getClass();
        } else {
            messagesStorage.a.b(new tt1(messagesStorage, k2dVar, z, i, (byte) 9));
        }
    }

    public final void r4(ArrayList arrayList, long j) {
        if (j != 0 || (arrayList != null && !arrayList.isEmpty())) {
            f2e f2eVar = new f2e();
            sp6 sp6Var = this.H4;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    g8c n1 = n1(((g0c) arrayList.get(i)).id);
                    if (!(n1 instanceof i8c) || n1.access_hash != 0) {
                        ?? tLObject = new TLObject();
                        tLObject.peer = n1;
                        long m = gj3.m(n1);
                        Long l = (Long) sp6Var.f(m);
                        if (l == null || System.currentTimeMillis() - l.longValue() > 240000) {
                            f2eVar.peers.add(tLObject);
                            sp6Var.k(m, Long.valueOf(System.currentTimeMillis()));
                        }
                    }
                }
            } else {
                g8c n12 = n1(j);
                if (!(n12 instanceof i8c) || n12.access_hash != 0) {
                    ?? tLObject2 = new TLObject();
                    tLObject2.peer = n12;
                    long m2 = gj3.m(n12);
                    Long l2 = (Long) sp6Var.f(m2);
                    if (l2 == null || System.currentTimeMillis() - l2.longValue() > 240000) {
                        f2eVar.peers.add(tLObject2);
                        sp6Var.k(m2, Long.valueOf(System.currentTimeMillis()));
                    }
                } else {
                    return;
                }
            }
            if (f2eVar.peers.isEmpty()) {
                return;
            }
            getConnectionsManager().sendRequest(f2eVar, new re7(this, (byte) 24));
        }
    }

    public final boolean r5(k2d k2dVar) {
        if (k2dVar != null && k2dVar.id == this.r4.u3.f()) {
            return true;
        }
        String str = (String) this.r4.e2.g;
        int hashCode = str.hashCode();
        if (hashCode != -1609594047) {
            if (hashCode != -318452137) {
                if (hashCode == 270940796) {
                    str.equals("disabled");
                }
            } else if (str.equals("premium") && k2dVar != null && k2dVar.premium) {
                return true;
            } else {
                return false;
            }
        } else if (str.equals("enabled")) {
            return true;
        }
        return false;
    }

    public final void s(v1d v1dVar) {
        p7d p7dVar = this.w5;
        if (p7dVar == null) {
            return;
        }
        p7dVar.open_external_browser = v1dVar.open_external_browser;
        p7dVar.display_close_button = v1dVar.display_close_button;
        j5(p7dVar);
    }

    public final Runnable s0(long j, int i, bk7 bk7Var) {
        int i2;
        long j2;
        int i3;
        int i4;
        mk7 mk7Var;
        SharedPreferences sharedPreferences = w1(this.currentAccount).c4;
        if (i == 0) {
            i2 = sharedPreferences.getInt("diditem" + j, 0);
        } else {
            i2 = i;
        }
        int generateClassGuid = ConnectionsManager.generateClassGuid();
        if (gj3.y(j)) {
            j2 = -j;
        } else {
            j2 = 0;
        }
        if (j2 != 0 && getMessagesController().O0(Long.valueOf(j2)) == null) {
            boolean[] zArr = new boolean[1];
            Runnable[] runnableArr = new Runnable[1];
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new jf7(this, zArr, messagesStorage, j2, runnableArr, j, i2, bk7Var));
            return new kf7(zArr, runnableArr, (byte) 0);
        }
        if (nm.S1()) {
            i3 = 30;
        } else {
            i3 = 20;
        }
        int i5 = i3;
        int i6 = i2;
        kj7 kj7Var = new kj7(this, generateClassGuid, i5, i6, j, bk7Var);
        getNotificationCenter().a(kj7Var, ex7.G);
        getNotificationCenter().a(kj7Var, ex7.H);
        if (i6 != 0) {
            mk7Var = this;
            i4 = generateClassGuid;
            mk7Var.k3(j, 0L, true, i5, i6, 0, true, 0, i4, 3, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        } else {
            i4 = generateClassGuid;
            mk7Var = this;
            mk7Var.k3(j, 0L, true, i5, i6, 0, true, 0, i4, 2, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        }
        return new lf7(mk7Var, i4, (byte) 0);
    }

    public final sbc s1(long j) {
        return u1(b2(Long.valueOf(j)));
    }

    public final boolean s2(long j, long j2) {
        return t2(j, j2, null);
    }

    public final void s3() {
        nm.r(this.v5);
        p7d p7dVar = this.w5;
        mj7 mj7Var = this.x5;
        if (p7dVar == null) {
            mj7Var.e(this.currentAccount, null, new sf7(this, (byte) 0));
        }
        mj7Var.d(this.currentAccount, null);
        mj7Var.c(this.currentAccount, null, new hi7(this, (byte) 2));
    }

    public final void s4(g8c g8cVar, long j) {
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (j == 0) {
            try {
                nativeByteBuffer = new NativeByteBuffer(g8cVar.getObjectSize() + 4);
            } catch (Exception e) {
                nativeByteBuffer = null;
                exc = e;
            }
            try {
                nativeByteBuffer.writeInt32(22);
                g8cVar.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                exc = e2;
                ug4.g(exc, true);
                j = getMessagesStorage().B(nativeByteBuffer);
                long j2 = j;
                ?? tLMethod = new TLMethod();
                tLMethod.peer = g8cVar;
                tLMethod.limit = 1;
                getConnectionsManager().sendRequest(tLMethod, new eg7(this, g8cVar, j2, (byte) 12));
            }
            j = getMessagesStorage().B(nativeByteBuffer);
        }
        long j22 = j;
        ?? tLMethod2 = new TLMethod();
        tLMethod2.peer = g8cVar;
        tLMethod2.limit = 1;
        getConnectionsManager().sendRequest(tLMethod2, new eg7(this, g8cVar, j22, (byte) 12));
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

    public final sbc t1(g8c g8cVar) {
        if (g8cVar == null) {
            return new TLObject();
        }
        if (g8cVar instanceof p8c) {
            return new TLObject();
        }
        if (g8cVar.access_hash == 0) {
            k2d b2 = b2(Long.valueOf(g8cVar.user_id));
            if (b2.access_hash == 0 && b2.fromMessageDialogId != 0 && b2.fromMessageId != 0) {
                ?? tLObject = new TLObject();
                tLObject.user_id = g8cVar.user_id;
                tLObject.peer = n1(b2.fromMessageDialogId);
                tLObject.msg_id = b2.fromMessageId;
                return tLObject;
            }
        }
        ?? tLObject2 = new TLObject();
        tLObject2.user_id = g8cVar.user_id;
        tLObject2.access_hash = g8cVar.access_hash;
        return tLObject2;
    }

    public final boolean t2(long j, long j2, bxb bxbVar) {
        Boolean bool;
        StringBuilder sb = new StringBuilder("notify2_");
        boolean z = false;
        sb.append(dz7.p(j, j2, false));
        String sb2 = sb.toString();
        SharedPreferences sharedPreferences = this.c4;
        int i = sharedPreferences.getInt(sb2, -1);
        if (i == -1) {
            if (bxbVar != null) {
                if (qe2.T(bxbVar) && !bxbVar.megagroup) {
                    z = true;
                }
                bool = Boolean.valueOf(z);
            } else {
                bool = null;
            }
            Boolean bool2 = bool;
            if (j2 != 0) {
                return t2(j, 0L, bxbVar);
            }
            return !getNotificationsController().x(j, bool2, false, false);
        } else if (i == 2) {
            return true;
        } else {
            if (i == 3) {
                if (sharedPreferences.getInt("notifyuntil_" + dz7.p(j, j2, false), 0) >= getConnectionsManager().getCurrentTime()) {
                    return true;
                }
            }
            return false;
        }
    }

    public final void t3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk7.t3():void");
    }

    public final void t4(long j, HashMap hashMap, int i) {
        boolean z;
        HashMap hashMap2;
        sp6 sp6Var;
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
            sp6Var = this.E1;
        } else if (z2) {
            hashMap2 = this.F1;
            sp6Var = this.G1;
        } else {
            hashMap2 = this.B1;
            sp6Var = this.C1;
        }
        HashMap hashMap3 = hashMap2;
        sp6 sp6Var2 = sp6Var;
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            ArrayList arrayList = (ArrayList) entry.getValue();
            ArrayList arrayList2 = (ArrayList) hashMap3.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                hashMap3.put(str, arrayList2);
            }
            arrayList2.addAll(arrayList);
            o3e o3eVar = new o3e();
            o3eVar.message = str;
            getConnectionsManager().sendRequest(o3eVar, new g95(this, hashMap3, str, sp6Var2, j, i));
        }
    }

    public final void t5(long j, boolean z, boolean z2, boolean z3) {
        ?? tLMethod = new TLMethod();
        tLMethod.channel = j1(j);
        tLMethod.enabled = z;
        tLMethod.tabs = z2;
        tLMethod.sidebar = z3;
        getConnectionsManager().sendRequest(tLMethod, new re7(this, (byte) 17), 64);
        getNotificationCenter().k(ex7.A5, Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3));
    }

    public final void u(long j) {
        bxb O0;
        k2d k2dVar = null;
        if (j > 0) {
            k2d b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                k2dVar = b2;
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
        if (k2dVar != null) {
            if (k2dVar.bot) {
                getMediaDataController().Q1(j);
            } else {
                getMediaDataController().S1(j);
            }
        }
        int i = this.D0;
        if (i >= 0) {
            this.D0 = i + 1;
        }
        getNotificationCenter().k(ex7.i0, new Object[0]);
        ?? tLMethod = new TLMethod();
        if (k2dVar != null) {
            tLMethod.id = q1(k2dVar);
        } else {
            tLMethod.id = o1(O0);
        }
        getConnectionsManager().sendRequest(tLMethod, new bg1((byte) 2));
    }

    public final sbc u1(k2d k2dVar) {
        if (k2dVar == null) {
            return new TLObject();
        }
        if (k2dVar.id == getUserConfig().e()) {
            return new TLObject();
        }
        if (k2dVar.access_hash == 0 && k2dVar.fromMessageDialogId != 0 && k2dVar.fromMessageId != 0) {
            ?? tLObject = new TLObject();
            tLObject.user_id = k2dVar.id;
            tLObject.peer = n1(k2dVar.fromMessageDialogId);
            tLObject.msg_id = k2dVar.fromMessageId;
            return tLObject;
        }
        ?? tLObject2 = new TLObject();
        tLObject2.user_id = k2dVar.id;
        tLObject2.access_hash = k2dVar.access_hash;
        return tLObject2;
    }

    public final boolean u2(long j, long j2) {
        return this.c4.getBoolean("sound_enabled_" + dz7.p(j, j2, false), true);
    }

    public final void u3(long r18, int r20, int r21, int r22, boolean r23, long r24, int r26, boolean r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk7.u3(long, int, int, int, boolean, long, int, boolean, int):void");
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
        ?? tLMethod = new TLMethod();
        tLMethod.channel = j1(j);
        tLMethod.enabled = z;
        getConnectionsManager().sendRequest(tLMethod, new re7(this, (byte) 12), 64);
    }

    public final zia v(long j) {
        ArrayList<uzb> arrayList;
        dxb P0 = P0(j);
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        if (P0 != null && (arrayList = P0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                uzb uzbVar = arrayList.get(i2);
                i2++;
                uzb uzbVar2 = uzbVar;
                long n = gj3.n(uzbVar2.peer);
                bxb O0 = O0(Long.valueOf(-n));
                k2d b2 = b2(Long.valueOf(n));
                if (O0 != null || b2 != null) {
                    arrayList2.add(new rj7(O0, uzbVar2, U0(n), b2));
                }
            }
        }
        zia ziaVar = new zia((byte) 10);
        ArrayList arrayList3 = (ArrayList) ziaVar.d;
        ArrayList arrayList4 = (ArrayList) ziaVar.e;
        ArrayList arrayList5 = (ArrayList) ziaVar.c;
        ArrayList arrayList6 = (ArrayList) ziaVar.b;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            rj7 rj7Var = (rj7) obj;
            int c = dr2.c(rj7Var.b, rj7Var.a, rj7Var.d, rj7Var.c);
            if (c == 1) {
                arrayList6.add(rj7Var);
            } else if (c == 2) {
                arrayList5.add(rj7Var);
            } else if (c == 4) {
                arrayList4.add(rj7Var);
            } else if (c == 3) {
                arrayList3.add(rj7Var);
            }
        }
        fg7 fg7Var = this.A4;
        Collections.sort(arrayList6, fg7Var);
        Collections.sort(arrayList5, fg7Var);
        Collections.sort(arrayList3, fg7Var);
        Collections.sort(arrayList4, fg7Var);
        return ziaVar;
    }

    public final void v0(ofd ofdVar) {
        ?? tLObject;
        int size = ofdVar.dialogs.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            g0c g0cVar = ofdVar.dialogs.get(i2);
            if (g0cVar instanceof s0c) {
                s0c s0cVar = (s0c) g0cVar;
                long n = gj3.n(g0cVar.peer);
                if (s0cVar.top_message != 0 && n != 0) {
                    int size2 = ofdVar.messages.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        TLRPC.Message message = ofdVar.messages.get(i3);
                        if (n == dc7.E0(message) && g0cVar.top_message == message.id) {
                            ?? tLObject2 = new TLObject();
                            tLObject2.peer = g0cVar.peer;
                            tLObject2.top_message = g0cVar.top_message;
                            tLObject2.folder_id = s0cVar.folder.id;
                            tLObject2.flags |= 16;
                            ofdVar.dialogs.add(tLObject2);
                            ukc ukcVar = g0cVar.peer;
                            if (ukcVar instanceof hlc) {
                                tLObject = new TLObject();
                                tLObject.channel_id = g0cVar.peer.channel_id;
                                int size3 = ofdVar.chats.size();
                                while (true) {
                                    if (i >= size3) {
                                        break;
                                    }
                                    bxb bxbVar = ofdVar.chats.get(i);
                                    if (bxbVar.id == tLObject.channel_id) {
                                        tLObject.access_hash = bxbVar.access_hash;
                                        break;
                                    }
                                    i++;
                                }
                            } else if (ukcVar instanceof jlc) {
                                tLObject = new TLObject();
                                tLObject.chat_id = g0cVar.peer.chat_id;
                            } else {
                                tLObject = new TLObject();
                                tLObject.user_id = g0cVar.peer.user_id;
                                int size4 = ofdVar.users.size();
                                while (true) {
                                    if (i >= size4) {
                                        break;
                                    }
                                    k2d k2dVar = ofdVar.users.get(i);
                                    if (k2dVar.id == tLObject.user_id) {
                                        tLObject.access_hash = k2dVar.access_hash;
                                        break;
                                    }
                                    i++;
                                }
                            }
                            q3(tLObject, 0L);
                            return;
                        }
                    }
                    return;
                }
                ofdVar.dialogs.remove(s0cVar);
            }
        }
    }

    public final boolean v2(long j) {
        if (j <= 0 || !zt6.y("dialog_bar_spam", j, this.c4, false)) {
            return false;
        }
        return true;
    }

    public final void v3(long j, g8c g8cVar, long j2) {
        mk7 mk7Var;
        long j3;
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        g0c g0cVar = (g0c) this.W.f(j);
        NativeByteBuffer nativeByteBuffer2 = null;
        if (g0cVar != null) {
            g0cVar.unread_mark = true;
            if (g0cVar.unread_count == 0) {
                mk7Var = this;
                j3 = j;
                mk7Var.t2(j3, 0L, null);
            } else {
                mk7Var = this;
                j3 = j;
            }
            mk7Var.getNotificationCenter().k(2, 256);
            mk7Var.getMessagesStorage().M1(j3, true);
            if (mk7Var.m0()) {
                mk7Var.m5(null);
                mk7Var.getNotificationCenter().k(ex7.r, new Object[0]);
            }
        } else {
            mk7Var = this;
            j3 = j;
        }
        if (!gj3.B(j3)) {
            ?? tLMethod = new TLMethod();
            tLMethod.unread = true;
            if (g8cVar == null) {
                g8cVar = mk7Var.n1(j3);
            }
            if (!(g8cVar instanceof o8c)) {
                ?? tLObject = new TLObject();
                tLObject.peer = g8cVar;
                tLMethod.peer = tLObject;
                if (j2 == 0) {
                    try {
                        nativeByteBuffer = new NativeByteBuffer(g8cVar.getObjectSize() + 12);
                    } catch (Exception e) {
                        exc = e;
                    }
                    try {
                        nativeByteBuffer.writeInt32(9);
                        nativeByteBuffer.writeInt64(j3);
                        g8cVar.serializeToStream(nativeByteBuffer);
                    } catch (Exception e2) {
                        exc = e2;
                        nativeByteBuffer2 = nativeByteBuffer;
                        ug4.g(exc, true);
                        nativeByteBuffer = nativeByteBuffer2;
                        j2 = mk7Var.getMessagesStorage().B(nativeByteBuffer);
                        mk7Var.getConnectionsManager().sendRequest(tLMethod, new pe7(mk7Var, j2, (byte) 8));
                    }
                    j2 = mk7Var.getMessagesStorage().B(nativeByteBuffer);
                }
                mk7Var.getConnectionsManager().sendRequest(tLMethod, new pe7(mk7Var, j2, (byte) 8));
            }
        }
    }

    public final void v4(g0c g0cVar) {
        if (g0cVar == null) {
            return;
        }
        long j = g0cVar.id;
        if (this.I.remove(g0cVar) && gj3.x(g0cVar)) {
            Utilities.d.b(new ki7(this, j, (byte) 7));
        }
        this.y.remove(g0cVar);
        this.K.remove(g0cVar);
        this.L.remove(g0cVar);
        this.J.remove(g0cVar);
        this.M.remove(g0cVar);
        this.P.remove(g0cVar);
        this.N.remove(g0cVar);
        this.O.remove(g0cVar);
        this.H.remove(g0cVar);
        int i = 0;
        while (true) {
            sj7[] sj7VarArr = this.Q;
            if (i >= sj7VarArr.length) {
                break;
            }
            sj7 sj7Var = sj7VarArr[i];
            if (sj7Var != null) {
                sj7Var.k.remove(g0cVar);
                this.Q[i].l.remove(g0cVar);
            }
            i++;
        }
        this.w4.remove(g0cVar);
        this.W.l(j);
        ArrayList arrayList = (ArrayList) this.w.get(g0cVar.folder_id);
        if (arrayList != null) {
            arrayList.remove(g0cVar);
        }
        w4(g0cVar);
    }

    public final void v5(final long j, final long j2, boolean z, boolean z2, final boolean z3, final Runnable runnable, final Runnable runnable2) {
        sbc sbcVar;
        ?? tLMethod = new TLMethod();
        tLMethod.channel = j1(j);
        tLMethod.enabled = z;
        tLMethod.apply_to_invites = z2;
        if (z3) {
            if (j2 != 0) {
                sbcVar = s1(j2);
            } else {
                sbcVar = new TLObject();
            }
            tLMethod.guard_bot = sbcVar;
        }
        getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                Runnable runnable3 = runnable;
                if (tLObject != null) {
                    mk7 mk7Var = mk7.this;
                    mk7Var.d4((y1d) tLObject, false);
                    nm.i3(new ri7(mk7Var, z3, j, j2, (byte) 0), 100L);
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
        if (getUserConfig().a0 && !I3()) {
            return true;
        }
        return false;
    }

    public final boolean w0(sj7 sj7Var) {
        if (sj7Var != null) {
            if ((sj7Var.g & 64) == 0) {
                if (this.u4.contains(Integer.valueOf(sj7Var.a))) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean w2(g0c g0cVar) {
        bxb bxbVar;
        if (g0cVar != null) {
            if (!g0cVar.unread_mark) {
                boolean z = g0cVar instanceof r0c;
                long j = g0cVar.id;
                if (z) {
                    fh6 S0 = S0(-j);
                    if (S0.a > 0 || S0.b > 0) {
                    }
                } else {
                    if (j < 0) {
                        bxbVar = O0(Long.valueOf(-j));
                    } else {
                        bxbVar = null;
                    }
                    if (bxbVar != null && (bxbVar.forum || (bxbVar.monoforum && qe2.A(this.currentAccount, bxbVar, 24)))) {
                        long j2 = bxbVar.id;
                        wwe wweVar = this.m4;
                        if (wweVar.m(j2) == null) {
                            if (g0cVar.unread_count > 0 || (g0cVar.unread_mentions_count > 0 && !bxbVar.monoforum)) {
                            }
                        } else {
                            wweVar.i(bxbVar.id);
                            int[] iArr = wwe.w;
                            if (iArr[0] > 0 || (iArr[1] > 0 && !bxbVar.monoforum)) {
                            }
                        }
                    } else if (g0cVar.unread_count > 0 || (g0cVar.unread_mentions_count > 0 && !qe2.p0(bxbVar))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void w3(ArrayList arrayList, long j) {
        ArrayList arrayList2 = (ArrayList) this.X.f(j);
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                dc7 dc7Var = (dc7) arrayList2.get(i);
                if (dc7Var != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        } else if (dc7Var.j1() == ((Integer) arrayList.get(i2)).intValue()) {
                            dc7Var.Z = true;
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
    }

    public final void w4(g0c g0cVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        long j = g0cVar.id;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        sp6 sp6Var = this.x;
        if (i > 0) {
            k2d b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                long j2 = b2.linked_community_id;
                if (j2 != 0 && (arrayList2 = (ArrayList) sp6Var.f(j2)) != null) {
                    arrayList2.remove(g0cVar);
                    return;
                }
                return;
            }
            return;
        }
        bxb O0 = O0(Long.valueOf(-j));
        if (O0 != null) {
            long j3 = O0.linked_community_id;
            if (j3 != 0 && (arrayList = (ArrayList) sp6Var.f(j3)) != null) {
                arrayList.remove(g0cVar);
            }
        }
    }

    public final void w5(long j, int i, boolean z, mq2 mq2Var) {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(j);
        tLMethod.enabled = z;
        if (i > 0) {
            tLMethod.request_msg_id = i;
            tLMethod.flags |= 1;
        }
        getConnectionsManager().sendRequestTyped(tLMethod, null, new fh7(this, mq2Var, (byte) 0), 64);
    }

    public final boolean x(g0c g0cVar) {
        if (g0cVar != null) {
            if (!gj3.B(g0cVar.id)) {
                boolean x = gj3.x(g0cVar);
                long j = g0cVar.id;
                if (x) {
                    bxb O0 = O0(Long.valueOf(-j));
                    if (!qe2.X(this.currentAccount, O0)) {
                        if (O0 != null && O0.megagroup) {
                            if (O0.gigagroup && !qe2.N(O0)) {
                                return false;
                            }
                            return true;
                        } else if (!qe2.N(O0) || !qe2.w(5, O0)) {
                            return false;
                        } else {
                            return true;
                        }
                    }
                    return false;
                } else if (j > 0) {
                    if (qe2.v0(this.currentAccount, b2(Long.valueOf(j)))) {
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
        if (!R3()) {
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
        gu2 gu2Var;
        boolean p = getUserConfig().p();
        ss ssVar = this.r4;
        if (p) {
            gu2Var = ssVar.y0;
        } else {
            gu2Var = ssVar.x0;
        }
        return gu2Var.f();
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

    public final void x3(long j) {
        SharedPreferences.Editor edit = this.c4.edit();
        edit.putBoolean("dialog_bar_replied" + j, true).apply();
        nm.h3(new ki7(this, j, (byte) 8));
    }

    public final void x4(sj7 sj7Var) {
        this.L0.remove(sj7Var);
        this.O0.remove(sj7Var.a);
        Integer valueOf = Integer.valueOf(sj7Var.a);
        HashSet hashSet = this.u4;
        if (hashSet.remove(valueOf)) {
            P4();
        }
        if (hashSet.contains(0)) {
            m5(null);
        }
        getNotificationCenter().k(ex7.P2, new Object[0]);
    }

    public final void x5(long j, boolean z) {
        ?? tLMethod = new TLMethod();
        tLMethod.community = j1(j);
        tLMethod.collapsed = z;
        bxb O0 = O0(Long.valueOf(j));
        if (O0 != null) {
            O0.collapsed_in_dialogs = z;
            f4(O0, true);
            m5(null);
            getNotificationCenter().k(ex7.c6, Long.valueOf(j), Boolean.valueOf(z));
            getNotificationCenter().k(ex7.r, new Object[0]);
        }
        getConnectionsManager().sendRequestTypedAndProcessUpdates(tLMethod, new lc((byte) 0), new lr0((byte) 2));
    }

    public final void y(long j, int i, long j2) {
        sp6 sp6Var;
        sp6 sp6Var2;
        if (i >= 0) {
            sp6[] sp6VarArr = this.e0;
            if (i < sp6VarArr.length && (sp6Var = sp6VarArr[i]) != null && (sp6Var2 = (sp6) sp6Var.f(j)) != null) {
                sp6Var2.l(j2);
                if (sp6Var2.m() == 0) {
                    sp6Var.l(j);
                }
            }
        }
    }

    public final TLRPC.TL_messages_stickerSet y0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        if (R3() && tL_messages_stickerSet != null) {
            int i = 0;
            for (int i2 = 0; i2 < tL_messages_stickerSet.documents.size(); i2++) {
                try {
                    if (dc7.k4(tL_messages_stickerSet.documents.get(i2))) {
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_messages_stickerSet.getObjectSize());
                        tL_messages_stickerSet.serializeToStream(nativeByteBuffer);
                        nativeByteBuffer.position(0);
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = new TLRPC.TL_messages_stickerSet();
                        nativeByteBuffer.readInt32(true);
                        tL_messages_stickerSet2.readParams(nativeByteBuffer, true);
                        nativeByteBuffer.reuse();
                        while (i < tL_messages_stickerSet2.documents.size()) {
                            try {
                                if (dc7.k4(tL_messages_stickerSet2.documents.get(i))) {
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

    public final bxb y1(long j) {
        bxb O0;
        bxb O02;
        bxb O03 = O0(Long.valueOf(j));
        if (O03 != null && (O02 = O0(Long.valueOf(O03.linked_monoforum_id))) != null) {
            return O02;
        }
        Long l = (Long) this.f.get(Long.valueOf(j));
        if (l != null && (O0 = O0(l)) != null) {
            return O0;
        }
        return null;
    }

    public final boolean y2(sj7 sj7Var) {
        if (sj7Var != null && (sj7Var.g & 64) == 0) {
            if (this.u4.contains(Integer.valueOf(sj7Var.a))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void y3(long j, int i, long j2) {
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new ql7(messagesStorage, i, -j, j2, (byte) 0));
        if (j != 0) {
            aud audVar = new aud();
            audVar.channel = j1(j);
            audVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(audVar, new bg1((byte) 2));
            return;
        }
        f4e f4eVar = new f4e();
        f4eVar.id.add(Integer.valueOf(i));
        getConnectionsManager().sendRequest(f4eVar, new re7(this, (byte) 16));
    }

    public final void y4(int i) {
        long j = i | 2305843009213693952L;
        sp6 sp6Var = this.W;
        g0c g0cVar = (g0c) sp6Var.f(j);
        if (g0cVar == null) {
            return;
        }
        sp6Var.l(j);
        this.y.remove(g0cVar);
        m5(null);
        getNotificationCenter().k(ex7.r, new Object[0]);
        getNotificationCenter().k(ex7.f0, Integer.valueOf(i));
    }

    public final void y5(Runnable runnable, long j) {
        bxb O0;
        ?? tLMethod = new TLMethod();
        k2d k2dVar = null;
        if (j > 0) {
            k2d b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                k2dVar = b2;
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
        if (k2dVar != null) {
            tLMethod.id = q1(k2dVar);
        } else {
            tLMethod.id = o1(O0);
        }
        getNotificationCenter().k(ex7.i0, new Object[0]);
        getConnectionsManager().sendRequest(tLMethod, new yj5(runnable, (byte) 9));
    }

    public final void z(long j, f5c f5cVar, g6c g6cVar, g6c g6cVar2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, s45 s45Var) {
        f5c f5cVar2;
        TLMethod<?> tLMethod;
        if (f5cVar != null) {
            f5cVar2 = f5cVar;
        } else if (g6cVar == null && g6cVar2 == null && videoSize == null) {
            f5cVar2 = new TLObject();
        } else {
            ?? tLObject = new TLObject();
            if (g6cVar != null) {
                tLObject.file = g6cVar;
                tLObject.flags |= 1;
            }
            if (g6cVar2 != null) {
                tLObject.video = g6cVar2;
                int i = tLObject.flags;
                tLObject.video_start_ts = d;
                tLObject.flags = i | 6;
            }
            if (videoSize != null) {
                tLObject.video_emoji_markup = videoSize;
                tLObject.flags |= 8;
            }
            f5cVar2 = tLObject;
        }
        if (qe2.S(this.currentAccount, j)) {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.channel = j1(j);
            tLMethod2.photo = f5cVar2;
            tLMethod = tLMethod2;
        } else {
            ?? tLMethod3 = new TLMethod();
            tLMethod3.chat_id = j;
            tLMethod3.photo = f5cVar2;
            tLMethod = tLMethod3;
        }
        getConnectionsManager().sendRequest(tLMethod, new mf7(this, f5cVar, fileLocation, fileLocation2, str, j, s45Var), 64);
    }

    public final void z1(final long j, final long j2, final int i, final boolean z, final pv2 pv2Var) {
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
                throw new UnsupportedOperationException("Method not decompiled: defpackage.eh7.run():void");
            }
        });
    }

    public final boolean z2(long j) {
        if (j < 0) {
            bxb O0 = O0(Long.valueOf(-j));
            if (O0 != null && O0.forum) {
                return true;
            }
            return false;
        }
        return faf.w(b2(Long.valueOf(j)));
    }

    public final void z3(long j, long j2) {
        if (!gj3.B(j) && j != getUserConfig().e()) {
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ql7(messagesStorage, j2, j, 0, (byte) 1));
            ?? tLMethod = new TLMethod();
            tLMethod.peer = n1(j);
            if (j2 != 0) {
                tLMethod.top_msg_id = (int) j2;
                tLMethod.flags |= 1;
            }
            getConnectionsManager().sendRequest(tLMethod, null);
        }
    }

    public final void z4() {
        g0c g0cVar = this.v2;
        if (g0cVar == null) {
            return;
        }
        long j = g0cVar.id;
        if (j < 0) {
            bxb O0 = O0(Long.valueOf(-j));
            if (qe2.r0(O0) || O0.restricted) {
                v4(this.v2);
            }
        } else {
            v4(g0cVar);
        }
        this.v2 = null;
        m5(null);
        getNotificationCenter().k(ex7.r, new Object[0]);
    }

    public final void z5(long j, TLRPC.EmojiStatus emojiStatus, TL_stars.TL_starGiftUnique tL_starGiftUnique, oc8 oc8Var) {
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
        if ((emojiStatus instanceof TLRPC.TL_inputEmojiStatusCollectible) && nu8.B(tL_starGiftUnique)) {
            emojiStatus2 = q0(tL_starGiftUnique);
        } else {
            emojiStatus2 = emojiStatus;
        }
        if (z) {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.emoji_status = emojiStatus;
            k2d f = getUserConfig().f();
            tLMethod = tLMethod2;
            if (f != null) {
                f.emoji_status = emojiStatus2;
                getNotificationCenter().k(ex7.v5, f);
                tLMethod = tLMethod2;
            }
        } else {
            ?? tLMethod3 = new TLMethod();
            long j2 = -j;
            tLMethod3.channel = j1(j2);
            tLMethod3.emoji_status = emojiStatus;
            bxb O0 = O0(Long.valueOf(j2));
            tLMethod = tLMethod3;
            if (O0 != null) {
                O0.flags |= 512;
                O0.emoji_status = emojiStatus2;
                f4(O0, true);
                tLMethod = tLMethod3;
            }
        }
        getMessagesController().C5(j, emojiStatus2);
        getNotificationCenter().k(2, 524288);
        getConnectionsManager().sendRequest(tLMethod, new mk1(this, z, oc8Var, (byte) 9));
    }
}
