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
public final class js4 implements p84 {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final np4 Q;
    public long A;
    public long B;
    public is4 C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public r84 I;
    public v5c[] J;
    public v5c[] K;
    public boolean L;
    public boolean M;
    public long N;
    public long O;
    public final nib a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final i18 i;
    public final rwb j;
    public final sv4 o;
    public final pj8 p;
    public final o15 q;
    public yc9 r;
    public byte s;
    public int t;
    public long u;
    public int v;
    public i18 w;
    public long x;
    public int y;
    public long z;
    public final vz6 k = new vz6((byte) 25);
    public final i18 l = new i18(16);
    public final i18 e = new i18(hkd.a);
    public final i18 f = new i18(6);
    public final i18 g = new i18();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        mp4 mp4Var = new mp4();
        mp4Var.s = oi7.n("application/x-emsg");
        Q = new np4(mp4Var);
    }

    public js4(nib nibVar, int i, rwb rwbVar, List list, pj8 pj8Var) {
        this.a = nibVar;
        this.b = i;
        this.j = rwbVar;
        this.c = DesugarCollections.unmodifiableList(list);
        this.p = pj8Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new i18(bArr);
        qq5 qq5Var = sq5.b;
        this.r = yc9.e;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = r84.v;
        this.J = new v5c[0];
        this.K = new v5c[0];
        this.o = new sv4(new yu3(this, (byte) 23));
        this.q = new o15((byte) 19);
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

    public static ur3 i(ArrayList arrayList) {
        UUID uuid;
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            hk7 hk7Var = (hk7) arrayList.get(i);
            if (hk7Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = hk7Var.e.a;
                i19 b = o1f.b(bArr);
                if (b == null) {
                    uuid = null;
                } else {
                    uuid = (UUID) b.c;
                }
                if (uuid == null) {
                    xjd.f("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new tr3(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new ur3(null, false, (tr3[]) arrayList2.toArray(new tr3[0]));
    }

    public static void k(i18 i18Var, int i, q5c q5cVar) {
        boolean z;
        i18Var.N(i + 8);
        int m = i18Var.m();
        byte[] bArr = az0.a;
        if ((m & 1) == 0) {
            if ((m & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            int E = i18Var.E();
            if (E == 0) {
                Arrays.fill(q5cVar.l, 0, q5cVar.e, false);
                return;
            }
            int i2 = q5cVar.e;
            i18 i18Var2 = q5cVar.n;
            if (E == i2) {
                Arrays.fill(q5cVar.l, 0, E, z);
                i18Var2.K(i18Var.a());
                q5cVar.k = true;
                q5cVar.o = true;
                i18Var.k(0, i18Var2.c, i18Var2.a);
                i18Var2.N(0);
                q5cVar.o = false;
                return;
            }
            StringBuilder l = jl9.l(E, "Senc sample count ", " is different from fragment sample count");
            l.append(q5cVar.e);
            throw l18.a(l.toString(), null);
        }
        throw l18.d("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static Pair l(long j, i18 i18Var) {
        long G;
        long G2;
        i18 i18Var2 = i18Var;
        i18Var2.N(8);
        int e = az0.e(i18Var2.m());
        i18Var2.O(4);
        long C = i18Var2.C();
        if (e == 0) {
            G = i18Var2.C();
            G2 = i18Var2.C();
        } else {
            G = i18Var2.G();
            G2 = i18Var2.G();
        }
        long j2 = G2 + j;
        String str = egc.a;
        long b0 = egc.b0(G, 1000000L, C, RoundingMode.DOWN);
        i18Var2.O(2);
        int H = i18Var2.H();
        int[] iArr = new int[H];
        long[] jArr = new long[H];
        long[] jArr2 = new long[H];
        long[] jArr3 = new long[H];
        long j3 = j2;
        long j4 = b0;
        int i = 0;
        while (i < H) {
            int m = i18Var2.m();
            if ((Integer.MIN_VALUE & m) == 0) {
                long C2 = i18Var2.C();
                iArr[i] = m & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = j4;
                G += C2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                long b02 = egc.b0(G, 1000000L, C, RoundingMode.DOWN);
                jArr4[i] = b02 - jArr5[i];
                i18Var2.O(4);
                j3 += iArr[i];
                i++;
                H = H;
                i18Var2 = i18Var;
                j4 = b02;
                jArr2 = jArr4;
                jArr3 = jArr5;
            } else {
                throw l18.a("Unhandled indirect reference", null);
            }
        }
        return Pair.create(Long.valueOf(b0), new bi2(iArr, jArr, jArr2, jArr3));
    }

    @Override
    public final int b(defpackage.q84 r50, defpackage.w11 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.js4.b(q84, w11):int");
    }

    @Override
    public final boolean c(q84 q84Var) {
        yc9 yc9Var;
        pra a = hmd.a(q84Var, true);
        if (a != null) {
            yc9Var = sq5.u(a);
        } else {
            qq5 qq5Var = sq5.b;
            yc9Var = yc9.e;
        }
        this.r = yc9Var;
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
            ((is4) sparseArray.valueAt(i)).e();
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
    public final void f(r84 r84Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            r84Var = new zi4(r84Var, this.a);
        }
        this.I = r84Var;
        h();
        v5c[] v5cVarArr = new v5c[2];
        this.J = v5cVarArr;
        int i3 = 0;
        pj8 pj8Var = this.p;
        if (pj8Var != null) {
            v5cVarArr[0] = pj8Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            v5cVarArr[i] = this.I.e0(100, 5);
            i4 = 101;
            i++;
        }
        v5c[] v5cVarArr2 = (v5c[]) egc.V(i, this.J);
        this.J = v5cVarArr2;
        for (v5c v5cVar : v5cVarArr2) {
            v5cVar.g(Q);
        }
        List list = this.c;
        this.K = new v5c[list.size()];
        while (i3 < this.K.length) {
            v5c e0 = this.I.e0(i4, 3);
            e0.g((np4) list.get(i3));
            this.K[i3] = e0;
            i3++;
            i4++;
        }
    }

    public final void h() {
        this.s = (byte) 0;
        this.v = 0;
    }

    public final void j(r2a r2aVar, w11 w11Var) {
        this.I.m0(r2aVar);
        this.L = true;
        w11Var.a = this.O;
        h();
    }

    public final void m(long r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.js4.m(long):void");
    }

    @Override
    public final p84 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
