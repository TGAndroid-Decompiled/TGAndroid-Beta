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
public final class iu4 implements ea4 {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final mr4 Q;
    public long A;
    public long B;
    public hu4 C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public ga4 I;
    public j9c[] J;
    public j9c[] K;
    public boolean L;
    public boolean M;
    public long N;
    public long O;
    public final zlb a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final l48 i;
    public final h0c j;
    public final sx4 o;
    public final sm8 p;
    public final ghd q;
    public yf9 r;
    public byte s;
    public int t;
    public long u;
    public int v;
    public l48 w;
    public long x;
    public int y;
    public long z;
    public final aj2 k = new aj2((byte) 27);
    public final l48 l = new l48(16);
    public final l48 e = new l48(aod.a);
    public final l48 f = new l48(6);
    public final l48 g = new l48();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        lr4 lr4Var = new lr4();
        lr4Var.s = uk7.n("application/x-emsg");
        Q = new mr4(lr4Var);
    }

    public iu4(zlb zlbVar, int i, h0c h0cVar, List list, sm8 sm8Var) {
        this.a = zlbVar;
        this.b = i;
        this.j = h0cVar;
        this.c = DesugarCollections.unmodifiableList(list);
        this.p = sm8Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new l48(bArr);
        ps5 ps5Var = rs5.b;
        this.r = yf9.e;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = ga4.v;
        this.J = new j9c[0];
        this.K = new j9c[0];
        this.o = new sx4(new kw3(this, (byte) 24));
        this.q = new ghd((byte) 22);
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

    public static kt3 i(ArrayList arrayList) {
        UUID uuid;
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            jm7 jm7Var = (jm7) arrayList.get(i);
            if (jm7Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = jm7Var.e.a;
                l49 b = j5f.b(bArr);
                if (b == null) {
                    uuid = null;
                } else {
                    uuid = (UUID) b.c;
                }
                if (uuid == null) {
                    qnd.f("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new jt3(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new kt3(null, false, (jt3[]) arrayList2.toArray(new jt3[0]));
    }

    public static void k(l48 l48Var, int i, e9c e9cVar) {
        boolean z;
        l48Var.N(i + 8);
        int m = l48Var.m();
        byte[] bArr = yz0.a;
        if ((m & 1) == 0) {
            if ((m & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            int E = l48Var.E();
            if (E == 0) {
                Arrays.fill(e9cVar.l, 0, e9cVar.e, false);
                return;
            }
            int i2 = e9cVar.e;
            l48 l48Var2 = e9cVar.n;
            if (E == i2) {
                Arrays.fill(e9cVar.l, 0, E, z);
                l48Var2.K(l48Var.a());
                e9cVar.k = true;
                e9cVar.o = true;
                l48Var.k(0, l48Var2.c, l48Var2.a);
                l48Var2.N(0);
                e9cVar.o = false;
                return;
            }
            StringBuilder l = io9.l(E, "Senc sample count ", " is different from fragment sample count");
            l.append(e9cVar.e);
            throw o48.a(l.toString(), null);
        }
        throw o48.d("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static Pair l(long j, l48 l48Var) {
        long G;
        long G2;
        l48 l48Var2 = l48Var;
        l48Var2.N(8);
        int e = yz0.e(l48Var2.m());
        l48Var2.O(4);
        long C = l48Var2.C();
        if (e == 0) {
            G = l48Var2.C();
            G2 = l48Var2.C();
        } else {
            G = l48Var2.G();
            G2 = l48Var2.G();
        }
        long j2 = G2 + j;
        String str = wjc.a;
        long b0 = wjc.b0(G, 1000000L, C, RoundingMode.DOWN);
        l48Var2.O(2);
        int H = l48Var2.H();
        int[] iArr = new int[H];
        long[] jArr = new long[H];
        long[] jArr2 = new long[H];
        long[] jArr3 = new long[H];
        long j3 = j2;
        long j4 = b0;
        int i = 0;
        while (i < H) {
            int m = l48Var2.m();
            if ((Integer.MIN_VALUE & m) == 0) {
                long C2 = l48Var2.C();
                iArr[i] = m & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = j4;
                G += C2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                long b02 = wjc.b0(G, 1000000L, C, RoundingMode.DOWN);
                jArr4[i] = b02 - jArr5[i];
                l48Var2.O(4);
                j3 += iArr[i];
                i++;
                H = H;
                l48Var2 = l48Var;
                j4 = b02;
                jArr2 = jArr4;
                jArr3 = jArr5;
            } else {
                throw o48.a("Unhandled indirect reference", null);
            }
        }
        return Pair.create(Long.valueOf(b0), new hj2(iArr, jArr, jArr2, jArr3));
    }

    @Override
    public final int b(defpackage.fa4 r50, defpackage.u21 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu4.b(fa4, u21):int");
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        yf9 yf9Var;
        ava a = bqd.a(fa4Var, true);
        if (a != null) {
            yf9Var = rs5.u(a);
        } else {
            ps5 ps5Var = rs5.b;
            yf9Var = yf9.e;
        }
        this.r = yf9Var;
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
            ((hu4) sparseArray.valueAt(i)).e();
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
    public final void f(ga4 ga4Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            ga4Var = new bl4(ga4Var, this.a);
        }
        this.I = ga4Var;
        h();
        j9c[] j9cVarArr = new j9c[2];
        this.J = j9cVarArr;
        int i3 = 0;
        sm8 sm8Var = this.p;
        if (sm8Var != null) {
            j9cVarArr[0] = sm8Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            j9cVarArr[i] = this.I.e0(100, 5);
            i4 = 101;
            i++;
        }
        j9c[] j9cVarArr2 = (j9c[]) wjc.V(i, this.J);
        this.J = j9cVarArr2;
        for (j9c j9cVar : j9cVarArr2) {
            j9cVar.g(Q);
        }
        List list = this.c;
        this.K = new j9c[list.size()];
        while (i3 < this.K.length) {
            j9c e0 = this.I.e0(i4, 3);
            e0.g((mr4) list.get(i3));
            this.K[i3] = e0;
            i3++;
            i4++;
        }
    }

    public final void h() {
        this.s = (byte) 0;
        this.v = 0;
    }

    public final void j(s5a s5aVar, u21 u21Var) {
        this.I.m0(s5aVar);
        this.L = true;
        u21Var.a = this.O;
        h();
    }

    public final void m(long r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu4.m(long):void");
    }

    @Override
    public final ea4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
