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
public final class gt4 implements l94 {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final kq4 Q;
    public long A;
    public long B;
    public ft4 C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public n94 I;
    public a7c[] J;
    public a7c[] K;
    public boolean L;
    public boolean M;
    public long N;
    public long O;
    public final sjb a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final m28 i;
    public final xxb j;
    public final pw4 o;
    public final tk8 p;
    public final red q;
    public ce9 r;
    public byte s;
    public int t;
    public long u;
    public int v;
    public m28 w;
    public long x;
    public int y;
    public long z;
    public final ni2 k = new ni2((byte) 27);
    public final m28 l = new m28(16);
    public final m28 e = new m28(kld.a);
    public final m28 f = new m28(6);
    public final m28 g = new m28();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        jq4 jq4Var = new jq4();
        jq4Var.s = pj7.n("application/x-emsg");
        Q = new kq4(jq4Var);
    }

    public gt4(sjb sjbVar, int i, xxb xxbVar, List list, tk8 tk8Var) {
        this.a = sjbVar;
        this.b = i;
        this.j = xxbVar;
        this.c = DesugarCollections.unmodifiableList(list);
        this.p = tk8Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new m28(bArr);
        nr5 nr5Var = pr5.b;
        this.r = ce9.e;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = n94.v;
        this.J = new a7c[0];
        this.K = new a7c[0];
        this.o = new pw4(new pv3(this, (byte) 24));
        this.q = new red((byte) 22);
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

    public static ps3 i(ArrayList arrayList) {
        UUID uuid;
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            il7 il7Var = (il7) arrayList.get(i);
            if (il7Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = il7Var.e.a;
                l29 b = r2f.b(bArr);
                if (b == null) {
                    uuid = null;
                } else {
                    uuid = (UUID) b.c;
                }
                if (uuid == null) {
                    ald.f("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new os3(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new ps3(null, false, (os3[]) arrayList2.toArray(new os3[0]));
    }

    public static void k(m28 m28Var, int i, v6c v6cVar) {
        boolean z;
        m28Var.N(i + 8);
        int m = m28Var.m();
        byte[] bArr = lz0.a;
        if ((m & 1) == 0) {
            if ((m & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            int E = m28Var.E();
            if (E == 0) {
                Arrays.fill(v6cVar.l, 0, v6cVar.e, false);
                return;
            }
            int i2 = v6cVar.e;
            m28 m28Var2 = v6cVar.n;
            if (E == i2) {
                Arrays.fill(v6cVar.l, 0, E, z);
                m28Var2.K(m28Var.a());
                v6cVar.k = true;
                v6cVar.o = true;
                m28Var.k(0, m28Var2.c, m28Var2.a);
                m28Var2.N(0);
                v6cVar.o = false;
                return;
            }
            StringBuilder l = mm9.l(E, "Senc sample count ", " is different from fragment sample count");
            l.append(v6cVar.e);
            throw p28.a(l.toString(), null);
        }
        throw p28.d("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static Pair l(long j, m28 m28Var) {
        long G;
        long G2;
        m28 m28Var2 = m28Var;
        m28Var2.N(8);
        int e = lz0.e(m28Var2.m());
        m28Var2.O(4);
        long C = m28Var2.C();
        if (e == 0) {
            G = m28Var2.C();
            G2 = m28Var2.C();
        } else {
            G = m28Var2.G();
            G2 = m28Var2.G();
        }
        long j2 = G2 + j;
        String str = jhc.a;
        long b0 = jhc.b0(G, 1000000L, C, RoundingMode.DOWN);
        m28Var2.O(2);
        int H = m28Var2.H();
        int[] iArr = new int[H];
        long[] jArr = new long[H];
        long[] jArr2 = new long[H];
        long[] jArr3 = new long[H];
        long j3 = j2;
        long j4 = b0;
        int i = 0;
        while (i < H) {
            int m = m28Var2.m();
            if ((Integer.MIN_VALUE & m) == 0) {
                long C2 = m28Var2.C();
                iArr[i] = m & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = j4;
                G += C2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                long b02 = jhc.b0(G, 1000000L, C, RoundingMode.DOWN);
                jArr4[i] = b02 - jArr5[i];
                m28Var2.O(4);
                j3 += iArr[i];
                i++;
                H = H;
                m28Var2 = m28Var;
                j4 = b02;
                jArr2 = jArr4;
                jArr3 = jArr5;
            } else {
                throw p28.a("Unhandled indirect reference", null);
            }
        }
        return Pair.create(Long.valueOf(b0), new ui2(iArr, jArr, jArr2, jArr3));
    }

    @Override
    public final int b(defpackage.m94 r50, defpackage.h21 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gt4.b(m94, h21):int");
    }

    @Override
    public final boolean c(m94 m94Var) {
        ce9 ce9Var;
        tsa a = lnd.a(m94Var, true);
        if (a != null) {
            ce9Var = pr5.u(a);
        } else {
            nr5 nr5Var = pr5.b;
            ce9Var = ce9.e;
        }
        this.r = ce9Var;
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
            ((ft4) sparseArray.valueAt(i)).e();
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
    public final void f(n94 n94Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            n94Var = new wj4(n94Var, this.a);
        }
        this.I = n94Var;
        h();
        a7c[] a7cVarArr = new a7c[2];
        this.J = a7cVarArr;
        int i3 = 0;
        tk8 tk8Var = this.p;
        if (tk8Var != null) {
            a7cVarArr[0] = tk8Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            a7cVarArr[i] = this.I.c0(100, 5);
            i4 = 101;
            i++;
        }
        a7c[] a7cVarArr2 = (a7c[]) jhc.V(i, this.J);
        this.J = a7cVarArr2;
        for (a7c a7cVar : a7cVarArr2) {
            a7cVar.g(Q);
        }
        List list = this.c;
        this.K = new a7c[list.size()];
        while (i3 < this.K.length) {
            a7c c0 = this.I.c0(i4, 3);
            c0.g((kq4) list.get(i3));
            this.K[i3] = c0;
            i3++;
            i4++;
        }
    }

    public final void h() {
        this.s = (byte) 0;
        this.v = 0;
    }

    public final void j(t3a t3aVar, h21 h21Var) {
        this.I.f0(t3aVar);
        this.L = true;
        h21Var.a = this.O;
        h();
    }

    public final void m(long r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gt4.m(long):void");
    }

    @Override
    public final l94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
