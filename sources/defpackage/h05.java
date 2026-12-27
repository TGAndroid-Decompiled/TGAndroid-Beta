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
public final class h05 implements mf4 {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final cx4 Q;
    public long A;
    public long B;
    public g05 C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public of4 I;
    public z5e[] J;
    public z5e[] K;
    public boolean L;
    public boolean M;
    public long N;
    public long O;
    public final syb a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final te8 i;
    public final ywd j;
    public final t35 o;
    public final bx8 p;
    public final am2 q;
    public tq9 r;
    public byte s;
    public int t;
    public long u;
    public int v;
    public te8 w;
    public long x;
    public int y;
    public long z;
    public final sa7 k = new sa7((byte) 29);
    public final te8 l = new te8(16);
    public final te8 e = new te8(rnf.a);
    public final te8 f = new te8(6);
    public final te8 g = new te8();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        bx4 bx4Var = new bx4();
        bx4Var.s = vt7.n("application/x-emsg");
        Q = new cx4(bx4Var);
    }

    public h05(syb sybVar, int i, ywd ywdVar, List list, bx8 bx8Var) {
        this.a = sybVar;
        this.b = i;
        this.j = ywdVar;
        this.c = DesugarCollections.unmodifiableList(list);
        this.p = bx8Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new te8(bArr);
        vv4 vv4Var = t06.b;
        this.r = tq9.e;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = of4.v;
        this.J = new z5e[0];
        this.K = new z5e[0];
        this.o = new t35(new ux3(this, (byte) 27));
        this.q = new am2((byte) 0);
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

    public static xx3 i(ArrayList arrayList) {
        UUID uuid;
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            kv7 kv7Var = (kv7) arrayList.get(i);
            if (kv7Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = kv7Var.e.a;
                hf9 b = a5h.b(bArr);
                if (b == null) {
                    uuid = null;
                } else {
                    uuid = (UUID) b.c;
                }
                if (uuid == null) {
                    rmf.g("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new wx3(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new xx3(null, false, (wx3[]) arrayList2.toArray(new wx3[0]));
    }

    public static void k(te8 te8Var, int i, u5e u5eVar) {
        boolean z;
        te8Var.N(i + 8);
        int m = te8Var.m();
        byte[] bArr = r11.a;
        if ((m & 1) == 0) {
            if ((m & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            int E = te8Var.E();
            if (E == 0) {
                Arrays.fill(u5eVar.l, 0, u5eVar.e, false);
                return;
            }
            int i2 = u5eVar.e;
            te8 te8Var2 = u5eVar.n;
            if (E == i2) {
                Arrays.fill(u5eVar.l, 0, E, z);
                te8Var2.K(te8Var.a());
                u5eVar.k = true;
                u5eVar.o = true;
                te8Var.k(0, te8Var2.c, te8Var2.a);
                te8Var2.N(0);
                u5eVar.o = false;
                return;
            }
            StringBuilder l = ayb.l(E, "Senc sample count ", " is different from fragment sample count");
            l.append(u5eVar.e);
            throw we8.a(l.toString(), null);
        }
        throw we8.d("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static Pair l(long j, te8 te8Var) {
        long G;
        long G2;
        te8 te8Var2 = te8Var;
        te8Var2.N(8);
        int e = r11.e(te8Var2.m());
        te8Var2.O(4);
        long C = te8Var2.C();
        if (e == 0) {
            G = te8Var2.C();
            G2 = te8Var2.C();
        } else {
            G = te8Var2.G();
            G2 = te8Var2.G();
        }
        long j2 = G2 + j;
        String str = ghe.a;
        long g0 = ghe.g0(G, 1000000L, C, RoundingMode.DOWN);
        te8Var2.O(2);
        int H = te8Var2.H();
        int[] iArr = new int[H];
        long[] jArr = new long[H];
        long[] jArr2 = new long[H];
        long[] jArr3 = new long[H];
        long j3 = j2;
        long j4 = g0;
        int i = 0;
        while (i < H) {
            int m = te8Var2.m();
            if ((Integer.MIN_VALUE & m) == 0) {
                long C2 = te8Var2.C();
                iArr[i] = m & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = j4;
                G += C2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                long g02 = ghe.g0(G, 1000000L, C, RoundingMode.DOWN);
                jArr4[i] = g02 - jArr5[i];
                te8Var2.O(4);
                j3 += iArr[i];
                i++;
                H = H;
                te8Var2 = te8Var;
                j4 = g02;
                jArr2 = jArr4;
                jArr3 = jArr5;
            } else {
                throw we8.a("Unhandled indirect reference", null);
            }
        }
        return Pair.create(Long.valueOf(g0), new zl2(iArr, jArr, jArr2, jArr3));
    }

    @Override
    public final int b(defpackage.nf4 r50, defpackage.q41 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h05.b(nf4, q41):int");
    }

    @Override
    public final boolean c(nf4 nf4Var) {
        tq9 tq9Var;
        y6b a = epf.a(nf4Var, true);
        if (a != null) {
            tq9Var = t06.u(a);
        } else {
            vv4 vv4Var = t06.b;
            tq9Var = tq9.e;
        }
        this.r = tq9Var;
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
            ((g05) sparseArray.valueAt(i)).e();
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
    public final void f(of4 of4Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            of4Var = new mq4(of4Var, this.a);
        }
        this.I = of4Var;
        h();
        z5e[] z5eVarArr = new z5e[2];
        this.J = z5eVarArr;
        int i3 = 0;
        bx8 bx8Var = this.p;
        if (bx8Var != null) {
            z5eVarArr[0] = bx8Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            z5eVarArr[i] = this.I.E0(100, 5);
            i4 = 101;
            i++;
        }
        z5e[] z5eVarArr2 = (z5e[]) ghe.Z(i, this.J);
        this.J = z5eVarArr2;
        for (z5e z5eVar : z5eVarArr2) {
            z5eVar.g(Q);
        }
        List list = this.c;
        this.K = new z5e[list.size()];
        while (i3 < this.K.length) {
            z5e E0 = this.I.E0(i4, 3);
            E0.g((cx4) list.get(i3));
            this.K[i3] = E0;
            i3++;
            i4++;
        }
    }

    public final void h() {
        this.s = (byte) 0;
        this.v = 0;
    }

    public final void j(aha ahaVar, q41 q41Var) {
        this.I.F0(ahaVar);
        this.L = true;
        q41Var.a = this.O;
        h();
    }

    public final void m(long r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h05.m(long):void");
    }

    @Override
    public final mf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
