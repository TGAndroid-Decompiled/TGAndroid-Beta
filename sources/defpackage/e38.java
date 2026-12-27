package defpackage;

import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.telegram.messenger.a;
public final class e38 {
    public static final int A = 12;
    public static final int A0 = 64;
    public static final int A1 = 116;
    public static final int A2 = 171;
    public static final int A3 = 224;
    public static final int A4 = 278;
    public static final int A5 = 330;
    public static final int B = 13;
    public static final int B0 = 65;
    public static final int B1 = 117;
    public static final int B2 = 172;
    public static final int B3 = 225;
    public static final int B4 = 279;
    public static final int B5 = 331;
    public static final int C = 14;
    public static final int C0 = 66;
    public static final int C1 = 118;
    public static final int C2 = 173;
    public static final int C3 = 226;
    public static final int C4 = 280;
    public static final int C5 = 332;
    public static final int D = 15;
    public static final int D0 = 67;
    public static final int D1 = 119;
    public static final int D2 = 174;
    public static final int D3 = 227;
    public static final int D4 = 281;
    public static final int D5 = 333;
    public static final int E = 16;
    public static final int E0 = 68;
    public static final int E1 = 120;
    public static final int E2 = 175;
    public static final int E3 = 228;
    public static final int E4 = 282;
    public static final int E5 = 334;
    public static final int F = 17;
    public static final int F0 = 69;
    public static final int F1 = 121;
    public static final int F2 = 176;
    public static final int F3 = 229;
    public static final int F4 = 283;
    public static final int F5 = 335;
    public static final int G = 18;
    public static final int G0 = 70;
    public static final int G1 = 122;
    public static final int G2 = 177;
    public static final int G3 = 230;
    public static final int G4 = 284;
    public static final int G5 = 336;
    public static final int H = 19;
    public static final int H0 = 71;
    public static final int H1 = 124;
    public static final int H2 = 178;
    public static final int H3 = 231;
    public static final int H4 = 285;
    public static final int H5 = 337;
    public static final int I = 20;
    public static final int I0 = 72;
    public static final int I1 = 125;
    public static final int I2 = 179;
    public static final int I3 = 232;
    public static final int I4 = 286;
    public static final int I5 = 338;
    public static final int J = 21;
    public static final int J0 = 73;
    public static final int J1 = 126;
    public static final int J2 = 180;
    public static final int J3 = 233;
    public static final int J4 = 287;
    public static final int J5 = 339;
    public static final int K = 22;
    public static final int K0 = 74;
    public static final int K1 = 127;
    public static final int K2 = 181;
    public static final int K3 = 235;
    public static final int K4 = 288;
    public static final int K5 = 340;
    public static final int L = 23;
    public static final int L0 = 75;
    public static final int L1 = 128;
    public static final int L2 = 182;
    public static final int L3 = 236;
    public static final int L4 = 289;
    public static final int L5 = 341;
    public static final int M = 24;
    public static final int M0 = 76;
    public static final int M1 = 129;
    public static final int M2 = 183;
    public static final int M3 = 237;
    public static final int M4 = 290;
    public static final int M5 = 342;
    public static final int N = 25;
    public static final int N0 = 77;
    public static final int N1 = 130;
    public static final int N2 = 184;
    public static final int N3 = 238;
    public static final int N4 = 291;
    public static final int N5 = 343;
    public static final int O = 26;
    public static final int O0 = 78;
    public static final int O1 = 131;
    public static final int O2 = 185;
    public static final int O3 = 239;
    public static final int O4 = 292;
    public static final int O5 = 344;
    public static final int P = 27;
    public static final int P0 = 79;
    public static final int P1 = 132;
    public static final int P2 = 186;
    public static final int P3 = 240;
    public static final int P4 = 293;
    public static final int P5 = 345;
    public static final int Q = 28;
    public static final int Q0 = 80;
    public static final int Q1 = 133;
    public static final int Q2 = 187;
    public static final int Q3 = 242;
    public static final int Q4 = 294;
    public static final int Q5 = 346;
    public static final int R = 29;
    public static final int R0 = 81;
    public static final int R1 = 134;
    public static final int R2 = 188;
    public static final int R3 = 243;
    public static final int R4 = 295;
    public static final int R5 = 347;
    public static final int S = 30;
    public static final int S0 = 82;
    public static final int S1 = 135;
    public static final int S2 = 189;
    public static final int S3 = 244;
    public static final int S4 = 296;
    public static final int S5 = 348;
    public static final int T = 31;
    public static final int T0 = 83;
    public static final int T1 = 138;
    public static final int T2 = 190;
    public static final int T3 = 245;
    public static final int T4 = 297;
    public static final int T5 = 349;
    public static final int U = 32;
    public static final int U0 = 84;
    public static final int U1 = 139;
    public static final int U2 = 191;
    public static final int U3 = 246;
    public static final int U4 = 298;
    public static final int U5 = 350;
    public static final int V = 33;
    public static final int V0 = 85;
    public static final int V1 = 140;
    public static final int V2 = 192;
    public static final int V3 = 247;
    public static final int V4 = 299;
    public static final int V5 = 351;
    public static final int W = 34;
    public static final int W0 = 86;
    public static final int W1 = 141;
    public static final int W2 = 193;
    public static final int W3 = 248;
    public static final int W4 = 300;
    public static final int W5 = 352;
    public static final int X = 35;
    public static final int X0 = 87;
    public static final int X1 = 142;
    public static final int X2 = 194;
    public static final int X3 = 249;
    public static final int X4 = 301;
    public static final int X5 = 353;
    public static final int Y = 36;
    public static final int Y0 = 88;
    public static final int Y1 = 143;
    public static final int Y2 = 195;
    public static final int Y3 = 250;
    public static final int Y4 = 302;
    public static final int Y5 = 354;
    public static final int Z = 37;
    public static final int Z0 = 89;
    public static final int Z1 = 144;
    public static final int Z2 = 196;
    public static final int Z3 = 251;
    public static final int Z4 = 303;
    public static final int Z5 = 355;
    public static final int a0 = 38;
    public static final int a1 = 90;
    public static final int a2 = 145;
    public static final int a3 = 197;
    public static final int a4 = 252;
    public static final int a5 = 304;
    public static final int a6 = 356;
    public static final int b0 = 39;
    public static final int b1 = 91;
    public static final int b2 = 146;
    public static final int b3 = 198;
    public static final int b4 = 253;
    public static final int b5 = 305;
    public static final int b6 = 357;
    public static final int c0 = 40;
    public static final int c1 = 92;
    public static final int c2 = 147;
    public static final int c3 = 199;
    public static final int c4 = 254;
    public static final int c5 = 306;
    public static final int c6 = 358;
    public static final int d0 = 41;
    public static final int d1 = 93;
    public static final int d2 = 148;
    public static final int d3 = 200;
    public static final int d4 = 255;
    public static final int d5 = 307;
    public static final int d6 = 359;
    public static final int e0 = 42;
    public static final int e1 = 94;
    public static final int e2 = 149;
    public static final int e3 = 201;
    public static final int e4 = 256;
    public static final int e5 = 308;
    public static boolean e6 = false;
    public static final int f0 = 43;
    public static final int f1 = 95;
    public static final int f2 = 150;
    public static final int f3 = 202;
    public static final int f4 = 257;
    public static final int f5 = 309;
    public static volatile e38[] f6 = new e38[4];
    public static final int g0 = 44;
    public static final int g1 = 96;
    public static final int g2 = 151;
    public static final int g3 = 203;
    public static final int g4 = 258;
    public static final int g5 = 310;
    public static volatile e38 g6 = null;
    public static final int h0 = 45;
    public static final int h1 = 97;
    public static final int h2 = 152;
    public static final int h3 = 204;
    public static final int h4 = 259;
    public static final int h5 = 311;
    public static final int i0 = 46;
    public static final int i1 = 98;
    public static final int i2 = 153;
    public static final int i3 = 205;
    public static final int i4 = 260;
    public static final int i5 = 312;
    public static final int j0 = 47;
    public static final int j1 = 99;
    public static final int j2 = 154;
    public static final int j3 = 206;
    public static final int j4 = 261;
    public static final int j5 = 313;
    public static final int k0 = 48;
    public static final int k1 = 100;
    public static final int k2 = 155;
    public static final int k3 = 207;
    public static final int k4 = 262;
    public static final int k5 = 314;
    public static final int l0 = 49;
    public static final int l1 = 101;
    public static final int l2 = 156;
    public static final int l3 = 208;
    public static final int l4 = 263;
    public static final int l5 = 315;
    public static final int m0 = 50;
    public static final int m1 = 102;
    public static final int m2 = 157;
    public static final int m3 = 209;
    public static final int m4 = 264;
    public static final int m5 = 316;
    public static final int n0 = 51;
    public static final int n1 = 103;
    public static final int n2 = 158;
    public static final int n3 = 210;
    public static final int n4 = 265;
    public static final int n5 = 317;
    public static final int o0 = 52;
    public static final int o1 = 104;
    public static final int o2 = 159;
    public static final int o3 = 211;
    public static final int o4 = 266;
    public static final int o5 = 318;
    public static final int p0 = 53;
    public static final int p1 = 105;
    public static final int p2 = 160;
    public static final int p3 = 212;
    public static final int p4 = 267;
    public static final int p5 = 319;
    public static final int q0 = 54;
    public static final int q1 = 106;
    public static final int q2 = 161;
    public static final int q3 = 213;
    public static final int q4 = 268;
    public static final int q5 = 320;
    public static final int r = 3;
    public static final int r0 = 55;
    public static final int r1 = 107;
    public static final int r2 = 162;
    public static final int r3 = 214;
    public static final int r4 = 269;
    public static final int r5 = 321;
    public static final int s = 4;
    public static final int s0 = 56;
    public static final int s1 = 108;
    public static final int s2 = 163;
    public static final int s3 = 216;
    public static final int s4 = 270;
    public static final int s5 = 322;
    public static final int t = 5;
    public static final int t0 = 57;
    public static final int t1 = 109;
    public static final int t2 = 164;
    public static final int t3 = 217;
    public static final int t4 = 271;
    public static final int t5 = 323;
    public static final int u = 6;
    public static final int u0 = 58;
    public static final int u1 = 110;
    public static final int u2 = 165;
    public static final int u3 = 218;
    public static final int u4 = 272;
    public static final int u5 = 324;
    public static final int v = 7;
    public static final int v0 = 59;
    public static final int v1 = 111;
    public static final int v2 = 166;
    public static final int v3 = 219;
    public static final int v4 = 273;
    public static final int v5 = 325;
    public static final int w = 8;
    public static final int w0 = 60;
    public static final int w1 = 112;
    public static final int w2 = 167;
    public static final int w3 = 220;
    public static final int w4 = 274;
    public static final int w5 = 326;
    public static final int x = 9;
    public static final int x0 = 61;
    public static final int x1 = 113;
    public static final int x2 = 168;
    public static final int x3 = 221;
    public static final int x4 = 275;
    public static final int x5 = 327;
    public static final int y = 10;
    public static final int y0 = 62;
    public static final int y1 = 114;
    public static final int y2 = 169;
    public static final int y3 = 222;
    public static final int y4 = 276;
    public static final int y5 = 328;
    public static final int z = 11;
    public static final int z0 = 63;
    public static final int z1 = 115;
    public static final int z2 = 170;
    public static final int z3 = 223;
    public static final int z4 = 277;
    public static final int z5 = 329;
    public Runnable i;
    public int k;
    public final int o;
    public int p;
    public final SparseArray a = new SparseArray();
    public final SparseArray b = new SparseArray();
    public final SparseArray c = new SparseArray();
    public final ArrayList d = new ArrayList(10);
    public final ArrayList e = new ArrayList(10);
    public final ArrayList f = new ArrayList(10);
    public final ArrayList g = new ArrayList(10);
    public final ArrayList h = new ArrayList(10);
    public int j = 0;
    public int l = 1;
    public final HashSet m = new HashSet();
    public final SparseArray n = new SparseArray();
    public final SparseArray q = new SparseArray();

    public e38(int i) {
        this.o = i;
    }

    public static e38 e() {
        e38 e38Var;
        e38 e38Var2 = g6;
        if (e38Var2 == null) {
            synchronized (e38.class) {
                e38Var = g6;
                if (e38Var == null) {
                    e38Var = new e38(-1);
                    g6 = e38Var;
                }
            }
            return e38Var;
        }
        return e38Var2;
    }

    public static e38 f(int i) {
        e38 e38Var;
        e38 e38Var2 = f6[i];
        if (e38Var2 == null) {
            synchronized (e38.class) {
                e38Var = f6[i];
                if (e38Var == null) {
                    e38[] e38VarArr = f6;
                    e38 e38Var3 = new e38(i);
                    e38VarArr[i] = e38Var3;
                    e38Var = e38Var3;
                }
            }
            return e38Var;
        }
        return e38Var2;
    }

    public static void i(View view) {
        e().h(view, r4, new gi7(view, (byte) 6));
    }

    public final void a(a38 a38Var, int i) {
        a38 a38Var2;
        ArrayList arrayList;
        boolean z6 = a41.a;
        if (Thread.currentThread() == a.d.getLooper().getThread()) {
            if (this.j != 0) {
                ArrayList arrayList2 = (ArrayList) this.c.get(i);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    this.c.put(i, arrayList2);
                }
                arrayList2.add(a38Var);
                return;
            }
            ArrayList arrayList3 = (ArrayList) this.a.get(i);
            ArrayList arrayList4 = arrayList3;
            if (arrayList3 == null) {
                SparseArray sparseArray = this.a;
                if (i != v4 && i != l1 && i != m1) {
                    arrayList = new ArrayList();
                } else {
                    ?? arrayList5 = new ArrayList();
                    arrayList5.a = new HashSet();
                    arrayList = arrayList5;
                }
                sparseArray.put(i, arrayList);
                arrayList4 = arrayList;
            }
            if (a38Var instanceof d38) {
                a38Var2 = (a38) ((d38) a38Var).b.get();
            } else {
                a38Var2 = a38Var;
            }
            if (a38Var2 != null) {
                if (arrayList4 instanceof c38) {
                    HashSet hashSet = ((c38) arrayList4).a;
                    if (hashSet.contains(a38Var2) || hashSet.contains(new d38(null, a38Var2))) {
                        return;
                    }
                } else {
                    int size = arrayList4.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        a38 a38Var3 = (a38) arrayList4.get(i6);
                        if (!a38Var2.equals(a38Var3)) {
                            if ((a38Var3 instanceof d38) && ((d38) a38Var3).b.get() == a38Var2) {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                }
            }
            arrayList4.add(a38Var);
            boolean z7 = a41.a;
            if (!e6 && arrayList4.size() > 1000) {
                e6 = true;
                mk4.g(new RuntimeException(ayb.i(i, "Total observers more than 1000, need check for memory leak. ")), true);
                return;
            }
            return;
        }
        ar4.i("addObserver allowed only from MAIN thread");
    }

    public final void b(a38 a38Var, int i) {
        if (a38Var == null) {
            return;
        }
        a(new d38(this, a38Var), i);
    }

    public final void c() {
        ArrayList arrayList = null;
        this.i = null;
        SparseArray sparseArray = this.n;
        if (sparseArray.size() != 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = Long.MAX_VALUE;
            for (int i = 0; i < sparseArray.size(); i++) {
                long j6 = ((y28) sparseArray.valueAt(i)).b;
                if (elapsedRealtime - j6 > 1000) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(Integer.valueOf(sparseArray.keyAt(i)));
                } else {
                    j = Math.min(j6, j);
                }
            }
            if (arrayList != null) {
                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                    j(((Integer) arrayList.get(i6)).intValue());
                }
            }
            if (j != Long.MAX_VALUE) {
                an.i3(new v28(this, (byte) 1), Math.max(17L, 5017 - (elapsedRealtime - j)));
            }
        }
    }

    public final void d(Runnable runnable) {
        if (g()) {
            this.e.add(runnable);
        } else {
            runnable.run();
        }
    }

    public final boolean g() {
        if (this.k > 0) {
            return true;
        }
        return false;
    }

    public final Runnable h(View view, final int i, final qhe qheVar) {
        if (view != null) {
            ?? r42 = new a38() {
                @Override
                public final void didReceivedNotification(int i6, int i7, Object[] objArr) {
                    if (i6 == i) {
                        qheVar.a(objArr);
                    }
                }
            };
            x28 x28Var = new x28(this, r42, i);
            view.addOnAttachStateChangeListener(x28Var);
            return new tk7(this, view, x28Var, (Object) r42, i, (byte) 24);
        }
        return new wd((byte) 10);
    }

    public final void j(int i) {
        SparseArray sparseArray = this.n;
        y28 y28Var = (y28) sparseArray.get(i);
        sparseArray.delete(i);
        if (y28Var != null) {
            this.k--;
            HashSet hashSet = this.m;
            if (!hashSet.isEmpty()) {
                hashSet.remove(Integer.valueOf(i));
                if (hashSet.isEmpty()) {
                    e().k(m1, 512);
                }
            }
            if (this.k == 0) {
                o();
            }
        }
        if (this.i != null && sparseArray.size() == 0) {
            an.r(this.i);
            this.i = null;
        }
    }

    public final void k(int i, Object... objArr) {
        boolean z6;
        int i6 = l1;
        boolean z7 = true;
        int i7 = m1;
        if (i != i7 && i != i6 && i != v4 && i != s && i != s4 && i != A4 && i != K) {
            z6 = false;
        } else {
            z6 = true;
        }
        ArrayList arrayList = null;
        if (!z6) {
            SparseArray sparseArray = this.n;
            if (sparseArray.size() > 0) {
                int size = sparseArray.size();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                int i8 = 0;
                for (int i9 = 0; i9 < sparseArray.size(); i9++) {
                    y28 y28Var = (y28) sparseArray.valueAt(i9);
                    if (elapsedRealtime - y28Var.b > 5017) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(Integer.valueOf(sparseArray.keyAt(i9)));
                    }
                    int[] iArr = y28Var.a;
                    if (iArr == null) {
                        break;
                    }
                    int i10 = 0;
                    while (true) {
                        if (i10 >= iArr.length) {
                            break;
                        } else if (iArr[i10] == i) {
                            i8++;
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
                if (size != i8) {
                    z7 = false;
                }
                z6 = z7;
            }
        }
        if (i == i7) {
            this.p &= ~((Integer) objArr[0]).intValue();
        } else if (i == i6) {
            this.p |= ((Integer) objArr[0]).intValue();
        }
        if (i == 2) {
            boolean z8 = a41.a;
            int hashCode = i + (Arrays.hashCode(objArr) << 16);
            SparseArray sparseArray2 = this.q;
            if (sparseArray2.indexOfKey(hashCode) < 0) {
                us1 us1Var = new us1(this, i, objArr, hashCode, (byte) 11);
                sparseArray2.put(hashCode, us1Var);
                an.i3(us1Var, 250L);
            }
        } else {
            l(objArr, i, z6);
        }
        if (arrayList != null) {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                j(((Integer) arrayList.get(i11)).intValue());
            }
        }
    }

    public final void l(Object[] objArr, int i, boolean z6) {
        SparseArray sparseArray;
        boolean z7 = a41.a;
        if (Thread.currentThread() == a.d.getLooper().getThread()) {
            if (!z6 && g()) {
                this.d.add(new z28(i, objArr));
                return;
            }
            if (!this.h.isEmpty()) {
                for (int i6 = 0; i6 < this.h.size(); i6++) {
                    su1 su1Var = (su1) this.h.get(i6);
                    su1Var.getClass();
                    if (i == 1) {
                        long longValue = ((Long) objArr[0]).longValue();
                        rx1 rx1Var = su1Var.a;
                        if (rx1Var.e7 && longValue == rx1Var.q6) {
                            this.d.add(new z28(i, objArr));
                            return;
                        }
                    }
                }
            }
            this.j++;
            ArrayList arrayList = (ArrayList) this.a.get(i);
            if (arrayList != null && !arrayList.isEmpty()) {
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    ((a38) arrayList.get(i7)).didReceivedNotification(i, this.o, objArr);
                }
            }
            int i8 = this.j - 1;
            this.j = i8;
            if (i8 == 0) {
                if (this.b.size() != 0) {
                    int i9 = 0;
                    while (true) {
                        int size = this.b.size();
                        sparseArray = this.b;
                        if (i9 >= size) {
                            break;
                        }
                        int keyAt = sparseArray.keyAt(i9);
                        ArrayList arrayList2 = (ArrayList) this.b.get(keyAt);
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            n((a38) arrayList2.get(i10), keyAt);
                        }
                        i9++;
                    }
                    sparseArray.clear();
                }
                if (this.c.size() != 0) {
                    int i11 = 0;
                    while (true) {
                        int size2 = this.c.size();
                        SparseArray sparseArray2 = this.c;
                        if (i11 < size2) {
                            int keyAt2 = sparseArray2.keyAt(i11);
                            ArrayList arrayList3 = (ArrayList) this.c.get(keyAt2);
                            for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                                a((a38) arrayList3.get(i12), keyAt2);
                            }
                            i11++;
                        } else {
                            sparseArray2.clear();
                            return;
                        }
                    }
                }
            }
        } else {
            ar4.i("postNotificationName allowed only from MAIN thread");
        }
    }

    public final void m(int i, Object... objArr) {
        an.h3(new pf5(this, i, objArr, (byte) 19));
    }

    public final void n(a38 a38Var, int i) {
        a38 a38Var2;
        a38 a38Var3;
        boolean z6 = a41.a;
        if (Thread.currentThread() == a.d.getLooper().getThread()) {
            if (this.j != 0) {
                ArrayList arrayList = (ArrayList) this.b.get(i);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.b.put(i, arrayList);
                }
                arrayList.add(a38Var);
                return;
            }
            ArrayList arrayList2 = (ArrayList) this.a.get(i);
            if (arrayList2 != null) {
                if (a38Var instanceof d38) {
                    a38Var2 = (a38) ((d38) a38Var).b.get();
                } else {
                    a38Var2 = a38Var;
                }
                if (arrayList2 instanceof c38) {
                    arrayList2.remove(a38Var);
                    if (a38Var2 != null) {
                        arrayList2.remove(a38Var2);
                        arrayList2.remove(new d38(null, a38Var2));
                        return;
                    }
                    return;
                }
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    a38 a38Var4 = (a38) arrayList2.get(size);
                    if (a38Var.equals(a38Var4)) {
                        arrayList2.remove(size);
                    } else if ((a38Var4 instanceof d38) && ((a38Var3 = (a38) ((d38) a38Var4).b.get()) == null || a38Var3 == a38Var2)) {
                        arrayList2.remove(size);
                    }
                }
                return;
            }
            return;
        }
        ar4.i("removeObserver allowed only from MAIN thread");
    }

    public final void o() {
        ArrayList arrayList = this.d;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = this.g;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            for (int i = 0; i < arrayList2.size(); i++) {
                z28 z28Var = (z28) arrayList2.get(i);
                l(z28Var.b, z28Var.a, true);
            }
            arrayList2.clear();
        }
        ArrayList arrayList3 = this.e;
        if (!arrayList3.isEmpty()) {
            ArrayList arrayList4 = this.f;
            arrayList4.clear();
            arrayList4.addAll(arrayList3);
            arrayList3.clear();
            for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                an.h3((Runnable) arrayList4.get(i6));
            }
            arrayList4.clear();
        }
    }

    public final int p(int[] iArr, int i, boolean z6) {
        j(i);
        HashSet hashSet = this.m;
        if (hashSet.isEmpty() && z6) {
            e().k(l1, 512);
        }
        this.k++;
        int i6 = this.l + 1;
        this.l = i6;
        if (z6) {
            hashSet.add(Integer.valueOf(i6));
        }
        y28 y28Var = new y28();
        y28Var.a = iArr;
        this.n.put(this.l, y28Var);
        if (this.i == null) {
            v28 v28Var = new v28(this, (byte) 0);
            this.i = v28Var;
            an.i3(v28Var, 5017L);
        }
        return this.l;
    }
}
