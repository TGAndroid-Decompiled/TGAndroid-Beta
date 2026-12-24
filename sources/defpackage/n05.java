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
public final class n05 implements tf4 {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final ix4 Q;
    public long A;
    public long B;
    public m05 C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public vf4 I;
    public vmc[] J;
    public vmc[] K;
    public boolean L;
    public boolean M;
    public long N;
    public long O;
    public final yyb a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final ye8 i;
    public final udc j;
    public final y35 o;
    public final gx8 p;
    public final qb5 q;
    public zq9 r;
    public byte s;
    public int t;
    public long u;
    public int v;
    public ye8 w;
    public long x;
    public int y;
    public long z;
    public final ab7 k = new ab7((byte) 29);
    public final ye8 l = new ye8(16);
    public final ye8 e = new ye8(v3e.c);
    public final ye8 f = new ye8(6);
    public final ye8 g = new ye8();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        hx4 hx4Var = new hx4();
        hx4Var.s = zt7.n("application/x-emsg");
        Q = new ix4(hx4Var);
    }

    public n05(yyb yybVar, int i, udc udcVar, List list, gx8 gx8Var) {
        this.a = yybVar;
        this.b = i;
        this.j = udcVar;
        this.c = DesugarCollections.unmodifiableList(list);
        this.p = gx8Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new ye8(bArr);
        bw4 bw4Var = b16.b;
        this.r = zq9.e;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = vf4.v;
        this.J = new vmc[0];
        this.K = new vmc[0];
        this.o = new y35(new ay3(this, (byte) 27));
        this.q = new qb5((byte) 19);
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

    public static dy3 i(ArrayList arrayList) {
        UUID uuid;
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            ov7 ov7Var = (ov7) arrayList.get(i);
            if (ov7Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = ov7Var.e.a;
                kf9 b = rlf.b(bArr);
                if (b == null) {
                    uuid = null;
                } else {
                    uuid = (UUID) b.c;
                }
                if (uuid == null) {
                    j3e.g("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new cy3(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new dy3(null, false, (cy3[]) arrayList2.toArray(new cy3[0]));
    }

    public static void k(ye8 ye8Var, int i, qmc qmcVar) {
        boolean z;
        ye8Var.N(i + 8);
        int m = ye8Var.m();
        byte[] bArr = x11.a;
        if ((m & 1) == 0) {
            if ((m & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            int E = ye8Var.E();
            if (E == 0) {
                Arrays.fill(qmcVar.l, 0, qmcVar.e, false);
                return;
            }
            int i2 = qmcVar.e;
            ye8 ye8Var2 = qmcVar.n;
            if (E == i2) {
                Arrays.fill(qmcVar.l, 0, E, z);
                ye8Var2.K(ye8Var.a());
                qmcVar.k = true;
                qmcVar.o = true;
                ye8Var.k(0, ye8Var2.c, ye8Var2.a);
                ye8Var2.N(0);
                qmcVar.o = false;
                return;
            }
            StringBuilder k = xyb.k(E, "Senc sample count ", " is different from fragment sample count");
            k.append(qmcVar.e);
            throw bf8.a(k.toString(), null);
        }
        throw bf8.d("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static Pair l(long j, ye8 ye8Var) {
        long G;
        long G2;
        ye8 ye8Var2 = ye8Var;
        ye8Var2.N(8);
        int e = x11.e(ye8Var2.m());
        ye8Var2.O(4);
        long C = ye8Var2.C();
        if (e == 0) {
            G = ye8Var2.C();
            G2 = ye8Var2.C();
        } else {
            G = ye8Var2.G();
            G2 = ye8Var2.G();
        }
        long j2 = G2 + j;
        String str = ayc.a;
        long g0 = ayc.g0(G, 1000000L, C, RoundingMode.DOWN);
        ye8Var2.O(2);
        int H = ye8Var2.H();
        int[] iArr = new int[H];
        long[] jArr = new long[H];
        long[] jArr2 = new long[H];
        long[] jArr3 = new long[H];
        long j3 = j2;
        long j4 = g0;
        int i = 0;
        while (i < H) {
            int m = ye8Var2.m();
            if ((Integer.MIN_VALUE & m) == 0) {
                long C2 = ye8Var2.C();
                iArr[i] = m & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = j4;
                G += C2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                long g02 = ayc.g0(G, 1000000L, C, RoundingMode.DOWN);
                jArr4[i] = g02 - jArr5[i];
                ye8Var2.O(4);
                j3 += iArr[i];
                i++;
                H = H;
                ye8Var2 = ye8Var;
                j4 = g02;
                jArr2 = jArr4;
                jArr3 = jArr5;
            } else {
                throw bf8.a("Unhandled indirect reference", null);
            }
        }
        return Pair.create(Long.valueOf(g0), new im2(iArr, jArr, jArr2, jArr3));
    }

    @Override
    public final int b(defpackage.uf4 r50, defpackage.w41 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n05.b(uf4, w41):int");
    }

    @Override
    public final boolean c(uf4 uf4Var) {
        zq9 zq9Var;
        f7b a = w5e.a(uf4Var, true);
        if (a != null) {
            zq9Var = b16.u(a);
        } else {
            bw4 bw4Var = b16.b;
            zq9Var = zq9.e;
        }
        this.r = zq9Var;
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
            ((m05) sparseArray.valueAt(i)).e();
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
    public final void f(vf4 vf4Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            vf4Var = new vq4(vf4Var, this.a);
        }
        this.I = vf4Var;
        h();
        vmc[] vmcVarArr = new vmc[2];
        this.J = vmcVarArr;
        int i3 = 0;
        gx8 gx8Var = this.p;
        if (gx8Var != null) {
            vmcVarArr[0] = gx8Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            vmcVarArr[i] = this.I.n1(100, 5);
            i4 = 101;
            i++;
        }
        vmc[] vmcVarArr2 = (vmc[]) ayc.Z(i, this.J);
        this.J = vmcVarArr2;
        for (vmc vmcVar : vmcVarArr2) {
            vmcVar.g(Q);
        }
        List list = this.c;
        this.K = new vmc[list.size()];
        while (i3 < this.K.length) {
            vmc n1 = this.I.n1(i4, 3);
            n1.g((ix4) list.get(i3));
            this.K[i3] = n1;
            i3++;
            i4++;
        }
    }

    public final void h() {
        this.s = (byte) 0;
        this.v = 0;
    }

    public final void j(iha ihaVar, w41 w41Var) {
        this.I.A1(ihaVar);
        this.L = true;
        w41Var.a = this.O;
        h();
    }

    public final void m(long r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n05.m(long):void");
    }

    @Override
    public final tf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
