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
public final class st4 implements w94 {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final qq4 Q;
    public long A;
    public long B;
    public rt4 C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public y94 I;
    public m8f[] J;
    public m8f[] K;
    public boolean L;
    public boolean M;
    public long N;
    public long O;
    public final shb a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final h48 i;
    public final yze j;
    public final dx4 o;
    public final pl8 p;
    public final tq9 q;
    public wd9 r;
    public byte s;
    public int t;
    public long u;
    public int v;
    public h48 w;
    public long x;
    public int y;
    public long z;
    public final oj3 k = new oj3((byte) 5);
    public final h48 l = new h48(16);
    public final h48 e = new h48(jpg.a);
    public final h48 f = new h48(6);
    public final h48 g = new h48();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        pq4 pq4Var = new pq4();
        pq4Var.s = rj7.n("application/x-emsg");
        Q = new qq4(pq4Var);
    }

    public st4(shb shbVar, int i, yze yzeVar, List list, pl8 pl8Var) {
        this.a = shbVar;
        this.b = i;
        this.j = yzeVar;
        this.c = DesugarCollections.unmodifiableList(list);
        this.p = pl8Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new h48(bArr);
        mp4 mp4Var = vr5.b;
        this.r = wd9.e;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = y94.v;
        this.J = new m8f[0];
        this.K = new m8f[0];
        this.o = new dx4(new et3(this, (byte) 27));
        this.q = new tq9((byte) 23);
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

    public static ht3 i(ArrayList arrayList) {
        UUID uuid;
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            gl7 gl7Var = (gl7) arrayList.get(i);
            if (gl7Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = gl7Var.e.a;
                r29 b = k7i.b(bArr);
                if (b == null) {
                    uuid = null;
                } else {
                    uuid = (UUID) b.c;
                }
                if (uuid == null) {
                    log.g("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new gt3(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new ht3(null, false, (gt3[]) arrayList2.toArray(new gt3[0]));
    }

    public static void k(h48 h48Var, int i, h8f h8fVar) {
        boolean z;
        h48Var.N(i + 8);
        int m = h48Var.m();
        byte[] bArr = f01.a;
        if ((m & 1) == 0) {
            if ((m & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            int E = h48Var.E();
            if (E == 0) {
                Arrays.fill(h8fVar.l, 0, h8fVar.e, false);
                return;
            }
            int i2 = h8fVar.e;
            h48 h48Var2 = h8fVar.n;
            if (E == i2) {
                Arrays.fill(h8fVar.l, 0, E, z);
                h48Var2.K(h48Var.a());
                h8fVar.k = true;
                h8fVar.o = true;
                h48Var.k(0, h48Var2.c, h48Var2.a);
                h48Var2.N(0);
                h8fVar.o = false;
                return;
            }
            StringBuilder n = loa.n(E, "Senc sample count ", " is different from fragment sample count");
            n.append(h8fVar.e);
            throw k48.a(n.toString(), null);
        }
        throw k48.d("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static Pair l(long j, h48 h48Var) {
        long G;
        long G2;
        h48 h48Var2 = h48Var;
        h48Var2.N(8);
        int e = f01.e(h48Var2.m());
        h48Var2.O(4);
        long C = h48Var2.C();
        if (e == 0) {
            G = h48Var2.C();
            G2 = h48Var2.C();
        } else {
            G = h48Var2.G();
            G2 = h48Var2.G();
        }
        long j2 = G2 + j;
        String str = pjf.a;
        long g0 = pjf.g0(G, 1000000L, C, RoundingMode.DOWN);
        h48Var2.O(2);
        int H = h48Var2.H();
        int[] iArr = new int[H];
        long[] jArr = new long[H];
        long[] jArr2 = new long[H];
        long[] jArr3 = new long[H];
        long j3 = j2;
        long j4 = g0;
        int i = 0;
        while (i < H) {
            int m = h48Var2.m();
            if ((Integer.MIN_VALUE & m) == 0) {
                long C2 = h48Var2.C();
                iArr[i] = m & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = j4;
                G += C2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                long g02 = pjf.g0(G, 1000000L, C, RoundingMode.DOWN);
                jArr4[i] = g02 - jArr5[i];
                h48Var2.O(4);
                j3 += iArr[i];
                i++;
                H = H;
                h48Var2 = h48Var;
                j4 = g02;
                jArr2 = jArr4;
                jArr3 = jArr5;
            } else {
                throw k48.a("Unhandled indirect reference", null);
            }
        }
        return Pair.create(Long.valueOf(g0), new bi2(iArr, jArr, jArr2, jArr3));
    }

    @Override
    public final int b(defpackage.x94 r50, defpackage.d31 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st4.b(x94, d31):int");
    }

    @Override
    public final boolean c(x94 x94Var) {
        wd9 wd9Var;
        zqa a = arg.a(x94Var, true);
        if (a != null) {
            wd9Var = vr5.u(a);
        } else {
            mp4 mp4Var = vr5.b;
            wd9Var = wd9.e;
        }
        this.r = wd9Var;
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
            ((rt4) sparseArray.valueAt(i)).e();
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
    public final void f(y94 y94Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            y94Var = new gk4(y94Var, this.a);
        }
        this.I = y94Var;
        h();
        m8f[] m8fVarArr = new m8f[2];
        this.J = m8fVarArr;
        int i3 = 0;
        pl8 pl8Var = this.p;
        if (pl8Var != null) {
            m8fVarArr[0] = pl8Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            m8fVarArr[i] = this.I.D1(100, 5);
            i4 = 101;
            i++;
        }
        m8f[] m8fVarArr2 = (m8f[]) pjf.Z(i, this.J);
        this.J = m8fVarArr2;
        for (m8f m8fVar : m8fVarArr2) {
            m8fVar.g(Q);
        }
        List list = this.c;
        this.K = new m8f[list.size()];
        while (i3 < this.K.length) {
            m8f D1 = this.I.D1(i4, 3);
            D1.g((qq4) list.get(i3));
            this.K[i3] = D1;
            i3++;
            i4++;
        }
    }

    public final void h() {
        this.s = (byte) 0;
        this.v = 0;
    }

    public final void j(a3a a3aVar, d31 d31Var) {
        this.I.S1(a3aVar);
        this.L = true;
        d31Var.a = this.O;
        h();
    }

    public final void m(long r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st4.m(long):void");
    }

    @Override
    public final w94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
