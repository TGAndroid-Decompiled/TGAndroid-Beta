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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class gg7 extends jh0 implements ss7 {
    public static final int A5 = 1050111;
    public static final int B5 = 31;
    public static volatile gg7[] C5 = new gg7[4];
    public static final Object[] D5 = new Object[4];
    public static volatile long y5;
    public static volatile long z5;
    public final bm6 A0;
    public final bm6 A1;
    public String A2;
    public Set A3;
    public final ac7 A4;
    public boolean B0;
    public final HashMap B1;
    public String B2;
    public Set B3;
    public final ic6 B4;
    public final LongSparseIntArray C0;
    public final bm6 C1;
    public boolean C2;
    public ync C3;
    public p71 C4;
    public int D0;
    public final HashMap D1;
    public int D2;
    public ArrayList D3;
    public int D4;
    public boolean E0;
    public final bm6 E1;
    public int E2;
    public HashSet E3;
    public int E4;
    public final bm6 F0;
    public final HashMap F1;
    public final uj6 F2;
    public String F3;
    public final xa7 F4;
    public final bm6 G0;
    public final bm6 G1;
    public final xa7 G2;
    public HashMap G3;
    public final xa7 G4;
    public final ArrayList H;
    public int H0;
    public final bm6 H1;
    public long H2;
    public HashMap H3;
    public final bm6 H4;
    public final ArrayList I;
    public long I0;
    public final bm6 I1;
    public int I2;
    public boolean I3;
    public final bm6 I4;
    public final ArrayList J;
    public final SparseIntArray J0;
    public final bm6 J1;
    public byte J2;
    public boolean J3;
    public long J4;
    public final ArrayList K;
    public final SparseIntArray K0;
    public final bm6 K1;
    public boolean K2;
    public a01 K3;
    public final Set K4;
    public final ArrayList L;
    public ArrayList L0;
    public final bm6 L1;
    public String L2;
    public a01 L3;
    public final boolean L4;
    public final ArrayList M;
    public ArrayList M0;
    public final bm6 M1;
    public final bm6 M2;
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
    public final bm6 O1;
    public String O2;
    public int O3;
    public ArrayList O4;
    public final ArrayList P;
    public boolean P0;
    public final ArrayList P1;
    public vue P2;
    public Set P3;
    public final LongSparseIntArray P4;
    public final mf7[] Q;
    public boolean Q0;
    public final HashMap Q1;
    public yq Q2;
    public Set Q3;
    public final LongSparseIntArray Q4;
    public int R;
    public final ArrayList R0;
    public boolean R1;
    public final df7 R2;
    public long R3;
    public final LongSparseIntArray R4;
    public boolean S;
    public final bm6 S0;
    public int S1;
    public String S2;
    public Set S3;
    public final bm6 S4;
    public final SparseArray T;
    public final LongSparseLongArray T0;
    public bm6 T1;
    public int T2;
    public long T3;
    public final HashSet T4;
    public final ConcurrentHashMap U;
    public final LongSparseIntArray U0;
    public bm6 U1;
    public final byte U2;
    public Long U3;
    public boolean U4;
    public final ConcurrentHashMap V;
    public final bm6 V0;
    public je7 V1;
    public int V2;
    public boolean V3;
    public pxb V4;
    public final bm6 W;
    public final bm6 W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public HashMap W4;
    public final bm6 X;
    public final bm6 X0;
    public final SparseIntArray X1;
    public int X2;
    public String X3;
    public HashSet X4;
    public final bm6 Y;
    public final bm6 Y0;
    public final SparseBooleanArray Y1;
    public int Y2;
    public HashSet Y3;
    public bm6 Y4;
    public final LongSparseIntArray Z;
    public final bm6 Z0;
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
    public final bm6 b5;
    public final ConcurrentHashMap c;
    public bm6 c0;
    public final ArrayList c1;
    public boolean c2;
    public final int c3;
    public final SharedPreferences c4;
    public final HashSet c5;
    public final ConcurrentHashMap d;
    public bm6 d0;
    public long d1;
    public boolean d2;
    public final int d3;
    public final SharedPreferences d4;
    public final xa7 d5;
    public final ConcurrentHashMap e;
    public final bm6[] e0;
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
    public cld f5;
    public final LongSparseIntArray g0;
    public final bm6 g1;
    public boolean g2;
    public int g3;
    public int g4;
    public final ff7 g5;
    public final HashMap h;
    public int h0;
    public final bm6 h1;
    public boolean h2;
    public int h3;
    public qu2 h4;
    public boolean h5;
    public final SparseArray i0;
    public final bm6 i1;
    public volatile long i2;
    public final int i3;
    public long i4;
    public ArrayList i5;
    public t8b j0;
    public final bm6 j1;
    public boolean j2;
    public final int j3;
    public long j4;
    public long j5;
    public px9 k0;
    public VoIPDebugToSend k1;
    public ynd k2;
    public int k3;
    public xa7 k4;
    public bed k5;
    public tff l0;
    public final bm6 l1;
    public fmd l2;
    public int l3;
    public final ConcurrentHashMap l4;
    public boolean l5;
    public boolean m0;
    public final HashSet m1;
    public final SparseIntArray m2;
    public int m3;
    public final r5f m4;
    public final HashSet m5;
    public final ArrayList n;
    public e17 n0;
    public final LongSparseLongArray n1;
    public ArrayList n2;
    public String n3;
    public final e71 n4;
    public final HashSet n5;
    public boolean o0;
    public final ConcurrentHashMap o1;
    public tcd o2;
    public int o3;
    public final ecf o4;
    public final xa7 o5;
    public final bm6 p0;
    public final int p1;
    public int p2;
    public int p3;
    public td p4;
    public final LongSparseArray p5;
    public final ArrayList q0;
    public final HashSet q1;
    public boolean q2;
    public boolean q3;
    public oc q4;
    public final HashMap q5;
    public final bm6 r;
    public final ArrayList r0;
    public final HashSet r1;
    public int r2;
    public boolean r3;
    public final us r4;
    public ag7 r5;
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
    public kmd u5;
    public final LongSparseIntArray v0;
    public final bm6 v1;
    public qub v2;
    public String v3;
    public final HashMap v4;
    public final je7 v5;
    public final SparseArray w;
    public final bm6 w0;
    public final LongSparseIntArray w1;
    public boolean w2;
    public String w3;
    public final ArrayList w4;
    public rfd w5;
    public final bm6 x;
    public final LongSparseIntArray x0;
    public final SparseIntArray x1;
    public long x2;
    public int x3;
    public mf7 x4;
    public final gf7 x5;
    public final ArrayList y;
    public final bm6 y0;
    public final bm6 y1;
    public int y2;
    public String y3;
    public final ac7 y4;
    public final bm6 z0;
    public final bm6 z1;
    public String z2;
    public String z3;
    public final ac7 z4;

    static {
        for (int i = 0; i < 4; i++) {
            D5[i] = new Object();
        }
    }

    public gg7(int i) {
        super(i);
        SharedPreferences l;
        boolean z;
        int[] a;
        this.b = new ConcurrentHashMap(100, 1.0f, 2);
        this.c = new ConcurrentHashMap(10, 1.0f, 2);
        this.d = new ConcurrentHashMap(100, 1.0f, 3);
        this.e = new ConcurrentHashMap(100, 1.0f, 2);
        this.f = new ConcurrentHashMap(3, 1.0f, 2);
        this.h = new HashMap();
        this.n = new ArrayList();
        this.r = new bm6();
        this.s = new ArrayList();
        this.w = new SparseArray();
        this.x = new bm6();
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
        this.Q = new mf7[2];
        this.R = Integer.MAX_VALUE;
        this.T = new SparseArray();
        this.U = new ConcurrentHashMap(100, 1.0f, 2);
        this.V = new ConcurrentHashMap(100, 1.0f, 2);
        this.W = new bm6();
        this.X = new bm6();
        this.Y = new bm6();
        this.Z = new LongSparseIntArray();
        this.a0 = new SparseArray();
        this.b0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.c0 = new bm6();
        this.d0 = new bm6();
        this.e0 = new bm6[12];
        this.f0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.g0 = new LongSparseIntArray();
        this.i0 = new SparseArray();
        this.p0 = new bm6();
        this.q0 = new ArrayList();
        this.r0 = new ArrayList();
        this.s0 = new ArrayList();
        this.t0 = new ArrayList();
        this.u0 = new ArrayList();
        this.v0 = new LongSparseIntArray();
        this.w0 = new bm6();
        this.x0 = new LongSparseIntArray();
        this.y0 = new bm6();
        this.z0 = new bm6();
        this.A0 = new bm6();
        this.B0 = false;
        this.C0 = new LongSparseIntArray();
        this.D0 = -1;
        this.F0 = new bm6();
        this.G0 = new bm6();
        this.J0 = new SparseIntArray();
        this.K0 = new SparseIntArray();
        this.L0 = new ArrayList();
        this.M0 = null;
        this.N0 = new ArrayList();
        this.O0 = new SparseArray();
        this.R0 = new ArrayList();
        this.S0 = new bm6();
        this.T0 = new LongSparseLongArray();
        this.U0 = new LongSparseIntArray();
        this.V0 = new bm6();
        this.W0 = new bm6();
        this.X0 = new bm6();
        this.Y0 = new bm6();
        this.Z0 = new bm6();
        this.a1 = new ArrayList();
        this.b1 = new ArrayList();
        this.c1 = new ArrayList();
        this.g1 = new bm6();
        this.h1 = new bm6();
        this.i1 = new bm6();
        this.j1 = new bm6();
        this.l1 = new bm6();
        this.m1 = new HashSet();
        this.n1 = new LongSparseLongArray();
        this.o1 = new ConcurrentHashMap();
        this.p1 = ConnectionsManager.generateClassGuid();
        this.q1 = new HashSet();
        this.r1 = new HashSet();
        this.s1 = new HashSet();
        this.t1 = new HashSet();
        this.u1 = new LongSparseLongArray();
        this.v1 = new bm6();
        this.w1 = new LongSparseIntArray();
        this.x1 = new SparseIntArray();
        this.y1 = new bm6();
        this.z1 = new bm6();
        this.A1 = new bm6();
        this.B1 = new HashMap();
        this.C1 = new bm6();
        this.D1 = new HashMap();
        this.E1 = new bm6();
        this.F1 = new HashMap();
        this.G1 = new bm6();
        this.H1 = new bm6();
        this.I1 = new bm6();
        this.J1 = new bm6();
        this.K1 = new bm6();
        this.L1 = new bm6();
        this.M1 = new bm6();
        this.N1 = new ArrayList();
        this.O1 = new bm6();
        this.P1 = new ArrayList();
        this.Q1 = new HashMap();
        this.X1 = new SparseIntArray();
        this.Y1 = new SparseBooleanArray();
        this.Z1 = new SparseBooleanArray();
        this.a2 = new SparseBooleanArray();
        this.e2 = true;
        this.m2 = new SparseIntArray();
        this.n2 = new ArrayList();
        this.F2 = new uj6((byte) 7);
        this.G2 = new xa7(this, (byte) 4);
        this.M2 = new bm6();
        this.N2 = new HashMap();
        this.R2 = new df7(this);
        this.U2 = (byte) 100;
        this.t3 = true;
        this.D3 = new ArrayList();
        this.G3 = new HashMap();
        this.H3 = new HashMap();
        this.S3 = new HashSet();
        this.l4 = new ConcurrentHashMap();
        this.r4 = new us(this.currentAccount);
        this.t4 = new SparseArray();
        HashSet hashSet = new HashSet();
        this.u4 = hashSet;
        this.v4 = new HashMap();
        this.w4 = new ArrayList();
        this.y4 = new ac7(this, (byte) 0);
        this.z4 = new ac7(this, (byte) 1);
        this.A4 = new ac7(this, (byte) 2);
        this.B4 = new ic6(this, (byte) 20);
        this.F4 = new xa7(this, (byte) 8);
        this.G4 = new xa7(this, (byte) 12);
        this.H4 = new bm6();
        this.I4 = new bm6();
        this.K4 = DesugarCollections.synchronizedSet(new HashSet());
        this.L4 = true;
        this.M4 = (byte) 2;
        this.N4 = (byte) 3;
        this.O4 = new ArrayList();
        this.P4 = new LongSparseIntArray();
        this.Q4 = new LongSparseIntArray();
        this.R4 = new LongSparseIntArray();
        this.S4 = new bm6();
        this.T4 = new HashSet();
        this.b5 = new bm6();
        this.c5 = new HashSet();
        this.d5 = new xa7(this, (byte) 14);
        this.g5 = new ff7(this);
        this.m5 = new HashSet();
        this.n5 = new HashSet();
        this.o5 = new xa7(this, (byte) 15);
        this.p5 = new LongSparseArray();
        this.q5 = new HashMap();
        this.v5 = new je7(this, (byte) 9);
        this.x5 = new gf7(this);
        sq5.z();
        getMessagesStorage();
        getLocationController();
        pm.h3(new je7(this, (byte) 14));
        h();
        if (this.currentAccount == 0) {
            this.c4 = a.b.getSharedPreferences("Notifications", 0);
            l = a.b.getSharedPreferences("mainconfig", 0);
            this.d4 = l;
            this.e4 = a.b.getSharedPreferences("emoji", 0);
        } else {
            this.c4 = vp1.l(new StringBuilder("Notifications"), this.currentAccount, a.b, 0);
            l = vp1.l(new StringBuilder("mainconfig"), this.currentAccount, a.b, 0);
            this.d4 = l;
            this.e4 = vp1.l(new StringBuilder("emoji"), this.currentAccount, a.b, 0);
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
        this.Y3 = (HashSet) Collection.EL.stream(this.d4.getStringSet("whitelistedBots", new HashSet())).map(new q10((byte) 14)).collect(Collectors.toCollection(new sm1((byte) 1)));
        String string2 = this.d4.getString("starsGroupcallMessageLimits", null);
        if (string2 != null && string2.length() != 0) {
            try {
                a = DesugarArrays.stream(string2.split(",")).mapToInt(new vn((byte) 8)).toArray();
            } catch (Exception e) {
                qe4.g(e, true);
                a = pj5.a();
            }
        } else {
            a = pj5.a();
        }
        this.Z3 = a;
        this.X3 = this.d4.getString("storiesPosting", "enabled");
        this.K3 = a01.e(0, this.d4.getString("peerColors", ""));
        this.L3 = a01.e(1, this.d4.getString("profilePeerColors", ""));
        SharedPreferences sharedPreferences = this.d4;
        boolean z2 = n21.a;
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
        this.a4 = DesugarArrays.stream(this.d4.getString("tonStakediceStakeSuggestedAmounts", "100000000,1000000000,2000000000,5000000000,10000000000,20000000000").split(",")).mapToLong(new sf((byte) 1)).toArray();
        this.b4 = (int[][]) DesugarArrays.stream(this.d4.getString("stargiftsCraftAttributesPermilles", "90,,80,200,,70,190,460,,60,180,450,1000").split(",,")).map(new q10((byte) 11)).toArray(new ra7((byte) 0));
        us usVar = this.r4;
        SharedPreferences sharedPreferences2 = this.d4;
        usVar.getClass();
        String[] strArr = us.Y3;
        SharedPreferences.Editor editor = null;
        for (int i3 = 0; i3 < 5; i3++) {
            String str2 = strArr[i3];
            if (sharedPreferences2.contains(str2)) {
                editor = editor == null ? sharedPreferences2.edit() : editor;
                editor.remove(str2);
            }
        }
        if (editor != null) {
            editor.apply();
        }
        for (ls2 ls2Var : ((HashMap) usVar.a.b).values()) {
            ls2Var.d(sharedPreferences2);
        }
        this.r4.T0.a(new xa7(this, (byte) 0));
        this.r4.L1.a(new xa7(this, (byte) 1));
        xa7 xa7Var = new xa7(this, (byte) 3);
        this.r4.Q3.a(xa7Var);
        this.r4.R3.a(xa7Var);
        this.r4.S3.a(new uj6((byte) 6));
        this.r4.J0.a(new xa7(this, (byte) 7));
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
        pm.h3(new xa7(this, (byte) 2));
        n21.h = this.d4.getString("googleAuthClientId", n21.h);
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
            for (int i4 = 0; i4 < split.length; i4++) {
                sparseIntArray.put(Integer.parseInt(split[i4]), i4);
            }
        }
        SparseIntArray sparseIntArray2 = this.K0;
        String string4 = this.d4.getString("businessFeaturesTypesToPosition", null);
        sparseIntArray2.clear();
        if (string4 != null) {
            String[] split2 = string4.split("_");
            for (int i5 = 0; i5 < split2.length; i5++) {
                sparseIntArray2.put(Integer.parseInt(split2[i5]), i5);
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
            this.G3.put("🎯", new qf7(62, 6));
        } else {
            try {
                byte[] decode = Base64.decode(string5, 0);
                if (decode != null) {
                    SerializedData serializedData = new SerializedData(decode);
                    int readInt32 = serializedData.readInt32(true);
                    for (int i6 = 0; i6 < readInt32; i6++) {
                        this.G3.put(serializedData.readString(true), new qf7(serializedData.readInt32(true), serializedData.readInt32(true)));
                    }
                    serializedData.cleanup();
                }
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
        }
        String string6 = this.d4.getString("emojiSounds", null);
        if (string6 != null) {
            try {
                byte[] decode2 = Base64.decode(string6, 0);
                if (decode2 != null) {
                    SerializedData serializedData2 = new SerializedData(decode2);
                    int readInt322 = serializedData2.readInt32(true);
                    for (int i7 = 0; i7 < readInt322; i7++) {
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
                qe4.g(e3, true);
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
                    for (int i8 = 0; i8 < readInt323; i8++) {
                        this.D3.add(serializedData3.readString(true));
                    }
                    serializedData3.cleanup();
                }
            } catch (Exception e4) {
                qe4.g(e4, true);
            }
        }
        pm.i3(new xa7(this, (byte) 8), 2000L);
        pm.i3(new je7(this, (byte) 9), 2000L);
        pm.i3(new xa7(this, (byte) 9), 400L);
        ?? jh0Var = new jh0(i);
        jh0Var.a = new bm6();
        jh0Var.b = new bm6();
        jh0Var.c = new LongSparseIntArray();
        jh0Var.d = new LongSparseIntArray();
        jh0Var.e = new bm6();
        jh0Var.f = new bm6();
        jh0Var.h = new LongSparseLongArray();
        jh0Var.n = new LongSparseIntArray();
        new LongSparseIntArray();
        jh0Var.r = new LongSparseIntArray();
        jh0Var.s = new bm6();
        this.m4 = jh0Var;
        this.n4 = new e71(i);
        this.o4 = new ecf(this);
        Utilities.e.b(new xa7(this, (byte) 10));
    }

    public static ArrayList A0(g8d g8dVar, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (g8dVar != null) {
            if (cls.isInstance(g8dVar.update)) {
                a2d a2dVar = g8dVar.update;
                g8dVar.update = null;
                arrayList.add((a2d) cls.cast(a2dVar));
            }
            if (g8dVar.updates != null) {
                int i = 0;
                while (i < g8dVar.updates.size()) {
                    if (cls.isInstance(g8dVar.updates.get(i))) {
                        arrayList.add((a2d) cls.cast(g8dVar.updates.remove(i)));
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
        fac facVar;
        int i;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; arrayList != null && i3 < arrayList.size(); i3++) {
            z77 z77Var = (z77) arrayList.get(i3);
            if (z77Var != null && (facVar = z77Var.k) != null && (i = facVar.date) > i2) {
                i2 = i;
            }
        }
        return i2;
    }

    public static boolean J2(s8d s8dVar) {
        if (s8dVar != null && s8dVar.premium && !O2(s8dVar)) {
            return true;
        }
        return false;
    }

    public static boolean O2(s8d s8dVar) {
        if (s8dVar != null) {
            if (!s8dVar.support) {
                long j = s8dVar.id;
                if (j == 777000 || j == 333000 || j == 4240000 || j == 4244000 || j == 4245000 || j == 4246000 || j == 410000 || j == 420000 || j == 431000 || j == 431415000 || j == 434000 || j == 4243000 || j == 439000 || j == 449000 || j == 450000 || j == 452000 || j == 454000 || j == 4254000 || j == 455000 || j == 460000 || j == 470000 || j == 479000 || j == 796000 || j == 482000 || j == 490000 || j == 496000 || j == 497000 || j == 498000 || j == 4298000) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static boolean S2(t8d t8dVar) {
        if (t8dVar != null) {
            if (!t8dVar.noforwards_peer_enabled && !t8dVar.noforwards_my_enabled) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static long T1(qqc qqcVar) {
        int i;
        if (qqcVar == null) {
            return 0L;
        }
        long j = qqcVar.tag_long_id;
        if (j != 0) {
            return j;
        }
        if (qqcVar instanceof vqc) {
            int i2 = 0;
            String substring = Utilities.a(((vqc) qqcVar).emoticon).substring(0, 16);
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
                qqcVar.tag_long_id = j2;
                return j2;
            }
            throw new NumberFormatException("empty string");
        } else if (!(qqcVar instanceof uqc)) {
            return 0L;
        } else {
            long j3 = ((uqc) qqcVar).document_id;
            qqcVar.tag_long_id = j3;
            return j3;
        }
    }

    public static long W1(a2d a2dVar) {
        if (a2dVar instanceof e5d) {
            return ((e5d) a2dVar).message.peer_id.channel_id;
        }
        if (a2dVar instanceof v3d) {
            return ((v3d) a2dVar).message.peer_id.channel_id;
        }
        if (a2dVar instanceof i6d) {
            return ((i6d) a2dVar).channel_id;
        }
        if (a2dVar instanceof p2d) {
            return ((p2d) a2dVar).channel_id;
        }
        if (a2dVar instanceof o2d) {
            return ((o2d) a2dVar).channel_id;
        }
        if (a2dVar instanceof s2d) {
            return ((s2d) a2dVar).channel_id;
        }
        if (a2dVar instanceof r2d) {
            return ((r2d) a2dVar).channel_id;
        }
        if (a2dVar instanceof n2d) {
            return ((n2d) a2dVar).channel_id;
        }
        if (a2dVar instanceof m2d) {
            return ((m2d) a2dVar).channel_id;
        }
        if (a2dVar instanceof v2d) {
            return ((v2d) a2dVar).channel_id;
        }
        if (a2dVar instanceof h3d) {
            return ((h3d) a2dVar).channel_id;
        }
        if (a2dVar instanceof l3d) {
            return ((l3d) a2dVar).peer.channel_id;
        }
        if (a2dVar instanceof h6d) {
            return ((h6d) a2dVar).channel_id;
        }
        if (a2dVar instanceof y5d) {
            return ((y5d) a2dVar).peer.channel_id;
        }
        if (a2dVar instanceof z5d) {
            return ((z5d) a2dVar).peer.channel_id;
        }
        if (a2dVar instanceof f6d) {
            return ((f6d) a2dVar).channel_id;
        }
        if (a2dVar instanceof g6d) {
            return ((g6d) a2dVar).channel_id;
        }
        if (a2dVar instanceof t2d) {
            return ((t2d) a2dVar).channel_id;
        }
        if (a2dVar instanceof w5d) {
            return ((w5d) a2dVar).channel_id;
        }
        if (a2dVar instanceof u2d) {
            return ((u2d) a2dVar).channel_id;
        }
        if (n21.a) {
            qe4.d("trying to get unknown update channel_id for " + a2dVar);
            return 0L;
        }
        return 0L;
    }

    public static int X1(a2d a2dVar) {
        if (a2dVar instanceof k3d) {
            return ((k3d) a2dVar).pts;
        }
        if (a2dVar instanceof l3d) {
            return ((l3d) a2dVar).pts;
        }
        if (a2dVar instanceof e5d) {
            return ((e5d) a2dVar).pts;
        }
        if (a2dVar instanceof n6d) {
            return ((n6d) a2dVar).pts;
        }
        if (a2dVar instanceof h5d) {
            return ((h5d) a2dVar).pts;
        }
        if (a2dVar instanceof y3d) {
            return ((y3d) a2dVar).pts;
        }
        if (a2dVar instanceof e8d) {
            return ((e8d) a2dVar).pts;
        }
        if (a2dVar instanceof m6d) {
            return ((m6d) a2dVar).pts;
        }
        if (a2dVar instanceof v2d) {
            return ((v2d) a2dVar).pts;
        }
        if (a2dVar instanceof h3d) {
            return ((h3d) a2dVar).pts;
        }
        if (a2dVar instanceof v3d) {
            return ((v3d) a2dVar).pts;
        }
        if (a2dVar instanceof o6d) {
            return ((o6d) a2dVar).pts;
        }
        if (a2dVar instanceof s2d) {
            return ((s2d) a2dVar).pts;
        }
        if (a2dVar instanceof f4d) {
            return ((f4d) a2dVar).pts;
        }
        if (a2dVar instanceof w5d) {
            return ((w5d) a2dVar).pts;
        }
        if (a2dVar instanceof a6d) {
            return ((a6d) a2dVar).pts;
        }
        if (a2dVar instanceof z4d) {
            return ((z4d) a2dVar).pts;
        }
        return 0;
    }

    public static String X2(int[] iArr) {
        return (String) DesugarArrays.stream(iArr).mapToObj(new ra7((byte) 1)).collect(Collectors.joining(","));
    }

    public static int Y1(a2d a2dVar) {
        if (a2dVar instanceof k3d) {
            return ((k3d) a2dVar).pts_count;
        }
        if (a2dVar instanceof l3d) {
            return ((l3d) a2dVar).pts_count;
        }
        if (a2dVar instanceof e5d) {
            return ((e5d) a2dVar).pts_count;
        }
        if (a2dVar instanceof n6d) {
            return ((n6d) a2dVar).pts_count;
        }
        if (a2dVar instanceof h5d) {
            return ((h5d) a2dVar).pts_count;
        }
        if (a2dVar instanceof y3d) {
            return ((y3d) a2dVar).pts_count;
        }
        if (a2dVar instanceof e8d) {
            return ((e8d) a2dVar).pts_count;
        }
        if (a2dVar instanceof m6d) {
            return ((m6d) a2dVar).pts_count;
        }
        if (a2dVar instanceof v2d) {
            return ((v2d) a2dVar).pts_count;
        }
        if (a2dVar instanceof h3d) {
            return ((h3d) a2dVar).pts_count;
        }
        if (a2dVar instanceof v3d) {
            return ((v3d) a2dVar).pts_count;
        }
        if (a2dVar instanceof o6d) {
            return ((o6d) a2dVar).pts_count;
        }
        if (a2dVar instanceof f4d) {
            return ((f4d) a2dVar).pts_count;
        }
        if (a2dVar instanceof w5d) {
            return ((w5d) a2dVar).pts_count;
        }
        if (a2dVar instanceof a6d) {
            return ((a6d) a2dVar).pts_count;
        }
        if (a2dVar instanceof z4d) {
            return ((z4d) a2dVar).pts_count;
        }
        return 0;
    }

    public static int Z1(a2d a2dVar) {
        if ((a2dVar instanceof h5d) || (a2dVar instanceof o6d) || (a2dVar instanceof m6d) || (a2dVar instanceof n6d) || (a2dVar instanceof k3d) || (a2dVar instanceof e8d) || (a2dVar instanceof y3d) || (a2dVar instanceof f4d) || (a2dVar instanceof a6d) || (a2dVar instanceof z4d)) {
            return 0;
        }
        if (a2dVar instanceof f5d) {
            return 1;
        }
        if ((a2dVar instanceof e5d) || (a2dVar instanceof h3d) || (a2dVar instanceof v3d) || (a2dVar instanceof v2d) || (a2dVar instanceof w5d)) {
            return 2;
        }
        if (a2dVar instanceof l3d) {
            if (!(((l3d) a2dVar).peer instanceof snc)) {
                return 0;
            }
            return 2;
        }
        return 3;
    }

    public static String d2(s8d s8dVar) {
        String str = s8dVar.first_name;
        if (str != null && str.length() > 0) {
            return pm.E2(s8dVar.first_name);
        }
        String str2 = s8dVar.last_name;
        if (str2 != null && str2.length() > 0) {
            return pm.E2(s8dVar.last_name);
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

    public static kbd h2(vue vueVar) {
        ?? tLObject = new TLObject();
        tLObject.blur = vueVar.i;
        tLObject.motion = vueVar.j;
        int i = vueVar.d;
        if (i != 0) {
            tLObject.background_color = i & 16777215;
            int i2 = tLObject.flags;
            tLObject.intensity = (int) (vueVar.k * 100.0f);
            tLObject.flags = i2 | 9;
        } else {
            float f = vueVar.k;
            if (f > 0.0f) {
                tLObject.intensity = (int) (f * 100.0f);
                tLObject.flags |= 8;
            }
        }
        int i3 = vueVar.e;
        if (i3 != 0) {
            tLObject.second_background_color = i3 & 16777215;
            tLObject.rotation = pm.u1(vueVar.h, true);
            tLObject.flags |= 16;
        }
        int i4 = vueVar.f;
        if (i4 != 0) {
            tLObject.third_background_color = i4 & 16777215;
            tLObject.flags |= 32;
        }
        int i5 = vueVar.g;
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
            String lowerCase2 = ((scd) arrayList.get(i)).domain.toLowerCase();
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

    public static c0c k1(iqb iqbVar) {
        if (gd2.T(iqbVar)) {
            if (iqbVar.access_hash == 0 && iqbVar.fromMessageDialogId != 0 && iqbVar.fromMessageId != 0) {
                ?? tLObject = new TLObject();
                tLObject.channel_id = iqbVar.id;
                tLObject.peer = w1(zhf.w0).n1(iqbVar.fromMessageDialogId);
                tLObject.msg_id = iqbVar.fromMessageId;
                return tLObject;
            }
            ?? tLObject2 = new TLObject();
            tLObject2.channel_id = iqbVar.id;
            tLObject2.access_hash = iqbVar.access_hash;
            return tLObject2;
        }
        return new TLObject();
    }

    public static void k5(String str, e eVar) {
        if (eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getParentActivity());
            String M0 = rf6.M0(2131751377, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            HashMap hashMap = new HashMap();
            int i = ave.F5;
            hashMap.put("info1", Integer.valueOf(eVar.getThemedColor(i)));
            hashMap.put("info2", Integer.valueOf(eVar.getThemedColor(i)));
            alertDialog$Builder.l(2131624128, 52, eVar.getThemedColor(i), hashMap);
            bfVar.a0 = true;
            alertDialog$Builder.j(rf6.M0(2131751964, null), null);
            bfVar.X = str;
            eVar.showDialog(bfVar);
        }
    }

    public static void l0(ArrayList arrayList, scd scdVar) {
        boolean z;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            scd scdVar2 = (scd) arrayList.get(i);
            if (scdVar2 == scdVar) {
                z = true;
            } else if (scdVar2 != null && scdVar != null) {
                z = TextUtils.equals(scdVar2.domain.toLowerCase(), scdVar.domain.toLowerCase());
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

    public static t3c l1(int i) {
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

    public static h4c o1(iqb iqbVar) {
        if (gd2.T(iqbVar)) {
            if (iqbVar != null && iqbVar.access_hash == 0 && iqbVar.fromMessageDialogId != 0 && iqbVar.fromMessageId != 0) {
                ?? tLObject = new TLObject();
                tLObject.channel_id = iqbVar.id;
                tLObject.peer = w1(zhf.w0).n1(iqbVar.fromMessageDialogId);
                tLObject.msg_id = iqbVar.fromMessageId;
                return tLObject;
            }
            ?? tLObject2 = new TLObject();
            tLObject2.channel_id = iqbVar.id;
            tLObject2.access_hash = iqbVar.access_hash;
            return tLObject2;
        }
        ?? tLObject3 = new TLObject();
        tLObject3.chat_id = iqbVar.id;
        return tLObject3;
    }

    public static twb q0(nxc nxcVar) {
        ?? tLObject = new TLObject();
        tLObject.collectible_id = nxcVar.id;
        vwc vwcVar = (vwc) l0b.i(nxcVar.attributes, vwc.class);
        twc twcVar = (twc) l0b.i(nxcVar.attributes, twc.class);
        zwc zwcVar = (zwc) l0b.i(nxcVar.attributes, zwc.class);
        tLObject.title = nxcVar.title + " #" + nxcVar.num;
        if (vwcVar != null) {
            tLObject.document_id = vwcVar.document.id;
        }
        if (zwcVar != null) {
            tLObject.pattern_document_id = zwcVar.document.id;
        }
        if (twcVar != null) {
            tLObject.center_color = twcVar.center_color;
            tLObject.edge_color = twcVar.edge_color;
            tLObject.text_color = twcVar.text_color;
            tLObject.pattern_color = twcVar.pattern_color;
        }
        return tLObject;
    }

    public static h4c q1(s8d s8dVar) {
        if (s8dVar != null && s8dVar.access_hash == 0 && s8dVar.fromMessageDialogId != 0 && s8dVar.fromMessageId != 0) {
            ?? tLObject = new TLObject();
            tLObject.user_id = s8dVar.id;
            tLObject.peer = w1(zhf.w0).n1(s8dVar.fromMessageDialogId);
            tLObject.msg_id = s8dVar.fromMessageId;
            return tLObject;
        }
        ?? tLObject2 = new TLObject();
        tLObject2.user_id = s8dVar.id;
        tLObject2.access_hash = s8dVar.access_hash;
        return tLObject2;
    }

    public static h4c r1(TLObject tLObject) {
        if (tLObject instanceof s8d) {
            return q1((s8d) tLObject);
        }
        if (tLObject instanceof iqb) {
            return o1((iqb) tLObject);
        }
        return null;
    }

    public static v2c s5(mfc mfcVar) {
        if (mfcVar instanceof rfc) {
            ?? v2cVar = new v2c();
            d1c d1cVar = new d1c((byte) 0);
            v2cVar.id = d1cVar;
            TLRPC.Document document = mfcVar.document;
            d1cVar.id = document.id;
            d1cVar.access_hash = document.access_hash;
            d1cVar.file_reference = document.file_reference;
            return v2cVar;
        } else if (mfcVar instanceof fgc) {
            ?? v2cVar2 = new v2c();
            x4c x4cVar = new x4c((byte) 0);
            v2cVar2.id = x4cVar;
            TLRPC.Photo photo = mfcVar.photo;
            x4cVar.id = photo.id;
            x4cVar.access_hash = photo.access_hash;
            x4cVar.file_reference = photo.file_reference;
            return v2cVar2;
        } else {
            return null;
        }
    }

    public static boolean t0(mfc mfcVar, mfc mfcVar2) {
        if (mfcVar instanceof rfc) {
            if ((mfcVar2 instanceof rfc) && mfcVar.document.id == mfcVar2.document.id) {
                return true;
            }
            return false;
        } else if ((mfcVar2 instanceof fgc) && mfcVar.photo.id == mfcVar2.photo.id) {
            return true;
        } else {
            return false;
        }
    }

    public static void u0(long j, TLObject tLObject, ArrayList arrayList) {
        int i = 0;
        if (tLObject instanceof s8d) {
            s8d s8dVar = (s8d) tLObject;
            if (s8dVar.access_hash == 0 && s8dVar.fromMessageDialogId == 0 && arrayList != null) {
                while (i < arrayList.size()) {
                    fac facVar = (fac) arrayList.get(i);
                    if (nth.n(facVar.from_id) == s8dVar.id) {
                        s8dVar.fromMessageDialogId = j;
                        s8dVar.fromMessageId = facVar.id;
                        return;
                    }
                    i++;
                }
            }
        } else if (tLObject instanceof iqb) {
            iqb iqbVar = (iqb) tLObject;
            if (iqbVar.access_hash == 0 && iqbVar.fromMessageDialogId == 0 && arrayList != null) {
                while (i < arrayList.size()) {
                    fac facVar2 = (fac) arrayList.get(i);
                    if (nth.n(facVar2.from_id) == (-iqbVar.id)) {
                        iqbVar.fromMessageDialogId = j;
                        iqbVar.fromMessageId = facVar2.id;
                        return;
                    }
                    i++;
                }
            }
        }
    }

    public static d8c v1(vue vueVar) {
        if (vueVar.l > 0) {
            ?? tLObject = new TLObject();
            tLObject.id = vueVar.l;
            tLObject.access_hash = vueVar.m;
            return tLObject;
        }
        ?? tLObject2 = new TLObject();
        tLObject2.slug = vueVar.c;
        return tLObject2;
    }

    public static gg7 w1(int i) {
        gg7 gg7Var;
        gg7 gg7Var2 = C5[i];
        if (gg7Var2 == null) {
            synchronized (D5[i]) {
                gg7Var = C5[i];
                if (gg7Var == null) {
                    gg7[] gg7VarArr = C5;
                    gg7 gg7Var3 = new gg7(i);
                    gg7VarArr[i] = gg7Var3;
                    gg7Var = gg7Var3;
                }
            }
            return gg7Var;
        }
        return gg7Var2;
    }

    public static ArrayList z0(g8d g8dVar, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (g8dVar != null) {
            if (cls.isInstance(g8dVar.update)) {
                arrayList.add((a2d) cls.cast(g8dVar.update));
            }
            if (g8dVar.updates != null) {
                for (int i = 0; i < g8dVar.updates.size(); i++) {
                    a2d a2dVar = g8dVar.updates.get(i);
                    if (cls.isInstance(a2dVar)) {
                        arrayList.add((a2d) cls.cast(a2dVar));
                    }
                }
            }
        }
        return arrayList;
    }

    public final void A(long j, String str, bo2 bo2Var) {
        TLMethod<?> tLMethod;
        if (gd2.S(this.currentAccount, j)) {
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
        getConnectionsManager().sendRequest(tLMethod, new pa7(this, bo2Var, (byte) 1), 64);
    }

    public final boolean A2(z77 z77Var) {
        if (z77Var != null && z2(z77.E0(z77Var.k))) {
            return true;
        }
        return false;
    }

    public final void A3(long j, int i, long j2) {
        TLRPC.EncryptedChat c1;
        if (j2 != 0 && j != 0) {
            if ((i > 0 || i == Integer.MIN_VALUE) && nth.B(j) && (c1 = c1(Integer.valueOf((int) (j & 4294967295L)))) != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(j2));
                getSecretChatHelper().u(c1, arrayList, null);
                if (i > 0) {
                    int currentTime = getConnectionsManager().getCurrentTime();
                    wi7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new tg7(messagesStorage, c1.id, arrayList, 0, currentTime, currentTime));
                }
            }
        }
    }

    public final void A4(long j, String str) {
        if (!TextUtils.isEmpty(str)) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i == 0) {
                ync yncVar = this.C3;
                int i2 = ws7.u1;
                if (yncVar != null && TextUtils.equals(str, yncVar.suggestion)) {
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
            getConnectionsManager().sendRequest(tLMethod, new mf1((byte) 2));
        }
    }

    public final void A5(rwb rwbVar, nxc nxcVar) {
        z5(0L, rwbVar, nxcVar, null);
    }

    public final void B() {
        if (!this.m0 && S1().h.isEmpty()) {
            y4(1);
        } else {
            boolean[] zArr = {false};
            r0(1, zArr);
            if (zArr[0]) {
                m5(null);
                getNotificationCenter().k(ws7.r, new Object[0]);
            }
        }
        getNotificationCenter().k(2, 0);
    }

    public final void B0() {
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.K();
        int i = messagesStorage.w;
        wi7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.K();
        int i2 = messagesStorage2.r;
        wi7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.K();
        int i3 = messagesStorage3.n;
        wi7 messagesStorage4 = getMessagesStorage();
        messagesStorage4.K();
        F4(true, i, i2, i3, messagesStorage4.s);
        vu7 notificationsController = getNotificationsController();
        notificationsController.getClass();
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        vu7.o0.b(new ju7(notificationsController, (byte) 7));
    }

    public final Long B1() {
        if (this.U3 == null && !this.l5) {
            this.l5 = true;
            getConnectionsManager().sendRequest(new e9e((byte) 4), null);
        }
        return this.U3;
    }

    public final boolean B2() {
        us usVar = this.r4;
        if (usVar.p3.f() != 0 && usVar.q3.f() != 0) {
            return true;
        }
        return false;
    }

    public final void B3(long r13, int r15, defpackage.c0c r16, int r17, long r18, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg7.B3(long, int, c0c, int, long, boolean):void");
    }

    public final void B4(p99 p99Var, String str) {
        int i;
        p99 p99Var2;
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
        bm6 bm6Var = this.Y4;
        if (bm6Var != null) {
            long j3 = 0;
            sod sodVar = (sod) bm6Var.f(0L);
            if (sodVar == null) {
                bm6 bm6Var2 = this.Y4;
                sod sodVar2 = new sod();
                bm6Var2.k(0L, sodVar2);
                sodVar = sodVar2;
            }
            int i7 = 0;
            int i8 = 0;
            while (true) {
                i = 1;
                if (i8 < sodVar.tags.size()) {
                    dtc dtcVar = sodVar.tags.get(i8);
                    p99Var2 = p99Var;
                    if (p99Var2.f(dtcVar.reaction)) {
                        boolean isEmpty = TextUtils.isEmpty(str);
                        String str3 = dtcVar.title;
                        if (isEmpty) {
                            if (str3 != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            dtcVar.flags &= -2;
                            dtcVar.title = null;
                        } else {
                            z = !TextUtils.equals(str3, str);
                            dtcVar.flags |= 1;
                            dtcVar.title = str;
                        }
                        z2 = true;
                    } else {
                        i8++;
                    }
                } else {
                    p99Var2 = p99Var;
                    z = false;
                    z2 = false;
                    break;
                }
            }
            if (!z2) {
                ?? tLObject = new TLObject();
                tLObject.reaction = p99Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    tLObject.title = str;
                }
                tLObject.count = 1;
                sodVar.tags.add(tLObject);
                z = true;
            }
            if (z) {
                ?? tLMethod = new TLMethod();
                tLMethod.reaction = p99Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    tLMethod.title = str;
                }
                getConnectionsManager().sendRequest(tLMethod, null);
                Collections.sort(sodVar.tags, new ic6(this, (byte) 24));
                long j4 = 0;
                int i9 = 0;
                while (i9 < sodVar.tags.size()) {
                    dtc dtcVar2 = sodVar.tags.get(i9);
                    if (dtcVar2.count <= 0) {
                        j = j3;
                    } else {
                        qqc qqcVar = dtcVar2.reaction;
                        int i10 = -1;
                        j = j3;
                        int i11 = 16;
                        if (qqcVar instanceof vqc) {
                            String substring = Utilities.a(((vqc) qqcVar).emoticon).substring(i7, 16);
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
                                j2 = cw6.s(j5, j6);
                            } else {
                                throw new NumberFormatException("empty string");
                            }
                        } else {
                            long j7 = j4;
                            i2 = i;
                            if (qqcVar instanceof uqc) {
                                j2 = cw6.s(j7, ((uqc) qqcVar).document_id);
                            } else {
                                j2 = j7;
                            }
                        }
                        if ((dtcVar2.flags & i2) != 0 && (str2 = dtcVar2.title) != null) {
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
                                j2 = cw6.s(j2, j8);
                            } else {
                                throw new NumberFormatException("empty string");
                            }
                        }
                        j4 = cw6.s(j2, dtcVar2.count);
                    }
                    i9++;
                    j3 = j;
                    i7 = 0;
                    i = 1;
                }
                sodVar.hash = j4;
                M4(j3, sodVar);
                getNotificationCenter().k(ws7.n3, Long.valueOf(j3));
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
                pm.r(this.k4);
                this.j4 = j;
                this.i4 = longValue2;
                xa7 xa7Var = new xa7(this, (byte) 5);
                this.k4 = xa7Var;
                pm.i3(xa7Var, longValue2 * 1000);
                return;
            }
            return;
        }
        xa7 xa7Var2 = this.k4;
        if (xa7Var2 != null) {
            this.j4 = -1L;
            this.i4 = -1L;
            pm.r(xa7Var2);
        }
    }

    public final boolean C(Bundle bundle, e eVar, z77 z77Var, uq1 uq1Var) {
        s8d s8dVar;
        iqb iqbVar;
        String I1;
        zae zaeVar;
        if (eVar != null) {
            long j = bundle.getLong("user_id", 0L);
            long j2 = bundle.getLong("chat_id", 0L);
            int i = bundle.getInt("message_id", 0);
            bf bfVar = null;
            if (j != 0) {
                s8dVar = b2(Long.valueOf(j));
                iqbVar = null;
            } else if (j2 != 0) {
                iqbVar = O0(Long.valueOf(j2));
                s8dVar = null;
            } else {
                s8dVar = null;
                iqbVar = null;
            }
            if (s8dVar != null || iqbVar != null) {
                if (iqbVar != null) {
                    I1 = I1(iqbVar.restriction_reason);
                } else {
                    I1 = I1(s8dVar.restriction_reason);
                }
                if (I1 != null) {
                    k5(I1, eVar);
                    return false;
                } else if (i != 0 && z77Var != null && iqbVar != null && iqbVar.access_hash == 0) {
                    long E0 = z77.E0(z77Var.k);
                    if (!nth.B(E0)) {
                        if (uq1Var != null) {
                            uq1Var.d();
                        } else {
                            bfVar = new bf(3, null, eVar.getParentActivity());
                        }
                        int i2 = (E0 > 0L ? 1 : (E0 == 0L ? 0 : -1));
                        if (i2 < 0) {
                            iqbVar = O0(Long.valueOf(-E0));
                        }
                        if (i2 <= 0 && gd2.T(iqbVar)) {
                            iqb O0 = O0(Long.valueOf(-E0));
                            u2e u2eVar = new u2e();
                            u2eVar.channel = k1(O0);
                            u2eVar.id.add(l1(z77Var.j1()));
                            zaeVar = u2eVar;
                        } else {
                            zae zaeVar2 = new zae();
                            zaeVar2.id.add(l1(z77Var.j1()));
                            zaeVar = zaeVar2;
                        }
                        int sendRequest = getConnectionsManager().sendRequest(zaeVar, new zo0(this, (Object) bfVar, (Object) uq1Var, (Object) eVar, (Object) bundle, (byte) 10));
                        if (bfVar != null) {
                            bfVar.setOnCancelListener(new xg(this, sendRequest, eVar, (byte) 2));
                            eVar.setVisibleDialog(bfVar);
                            bfVar.show();
                            return false;
                        }
                        uq1Var.b = new t85(this, sendRequest, eVar, (byte) 14);
                        uq1Var.d();
                        return false;
                    }
                    return true;
                } else if (i != 0 && z77Var != null && uq1Var != null) {
                    uq1Var.d();
                    uq1Var.b = s0(-j2, i, new c27(uq1Var, eVar, bundle, false, (byte) 4));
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
        iqb O0 = O0(Long.valueOf(j));
        if (O0 != null && gd2.S(this.currentAccount, j)) {
            if ((!gd2.r0(O0) || z) && !O0.creator && !gd2.p0(O0)) {
                fac facVar = new fac();
                facVar.flags = 256;
                int i = getUserConfig().i();
                facVar.id = i;
                facVar.local_id = i;
                if ((O0 instanceof gtb) && !z) {
                    facVar.date = O0.date;
                } else {
                    facVar.date = getConnectionsManager().getCurrentTime();
                }
                ?? tLObject = new TLObject();
                facVar.from_id = tLObject;
                tLObject.user_id = getUserConfig().e();
                ?? tLObject2 = new TLObject();
                facVar.peer_id = tLObject2;
                tLObject2.channel_id = j;
                facVar.dialog_id = -j;
                facVar.post = true;
                gac gacVar = new gac();
                facVar.action = gacVar;
                gacVar.users.add(Long.valueOf(getUserConfig().e()));
                getUserConfig().u(false);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(facVar);
                arrayList.add(new z77(this.currentAccount, facVar, true, false));
                getMessagesStorage().p1(arrayList2, true, true, false, 0, false, 0, 0L);
                pm.h3(new za7(this, j, arrayList, (byte) 4));
            }
        }
    }

    public final bnc C1(long j) {
        if (j < 0) {
            long j2 = -j;
            if (gd2.T(O0(Long.valueOf(j2)))) {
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

    public final void C3(z77 z77Var) {
        if (z77Var.r1) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (z77Var.k.mentioned) {
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new mh7(messagesStorage, z77Var.j1(), -z77Var.k.peer_id.channel_id, z77.E0(z77Var.k), (byte) 0));
        }
        arrayList.add(Integer.valueOf(z77Var.j1()));
        long E0 = z77.E0(z77Var.k);
        getMessagesStorage().X0(0, 0, E0, arrayList);
        getNotificationCenter().k(ws7.E0, Long.valueOf(E0), arrayList);
        int j1 = z77Var.j1();
        fac facVar = z77Var.k;
        if (j1 < 0) {
            A3(z77.E0(facVar), Integer.MIN_VALUE, z77Var.k.random_id);
        } else if (facVar.peer_id.channel_id != 0) {
            c3e c3eVar = new c3e();
            c3eVar.channel = j1(z77Var.k.peer_id.channel_id);
            c3eVar.id.add(Integer.valueOf(z77Var.j1()));
            getConnectionsManager().sendRequest(c3eVar, new mf1((byte) 2));
        } else {
            gde gdeVar = new gde();
            gdeVar.id.add(Integer.valueOf(z77Var.j1()));
            getConnectionsManager().sendRequest(gdeVar, new ja7(this, (byte) 3));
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
                qub qubVar = (qub) Y0.get(i3);
                if (!(qubVar instanceof gvb)) {
                    boolean z = qubVar.pinned;
                    long j2 = qubVar.id;
                    if (!z) {
                        if (j2 != this.x2) {
                            break;
                        }
                    } else {
                        arrayList2.add(Long.valueOf(j2));
                        arrayList3.add(Integer.valueOf(qubVar.pinnedNum));
                        if (!nth.B(qubVar.id)) {
                            h4c n1 = n1(qubVar.id);
                            iqb O0 = getMessagesController().O0(Long.valueOf(-qubVar.id));
                            if (gd2.Y(O0)) {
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
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ch7(messagesStorage, arrayList2, arrayList3, (byte) 1));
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
                qe4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j = getMessagesStorage().B(nativeByteBuffer);
                getConnectionsManager().sendRequest(tLMethod, new ma7(this, j, (byte) 7));
            }
            j = getMessagesStorage().B(nativeByteBuffer);
        } else {
            tLMethod.order = arrayList;
        }
        getConnectionsManager().sendRequest(tLMethod, new ma7(this, j, (byte) 7));
    }

    public final void C5(long j, rwb rwbVar) {
        int g = nth.g(rwbVar);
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
        int i = ws7.W;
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
        bm6 bm6Var = (bm6) this.v1.f(j);
        if (bm6Var != null && (channelParticipant2 = (TLRPC.ChannelParticipant) bm6Var.f(j2)) != null) {
            String str = channelParticipant2.rank;
            if (str != null) {
                return str;
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) {
                return rf6.M0(2131752130, null);
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) {
                return rf6.M0(2131752131, null);
            }
        }
        lqb P0 = P0(j);
        if (P0 != null && P0.participants != null) {
            int i = 0;
            while (true) {
                if (i >= P0.participants.participants.size()) {
                    break;
                }
                ksb ksbVar = P0.participants.participants.get(i);
                if (ksbVar.user_id == j2) {
                    String str2 = ksbVar.rank;
                    if (str2 != null) {
                        return str2;
                    }
                    if ((ksbVar instanceof TLRPC.TL_chatChannelParticipant) && (channelParticipant = ((TLRPC.TL_chatChannelParticipant) ksbVar).channelParticipant) != null) {
                        return channelParticipant.rank;
                    }
                    if (ksbVar instanceof osb) {
                        return rf6.M0(2131752130, null);
                    }
                    if (ksbVar instanceof msb) {
                        return rf6.M0(2131752131, null);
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

    public final boolean D2(iqb iqbVar, s8d s8dVar) {
        rsb rsbVar;
        ArrayList<ksb> arrayList;
        if (iqbVar != null && s8dVar != null) {
            if (iif.D(s8dVar)) {
                return !gd2.r0(iqbVar);
            }
            lqb P0 = P0(iqbVar.id);
            if (P0 != null && (rsbVar = P0.participants) != null && (arrayList = rsbVar.participants) != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    ksb ksbVar = arrayList.get(i);
                    if (ksbVar != null && ksbVar.user_id == s8dVar.id) {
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
        r5f r5fVar = this.m4;
        if (i == 0) {
            qub qubVar = (qub) this.W.f(j);
            if (qubVar != null) {
                qubVar.unread_poll_votes_count = 0;
            }
            if ((z2(j) || G2(j)) && (m = r5fVar.m((j3 = -j))) != null) {
                for (int i2 = 0; i2 < m.size(); i2++) {
                    fyb fybVar = (fyb) m.get(i2);
                    if (fybVar != null) {
                        fybVar.unread_poll_votes_count = 0;
                    }
                }
                r5fVar.z(j3, true);
            }
        } else {
            long j4 = -j;
            fyb g = r5fVar.g(j4, j2);
            if (g != null && g.unread_poll_votes_count > 0) {
                g.unread_poll_votes_count = 0;
                r5fVar.z(j4, true);
            }
        }
        getMessagesStorage().p2(0, j, j2, false);
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(j);
        if (i != 0 && !F2(j)) {
            tLMethod.top_msg_id = (int) j2;
            tLMethod.flags |= 1;
        }
        getConnectionsManager().sendRequest(tLMethod, new mf1((byte) 2));
        ws7.f(this.currentAccount).k(2, 1048576);
    }

    public final void D4(int i, long j, boolean z) {
        e0b e0bVar = new e0b(j, i);
        HashSet hashSet = this.m5;
        if (hashSet.contains(e0bVar)) {
            return;
        }
        hashSet.add(e0bVar);
        this.n5.add(new Pair(e0bVar, new AtomicBoolean(z)));
        xa7 xa7Var = this.o5;
        pm.r(xa7Var);
        pm.h3(xa7Var);
    }

    public final void D5(mf7 mf7Var) {
        mf7 mf7Var2;
        TLRPC.EncryptedChat c1;
        iqb O0;
        ArrayList arrayList = this.y;
        if (mf7Var != null) {
            ArrayList arrayList2 = mf7Var.k;
            ArrayList arrayList3 = mf7Var.l;
            arrayList2.clear();
            arrayList3.clear();
            this.x4 = mf7Var;
            try {
                Collections.sort(arrayList, this.y4);
            } catch (Exception e) {
                qe4.g(e, true);
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                qub qubVar = (qub) arrayList.get(i);
                boolean z = qubVar instanceof fvb;
                if ((qubVar instanceof evb) || z) {
                    long j = qubVar.id;
                    if (!z || (O0 = O0(Long.valueOf(-j))) == null || O0.collapsed_in_dialogs) {
                        if (nth.B(j) && (c1 = c1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = c1.user_id;
                        }
                        long j2 = j;
                        mf7Var2 = mf7Var;
                        if (mf7Var2.b(getAccountInstance(), j2, qubVar, false)) {
                            if (x(qubVar)) {
                                arrayList3.add(qubVar);
                            }
                            arrayList2.add(qubVar);
                        }
                        i++;
                        mf7Var = mf7Var2;
                    }
                }
                mf7Var2 = mf7Var;
                i++;
                mf7Var = mf7Var2;
            }
            G3(mf7Var, arrayList2);
            try {
                Collections.sort(arrayList, this.z4);
            } catch (Exception unused) {
            }
        }
    }

    public final void E(long j, boolean z) {
        iqb O0 = O0(Long.valueOf(j));
        if (gd2.T(O0) && !O0.creator) {
            bm6 bm6Var = this.W0;
            if (bm6Var.h(j) < 0) {
                if (gd2.p0(O0)) {
                    z = false;
                }
                boolean z2 = z;
                bm6Var.k(j, Boolean.TRUE);
                ?? tLMethod = new TLMethod();
                tLMethod.channel = j1(j);
                tLMethod.participant = n1(getUserConfig().e());
                getConnectionsManager().sendRequest(tLMethod, new lb7((byte) 0, j, this, O0, z2));
            }
        }
    }

    public final oc E0() {
        oc ocVar = this.q4;
        if (ocVar == null) {
            oc ocVar2 = new oc(this.currentAccount);
            this.q4 = ocVar2;
            return ocVar2;
        }
        return ocVar;
    }

    public final String E1(long j, boolean z) {
        String str;
        if (j >= 0) {
            s8d b2 = b2(Long.valueOf(j));
            if (z) {
                return pm.G2(pm.E2(iif.k(b2, true)));
            }
            return pm.G2(pm.E2(iif.r(b2)));
        }
        iqb O0 = O0(Long.valueOf(-j));
        if (O0 == null) {
            str = "";
        } else {
            str = O0.title;
        }
        return pm.G2(pm.E2(str));
    }

    public final boolean E2(qub qubVar, long j) {
        long j2;
        HashMap hashMap = this.v4;
        if (!hashMap.isEmpty()) {
            if (!hashMap.containsKey(Long.valueOf(qubVar.id)) && !hashMap.containsKey(Long.valueOf(j))) {
                if (qubVar instanceof fvb) {
                    for (Long l : hashMap.keySet()) {
                        if (l.longValue() > 0) {
                            s8d b2 = b2(l);
                            if (b2 != null) {
                                j2 = b2.linked_community_id;
                            }
                            j2 = 0;
                        } else {
                            iqb O0 = O0(Long.valueOf(-l.longValue()));
                            if (O0 != null) {
                                j2 = O0.linked_community_id;
                            }
                            j2 = 0;
                        }
                        if (j2 != 0 && (-j2) == qubVar.id) {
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
        r5f r5fVar = this.m4;
        if (i == 0) {
            qub qubVar = (qub) this.W.f(j);
            if (qubVar != null) {
                qubVar.unread_reactions_count = 0;
            }
            if ((z2(j) || G2(j)) && (m = r5fVar.m((j3 = -j))) != null) {
                for (int i2 = 0; i2 < m.size(); i2++) {
                    fyb fybVar = (fyb) m.get(i2);
                    if (fybVar != null) {
                        fybVar.unread_reactions_count = 0;
                    }
                }
                r5fVar.z(j3, true);
            }
        } else {
            long j4 = -j;
            fyb g = r5fVar.g(j4, j2);
            if (g != null && g.unread_reactions_count > 0) {
                g.unread_reactions_count = 0;
                r5fVar.z(j4, true);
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
        getConnectionsManager().sendRequest(tLMethod, new mf1((byte) 2));
        ws7.f(this.currentAccount).k(2, 1048576);
    }

    public final void E4(long j, s8d s8dVar, iqb iqbVar, TLRPC.EncryptedChat encryptedChat, boolean z) {
        if (s8dVar != null || iqbVar != null || encryptedChat != null) {
            SharedPreferences.Editor edit = this.c4.edit();
            edit.putInt("dialog_bar_vis3" + j, 3);
            edit.commit();
            if (nth.B(j)) {
                if (encryptedChat != null && encryptedChat.access_hash != 0) {
                    ?? tLMethod = new TLMethod();
                    ?? tLObject = new TLObject();
                    tLMethod.peer = tLObject;
                    tLObject.chat_id = encryptedChat.id;
                    tLObject.access_hash = encryptedChat.access_hash;
                    getConnectionsManager().sendRequest(tLMethod, new mf1((byte) 2), 2);
                }
            } else if (z) {
                ?? tLMethod2 = new TLMethod();
                if (iqbVar != null) {
                    tLMethod2.peer = n1(-iqbVar.id);
                } else if (s8dVar != null) {
                    tLMethod2.peer = n1(s8dVar.id);
                }
                tLMethod2.message = "";
                tLMethod2.reason = irc.inputReportReasonGeoIrrelevant;
                getConnectionsManager().sendRequest(tLMethod2, new mf1((byte) 2), 2);
            } else {
                ?? tLMethod3 = new TLMethod();
                if (iqbVar != null) {
                    tLMethod3.peer = n1(-iqbVar.id);
                } else if (s8dVar != null) {
                    tLMethod3.peer = n1(s8dVar.id);
                }
                getConnectionsManager().sendRequest(tLMethod3, new mf1((byte) 2), 2);
            }
        }
    }

    public final boolean E5(int r30, long r31, java.util.ArrayList r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg7.E5(int, long, java.util.ArrayList):boolean");
    }

    public final void F(int i, boolean z) {
        if (i >= 0) {
            SparseArray sparseArray = this.i0;
            if7 if7Var = (if7) sparseArray.get(i);
            if (if7Var != 0) {
                if (!if7Var.a) {
                    if (System.currentTimeMillis() - if7Var.b <= this.r4.K1.f() * 1000 && !z) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (if7Var == 0) {
                if7Var = new Object();
                if7Var.a = true;
                sparseArray.put(i, if7Var);
            }
            if7Var.a = false;
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLMethod.chatlist = tLObject;
            tLObject.filter_id = i;
            getConnectionsManager().sendRequest(tLMethod, new ue7(this, i, if7Var, (byte) 10));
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

    public final nnc F1(long j) {
        nnc nncVar;
        t8d c2 = c2(j);
        if (c2 != null && (nncVar = c2.settings) != null) {
            return nncVar;
        }
        return (nnc) this.l1.f(j);
    }

    public final boolean F2(long j) {
        iqb O0 = O0(Long.valueOf(-j));
        if (O0 != null && O0.monoforum) {
            return true;
        }
        return false;
    }

    public final boolean F3(iqb iqbVar, s8d s8dVar, jqb jqbVar) {
        rsb rsbVar;
        ArrayList<ksb> arrayList;
        TLRPC.ChannelParticipant channelParticipant;
        if (jqbVar != null) {
            jqb jqbVar2 = null;
            if (iqbVar != null && s8dVar != null) {
                if (iif.D(s8dVar)) {
                    jqbVar2 = iqbVar.admin_rights;
                } else {
                    lqb P0 = P0(iqbVar.id);
                    if (P0 != null && (rsbVar = P0.participants) != null && (arrayList = rsbVar.participants) != null) {
                        int i = 0;
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            ksb ksbVar = arrayList.get(i);
                            if (ksbVar != null && ksbVar.user_id == s8dVar.id) {
                                if ((ksbVar instanceof TLRPC.TL_chatChannelParticipant) && (channelParticipant = ((TLRPC.TL_chatChannelParticipant) ksbVar).channelParticipant) != null) {
                                    jqbVar2 = channelParticipant.admin_rights;
                                }
                            } else {
                                i++;
                            }
                        }
                    }
                }
            }
            if ((!jqbVar.change_info || (jqbVar2 != null && jqbVar2.change_info)) && ((!jqbVar.post_messages || (jqbVar2 != null && jqbVar2.post_messages)) && ((!jqbVar.edit_messages || (jqbVar2 != null && jqbVar2.edit_messages)) && ((!jqbVar.delete_messages || (jqbVar2 != null && jqbVar2.delete_messages)) && ((!jqbVar.ban_users || (jqbVar2 != null && jqbVar2.ban_users)) && ((!jqbVar.invite_users || (jqbVar2 != null && jqbVar2.invite_users)) && ((!jqbVar.pin_messages || (jqbVar2 != null && jqbVar2.pin_messages)) && ((!jqbVar.add_admins || (jqbVar2 != null && jqbVar2.add_admins)) && ((!jqbVar.anonymous || (jqbVar2 != null && jqbVar2.anonymous)) && ((!jqbVar.manage_call || (jqbVar2 != null && jqbVar2.manage_call)) && ((!jqbVar.other || (jqbVar2 != null && jqbVar2.other)) && (!jqbVar.manage_linked_peers || (jqbVar2 != null && jqbVar2.manage_linked_peers))))))))))))) {
                if (jqbVar.manage_topics) {
                    if (jqbVar2 != null && jqbVar2.manage_topics) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg7.F4(boolean, int, int, int, int):void");
    }

    public final void F5(boolean z) {
        if (this.L0.isEmpty()) {
            return;
        }
        if (!z) {
            if (!((mf7) this.L0.get(0)).d()) {
                int i = 1;
                while (true) {
                    if (i >= this.L0.size()) {
                        break;
                    } else if (((mf7) this.L0.get(i)).d()) {
                        this.L0.add(0, (mf7) this.L0.remove(i));
                        break;
                    } else {
                        i++;
                    }
                }
            }
            t3();
        } else {
            for (int i2 = 0; i2 < this.L0.size(); i2++) {
                ((mf7) this.L0.get(i2)).p = false;
            }
        }
        getMessagesStorage().E1();
        getNotificationCenter().k(ws7.P2, new Object[0]);
        S1().x.b();
    }

    public final boolean G(boolean z) {
        bm6 bm6Var;
        int i;
        int currentTime = getConnectionsManager().getCurrentTime();
        if ((this.T1 == null && this.U1 == null) || (!z && ((i = this.S1) == 0 || i > currentTime))) {
            return false;
        }
        this.S1 = 0;
        if (this.V1 != null && !z) {
            Utilities.d.a(this.V1);
        }
        bm6 bm6Var2 = null;
        this.V1 = null;
        bm6 bm6Var3 = this.T1;
        if (bm6Var3 != null) {
            bm6Var = bm6Var3.clone();
        } else {
            bm6Var = null;
        }
        bm6 bm6Var4 = this.U1;
        if (bm6Var4 != null) {
            bm6Var2 = bm6Var4.clone();
        }
        pm.h3(new la7(this, bm6Var, bm6Var2, (byte) 0));
        return true;
    }

    public final cld G0() {
        if (!this.e5) {
            this.e5 = true;
            this.g5.c(this.currentAccount, 0, new ae7(this, (byte) 0));
        }
        return this.f5;
    }

    public final CharSequence G1(long j, long j2, boolean z) {
        bm6 bm6Var;
        s8d b2;
        t9d t9dVar;
        if ((z && nth.D(j) && (b2 = b2(Long.valueOf(j))) != null && (t9dVar = b2.status) != null && t9dVar.expires < 0) || (bm6Var = (bm6) this.c0.f(j)) == null) {
            return null;
        }
        return (CharSequence) bm6Var.f(j2);
    }

    public final boolean G2(long j) {
        iqb O0 = O0(Long.valueOf(-j));
        if (gd2.p0(O0) && gd2.A(this.currentAccount, O0, 24)) {
            return true;
        }
        return false;
    }

    public final void G3(mf7 mf7Var, ArrayList arrayList) {
        if (this.S && mf7Var != null && !mf7Var.d() && !arrayList.isEmpty()) {
            int min = Math.min(50, arrayList.size());
            long j = 1;
            for (int i = 0; i < min; i++) {
                j = (j * 31) + ((qub) arrayList.get(i)).id;
            }
            int i2 = mf7Var.a;
            SparseArray sparseArray = this.T;
            Long l = (Long) sparseArray.get(i2);
            if (l == null || l.longValue() != j) {
                sparseArray.put(mf7Var.a, Long.valueOf(j));
                ArrayList arrayList2 = new ArrayList(min);
                for (int i3 = 0; i3 < min; i3++) {
                    qub qubVar = (qub) arrayList.get(i3);
                    arrayList2.add(new Pair(Long.valueOf(qubVar.id), Integer.valueOf(qubVar.last_message_date)));
                }
                wi7 messagesStorage = getMessagesStorage();
                int i4 = mf7Var.a;
                messagesStorage.getClass();
                if (!arrayList2.isEmpty()) {
                    messagesStorage.a.b(new fh7(messagesStorage, i4, arrayList2, (byte) 3));
                }
            }
        }
    }

    public final boolean G4(long j) {
        if (j != 0 && pm.S1()) {
            Long valueOf = Long.valueOf(j);
            HashMap hashMap = this.v4;
            Integer num = (Integer) hashMap.get(valueOf);
            if (num != null) {
                hashMap.put(Long.valueOf(j), Integer.valueOf(num.intValue() + 1));
                return true;
            } else if (w2((qub) this.W.f(j))) {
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
        bm6 bm6Var = new bm6();
        bm6 bm6Var2 = new bm6();
        Iterator it3 = this.b0.entrySet().iterator();
        while (true) {
            int i4 = 1;
            if (it3.hasNext()) {
                Map.Entry entry = (Map.Entry) it3.next();
                Long l = (Long) entry.getKey();
                boolean B = nth.B(l.longValue());
                Iterator it4 = ((ConcurrentHashMap) entry.getValue()).entrySet().iterator();
                while (it4.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it4.next();
                    Integer num = (Integer) entry2.getKey();
                    ArrayList arrayList = (ArrayList) entry2.getValue();
                    bm6 bm6Var3 = new bm6();
                    bm6 bm6Var4 = new bm6();
                    bm6Var.k(l.longValue(), bm6Var3);
                    bm6Var2.k(l.longValue(), bm6Var4);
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
                                s8d b2 = b2(Long.valueOf(((xf7) obj).b));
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
                                a0 = rf6.a0("IsTypingGroup", null, 2131748730, sb.toString());
                            } else if (arrayList.size() > 2) {
                                try {
                                    a0 = String.format(rf6.J0(arrayList.size() - 2, "AndMoreTypingGroup"), sb.toString(), Integer.valueOf(arrayList.size() - 2));
                                } catch (Exception unused) {
                                    a0 = "LOC_ERR: AndMoreTypingGroup";
                                }
                            } else {
                                a0 = rf6.a0("AreTypingGroup", null, 2131754074, sb.toString());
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
                        xf7 xf7Var = (xf7) arrayList.get(0);
                        s8d b22 = b2(Long.valueOf(xf7Var.b));
                        if (b22 != null) {
                            if (l.longValue() < 0 && !B) {
                                z = true;
                            } else {
                                z = false;
                            }
                            uuc uucVar = xf7Var.c;
                            if (uucVar instanceof dvc) {
                                if (z) {
                                    M06 = rf6.a0("IsRecordingAudio", null, 2131748741, d2(b22));
                                } else {
                                    M06 = rf6.M0(2131745882, null);
                                }
                                str = M06;
                                i = 1;
                            } else {
                                if (uucVar instanceof evc) {
                                    if (z) {
                                        M05 = rf6.a0("IsRecordingRound", null, 2131748740, d2(b22));
                                    } else {
                                        M05 = rf6.M0(2131745881, null);
                                    }
                                    str = M05;
                                } else if (uucVar instanceof nvc) {
                                    if (z) {
                                        str = rf6.a0("IsSendingVideo", null, 2131748732, d2(b22));
                                    } else {
                                        str = rf6.M0(2131745098, null);
                                    }
                                } else {
                                    if (uucVar instanceof kvc) {
                                        if (z) {
                                            M04 = rf6.a0("IsSendingAudio", null, 2131748736, d2(b22));
                                        } else {
                                            M04 = rf6.M0(2131745105, null);
                                        }
                                    } else if (uucVar instanceof ovc) {
                                        if (z) {
                                            M04 = rf6.a0("IsSendingVideo", null, 2131748732, d2(b22));
                                        } else {
                                            M04 = rf6.M0(2131745098, null);
                                        }
                                    } else if (uucVar instanceof fvc) {
                                        if (z) {
                                            M04 = rf6.a0("IsRecordingVideo", null, 2131748739, d2(b22));
                                        } else {
                                            M04 = rf6.M0(2131745878, null);
                                        }
                                    } else if (uucVar instanceof lvc) {
                                        if (z) {
                                            M04 = rf6.a0("IsSendingFile", null, 2131748735, d2(b22));
                                        } else {
                                            M04 = rf6.M0(2131745104, null);
                                        }
                                    } else if (uucVar instanceof mvc) {
                                        if (z) {
                                            M04 = rf6.a0("IsSendingPhoto", null, 2131748733, d2(b22));
                                        } else {
                                            M04 = rf6.M0(2131745101, null);
                                        }
                                    } else if (uucVar instanceof avc) {
                                        if (z) {
                                            M03 = rf6.a0("IsSendingGame", null, 2131748734, d2(b22));
                                        } else {
                                            M03 = rf6.M0(2131745103, null);
                                        }
                                        i = 3;
                                        str = M03;
                                    } else {
                                        if (uucVar instanceof bvc) {
                                            if (z) {
                                                M0 = rf6.a0("IsSelectingLocation", null, 2131748737, d2(b22));
                                            } else {
                                                M0 = rf6.M0(2131745169, null);
                                            }
                                        } else if (uucVar instanceof wuc) {
                                            if (z) {
                                                M0 = rf6.a0("IsSelectingContact", null, 2131748738, d2(b22));
                                            } else {
                                                M0 = rf6.M0(2131745170, null);
                                            }
                                        } else {
                                            if (uucVar instanceof zuc) {
                                                String str2 = ((zuc) uucVar).emoticon;
                                                if (z) {
                                                    M02 = rf6.a0("IsEnjoyngAnimations", null, 2131748742, d2(b22), str2);
                                                } else {
                                                    M02 = rf6.a0("EnjoyngAnimations", null, 2131751048, str2);
                                                }
                                            } else if (uucVar instanceof xuc) {
                                                if (z) {
                                                    M02 = rf6.a0("IsChoosingSticker", null, 2131748743, d2(b22));
                                                } else {
                                                    M02 = rf6.M0(2131752029, null);
                                                }
                                            } else if (z) {
                                                M0 = rf6.a0("IsTypingGroup", null, 2131748730, d2(b22));
                                            } else {
                                                M0 = rf6.M0(2131743331, null);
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
                        Paint paint = ave.D0;
                        if (paint == null) {
                            paint = new Paint();
                            paint.setTypeface(pm.o());
                            paint.setTextSize(pm.M(14.0f));
                        }
                        bm6Var3.k(num.intValue(), wx3.m(str, paint.getFontMetricsInt(), false, null, 0));
                        bm6Var4.k(num.intValue(), Integer.valueOf(i2));
                    }
                    it3 = it;
                    it4 = it2;
                    i4 = 1;
                }
            } else {
                this.h0 = bm6Var.m();
                pm.h3(new la7(this, bm6Var, bm6Var2, (byte) 1));
                return;
            }
        }
    }

    public final void H(int i) {
        if (i == 0) {
            return;
        }
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new mg7(messagesStorage, i, (byte) 0));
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
            getConnectionsManager().sendRequest(tLMethod, new vj1(this, z, (Object) tLMethod, (byte) 8));
        }
    }

    public final Integer H1(long j, long j2) {
        bm6 bm6Var = (bm6) this.d0.f(j);
        if (bm6Var == null) {
            return null;
        }
        return (Integer) bm6Var.f(j2);
    }

    public final boolean H2(long j) {
        iqb iqbVar;
        if (j < 0) {
            iqbVar = O0(Long.valueOf(-j));
        } else {
            iqbVar = null;
        }
        if (gd2.V(iqbVar) && iqbVar.in_news) {
            return true;
        }
        return false;
    }

    public final void H4(z77 z77Var) {
        long j;
        if (z77Var == null) {
            return;
        }
        wi7 messagesStorage = getMessagesStorage();
        long E0 = z77.E0(z77Var.k);
        int T0 = z77Var.T0();
        messagesStorage.getClass();
        bm6 bm6Var = new bm6(1);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(T0));
        bm6Var.k(E0, arrayList);
        messagesStorage.L(new kd7((Object) messagesStorage, (Object) bm6Var, false, (byte) 2));
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(z77.E0(z77Var.k));
        fac facVar = z77Var.k;
        if (facVar != null) {
            j = facVar.ephemeralReceiverBotId;
        } else {
            j = 0;
        }
        tLMethod.receiver_id = s1(j);
        tLMethod.id = z77Var.T0();
        getConnectionsManager().sendRequestTyped(tLMethod, new dr0((byte) 0));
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
                z77 z77Var = (z77) obj;
                if (z77Var.D3() && !arrayList2.contains(Long.valueOf(z77Var.k.from_id.user_id))) {
                    arrayList2.add(Long.valueOf(z77Var.k.from_id.user_id));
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
                        if (arrayList2.contains(Long.valueOf(((xf7) arrayList4.get(i3)).b))) {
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

    public final void I(iqb iqbVar, s8d s8dVar, uf7 uf7Var) {
        ksb ksbVar;
        jqb jqbVar;
        ArrayList<ksb> arrayList;
        if (!iqbVar.megagroup && !gd2.T(iqbVar)) {
            lqb P0 = P0(iqbVar.id);
            boolean z = false;
            if (P0 != null) {
                rsb rsbVar = P0.participants;
                if (rsbVar != null && (arrayList = rsbVar.participants) != null) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ksbVar = P0.participants.participants.get(i);
                        if (ksbVar != null && ksbVar.user_id == s8dVar.id) {
                            break;
                        }
                    }
                }
                ksbVar = null;
                if (ksbVar != null) {
                    z = true;
                }
                rsb rsbVar2 = P0.participants;
                if (rsbVar2 != null && rsbVar2.admin_id == s8dVar.id) {
                    jqbVar = ce2.l0(true);
                } else {
                    jqbVar = null;
                }
                uf7Var.a(z, jqbVar, null);
                return;
            }
            uf7Var.a(false, null, null);
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.channel = j1(iqbVar.id);
        tLMethod.participant = q1(s8dVar);
        getConnectionsManager().sendRequest(tLMethod, new zg5(uf7Var, (byte) 10));
    }

    public final e17 I0() {
        e17 e17Var = this.n0;
        if (e17Var != null) {
            return e17Var;
        }
        synchronized (D5[this.currentAccount]) {
            e17 e17Var2 = this.n0;
            if (e17Var2 != null) {
                return e17Var2;
            }
            e17 e17Var3 = new e17(this.currentAccount);
            this.n0 = e17Var3;
            return e17Var3;
        }
    }

    public final String I1(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                rrc rrcVar = (rrc) arrayList.get(i);
                Set set = this.Q3;
                if ((set == null || !set.contains(rrcVar.reason)) && !"sensitive".equals(rrcVar.reason)) {
                    if (!"all".equals(rrcVar.platform)) {
                        if ("android".equals(rrcVar.platform) || "android-ios".equals(rrcVar.platform) || "ios-android".equals(rrcVar.platform)) {
                            a.t();
                            if (!n21.a()) {
                            }
                        }
                        if (!"android-all".equals(rrcVar.platform)) {
                        }
                    }
                    return rrcVar.text;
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
        bm6 bm6Var = (bm6) this.v1.f(j);
        if (bm6Var != null && (channelParticipant = (TLRPC.ChannelParticipant) bm6Var.f(j2)) != null) {
            channelParticipant.rank = str2;
        }
        lqb P0 = P0(j);
        if (P0 != null && P0.participants != null) {
            for (int i = 0; i < P0.participants.participants.size(); i++) {
                ksb ksbVar = P0.participants.participants.get(i);
                gkb.a(ksbVar, j2, str2);
                if (ksbVar.user_id == j2) {
                    if (ksbVar instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant2 = ((TLRPC.TL_chatChannelParticipant) ksbVar).channelParticipant;
                        if (channelParticipant2 != null) {
                            channelParticipant2.rank = str2;
                        }
                    } else {
                        ksbVar.rank = str2;
                    }
                }
            }
        }
        ws7.f(this.currentAccount).k(2, 0);
        ws7.f(this.currentAccount).k(ws7.d4, Long.valueOf(j), Long.valueOf(j2), str2);
        wi7 c0 = wi7.c0(this.currentAccount);
        c0.a.b(new wg7(c0, -j, j2, str2, (byte) 0));
    }

    public final void J(qub qubVar, h4c h4cVar, long j) {
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (!nth.B(qubVar.id)) {
            long j2 = qubVar.id;
            bm6 bm6Var = this.Z0;
            if (bm6Var.h(j2) < 0) {
                ?? tLMethod = new TLMethod();
                if (h4cVar == null) {
                    h4cVar = n1(qubVar.id);
                }
                tLMethod.peer = h4cVar;
                tLMethod.limit = 1;
                bm6Var.k(qubVar.id, Boolean.TRUE);
                if (n21.a) {
                    qp8.r(qubVar.id, new StringBuilder("checkLastDialogMessage for "));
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
                        nativeByteBuffer.writeInt64(qubVar.id);
                        nativeByteBuffer.writeInt32(qubVar.top_message);
                        nativeByteBuffer.writeInt32(qubVar.read_inbox_max_id);
                        nativeByteBuffer.writeInt32(qubVar.read_outbox_max_id);
                        nativeByteBuffer.writeInt32(qubVar.unread_count);
                        nativeByteBuffer.writeInt32(qubVar.last_message_date);
                        nativeByteBuffer.writeInt32(qubVar.pts);
                        nativeByteBuffer.writeInt32(qubVar.flags);
                        nativeByteBuffer.writeBool(qubVar.pinned);
                        nativeByteBuffer.writeInt32(qubVar.pinnedNum);
                        nativeByteBuffer.writeInt32(qubVar.unread_mentions_count);
                        nativeByteBuffer.writeBool(qubVar.unread_mark);
                        nativeByteBuffer.writeInt32(qubVar.folder_id);
                        tLMethod.peer.serializeToStream(nativeByteBuffer);
                    } catch (Exception e2) {
                        exc = e2;
                        qe4.g(exc, true);
                        j = getMessagesStorage().B(nativeByteBuffer);
                        getConnectionsManager().sendRequest(tLMethod, new ec7(this, qubVar, j, (byte) 13));
                    }
                    j = getMessagesStorage().B(nativeByteBuffer);
                }
                getConnectionsManager().sendRequest(tLMethod, new ec7(this, qubVar, j, (byte) 13));
            }
        }
    }

    public final int J0() {
        qs2 qs2Var;
        boolean p = getUserConfig().p();
        us usVar = this.r4;
        if (p) {
            qs2Var = usVar.z1;
        } else {
            qs2Var = usVar.y1;
        }
        return qs2Var.f();
    }

    public final px9 J1() {
        px9 px9Var = this.k0;
        if (px9Var != null) {
            return px9Var;
        }
        synchronized (D5[this.currentAccount]) {
            px9 px9Var2 = this.k0;
            if (px9Var2 != null) {
                return px9Var2;
            }
            px9 px9Var3 = new px9(this.currentAccount);
            this.k0 = px9Var3;
            return px9Var3;
        }
    }

    public final boolean J3() {
        if (!getUserConfig().p() && !this.r4.v0.f) {
            return false;
        }
        return true;
    }

    public final void J4(Object obj, TLRPC.Document document) {
        if (obj != null && z77.G3(document, false)) {
            ?? tLMethod = new TLMethod();
            d1c d1cVar = new d1c((byte) 0);
            tLMethod.id = d1cVar;
            d1cVar.id = document.id;
            d1cVar.access_hash = document.access_hash;
            byte[] bArr = document.file_reference;
            d1cVar.file_reference = bArr;
            if (bArr == null) {
                d1cVar.file_reference = new byte[0];
            }
            tLMethod.unsave = false;
            getConnectionsManager().sendRequest(tLMethod, new ub5(this, obj, tLMethod, (byte) 21));
        }
    }

    public final void J5(long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg7.J5(long):void");
    }

    public final void K(boolean z) {
        int i;
        a01 a01Var;
        int i2;
        if (getUserConfig().f() != null) {
            if (!this.Z4 && ((a01Var = this.K3) == null || a01Var.k() || z)) {
                this.Z4 = true;
                ?? tLMethod = new TLMethod();
                a01 a01Var2 = this.K3;
                if (a01Var2 != null) {
                    i2 = a01Var2.c;
                } else {
                    i2 = 0;
                }
                tLMethod.hash = i2;
                if (a01Var2 != null && a01Var2.k()) {
                    tLMethod.hash = 0;
                }
                getConnectionsManager().sendRequest(tLMethod, new ja7(this, (byte) 22));
            }
            if (!this.a5) {
                a01 a01Var3 = this.L3;
                if (a01Var3 == null || a01Var3.k() || z) {
                    this.a5 = true;
                    ?? tLMethod2 = new TLMethod();
                    a01 a01Var4 = this.L3;
                    if (a01Var4 != null) {
                        i = a01Var4.c;
                    } else {
                        i = 0;
                    }
                    tLMethod2.hash = i;
                    if (a01Var4 != null && a01Var4.k()) {
                        tLMethod2.hash = 0;
                    }
                    getConnectionsManager().sendRequest(tLMethod2, new ja7(this, (byte) 23));
                }
            }
        }
    }

    public final void K0(long j) {
        L0(j, 0, 0L, null);
    }

    public final ag7 K1() {
        ag7 ag7Var = this.r5;
        if (ag7Var == null) {
            ag7 ag7Var2 = new ag7(this.currentAccount);
            this.r5 = ag7Var2;
            return ag7Var2;
        }
        return ag7Var;
    }

    public final boolean K2(long j, boolean z) {
        qub qubVar = this.v2;
        if (qubVar != null && qubVar.id == j) {
            if (!z || this.w2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void K3(mf7 mf7Var) {
        for (int i = 0; i < 2; i++) {
            if (this.Q[i] == mf7Var) {
                m5(null);
                getNotificationCenter().k(ws7.r, Boolean.TRUE);
                return;
            }
        }
    }

    public final void K4(long j, nnc nncVar) {
        Object[] objArr;
        boolean z;
        int i;
        if (nncVar == null) {
            return;
        }
        SharedPreferences sharedPreferences = this.c4;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        int i2 = 2;
        if (nncVar.business_bot_id != 0) {
            edit.putLong(zo6.n(j, "dialog_botid"), nncVar.business_bot_id);
            edit.putString("dialog_boturl" + j, nncVar.business_bot_manage_url);
            String str = "dialog_botflags" + j;
            boolean z2 = nncVar.business_bot_paused;
            if (nncVar.business_bot_can_reply) {
                i = 2;
            } else {
                i = 0;
            }
            edit.putInt(str, (z2 ? 1 : 0) + i);
        } else {
            edit.remove("dialog_botid" + j).remove("dialog_boturl" + j).remove("dialog_botflags" + j);
        }
        edit.putLong(zo6.n(j, "dialog_bar_paying_"), nncVar.charge_paid_message_stars);
        if (nncVar.spam && j > 0 && !v2(j)) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean i4 = i4(edit, j, nncVar.spam);
        int i3 = ws7.S0;
        int i5 = ws7.r;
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
        if (nncVar.flags == 0) {
            z = true;
        } else {
            z = false;
        }
        if (n21.a) {
            StringBuilder o = qp8.o(j, "peer settings loaded for ", " add = ");
            o.append(nncVar.add_contact);
            o.append(" block = ");
            o.append(nncVar.block_contact);
            o.append(" spam = ");
            o.append(nncVar.report_spam);
            o.append(" share = ");
            o.append(nncVar.share_contact);
            o.append(" geo = ");
            o.append(nncVar.report_geo);
            o.append(" hide = ");
            o.append(z);
            o.append(" distance = ");
            o.append(nncVar.geo_distance);
            o.append(" invite = ");
            o.append(nncVar.invite_members);
            qe4.b(o.toString());
        }
        String n = zo6.n(j, "dialog_bar_vis3");
        if (z) {
            i2 = 1;
        }
        edit.putInt(n, i2);
        edit.putBoolean("dialog_bar_share" + j, nncVar.share_contact);
        edit.putBoolean("dialog_bar_report" + j, nncVar.report_spam);
        edit.putBoolean("dialog_bar_add" + j, nncVar.add_contact);
        edit.putBoolean("dialog_bar_block" + j, nncVar.block_contact);
        edit.putBoolean("dialog_bar_exception" + j, nncVar.need_contacts_exception);
        edit.putBoolean("dialog_bar_location" + j, nncVar.report_geo);
        edit.putBoolean("dialog_bar_archived" + j, nncVar.autoarchived);
        edit.putBoolean("dialog_bar_invite" + j, nncVar.invite_members);
        edit.putString("dialog_bar_chat_with_admin_title" + j, nncVar.request_chat_title);
        edit.putBoolean("dialog_bar_chat_with_channel" + j, nncVar.request_chat_broadcast);
        edit.putInt("dialog_bar_chat_with_date" + j, nncVar.request_chat_date);
        if (sharedPreferences.getInt("dialog_bar_distance" + j, -1) != -2) {
            if ((nncVar.flags & 64) != 0) {
                edit.putInt(zo6.n(j, "dialog_bar_distance"), nncVar.geo_distance);
            } else {
                edit.remove("dialog_bar_distance" + j);
            }
        }
        if (j == getUserConfig().e()) {
            nncVar.business_bot_id = 1271266957L;
            nncVar.business_bot_manage_url = "https://telegram.org/";
        }
        edit.apply();
        this.l1.k(j, nncVar);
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
            this.t2 = getConnectionsManager().sendRequest(new ewd((byte) 27), new xi(this, i, string, string2, (byte) 6));
            if (z2) {
                this.x2 = 0L;
                this.B2 = null;
                this.r2 = getConnectionsManager().getCurrentTime() + 3600;
                g1().edit().putLong("proxy_dialog", this.x2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", this.r2).commit();
                pm.h3(new je7(this, (byte) 15));
            }
        }
    }

    public final void L0(final long r17, final int r19, long r20, defpackage.c0c r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg7.L0(long, int, long, c0c):void");
    }

    public final sod L1(long j, boolean z) {
        HashSet hashSet = this.X4;
        if (hashSet != null && hashSet.contains(Long.valueOf(j)) && !z) {
            bm6 bm6Var = this.Y4;
            if (bm6Var == null) {
                return null;
            }
            return (sod) bm6Var.f(j);
        }
        HashSet hashSet2 = this.X4;
        if (hashSet2 == null) {
            hashSet2 = new HashSet();
            this.X4 = hashSet2;
        }
        hashSet2.add(Long.valueOf(j));
        getMessagesStorage().a.b(new ce7(this, j, (byte) 9));
        return null;
    }

    public final boolean L2(int i, long j, boolean z) {
        Boolean bool = (Boolean) this.q5.get(j + "_" + i);
        if (bool != null && bool.booleanValue() == z) {
            return true;
        }
        return false;
    }

    public final void L3(e eVar, s8d s8dVar, String str, int i, t11 t11Var, boolean z, boolean z2) {
        if (s8dVar == null) {
            return;
        }
        boolean[] zArr = {false};
        if (t11Var != null) {
            t11Var.b = new an1(zArr, (byte) 5);
            t11Var.d();
        }
        cc7 cc7Var = new cc7(this, eVar, t11Var, zArr, s8dVar, str, z, z2, r9);
        cw6 mediaDataController = getMediaDataController();
        long j = s8dVar.id;
        HashMap hashMap = mediaDataController.B1;
        qlb qlbVar = (qlb) hashMap.get(j + "_" + j);
        qlb[] qlbVarArr = {qlbVar};
        if (s8dVar.bot_has_main_app) {
            cc7Var.run();
        } else if (qlbVar == null) {
            cw6 mediaDataController2 = getMediaDataController();
            long j2 = s8dVar.id;
            mediaDataController2.K0(j2, j2, false, i, new dc7(this, zArr, qlbVarArr, s8dVar, i, cc7Var));
        } else {
            cc7Var.run();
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
                if (arrayList.get(i) instanceof a9c) {
                    str2 = ((a9c) arrayList.get(i)).value;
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

    public final boolean L5(long j, p99 p99Var, boolean z) {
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
                sod sodVar = (sod) this.Y4.f(j2);
                if (sodVar == null) {
                    if (j2 != 0) {
                        bm6 bm6Var = this.Y4;
                        sodVar = new sod();
                        bm6Var.k(j2, sodVar);
                    }
                }
                int i3 = 0;
                boolean z3 = false;
                while (i3 < sodVar.tags.size()) {
                    dtc dtcVar = sodVar.tags.get(i3);
                    if (p99Var.f(dtcVar.reaction)) {
                        int i4 = dtcVar.count;
                        if (z) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        int max = Math.max(0, i + i4);
                        dtcVar.count = max;
                        if (max <= 0) {
                            sodVar.tags.remove(i3);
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
                    tLObject.reaction = p99Var.g();
                    tLObject.count = 1;
                    sodVar.tags.add(tLObject);
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void M(long j, long j2, SparseBooleanArray sparseBooleanArray) {
        N(j, j2, sparseBooleanArray, false);
    }

    public final void M0(iqb iqbVar, s8d s8dVar, yjf yjfVar) {
        if (iqbVar != null) {
            ?? tLMethod = new TLMethod();
            tLMethod.channel = j1(iqbVar.id);
            tLMethod.participant = q1(s8dVar);
            getConnectionsManager().sendRequest(tLMethod, new th1(yjfVar, (byte) 1));
            return;
        }
        yjfVar.a(null);
    }

    public final void M1() {
        L1(0L, false);
    }

    public final boolean M2(java.util.ArrayList r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg7.M2(java.util.ArrayList):boolean");
    }

    public final void M3(String str, final e eVar, final int i, final t11 t11Var) {
        iqb iqbVar;
        s8d s8dVar;
        if (str != null && eVar != null) {
            TLObject g2 = g2(str);
            if (g2 instanceof s8d) {
                s8dVar = (s8d) g2;
                if (!s8dVar.min) {
                    iqbVar = null;
                }
                s8dVar = null;
                iqbVar = null;
            } else {
                if (g2 instanceof iqb) {
                    iqb iqbVar2 = (iqb) g2;
                    if (!iqbVar2.min) {
                        iqbVar = iqbVar2;
                        s8dVar = null;
                    }
                }
                s8dVar = null;
                iqbVar = null;
            }
            if (s8dVar != null) {
                N3(s8dVar, null, eVar, i);
            } else if (iqbVar != null) {
                N3(null, iqbVar, eVar, 1);
            } else if (eVar.getParentActivity() != null) {
                final bf[] bfVarArr = {new bf(3, null, eVar.getParentActivity())};
                final boolean[] zArr = {false};
                getMessagesController().e2().A(str, null, new yjf() {
                    @Override
                    public final void a(Object obj) {
                        Long l = (Long) obj;
                        t11 t11Var2 = t11Var;
                        bf[] bfVarArr2 = bfVarArr;
                        try {
                            if (t11Var2 != null) {
                                t11Var2.b();
                            } else {
                                bfVarArr2[0].dismiss();
                            }
                        } catch (Exception unused) {
                        }
                        bfVarArr2[0] = null;
                        e eVar2 = eVar;
                        eVar2.setVisibleDialog(null);
                        if (!zArr[0]) {
                            if (l != null) {
                                int i2 = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
                                gg7 gg7Var = gg7.this;
                                if (i2 < 0) {
                                    gg7Var.N3(null, gg7Var.O0(Long.valueOf(-l.longValue())), eVar2, 1);
                                } else {
                                    gg7Var.N3(gg7Var.b2(l), null, eVar2, i);
                                }
                            } else if (eVar2.getParentActivity() != null) {
                                try {
                                    if (eVar2 instanceof wu1) {
                                        ((wu1) eVar2).gc();
                                    }
                                    j41.b0(eVar2).t(rf6.M0(2131747670, null), null).j();
                                } catch (Exception e) {
                                    qe4.g(e, true);
                                }
                            }
                        }
                    }
                });
                if (t11Var != null) {
                    t11Var.b = new an1(zArr, (byte) 6);
                    t11Var.d();
                    return;
                }
                pm.i3(new dk6(bfVarArr, zArr, eVar, (byte) 27), 500L);
            }
        }
    }

    public final void M4(long j, sod sodVar) {
        getMessagesStorage().a.b(new ag6(this, j, sodVar, (byte) 8));
    }

    public final void M5() {
        int i;
        long j;
        int i2;
        long j2;
        int i3;
        int i4;
        int i5;
        long j3;
        bm6 bm6Var;
        boolean z;
        int i6;
        boolean z2;
        long currentTimeMillis = System.currentTimeMillis();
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
            yf7 yf7Var = (yf7) arrayList2.get(i7);
            if (yf7Var.f <= elapsedRealtime) {
                P(yf7Var);
                arrayList2.remove(i7);
                this.O1.l(yf7Var.a);
                i7--;
                size--;
            }
            i7++;
        }
        int size2 = arrayList.size();
        int i8 = 0;
        while (i8 < size2) {
            yf7 yf7Var2 = (yf7) arrayList.get(i8);
            if (yf7Var2.f <= elapsedRealtime) {
                P(yf7Var2);
                arrayList.remove(i8);
                this.Q1.remove(yf7Var2.a + "_" + yf7Var2.b);
                i8 += -1;
                size2 += -1;
            }
            i8++;
        }
        hoa n = hoa.n(this.currentAccount);
        if (n.getUserConfig().o()) {
            joa joaVar = n.R;
            if (!joaVar.b || !joaVar.c.isEmpty()) {
                joaVar.l();
            }
            if (!n.x) {
                n.x = true;
                pm.h3(new doa((byte) 0));
                n.v("launch: " + w4.q(a.b) + " primary=" + n.r() + " frozen=" + n.a + " state=" + hoa.g(n.c));
                if (n.r()) {
                    if (!n.a && !n.p()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    n.d("launch", z2);
                } else {
                    hfd hfdVar = n.c;
                    if (n.getMessagesController().r4.C.f || n.a || (hfdVar != null && (hfdVar.required || hfdVar.restricted || hfdVar.limited))) {
                        n.u(null);
                    }
                }
            } else {
                int currentTime = n.getConnectionsManager().getCurrentTime();
                if (!n.f.isEmpty() && !n.y && currentTime >= n.s && currentTime >= n.w) {
                    n.m();
                }
                hfd hfdVar2 = n.c;
                if (n.r() && n.e() && (i6 = hfdVar2.next_check) != 0 && (hfdVar2.flags & 256) != 0 && currentTime >= i6 && n.r != i6) {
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
                        this.I2 = getConnectionsManager().sendRequest(tLMethod, new ja7(this, (byte) 11));
                    }
                } else if (this.J2 != 2 && !this.K2 && Math.abs(System.currentTimeMillis() - getConnectionsManager().getPauseTime()) >= 2000) {
                    this.J2 = (byte) 2;
                    if (this.I2 != 0) {
                        getConnectionsManager().cancelRequest(this.I2, true);
                    }
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.offline = true;
                    this.I2 = getConnectionsManager().sendRequest(tLMethod2, new ja7(this, (byte) 12));
                }
                if (this.S0.m() != 0) {
                    for (int i9 = 0; i9 < this.S0.m(); i9++) {
                        long j6 = this.S0.j(i9);
                        if (Math.abs(currentTimeMillis - this.T0.valueAt(i9)) >= 1500) {
                            if (n21.a) {
                                qe4.b("QUEUE CHANNEL " + j6 + " UPDATES WAIT TIMEOUT - CHECK QUEUE");
                            }
                            U3(0, j6);
                        }
                    }
                }
                for (int i10 = 0; i10 < 3; i10++) {
                    if (a2(i10) != 0 && Math.abs(currentTimeMillis - a2(i10)) >= 1500) {
                        if (n21.a) {
                            qe4.b(i10 + " QUEUE UPDATES WAIT TIMEOUT - CHECK QUEUE");
                        }
                        e4(i10, 0);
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
                        bm6Var = this.F0;
                        if (i11 >= m) {
                            break;
                        }
                        long j7 = bm6Var.j(i11);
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
                        getConnectionsManager().sendRequest(tLMethod3, new ec7(this, j7, (Object) tLMethod3, (byte) 6));
                        i11++;
                        currentTime2 = currentTime2;
                        j4 = j4;
                    }
                    j = j4;
                    i2 = currentTime2;
                    bm6Var.b();
                } else {
                    j = 1000;
                    i2 = currentTime2;
                }
                if (this.H0 > 0) {
                    pm.h3(new gb7(this, i2, (byte) 2));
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
                    pm.h3(new xa7(this, (byte) 21));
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
                            longSparseIntArray.put(keyAt2, (int) (elapsedRealtime2 + 300));
                        } else {
                            longSparseIntArray.delete(keyAt2);
                            i14--;
                        }
                        ?? tLMethod4 = new TLMethod();
                        j3 = j5;
                        tLMethod4.peer = n1(-keyAt2);
                        getConnectionsManager().sendRequest(tLMethod4, new ma7(this, keyAt2, (byte) 11));
                    } else {
                        j3 = j5;
                    }
                    i14++;
                    j5 = j3;
                }
            }
            long j8 = j5;
            if (this.b0.isEmpty() && this.h0 == this.b0.size()) {
                j2 = currentTimeMillis;
                i3 = 1;
            } else {
                ArrayList arrayList4 = new ArrayList(this.b0.keySet());
                int i15 = 0;
                int i16 = 0;
                while (i15 < arrayList4.size()) {
                    Long l = (Long) arrayList4.get(i15);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b0.get(l);
                    if (concurrentHashMap != null) {
                        ArrayList arrayList5 = new ArrayList(concurrentHashMap.keySet());
                        int i17 = 0;
                        while (i17 < arrayList5.size()) {
                            Integer num = (Integer) arrayList5.get(i17);
                            ArrayList arrayList6 = (ArrayList) concurrentHashMap.get(num);
                            if (arrayList6 != null) {
                                int i18 = 0;
                                while (i18 < arrayList6.size()) {
                                    xf7 xf7Var = (xf7) arrayList6.get(i18);
                                    if (xf7Var.c instanceof avc) {
                                        i5 = 30000;
                                    } else {
                                        i5 = 5900;
                                    }
                                    int i19 = i;
                                    int i20 = i17;
                                    long j9 = currentTimeMillis;
                                    if (xf7Var.a + i5 < j9) {
                                        arrayList6.remove(xf7Var);
                                        i18--;
                                        i16 = i19;
                                    }
                                    i18++;
                                    i = i19;
                                    i17 = i20;
                                    currentTimeMillis = j9;
                                }
                            }
                            long j10 = currentTimeMillis;
                            int i21 = i;
                            int i22 = i17;
                            if (arrayList6 != null && !arrayList6.isEmpty()) {
                                i4 = i22;
                            } else {
                                concurrentHashMap.remove(num);
                                arrayList5.remove(i22);
                                i4 = i22 - 1;
                            }
                            i17 = i4 + 1;
                            i = i21;
                            currentTimeMillis = j10;
                        }
                    }
                    long j11 = currentTimeMillis;
                    int i23 = i;
                    if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                        this.b0.remove(l);
                        arrayList4.remove(i15);
                        i15--;
                    }
                    i15++;
                    i = i23;
                    currentTimeMillis = j11;
                }
                j2 = currentTimeMillis;
                i3 = i;
                G5();
                if (i16 != 0) {
                    pm.h3(new xa7(this, (byte) 22));
                }
            }
            if (ave.o == i3 && Math.abs(j2 - y5) >= 60) {
                pm.h3(this.F2);
                y5 = j2;
            }
            if (getUserConfig().n0 != null && Math.abs(j2 - z5) >= 60) {
                pm.h3(this.G2);
                z5 = j2;
            }
            if (this.i2 != j8 && getUserConfig().o() && Math.abs(SystemClock.elapsedRealtime() - this.i2) >= 10800000) {
                this.i2 = SystemClock.elapsedRealtime();
                PushListenerController.sendRegistrationToServer(oia.e, oia.f);
            }
            getLocationController().t();
            L(false);
            if (this.D2 <= getConnectionsManager().getCurrentTime() && !this.C2 && getUserConfig().o()) {
                this.C2 = true;
                getConnectionsManager().sendRequest(new ewd((byte) 29), new ja7(this, (byte) 2));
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
                throw new UnsupportedOperationException("Method not decompiled: defpackage.oa7.run():void");
            }
        });
    }

    public final hf7 N0(long j) {
        hf7 hf7Var;
        TLMethod<?> tLMethod;
        if (this.W4 == null) {
            this.W4 = new HashMap();
        }
        boolean p = getUserConfig().p();
        if (this.W4.containsKey(Long.valueOf(j))) {
            hf7Var = (hf7) this.W4.get(Long.valueOf(j));
            if (hf7Var == null || hf7Var.a == p) {
                return hf7Var;
            }
        } else {
            hf7Var = null;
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
        getConnectionsManager().sendRequest(tLMethod, new et6(this, p, j, (byte) 1));
        return hf7Var;
    }

    public final String N1(qqc qqcVar) {
        sod sodVar;
        boolean z;
        bm6 bm6Var = this.Y4;
        if (bm6Var == null || (sodVar = (sod) bm6Var.f(0L)) == null) {
            return null;
        }
        for (int i = 0; i < sodVar.tags.size(); i++) {
            qqc qqcVar2 = sodVar.tags.get(i).reaction;
            Paint paint = q99.T;
            if (qqcVar instanceof vqc) {
                if (qqcVar2 instanceof vqc) {
                    z = TextUtils.equals(((vqc) qqcVar).emoticon, ((vqc) qqcVar2).emoticon);
                }
                z = false;
            } else {
                if ((qqcVar instanceof uqc) && (qqcVar2 instanceof uqc) && ((uqc) qqcVar).document_id == ((uqc) qqcVar2).document_id) {
                    z = true;
                }
                z = false;
            }
            if (z) {
                return sodVar.tags.get(i).title;
            }
        }
        return null;
    }

    public final boolean N2() {
        t8d c2 = c2(getUserConfig().e());
        if (c2 == null) {
            return false;
        }
        return !c2.sponsored_enabled;
    }

    public final void N3(defpackage.s8d r8, defpackage.iqb r9, org.telegram.ui.ActionBar.e r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg7.N3(s8d, iqb, org.telegram.ui.ActionBar.e, int):void");
    }

    public final void N4(zue zueVar, yue yueVar, boolean z, boolean z2) {
        c1d c1dVar;
        if (yueVar != null) {
            c1dVar = yueVar.r;
        } else {
            c1dVar = zueVar.J;
        }
        if (c1dVar != null) {
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLObject.id = c1dVar.id;
            tLObject.access_hash = c1dVar.access_hash;
            tLMethod.theme = tLObject;
            tLMethod.unsave = z2;
            getConnectionsManager().sendRequest(tLMethod, new mf1((byte) 2));
            getConnectionsManager().resumeNetworkMaybe();
        }
        if (!z2) {
            l2(zueVar, yueVar, z);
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
        uv2 contactsController = getContactsController();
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
        Utilities.e.b(new yu2(contactsController, (byte) 4));
        MediaController.x().j();
        vu7 notificationsController = getNotificationsController();
        notificationsController.w.clear();
        notificationsController.x.clear();
        notificationsController.U = false;
        vu7.o0.b(new ju7(notificationsController, (byte) 2));
        hba sendMessagesHelper = getSendMessagesHelper();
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
        sendMessagesHelper.K.r();
        t1a secretChatHelper = getSecretChatHelper();
        secretChatHelper.a.clear();
        secretChatHelper.e.clear();
        secretChatHelper.b.clear();
        secretChatHelper.c.clear();
        secretChatHelper.d.clear();
        secretChatHelper.f.clear();
        secretChatHelper.h.clear();
        secretChatHelper.n = false;
        ih6 locationController = getLocationController();
        locationController.M.clear();
        locationController.N.b();
        locationController.c.b();
        locationController.K.b();
        locationController.d.b();
        ih6.s();
        Utilities.d.b(new ah6(locationController, (byte) 2));
        cw6 mediaDataController = getMediaDataController();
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
            Utilities.e.b(new uj6((byte) 5));
        }
        mediaDataController.e0.clear();
        mediaDataController.r1 = false;
        mediaDataController.q1 = false;
        mediaDataController.m1.clear();
        mediaDataController.n1.clear();
        mediaDataController.o1.clear();
        mediaDataController.p1.clear();
        pm.h3(new rv6(mediaDataController, (byte) 5));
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
            l85.A(cVar.N);
            cVar.K.clear();
            cVar.R.clear();
            WalletEngine2 walletEngine2 = cVar.b;
            if (walletEngine2 != null) {
                walletEngine2.close();
                cVar.b = null;
                cVar.d = null;
            }
            q75 q75Var = cVar.o;
            if (q75Var != null) {
                q75Var.b();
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
            v85 v85Var = cVar.t;
            if (v85Var != null) {
                v85Var.h();
                cVar.t = null;
            }
            pm.r(cVar.I);
            pm.r(cVar.J);
            synchronized (c.class) {
                if (c.U[cVar.a] == cVar) {
                    c.U[cVar.a] = null;
                }
            }
        }
        int i4 = this.currentAccount;
        h85 h85Var = h85.y[i4];
        if (h85Var != null) {
            int i5 = h85Var.a;
            if (h85Var.e >= 0) {
                ConnectionsManager.getInstance(i5).cancelRequest(h85Var.e, true);
                h85Var.e = -1;
            }
            h85Var.b();
            pm.r(h85Var.h);
            pm.r(h85Var.i);
            h85Var.g = -1;
            h85Var.f = null;
            h85Var.r();
            h85Var.m = -1L;
            h85Var.j = 0;
            h85Var.l = false;
            h85Var.b = null;
            h85Var.c = 0L;
            h85Var.d = 0L;
            h85Var.k = 0;
            h85Var.v.clear();
            h85.m(i5).edit().clear().apply();
        }
        h85.m(i4).edit().clear().apply();
        t8b t8bVar = this.j0;
        if (t8bVar != null) {
            t8bVar.p();
        }
        tff tffVar = this.l0;
        if (tffVar != null) {
            tffVar.a();
        }
        Utilities.d.b(new coa(hoa.n(this.currentAccount), (byte) 0));
        this.s3 = false;
        jl3.J4[this.currentAccount] = false;
        this.c4.edit().clear().commit();
        this.e4.edit().putLong("lastGifLoadTime", 0L).putLong("lastStickersLoadTime", 0L).putLong("lastStickersLoadTimeMask", 0L).putLong("lastStickersLoadTimeFavs", 0L).commit();
        zo6.k(this.d4.edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("gifhint"), "reminderhint", "soundHint", "dcDomainName2", "webFileDatacenterId").remove("themehint").remove("showFiltersTooltip").remove("transcribeButtonPressed").commit();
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
        mf7[] mf7VarArr = this.Q;
        mf7VarArr[1] = null;
        mf7VarArr[0] = null;
        this.L0.clear();
        this.O0.clear();
        this.P0 = false;
        this.R0.clear();
        this.Q0 = false;
        this.f4 = false;
        Utilities.d.b(new je7(this, (byte) 11));
        this.s0.clear();
        this.t0.clear();
        this.u0.clear();
        this.C0.clear();
        int i8 = 0;
        while (true) {
            bm6[] bm6VarArr = this.e0;
            if (i8 >= bm6VarArr.length) {
                break;
            }
            bm6 bm6Var = bm6VarArr[i8];
            if (bm6Var != null) {
                bm6Var.b();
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
        this.i2 = 0L;
        this.e2 = true;
        this.L2 = null;
        this.O2 = null;
        this.P2 = null;
        this.N2.clear();
        this.W0.b();
        this.I2 = 0;
        this.J2 = (byte) 0;
        Utilities.d.b(new je7(this, (byte) 12));
        if (this.V1 != null) {
            Utilities.d.a(this.V1);
            this.V1 = null;
        }
        h();
        pm.h3(new je7(this, (byte) 13));
    }

    public final iqb O0(Long l) {
        return (iqb) this.b.get(l);
    }

    public final khd O1(long j) {
        return P1(j, false);
    }

    public final void O3(int i) {
        boolean z;
        ArrayList arrayList;
        s8d f;
        if (i == 1) {
            Context context = a.b;
            int i2 = this.currentAccount;
            long e = getUserConfig().e();
            if (e == 0) {
                Object obj = l85.g;
            } else {
                synchronized (l85.g) {
                    ArrayList o = l85.o(context, e);
                    int size = o.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = o.get(i3);
                        i3++;
                        new l85(i2, context, (String) obj2).C();
                    }
                }
            }
            if (getUserConfig().d && oia.f.length() == 0) {
                ?? tLMethod = new TLMethod();
                tLMethod.other_uids = new ArrayList<>();
                tLMethod.token = oia.f;
                tLMethod.token_type = oia.e;
                for (int i4 = 0; i4 < 4; i4++) {
                    zhf h = zhf.h(i4);
                    if (i4 != this.currentAccount && h.o()) {
                        tLMethod.other_uids.add(Long.valueOf(h.e()));
                    }
                }
                getConnectionsManager().sendRequest(tLMethod, new mf1((byte) 2));
            }
            ewd ewdVar = new ewd((byte) 16);
            ConnectionsManager connectionsManager = getConnectionsManager();
            hoa n = hoa.n(this.currentAccount);
            Utilities.d.b(new pv6(n, n.R.f(), new a27(connectionsManager, ewdVar, (byte) 29), (byte) 25));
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
        sc4.a(sc4.k.e(this.currentAccount, 0, 0, false));
        i9i.a(this.currentAccount);
        ArrayList arrayList2 = (ArrayList) getNotificationCenter().a.get(ws7.J2);
        if (arrayList2 == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(arrayList2.size());
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ss7 ss7Var = (ss7) arrayList2.get(i5);
                if (ss7Var instanceof vs7) {
                    ss7Var = (ss7) ((vs7) ss7Var).b.get();
                }
                if (ss7Var != null) {
                    arrayList.add(ss7Var);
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
        if (zhf.w0 == this.currentAccount) {
            int i7 = 0;
            while (true) {
                if (i7 < 4) {
                    if (zhf.h(i7).o()) {
                        break;
                    }
                    i7++;
                } else {
                    i7 = -1;
                    break;
                }
            }
            if (i7 != -1) {
                zhf.w0 = i7;
                zhf.h(0).u(false);
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null) {
                    launchActivity.K();
                }
            }
        }
        getNotificationCenter().k(ws7.J2, new Object[0]);
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new wh7(messagesStorage, false, (byte) 1));
        O();
        uv2 contactsController = getContactsController();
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
                        if (zhf.h(i9).f() != null) {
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

    public final void O4(defpackage.zue r20, defpackage.yue r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg7.O4(zue, yue):void");
    }

    public final void O5(boolean z, boolean z2) {
        rfd rfdVar = this.w5;
        if (rfdVar != null) {
            rfdVar.open_external_browser = z;
            rfdVar.display_close_button = z2;
            j5(rfdVar);
        }
        ?? tLMethod = new TLMethod();
        tLMethod.open_external_browser = z;
        tLMethod.display_close_button = z2;
        getConnectionsManager().sendRequestTyped(tLMethod, new mc((byte) 0), new mb7(this, (byte) 1));
    }

    public final void P(yf7 yf7Var) {
        TLMethod<?> tLMethod;
        if (yf7Var.b != 0 && yf7Var.c == 0) {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.msg_id = (int) yf7Var.b;
            tLMethod2.peer = n1(yf7Var.a);
            tLMethod2.read_max_id = yf7Var.d;
            getConnectionsManager().sendRequest(tLMethod2, new mf1((byte) 2));
            return;
        }
        boolean B = nth.B(yf7Var.a);
        long j = yf7Var.a;
        if (!B) {
            h4c n1 = n1(j);
            if (yf7Var.c != 0) {
                ?? tLMethod3 = new TLMethod();
                tLMethod3.parent_peer = n1(yf7Var.a);
                tLMethod3.peer = n1(yf7Var.c);
                tLMethod3.max_id = yf7Var.d;
                tLMethod = tLMethod3;
            } else if (n1 instanceof j4c) {
                ?? tLMethod4 = new TLMethod();
                tLMethod4.channel = j1(-yf7Var.a);
                tLMethod4.max_id = yf7Var.d;
                tLMethod = tLMethod4;
            } else {
                ?? tLMethod5 = new TLMethod();
                tLMethod5.peer = n1;
                tLMethod5.max_id = yf7Var.d;
                tLMethod = tLMethod5;
            }
            getConnectionsManager().sendRequest(tLMethod, new ja7(this, (byte) 1));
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
            tLMethod6.max_date = yf7Var.e;
            getConnectionsManager().sendRequest(tLMethod6, new mf1((byte) 2));
        }
    }

    public final lqb P0(long j) {
        return (lqb) this.h1.f(j);
    }

    public final khd P1(long j, boolean z) {
        bm6 bm6Var;
        iqb O0;
        if (z) {
            bm6Var = this.A1;
        } else {
            bm6Var = this.z1;
        }
        bm6 bm6Var2 = bm6Var;
        cg7 cg7Var = (cg7) bm6Var2.f(j);
        if (cg7Var != null) {
            return cg7Var.a;
        }
        if (!z && ((O0 = O0(Long.valueOf(-j))) == null || !gd2.k(O0))) {
            return null;
        }
        ?? obj = new Object();
        bm6Var2.k(j, obj);
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(j);
        tLMethod.for_live_stories = z;
        getConnectionsManager().sendRequest(tLMethod, new yt0(this, bm6Var2, j, (cg7) obj, z));
        return null;
    }

    public final boolean P2(long j) {
        String str = "dialog_bar_vis3" + j;
        SharedPreferences sharedPreferences = this.c4;
        if (sharedPreferences.getInt(str, 0) != 2 || (!zo6.y("dialog_bar_report", j, sharedPreferences, false) && !zo6.y("dialog_bar_block", j, sharedPreferences, false))) {
            return false;
        }
        return true;
    }

    public final boolean P3(long j, boolean z, h4c h4cVar, long j2) {
        h4c h4cVar2;
        NativeByteBuffer nativeByteBuffer;
        long B;
        qub qubVar = (qub) this.W.f(j);
        if (qubVar != null) {
            if (qubVar.pinned == z) {
                return true;
            }
            int i = qubVar.folder_id;
            ArrayList Y0 = Y0(i);
            qubVar.pinned = z;
            if (z) {
                int i2 = 0;
                for (int i3 = 0; i3 < Y0.size(); i3++) {
                    qub qubVar2 = (qub) Y0.get(i3);
                    if (!(qubVar2 instanceof gvb)) {
                        if (!qubVar2.pinned) {
                            if (qubVar2.id != this.x2) {
                                break;
                            }
                        } else {
                            i2 = Math.max(qubVar2.pinnedNum, i2);
                        }
                    }
                }
                qubVar.pinnedNum = i2 + 1;
            } else {
                qubVar.pinnedNum = 0;
            }
            NativeByteBuffer nativeByteBuffer2 = null;
            m5(null);
            if (!z && !Y0.isEmpty() && c50.g(1, Y0) == qubVar && !this.Z1.get(i)) {
                of4.w(1, Y0);
            }
            getNotificationCenter().k(ws7.r, new Object[0]);
            if (!nth.B(j) && j2 != -1) {
                ?? tLMethod = new TLMethod();
                tLMethod.pinned = z;
                if (h4cVar == null) {
                    h4cVar2 = n1(j);
                } else {
                    h4cVar2 = h4cVar;
                }
                if (!(h4cVar2 instanceof p4c)) {
                    ?? tLObject = new TLObject();
                    tLObject.peer = h4cVar2;
                    tLMethod.peer = tLObject;
                    if (j2 == 0) {
                        try {
                            nativeByteBuffer = new NativeByteBuffer(h4cVar2.getObjectSize() + 16);
                        } catch (Exception e) {
                            e = e;
                        }
                        try {
                            nativeByteBuffer.writeInt32(4);
                            nativeByteBuffer.writeInt64(j);
                            nativeByteBuffer.writeBool(z);
                            h4cVar2.serializeToStream(nativeByteBuffer);
                        } catch (Exception e2) {
                            e = e2;
                            nativeByteBuffer2 = nativeByteBuffer;
                            qe4.g(e, true);
                            nativeByteBuffer = nativeByteBuffer2;
                            B = getMessagesStorage().B(nativeByteBuffer);
                            getConnectionsManager().sendRequest(tLMethod, new ma7(this, B, (byte) 10));
                            wi7 messagesStorage = getMessagesStorage();
                            messagesStorage.a.b(new xg7(messagesStorage, qubVar.pinnedNum, j, (byte) 3));
                            return true;
                        }
                        B = getMessagesStorage().B(nativeByteBuffer);
                    } else {
                        B = j2;
                    }
                    getConnectionsManager().sendRequest(tLMethod, new ma7(this, B, (byte) 10));
                }
            }
            wi7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new xg7(messagesStorage2, qubVar.pinnedNum, j, (byte) 3));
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

    public final void Q(Activity activity, iqb iqbVar, e eVar, ni7 ni7Var) {
        bf bfVar;
        ?? tLMethod = new TLMethod();
        tLMethod.channel = k1(iqbVar);
        if (activity != null) {
            bfVar = new bf(3, null, activity);
        } else {
            bfVar = null;
        }
        int sendRequest = getConnectionsManager().sendRequest(tLMethod, new bp0(this, activity, bfVar, ni7Var, eVar, (Object) tLMethod, (byte) 3));
        if (bfVar != null) {
            bfVar.setOnCancelListener(new ad7(this, sendRequest, (byte) 1));
            try {
                bfVar.r(400L);
            } catch (Exception unused) {
            }
        }
    }

    public final int Q0(long j) {
        lqb P0 = w1(this.currentAccount).P0(-j);
        if (P0 != null && (!(P0 instanceof lrb) ? (P0.flags2 & 8192) != 0 : (P0.flags & 1048576) != 0)) {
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
            t8d c2 = c2(j);
            if (c2 != null) {
                return c2.send_paid_messages_stars;
            }
            s8d b2 = b2(Long.valueOf(j));
            if (b2 != null && b2.send_paid_messages_stars > 0) {
                return nth.j(R2(b2.id));
            }
        } else if (i < 0) {
            long j2 = -j;
            iqb O0 = O0(Long.valueOf(j2));
            if (gd2.N(O0)) {
                return 0L;
            }
            if (gd2.p0(O0) && gd2.A(this.currentAccount, O0, 24)) {
                return 0L;
            }
            lqb P0 = P0(j2);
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
        if (j != 0 && !nth.B(j) && j != getUserConfig().e()) {
            String str = "dialog_bar_vis3" + j;
            SharedPreferences sharedPreferences = this.c4;
            if (sharedPreferences.getInt(str, 0) == 2 && zo6.y("dialog_bar_report", j, sharedPreferences, false) && !zo6.y("dialog_bar_replied", j, sharedPreferences, false)) {
                return true;
            }
        }
        return false;
    }

    public final void Q3(iqb iqbVar, s8d s8dVar, int i, boolean z, boolean z2, boolean z3) {
        long j;
        if (iqbVar == null && s8dVar == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        if (iqbVar != null) {
            j = -iqbVar.id;
        } else {
            j = s8dVar.id;
        }
        tLMethod.peer = n1(j);
        tLMethod.id = i;
        tLMethod.unpin = z;
        tLMethod.silent = !z3;
        tLMethod.pm_oneside = z2;
        getConnectionsManager().sendRequest(tLMethod, new ee7(this, i, iqbVar, s8dVar, z));
    }

    public final void Q4(java.io.File r10, defpackage.vue r11, boolean r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg7.Q4(java.io.File, vue, boolean, long):void");
    }

    public final void R(Context context, long j, e eVar, qi7 qi7Var, sa2 sa2Var) {
        bf bfVar;
        ?? tLMethod = new TLMethod();
        tLMethod.chat_id = j;
        if (context != null) {
            bfVar = new bf(3, null, context);
        } else {
            bfVar = null;
        }
        int sendRequest = getConnectionsManager().sendRequest(tLMethod, new zc7(this, context, bfVar, qi7Var, j, sa2Var, eVar, (yce) tLMethod));
        if (bfVar != null) {
            bfVar.setOnCancelListener(new ad7(this, sendRequest, (byte) 0));
            try {
                bfVar.show();
            } catch (Exception unused) {
            }
        }
    }

    public final kf7 R0(long j) {
        LongSparseArray longSparseArray = this.p5;
        kf7 kf7Var = (kf7) longSparseArray.get(j);
        if (kf7Var == null) {
            kf7 kf7Var2 = new kf7(this.currentAccount, j);
            longSparseArray.put(j, kf7Var2);
            return kf7Var2;
        }
        return kf7Var;
    }

    public final dg7 R1(long j) {
        bm6 bm6Var = this.y1;
        dg7 dg7Var = (dg7) bm6Var.f(j);
        if (dg7Var != null && (dg7Var.d || Math.abs(SystemClock.elapsedRealtime() - dg7Var.c) <= 300000)) {
            return dg7Var;
        }
        if (j >= 0 ? !iif.v(b2(Long.valueOf(j))) : !gd2.T(O0(Long.valueOf(-j)))) {
            return null;
        }
        ?? obj = new Object();
        obj.d = true;
        bm6Var.k(j, obj);
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(j);
        getConnectionsManager().sendRequest(tLMethod, new ec7(this, j, (Object) obj, (byte) 0));
        return null;
    }

    public final nrc R2(long j) {
        if (!getUserConfig().p() && getUserConfig().e() != j) {
            nrc nrcVar = (nrc) this.b5.f(j);
            if (nrcVar != null) {
                return nrcVar;
            }
            s8d b2 = b2(Long.valueOf(j));
            if (b2 == null || b2.contact_require_premium || b2.send_paid_messages_stars != 0) {
                t8d c2 = c2(j);
                if (c2 != null) {
                    return iif.q(c2);
                }
                s1(j);
                this.c5.add(Long.valueOf(j));
                xa7 xa7Var = this.d5;
                pm.r(xa7Var);
                pm.i3(xa7Var, 60L);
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

    public final void R4(s8d s8dVar, String str) {
        if (s8dVar == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.bot = u1(s8dVar);
        tLMethod.peer = n1(s8dVar.id);
        tLMethod.start_param = str;
        tLMethod.random_id = Utilities.b.nextLong();
        getConnectionsManager().sendRequest(tLMethod, new ja7(this, (byte) 4));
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
                s8d b2 = b2((Long) arrayList.get(i3));
                if (b2 != null) {
                    tLMethod.users.add(u1(b2));
                }
            }
            return getConnectionsManager().sendRequest(tLMethod, new ub5(this, eVar, tLMethod, (byte) 19), 2);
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
                b2c b2cVar = new b2c((byte) 0);
                tLMethod2.geo_point = b2cVar;
                b2cVar.lat = location.getLatitude();
                tLMethod2.geo_point._long = location.getLongitude();
                tLMethod2.address = str3;
                tLMethod2.flags |= 4;
            }
            return getConnectionsManager().sendRequest(tLMethod2, new ub5(this, eVar, tLMethod2, (byte) 20), 2);
        }
    }

    public final rd6 S0(long j) {
        iqb O0;
        ?? obj = new Object();
        ArrayList arrayList = (ArrayList) this.x.f(j);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                qub qubVar = (qub) arrayList.get(i);
                long j2 = qubVar.id;
                boolean z = true;
                if (j2 < 0 && (O0 = O0(Long.valueOf(-j2))) != null && (O0.forum || (O0.monoforum && gd2.A(this.currentAccount, O0, 24)))) {
                    w1(this.currentAccount).m4.i(O0.id);
                    int i2 = obj.a;
                    int[] iArr = r5f.w;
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
                    int i5 = qubVar.unread_count;
                    obj.a = i4 + i5;
                    obj.b += qubVar.unread_mentions_count;
                    obj.c += qubVar.unread_reactions_count;
                    obj.d += qubVar.unread_poll_votes_count;
                    boolean z3 = obj.e;
                    if (!z3 && i5 > 0) {
                        obj.e = z3 | (!t2(qubVar.id, 0L, null));
                    }
                }
            }
        }
        return obj;
    }

    public final t8b S1() {
        t8b t8bVar = this.j0;
        if (t8bVar != null) {
            return t8bVar;
        }
        synchronized (D5[this.currentAccount]) {
            t8b t8bVar2 = this.j0;
            if (t8bVar2 != null) {
                return t8bVar2;
            }
            t8b t8bVar3 = new t8b(this.currentAccount);
            this.j0 = t8bVar3;
            return t8bVar3;
        }
    }

    public final boolean S3() {
        return this.r4.s3.f;
    }

    public final void S4(final TLMethod tLMethod, final ArrayList arrayList, final gmd gmdVar, final gmd gmdVar2, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final SparseArray sparseArray, final ArrayList arrayList5, final HashMap hashMap, final HashSet hashSet, final Runnable runnable) {
        getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, jxb jxbVar) {
                boolean z = tLObject instanceof wld;
                final ArrayList arrayList6 = arrayList3;
                final ArrayList arrayList7 = arrayList2;
                final gmd gmdVar3 = gmdVar;
                final gmd gmdVar4 = gmdVar2;
                if (z) {
                    arrayList6.addAll(((wld) tLObject).chats);
                } else if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        arrayList7.add((s8d) vector.objects.get(i));
                    }
                } else if (tLObject instanceof ynd) {
                    ynd yndVar = (ynd) tLObject;
                    gmdVar3.dialogs.addAll(yndVar.dialogs);
                    gmdVar3.messages.addAll(yndVar.messages);
                    gmdVar4.dialogs.addAll(yndVar.dialogs);
                    gmdVar4.messages.addAll(yndVar.messages);
                    arrayList7.addAll(yndVar.users);
                    arrayList6.addAll(yndVar.chats);
                }
                ArrayList arrayList8 = arrayList;
                arrayList8.remove(tLMethod);
                if (arrayList8.isEmpty()) {
                    final wi7 messagesStorage = gg7.this.getMessagesStorage();
                    tq3 tq3Var = messagesStorage.a;
                    final ArrayList arrayList9 = arrayList4;
                    final SparseArray sparseArray2 = sparseArray;
                    final ArrayList arrayList10 = arrayList5;
                    final HashMap hashMap2 = hashMap;
                    final HashSet hashSet2 = hashSet;
                    final Runnable runnable2 = runnable;
                    tq3Var.b(new Runnable() {
                        @Override
                        public final void run() {
                            wi7.this.e1(gmdVar3, gmdVar4, arrayList7, arrayList6, arrayList9, sparseArray2, arrayList10, hashMap2, hashSet2, runnable2);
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
            qe4.g(e, true);
            nativeByteBuffer = nativeByteBuffer2;
            return getMessagesStorage().B(nativeByteBuffer);
        }
        return getMessagesStorage().B(nativeByteBuffer);
    }

    public final void T0(yjf yjfVar) {
        if (this.k5 != null && System.currentTimeMillis() - this.j5 < 3600000) {
            if (yjfVar != null) {
                yjfVar.a(this.k5);
                return;
            }
            return;
        }
        ArrayList arrayList = this.i5;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.i5 = arrayList;
        }
        if (yjfVar != null) {
            arrayList.add(yjfVar);
        }
        if (this.h5) {
            return;
        }
        this.h5 = true;
        getConnectionsManager().sendRequest(new ewd((byte) 6), new ja7(this, (byte) 25));
    }

    public final boolean T2(boolean z) {
        ArrayList<scd> arrayList;
        int i;
        rfd rfdVar = this.w5;
        if (rfdVar == null) {
            return false;
        }
        if (z) {
            arrayList = rfdVar.external_exceptions;
        } else {
            arrayList = rfdVar.inapp_exceptions;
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
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.L(new mh7(messagesStorage, 0, j, j2, (byte) 5));
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(j);
        tLMethod.participant = n1(j2);
        getConnectionsManager().sendRequestTyped(tLMethod, new dr0((byte) 0));
    }

    public final qub U0(long j) {
        return (qub) this.W.f(j);
    }

    public final td U1() {
        td tdVar = this.p4;
        if (tdVar == null) {
            td tdVar2 = new td(this.currentAccount);
            this.p4 = tdVar2;
            return tdVar2;
        }
        return tdVar;
    }

    public final boolean U2() {
        rfd rfdVar = this.w5;
        if (rfdVar != null && !rfdVar.open_external_browser) {
            return true;
        }
        return false;
    }

    public final void U3(int r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg7.U3(int, long):void");
    }

    public final boolean U4(final int r17, int r18, final long r19, final long r21, java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg7.U4(int, int, long, long, java.lang.String):boolean");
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

    public final tff V1() {
        tff tffVar = this.l0;
        if (tffVar != null) {
            return tffVar;
        }
        synchronized (D5[this.currentAccount]) {
            tff tffVar2 = this.l0;
            if (tffVar2 != null) {
                return tffVar2;
            }
            tff tffVar3 = new tff(this.currentAccount);
            this.l0 = tffVar3;
            return tffVar3;
        }
    }

    public final boolean V2(String str) {
        boolean i2;
        rfd rfdVar = this.w5;
        if (rfdVar != null && str != null) {
            String L0 = pm.L0(str, false);
            if (L0 == null) {
                L0 = pm.L0("//".concat(str), false);
            }
            if (rfdVar.open_external_browser) {
                i2 = !i2(L0, rfdVar.inapp_exceptions);
            } else {
                i2 = i2(L0, rfdVar.external_exceptions);
            }
            if (!i2) {
                return true;
            }
        }
        return false;
    }

    public final boolean V3(fac facVar) {
        ygc ygcVar;
        if (facVar == null || nth.n(facVar.peer_id) != getUserConfig().e() || (ygcVar = facVar.reactions) == null || !ygcVar.reactions_as_tags || ygcVar.results == null) {
            return false;
        }
        long Y1 = z77.Y1(getUserConfig().e(), facVar);
        boolean z = false;
        for (int i = 0; i < facVar.reactions.results.size(); i++) {
            if (L5(Y1, p99.e(facVar.reactions.results.get(i).reaction), false)) {
                z = true;
            }
        }
        return z;
    }

    public final void V4(int i, long j) {
        ?? tLMethod = new TLMethod();
        tLMethod.boosts = i;
        tLMethod.channel = j1(j);
        getConnectionsManager().sendRequest(tLMethod, new ma7(this, j, (byte) 15));
    }

    public final void W(long r33, int r35, int r36, int r37, boolean r38, defpackage.h4c r39, long r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg7.W(long, int, int, int, boolean, h4c, long):void");
    }

    public final pf7 W0(long j) {
        bm6 bm6Var = this.I4;
        pf7 pf7Var = (pf7) bm6Var.f(j);
        if (pf7Var == null) {
            pf7 pf7Var2 = new pf7(this, j);
            bm6Var.k(j, pf7Var2);
            return pf7Var2;
        }
        return pf7Var;
    }

    public final boolean W2() {
        if (!U2()) {
            rfd rfdVar = this.w5;
            if (rfdVar == null || rfdVar.display_close_button) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void W3(LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2) {
        pm.h3(new dk6(this, longSparseIntArray, longSparseIntArray2, (byte) 28));
    }

    public final void W4(int i, long j) {
        SharedPreferences.Editor edit = this.d4.edit();
        edit.putInt("chatPendingRequests" + j, i).apply();
    }

    public final void X(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, int i, boolean z, int i2) {
        Y(arrayList, arrayList2, encryptedChat, j, z, i2, false, 0L, null, i);
    }

    public final int X0(qub qubVar) {
        if (qubVar == null) {
            return 0;
        }
        int i = qubVar.unread_count;
        iqb O0 = O0(Long.valueOf(-qubVar.id));
        if (O0 != null && (O0.forum || O0.monoforum)) {
            this.m4.i(-qubVar.id);
            return r5f.w[0];
        }
        return i;
    }

    public final void X3(long j, ihd ihdVar) {
        bm6 bm6Var = new bm6(ihdVar.participants.size());
        for (int i = 0; i < ihdVar.participants.size(); i++) {
            TLRPC.ChannelParticipant channelParticipant = ihdVar.participants.get(i);
            bm6Var.k(z77.G1(channelParticipant.peer), channelParticipant);
        }
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new ag6(messagesStorage, j, bm6Var, (byte) 10));
        pm.h3(new q71((Object) this, j, (Object) bm6Var, false, (byte) 5));
    }

    public final void X4(boolean z) {
        bed bedVar = this.k5;
        if (bedVar != null) {
            if (!bedVar.sensitive_can_change) {
                return;
            }
            bedVar.sensitive_enabled = z;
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
        getConnectionsManager().sendRequest(tLMethod, new mf1((byte) 4));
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

    public final void Y2(defpackage.ijd r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg7.Y2(ijd):void");
    }

    public final void Y3(final fmd fmdVar, final ArrayList arrayList, final ArrayList arrayList2, final int i, final int i2, final int i3, final int i4, final boolean z, final boolean z2, final boolean z3) {
        Utilities.d.b(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.pc7.run():void");
            }
        });
    }

    public final void Y4(long j, int i, ArrayList arrayList, int i2, Boolean bool, y82 y82Var, x82 x82Var) {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(-j);
        if (i != 2 && !arrayList.isEmpty()) {
            if (i == 0) {
                tLMethod.available_reactions = new TLObject();
            } else {
                ctb ctbVar = new ctb();
                tLMethod.available_reactions = ctbVar;
                ctbVar.reactions.addAll(arrayList);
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
        getConnectionsManager().sendRequest(tLMethod, new ds2(this, j, tLMethod, x82Var, y82Var, (byte) 1));
        lqb P0 = P0(j);
        if (P0 != null) {
            if (P0 instanceof mqb) {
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
        d8e d8eVar;
        boolean z8;
        NativeByteBuffer nativeByteBuffer4;
        NativeByteBuffer nativeByteBuffer5;
        long B2;
        e2e e2eVar;
        boolean z9;
        NativeByteBuffer nativeByteBuffer6;
        NativeByteBuffer nativeByteBuffer7;
        long B3;
        i8e i8eVar;
        boolean z10;
        NativeByteBuffer nativeByteBuffer8;
        NativeByteBuffer nativeByteBuffer9;
        boolean z11;
        long B4;
        m8e m8eVar;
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
                if (j6 != 0 && nth.y(j6)) {
                    iqb O0 = O0(Long.valueOf(-j6));
                    if (gd2.T(O0)) {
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
                        c69 f = c69.f(this.currentAccount);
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
                                    b69 b69Var = (b69) arrayList5.get(i7);
                                    c2 = c3;
                                    if (b69Var.h.contains(num2)) {
                                        b69Var.h.remove(num2);
                                        if (b69Var.a() <= 0) {
                                            arrayList5.remove(b69Var);
                                        }
                                        ws7.f(f.a).k(ws7.H1, new Object[0]);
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
                                z77 z77Var = (z77) this.a0.get(((Integer) arrayList.get(i8)).intValue());
                                if (z77Var != null) {
                                    z77Var.Z = true;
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
                        ws7 notificationCenter = getNotificationCenter();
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
                        notificationCenter.k(ws7.v, objArr);
                    }
                }
                j3 = j4;
                ws7 notificationCenter2 = getNotificationCenter();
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
                notificationCenter2.k(ws7.v, objArr2);
            } else {
                i4 = i2;
                b = 3;
                if (tLMethod instanceof e2e) {
                    j3 = ((e2e) tLMethod).channel.channel_id;
                } else {
                    j3 = 0;
                }
                arrayList3 = null;
            }
            if (!z2) {
                if (z4) {
                    if (tLMethod instanceof m8e) {
                        m8eVar = (m8e) tLMethod;
                        B4 = j2;
                        b2 = 1;
                    } else {
                        m8e m8eVar2 = new m8e();
                        m8eVar2.id = arrayList3;
                        m8eVar2.peer = n1(j6);
                        try {
                            nativeByteBuffer9 = new NativeByteBuffer(m8eVar2.getObjectSize() + 12);
                        } catch (Exception e) {
                            e = e;
                            z10 = true;
                            nativeByteBuffer8 = null;
                        }
                        try {
                            nativeByteBuffer9.writeInt32(24);
                            nativeByteBuffer9.writeInt64(j6);
                            m8eVar2.serializeToStream(nativeByteBuffer9);
                            z11 = true;
                        } catch (Exception e2) {
                            e = e2;
                            nativeByteBuffer8 = nativeByteBuffer9;
                            z10 = true;
                            qe4.g(e, z10);
                            nativeByteBuffer9 = nativeByteBuffer8;
                            z11 = z10;
                            B4 = getMessagesStorage().B(nativeByteBuffer9);
                            m8eVar = m8eVar2;
                            b2 = z11;
                            getConnectionsManager().sendRequest(m8eVar, new ma7(this, B4, b2));
                        }
                        B4 = getMessagesStorage().B(nativeByteBuffer9);
                        m8eVar = m8eVar2;
                        b2 = z11;
                    }
                    getConnectionsManager().sendRequest(m8eVar, new ma7(this, B4, b2));
                } else if (z6) {
                    if (tLMethod instanceof i8e) {
                        i8eVar = (i8e) tLMethod;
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
                                qe4.g(e, z9);
                                nativeByteBuffer7 = nativeByteBuffer6;
                                B3 = getMessagesStorage().B(nativeByteBuffer7);
                                i8eVar = tLMethod2;
                                getConnectionsManager().sendRequest(i8eVar, new ma7(this, B3, (byte) 2));
                            }
                        } catch (Exception e4) {
                            e = e4;
                            z9 = true;
                            nativeByteBuffer6 = null;
                        }
                        B3 = getMessagesStorage().B(nativeByteBuffer7);
                        i8eVar = tLMethod2;
                    }
                    getConnectionsManager().sendRequest(i8eVar, new ma7(this, B3, (byte) 2));
                } else if (j3 != 0) {
                    if (tLMethod != null) {
                        e2eVar = (e2e) tLMethod;
                        B2 = j2;
                    } else {
                        e2e e2eVar2 = new e2e();
                        e2eVar2.id = arrayList3;
                        e2eVar2.channel = j1(j3);
                        try {
                            nativeByteBuffer5 = new NativeByteBuffer(e2eVar2.getObjectSize() + 12);
                        } catch (Exception e5) {
                            e = e5;
                            z8 = true;
                            nativeByteBuffer4 = null;
                        }
                        try {
                            nativeByteBuffer5.writeInt32(24);
                            nativeByteBuffer5.writeInt64(j6);
                            e2eVar2.serializeToStream(nativeByteBuffer5);
                        } catch (Exception e6) {
                            e = e6;
                            nativeByteBuffer4 = nativeByteBuffer5;
                            z8 = true;
                            qe4.g(e, z8);
                            nativeByteBuffer5 = nativeByteBuffer4;
                            B2 = getMessagesStorage().B(nativeByteBuffer5);
                            e2eVar = e2eVar2;
                            getConnectionsManager().sendRequest(e2eVar, new db7(this, j3, B2, (byte) 0));
                        }
                        B2 = getMessagesStorage().B(nativeByteBuffer5);
                        e2eVar = e2eVar2;
                    }
                    getConnectionsManager().sendRequest(e2eVar, new db7(this, j3, B2, (byte) 0));
                } else {
                    if (arrayList2 != null && encryptedChat != null && !arrayList2.isEmpty()) {
                        nativeByteBuffer = null;
                        getSecretChatHelper().t(encryptedChat, arrayList2, null);
                    } else {
                        nativeByteBuffer = null;
                    }
                    if (tLMethod instanceof d8e) {
                        d8eVar = (d8e) tLMethod;
                        B = j2;
                    } else {
                        d8e d8eVar2 = new d8e();
                        d8eVar2.id = arrayList3;
                        d8eVar2.revoke = z;
                        try {
                            nativeByteBuffer3 = new NativeByteBuffer(d8eVar2.getObjectSize() + 12);
                            try {
                                nativeByteBuffer3.writeInt32(24);
                                nativeByteBuffer3.writeInt64(j6);
                                d8eVar2.serializeToStream(nativeByteBuffer3);
                            } catch (Exception e7) {
                                e = e7;
                                nativeByteBuffer2 = nativeByteBuffer3;
                                qe4.g(e, true);
                                nativeByteBuffer3 = nativeByteBuffer2;
                                B = getMessagesStorage().B(nativeByteBuffer3);
                                d8eVar = d8eVar2;
                                getConnectionsManager().sendRequest(d8eVar, new ma7(this, B, b));
                            }
                        } catch (Exception e8) {
                            e = e8;
                            nativeByteBuffer2 = nativeByteBuffer;
                        }
                        B = getMessagesStorage().B(nativeByteBuffer3);
                        d8eVar = d8eVar2;
                    }
                    getConnectionsManager().sendRequest(d8eVar, new ma7(this, B, b));
                }
            }
        }
    }

    public final void Z0() {
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.K();
        int i = messagesStorage.r;
        wi7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.K();
        int i2 = messagesStorage2.n;
        wi7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.K();
        a1(i, i2, messagesStorage3.s, false);
    }

    public final void Z3(final defpackage.pnd r50, final int r51, long r52, final long r54, final int r56, final int r57, final int r58, final boolean r59, final int r60, final int r61, final int r62, final int r63, final int r64, final int r65, final boolean r66, final int r67, long r68, final int r70, final boolean r71, final int r72, final boolean r73, final boolean r74, final defpackage.uze r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg7.Z3(pnd, int, long, long, int, int, int, boolean, int, int, int, int, int, int, boolean, int, long, int, boolean, int, boolean, boolean, uze):void");
    }

    public final void Z4(long j, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar) {
        if (tL_chatBannedRights == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(-j);
        tLMethod.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequestTypedAndProcessUpdates(tLMethod, new mc((byte) 0), new de7(this, j, eVar, (r8e) tLMethod, z));
    }

    public final void a(long j, boolean z) {
        qub qubVar = (qub) this.W.f(j);
        if (qubVar == null) {
            return;
        }
        if (z) {
            this.A0.k(j, qubVar);
        } else {
            this.z0.k(j, qubVar);
            this.y.remove(qubVar);
            m5(null);
        }
        getNotificationCenter().k(ws7.r, Boolean.TRUE);
    }

    public final void a0(long j, long j2, ArrayList arrayList) {
        getMessagesStorage().a.b(new ab7(this, arrayList, j2, j));
    }

    public final void a1(int i, int i2, int i3, boolean z) {
        if (!hoa.n(this.currentAccount).a) {
            p4(oia.e, oia.f);
            wi7 messagesStorage = getMessagesStorage();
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
                if (n21.a) {
                    StringBuilder p = os2.p("start getDifference with date = ", i2, " pts = ", i, " qts = ");
                    p.append(i3);
                    qe4.b(p.toString());
                    qe4.b("getDifference: isUpdating = true");
                }
                getConnectionsManager().setIsUpdating(true);
                getConnectionsManager().sendRequest(tLMethod, new mr6(this, i2, i3, (byte) 1));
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

    public final void a3(int r61, java.util.ArrayList r62, java.util.ArrayList r63, java.util.ArrayList r64, java.util.ArrayList r65, defpackage.bm6 r66, int r67, org.telegram.messenger.support.LongSparseIntArray r68, defpackage.bm6 r69, defpackage.bm6 r70, java.util.ArrayList r71, defpackage.bm6 r72, defpackage.bm6 r73, defpackage.hm2 r74, defpackage.bm6 r75, boolean r76, java.util.ArrayList r77, java.util.ArrayList r78, defpackage.bm6 r79, defpackage.bm6 r80, defpackage.bm6 r81, java.util.ArrayList r82) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg7.a3(int, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, bm6, int, org.telegram.messenger.support.LongSparseIntArray, bm6, bm6, java.util.ArrayList, bm6, bm6, hm2, bm6, boolean, java.util.ArrayList, java.util.ArrayList, bm6, bm6, bm6, java.util.ArrayList):void");
    }

    public final void a4(int i, int i2, long j) {
        if (n21.a) {
            qp8.r(j, os2.p("processNewChannelDifferenceParams pts = ", i, " pts_count = ", i2, " channeldId = "));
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
            if (n21.a) {
                qe4.b("APPLY CHANNEL PTS");
            }
            longSparseIntArray.put(j, i);
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new xg7(messagesStorage, i, j, (byte) 5));
        } else if (i3 != i) {
            LongSparseLongArray longSparseLongArray = this.T0;
            long j2 = longSparseLongArray.get(j);
            if (!((Boolean) this.V0.g(j, Boolean.FALSE)).booleanValue() && j2 != 0 && Math.abs(System.currentTimeMillis() - j2) > 1500) {
                K0(j);
                return;
            }
            if (n21.a) {
                qe4.b("ADD CHANNEL UPDATE TO QUEUE pts = " + i + " pts_count = " + i2);
            }
            if (j2 == 0) {
                longSparseLongArray.put(j, System.currentTimeMillis());
            }
            g8d g8dVar = new g8d();
            g8dVar.pts = i;
            g8dVar.pts_count = i2;
            g8dVar.chat_id = j;
            bm6 bm6Var = this.S0;
            ArrayList arrayList = (ArrayList) bm6Var.f(j);
            if (arrayList == null) {
                arrayList = zo6.s(bm6Var, j);
            }
            arrayList.add(g8dVar);
        }
    }

    public final void a5(int i, long j) {
        t8d t8dVar;
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(j);
        tLMethod.period = i;
        getConnectionsManager().sendRequest(tLMethod, new ja7(this, (byte) 7));
        qub qubVar = (qub) getMessagesController().W.f(j);
        if (qubVar != null) {
            qubVar.ttl_period = i;
        }
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new xg7(messagesStorage, i, j, (byte) 1));
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        lqb lqbVar = null;
        if (i2 > 0) {
            t8dVar = c2(j);
            if (t8dVar != null) {
                t8dVar.ttl_period = i;
                t8dVar.flags |= 16384;
            }
        } else {
            lqb P0 = P0(-j);
            if (P0 != null) {
                P0.ttl_period = i;
                boolean z = P0 instanceof mqb;
                int i3 = P0.flags;
                if (z) {
                    P0.flags = i3 | 16777216;
                } else {
                    P0.flags = i3 | 16384;
                }
            }
            lqbVar = P0;
            t8dVar = null;
        }
        if (lqbVar != null) {
            ws7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(ws7.V, lqbVar, 0, bool, bool);
        } else if (t8dVar != null) {
            getNotificationCenter().k(ws7.G0, Long.valueOf(j), t8dVar);
        }
    }

    public final int b(int i, int i2, long j) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Long.valueOf(j));
        return c(arrayList, i, i2, null, 0L);
    }

    public final void b0(long j, long j2, int i, int i2, boolean z, zn1 zn1Var) {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(j);
        tLMethod.flags = 12;
        tLMethod.min_date = i;
        tLMethod.max_date = i2;
        tLMethod.revoke = z;
        getConnectionsManager().sendRequest(tLMethod, new td7(this, j, i, i2, j2, z, zn1Var));
    }

    public final alb b1(long j) {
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

    public final s8d b2(Long l) {
        if (l.longValue() == 0) {
            return zhf.h(this.currentAccount).f();
        }
        return (s8d) this.d.get(l);
    }

    public final int b3(final long j, final long j2, final boolean z, boolean z2, final rjf rjfVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.community = j1(j2);
        tLMethod.peer = n1(j);
        tLMethod.deleted = z;
        tLMethod.visible = !z2;
        tLMethod.hidden = z2;
        return getConnectionsManager().sendRequestTyped(tLMethod, new mc((byte) 0), new rjf() {
            @Override
            public final void a(Object obj, Object obj2) {
                iqb O0;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                jxb jxbVar = (jxb) obj2;
                gg7 gg7Var = gg7.this;
                long j3 = j;
                rjf rjfVar2 = rjfVar;
                if (jxbVar != null && TextUtils.equals("CHANNEL_ALREADY_LINKED", jxbVar.text) && (O0 = gg7Var.O0(Long.valueOf(-j3))) != null) {
                    gg7Var.b3(j3, O0.linked_community_id, true, false, rjfVar2);
                    return;
                }
                boolean d = loa.d(flb.boolTrue, tLEnumObject);
                long j4 = j2;
                if (d) {
                    long j5 = 0;
                    int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                    boolean z3 = z;
                    if (i > 0) {
                        s8d b2 = gg7Var.b2(Long.valueOf(j3));
                        if (b2 != null) {
                            if (!z3) {
                                j5 = j4;
                            }
                            b2.linked_community_id = j5;
                            b2.flags2 = o3h.b(b2.flags2, 2097152, !z3);
                        }
                    } else {
                        iqb O02 = gg7Var.O0(Long.valueOf(-j3));
                        if (O02 != null) {
                            if (!z3) {
                                j5 = j4;
                            }
                            O02.linked_community_id = j5;
                            O02.flags2 = o3h.b(O02.flags2, 1048576, !z3);
                        }
                    }
                }
                gg7Var.h3(0, j4, true);
                rjfVar2.a(tLEnumObject, jxbVar);
            }
        });
    }

    public final void b4(int i, int i2, int i3) {
        if (n21.a) {
            c50.q(i3, os2.p("processNewDifferenceParams seq = -1 pts = ", i, " date = ", i2, " pts_count = "));
        }
        if (i != -1) {
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.K();
            if (messagesStorage.r + i3 == i) {
                if (n21.a) {
                    qe4.b("APPLY PTS");
                }
                getMessagesStorage().P1(i);
                wi7 messagesStorage2 = getMessagesStorage();
                wi7 messagesStorage3 = getMessagesStorage();
                messagesStorage3.K();
                int i4 = messagesStorage3.w;
                wi7 messagesStorage4 = getMessagesStorage();
                messagesStorage4.K();
                int i5 = messagesStorage4.r;
                wi7 messagesStorage5 = getMessagesStorage();
                messagesStorage5.K();
                int i6 = messagesStorage5.n;
                wi7 messagesStorage6 = getMessagesStorage();
                messagesStorage6.K();
                messagesStorage2.G1(i4, i5, i6, messagesStorage6.s);
                return;
            }
            wi7 messagesStorage7 = getMessagesStorage();
            messagesStorage7.K();
            if (messagesStorage7.r != i) {
                if (!this.d2 && this.e1 != 0 && Math.abs(System.currentTimeMillis() - this.e1) > 1500) {
                    Z0();
                    return;
                }
                if (n21.a) {
                    qe4.b("ADD UPDATE TO QUEUE pts = " + i + " pts_count = " + i3);
                }
                if (this.e1 == 0) {
                    this.e1 = System.currentTimeMillis();
                }
                g8d g8dVar = new g8d();
                g8dVar.pts = i;
                g8dVar.pts_count = i3;
                this.b1.add(g8dVar);
            }
        }
    }

    public final void b5(mf7 mf7Var, boolean z) {
        if (mf7Var != null) {
            Integer valueOf = Integer.valueOf(mf7Var.a);
            HashSet hashSet = this.u4;
            if (z != hashSet.contains(valueOf)) {
                int i = mf7Var.a;
                if (z) {
                    hashSet.add(Integer.valueOf(i));
                } else {
                    hashSet.remove(Integer.valueOf(i));
                }
                P4();
                m5(null);
                getNotificationCenter().k(ws7.Q2, Integer.valueOf(mf7Var.a));
            }
        }
    }

    public final int c(java.util.ArrayList r24, int r25, int r26, java.util.ArrayList r27, long r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg7.c(java.util.ArrayList, int, int, java.util.ArrayList, long):int");
    }

    public final void c0(int i, int i2, long j, long j2) {
        getMessagesStorage().a.b(new zb7(this, j, j2, i, i2, (byte) 0));
    }

    public final TLRPC.EncryptedChat c1(Integer num) {
        return (TLRPC.EncryptedChat) this.c.get(num);
    }

    public final t8d c2(long j) {
        return (t8d) this.g1.f(j);
    }

    public final void c3(boolean z) {
        pm.r(this.F4);
        df7 df7Var = this.R2;
        if (z) {
            df7Var.d(this.currentAccount, 0);
        }
        df7Var.c(this.currentAccount, 0, new ae7(this, (byte) 1));
    }

    public final boolean c4(java.util.ArrayList r100, final java.util.ArrayList r101, final java.util.ArrayList r102, boolean r103, final int r104) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg7.c4(java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, boolean, int):boolean");
    }

    public final void c5(long j, long j2) {
        this.d4.edit().putLong(zo6.n(j, "forumlasttopic"), j2).apply();
    }

    public final void d(int i, qub qubVar) {
        int i2;
        if (H2(qubVar.id)) {
            return;
        }
        if (qubVar instanceof gvb) {
            i2 = 0;
        } else {
            i2 = qubVar.folder_id;
        }
        SparseArray sparseArray = this.w;
        ArrayList arrayList = (ArrayList) sparseArray.get(i2);
        if (arrayList == null) {
            arrayList = new ArrayList();
            sparseArray.put(i2, arrayList);
        }
        if (i == -1) {
            arrayList.add(qubVar);
        } else if (i == -2) {
            if (!arrayList.isEmpty() && (arrayList.get(0) instanceof gvb)) {
                arrayList.add(1, qubVar);
            } else {
                arrayList.add(0, qubVar);
            }
        } else {
            arrayList.add(i, qubVar);
        }
    }

    public final void d0(final long j, h4c h4cVar, boolean z, final gg1 gg1Var) {
        final boolean z2;
        TLMethod<?> tLMethod;
        iqb O0 = O0(Long.valueOf(j));
        if ((h4cVar instanceof r4c) && iif.D(getMessagesController().b2(Long.valueOf(h4cVar.user_id)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        final boolean T = gd2.T(O0);
        if (T) {
            if (z2) {
                boolean z3 = O0.creator;
                ?? tLMethod2 = new TLMethod();
                tLMethod2.channel = k1(O0);
                tLMethod = tLMethod2;
            } else {
                ?? tLMethod3 = new TLMethod();
                tLMethod3.channel = k1(O0);
                tLMethod3.participant = h4cVar;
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
            tLMethod4.user_id = t1(h4cVar);
            tLMethod4.revoke_history = true;
            tLMethod = tLMethod4;
        }
        if (z2) {
            V(0, -j, z);
        }
        getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, jxb jxbVar) {
                if (jxbVar == null) {
                    gg7 gg7Var = gg7.this;
                    gg7Var.d4((g8d) tLObject, false);
                    if (T && !z2) {
                        pm.i3(new ce7(gg7Var, j, (byte) 22), 1000L);
                    }
                    gg1 gg1Var2 = gg1Var;
                    if (gg1Var2 != null) {
                        pm.h3(gg1Var2);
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
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.a.b(new dd7(messagesStorage, i, arrayList, countDownLatch, (byte) 26));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        if (arrayList.size() == 2) {
            TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) arrayList.get(0);
            k4(encryptedChat2, false);
            n4((s8d) arrayList.get(1), true, false);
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
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new yh7(messagesStorage, j, (byte) 6));
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.channel = j1(j);
        tLMethod.limit = 100;
        tLMethod.filter = new dqb((byte) 0);
        getConnectionsManager().sendRequest(tLMethod, new ma7(this, j, (byte) 0));
    }

    public final void d4(defpackage.g8d r36, boolean r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg7.d4(g8d, boolean):void");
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
                        ((z77) sparseArray.valueAt(i)).v0 = false;
                    }
                }
            }
        }
        Utilities.d.b(new vm1(this, z, z2, j, (byte) 3));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        z77 z77Var;
        zue zueVar;
        k1c k1cVar;
        yue yueVar;
        k1c k1cVar2;
        c1d c1dVar;
        Object obj;
        gg7 gg7Var = this;
        int i3 = ws7.W1;
        HashMap hashMap = gg7Var.N2;
        dlb dlbVar = null;
        if (i == i3) {
            String str = (String) objArr[0];
            k1c k1cVar3 = (k1c) objArr[1];
            String str2 = gg7Var.L2;
            if (str2 != null && str2.equals(str)) {
                ?? tLMethod = new TLMethod();
                tLMethod.file = k1cVar3;
                tLMethod.flags |= 1;
                gg7Var.getConnectionsManager().sendRequest(tLMethod, new ja7(gg7Var, (byte) 5));
            } else {
                String str3 = gg7Var.O2;
                if (str3 != null && str3.equals(str)) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.file = k1cVar3;
                    tLMethod2.mime_type = "image/jpeg";
                    vue vueVar = gg7Var.P2;
                    String str4 = gg7Var.O2;
                    ?? tLObject = new TLObject();
                    tLObject.blur = vueVar.i;
                    tLObject.motion = vueVar.j;
                    tLMethod2.settings = tLObject;
                    vue vueVar2 = gg7Var.P2;
                    vueVar2.r = 1.0f;
                    vueVar2.s = new ArrayList();
                    gg7Var.P2.s.add(Integer.valueOf(gg7Var.getConnectionsManager().sendRequest(tLMethod2, new gv0((Object) gg7Var, (Object) vueVar, (Object) tLObject, str4, (byte) 10))));
                } else {
                    Object obj2 = hashMap.get(str);
                    if (obj2 instanceof zue) {
                        zueVar = (zue) obj2;
                        if (str.equals(zueVar.L)) {
                            zueVar.N = k1cVar3;
                            zueVar.L = null;
                        } else if (str.equals(zueVar.M)) {
                            zueVar.O = k1cVar3;
                            zueVar.M = null;
                        }
                        k1cVar = zueVar.N;
                        k1cVar2 = zueVar.O;
                        yueVar = null;
                    } else if (obj2 instanceof yue) {
                        yue yueVar2 = (yue) obj2;
                        if (str.equals(yueVar2.u)) {
                            yueVar2.w = k1cVar3;
                            yueVar2.u = null;
                        } else if (str.equals(yueVar2.v)) {
                            yueVar2.x = k1cVar3;
                            yueVar2.v = null;
                        }
                        zue zueVar2 = yueVar2.b;
                        k1c k1cVar4 = yueVar2.w;
                        k1cVar2 = yueVar2.x;
                        yueVar = yueVar2;
                        zueVar = zueVar2;
                        k1cVar = k1cVar4;
                    } else {
                        zueVar = null;
                        k1cVar = null;
                        yueVar = null;
                        k1cVar2 = null;
                    }
                    hashMap.remove(str);
                    if (k1cVar2 != null && k1cVar != null) {
                        new File(str);
                        ?? tLMethod3 = new TLMethod();
                        tLMethod3.mime_type = "application/x-tgtheme-android";
                        tLMethod3.file_name = "theme.attheme";
                        tLMethod3.file = k1cVar2;
                        k1cVar2.name = "theme.attheme";
                        tLMethod3.thumb = k1cVar;
                        k1cVar.name = "theme-preview.jpg";
                        if (yueVar != null) {
                            yueVar.x = null;
                            yueVar.w = null;
                            c1dVar = yueVar.r;
                            ?? tLObject2 = new TLObject();
                            tLObject2.message_colors = new ArrayList<>();
                            String str5 = zueVar.a;
                            int i4 = ave.a;
                            if ("Blue".equals(str5)) {
                                dlbVar = dlb.baseThemeClassic;
                            } else if ("Day".equals(str5)) {
                                dlbVar = dlb.baseThemeDay;
                            } else if ("Dark Blue".equals(str5)) {
                                dlbVar = dlb.baseThemeTinted;
                            } else if ("Arctic Blue".equals(str5)) {
                                dlbVar = dlb.baseThemeArctic;
                            } else if ("Night".equals(str5)) {
                                dlbVar = dlb.baseThemeNight;
                            }
                            tLObject2.base_theme = dlbVar;
                            tLObject2.accent_color = yueVar.c;
                            int i5 = yueVar.d;
                            if (i5 != 0) {
                                tLObject2.flags |= 8;
                                tLObject2.outbox_accent_color = i5;
                            }
                            int i6 = yueVar.e;
                            if (i6 != 0) {
                                tLObject2.message_colors.add(Integer.valueOf(i6));
                                tLObject2.flags |= 1;
                                int i7 = yueVar.f;
                                if (i7 != 0) {
                                    tLObject2.message_colors.add(Integer.valueOf(i7));
                                    int i8 = yueVar.g;
                                    if (i8 != 0) {
                                        tLObject2.message_colors.add(Integer.valueOf(i8));
                                        int i9 = yueVar.h;
                                        if (i9 != 0) {
                                            tLObject2.message_colors.add(Integer.valueOf(i9));
                                        }
                                    }
                                }
                                tLObject2.message_colors_animated = yueVar.i;
                            }
                            tLObject2.flags |= 2;
                            tLObject2.wallpaper_settings = new TLObject();
                            if (!TextUtils.isEmpty(yueVar.o)) {
                                ?? tLObject3 = new TLObject();
                                tLObject3.slug = yueVar.o;
                                tLObject2.wallpaper = tLObject3;
                                jbd jbdVar = tLObject2.wallpaper_settings;
                                jbdVar.intensity = (int) (yueVar.p * 100.0f);
                                jbdVar.flags |= 8;
                            } else {
                                ?? tLObject4 = new TLObject();
                                tLObject4.id = 0L;
                                tLObject2.wallpaper = tLObject4;
                            }
                            jbd jbdVar2 = tLObject2.wallpaper_settings;
                            jbdVar2.motion = yueVar.q;
                            long j = yueVar.j;
                            if (j != 0) {
                                jbdVar2.background_color = (int) j;
                                jbdVar2.flags |= 1;
                            }
                            long j2 = yueVar.k;
                            if (j2 != 0) {
                                jbdVar2.second_background_color = (int) j2;
                                jbdVar2.flags |= 16;
                                jbdVar2.rotation = pm.u1(yueVar.n, true);
                            }
                            long j3 = yueVar.l;
                            if (j3 != 0) {
                                jbd jbdVar3 = tLObject2.wallpaper_settings;
                                jbdVar3.third_background_color = (int) j3;
                                jbdVar3.flags |= 32;
                            }
                            long j4 = yueVar.m;
                            if (j4 != 0) {
                                jbd jbdVar4 = tLObject2.wallpaper_settings;
                                jbdVar4.fourth_background_color = (int) j4;
                                jbdVar4.flags |= 64;
                            }
                            obj = tLObject2;
                        } else {
                            zueVar.O = null;
                            zueVar.N = null;
                            c1dVar = zueVar.J;
                            obj = null;
                        }
                        zue zueVar3 = zueVar;
                        gg7Var = this;
                        getConnectionsManager().sendRequest(tLMethod3, new zo0(gg7Var, (Object) c1dVar, (Object) zueVar3, obj, (Object) yueVar, (byte) 9));
                    }
                }
                gg7Var = this;
            }
        } else if (i == ws7.X1) {
            String str6 = (String) objArr[0];
            String str7 = gg7Var.L2;
            if (str7 != null && str7.equals(str6)) {
                gg7Var.L2 = null;
            } else {
                String str8 = gg7Var.O2;
                if (str8 != null && str8.equals(str6)) {
                    gg7Var.O2 = null;
                    gg7Var.P2 = null;
                } else {
                    Object remove = hashMap.remove(str6);
                    boolean z = remove instanceof zue;
                    int i10 = ws7.O2;
                    if (z) {
                        zue zueVar4 = (zue) remove;
                        zueVar4.O = null;
                        zueVar4.N = null;
                        gg7Var.getNotificationCenter().k(i10, zueVar4, 0);
                    } else if (remove instanceof yue) {
                        yue yueVar3 = (yue) remove;
                        yueVar3.u = null;
                        gg7Var.getNotificationCenter().k(i10, yueVar3.b, yueVar3);
                    }
                }
            }
        }
        if (i == ws7.Y1) {
            String str9 = (String) objArr[0];
            String str10 = gg7Var.O2;
            if (str10 != null && str10.equals(str9)) {
                gg7Var.P2.r = ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue());
                return;
            }
            return;
        }
        int i11 = ws7.J;
        SparseArray sparseArray = gg7Var.a0;
        if (i == i11) {
            if (!((Boolean) objArr[6]).booleanValue()) {
                Integer num = (Integer) objArr[0];
                Integer num2 = (Integer) objArr[1];
                Long l = (Long) objArr[3];
                ArrayList arrayList = (ArrayList) gg7Var.X.f(l.longValue());
                for (int i12 = 0; arrayList != null && i12 < arrayList.size(); i12++) {
                    z77 z77Var2 = (z77) arrayList.get(i12);
                    if (z77Var2 != null && (z77Var2.j1() == num.intValue() || z77Var2.k.local_id == num.intValue())) {
                        z77Var2.k.id = num2.intValue();
                        z77Var2.k.send_state = 0;
                    }
                    z77 z77Var3 = (z77) sparseArray.get(num.intValue());
                    if (z77Var3 != null) {
                        sparseArray.remove(num.intValue());
                        sparseArray.put(num2.intValue(), z77Var3);
                    }
                }
                qub qubVar = (qub) gg7Var.W.f(l.longValue());
                if (qubVar != null && qubVar.top_message == num.intValue()) {
                    qubVar.top_message = num2.intValue();
                    gg7Var.getNotificationCenter().k(ws7.r, new Object[0]);
                }
                if (nth.y(l.longValue())) {
                    lqb lqbVar = (lqb) gg7Var.h1.f(-l.longValue());
                    iqb O0 = gg7Var.O0(Long.valueOf(-l.longValue()));
                    if (O0 != null && !gd2.N(O0) && !z77.t3(num2.intValue()) && lqbVar != null && lqbVar.slowmode_seconds != 0) {
                        lqbVar.slowmode_next_send_date = gg7Var.getConnectionsManager().getCurrentTime() + lqbVar.slowmode_seconds;
                        lqbVar.flags |= 262144;
                        gg7Var.getMessagesStorage().U1(lqbVar, false);
                    }
                }
            }
        } else if (i == ws7.n0) {
            fac facVar = (fac) objArr[0];
            if (facVar.peer_id.channel_id == 0 && (z77Var = (z77) sparseArray.get(facVar.id)) != null) {
                z77Var.k.media = z77.s1(facVar);
                if (z77.s1(facVar).ttl_seconds != 0) {
                    if ((z77.s1(facVar).photo instanceof TLRPC.TL_photoEmpty) || (z77.s1(facVar).document instanceof TLRPC.TL_documentEmpty)) {
                        z77Var.b6();
                        gg7Var.getNotificationCenter().k(ws7.h0, new Object[0]);
                    }
                }
            }
        } else if (i == ws7.o5) {
            gg7Var.c3(false);
            gg7Var.getContactsController().J(true);
            if ((gg7Var.W3 && !gg7Var.getUserConfig().p()) || gg7Var.getUserConfig().p()) {
                gg7Var.getNotificationCenter().k(ws7.s3, new Object[0]);
            }
        }
    }

    public final void e(z77 z77Var, b1d b1dVar) {
        z77 z77Var2 = z77Var;
        if (z77Var2 != null && z77Var2.k != null) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(z77Var2);
            hba sendMessagesHelper = getSendMessagesHelper();
            long E0 = z77.E0(z77Var2.k);
            boolean z = !z77.z3(z77Var2.k);
            fac facVar = z77Var2.k;
            if (facVar.suggested_post == null) {
                z77Var2 = null;
            }
            sendMessagesHelper.p0(arrayList, E0, z, false, true, 0, 0, z77Var2, -1, 0L, nth.n(facVar.saved_peer_id), ha7.b(b1dVar));
        }
    }

    public final void e0(long j, s8d s8dVar) {
        f0(j, s8dVar, null, false, false);
    }

    public final String e1(long j) {
        if (j > 0) {
            s8d b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                return uv2.m(0, b2.first_name, b2.last_name);
            }
            return null;
        }
        iqb O0 = O0(Long.valueOf(-j));
        if (O0 != null) {
            return O0.title;
        }
        return null;
    }

    public final yq e2() {
        yq yqVar = this.Q2;
        if (yqVar == null) {
            yq yqVar2 = new yq(this.currentAccount, (byte) 20);
            this.Q2 = yqVar2;
            return yqVar2;
        }
        return yqVar;
    }

    public final void e3(Long l, c14 c14Var, int i) {
        HashSet hashSet = this.s1;
        if (c14Var == null && (hashSet.contains(l) || this.t1.contains(l))) {
            return;
        }
        hashSet.add(l);
        ?? tLMethod = new TLMethod();
        l.getClass();
        tLMethod.channel = k1(O0(l));
        tLMethod.filter = new dqb((byte) 3);
        tLMethod.offset = 0;
        tLMethod.limit = i;
        getConnectionsManager().sendRequest(tLMethod, new ub5(this, l, c14Var, (byte) 22));
    }

    public final void e4(int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg7.e4(int, int):void");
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

    public final void f(iqb iqbVar) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            pm.h3(new ib7(this, iqbVar, (byte) 0));
        } else {
            g(iqbVar);
        }
    }

    public final void f0(long j, s8d s8dVar, iqb iqbVar, boolean z, boolean z2) {
        h4c q1;
        TLMethod<?> tLMethod;
        TLMethod<?> tLMethod2;
        if (s8dVar == null) {
            if (iqbVar == null) {
                return;
            }
            q1 = o1(iqbVar);
        } else {
            q1 = q1(s8dVar);
        }
        iqb O0 = O0(Long.valueOf(j));
        boolean T = gd2.T(O0);
        if (T) {
            if (iif.D(s8dVar)) {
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
                if (gd2.Y(O0)) {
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
            getConnectionsManager().sendRequest(tLMethod7, new mf1((byte) 2));
            return;
        } else {
            ?? tLMethod8 = new TLMethod();
            tLMethod8.chat_id = j;
            tLMethod8.user_id = u1(s8dVar);
            tLMethod8.revoke_history = true;
            tLMethod = tLMethod8;
        }
        if (iif.D(s8dVar)) {
            V(0, -j, z2);
        }
        getConnectionsManager().sendRequest(tLMethod, new lb7(this, T, s8dVar, j), 64);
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
        if (hoa.n(this.currentAccount).a || this.f2) {
            return;
        }
        this.f2 = true;
        getConnectionsManager().sendRequest(new e9e((byte) 11), new ja7(this, (byte) 24));
    }

    public final void f4(boolean z, iqb iqbVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (iqbVar != null) {
            Long valueOf = Long.valueOf(iqbVar.id);
            ConcurrentHashMap concurrentHashMap = this.b;
            iqb iqbVar2 = (iqb) concurrentHashMap.get(valueOf);
            if (iqbVar2 != iqbVar) {
                ConcurrentHashMap concurrentHashMap2 = this.e;
                if (iqbVar2 != null && !TextUtils.isEmpty(iqbVar2.username)) {
                    concurrentHashMap2.remove(iqbVar2.username.toLowerCase());
                }
                if (iqbVar2 != null && iqbVar2.usernames != null) {
                    for (int i9 = 0; i9 < iqbVar2.usernames.size(); i9++) {
                        sad sadVar = iqbVar2.usernames.get(i9);
                        if (sadVar != null && !TextUtils.isEmpty(sadVar.username)) {
                            concurrentHashMap2.remove(sadVar.username.toLowerCase());
                        }
                    }
                }
                if (!TextUtils.isEmpty(iqbVar.username)) {
                    concurrentHashMap2.put(iqbVar.username.toLowerCase(), iqbVar);
                }
                if (iqbVar.usernames != null) {
                    for (int i10 = 0; i10 < iqbVar.usernames.size(); i10++) {
                        sad sadVar2 = iqbVar.usernames.get(i10);
                        if (sadVar2 != null && !TextUtils.isEmpty(sadVar2.username) && sadVar2.active) {
                            concurrentHashMap2.put(sadVar2.username.toLowerCase(), iqbVar);
                        }
                    }
                }
                C5(-iqbVar.id, iqbVar.emoji_status);
                if (iqbVar2 != null && iqbVar2.access_hash == 0) {
                    long j = iqbVar.fromMessageDialogId;
                    if (j != 0 && (i8 = iqbVar.fromMessageId) != 0) {
                        iqbVar2.fromMessageDialogId = j;
                        iqbVar2.fromMessageId = i8;
                    }
                }
                if (iqbVar.min) {
                    if (iqbVar2 != null) {
                        if (!z) {
                            LruCache lruCache = (LruCache) e2().c;
                            String str = iqbVar2.username;
                            if (str != null && !TextUtils.equals(str, iqbVar.username)) {
                                lruCache.remove(iqbVar2.username);
                                String str2 = iqbVar.username;
                                if (str2 != null) {
                                    lruCache.put(str2, new hif(-iqbVar.id));
                                }
                            }
                            iqbVar2.title = iqbVar.title;
                            iqbVar2.photo = iqbVar.photo;
                            iqbVar2.broadcast = iqbVar.broadcast;
                            iqbVar2.verified = iqbVar.verified;
                            iqbVar2.megagroup = iqbVar.megagroup;
                            iqbVar2.call_not_empty = iqbVar.call_not_empty;
                            iqbVar2.call_active = iqbVar.call_active;
                            iqbVar2.monoforum = iqbVar.monoforum;
                            iqbVar2.broadcast_messages_allowed = iqbVar.broadcast_messages_allowed;
                            if ((iqbVar.flags2 & 262144) != 0) {
                                iqbVar2.linked_monoforum_id = iqbVar.linked_monoforum_id;
                                iqbVar2.flags2 |= 262144;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = iqbVar.default_banned_rights;
                            if (tL_chatBannedRights != null) {
                                iqbVar2.default_banned_rights = tL_chatBannedRights;
                                iqbVar2.flags |= 262144;
                            }
                            jqb jqbVar = iqbVar.admin_rights;
                            if (jqbVar != null) {
                                iqbVar2.admin_rights = jqbVar;
                                iqbVar2.flags |= 16384;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = iqbVar.banned_rights;
                            if (tL_chatBannedRights2 != null) {
                                iqbVar2.banned_rights = tL_chatBannedRights2;
                                iqbVar2.flags |= 32768;
                            }
                            String str3 = iqbVar.username;
                            if (str3 != null) {
                                iqbVar2.username = str3;
                                iqbVar2.flags |= 64;
                            } else {
                                iqbVar2.flags &= -65;
                                iqbVar2.username = null;
                            }
                            int i11 = iqbVar.participants_count;
                            if (i11 != 0) {
                                iqbVar2.participants_count = i11;
                            }
                            f(iqbVar2);
                            boolean z2 = iqbVar2.forum;
                            boolean z3 = iqbVar.forum;
                            if (z2 != z3) {
                                iqbVar2.forum = z3;
                                int i12 = iqbVar2.flags;
                                if (z3) {
                                    iqbVar2.flags = i12 | 1073741824;
                                } else {
                                    iqbVar2.flags = i12 & (-1073741825);
                                }
                                getNotificationCenter().k(ws7.A5, Long.valueOf(iqbVar.id), Boolean.valueOf(iqbVar.forum), Boolean.valueOf(iqbVar.forum_tabs), Boolean.valueOf(iqbVar.forum_sidebar));
                            }
                        }
                    } else {
                        concurrentHashMap.put(Long.valueOf(iqbVar.id), iqbVar);
                        f(iqbVar);
                    }
                } else {
                    if (!z) {
                        if (iqbVar2 != null) {
                            if (iqbVar.version != iqbVar2.version) {
                                this.u1.delete(iqbVar.id);
                            }
                            int i13 = iqbVar2.participants_count;
                            if (i13 != 0 && iqbVar.participants_count == 0) {
                                iqbVar.participants_count = i13;
                                iqbVar.flags |= 131072;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = iqbVar2.banned_rights;
                            if (tL_chatBannedRights3 != null) {
                                i2 = tL_chatBannedRights3.flags;
                            } else {
                                i2 = 0;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights4 = iqbVar.banned_rights;
                            if (tL_chatBannedRights4 != null) {
                                i3 = tL_chatBannedRights4.flags;
                            } else {
                                i3 = 0;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights5 = iqbVar2.default_banned_rights;
                            if (tL_chatBannedRights5 != null) {
                                i4 = tL_chatBannedRights5.flags;
                            } else {
                                i4 = 0;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights6 = iqbVar.default_banned_rights;
                            if (tL_chatBannedRights6 != null) {
                                i5 = tL_chatBannedRights6.flags;
                            } else {
                                i5 = 0;
                            }
                            iqbVar2.default_banned_rights = tL_chatBannedRights6;
                            int i14 = iqbVar2.flags;
                            if (tL_chatBannedRights6 == null) {
                                i6 = i14 & (-262145);
                                iqbVar2.flags = i6;
                            } else {
                                i6 = i14 | 262144;
                                iqbVar2.flags = i6;
                            }
                            iqbVar2.banned_rights = tL_chatBannedRights4;
                            if (tL_chatBannedRights4 == null) {
                                i7 = i6 & (-32769);
                                iqbVar2.flags = i7;
                            } else {
                                i7 = i6 | 32768;
                                iqbVar2.flags = i7;
                            }
                            jqb jqbVar2 = iqbVar.admin_rights;
                            iqbVar2.admin_rights = jqbVar2;
                            if (jqbVar2 == null) {
                                iqbVar2.flags = i7 & (-16385);
                            } else {
                                iqbVar2.flags = i7 | 16384;
                            }
                            if (iqbVar.stories_hidden_min) {
                                iqbVar.stories_hidden = iqbVar2.stories_hidden;
                            }
                            if (i2 != i3 || i4 != i5) {
                                pm.h3(new ib7(this, iqbVar, (byte) 3));
                            }
                        }
                        concurrentHashMap.put(Long.valueOf(iqbVar.id), iqbVar);
                    } else if (iqbVar2 == null) {
                        concurrentHashMap.put(Long.valueOf(iqbVar.id), iqbVar);
                    } else if (iqbVar2.min) {
                        iqbVar.title = iqbVar2.title;
                        iqbVar.photo = iqbVar2.photo;
                        iqbVar.broadcast = iqbVar2.broadcast;
                        iqbVar.verified = iqbVar2.verified;
                        iqbVar.megagroup = iqbVar2.megagroup;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights7 = iqbVar2.default_banned_rights;
                        if (tL_chatBannedRights7 != null) {
                            iqbVar.default_banned_rights = tL_chatBannedRights7;
                            iqbVar.flags |= 262144;
                        }
                        jqb jqbVar3 = iqbVar2.admin_rights;
                        if (jqbVar3 != null) {
                            iqbVar.admin_rights = jqbVar3;
                            iqbVar.flags |= 16384;
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights8 = iqbVar2.banned_rights;
                        if (tL_chatBannedRights8 != null) {
                            iqbVar.banned_rights = tL_chatBannedRights8;
                            iqbVar.flags |= 32768;
                        }
                        String str4 = iqbVar2.username;
                        if (str4 != null) {
                            iqbVar.username = str4;
                            i = iqbVar.flags | 64;
                            iqbVar.flags = i;
                        } else {
                            i = iqbVar.flags & (-65);
                            iqbVar.flags = i;
                            iqbVar.username = null;
                        }
                        int i15 = iqbVar2.participants_count;
                        if (i15 != 0 && iqbVar.participants_count == 0) {
                            iqbVar.participants_count = i15;
                            iqbVar.flags = i | 131072;
                        }
                        concurrentHashMap.put(Long.valueOf(iqbVar.id), iqbVar);
                    }
                    f(iqbVar);
                }
                if (iqbVar2 != null && iqbVar2.forum != iqbVar.forum) {
                    pm.h3(new ib7(this, iqbVar, (byte) 4));
                }
                if (iqbVar2 != null && iqbVar2.collapsed_in_dialogs != iqbVar.collapsed_in_dialogs) {
                    pm.h3(new ib7(this, iqbVar, (byte) 5));
                }
                if (iqbVar instanceof bub) {
                    long j2 = iqbVar.id;
                    if (P0(j2) == null) {
                        getMessagesStorage().J0(j2, false, null, false, false, 0);
                        h3(0, j2, false);
                    }
                }
            }
        }
    }

    public final void f5(long j, s8d s8dVar, iqb iqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar, p11 p11Var) {
        if ((s8dVar == null && iqbVar == null) || tL_chatBannedRights == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.channel = j1(j);
        if (s8dVar != null) {
            tLMethod.participant = q1(s8dVar);
        } else {
            tLMethod.participant = o1(iqbVar);
        }
        tLMethod.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequest(tLMethod, new sb5(this, j, p11Var, eVar, (h2e) tLMethod, z));
    }

    public final void g(iqb iqbVar) {
        Long valueOf = Long.valueOf(iqbVar.id);
        HashMap hashMap = this.h;
        iqb iqbVar2 = (iqb) hashMap.get(valueOf);
        boolean z = iqbVar.call_active;
        int i = ws7.B2;
        if (z && iqbVar.call_not_empty && iqbVar.migrated_to == null && !gd2.r0(iqbVar)) {
            if (iqbVar2 == null) {
                hashMap.put(Long.valueOf(iqbVar.id), iqbVar);
                getNotificationCenter().k(i, new Object[0]);
            }
        } else if (iqbVar2 == null) {
        } else {
            hashMap.remove(Long.valueOf(iqbVar.id));
            getNotificationCenter().k(i, new Object[0]);
        }
    }

    public final void g0(long j, int i, long j2) {
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.L(new mh7(messagesStorage, i, j, j2, (byte) 5));
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(j);
        tLMethod.participant = n1(j2);
        tLMethod.msg_id = i;
        getConnectionsManager().sendRequestTyped(tLMethod, new mc((byte) 0), new mb7(this, (byte) 6));
    }

    public final TLObject g2(String str) {
        if (str != null && str.length() != 0) {
            return (TLObject) this.e.get(str.toLowerCase());
        }
        return null;
    }

    public final void g3(int i, int i2, int i3, boolean z, gb7 gb7Var) {
        long j;
        h4c h4cVar;
        int i4;
        bm6 bm6Var;
        int m;
        SparseBooleanArray sparseBooleanArray = this.Y1;
        if (!sparseBooleanArray.get(i) && !this.j2) {
            boolean z2 = true;
            sparseBooleanArray.put(i, true);
            int i5 = ws7.r;
            getNotificationCenter().k(i5, new Object[0]);
            if (n21.a) {
                StringBuilder p = os2.p("folderId = ", i, " load cacheOffset = ", i2, " count = ");
                p.append(i3);
                p.append(" cache = ");
                p.append(z);
                qe4.b(p.toString());
            }
            long[] jArr = null;
            if (z) {
                wi7 messagesStorage = getMessagesStorage();
                if (i2 == 0) {
                    i4 = 0;
                } else {
                    i4 = this.X1.get(i, 0);
                }
                z2 = (i == 0 && i2 == 0) ? false : false;
                if (z2 && (m = (bm6Var = messagesStorage.getMediaDataController().x1).m()) > 0) {
                    jArr = new long[m];
                    for (int i6 = 0; i6 < m; i6++) {
                        if (((bm6) bm6Var.n(i6)).f(0L) != null) {
                            jArr[i6] = bm6Var.j(i6);
                        }
                    }
                }
                messagesStorage.a.b(new tg7(messagesStorage, i, i4, i3, jArr, z2));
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
                        h4cVar = tLObject;
                    } else if (g[2] != 0) {
                        ?? tLObject2 = new TLObject();
                        tLMethod.offset_peer = tLObject2;
                        tLObject2.user_id = g[2];
                        h4cVar = tLObject2;
                    } else {
                        ?? tLObject3 = new TLObject();
                        tLMethod.offset_peer = tLObject3;
                        tLObject3.chat_id = g[3];
                        h4cVar = tLObject3;
                    }
                    h4cVar.access_hash = g[5];
                }
            } else {
                ArrayList Y0 = Y0(i);
                int size = Y0.size() - 1;
                while (true) {
                    if (size >= 0) {
                        qub qubVar = (qub) Y0.get(size);
                        if (!qubVar.pinned && !nth.B(qubVar.id) && qubVar.top_message > 0) {
                            ArrayList arrayList = (ArrayList) this.X.f(qubVar.id);
                            z77 z77Var = null;
                            if (arrayList != null) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    z77 z77Var2 = (z77) arrayList.get(i8);
                                    if (z77Var2 != null && (z77Var == null || z77Var2.j1() > z77Var.j1())) {
                                        z77Var = (z77) arrayList.get(i8);
                                    }
                                }
                            }
                            if (z77Var != null && z77Var.j1() > 0) {
                                fac facVar = z77Var.k;
                                tLMethod.offset_date = facVar.date;
                                tLMethod.offset_id = facVar.id;
                                bnc bncVar = facVar.peer_id;
                                long j3 = bncVar.channel_id;
                                if (j3 == 0) {
                                    j3 = bncVar.chat_id;
                                    if (j3 == 0) {
                                        j = bncVar.user_id;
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
            getConnectionsManager().sendRequest(tLMethod, new uc7(this, i, i3, gb7Var, (byte) 0));
        }
    }

    public final void g4(lqb lqbVar) {
        this.h1.k(lqbVar.id, lqbVar);
        this.o4.X(-lqbVar.id);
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
        tL_userForeign_old2.photo = new TLObject();
        n4(tL_userForeign_old2, true, false);
        TLRPC.TL_userForeign_old2 tL_userForeign_old22 = new TLRPC.TL_userForeign_old2();
        tL_userForeign_old22.phone = "42777";
        tL_userForeign_old22.id = 777000L;
        tL_userForeign_old22.verified = true;
        tL_userForeign_old22.first_name = "Telegram";
        tL_userForeign_old22.last_name = "Notifications";
        tL_userForeign_old22.status = null;
        tL_userForeign_old22.photo = new TLObject();
        n4(tL_userForeign_old22, true, false);
    }

    public final void h0(long j, int i, h4c h4cVar) {
        long m = nth.m(h4cVar);
        int[] iArr = {i};
        sc2 sc2Var = new sc2(this, m, j, h4cVar, i, iArr);
        if (iArr[0] <= 0 && m == 0) {
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ag6(messagesStorage, j, new cu1(iArr, sc2Var, (byte) 1), (byte) 18));
            return;
        }
        sc2Var.run();
    }

    public final void h3(final int r11, final long r12, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg7.h3(int, long, boolean):void");
    }

    public final void h4(ArrayList arrayList, boolean z) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                f4(z, (iqb) arrayList.get(i));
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
        bm6 bm6Var = this.G0;
        SparseArray sparseArray = (SparseArray) bm6Var.f(j);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            bm6Var.k(j, sparseArray);
            this.H0++;
        }
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((z77) sparseArray.valueAt(i2)).v0 = false;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        int size2 = arrayList.size();
        int i3 = Integer.MAX_VALUE;
        boolean z = false;
        for (int i4 = 0; i4 < size2; i4++) {
            z77 z77Var = (z77) arrayList.get(i4);
            if (z77Var.D == 17) {
                mfc mfcVar = z77Var.k.media;
                if (mfcVar instanceof hgc) {
                    soc socVar = ((hgc) mfcVar).poll;
                    if (!socVar.closed && (i = socVar.close_date) != 0) {
                        if (i <= currentTime) {
                            z = true;
                        } else {
                            i3 = Math.min(i3, i - currentTime);
                        }
                    }
                    int j1 = z77Var.j1();
                    z77 z77Var2 = (z77) sparseArray.get(j1);
                    if (z77Var2 != null) {
                        z77Var2.v0 = true;
                    } else {
                        sparseArray.put(j1, z77Var);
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

    public final void i0(iqb iqbVar, s8d s8dVar, iqb iqbVar2) {
        long j;
        if (s8dVar != null) {
            j = s8dVar.id;
        } else if (iqbVar2 != null) {
            j = iqbVar2.id;
        } else {
            j = 0;
        }
        U(-iqbVar.id, j);
    }

    public final ed2 i1(long j, boolean z, j56 j56Var) {
        c2c c2cVar;
        lqb P0 = P0(j);
        if (P0 != null && (c2cVar = P0.call) != null) {
            ed2 ed2Var = (ed2) this.i1.f(c2cVar.id);
            if (ed2Var == null && z) {
                Long valueOf = Long.valueOf(j);
                HashSet hashSet = this.r1;
                if (!hashSet.contains(valueOf)) {
                    hashSet.add(Long.valueOf(j));
                    if (P0.call != null) {
                        ?? tLMethod = new TLMethod();
                        tLMethod.call = P0.call;
                        tLMethod.limit = 20;
                        getConnectionsManager().sendRequest(tLMethod, new ec7(this, j, j56Var, (byte) 11));
                    }
                }
            }
            if (ed2Var == null || !(ed2Var.b instanceof ezb)) {
                return ed2Var;
            }
            return null;
        }
        return null;
    }

    public final void i3(s8d s8dVar, int i, boolean z, yjf yjfVar) {
        if (s8dVar != null) {
            HashSet hashSet = this.m1;
            if (yjfVar == null) {
                if (!hashSet.contains(Long.valueOf(s8dVar.id))) {
                    if (!z && this.n1.get(s8dVar.id) > 0) {
                        return;
                    }
                } else {
                    return;
                }
            }
            hashSet.add(Long.valueOf(s8dVar.id));
            ?? tLMethod = new TLMethod();
            tLMethod.id = u1(s8dVar);
            long j = s8dVar.id;
            if (this.U.get(Long.valueOf(j)) == null || this.V.get(Long.valueOf(j)) == null) {
                r4(null, j);
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new vc7(this, s8dVar, j, yjfVar, i)), i);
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

    public final void i5(final long j, final s8d s8dVar, jqb jqbVar, String str, final boolean z, final e eVar, boolean z2, boolean z3, String str2, final Runnable runnable, final sf7 sf7Var) {
        boolean z4;
        if (s8dVar != null && jqbVar != null) {
            final iqb O0 = O0(Long.valueOf(j));
            final boolean Y = gd2.Y(O0);
            if (gd2.T(O0)) {
                final ?? tLMethod = new TLMethod();
                tLMethod.channel = k1(O0);
                tLMethod.user_id = u1(s8dVar);
                tLMethod.admin_rights = jqbVar;
                if (!TextUtils.isEmpty(str)) {
                    tLMethod.rank = str;
                }
                RequestDelegate requestDelegate = new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, jxb jxbVar) {
                        gg7 gg7Var = gg7.this;
                        if (jxbVar == null) {
                            gg7Var.d4((g8d) tLObject, false);
                            pm.i3(new fe7(gg7Var, j, runnable, (byte) 0), 1000L);
                            return;
                        }
                        boolean equals = "USER_PRIVACY_RESTRICTED".equals(jxbVar.text);
                        sf7 sf7Var2 = sf7Var;
                        if (equals) {
                            iqb iqbVar = O0;
                            if (!gd2.Y(iqbVar) && gd2.y(3, iqbVar)) {
                                pm.h3(new vd7((ss7) gg7Var, (Object) s8dVar, (Object) iqbVar, (Object) sf7Var2, jxbVar, (byte) 1));
                                return;
                            }
                        }
                        pm.h3(new ge7(gg7Var, jxbVar, eVar, tLMethod, z, Y));
                        if (sf7Var2 != null) {
                            pm.h3(new he7(sf7Var2, jxbVar, (byte) 0));
                        }
                    }
                };
                if (!s8dVar.bot && z2) {
                    k(j, s8dVar, str2, eVar, true, new dk6(this, tLMethod, requestDelegate, (byte) 29), sf7Var);
                    return;
                } else {
                    getConnectionsManager().sendRequest(tLMethod, requestDelegate);
                    return;
                }
            }
            ?? tLMethod2 = new TLMethod();
            tLMethod2.chat_id = j;
            tLMethod2.user_id = u1(s8dVar);
            if (!z3 && !jqbVar.change_info && !jqbVar.delete_messages && !jqbVar.ban_users && !jqbVar.invite_users && !jqbVar.pin_messages && !jqbVar.add_admins && !jqbVar.manage_call) {
                z4 = false;
            } else {
                z4 = true;
            }
            tLMethod2.is_admin = z4;
            ij3 ij3Var = new ij3(this, j, runnable, eVar, (q8e) tLMethod2, sf7Var);
            if (!z4 && !z2 && TextUtils.isEmpty(str2)) {
                getConnectionsManager().sendRequest(tLMethod2, ij3Var);
            } else {
                k(j, s8dVar, str2, eVar, true, new xc7(this, tLMethod2, ij3Var, (byte) 0), sf7Var);
            }
        }
    }

    public final void j(final long j, final s8d s8dVar, int i, String str, final e eVar, final boolean z, final Runnable runnable, final sf7 sf7Var, final yjf yjfVar, boolean z2) {
        boolean z3;
        final boolean z4;
        y2e y2eVar;
        if (s8dVar == null) {
            if (sf7Var != null) {
                sf7Var.i(null);
            }
            if (yjfVar != null) {
                yjfVar.a(null);
                return;
            }
            return;
        }
        final iqb O0 = O0(Long.valueOf(j));
        final boolean T = gd2.T(O0);
        if (T && O0.megagroup) {
            z3 = true;
        } else {
            z3 = false;
        }
        final boolean z6 = z3;
        final w7c u1 = u1(s8dVar);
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
            y2eVar = tLMethod;
        } else if (T) {
            if (u1 instanceof b8c) {
                Long valueOf = Long.valueOf(j);
                ArrayList arrayList = this.n;
                if (arrayList.contains(valueOf)) {
                    if (sf7Var != null) {
                        sf7Var.i(null);
                        return;
                    }
                    return;
                }
                ?? tLMethod2 = new TLMethod();
                tLMethod2.channel = j1(j);
                z4 = z2;
                tLMethod2.for_news = z4;
                arrayList.add(Long.valueOf(j));
                y2eVar = tLMethod2;
            } else {
                z4 = z2;
                y2e y2eVar2 = new y2e();
                y2eVar2.channel = j1(j);
                y2eVar2.users.add(u1);
                y2eVar = y2eVar2;
            }
        } else {
            z4 = z2;
            ?? tLMethod3 = new TLMethod();
            tLMethod3.chat_id = j;
            tLMethod3.fwd_limit = i;
            tLMethod3.user_id = u1;
            y2eVar = tLMethod3;
        }
        final y2e y2eVar3 = y2eVar;
        getConnectionsManager().sendRequest(y2eVar3, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject2, jxb jxbVar) {
                g8d g8dVar;
                boolean z7;
                s8d s8dVar2;
                byte b;
                gg7 gg7Var;
                e eVar2;
                gg7 gg7Var2 = gg7.this;
                boolean z8 = T;
                w7c w7cVar = u1;
                long j2 = j;
                if (z8 && (w7cVar instanceof b8c)) {
                    pm.h3(new ce7(gg7Var2, j2, (byte) 10));
                }
                yjf yjfVar2 = yjfVar;
                Runnable runnable2 = runnable;
                s8d s8dVar3 = s8dVar;
                if (jxbVar != null) {
                    if ("JOIN_GUARD_TIMEOUT".equals(jxbVar.text)) {
                        pm.h3(new a27(yjfVar2, runnable2, (byte) 21));
                        return;
                    } else if ("PRIVACY_PREMIUM_REQUIRED".equals(jxbVar.text)) {
                        lnd lndVar = new lnd();
                        lndVar.updates = new g8d();
                        ?? tLObject3 = new TLObject();
                        tLObject3.user_id = s8dVar3.id;
                        tLObject3.premium_would_allow_invite = true;
                        tLObject3.premium_required_for_pm = true;
                        lndVar.missing_invitees.add(tLObject3);
                        pm.h3(new dd7(gg7Var2, yjfVar2, lndVar, j2, (byte) 0));
                        return;
                    } else {
                        pm.h3(new ap0(yjfVar2, (byte) 10));
                        if ("USER_ALREADY_PARTICIPANT".equals(jxbVar.text) && z) {
                            if (runnable2 != null) {
                                pm.h3(runnable2);
                                return;
                            }
                            return;
                        }
                        sf7 sf7Var2 = sf7Var;
                        e eVar3 = eVar;
                        TLMethod tLMethod4 = y2eVar3;
                        boolean z9 = z6;
                        if (sf7Var2 != null) {
                            vu6 vu6Var = new vu6(gg7Var2, sf7Var2, jxbVar, eVar3, tLMethod4, z8, z9);
                            gg7Var = gg7Var2;
                            eVar2 = eVar3;
                            pm.h3(vu6Var);
                        } else {
                            gg7Var = gg7Var2;
                            eVar2 = eVar3;
                        }
                        pm.h3(new ed7(gg7Var, sf7Var2, jxbVar, eVar2, tLMethod4, z8, z9, w7cVar, (byte) 0));
                        return;
                    }
                }
                lnd lndVar2 = null;
                if (tLObject2 instanceof tld) {
                    g8dVar = ((tld) tLObject2).updates;
                } else if (tLObject2 instanceof uld) {
                    pm.h3(new bf2(gg7Var2, (uld) tLObject2, j2, (byte) 3));
                    return;
                } else if (tLObject2 instanceof lnd) {
                    lndVar2 = (lnd) tLObject2;
                    g8dVar = lndVar2.updates;
                } else if (tLObject2 instanceof g8d) {
                    g8dVar = (g8d) tLObject2;
                } else {
                    qe4.d("unexpected " + tLObject2 + " in addUserToChat");
                    pm.h3(new ap0(yjfVar2, (byte) 11));
                    return;
                }
                int i2 = 0;
                while (true) {
                    if (i2 < g8dVar.updates.size()) {
                        a2d a2dVar = g8dVar.updates.get(i2);
                        if ((a2dVar instanceof e5d) && (((e5d) a2dVar).message.action instanceof rac)) {
                            z7 = true;
                            break;
                        }
                        i2++;
                    } else {
                        z7 = false;
                        break;
                    }
                }
                gg7Var2.d4(g8dVar, false);
                if (lndVar2 != null && !lndVar2.missing_invitees.isEmpty()) {
                    pm.h3(new fd7(gg7Var2, g8dVar, yjfVar2, lndVar2, j2, (byte) 0));
                    return;
                }
                g8d g8dVar2 = g8dVar;
                if (z8) {
                    if (!z4 && !z7 && (w7cVar instanceof b8c)) {
                        gg7Var2.C0(j2, true);
                    }
                    pm.i3(new ce7(gg7Var2, j2, (byte) 13), 1000L);
                }
                if (z8 && (w7cVar instanceof b8c)) {
                    pm.h3(new ce7(gg7Var2, j2, (byte) 11));
                    s8dVar2 = s8dVar3;
                    b = 1;
                    gg7Var2.getMessagesStorage().Y1(-j2, j2, new ArrayList(), null);
                } else {
                    s8dVar2 = s8dVar3;
                    b = 1;
                }
                if (runnable2 != null) {
                    pm.h3(new xc7(gg7Var2, g8dVar2, runnable2, b));
                }
                if (yjfVar2 != null) {
                    pm.h3(new ap0(yjfVar2, (byte) 9));
                }
                if (iif.D(s8dVar2) && !gd2.V(O0) && z7) {
                    pm.h3(new ce7(gg7Var2, j2, (byte) 12));
                }
            }
        });
    }

    public final void j0(iqb iqbVar, s8d s8dVar, iqb iqbVar2, int i) {
        long j;
        h4c o1;
        if (s8dVar != null) {
            j = s8dVar.id;
        } else if (iqbVar2 != null) {
            j = iqbVar2.id;
        } else {
            j = 0;
        }
        long j2 = j;
        if (i == 0) {
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new zg7(messagesStorage, -iqbVar.id, j2, (byte) 3));
        }
        ?? tLMethod = new TLMethod();
        tLMethod.channel = k1(iqbVar);
        if (s8dVar != null) {
            o1 = q1(s8dVar);
        } else {
            o1 = o1(iqbVar2);
        }
        tLMethod.participant = o1;
        getConnectionsManager().sendRequest(tLMethod, new gv0(this, iqbVar, s8dVar, iqbVar2, (byte) 11));
    }

    public final c0c j1(long j) {
        return k1(O0(Long.valueOf(j)));
    }

    public final void j2(long j, s8d s8dVar, iqb iqbVar) {
        if (s8dVar != null || iqbVar != null) {
            SharedPreferences.Editor edit = this.c4.edit();
            edit.putInt("dialog_bar_vis3" + j, 3);
            edit.remove("dialog_bar_invite" + j);
            edit.commit();
            if (!nth.B(j)) {
                ?? tLMethod = new TLMethod();
                if (s8dVar != null) {
                    tLMethod.peer = n1(s8dVar.id);
                } else {
                    tLMethod.peer = n1(-iqbVar.id);
                }
                getConnectionsManager().sendRequest(tLMethod, new mf1((byte) 2));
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

    public final void j4(long j, svb svbVar) {
        bm6 bm6Var = this.W;
        if (bm6Var.h(j) < 0) {
            if (!gd2.o0(this.currentAccount, j) || gd2.z(this.currentAccount, 24, j)) {
                cw6 mediaDataController = getMediaDataController();
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                int i = 1;
                if (size > 0) {
                    qub qubVar = (qub) arrayList.get(size - 1);
                    if (svbVar.date < nth.i(qubVar, mediaDataController.U(qubVar.id, 0L))) {
                        return;
                    }
                }
                ?? tLObject = new TLObject();
                tLObject.id = j;
                tLObject.draft = svbVar;
                tLObject.folder_id = ((Integer) mediaDataController.w1.g(j, 0)).intValue();
                if (j >= 0 || !gd2.T(O0(Long.valueOf(-j)))) {
                    i = 0;
                }
                tLObject.flags = i;
                bm6Var.k(j, tLObject);
                arrayList.add(tLObject);
                m5(null);
            }
        }
    }

    public final void j5(rfd rfdVar) {
        this.w5 = rfdVar;
        int i = this.currentAccount;
        long j = rfdVar.hash;
        this.x5.g(i, null, rfdVar);
        getNotificationCenter().k(ws7.a6, new Object[0]);
    }

    public final void k(long j, s8d s8dVar, String str, e eVar, boolean z, Runnable runnable, sf7 sf7Var) {
        j(j, s8dVar, 0, str, eVar, z, runnable, sf7Var, null, false);
    }

    public final void k0(x4c x4cVar) {
        TLRPC.Photo photo;
        long e = getUserConfig().e();
        if (x4cVar == null) {
            pf7 W0 = W0(e);
            ArrayList arrayList = W0.b;
            if (arrayList.size() > 0 && (photo = (TLRPC.Photo) arrayList.get(0)) != null) {
                W0.e(photo.id);
            }
            ?? tLMethod = new TLMethod();
            tLMethod.id = new x4c((byte) 1);
            s8d b2 = b2(Long.valueOf(getUserConfig().e()));
            if (b2 == null) {
                b2 = getUserConfig().f();
            }
            if (b2 == null) {
                return;
            }
            if (b2.photo != null) {
                wi7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new zg7(messagesStorage, b2.id, b2.photo.photo_id, (byte) 0));
            }
            getNotificationCenter().k(ws7.l0, new Object[0]);
            getNotificationCenter().k(2, Integer.valueOf(A5));
            getConnectionsManager().sendRequest(tLMethod, new ma7(this, e, (byte) 4));
            return;
        }
        ?? tLMethod2 = new TLMethod();
        tLMethod2.id = new ArrayList<>();
        tLMethod2.id.add(x4cVar);
        W0(e).e(x4cVar.id);
        getConnectionsManager().sendRequest(tLMethod2, null);
    }

    public final void k2() {
        if (this.v2 == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(this.v2.id);
        getConnectionsManager().sendRequest(tLMethod, new mf1((byte) 2));
        Utilities.d.b(new xa7(this, (byte) 23));
        z4();
    }

    public final void k3(final long j, final long j2, final boolean z, final int i, final int i2, final int i3, boolean z2, final int i4, final int i5, final int i6, final int i7, final int i8, final long j3, final int i9, final int i10, final int i11, final int i12, final boolean z3, final int i13, boolean z4, final boolean z6, final boolean z7, uze uzeVar, long j4) {
        int i14;
        uze uzeVar2;
        fyb g;
        if (n21.a) {
            StringBuilder o = qp8.o(j, "load messages in chat ", " topic_id ");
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
            qe4.b(o.toString());
        } else {
            i14 = i4;
        }
        if (n21.a && uzeVar == null && i8 == 0) {
            uzeVar2 = new uze("MessageLoaderLogger dialogId=" + j + " index=" + i9 + " count=" + i);
        } else {
            uzeVar2 = uzeVar;
        }
        int i15 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
        if ((i15 == 0 || z7 || i8 == 8 || i8 == 3 || i8 == 5 || i8 == 9) && i8 != 2 && (z2 || nth.B(j))) {
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.getClass();
            messagesStorage.a.b(new gh7(messagesStorage, uze.d(uzeVar2, "MessagesStorage.getMessages: storageQueue.postRunnable"), uzeVar2, j, j2, i, i2, i3, i14, i5, i6, i8, j3, i9, z6, z7));
            return;
        }
        uze uzeVar3 = uzeVar2;
        int i16 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        iqb O0 = i16 < 0 ? O0(Long.valueOf(-j)) : null;
        if (i8 == 9) {
            ?? tLMethod = new TLMethod();
            tLMethod.peer = n1(j);
            tLMethod.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequestTyped(tLMethod, new rjf() {
                @Override
                public final void a(Object obj, Object obj2) {
                    qid qidVar = (qid) obj;
                    jxb jxbVar = (jxb) obj2;
                    if (qidVar != null && !(qidVar instanceof sid)) {
                        rnd rndVar = new rnd();
                        ArrayList<fxb> arrayList = qidVar.messages;
                        int size = arrayList.size();
                        int i17 = 0;
                        while (i17 < size) {
                            fxb fxbVar = arrayList.get(i17);
                            i17++;
                            rndVar.messages.add(u54.b(fxbVar));
                        }
                        gg7.this.Z3(rndVar, rndVar.messages.size(), j, j2, i, i2, i3, false, i5, i10, i7, i11, i12, i6, false, i8, j3, i9, z3, i13, z6, z7, null);
                    }
                }
            }), i5);
        } else if (i8 == 5) {
            nbe nbeVar = new nbe();
            nbeVar.shortcut_id = (int) j3;
            nbeVar.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(nbeVar, new rc7(this, j, j2, i, i2, i3, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
        } else if (i15 == 0) {
            if (i8 == 2) {
                return;
            }
            if (i8 == 1) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.peer = n1(j);
                tLMethod2.hash = j4;
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod2, new rc7(this, i2, i3, j, j2, i, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
                return;
            }
            boolean z8 = this.K4.contains(Integer.valueOf(i5)) && this.W.f(j) == null;
            if (!gd2.p0(O0) && z4 && !z8 && ((i6 == 3 || i6 == 2) && i7 == 0)) {
                final gbe gbeVar = new gbe();
                h4c n1 = n1(j);
                ?? tLObject = new TLObject();
                tLObject.peer = n1;
                gbeVar.peers.add(tLObject);
                getConnectionsManager().sendRequest(gbeVar, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject2, jxb jxbVar) {
                        gg7 gg7Var = gg7.this;
                        int i17 = i5;
                        if (tLObject2 != null) {
                            ynd yndVar = (ynd) tLObject2;
                            if (!yndVar.dialogs.isEmpty()) {
                                qub qubVar = yndVar.dialogs.get(0);
                                if (qubVar.top_message != 0) {
                                    fmd fmdVar = new fmd();
                                    fmdVar.chats = yndVar.chats;
                                    fmdVar.users = yndVar.users;
                                    fmdVar.dialogs = yndVar.dialogs;
                                    fmdVar.messages = yndVar.messages;
                                    gg7Var.getMessagesStorage().j1(fmdVar, 2);
                                }
                                gg7Var.k3(j, j2, z, i, i2, i3, false, i4, i17, i6, qubVar.top_message, 0, j3, i9, i10, qubVar.unread_count, i12, z3, qubVar.unread_mentions_count, false, z6, z7, null, 0L);
                                return;
                            }
                            return;
                        }
                        pm.h3(new l76(gg7Var, i17, gbeVar, jxbVar, (byte) 7));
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
            } else if (i16 < 0 && i2 != 0 && gd2.T(O0)) {
                tLMethod3.add_offset = -1;
                tLMethod3.limit++;
            }
            tLMethod3.limit = i;
            tLMethod3.offset_id = i2;
            tLMethod3.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod3, new sc7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, tLMethod3, (byte) 2)), i5);
        } else if (i8 == 3 || gd2.p0(O0)) {
            ?? tLMethod4 = new TLMethod();
            tLMethod4.peer = n1(j3);
            if (gd2.p0(O0)) {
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
            } else if (i16 < 0 && i2 != 0 && gd2.T(O0)) {
                tLMethod4.add_offset = -1;
                tLMethod4.limit++;
            }
            tLMethod4.limit = i;
            tLMethod4.offset_id = i2;
            tLMethod4.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod4, new sc7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, tLMethod4, (byte) 0)), i5);
        } else if (z4 && z7 && i6 == 2 && i7 == 0 && (g = this.m4.g(-j, j3)) != null) {
            k3(j, j2, z, i, i2, i3, false, i4, i5, i6, g.top_message, i8, j3, i9, i10, g.unread_count, i12, z3, g.unread_mentions_count, false, z6, z7, uzeVar3, 0L);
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
            } else if (i16 < 0 && i2 != 0 && gd2.T(O0)) {
                tLMethod5.add_offset = -1;
                tLMethod5.limit++;
            }
            tLMethod5.limit = i;
            tLMethod5.offset_id = i2;
            tLMethod5.hash = j4;
            System.currentTimeMillis();
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod5, new sc7(this, i, i2, i3, i10, i6, j, j2, i5, i7, i11, i12, i8, j3, i9, z3, i13, z6, z7, tLMethod5)), i5);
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

    public final void l(iqb iqbVar, e eVar, ArrayList arrayList, int i, au2 au2Var, au2 au2Var2, ky7 ky7Var) {
        int size = arrayList.size();
        int[] iArr = {0};
        lnd lndVar = new lnd();
        lndVar.updates = new g8d();
        iqb iqbVar2 = iqbVar;
        long j = iqbVar2.id;
        for (int i2 = 0; i2 < size; i2++) {
            s8d s8dVar = (s8d) arrayList.get(i2);
            j(j, s8dVar, i, null, eVar, false, new a27(au2Var, s8dVar, (byte) 26), new jk6(au2Var2, s8dVar, (byte) 13), new dc7(this, lndVar, iArr, size, iqbVar2, ky7Var), false);
            n4(s8dVar, false, false);
            iqbVar2 = iqbVar;
        }
    }

    public final void l2(zue zueVar, yue yueVar, boolean z) {
        c1d c1dVar;
        String str;
        boolean z2;
        boolean z3;
        if (yueVar != null) {
            c1dVar = yueVar.r;
            str = yueVar.o;
        } else {
            c1dVar = zueVar.J;
            str = zueVar.e;
        }
        if (yueVar == null && zueVar.h) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (yueVar != null) {
            z3 = yueVar.q;
        } else {
            z3 = zueVar.n;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.dark = z;
        if (c1dVar != null) {
            tLMethod.format = "android";
            ?? tLObject = new TLObject();
            tLObject.id = c1dVar.id;
            tLObject.access_hash = c1dVar.access_hash;
            tLMethod.theme = tLObject;
        }
        getConnectionsManager().sendRequest(tLMethod, new mf1((byte) 2));
        if (!TextUtils.isEmpty(str)) {
            ?? tLMethod2 = new TLMethod();
            ?? tLObject2 = new TLObject();
            tLObject2.slug = str;
            tLMethod2.wallpaper = tLObject2;
            ?? tLObject3 = new TLObject();
            tLMethod2.settings = tLObject3;
            tLObject3.blur = z2;
            tLObject3.motion = z3;
            getConnectionsManager().sendRequest(tLMethod2, new mf1((byte) 2));
        }
    }

    public final void l3(s8d s8dVar, iqb iqbVar, boolean z) {
        long j;
        if (s8dVar == null) {
            if (iqbVar != null) {
                j = -iqbVar.id;
            } else {
                return;
            }
        } else {
            j = s8dVar.id;
        }
        bm6 bm6Var = this.p0;
        if (bm6Var.h(j) < 0) {
            if (n21.a) {
                qe4.b("request spam button for " + j);
            }
            int i = this.c4.getInt("dialog_bar_vis3" + j, 0);
            if (!z && (i == 1 || i == 3)) {
                if (n21.a) {
                    qe4.b("dialog bar already hidden for " + j);
                    return;
                }
                return;
            }
            bm6Var.k(j, Boolean.TRUE);
            ?? tLMethod = new TLMethod();
            if (s8dVar != null) {
                tLMethod.peer = n1(s8dVar.id);
            } else {
                tLMethod.peer = n1(-iqbVar.id);
            }
            getConnectionsManager().sendRequest(tLMethod, new ma7(this, j, (byte) 17));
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
        getConnectionsManager().sendRequestTyped(tLMethod, new mb7(this, (byte) 3));
    }

    public final boolean m0() {
        int i = 0;
        while (true) {
            mf7[] mf7VarArr = this.Q;
            if (i < mf7VarArr.length) {
                if (w0(mf7VarArr[i])) {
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
        getNotificationCenter().k(ws7.I5, Integer.valueOf(i));
    }

    public final void m3(int i) {
        SparseIntArray sparseIntArray = this.m2;
        if (sparseIntArray.indexOfKey(i) < 0) {
            SharedPreferences j = getUserConfig().j();
            if (!j.getBoolean("2pinnedDialogsLoaded" + i, false)) {
                sparseIntArray.put(i, 1);
                ?? tLMethod = new TLMethod();
                tLMethod.folder_id = i;
                getConnectionsManager().sendRequest(tLMethod, new jb7(this, i, (byte) 0));
            }
        }
    }

    public final void m4(long j, ed2 ed2Var) {
        this.i1.k(ed2Var.b.id, ed2Var);
        this.j1.k(j, ed2Var);
        lqb P0 = P0(j);
        if (P0 != null) {
            P0.call = ed2Var.h(ed2Var.a);
        }
        getNotificationCenter().k(ws7.x2, Long.valueOf(j), Long.valueOf(ed2Var.b.id), Boolean.FALSE);
        h3(0, j, true);
    }

    public final void m5(defpackage.bm6 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg7.m5(bm6):void");
    }

    public final void n(ArrayList arrayList) {
        SharedPreferences.Editor edit = w1(this.currentAccount).c4.edit();
        for (int i = 0; i < arrayList.size(); i++) {
            qub qubVar = (qub) arrayList.get(i);
            if (qubVar.peer != null && (qubVar.notify_settings instanceof lnc)) {
                jv7 jv7Var = getNotificationsController().k0;
                jv7Var.getClass();
                long G1 = z77.G1(qubVar.peer);
                if ((qubVar.notify_settings.flags & 2) != 0) {
                    edit.putBoolean(zo6.n(G1, "silent_"), qubVar.notify_settings.silent);
                } else {
                    edit.remove("silent_" + G1);
                }
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(jv7Var.a);
                knc kncVar = qubVar.notify_settings;
                if ((kncVar.flags & 4) != 0) {
                    if (kncVar.mute_until > connectionsManager.getCurrentTime()) {
                        if (qubVar.notify_settings.mute_until > connectionsManager.getCurrentTime() + 31536000) {
                            edit.putInt("notify2_" + G1, 2);
                            qubVar.notify_settings.mute_until = Integer.MAX_VALUE;
                        } else {
                            edit.putInt("notify2_" + G1, 3);
                            edit.putInt(zo6.n(G1, "notifyuntil_"), qubVar.notify_settings.mute_until);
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
        Utilities.d.b(new gb7(this, i, (byte) 1));
        if (sparseArray != null) {
            pm.h3(new ag6(this, j, sparseArray, (byte) 4));
        }
    }

    public final h4c n1(long j) {
        if (j == getUserConfig().e()) {
            return new TLObject();
        }
        if (j < 0) {
            long j2 = -j;
            iqb O0 = O0(Long.valueOf(j2));
            if (gd2.T(O0)) {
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
        s8d b2 = b2(Long.valueOf(j));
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

    public final void n3(boolean z, p71 p71Var) {
        if (p71Var != null) {
            this.C4 = p71Var;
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
            getConnectionsManager().sendRequest(new e9e((byte) 2), new ja7(this, (byte) 21));
        }
    }

    public final boolean n4(defpackage.s8d r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg7.n4(s8d, boolean, boolean):boolean");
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
                qub qubVar = (qub) arrayList.get(i);
                if (qubVar instanceof evb) {
                    bnc bncVar = qubVar.peer;
                    if (bncVar instanceof wnc) {
                        long j = bncVar.user_id;
                        if (v2(j) != qubVar.spam) {
                            if (editor == null) {
                                editor = this.c4.edit();
                            }
                            i4(editor, j, qubVar.spam);
                            if (qubVar.spam) {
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
                pm.h3(new ta7(this, arrayList2, (byte) 3));
            }
        }
    }

    public final void o0(boolean z) {
        t8d c2 = c2(getUserConfig().e());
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
        getConnectionsManager().sendRequest(new TLMethod<>(), new ja7(this, (byte) 13));
    }

    public final void o4(ArrayList arrayList, boolean z) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                if (n4((s8d) arrayList.get(i), z, false)) {
                    z2 = true;
                }
            }
            if (z2) {
                pm.h3(new je7(this, (byte) 8));
            }
        }
    }

    public final void o5(iqb iqbVar, int i, boolean z, in1 in1Var) {
        if (iqbVar == null) {
            return;
        }
        Utilities.d.b(new wl3(this, iqbVar, z, i, in1Var));
    }

    public final boolean p(ArrayList arrayList) {
        if (arrayList == null) {
            return false;
        }
        int size = arrayList.size();
        int i = 0;
        boolean z = false;
        while (i < size) {
            f4d f4dVar = (f4d) arrayList.get(i);
            int size2 = f4dVar.folder_peers.size();
            for (int i2 = 0; i2 < size2; i2++) {
                eyb eybVar = f4dVar.folder_peers.get(i2);
                qub qubVar = (qub) this.W.f(nth.n(eybVar.peer));
                if (qubVar != null) {
                    int i3 = qubVar.folder_id;
                    int i4 = eybVar.folder_id;
                    if (i3 != i4) {
                        qubVar.pinned = false;
                        qubVar.pinnedNum = 0;
                        qubVar.folder_id = i4;
                        this.m0 = true;
                        B();
                    }
                }
            }
            getMessagesStorage().N1(((f4d) arrayList.get(i)).folder_peers, null, 0L, 0);
            i++;
            z = true;
        }
        return z;
    }

    public final void p0(long j, int i, long j2) {
        getMessagesStorage().w1(j);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i));
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new di7(messagesStorage, arrayList, j2, (byte) 1));
    }

    public final h4c p1(bnc bncVar) {
        if (bncVar instanceof unc) {
            ?? tLObject = new TLObject();
            tLObject.chat_id = bncVar.chat_id;
            return tLObject;
        } else if (bncVar instanceof snc) {
            iqb O0 = O0(Long.valueOf(bncVar.channel_id));
            if (O0 != null && O0.access_hash == 0) {
                long j = O0.fromMessageDialogId;
                if (j != 0 && j != bncVar.channel_id && O0.fromMessageId != 0) {
                    ?? tLObject2 = new TLObject();
                    tLObject2.channel_id = bncVar.channel_id;
                    tLObject2.peer = n1(O0.fromMessageDialogId);
                    tLObject2.msg_id = O0.fromMessageId;
                    return tLObject2;
                }
            }
            ?? tLObject3 = new TLObject();
            tLObject3.channel_id = bncVar.channel_id;
            if (O0 != null) {
                tLObject3.access_hash = O0.access_hash;
            }
            return tLObject3;
        } else {
            s8d b2 = b2(Long.valueOf(bncVar.user_id));
            if (b2 != null && b2.access_hash == 0 && b2.fromMessageDialogId != 0 && b2.fromMessageId != 0) {
                ?? tLObject4 = new TLObject();
                tLObject4.user_id = bncVar.user_id;
                tLObject4.peer = n1(b2.fromMessageDialogId);
                tLObject4.msg_id = b2.fromMessageId;
                return tLObject4;
            }
            ?? tLObject5 = new TLObject();
            tLObject5.user_id = bncVar.user_id;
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

    public final void p3(long j, iqb iqbVar) {
        h4c h4cVar;
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (iqbVar instanceof gtb) {
            long j2 = iqbVar.id;
            bm6 bm6Var = this.X0;
            if (bm6Var.h(j2) < 0) {
                int i = (iqbVar.access_hash > 0L ? 1 : (iqbVar.access_hash == 0L ? 0 : -1));
                if (i == 0 && iqbVar.fromMessageDialogId != 0 && iqbVar.fromMessageId != 0) {
                    ?? tLObject = new TLObject();
                    tLObject.channel_id = iqbVar.id;
                    tLObject.peer = n1(iqbVar.fromMessageDialogId);
                    tLObject.msg_id = iqbVar.fromMessageId;
                    h4cVar = tLObject;
                } else if (i == 0) {
                    if (j != 0) {
                        getMessagesStorage().w1(j);
                        return;
                    }
                    return;
                } else {
                    ?? tLObject2 = new TLObject();
                    tLObject2.channel_id = iqbVar.id;
                    tLObject2.access_hash = iqbVar.access_hash;
                    h4cVar = tLObject2;
                }
                bm6Var.k(iqbVar.id, Boolean.TRUE);
                gbe gbeVar = new gbe();
                ?? tLObject3 = new TLObject();
                tLObject3.peer = h4cVar;
                gbeVar.peers.add(tLObject3);
                if (j == 0) {
                    try {
                        nativeByteBuffer = new NativeByteBuffer(iqbVar.getObjectSize() + 4);
                    } catch (Exception e) {
                        nativeByteBuffer = null;
                        exc = e;
                    }
                    try {
                        nativeByteBuffer.writeInt32(0);
                        iqbVar.serializeToStream(nativeByteBuffer);
                    } catch (Exception e2) {
                        exc = e2;
                        qe4.g(exc, true);
                        j = getMessagesStorage().B(nativeByteBuffer);
                        getConnectionsManager().sendRequest(gbeVar, new ec7(this, j, iqbVar, (byte) 5));
                    }
                    j = getMessagesStorage().B(nativeByteBuffer);
                }
                getConnectionsManager().sendRequest(gbeVar, new ec7(this, j, iqbVar, (byte) 5));
            }
        }
    }

    public final void p4(int i, String str) {
        if (!TextUtils.isEmpty(str) && !this.h2 && getUserConfig().e() != 0) {
            if (!getUserConfig().d || !str.equals(oia.f)) {
                this.h2 = true;
                this.i2 = SystemClock.elapsedRealtime();
                if (oia.k == null) {
                    oia.k = new byte[256];
                    Utilities.b.nextBytes(oia.k);
                    oia.z();
                }
                ?? tLMethod = new TLMethod();
                tLMethod.other_uids = new ArrayList<>();
                tLMethod.token_type = i;
                tLMethod.token = str;
                tLMethod.no_muted = false;
                tLMethod.secret = oia.k;
                for (int i2 = 0; i2 < 4; i2++) {
                    zhf h = zhf.h(i2);
                    if (i2 != this.currentAccount && h.o()) {
                        long e = h.e();
                        tLMethod.other_uids.add(Long.valueOf(e));
                        if (n21.a) {
                            c50.q(this.currentAccount, qp8.o(e, "add other uid = ", " for account "));
                        }
                    }
                }
                getConnectionsManager().sendRequest(tLMethod, new ue7(this, i, str, (byte) 0));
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

    public final void q(ArrayList arrayList, ArrayList arrayList2, ync yncVar) {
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
        this.C3 = yncVar;
        getNotificationCenter().k(ws7.u1, new Object[0]);
        SharedPreferences.Editor edit = this.d4.edit();
        edit.putStringSet("pendingSuggestions", this.A3);
        edit.putStringSet("dismissedSuggestions", this.B3);
        edit.apply();
    }

    public final boolean q2(iqb iqbVar) {
        iqb O0;
        if (iqbVar == null) {
            return false;
        }
        c0c c0cVar = iqbVar.migrated_to;
        if (c0cVar != null && (O0 = O0(Long.valueOf(c0cVar.channel_id))) != null) {
            return O0.noforwards;
        }
        return iqbVar.noforwards;
    }

    public final void q3(h4c h4cVar, long j) {
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        if (h4cVar != null) {
            long m = nth.m(h4cVar);
            bm6 bm6Var = this.Y0;
            if (bm6Var.h(m) >= 0) {
                return;
            }
            bm6Var.k(m, Boolean.TRUE);
            if (n21.a) {
                qe4.b("load unknown dialog " + m);
            }
            gbe gbeVar = new gbe();
            ?? tLObject = new TLObject();
            tLObject.peer = h4cVar;
            gbeVar.peers.add(tLObject);
            if (j == 0) {
                NativeByteBuffer nativeByteBuffer2 = null;
                try {
                    nativeByteBuffer = new NativeByteBuffer(h4cVar.getObjectSize() + 4);
                } catch (Exception e) {
                    exc = e;
                }
                try {
                    nativeByteBuffer.writeInt32(15);
                    h4cVar.serializeToStream(nativeByteBuffer);
                } catch (Exception e2) {
                    exc = e2;
                    nativeByteBuffer2 = nativeByteBuffer;
                    qe4.g(exc, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j = getMessagesStorage().B(nativeByteBuffer);
                    getConnectionsManager().sendRequest(gbeVar, new db7(this, j, m, (byte) 1));
                }
                j = getMessagesStorage().B(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(gbeVar, new db7(this, j, m, (byte) 1));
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
            if (!w2((qub) this.W.f(j)) && m0()) {
                m5(null);
                getNotificationCenter().k(ws7.R2, Long.valueOf(j));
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

    public final void r(c8d c8dVar) {
        rfd rfdVar = this.w5;
        if (rfdVar == null) {
            return;
        }
        if (c8dVar.delete) {
            if (o3h.a(c8dVar.flags, 1)) {
                boolean z = c8dVar.open_external_browser;
                rfd rfdVar2 = this.w5;
                if (z) {
                    l0(rfdVar2.external_exceptions, c8dVar.exception);
                } else {
                    l0(rfdVar2.inapp_exceptions, c8dVar.exception);
                }
            } else {
                l0(this.w5.external_exceptions, c8dVar.exception);
                l0(this.w5.inapp_exceptions, c8dVar.exception);
            }
        } else if (c8dVar.open_external_browser) {
            ArrayList<scd> arrayList = rfdVar.external_exceptions;
            scd scdVar = c8dVar.exception;
            l0(arrayList, scdVar);
            arrayList.add(scdVar);
            l0(this.w5.inapp_exceptions, c8dVar.exception);
        } else {
            ArrayList<scd> arrayList2 = rfdVar.inapp_exceptions;
            scd scdVar2 = c8dVar.exception;
            l0(arrayList2, scdVar2);
            arrayList2.add(scdVar2);
            l0(this.w5.external_exceptions, c8dVar.exception);
        }
        j5(this.w5);
    }

    public final void r0(int i, boolean[] zArr) {
        ArrayList arrayList;
        if (i == 0) {
            return;
        }
        long j = i | 2305843009213693952L;
        bm6 bm6Var = this.W;
        if (((qub) bm6Var.f(j)) instanceof gvb) {
            zArr[0] = false;
            return;
        }
        zArr[0] = true;
        gvb gvbVar = new gvb();
        gvbVar.id = j;
        gvbVar.peer = new TLObject();
        ?? tLObject = new TLObject();
        gvbVar.folder = tLObject;
        tLObject.id = i;
        tLObject.title = rf6.M0(2131754089, null);
        gvbVar.pinned = true;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            arrayList = this.y;
            if (i2 >= arrayList.size()) {
                break;
            }
            qub qubVar = (qub) arrayList.get(i2);
            if (!qubVar.pinned) {
                if (qubVar.id != this.x2) {
                    break;
                }
            } else {
                i3 = Math.max(qubVar.pinnedNum, i3);
            }
            i2++;
        }
        gvbVar.pinnedNum = i3 + 1;
        fmd fmdVar = new fmd();
        fmdVar.dialogs.add(gvbVar);
        getMessagesStorage().j1(fmdVar, 1);
        bm6Var.k(j, gvbVar);
        arrayList.add(0, gvbVar);
    }

    public final boolean r2(long j) {
        if (j < 0) {
            return gd2.Y(O0(Long.valueOf(-j)));
        }
        return false;
    }

    public final void r3(int i, s8d s8dVar, boolean z) {
        wi7 messagesStorage = getMessagesStorage();
        if (s8dVar == null) {
            messagesStorage.getClass();
        } else {
            messagesStorage.a.b(new vs1(messagesStorage, s8dVar, z, i, (byte) 9));
        }
    }

    public final void r4(ArrayList arrayList, long j) {
        if (j != 0 || (arrayList != null && !arrayList.isEmpty())) {
            gbe gbeVar = new gbe();
            bm6 bm6Var = this.H4;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    h4c n1 = n1(((qub) arrayList.get(i)).id);
                    if (!(n1 instanceof j4c) || n1.access_hash != 0) {
                        ?? tLObject = new TLObject();
                        tLObject.peer = n1;
                        long m = nth.m(n1);
                        Long l = (Long) bm6Var.f(m);
                        if (l == null || System.currentTimeMillis() - l.longValue() > 240000) {
                            gbeVar.peers.add(tLObject);
                            bm6Var.k(m, Long.valueOf(System.currentTimeMillis()));
                        }
                    }
                }
            } else {
                h4c n12 = n1(j);
                if (!(n12 instanceof j4c) || n12.access_hash != 0) {
                    ?? tLObject2 = new TLObject();
                    tLObject2.peer = n12;
                    long m2 = nth.m(n12);
                    Long l2 = (Long) bm6Var.f(m2);
                    if (l2 == null || System.currentTimeMillis() - l2.longValue() > 240000) {
                        gbeVar.peers.add(tLObject2);
                        bm6Var.k(m2, Long.valueOf(System.currentTimeMillis()));
                    }
                } else {
                    return;
                }
            }
            if (gbeVar.peers.isEmpty()) {
                return;
            }
            getConnectionsManager().sendRequest(gbeVar, new ja7(this, (byte) 26));
        }
    }

    public final boolean r5(s8d s8dVar) {
        if (s8dVar != null && s8dVar.id == this.r4.u3.f()) {
            return true;
        }
        String str = (String) this.r4.e2.g;
        int hashCode = str.hashCode();
        if (hashCode != -1609594047) {
            if (hashCode != -318452137) {
                if (hashCode == 270940796) {
                    str.equals("disabled");
                }
            } else if (str.equals("premium") && s8dVar != null && s8dVar.premium) {
                return true;
            } else {
                return false;
            }
        } else if (str.equals("enabled")) {
            return true;
        }
        return false;
    }

    public final void s(d8d d8dVar) {
        rfd rfdVar = this.w5;
        if (rfdVar == null) {
            return;
        }
        rfdVar.open_external_browser = d8dVar.open_external_browser;
        rfdVar.display_close_button = d8dVar.display_close_button;
        j5(rfdVar);
    }

    public final Runnable s0(long j, int i, vf7 vf7Var) {
        int i2;
        long j2;
        int i3;
        int i4;
        gg7 gg7Var;
        SharedPreferences sharedPreferences = w1(this.currentAccount).c4;
        if (i == 0) {
            i2 = sharedPreferences.getInt("diditem" + j, 0);
        } else {
            i2 = i;
        }
        int generateClassGuid = ConnectionsManager.generateClassGuid();
        if (nth.y(j)) {
            j2 = -j;
        } else {
            j2 = 0;
        }
        if (j2 != 0 && getMessagesController().O0(Long.valueOf(j2)) == null) {
            boolean[] zArr = new boolean[1];
            Runnable[] runnableArr = new Runnable[1];
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new eb7(this, zArr, messagesStorage, j2, runnableArr, j, i2, vf7Var));
            return new fb7(zArr, runnableArr, (byte) 0);
        }
        if (pm.S1()) {
            i3 = 30;
        } else {
            i3 = 20;
        }
        int i5 = i3;
        int i6 = i2;
        ef7 ef7Var = new ef7(this, generateClassGuid, i5, i6, j, vf7Var);
        getNotificationCenter().a(ef7Var, ws7.G);
        getNotificationCenter().a(ef7Var, ws7.H);
        if (i6 != 0) {
            gg7Var = this;
            i4 = generateClassGuid;
            gg7Var.k3(j, 0L, true, i5, i6, 0, true, 0, i4, 3, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        } else {
            i4 = generateClassGuid;
            gg7Var = this;
            gg7Var.k3(j, 0L, true, i5, i6, 0, true, 0, i4, 2, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        }
        return new gb7(gg7Var, i4, (byte) 0);
    }

    public final w7c s1(long j) {
        return u1(b2(Long.valueOf(j)));
    }

    public final boolean s2(long j, long j2) {
        return t2(j, j2, null);
    }

    public final void s3() {
        pm.r(this.v5);
        rfd rfdVar = this.w5;
        gf7 gf7Var = this.x5;
        if (rfdVar == null) {
            gf7Var.e(this.currentAccount, null, new mb7(this, (byte) 0));
        }
        gf7Var.d(this.currentAccount, null);
        gf7Var.c(this.currentAccount, null, new ae7(this, (byte) 2));
    }

    public final void s4(h4c h4cVar, long j) {
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (j == 0) {
            try {
                nativeByteBuffer = new NativeByteBuffer(h4cVar.getObjectSize() + 4);
            } catch (Exception e) {
                nativeByteBuffer = null;
                exc = e;
            }
            try {
                nativeByteBuffer.writeInt32(22);
                h4cVar.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                exc = e2;
                qe4.g(exc, true);
                j = getMessagesStorage().B(nativeByteBuffer);
                long j2 = j;
                ?? tLMethod = new TLMethod();
                tLMethod.peer = h4cVar;
                tLMethod.limit = 1;
                getConnectionsManager().sendRequest(tLMethod, new ec7(this, h4cVar, j2, (byte) 12));
            }
            j = getMessagesStorage().B(nativeByteBuffer);
        }
        long j22 = j;
        ?? tLMethod2 = new TLMethod();
        tLMethod2.peer = h4cVar;
        tLMethod2.limit = 1;
        getConnectionsManager().sendRequest(tLMethod2, new ec7(this, h4cVar, j22, (byte) 12));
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
        getConnectionsManager().sendRequest(tLMethod, new xu(this, j, i));
    }

    public final w7c t1(h4c h4cVar) {
        if (h4cVar == null) {
            return new TLObject();
        }
        if (h4cVar instanceof q4c) {
            return new TLObject();
        }
        if (h4cVar.access_hash == 0) {
            s8d b2 = b2(Long.valueOf(h4cVar.user_id));
            if (b2.access_hash == 0 && b2.fromMessageDialogId != 0 && b2.fromMessageId != 0) {
                ?? tLObject = new TLObject();
                tLObject.user_id = h4cVar.user_id;
                tLObject.peer = n1(b2.fromMessageDialogId);
                tLObject.msg_id = b2.fromMessageId;
                return tLObject;
            }
        }
        ?? tLObject2 = new TLObject();
        tLObject2.user_id = h4cVar.user_id;
        tLObject2.access_hash = h4cVar.access_hash;
        return tLObject2;
    }

    public final boolean t2(long j, long j2, iqb iqbVar) {
        Boolean bool;
        StringBuilder sb = new StringBuilder("notify2_");
        boolean z = false;
        sb.append(vu7.r(j, j2, false));
        String sb2 = sb.toString();
        SharedPreferences sharedPreferences = this.c4;
        int i = sharedPreferences.getInt(sb2, -1);
        if (i == -1) {
            if (iqbVar != null) {
                if (gd2.T(iqbVar) && !iqbVar.megagroup) {
                    z = true;
                }
                bool = Boolean.valueOf(z);
            } else {
                bool = null;
            }
            Boolean bool2 = bool;
            if (j2 != 0) {
                return t2(j, 0L, iqbVar);
            }
            return !getNotificationsController().A(j, bool2, false, false);
        } else if (i == 2) {
            return true;
        } else {
            if (i == 3) {
                if (sharedPreferences.getInt("notifyuntil_" + vu7.r(j, j2, false), 0) >= getConnectionsManager().getCurrentTime()) {
                    return true;
                }
            }
            return false;
        }
    }

    public final void t3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg7.t3():void");
    }

    public final void t4(long j, HashMap hashMap, int i) {
        boolean z;
        HashMap hashMap2;
        bm6 bm6Var;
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
            bm6Var = this.E1;
        } else if (z2) {
            hashMap2 = this.F1;
            bm6Var = this.G1;
        } else {
            hashMap2 = this.B1;
            bm6Var = this.C1;
        }
        HashMap hashMap3 = hashMap2;
        bm6 bm6Var2 = bm6Var;
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            ArrayList arrayList = (ArrayList) entry.getValue();
            ArrayList arrayList2 = (ArrayList) hashMap3.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                hashMap3.put(str, arrayList2);
            }
            arrayList2.addAll(arrayList);
            pce pceVar = new pce();
            pceVar.message = str;
            getConnectionsManager().sendRequest(pceVar, new l65(this, hashMap3, str, bm6Var2, j, i));
        }
    }

    public final void t5(long j, boolean z, boolean z2, boolean z3) {
        ?? tLMethod = new TLMethod();
        tLMethod.channel = j1(j);
        tLMethod.enabled = z;
        tLMethod.tabs = z2;
        tLMethod.sidebar = z3;
        getConnectionsManager().sendRequest(tLMethod, new ja7(this, (byte) 19), 64);
        getNotificationCenter().k(ws7.A5, Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3));
    }

    public final void u(long j) {
        iqb O0;
        s8d s8dVar = null;
        if (j > 0) {
            s8d b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                s8dVar = b2;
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
        if (s8dVar != null) {
            if (s8dVar.bot) {
                getMediaDataController().Q1(j);
            } else {
                getMediaDataController().S1(j);
            }
        }
        int i = this.D0;
        if (i >= 0) {
            this.D0 = i + 1;
        }
        getNotificationCenter().k(ws7.i0, new Object[0]);
        ?? tLMethod = new TLMethod();
        if (s8dVar != null) {
            tLMethod.id = q1(s8dVar);
        } else {
            tLMethod.id = o1(O0);
        }
        getConnectionsManager().sendRequest(tLMethod, new mf1((byte) 2));
    }

    public final w7c u1(s8d s8dVar) {
        if (s8dVar == null) {
            return new TLObject();
        }
        if (s8dVar.id == getUserConfig().e()) {
            return new TLObject();
        }
        if (s8dVar.access_hash == 0 && s8dVar.fromMessageDialogId != 0 && s8dVar.fromMessageId != 0) {
            ?? tLObject = new TLObject();
            tLObject.user_id = s8dVar.id;
            tLObject.peer = n1(s8dVar.fromMessageDialogId);
            tLObject.msg_id = s8dVar.fromMessageId;
            return tLObject;
        }
        ?? tLObject2 = new TLObject();
        tLObject2.user_id = s8dVar.id;
        tLObject2.access_hash = s8dVar.access_hash;
        return tLObject2;
    }

    public final boolean u2(long j, long j2) {
        return this.c4.getBoolean("sound_enabled_" + vu7.r(j, j2, false), true);
    }

    public final void u3(long r18, int r20, int r21, int r22, boolean r23, long r24, int r26, boolean r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg7.u3(long, int, int, int, boolean, long, int, boolean, int):void");
    }

    public final void u4(ArrayList arrayList, long j) {
        int i = 0;
        int i2 = this.Z.get(j, 0);
        if (i2 != 0) {
            int size = arrayList.size();
            while (i < size) {
                if (((fac) arrayList.get(i)).id <= i2) {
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
        getConnectionsManager().sendRequest(tLMethod, new ja7(this, (byte) 14), 64);
    }

    public final sca v(long j) {
        ArrayList<eub> arrayList;
        lqb P0 = P0(j);
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        if (P0 != null && (arrayList = P0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                eub eubVar = arrayList.get(i2);
                i2++;
                eub eubVar2 = eubVar;
                long n = nth.n(eubVar2.peer);
                iqb O0 = O0(Long.valueOf(-n));
                s8d b2 = b2(Long.valueOf(n));
                if (O0 != null || b2 != null) {
                    arrayList2.add(new lf7(O0, eubVar2, U0(n), b2));
                }
            }
        }
        sca scaVar = new sca((byte) 10);
        ArrayList arrayList3 = (ArrayList) scaVar.d;
        ArrayList arrayList4 = (ArrayList) scaVar.e;
        ArrayList arrayList5 = (ArrayList) scaVar.c;
        ArrayList arrayList6 = (ArrayList) scaVar.b;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            lf7 lf7Var = (lf7) obj;
            int c = qoh.c(lf7Var.b, lf7Var.a, lf7Var.d, lf7Var.c);
            if (c == 1) {
                arrayList6.add(lf7Var);
            } else if (c == 2) {
                arrayList5.add(lf7Var);
            } else if (c == 4) {
                arrayList4.add(lf7Var);
            } else if (c == 3) {
                arrayList3.add(lf7Var);
            }
        }
        ac7 ac7Var = this.A4;
        Collections.sort(arrayList6, ac7Var);
        Collections.sort(arrayList5, ac7Var);
        Collections.sort(arrayList3, ac7Var);
        Collections.sort(arrayList4, ac7Var);
        return scaVar;
    }

    public final void v0(ynd yndVar) {
        ?? tLObject;
        int size = yndVar.dialogs.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            qub qubVar = yndVar.dialogs.get(i2);
            if (qubVar instanceof gvb) {
                gvb gvbVar = (gvb) qubVar;
                long n = nth.n(qubVar.peer);
                if (gvbVar.top_message != 0 && n != 0) {
                    int size2 = yndVar.messages.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        fac facVar = yndVar.messages.get(i3);
                        if (n == z77.E0(facVar) && qubVar.top_message == facVar.id) {
                            ?? tLObject2 = new TLObject();
                            tLObject2.peer = qubVar.peer;
                            tLObject2.top_message = qubVar.top_message;
                            tLObject2.folder_id = gvbVar.folder.id;
                            tLObject2.flags |= 16;
                            yndVar.dialogs.add(tLObject2);
                            bnc bncVar = qubVar.peer;
                            if (bncVar instanceof snc) {
                                tLObject = new TLObject();
                                tLObject.channel_id = qubVar.peer.channel_id;
                                int size3 = yndVar.chats.size();
                                while (true) {
                                    if (i >= size3) {
                                        break;
                                    }
                                    iqb iqbVar = yndVar.chats.get(i);
                                    if (iqbVar.id == tLObject.channel_id) {
                                        tLObject.access_hash = iqbVar.access_hash;
                                        break;
                                    }
                                    i++;
                                }
                            } else if (bncVar instanceof unc) {
                                tLObject = new TLObject();
                                tLObject.chat_id = qubVar.peer.chat_id;
                            } else {
                                tLObject = new TLObject();
                                tLObject.user_id = qubVar.peer.user_id;
                                int size4 = yndVar.users.size();
                                while (true) {
                                    if (i >= size4) {
                                        break;
                                    }
                                    s8d s8dVar = yndVar.users.get(i);
                                    if (s8dVar.id == tLObject.user_id) {
                                        tLObject.access_hash = s8dVar.access_hash;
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
                yndVar.dialogs.remove(gvbVar);
            }
        }
    }

    public final boolean v2(long j) {
        if (j <= 0 || !zo6.y("dialog_bar_spam", j, this.c4, false)) {
            return false;
        }
        return true;
    }

    public final void v3(long j, h4c h4cVar, long j2) {
        gg7 gg7Var;
        long j3;
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        qub qubVar = (qub) this.W.f(j);
        NativeByteBuffer nativeByteBuffer2 = null;
        if (qubVar != null) {
            qubVar.unread_mark = true;
            if (qubVar.unread_count == 0) {
                gg7Var = this;
                j3 = j;
                gg7Var.t2(j3, 0L, null);
            } else {
                gg7Var = this;
                j3 = j;
            }
            gg7Var.getNotificationCenter().k(2, 256);
            gg7Var.getMessagesStorage().M1(j3, true);
            if (gg7Var.m0()) {
                gg7Var.m5(null);
                gg7Var.getNotificationCenter().k(ws7.r, new Object[0]);
            }
        } else {
            gg7Var = this;
            j3 = j;
        }
        if (!nth.B(j3)) {
            ?? tLMethod = new TLMethod();
            tLMethod.unread = true;
            if (h4cVar == null) {
                h4cVar = gg7Var.n1(j3);
            }
            if (!(h4cVar instanceof p4c)) {
                ?? tLObject = new TLObject();
                tLObject.peer = h4cVar;
                tLMethod.peer = tLObject;
                if (j2 == 0) {
                    try {
                        nativeByteBuffer = new NativeByteBuffer(h4cVar.getObjectSize() + 12);
                    } catch (Exception e) {
                        exc = e;
                    }
                    try {
                        nativeByteBuffer.writeInt32(9);
                        nativeByteBuffer.writeInt64(j3);
                        h4cVar.serializeToStream(nativeByteBuffer);
                    } catch (Exception e2) {
                        exc = e2;
                        nativeByteBuffer2 = nativeByteBuffer;
                        qe4.g(exc, true);
                        nativeByteBuffer = nativeByteBuffer2;
                        j2 = gg7Var.getMessagesStorage().B(nativeByteBuffer);
                        gg7Var.getConnectionsManager().sendRequest(tLMethod, new ma7(gg7Var, j2, (byte) 8));
                    }
                    j2 = gg7Var.getMessagesStorage().B(nativeByteBuffer);
                }
                gg7Var.getConnectionsManager().sendRequest(tLMethod, new ma7(gg7Var, j2, (byte) 8));
            }
        }
    }

    public final void v4(qub qubVar) {
        if (qubVar == null) {
            return;
        }
        long j = qubVar.id;
        if (this.I.remove(qubVar) && nth.x(qubVar)) {
            Utilities.d.b(new ce7(this, j, (byte) 7));
        }
        this.y.remove(qubVar);
        this.K.remove(qubVar);
        this.L.remove(qubVar);
        this.J.remove(qubVar);
        this.M.remove(qubVar);
        this.P.remove(qubVar);
        this.N.remove(qubVar);
        this.O.remove(qubVar);
        this.H.remove(qubVar);
        int i = 0;
        while (true) {
            mf7[] mf7VarArr = this.Q;
            if (i >= mf7VarArr.length) {
                break;
            }
            mf7 mf7Var = mf7VarArr[i];
            if (mf7Var != null) {
                mf7Var.k.remove(qubVar);
                this.Q[i].l.remove(qubVar);
            }
            i++;
        }
        this.w4.remove(qubVar);
        this.W.l(j);
        ArrayList arrayList = (ArrayList) this.w.get(qubVar.folder_id);
        if (arrayList != null) {
            arrayList.remove(qubVar);
        }
        w4(qubVar);
    }

    public final void v5(final long j, final long j2, boolean z, boolean z2, final boolean z3, final Runnable runnable, final Runnable runnable2) {
        w7c w7cVar;
        ?? tLMethod = new TLMethod();
        tLMethod.channel = j1(j);
        tLMethod.enabled = z;
        tLMethod.apply_to_invites = z2;
        if (z3) {
            if (j2 != 0) {
                w7cVar = s1(j2);
            } else {
                w7cVar = new TLObject();
            }
            tLMethod.guard_bot = w7cVar;
        }
        getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, jxb jxbVar) {
                Runnable runnable3 = runnable;
                if (tLObject != null) {
                    gg7 gg7Var = gg7.this;
                    gg7Var.d4((g8d) tLObject, false);
                    pm.i3(new qe7(gg7Var, z3, j, j2, (byte) 0), 100L);
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                } else if (jxbVar != null && !"CHAT_NOT_MODIFIED".equals(jxbVar.text)) {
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

    public final boolean w0(mf7 mf7Var) {
        if (mf7Var != null) {
            if ((mf7Var.g & 64) == 0) {
                if (this.u4.contains(Integer.valueOf(mf7Var.a))) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean w2(qub qubVar) {
        iqb iqbVar;
        if (qubVar != null) {
            if (!qubVar.unread_mark) {
                boolean z = qubVar instanceof fvb;
                long j = qubVar.id;
                if (z) {
                    rd6 S0 = S0(-j);
                    if (S0.a > 0 || S0.b > 0) {
                    }
                } else {
                    if (j < 0) {
                        iqbVar = O0(Long.valueOf(-j));
                    } else {
                        iqbVar = null;
                    }
                    if (iqbVar != null && (iqbVar.forum || (iqbVar.monoforum && gd2.A(this.currentAccount, iqbVar, 24)))) {
                        long j2 = iqbVar.id;
                        r5f r5fVar = this.m4;
                        if (r5fVar.m(j2) == null) {
                            if (qubVar.unread_count > 0 || (qubVar.unread_mentions_count > 0 && !iqbVar.monoforum)) {
                            }
                        } else {
                            r5fVar.i(iqbVar.id);
                            int[] iArr = r5f.w;
                            if (iArr[0] > 0 || (iArr[1] > 0 && !iqbVar.monoforum)) {
                            }
                        }
                    } else if (qubVar.unread_count > 0 || (qubVar.unread_mentions_count > 0 && !gd2.p0(iqbVar))) {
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
                z77 z77Var = (z77) arrayList2.get(i);
                if (z77Var != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        } else if (z77Var.j1() == ((Integer) arrayList.get(i2)).intValue()) {
                            z77Var.Z = true;
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
    }

    public final void w4(qub qubVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        long j = qubVar.id;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        bm6 bm6Var = this.x;
        if (i > 0) {
            s8d b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                long j2 = b2.linked_community_id;
                if (j2 != 0 && (arrayList2 = (ArrayList) bm6Var.f(j2)) != null) {
                    arrayList2.remove(qubVar);
                    return;
                }
                return;
            }
            return;
        }
        iqb O0 = O0(Long.valueOf(-j));
        if (O0 != null) {
            long j3 = O0.linked_community_id;
            if (j3 != 0 && (arrayList = (ArrayList) bm6Var.f(j3)) != null) {
                arrayList.remove(qubVar);
            }
        }
    }

    public final void w5(long j, int i, boolean z, xo2 xo2Var) {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = n1(j);
        tLMethod.enabled = z;
        if (i > 0) {
            tLMethod.request_msg_id = i;
            tLMethod.flags |= 1;
        }
        getConnectionsManager().sendRequestTyped(tLMethod, null, new cd7(this, xo2Var, (byte) 0), 64);
    }

    public final boolean x(qub qubVar) {
        if (qubVar != null) {
            if (!nth.B(qubVar.id)) {
                boolean x = nth.x(qubVar);
                long j = qubVar.id;
                if (x) {
                    iqb O0 = O0(Long.valueOf(-j));
                    if (!gd2.X(this.currentAccount, O0)) {
                        if (O0 != null && O0.megagroup) {
                            if (O0.gigagroup && !gd2.N(O0)) {
                                return false;
                            }
                            return true;
                        } else if (!gd2.N(O0) || !gd2.w(5, O0)) {
                            return false;
                        } else {
                            return true;
                        }
                    }
                    return false;
                } else if (j > 0) {
                    if (gd2.v0(this.currentAccount, b2(Long.valueOf(j)))) {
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

    public final dpd x0(dpd dpdVar) {
        if (R3() && dpdVar != null) {
            int i = 0;
            for (int i2 = 0; i2 < dpdVar.documents.size(); i2++) {
                try {
                    if (z77.k4(dpdVar.documents.get(i2))) {
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(dpdVar.getObjectSize());
                        dpdVar.serializeToStream(nativeByteBuffer);
                        nativeByteBuffer.position(0);
                        dpd dpdVar2 = new dpd();
                        nativeByteBuffer.readInt32(true);
                        dpdVar2.readParams(nativeByteBuffer, true);
                        nativeByteBuffer.reuse();
                        while (i < dpdVar2.documents.size()) {
                            try {
                                if (z77.k4(dpdVar2.documents.get(i))) {
                                    dpdVar2.documents.remove(i);
                                    dpdVar2.packs.remove(i);
                                    i--;
                                    if (dpdVar2.documents.isEmpty()) {
                                        return null;
                                    }
                                }
                                i++;
                            } catch (Exception e) {
                                e = e;
                                dpdVar = dpdVar2;
                                e.printStackTrace();
                                return dpdVar;
                            }
                        }
                        return dpdVar2;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
            return dpdVar;
        }
        return dpdVar;
    }

    public final int x1() {
        qs2 qs2Var;
        boolean p = getUserConfig().p();
        us usVar = this.r4;
        if (p) {
            qs2Var = usVar.y0;
        } else {
            qs2Var = usVar.x0;
        }
        return qs2Var.f();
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
        pm.h3(new ce7(this, j, (byte) 8));
    }

    public final void x4(mf7 mf7Var) {
        this.L0.remove(mf7Var);
        this.O0.remove(mf7Var.a);
        Integer valueOf = Integer.valueOf(mf7Var.a);
        HashSet hashSet = this.u4;
        if (hashSet.remove(valueOf)) {
            P4();
        }
        if (hashSet.contains(0)) {
            m5(null);
        }
        getNotificationCenter().k(ws7.P2, new Object[0]);
    }

    public final void x5(long j, boolean z) {
        ?? tLMethod = new TLMethod();
        tLMethod.community = j1(j);
        tLMethod.collapsed = z;
        iqb O0 = O0(Long.valueOf(j));
        if (O0 != null) {
            O0.collapsed_in_dialogs = z;
            f4(true, O0);
            m5(null);
            getNotificationCenter().k(ws7.c6, Long.valueOf(j), Boolean.valueOf(z));
            getNotificationCenter().k(ws7.r, new Object[0]);
        }
        getConnectionsManager().sendRequestTypedAndProcessUpdates(tLMethod, new mc((byte) 0), new dr0((byte) 2));
    }

    public final void y(long j, int i, long j2) {
        bm6 bm6Var;
        bm6 bm6Var2;
        if (i >= 0) {
            bm6[] bm6VarArr = this.e0;
            if (i < bm6VarArr.length && (bm6Var = bm6VarArr[i]) != null && (bm6Var2 = (bm6) bm6Var.f(j)) != null) {
                bm6Var2.l(j2);
                if (bm6Var2.m() == 0) {
                    bm6Var.l(j);
                }
            }
        }
    }

    public final ArrayList y0(ArrayList arrayList) {
        if (!R3()) {
            return arrayList;
        }
        int i = 0;
        while (i < arrayList.size()) {
            dpd x0 = w1(this.currentAccount).x0((dpd) arrayList.get(i));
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

    public final iqb y1(long j) {
        iqb O0;
        iqb O02;
        iqb O03 = O0(Long.valueOf(j));
        if (O03 != null && (O02 = O0(Long.valueOf(O03.linked_monoforum_id))) != null) {
            return O02;
        }
        Long l = (Long) this.f.get(Long.valueOf(j));
        if (l != null && (O0 = O0(l)) != null) {
            return O0;
        }
        return null;
    }

    public final boolean y2(mf7 mf7Var) {
        if (mf7Var != null && (mf7Var.g & 64) == 0) {
            if (this.u4.contains(Integer.valueOf(mf7Var.a))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void y3(long j, int i, long j2) {
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new mh7(messagesStorage, i, -j, j2, (byte) 0));
        if (j != 0) {
            c3e c3eVar = new c3e();
            c3eVar.channel = j1(j);
            c3eVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(c3eVar, new mf1((byte) 2));
            return;
        }
        gde gdeVar = new gde();
        gdeVar.id.add(Integer.valueOf(i));
        getConnectionsManager().sendRequest(gdeVar, new ja7(this, (byte) 18));
    }

    public final void y4(int i) {
        long j = i | 2305843009213693952L;
        bm6 bm6Var = this.W;
        qub qubVar = (qub) bm6Var.f(j);
        if (qubVar == null) {
            return;
        }
        bm6Var.l(j);
        this.y.remove(qubVar);
        m5(null);
        getNotificationCenter().k(ws7.r, new Object[0]);
        getNotificationCenter().k(ws7.f0, Integer.valueOf(i));
    }

    public final void y5(Runnable runnable, long j) {
        iqb O0;
        ?? tLMethod = new TLMethod();
        s8d s8dVar = null;
        if (j > 0) {
            s8d b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                s8dVar = b2;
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
        if (s8dVar != null) {
            tLMethod.id = q1(s8dVar);
        } else {
            tLMethod.id = o1(O0);
        }
        getNotificationCenter().k(ws7.i0, new Object[0]);
        getConnectionsManager().sendRequest(tLMethod, new zg5(runnable, (byte) 9));
    }

    public final void z(long j, j0c j0cVar, k1c k1cVar, k1c k1cVar2, dbd dbdVar, double d, String str, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, u65 u65Var) {
        j0c j0cVar2;
        TLMethod<?> tLMethod;
        if (j0cVar != null) {
            j0cVar2 = j0cVar;
        } else if (k1cVar == null && k1cVar2 == null && dbdVar == null) {
            j0cVar2 = new TLObject();
        } else {
            ?? tLObject = new TLObject();
            if (k1cVar != null) {
                tLObject.file = k1cVar;
                tLObject.flags |= 1;
            }
            if (k1cVar2 != null) {
                tLObject.video = k1cVar2;
                int i = tLObject.flags;
                tLObject.video_start_ts = d;
                tLObject.flags = i | 6;
            }
            if (dbdVar != null) {
                tLObject.video_emoji_markup = dbdVar;
                tLObject.flags |= 8;
            }
            j0cVar2 = tLObject;
        }
        if (gd2.S(this.currentAccount, j)) {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.channel = j1(j);
            tLMethod2.photo = j0cVar2;
            tLMethod = tLMethod2;
        } else {
            ?? tLMethod3 = new TLMethod();
            tLMethod3.chat_id = j;
            tLMethod3.photo = j0cVar2;
            tLMethod = tLMethod3;
        }
        getConnectionsManager().sendRequest(tLMethod, new na7(this, j0cVar, fileLocation, fileLocation2, str, j, u65Var), 64);
    }

    public final void z1(final long j, final long j2, final int i, final boolean z, final au2 au2Var) {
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
                throw new UnsupportedOperationException("Method not decompiled: defpackage.bd7.run():void");
            }
        });
    }

    public final boolean z2(long j) {
        if (j < 0) {
            iqb O0 = O0(Long.valueOf(-j));
            if (O0 != null && O0.forum) {
                return true;
            }
            return false;
        }
        return iif.w(b2(Long.valueOf(j)));
    }

    public final void z3(long j, long j2) {
        if (!nth.B(j) && j != getUserConfig().e()) {
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new mh7(messagesStorage, j2, j, 0, (byte) 1));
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
        qub qubVar = this.v2;
        if (qubVar == null) {
            return;
        }
        long j = qubVar.id;
        if (j < 0) {
            iqb O0 = O0(Long.valueOf(-j));
            if (gd2.r0(O0) || O0.restricted) {
                v4(this.v2);
            }
        } else {
            v4(qubVar);
        }
        this.v2 = null;
        m5(null);
        getNotificationCenter().k(ws7.r, new Object[0]);
    }

    public final void z5(long j, rwb rwbVar, nxc nxcVar, y78 y78Var) {
        boolean z;
        rwb rwbVar2;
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
        if ((rwbVar instanceof wwb) && qp8.B(nxcVar)) {
            rwbVar2 = q0(nxcVar);
        } else {
            rwbVar2 = rwbVar;
        }
        if (z) {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.emoji_status = rwbVar;
            s8d f = getUserConfig().f();
            tLMethod = tLMethod2;
            if (f != null) {
                f.emoji_status = rwbVar2;
                getNotificationCenter().k(ws7.v5, f);
                tLMethod = tLMethod2;
            }
        } else {
            ?? tLMethod3 = new TLMethod();
            long j2 = -j;
            tLMethod3.channel = j1(j2);
            tLMethod3.emoji_status = rwbVar;
            iqb O0 = O0(Long.valueOf(j2));
            tLMethod = tLMethod3;
            if (O0 != null) {
                O0.flags |= 512;
                O0.emoji_status = rwbVar2;
                f4(true, O0);
                tLMethod = tLMethod3;
            }
        }
        getMessagesController().C5(j, rwbVar2);
        getNotificationCenter().k(2, 524288);
        getConnectionsManager().sendRequest(tLMethod, new vj1(this, z, y78Var, (byte) 9));
    }
}
