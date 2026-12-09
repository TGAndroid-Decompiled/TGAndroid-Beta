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
public final class ru4 implements ma4 {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final ur4 Q;
    public long A;
    public long B;
    public qu4 C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public oa4 I;
    public jac[] J;
    public jac[] K;
    public boolean L;
    public boolean M;
    public long N;
    public long O;
    public final dnb a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final z58 i;
    public final i1c j;
    public final cy4 o;
    public final go8 p;
    public final oo6 q;
    public mh9 r;
    public byte s;
    public int t;
    public long u;
    public int v;
    public z58 w;
    public long x;
    public int y;
    public long z;
    public final jj2 k = new jj2((byte) 26);
    public final z58 l = new z58(16);
    public final z58 e = new z58(yod.a);
    public final z58 f = new z58(6);
    public final z58 g = new z58();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        tr4 tr4Var = new tr4();
        tr4Var.s = gm7.n("application/x-emsg");
        Q = new ur4(tr4Var);
    }

    public ru4(dnb dnbVar, int i, i1c i1cVar, List list, go8 go8Var) {
        this.a = dnbVar;
        this.b = i;
        this.j = i1cVar;
        this.c = DesugarCollections.unmodifiableList(list);
        this.p = go8Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new z58(bArr);
        au5 au5Var = cu5.b;
        this.r = mh9.e;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = oa4.v;
        this.J = new jac[0];
        this.K = new jac[0];
        this.o = new cy4(new nw3(this, (byte) 25));
        this.q = new oo6((byte) 19);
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

    public static st3 i(ArrayList arrayList) {
        UUID uuid;
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            vn7 vn7Var = (vn7) arrayList.get(i);
            if (vn7Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = vn7Var.e.a;
                d69 b = i6f.b(bArr);
                if (b == null) {
                    uuid = null;
                } else {
                    uuid = (UUID) b.c;
                }
                if (uuid == null) {
                    ood.f("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new rt3(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new st3(null, false, (rt3[]) arrayList2.toArray(new rt3[0]));
    }

    public static void k(z58 z58Var, int i, eac eacVar) {
        boolean z;
        z58Var.N(i + 8);
        int m = z58Var.m();
        byte[] bArr = i01.a;
        if ((m & 1) == 0) {
            if ((m & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            int E = z58Var.E();
            if (E == 0) {
                Arrays.fill(eacVar.l, 0, eacVar.e, false);
                return;
            }
            int i2 = eacVar.e;
            z58 z58Var2 = eacVar.n;
            if (E == i2) {
                Arrays.fill(eacVar.l, 0, E, z);
                z58Var2.K(z58Var.a());
                eacVar.k = true;
                eacVar.o = true;
                z58Var.k(0, z58Var2.c, z58Var2.a);
                z58Var2.N(0);
                eacVar.o = false;
                return;
            }
            StringBuilder m2 = op9.m(E, "Senc sample count ", " is different from fragment sample count");
            m2.append(eacVar.e);
            throw c68.a(m2.toString(), null);
        }
        throw c68.d("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static Pair l(long j, z58 z58Var) {
        long G;
        long G2;
        z58 z58Var2 = z58Var;
        z58Var2.N(8);
        int e = i01.e(z58Var2.m());
        z58Var2.O(4);
        long C = z58Var2.C();
        if (e == 0) {
            G = z58Var2.C();
            G2 = z58Var2.C();
        } else {
            G = z58Var2.G();
            G2 = z58Var2.G();
        }
        long j2 = G2 + j;
        String str = wkc.a;
        long b0 = wkc.b0(G, 1000000L, C, RoundingMode.DOWN);
        z58Var2.O(2);
        int H = z58Var2.H();
        int[] iArr = new int[H];
        long[] jArr = new long[H];
        long[] jArr2 = new long[H];
        long[] jArr3 = new long[H];
        long j3 = j2;
        long j4 = b0;
        int i = 0;
        while (i < H) {
            int m = z58Var2.m();
            if ((Integer.MIN_VALUE & m) == 0) {
                long C2 = z58Var2.C();
                iArr[i] = m & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = j4;
                G += C2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                long b02 = wkc.b0(G, 1000000L, C, RoundingMode.DOWN);
                jArr4[i] = b02 - jArr5[i];
                z58Var2.O(4);
                j3 += iArr[i];
                i++;
                H = H;
                z58Var2 = z58Var;
                j4 = b02;
                jArr2 = jArr4;
                jArr3 = jArr5;
            } else {
                throw c68.a("Unhandled indirect reference", null);
            }
        }
        return Pair.create(Long.valueOf(b0), new qj2(iArr, jArr, jArr2, jArr3));
    }

    @Override
    public final int b(defpackage.na4 r50, defpackage.e31 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru4.b(na4, e31):int");
    }

    @Override
    public final boolean c(na4 na4Var) {
        mh9 mh9Var;
        ewa a = yqd.a(na4Var, true);
        if (a != null) {
            mh9Var = cu5.u(a);
        } else {
            au5 au5Var = cu5.b;
            mh9Var = mh9.e;
        }
        this.r = mh9Var;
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
            ((qu4) sparseArray.valueAt(i)).e();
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
    public final void f(oa4 oa4Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            oa4Var = new hl4(oa4Var, this.a);
        }
        this.I = oa4Var;
        h();
        jac[] jacVarArr = new jac[2];
        this.J = jacVarArr;
        int i3 = 0;
        go8 go8Var = this.p;
        if (go8Var != null) {
            jacVarArr[0] = go8Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            jacVarArr[i] = this.I.m0(100, 5);
            i4 = 101;
            i++;
        }
        jac[] jacVarArr2 = (jac[]) wkc.V(i, this.J);
        this.J = jacVarArr2;
        for (jac jacVar : jacVarArr2) {
            jacVar.g(Q);
        }
        List list = this.c;
        this.K = new jac[list.size()];
        while (i3 < this.K.length) {
            jac m0 = this.I.m0(i4, 3);
            m0.g((ur4) list.get(i3));
            this.K[i3] = m0;
            i3++;
            i4++;
        }
    }

    public final void h() {
        this.s = (byte) 0;
        this.v = 0;
    }

    public final void j(w6a w6aVar, e31 e31Var) {
        this.I.x0(w6aVar);
        this.L = true;
        e31Var.a = this.O;
        h();
    }

    public final void m(long r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru4.m(long):void");
    }

    @Override
    public final ma4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
