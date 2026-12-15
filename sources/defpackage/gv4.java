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
public final class gv4 implements cb4 {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final is4 Q;
    public long A;
    public long B;
    public fv4 C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public eb4 I;
    public fcc[] J;
    public fcc[] K;
    public boolean L;
    public boolean M;
    public long N;
    public long O;
    public final uob a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final t68 i;
    public final e3c j;
    public final ry4 o;
    public final ap8 p;
    public final zv9 q;
    public ji9 r;
    public byte s;
    public int t;
    public long u;
    public int v;
    public t68 w;
    public long x;
    public int y;
    public long z;
    public final vj2 k = new vj2((byte) 26);
    public final t68 l = new t68(16);
    public final t68 e = new t68(vqd.a);
    public final t68 f = new t68(6);
    public final t68 g = new t68();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        hs4 hs4Var = new hs4();
        hs4Var.s = um7.n("application/x-emsg");
        Q = new is4(hs4Var);
    }

    public gv4(uob uobVar, int i, e3c e3cVar, List list, ap8 ap8Var) {
        this.a = uobVar;
        this.b = i;
        this.j = e3cVar;
        this.c = DesugarCollections.unmodifiableList(list);
        this.p = ap8Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new t68(bArr);
        xu5 xu5Var = zu5.b;
        this.r = ji9.e;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = eb4.v;
        this.J = new fcc[0];
        this.K = new fcc[0];
        this.o = new ry4(new hx3(this, (byte) 24));
        this.q = new zv9((byte) 24);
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
            jo7 jo7Var = (jo7) arrayList.get(i);
            if (jo7Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = jo7Var.e.a;
                y69 b = g8f.b(bArr);
                if (b == null) {
                    uuid = null;
                } else {
                    uuid = (UUID) b.c;
                }
                if (uuid == null) {
                    lqd.f("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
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

    public static void k(t68 t68Var, int i, acc accVar) {
        boolean z;
        t68Var.N(i + 8);
        int m = t68Var.m();
        byte[] bArr = i01.a;
        if ((m & 1) == 0) {
            if ((m & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            int E = t68Var.E();
            if (E == 0) {
                Arrays.fill(accVar.l, 0, accVar.e, false);
                return;
            }
            int i2 = accVar.e;
            t68 t68Var2 = accVar.n;
            if (E == i2) {
                Arrays.fill(accVar.l, 0, E, z);
                t68Var2.K(t68Var.a());
                accVar.k = true;
                accVar.o = true;
                t68Var.k(0, t68Var2.c, t68Var2.a);
                t68Var2.N(0);
                accVar.o = false;
                return;
            }
            StringBuilder l = qs9.l(E, "Senc sample count ", " is different from fragment sample count");
            l.append(accVar.e);
            throw w68.a(l.toString(), null);
        }
        throw w68.d("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static Pair l(long j, t68 t68Var) {
        long G;
        long G2;
        t68 t68Var2 = t68Var;
        t68Var2.N(8);
        int e = i01.e(t68Var2.m());
        t68Var2.O(4);
        long C = t68Var2.C();
        if (e == 0) {
            G = t68Var2.C();
            G2 = t68Var2.C();
        } else {
            G = t68Var2.G();
            G2 = t68Var2.G();
        }
        long j2 = G2 + j;
        String str = pmc.a;
        long b0 = pmc.b0(G, 1000000L, C, RoundingMode.DOWN);
        t68Var2.O(2);
        int H = t68Var2.H();
        int[] iArr = new int[H];
        long[] jArr = new long[H];
        long[] jArr2 = new long[H];
        long[] jArr3 = new long[H];
        long j3 = j2;
        long j4 = b0;
        int i = 0;
        while (i < H) {
            int m = t68Var2.m();
            if ((Integer.MIN_VALUE & m) == 0) {
                long C2 = t68Var2.C();
                iArr[i] = m & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = j4;
                G += C2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                long b02 = pmc.b0(G, 1000000L, C, RoundingMode.DOWN);
                jArr4[i] = b02 - jArr5[i];
                t68Var2.O(4);
                j3 += iArr[i];
                i++;
                H = H;
                t68Var2 = t68Var;
                j4 = b02;
                jArr2 = jArr4;
                jArr3 = jArr5;
            } else {
                throw w68.a("Unhandled indirect reference", null);
            }
        }
        return Pair.create(Long.valueOf(b0), new ck2(iArr, jArr, jArr2, jArr3));
    }

    @Override
    public final int b(defpackage.db4 r50, defpackage.e31 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gv4.b(db4, e31):int");
    }

    @Override
    public final boolean c(db4 db4Var) {
        ji9 ji9Var;
        lxa a = vsd.a(db4Var, true);
        if (a != null) {
            ji9Var = zu5.u(a);
        } else {
            xu5 xu5Var = zu5.b;
            ji9Var = ji9.e;
        }
        this.r = ji9Var;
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
            ((fv4) sparseArray.valueAt(i)).e();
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
        fcc[] fccVarArr = new fcc[2];
        this.J = fccVarArr;
        int i3 = 0;
        ap8 ap8Var = this.p;
        if (ap8Var != null) {
            fccVarArr[0] = ap8Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            fccVarArr[i] = this.I.m0(100, 5);
            i4 = 101;
            i++;
        }
        fcc[] fccVarArr2 = (fcc[]) pmc.V(i, this.J);
        this.J = fccVarArr2;
        for (fcc fccVar : fccVarArr2) {
            fccVar.g(Q);
        }
        List list = this.c;
        this.K = new fcc[list.size()];
        while (i3 < this.K.length) {
            fcc m0 = this.I.m0(i4, 3);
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

    public final void j(y7a y7aVar, e31 e31Var) {
        this.I.w0(y7aVar);
        this.L = true;
        e31Var.a = this.O;
        h();
    }

    public final void m(long r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gv4.m(long):void");
    }

    @Override
    public final cb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
