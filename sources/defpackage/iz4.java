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
public final class iz4 implements pe4 {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final ew4 Q;
    public long A;
    public long B;
    public hz4 C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public re4 I;
    public rkc[] J;
    public rkc[] K;
    public boolean L;
    public boolean M;
    public long N;
    public long O;
    public final wwb a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final jd8 i;
    public final pbc j;
    public final u25 o;
    public final tv8 p;
    public final ha5 q;
    public hp9 r;
    public byte s;
    public int t;
    public long u;
    public int v;
    public jd8 w;
    public long x;
    public int y;
    public long z;
    public final bb4 k = new bb4((byte) 0);
    public final jd8 l = new jd8(16);
    public final jd8 e = new jd8(h1e.c);
    public final jd8 f = new jd8(6);
    public final jd8 g = new jd8();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        dw4 dw4Var = new dw4();
        dw4Var.s = ns7.n("application/x-emsg");
        Q = new ew4(dw4Var);
    }

    public iz4(wwb wwbVar, int i, pbc pbcVar, List list, tv8 tv8Var) {
        this.a = wwbVar;
        this.b = i;
        this.j = pbcVar;
        this.c = DesugarCollections.unmodifiableList(list);
        this.p = tv8Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new jd8(bArr);
        xu4 xu4Var = uz5.b;
        this.r = hp9.e;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = re4.v;
        this.J = new rkc[0];
        this.K = new rkc[0];
        this.o = new u25(new b04(this, (byte) 24));
        this.q = new ha5((byte) 18);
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

    public static vw3 i(ArrayList arrayList) {
        UUID uuid;
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            cu7 cu7Var = (cu7) arrayList.get(i);
            if (cu7Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = cu7Var.e.a;
                sd9 b = ejf.b(bArr);
                if (b == null) {
                    uuid = null;
                } else {
                    uuid = (UUID) b.c;
                }
                if (uuid == null) {
                    v0e.g("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new uw3(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new vw3(null, false, (uw3[]) arrayList2.toArray(new uw3[0]));
    }

    public static void k(jd8 jd8Var, int i, mkc mkcVar) {
        boolean z;
        jd8Var.N(i + 8);
        int m = jd8Var.m();
        byte[] bArr = x01.a;
        if ((m & 1) == 0) {
            if ((m & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            int E = jd8Var.E();
            if (E == 0) {
                Arrays.fill(mkcVar.l, 0, mkcVar.e, false);
                return;
            }
            int i2 = mkcVar.e;
            jd8 jd8Var2 = mkcVar.n;
            if (E == i2) {
                Arrays.fill(mkcVar.l, 0, E, z);
                jd8Var2.K(jd8Var.a());
                mkcVar.k = true;
                mkcVar.o = true;
                jd8Var.k(0, jd8Var2.c, jd8Var2.a);
                jd8Var2.N(0);
                mkcVar.o = false;
                return;
            }
            StringBuilder m2 = le9.m(E, "Senc sample count ", " is different from fragment sample count");
            m2.append(mkcVar.e);
            throw md8.a(m2.toString(), null);
        }
        throw md8.d("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static Pair l(long j, jd8 jd8Var) {
        long G;
        long G2;
        jd8 jd8Var2 = jd8Var;
        jd8Var2.N(8);
        int e = x01.e(jd8Var2.m());
        jd8Var2.O(4);
        long C = jd8Var2.C();
        if (e == 0) {
            G = jd8Var2.C();
            G2 = jd8Var2.C();
        } else {
            G = jd8Var2.G();
            G2 = jd8Var2.G();
        }
        long j2 = G2 + j;
        String str = ovc.a;
        long g0 = ovc.g0(G, 1000000L, C, RoundingMode.DOWN);
        jd8Var2.O(2);
        int H = jd8Var2.H();
        int[] iArr = new int[H];
        long[] jArr = new long[H];
        long[] jArr2 = new long[H];
        long[] jArr3 = new long[H];
        long j3 = j2;
        long j4 = g0;
        int i = 0;
        while (i < H) {
            int m = jd8Var2.m();
            if ((Integer.MIN_VALUE & m) == 0) {
                long C2 = jd8Var2.C();
                iArr[i] = m & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = j4;
                G += C2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                long g02 = ovc.g0(G, 1000000L, C, RoundingMode.DOWN);
                jArr4[i] = g02 - jArr5[i];
                jd8Var2.O(4);
                j3 += iArr[i];
                i++;
                H = H;
                jd8Var2 = jd8Var;
                j4 = g02;
                jArr2 = jArr4;
                jArr3 = jArr5;
            } else {
                throw md8.a("Unhandled indirect reference", null);
            }
        }
        return Pair.create(Long.valueOf(g0), new fl2(iArr, jArr, jArr2, jArr3));
    }

    @Override
    public final int b(defpackage.qe4 r50, defpackage.w31 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iz4.b(qe4, w31):int");
    }

    @Override
    public final boolean c(qe4 qe4Var) {
        hp9 hp9Var;
        j5b a = h3e.a(qe4Var, true);
        if (a != null) {
            hp9Var = uz5.u(a);
        } else {
            xu4 xu4Var = uz5.b;
            hp9Var = hp9.e;
        }
        this.r = hp9Var;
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
            ((hz4) sparseArray.valueAt(i)).e();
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
    public final void f(re4 re4Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            re4Var = new pp4(re4Var, this.a);
        }
        this.I = re4Var;
        h();
        rkc[] rkcVarArr = new rkc[2];
        this.J = rkcVarArr;
        int i3 = 0;
        tv8 tv8Var = this.p;
        if (tv8Var != null) {
            rkcVarArr[0] = tv8Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            rkcVarArr[i] = this.I.I1(100, 5);
            i4 = 101;
            i++;
        }
        rkc[] rkcVarArr2 = (rkc[]) ovc.Z(i, this.J);
        this.J = rkcVarArr2;
        for (rkc rkcVar : rkcVarArr2) {
            rkcVar.g(Q);
        }
        List list = this.c;
        this.K = new rkc[list.size()];
        while (i3 < this.K.length) {
            rkc I1 = this.I.I1(i4, 3);
            I1.g((ew4) list.get(i3));
            this.K[i3] = I1;
            i3++;
            i4++;
        }
    }

    public final void h() {
        this.s = (byte) 0;
        this.v = 0;
    }

    public final void j(sfa sfaVar, w31 w31Var) {
        this.I.S1(sfaVar);
        this.L = true;
        w31Var.a = this.O;
        h();
    }

    public final void m(long r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iz4.m(long):void");
    }

    @Override
    public final pe4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
