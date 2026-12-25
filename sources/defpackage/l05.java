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
public final class l05 implements rf4 {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final gx4 Q;
    public long A;
    public long B;
    public k05 C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public tf4 I;
    public llc[] J;
    public llc[] K;
    public boolean L;
    public boolean M;
    public long N;
    public long O;
    public final sxb a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final yd8 i;
    public final kcc j;
    public final w35 o;
    public final gw8 p;
    public final ob5 q;
    public zp9 r;
    public byte s;
    public int t;
    public long u;
    public int v;
    public yd8 w;
    public long x;
    public int y;
    public long z;
    public final la7 k = new la7((byte) 29);
    public final yd8 l = new yd8(16);
    public final yd8 e = new yd8(b3e.a);
    public final yd8 f = new yd8(6);
    public final yd8 g = new yd8();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        fx4 fx4Var = new fx4();
        fx4Var.s = lt7.n("application/x-emsg");
        Q = new gx4(fx4Var);
    }

    public l05(sxb sxbVar, int i, kcc kccVar, List list, gw8 gw8Var) {
        this.a = sxbVar;
        this.b = i;
        this.j = kccVar;
        this.c = DesugarCollections.unmodifiableList(list);
        this.p = gw8Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new yd8(bArr);
        zv4 zv4Var = x06.b;
        this.r = zp9.e;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = tf4.v;
        this.J = new llc[0];
        this.K = new llc[0];
        this.o = new w35(new yx3(this, (byte) 27));
        this.q = new ob5((byte) 19);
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

    public static by3 i(ArrayList arrayList) {
        UUID uuid;
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            av7 av7Var = (av7) arrayList.get(i);
            if (av7Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = av7Var.e.a;
                le9 b = lkf.b(bArr);
                if (b == null) {
                    uuid = null;
                } else {
                    uuid = (UUID) b.c;
                }
                if (uuid == null) {
                    b2e.g("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new ay3(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new by3(null, false, (ay3[]) arrayList2.toArray(new ay3[0]));
    }

    public static void k(yd8 yd8Var, int i, glc glcVar) {
        boolean z;
        yd8Var.N(i + 8);
        int m = yd8Var.m();
        byte[] bArr = v11.a;
        if ((m & 1) == 0) {
            if ((m & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            int E = yd8Var.E();
            if (E == 0) {
                Arrays.fill(glcVar.l, 0, glcVar.e, false);
                return;
            }
            int i2 = glcVar.e;
            yd8 yd8Var2 = glcVar.n;
            if (E == i2) {
                Arrays.fill(glcVar.l, 0, E, z);
                yd8Var2.K(yd8Var.a());
                glcVar.k = true;
                glcVar.o = true;
                yd8Var.k(0, yd8Var2.c, yd8Var2.a);
                yd8Var2.N(0);
                glcVar.o = false;
                return;
            }
            StringBuilder l = bxb.l(E, "Senc sample count ", " is different from fragment sample count");
            l.append(glcVar.e);
            throw be8.a(l.toString(), null);
        }
        throw be8.d("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static Pair l(long j, yd8 yd8Var) {
        long G;
        long G2;
        yd8 yd8Var2 = yd8Var;
        yd8Var2.N(8);
        int e = v11.e(yd8Var2.m());
        yd8Var2.O(4);
        long C = yd8Var2.C();
        if (e == 0) {
            G = yd8Var2.C();
            G2 = yd8Var2.C();
        } else {
            G = yd8Var2.G();
            G2 = yd8Var2.G();
        }
        long j2 = G2 + j;
        String str = swc.a;
        long g0 = swc.g0(G, 1000000L, C, RoundingMode.DOWN);
        yd8Var2.O(2);
        int H = yd8Var2.H();
        int[] iArr = new int[H];
        long[] jArr = new long[H];
        long[] jArr2 = new long[H];
        long[] jArr3 = new long[H];
        long j3 = j2;
        long j4 = g0;
        int i = 0;
        while (i < H) {
            int m = yd8Var2.m();
            if ((Integer.MIN_VALUE & m) == 0) {
                long C2 = yd8Var2.C();
                iArr[i] = m & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = j4;
                G += C2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                long g02 = swc.g0(G, 1000000L, C, RoundingMode.DOWN);
                jArr4[i] = g02 - jArr5[i];
                yd8Var2.O(4);
                j3 += iArr[i];
                i++;
                H = H;
                yd8Var2 = yd8Var;
                j4 = g02;
                jArr2 = jArr4;
                jArr3 = jArr5;
            } else {
                throw be8.a("Unhandled indirect reference", null);
            }
        }
        return Pair.create(Long.valueOf(g0), new gm2(iArr, jArr, jArr2, jArr3));
    }

    @Override
    public final int b(defpackage.sf4 r50, defpackage.u41 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l05.b(sf4, u41):int");
    }

    @Override
    public final boolean c(sf4 sf4Var) {
        zp9 zp9Var;
        g6b a = o4e.a(sf4Var, true);
        if (a != null) {
            zp9Var = x06.u(a);
        } else {
            zv4 zv4Var = x06.b;
            zp9Var = zp9.e;
        }
        this.r = zp9Var;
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
            ((k05) sparseArray.valueAt(i)).e();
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
    public final void f(tf4 tf4Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            tf4Var = new tq4(tf4Var, this.a);
        }
        this.I = tf4Var;
        h();
        llc[] llcVarArr = new llc[2];
        this.J = llcVarArr;
        int i3 = 0;
        gw8 gw8Var = this.p;
        if (gw8Var != null) {
            llcVarArr[0] = gw8Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            llcVarArr[i] = this.I.m1(100, 5);
            i4 = 101;
            i++;
        }
        llc[] llcVarArr2 = (llc[]) swc.Z(i, this.J);
        this.J = llcVarArr2;
        for (llc llcVar : llcVarArr2) {
            llcVar.g(Q);
        }
        List list = this.c;
        this.K = new llc[list.size()];
        while (i3 < this.K.length) {
            llc m1 = this.I.m1(i4, 3);
            m1.g((gx4) list.get(i3));
            this.K[i3] = m1;
            i3++;
            i4++;
        }
    }

    public final void h() {
        this.s = (byte) 0;
        this.v = 0;
    }

    public final void j(iga igaVar, u41 u41Var) {
        this.I.z1(igaVar);
        this.L = true;
        u41Var.a = this.O;
        h();
    }

    public final void m(long r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l05.m(long):void");
    }

    @Override
    public final rf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
