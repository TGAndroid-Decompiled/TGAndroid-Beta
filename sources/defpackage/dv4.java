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
public final class dv4 implements za4 {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final fs4 Q;
    public long A;
    public long B;
    public cv4 C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public bb4 I;
    public wbc[] J;
    public wbc[] K;
    public boolean L;
    public boolean M;
    public long N;
    public long O;
    public final kob a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final p68 i;
    public final u2c j;
    public final oy4 o;
    public final wo8 p;
    public final vv9 q;
    public fi9 r;
    public byte s;
    public int t;
    public long u;
    public int v;
    public p68 w;
    public long x;
    public int y;
    public long z;
    public final vj2 k = new vj2((byte) 26);
    public final p68 l = new p68(16);
    public final p68 e = new p68(jqd.a);
    public final p68 f = new p68(6);
    public final p68 g = new p68();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        es4 es4Var = new es4();
        es4Var.s = qm7.n("application/x-emsg");
        Q = new fs4(es4Var);
    }

    public dv4(kob kobVar, int i, u2c u2cVar, List list, wo8 wo8Var) {
        this.a = kobVar;
        this.b = i;
        this.j = u2cVar;
        this.c = DesugarCollections.unmodifiableList(list);
        this.p = wo8Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new p68(bArr);
        uu5 uu5Var = wu5.b;
        this.r = fi9.e;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = bb4.v;
        this.J = new wbc[0];
        this.K = new wbc[0];
        this.o = new oy4(new ex3(this, (byte) 24));
        this.q = new vv9((byte) 24);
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

    public static eu3 i(ArrayList arrayList) {
        UUID uuid;
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            fo7 fo7Var = (fo7) arrayList.get(i);
            if (fo7Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = fo7Var.e.a;
                u69 b = u7f.b(bArr);
                if (b == null) {
                    uuid = null;
                } else {
                    uuid = (UUID) b.c;
                }
                if (uuid == null) {
                    zpd.f("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new du3(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new eu3(null, false, (du3[]) arrayList2.toArray(new du3[0]));
    }

    public static void k(p68 p68Var, int i, rbc rbcVar) {
        boolean z;
        p68Var.N(i + 8);
        int m = p68Var.m();
        byte[] bArr = i01.a;
        if ((m & 1) == 0) {
            if ((m & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            int E = p68Var.E();
            if (E == 0) {
                Arrays.fill(rbcVar.l, 0, rbcVar.e, false);
                return;
            }
            int i2 = rbcVar.e;
            p68 p68Var2 = rbcVar.n;
            if (E == i2) {
                Arrays.fill(rbcVar.l, 0, E, z);
                p68Var2.K(p68Var.a());
                rbcVar.k = true;
                rbcVar.o = true;
                p68Var.k(0, p68Var2.c, p68Var2.a);
                p68Var2.N(0);
                rbcVar.o = false;
                return;
            }
            StringBuilder l = ms9.l(E, "Senc sample count ", " is different from fragment sample count");
            l.append(rbcVar.e);
            throw s68.a(l.toString(), null);
        }
        throw s68.d("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static Pair l(long j, p68 p68Var) {
        long G;
        long G2;
        p68 p68Var2 = p68Var;
        p68Var2.N(8);
        int e = i01.e(p68Var2.m());
        p68Var2.O(4);
        long C = p68Var2.C();
        if (e == 0) {
            G = p68Var2.C();
            G2 = p68Var2.C();
        } else {
            G = p68Var2.G();
            G2 = p68Var2.G();
        }
        long j2 = G2 + j;
        String str = gmc.a;
        long b0 = gmc.b0(G, 1000000L, C, RoundingMode.DOWN);
        p68Var2.O(2);
        int H = p68Var2.H();
        int[] iArr = new int[H];
        long[] jArr = new long[H];
        long[] jArr2 = new long[H];
        long[] jArr3 = new long[H];
        long j3 = j2;
        long j4 = b0;
        int i = 0;
        while (i < H) {
            int m = p68Var2.m();
            if ((Integer.MIN_VALUE & m) == 0) {
                long C2 = p68Var2.C();
                iArr[i] = m & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = j4;
                G += C2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                long b02 = gmc.b0(G, 1000000L, C, RoundingMode.DOWN);
                jArr4[i] = b02 - jArr5[i];
                p68Var2.O(4);
                j3 += iArr[i];
                i++;
                H = H;
                p68Var2 = p68Var;
                j4 = b02;
                jArr2 = jArr4;
                jArr3 = jArr5;
            } else {
                throw s68.a("Unhandled indirect reference", null);
            }
        }
        return Pair.create(Long.valueOf(b0), new ck2(iArr, jArr, jArr2, jArr3));
    }

    @Override
    public final int b(defpackage.ab4 r50, defpackage.e31 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dv4.b(ab4, e31):int");
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        fi9 fi9Var;
        hxa a = jsd.a(ab4Var, true);
        if (a != null) {
            fi9Var = wu5.u(a);
        } else {
            uu5 uu5Var = wu5.b;
            fi9Var = fi9.e;
        }
        this.r = fi9Var;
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
            ((cv4) sparseArray.valueAt(i)).e();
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
    public final void f(bb4 bb4Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            bb4Var = new tl4(bb4Var, this.a);
        }
        this.I = bb4Var;
        h();
        wbc[] wbcVarArr = new wbc[2];
        this.J = wbcVarArr;
        int i3 = 0;
        wo8 wo8Var = this.p;
        if (wo8Var != null) {
            wbcVarArr[0] = wo8Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            wbcVarArr[i] = this.I.m0(100, 5);
            i4 = 101;
            i++;
        }
        wbc[] wbcVarArr2 = (wbc[]) gmc.V(i, this.J);
        this.J = wbcVarArr2;
        for (wbc wbcVar : wbcVarArr2) {
            wbcVar.g(Q);
        }
        List list = this.c;
        this.K = new wbc[list.size()];
        while (i3 < this.K.length) {
            wbc m0 = this.I.m0(i4, 3);
            m0.g((fs4) list.get(i3));
            this.K[i3] = m0;
            i3++;
            i4++;
        }
    }

    public final void h() {
        this.s = (byte) 0;
        this.v = 0;
    }

    public final void j(u7a u7aVar, e31 e31Var) {
        this.I.w0(u7aVar);
        this.L = true;
        e31Var.a = this.O;
        h();
    }

    public final void m(long r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dv4.m(long):void");
    }

    @Override
    public final za4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
