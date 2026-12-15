package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.UUID;
public final class fv4 implements bb4 {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final hs4 Q;
    public long A;
    public long B;
    public ev4 C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public db4 I;
    public dcc[] J;
    public dcc[] K;
    public boolean L;
    public boolean M;
    public long N;
    public long O;
    public final rob a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final s68 i;
    public final c3c j;
    public final qy4 o;
    public final zo8 p;
    public final yv9 q;
    public ii9 r;
    public byte s;
    public int t;
    public long u;
    public int v;
    public s68 w;
    public long x;
    public int y;
    public long z;
    public final vj2 k = new vj2((byte) 26);
    public final s68 l = new s68(16);
    public final s68 e = new s68(tqd.a);
    public final s68 f = new s68(6);
    public final s68 g = new s68();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        gs4 gs4Var = new gs4();
        gs4Var.s = tm7.n("application/x-emsg");
        Q = new hs4(gs4Var);
    }

    public fv4(rob robVar, int i, c3c c3cVar, List list, zo8 zo8Var) {
        this.a = robVar;
        this.b = i;
        this.j = c3cVar;
        this.c = DesugarCollections.unmodifiableList(list);
        this.p = zo8Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new s68(bArr);
        wu5 wu5Var = yu5.b;
        this.r = ii9.e;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = db4.v;
        this.J = new dcc[0];
        this.K = new dcc[0];
        this.o = new qy4(new gx3(this, (byte) 24));
        this.q = new yv9((byte) 24);
        this.N = -1L;
        this.O = -1L;
    }

    public static int g(int i) {
        int i2;
        if ((i & 1) != 0) {
            i2 = 64;
        } else {
            i2 = 0;
        }
        if ((i & 2) != 0) {
            return i2 | 128;
        }
        return i2;
    }

    public static gu3 i(ArrayList arrayList) {
        UUID uuid;
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            io7 io7Var = (io7) arrayList.get(i);
            if (io7Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = io7Var.e.a;
                x69 b = e8f.b(bArr);
                if (b == null) {
                    uuid = null;
                } else {
                    uuid = (UUID) b.c;
                }
                if (uuid == null) {
                    jqd.f("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new fu3(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new gu3(null, false, (fu3[]) arrayList2.toArray(new fu3[0]));
    }

    public static void k(s68 s68Var, int i, ybc ybcVar) {
        boolean z;
        s68Var.N(i + 8);
        int m = s68Var.m();
        byte[] bArr = i01.a;
        if ((m & 1) == 0) {
            if ((m & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            int E = s68Var.E();
            if (E == 0) {
                Arrays.fill(ybcVar.l, 0, ybcVar.e, false);
                return;
            }
            int i2 = ybcVar.e;
            s68 s68Var2 = ybcVar.n;
            if (E == i2) {
                Arrays.fill(ybcVar.l, 0, E, z);
                s68Var2.K(s68Var.a());
                ybcVar.k = true;
                ybcVar.o = true;
                s68Var.k(0, s68Var2.c, s68Var2.a);
                s68Var2.N(0);
                ybcVar.o = false;
                return;
            }
            StringBuilder l = ps9.l(E, "Senc sample count ", " is different from fragment sample count");
            l.append(ybcVar.e);
            throw v68.a(l.toString(), null);
        }
        throw v68.d("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static Pair l(long j, s68 s68Var) {
        long G;
        long G2;
        s68 s68Var2 = s68Var;
        s68Var2.N(8);
        int e = i01.e(s68Var2.m());
        s68Var2.O(4);
        long C = s68Var2.C();
        if (e == 0) {
            G = s68Var2.C();
            G2 = s68Var2.C();
        } else {
            G = s68Var2.G();
            G2 = s68Var2.G();
        }
        long j2 = G2 + j;
        String str = nmc.a;
        long b0 = nmc.b0(G, 1000000L, C, RoundingMode.DOWN);
        s68Var2.O(2);
        int H = s68Var2.H();
        int[] iArr = new int[H];
        long[] jArr = new long[H];
        long[] jArr2 = new long[H];
        long[] jArr3 = new long[H];
        long j3 = j2;
        long j4 = b0;
        int i = 0;
        while (i < H) {
            int m = s68Var2.m();
            if ((Integer.MIN_VALUE & m) == 0) {
                long C2 = s68Var2.C();
                iArr[i] = m & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = j4;
                G += C2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                long b02 = nmc.b0(G, 1000000L, C, RoundingMode.DOWN);
                jArr4[i] = b02 - jArr5[i];
                s68Var2.O(4);
                j3 += iArr[i];
                i++;
                H = H;
                s68Var2 = s68Var;
                j4 = b02;
                jArr2 = jArr4;
                jArr3 = jArr5;
            } else {
                throw v68.a("Unhandled indirect reference", null);
            }
        }
        return Pair.create(Long.valueOf(b0), new ck2(iArr, jArr, jArr2, jArr3));
    }

    @Override
    public final int b(defpackage.cb4 r50, defpackage.e31 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fv4.b(cb4, e31):int");
    }

    @Override
    public final boolean c(cb4 cb4Var) {
        ii9 ii9Var;
        kxa a = tsd.a(cb4Var, true);
        if (a != null) {
            ii9Var = yu5.u(a);
        } else {
            wu5 wu5Var = yu5.b;
            ii9Var = ii9.e;
        }
        this.r = ii9Var;
        if (a == null) {
            return true;
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        SparseArray sparseArray = this.d;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            ((ev4) sparseArray.valueAt(i)).e();
        }
        this.n.clear();
        this.y = 0;
        ((PriorityQueue) this.o.e).clear();
        this.z = j2;
        this.m.clear();
        this.O = -1L;
        h();
    }

    @Override
    public final List e() {
        return this.r;
    }

    @Override
    public final void f(db4 db4Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            db4Var = new vl4(db4Var, this.a);
        }
        this.I = db4Var;
        h();
        dcc[] dccVarArr = new dcc[2];
        this.J = dccVarArr;
        int i3 = 0;
        zo8 zo8Var = this.p;
        if (zo8Var != null) {
            dccVarArr[0] = zo8Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            dccVarArr[i] = this.I.m0(100, 5);
            i4 = 101;
            i++;
        }
        dcc[] dccVarArr2 = (dcc[]) nmc.V(i, this.J);
        this.J = dccVarArr2;
        for (dcc dccVar : dccVarArr2) {
            dccVar.g(Q);
        }
        List list = this.c;
        this.K = new dcc[list.size()];
        while (i3 < this.K.length) {
            dcc m0 = this.I.m0(i4, 3);
            m0.g((hs4) list.get(i3));
            this.K[i3] = m0;
            i3++;
            i4++;
        }
    }

    public final void h() {
        this.s = (byte) 0;
        this.v = 0;
    }

    public final void j(x7a x7aVar, e31 e31Var) {
        this.I.w0(x7aVar);
        this.L = true;
        e31Var.a = this.O;
        h();
    }

    public final void m(long r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fv4.m(long):void");
    }

    @Override
    public final bb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
