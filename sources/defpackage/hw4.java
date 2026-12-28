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
public final class hw4 implements wb4 {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final dt4 Q;
    public long A;
    public long B;
    public gw4 C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public yb4 I;
    public axe[] J;
    public axe[] K;
    public boolean L;
    public boolean M;
    public long N;
    public long O;
    public final vmb a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final z68 i;
    public final aoe j;
    public final sz4 o;
    public final ro8 p;
    public final i75 q;
    public oh9 r;
    public byte s;
    public int t;
    public long u;
    public int v;
    public z68 w;
    public long x;
    public int y;
    public long z;
    public final dy3 k = new dy3((byte) 3);
    public final z68 l = new z68(16);
    public final z68 e = new z68(aeg.a);
    public final z68 f = new z68(6);
    public final z68 g = new z68();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        ct4 ct4Var = new ct4();
        ct4Var.s = sm7.n("application/x-emsg");
        Q = new dt4(ct4Var);
    }

    public hw4(vmb vmbVar, int i, aoe aoeVar, List list, ro8 ro8Var) {
        this.a = vmbVar;
        this.b = i;
        this.j = aoeVar;
        this.c = DesugarCollections.unmodifiableList(list);
        this.p = ro8Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new z68(bArr);
        xr4 xr4Var = dv5.b;
        this.r = oh9.e;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = yb4.v;
        this.J = new axe[0];
        this.K = new axe[0];
        this.o = new sz4(new tu3(this, (byte) 27));
        this.q = new i75((byte) 24);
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

    public static wu3 i(ArrayList arrayList) {
        UUID uuid;
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            ho7 ho7Var = (ho7) arrayList.get(i);
            if (ho7Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = ho7Var.e.a;
                h69 b = svh.b(bArr);
                if (b == null) {
                    uuid = null;
                } else {
                    uuid = (UUID) b.c;
                }
                if (uuid == null) {
                    cdg.g("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new vu3(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new wu3(null, false, (vu3[]) arrayList2.toArray(new vu3[0]));
    }

    public static void k(z68 z68Var, int i, vwe vweVar) {
        boolean z;
        z68Var.N(i + 8);
        int m = z68Var.m();
        byte[] bArr = p01.a;
        if ((m & 1) == 0) {
            if ((m & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            int E = z68Var.E();
            if (E == 0) {
                Arrays.fill(vweVar.l, 0, vweVar.e, false);
                return;
            }
            int i2 = vweVar.e;
            z68 z68Var2 = vweVar.n;
            if (E == i2) {
                Arrays.fill(vweVar.l, 0, E, z);
                z68Var2.K(z68Var.a());
                vweVar.k = true;
                vweVar.o = true;
                z68Var.k(0, z68Var2.c, z68Var2.a);
                z68Var2.N(0);
                vweVar.o = false;
                return;
            }
            StringBuilder m2 = emb.m(E, "Senc sample count ", " is different from fragment sample count");
            m2.append(vweVar.e);
            throw c78.a(m2.toString(), null);
        }
        throw c78.d("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static Pair l(long j, z68 z68Var) {
        long G;
        long G2;
        z68 z68Var2 = z68Var;
        z68Var2.N(8);
        int e = p01.e(z68Var2.m());
        z68Var2.O(4);
        long C = z68Var2.C();
        if (e == 0) {
            G = z68Var2.C();
            G2 = z68Var2.C();
        } else {
            G = z68Var2.G();
            G2 = z68Var2.G();
        }
        long j2 = G2 + j;
        String str = t7f.a;
        long g0 = t7f.g0(G, 1000000L, C, RoundingMode.DOWN);
        z68Var2.O(2);
        int H = z68Var2.H();
        int[] iArr = new int[H];
        long[] jArr = new long[H];
        long[] jArr2 = new long[H];
        long[] jArr3 = new long[H];
        long j3 = j2;
        long j4 = g0;
        int i = 0;
        while (i < H) {
            int m = z68Var2.m();
            if ((Integer.MIN_VALUE & m) == 0) {
                long C2 = z68Var2.C();
                iArr[i] = m & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = j4;
                G += C2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                long g02 = t7f.g0(G, 1000000L, C, RoundingMode.DOWN);
                jArr4[i] = g02 - jArr5[i];
                z68Var2.O(4);
                j3 += iArr[i];
                i++;
                H = H;
                z68Var2 = z68Var;
                j4 = g02;
                jArr2 = jArr4;
                jArr3 = jArr5;
            } else {
                throw c78.a("Unhandled indirect reference", null);
            }
        }
        return Pair.create(Long.valueOf(g0), new mj2(iArr, jArr, jArr2, jArr3));
    }

    @Override
    public final int b(defpackage.xb4 r50, defpackage.o31 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw4.b(xb4, o31):int");
    }

    @Override
    public final boolean c(xb4 xb4Var) {
        oh9 oh9Var;
        wva a = pfg.a(xb4Var, true);
        if (a != null) {
            oh9Var = dv5.u(a);
        } else {
            xr4 xr4Var = dv5.b;
            oh9Var = oh9.e;
        }
        this.r = oh9Var;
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
            ((gw4) sparseArray.valueAt(i)).e();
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
    public final void f(yb4 yb4Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            yb4Var = new sm4(yb4Var, this.a);
        }
        this.I = yb4Var;
        h();
        axe[] axeVarArr = new axe[2];
        this.J = axeVarArr;
        int i3 = 0;
        ro8 ro8Var = this.p;
        if (ro8Var != null) {
            axeVarArr[0] = ro8Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            axeVarArr[i] = this.I.X0(100, 5);
            i4 = 101;
            i++;
        }
        axe[] axeVarArr2 = (axe[]) t7f.Z(i, this.J);
        this.J = axeVarArr2;
        for (axe axeVar : axeVarArr2) {
            axeVar.g(Q);
        }
        List list = this.c;
        this.K = new axe[list.size()];
        while (i3 < this.K.length) {
            axe X0 = this.I.X0(i4, 3);
            X0.g((dt4) list.get(i3));
            this.K[i3] = X0;
            i3++;
            i4++;
        }
    }

    public final void h() {
        this.s = (byte) 0;
        this.v = 0;
    }

    public final void j(f7a f7aVar, o31 o31Var) {
        this.I.Z0(f7aVar);
        this.L = true;
        o31Var.a = this.O;
        h();
    }

    public final void m(long r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw4.m(long):void");
    }

    @Override
    public final wb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
