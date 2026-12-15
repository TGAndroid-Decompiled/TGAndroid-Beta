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
public final class iv4 implements cb4 {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final is4 Q;
    public long A;
    public long B;
    public hv4 C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public eb4 I;
    public hcc[] J;
    public hcc[] K;
    public boolean L;
    public boolean M;
    public long N;
    public long O;
    public final wob a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final v68 i;
    public final g3c j;
    public final ty4 o;
    public final cp8 p;
    public final bw9 q;
    public li9 r;
    public byte s;
    public int t;
    public long u;
    public int v;
    public v68 w;
    public long x;
    public int y;
    public long z;
    public final vj2 k = new vj2((byte) 26);
    public final v68 l = new v68(16);
    public final v68 e = new v68(xqd.a);
    public final v68 f = new v68(6);
    public final v68 g = new v68();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        hs4 hs4Var = new hs4();
        hs4Var.s = wm7.n("application/x-emsg");
        Q = new is4(hs4Var);
    }

    public iv4(wob wobVar, int i, g3c g3cVar, List list, cp8 cp8Var) {
        this.a = wobVar;
        this.b = i;
        this.j = g3cVar;
        this.c = DesugarCollections.unmodifiableList(list);
        this.p = cp8Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new v68(bArr);
        zu5 zu5Var = bv5.b;
        this.r = li9.e;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = eb4.v;
        this.J = new hcc[0];
        this.K = new hcc[0];
        this.o = new ty4(new hx3(this, (byte) 24));
        this.q = new bw9((byte) 24);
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

    public static hu3 i(ArrayList arrayList) {
        UUID uuid;
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            lo7 lo7Var = (lo7) arrayList.get(i);
            if (lo7Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = lo7Var.e.a;
                a79 b = i8f.b(bArr);
                if (b == null) {
                    uuid = null;
                } else {
                    uuid = (UUID) b.c;
                }
                if (uuid == null) {
                    nqd.f("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new gu3(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new hu3(null, false, (gu3[]) arrayList2.toArray(new gu3[0]));
    }

    public static void k(v68 v68Var, int i, ccc cccVar) {
        boolean z;
        v68Var.N(i + 8);
        int m = v68Var.m();
        byte[] bArr = i01.a;
        if ((m & 1) == 0) {
            if ((m & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            int E = v68Var.E();
            if (E == 0) {
                Arrays.fill(cccVar.l, 0, cccVar.e, false);
                return;
            }
            int i2 = cccVar.e;
            v68 v68Var2 = cccVar.n;
            if (E == i2) {
                Arrays.fill(cccVar.l, 0, E, z);
                v68Var2.K(v68Var.a());
                cccVar.k = true;
                cccVar.o = true;
                v68Var.k(0, v68Var2.c, v68Var2.a);
                v68Var2.N(0);
                cccVar.o = false;
                return;
            }
            StringBuilder l = ss9.l(E, "Senc sample count ", " is different from fragment sample count");
            l.append(cccVar.e);
            throw y68.a(l.toString(), null);
        }
        throw y68.d("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static Pair l(long j, v68 v68Var) {
        long G;
        long G2;
        v68 v68Var2 = v68Var;
        v68Var2.N(8);
        int e = i01.e(v68Var2.m());
        v68Var2.O(4);
        long C = v68Var2.C();
        if (e == 0) {
            G = v68Var2.C();
            G2 = v68Var2.C();
        } else {
            G = v68Var2.G();
            G2 = v68Var2.G();
        }
        long j2 = G2 + j;
        String str = smc.a;
        long b0 = smc.b0(G, 1000000L, C, RoundingMode.DOWN);
        v68Var2.O(2);
        int H = v68Var2.H();
        int[] iArr = new int[H];
        long[] jArr = new long[H];
        long[] jArr2 = new long[H];
        long[] jArr3 = new long[H];
        long j3 = j2;
        long j4 = b0;
        int i = 0;
        while (i < H) {
            int m = v68Var2.m();
            if ((Integer.MIN_VALUE & m) == 0) {
                long C2 = v68Var2.C();
                iArr[i] = m & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = j4;
                G += C2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                long b02 = smc.b0(G, 1000000L, C, RoundingMode.DOWN);
                jArr4[i] = b02 - jArr5[i];
                v68Var2.O(4);
                j3 += iArr[i];
                i++;
                H = H;
                v68Var2 = v68Var;
                j4 = b02;
                jArr2 = jArr4;
                jArr3 = jArr5;
            } else {
                throw y68.a("Unhandled indirect reference", null);
            }
        }
        return Pair.create(Long.valueOf(b0), new ck2(iArr, jArr, jArr2, jArr3));
    }

    @Override
    public final int b(defpackage.db4 r50, defpackage.e31 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iv4.b(db4, e31):int");
    }

    @Override
    public final boolean c(db4 db4Var) {
        li9 li9Var;
        nxa a = xsd.a(db4Var, true);
        if (a != null) {
            li9Var = bv5.u(a);
        } else {
            zu5 zu5Var = bv5.b;
            li9Var = li9.e;
        }
        this.r = li9Var;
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
            ((hv4) sparseArray.valueAt(i)).e();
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
    public final void f(eb4 eb4Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            eb4Var = new wl4(eb4Var, this.a);
        }
        this.I = eb4Var;
        h();
        hcc[] hccVarArr = new hcc[2];
        this.J = hccVarArr;
        int i3 = 0;
        cp8 cp8Var = this.p;
        if (cp8Var != null) {
            hccVarArr[0] = cp8Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            hccVarArr[i] = this.I.m0(100, 5);
            i4 = 101;
            i++;
        }
        hcc[] hccVarArr2 = (hcc[]) smc.V(i, this.J);
        this.J = hccVarArr2;
        for (hcc hccVar : hccVarArr2) {
            hccVar.g(Q);
        }
        List list = this.c;
        this.K = new hcc[list.size()];
        while (i3 < this.K.length) {
            hcc m0 = this.I.m0(i4, 3);
            m0.g((is4) list.get(i3));
            this.K[i3] = m0;
            i3++;
            i4++;
        }
    }

    public final void h() {
        this.s = (byte) 0;
        this.v = 0;
    }

    public final void j(a8a a8aVar, e31 e31Var) {
        this.I.w0(a8aVar);
        this.L = true;
        e31Var.a = this.O;
        h();
    }

    public final void m(long r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iv4.m(long):void");
    }

    @Override
    public final cb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
