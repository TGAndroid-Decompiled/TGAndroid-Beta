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
public final class iw4 implements xb4 {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final et4 Q;
    public long A;
    public long B;
    public hw4 C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public zb4 I;
    public e0f[] J;
    public e0f[] K;
    public boolean L;
    public boolean M;
    public long N;
    public long O;
    public final dpb a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final r88 i;
    public final bre j;
    public final tz4 o;
    public final jq8 p;
    public final j75 q;
    public gj9 r;
    public byte s;
    public int t;
    public long u;
    public int v;
    public r88 w;
    public long x;
    public int y;
    public long z;
    public final ey3 k = new ey3((byte) 3);
    public final r88 l = new r88(16);
    public final r88 e = new r88(thg.a);
    public final r88 f = new r88(6);
    public final r88 g = new r88();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        dt4 dt4Var = new dt4();
        dt4Var.s = xn7.n("application/x-emsg");
        Q = new et4(dt4Var);
    }

    public iw4(dpb dpbVar, int i, bre breVar, List list, jq8 jq8Var) {
        this.a = dpbVar;
        this.b = i;
        this.j = breVar;
        this.c = DesugarCollections.unmodifiableList(list);
        this.p = jq8Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new r88(bArr);
        yr4 yr4Var = fv5.b;
        this.r = gj9.e;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = zb4.v;
        this.J = new e0f[0];
        this.K = new e0f[0];
        this.o = new tz4(new uu3(this, (byte) 27));
        this.q = new j75((byte) 24);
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

    public static xu3 i(ArrayList arrayList) {
        UUID uuid;
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            mp7 mp7Var = (mp7) arrayList.get(i);
            if (mp7Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = mp7Var.e.a;
                a89 b = izh.b(bArr);
                if (b == null) {
                    uuid = null;
                } else {
                    uuid = (UUID) b.c;
                }
                if (uuid == null) {
                    tgg.g("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new wu3(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new xu3(null, false, (wu3[]) arrayList2.toArray(new wu3[0]));
    }

    public static void k(r88 r88Var, int i, zze zzeVar) {
        boolean z;
        r88Var.N(i + 8);
        int m = r88Var.m();
        byte[] bArr = q01.a;
        if ((m & 1) == 0) {
            if ((m & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            int E = r88Var.E();
            if (E == 0) {
                Arrays.fill(zzeVar.l, 0, zzeVar.e, false);
                return;
            }
            int i2 = zzeVar.e;
            r88 r88Var2 = zzeVar.n;
            if (E == i2) {
                Arrays.fill(zzeVar.l, 0, E, z);
                r88Var2.K(r88Var.a());
                zzeVar.k = true;
                zzeVar.o = true;
                r88Var.k(0, r88Var2.c, r88Var2.a);
                r88Var2.N(0);
                zzeVar.o = false;
                return;
            }
            StringBuilder m2 = mob.m(E, "Senc sample count ", " is different from fragment sample count");
            m2.append(zzeVar.e);
            throw u88.a(m2.toString(), null);
        }
        throw u88.d("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static Pair l(long j, r88 r88Var) {
        long G;
        long G2;
        r88 r88Var2 = r88Var;
        r88Var2.N(8);
        int e = q01.e(r88Var2.m());
        r88Var2.O(4);
        long C = r88Var2.C();
        if (e == 0) {
            G = r88Var2.C();
            G2 = r88Var2.C();
        } else {
            G = r88Var2.G();
            G2 = r88Var2.G();
        }
        long j2 = G2 + j;
        String str = lbf.a;
        long g0 = lbf.g0(G, 1000000L, C, RoundingMode.DOWN);
        r88Var2.O(2);
        int H = r88Var2.H();
        int[] iArr = new int[H];
        long[] jArr = new long[H];
        long[] jArr2 = new long[H];
        long[] jArr3 = new long[H];
        long j3 = j2;
        long j4 = g0;
        int i = 0;
        while (i < H) {
            int m = r88Var2.m();
            if ((Integer.MIN_VALUE & m) == 0) {
                long C2 = r88Var2.C();
                iArr[i] = m & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = j4;
                G += C2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                long g02 = lbf.g0(G, 1000000L, C, RoundingMode.DOWN);
                jArr4[i] = g02 - jArr5[i];
                r88Var2.O(4);
                j3 += iArr[i];
                i++;
                H = H;
                r88Var2 = r88Var;
                j4 = g02;
                jArr2 = jArr4;
                jArr3 = jArr5;
            } else {
                throw u88.a("Unhandled indirect reference", null);
            }
        }
        return Pair.create(Long.valueOf(g0), new nj2(iArr, jArr, jArr2, jArr3));
    }

    @Override
    public final int b(defpackage.yb4 r50, defpackage.p31 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw4.b(yb4, p31):int");
    }

    @Override
    public final boolean c(yb4 yb4Var) {
        gj9 gj9Var;
        rxa a = ejg.a(yb4Var, true);
        if (a != null) {
            gj9Var = fv5.u(a);
        } else {
            yr4 yr4Var = fv5.b;
            gj9Var = gj9.e;
        }
        this.r = gj9Var;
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
            ((hw4) sparseArray.valueAt(i)).e();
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
    public final void f(zb4 zb4Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            zb4Var = new tm4(zb4Var, this.a);
        }
        this.I = zb4Var;
        h();
        e0f[] e0fVarArr = new e0f[2];
        this.J = e0fVarArr;
        int i3 = 0;
        jq8 jq8Var = this.p;
        if (jq8Var != null) {
            e0fVarArr[0] = jq8Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            e0fVarArr[i] = this.I.Z0(100, 5);
            i4 = 101;
            i++;
        }
        e0f[] e0fVarArr2 = (e0f[]) lbf.Z(i, this.J);
        this.J = e0fVarArr2;
        for (e0f e0fVar : e0fVarArr2) {
            e0fVar.g(Q);
        }
        List list = this.c;
        this.K = new e0f[list.size()];
        while (i3 < this.K.length) {
            e0f Z0 = this.I.Z0(i4, 3);
            Z0.g((et4) list.get(i3));
            this.K[i3] = Z0;
            i3++;
            i4++;
        }
    }

    public final void h() {
        this.s = (byte) 0;
        this.v = 0;
    }

    public final void j(b9a b9aVar, p31 p31Var) {
        this.I.h1(b9aVar);
        this.L = true;
        p31Var.a = this.O;
        h();
    }

    public final void m(long r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw4.m(long):void");
    }

    @Override
    public final xb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
