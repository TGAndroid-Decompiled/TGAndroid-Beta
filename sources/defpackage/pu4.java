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
public final class pu4 implements la4 {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final sr4 Q;
    public long A;
    public long B;
    public ou4 C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public na4 I;
    public dac[] J;
    public dac[] K;
    public boolean L;
    public boolean M;
    public long N;
    public long O;
    public final zmb a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final o58 i;
    public final d1c j;
    public final ay4 o;
    public final wn8 p;
    public final xhd q;
    public dh9 r;
    public byte s;
    public int t;
    public long u;
    public int v;
    public o58 w;
    public long x;
    public int y;
    public long z;
    public final jj2 k = new jj2((byte) 26);
    public final o58 l = new o58(16);
    public final o58 e = new o58(rod.a);
    public final o58 f = new o58(6);
    public final o58 g = new o58();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        rr4 rr4Var = new rr4();
        rr4Var.s = tl7.n("application/x-emsg");
        Q = new sr4(rr4Var);
    }

    public pu4(zmb zmbVar, int i, d1c d1cVar, List list, wn8 wn8Var) {
        this.a = zmbVar;
        this.b = i;
        this.j = d1cVar;
        this.c = DesugarCollections.unmodifiableList(list);
        this.p = wn8Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new o58(bArr);
        zt5 zt5Var = bu5.b;
        this.r = dh9.e;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = na4.v;
        this.J = new dac[0];
        this.K = new dac[0];
        this.o = new ay4(new lw3(this, (byte) 25));
        this.q = new xhd((byte) 21);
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

    public static qt3 i(ArrayList arrayList) {
        UUID uuid;
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            in7 in7Var = (in7) arrayList.get(i);
            if (in7Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = in7Var.e.a;
                t59 b = z5f.b(bArr);
                if (b == null) {
                    uuid = null;
                } else {
                    uuid = (UUID) b.c;
                }
                if (uuid == null) {
                    hod.f("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new pt3(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new qt3(null, false, (pt3[]) arrayList2.toArray(new pt3[0]));
    }

    public static void k(o58 o58Var, int i, y9c y9cVar) {
        boolean z;
        o58Var.N(i + 8);
        int m = o58Var.m();
        byte[] bArr = i01.a;
        if ((m & 1) == 0) {
            if ((m & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            int E = o58Var.E();
            if (E == 0) {
                Arrays.fill(y9cVar.l, 0, y9cVar.e, false);
                return;
            }
            int i2 = y9cVar.e;
            o58 o58Var2 = y9cVar.n;
            if (E == i2) {
                Arrays.fill(y9cVar.l, 0, E, z);
                o58Var2.K(o58Var.a());
                y9cVar.k = true;
                y9cVar.o = true;
                o58Var.k(0, o58Var2.c, o58Var2.a);
                o58Var2.N(0);
                y9cVar.o = false;
                return;
            }
            StringBuilder m2 = gp9.m(E, "Senc sample count ", " is different from fragment sample count");
            m2.append(y9cVar.e);
            throw r58.a(m2.toString(), null);
        }
        throw r58.d("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static Pair l(long j, o58 o58Var) {
        long G;
        long G2;
        o58 o58Var2 = o58Var;
        o58Var2.N(8);
        int e = i01.e(o58Var2.m());
        o58Var2.O(4);
        long C = o58Var2.C();
        if (e == 0) {
            G = o58Var2.C();
            G2 = o58Var2.C();
        } else {
            G = o58Var2.G();
            G2 = o58Var2.G();
        }
        long j2 = G2 + j;
        String str = nkc.a;
        long b0 = nkc.b0(G, 1000000L, C, RoundingMode.DOWN);
        o58Var2.O(2);
        int H = o58Var2.H();
        int[] iArr = new int[H];
        long[] jArr = new long[H];
        long[] jArr2 = new long[H];
        long[] jArr3 = new long[H];
        long j3 = j2;
        long j4 = b0;
        int i = 0;
        while (i < H) {
            int m = o58Var2.m();
            if ((Integer.MIN_VALUE & m) == 0) {
                long C2 = o58Var2.C();
                iArr[i] = m & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = j4;
                G += C2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                long b02 = nkc.b0(G, 1000000L, C, RoundingMode.DOWN);
                jArr4[i] = b02 - jArr5[i];
                o58Var2.O(4);
                j3 += iArr[i];
                i++;
                H = H;
                o58Var2 = o58Var;
                j4 = b02;
                jArr2 = jArr4;
                jArr3 = jArr5;
            } else {
                throw r58.a("Unhandled indirect reference", null);
            }
        }
        return Pair.create(Long.valueOf(b0), new qj2(iArr, jArr, jArr2, jArr3));
    }

    @Override
    public final int b(defpackage.ma4 r50, defpackage.e31 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu4.b(ma4, e31):int");
    }

    @Override
    public final boolean c(ma4 ma4Var) {
        dh9 dh9Var;
        yva a = rqd.a(ma4Var, true);
        if (a != null) {
            dh9Var = bu5.u(a);
        } else {
            zt5 zt5Var = bu5.b;
            dh9Var = dh9.e;
        }
        this.r = dh9Var;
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
            ((ou4) sparseArray.valueAt(i)).e();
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
    public final void f(na4 na4Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            na4Var = new hl4(na4Var, this.a);
        }
        this.I = na4Var;
        h();
        dac[] dacVarArr = new dac[2];
        this.J = dacVarArr;
        int i3 = 0;
        wn8 wn8Var = this.p;
        if (wn8Var != null) {
            dacVarArr[0] = wn8Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            dacVarArr[i] = this.I.o0(100, 5);
            i4 = 101;
            i++;
        }
        dac[] dacVarArr2 = (dac[]) nkc.V(i, this.J);
        this.J = dacVarArr2;
        for (dac dacVar : dacVarArr2) {
            dacVar.g(Q);
        }
        List list = this.c;
        this.K = new dac[list.size()];
        while (i3 < this.K.length) {
            dac o0 = this.I.o0(i4, 3);
            o0.g((sr4) list.get(i3));
            this.K[i3] = o0;
            i3++;
            i4++;
        }
    }

    public final void h() {
        this.s = (byte) 0;
        this.v = 0;
    }

    public final void j(q6a q6aVar, e31 e31Var) {
        this.I.Q0(q6aVar);
        this.L = true;
        e31Var.a = this.O;
        h();
    }

    public final void m(long r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu4.m(long):void");
    }

    @Override
    public final la4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
