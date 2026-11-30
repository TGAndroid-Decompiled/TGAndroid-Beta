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
public final class es4 implements n84 {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final ip4 Q;
    public long A;
    public long B;
    public ds4 C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public p84 I;
    public o4c[] J;
    public o4c[] K;
    public boolean L;
    public boolean M;
    public long N;
    public long O;
    public final ghb a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final b08 i;
    public final kvb j;
    public final ko o;
    public final hi8 p;
    public final t05 q;
    public rb9 r;
    public byte s;
    public int t;
    public long u;
    public int v;
    public b08 w;
    public long x;
    public int y;
    public long z;
    public final uy6 k = new uy6((byte) 25);
    public final b08 l = new b08(16);
    public final b08 e = new b08(oid.a);
    public final b08 f = new b08(6);
    public final b08 g = new b08();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        hp4 hp4Var = new hp4();
        hp4Var.s = lh7.n("application/x-emsg");
        Q = new ip4(hp4Var);
    }

    public es4(ghb ghbVar, int i, kvb kvbVar, List list, hi8 hi8Var) {
        this.a = ghbVar;
        this.b = i;
        this.j = kvbVar;
        this.c = DesugarCollections.unmodifiableList(list);
        this.p = hi8Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new b08(bArr);
        mp5 mp5Var = op5.b;
        this.r = rb9.e;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = p84.v;
        this.J = new o4c[0];
        this.K = new o4c[0];
        this.o = new ko(new ou3(this, (byte) 24));
        this.q = new t05((byte) 19);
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

    public static rr3 i(ArrayList arrayList) {
        UUID uuid;
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            fj7 fj7Var = (fj7) arrayList.get(i);
            if (fj7Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = fj7Var.e.a;
                zz8 b = jze.b(bArr);
                if (b == null) {
                    uuid = null;
                } else {
                    uuid = (UUID) b.c;
                }
                if (uuid == null) {
                    bid.f("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new qr3(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new rr3(null, false, (qr3[]) arrayList2.toArray(new qr3[0]));
    }

    public static void k(b08 b08Var, int i, j4c j4cVar) {
        boolean z;
        b08Var.N(i + 8);
        int m = b08Var.m();
        byte[] bArr = az0.a;
        if ((m & 1) == 0) {
            if ((m & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            int E = b08Var.E();
            if (E == 0) {
                Arrays.fill(j4cVar.l, 0, j4cVar.e, false);
                return;
            }
            int i2 = j4cVar.e;
            b08 b08Var2 = j4cVar.n;
            if (E == i2) {
                Arrays.fill(j4cVar.l, 0, E, z);
                b08Var2.K(b08Var.a());
                j4cVar.k = true;
                j4cVar.o = true;
                b08Var.k(0, b08Var2.c, b08Var2.a);
                b08Var2.N(0);
                j4cVar.o = false;
                return;
            }
            StringBuilder m2 = ck9.m(E, "Senc sample count ", " is different from fragment sample count");
            m2.append(j4cVar.e);
            throw e08.a(m2.toString(), null);
        }
        throw e08.d("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static Pair l(long j, b08 b08Var) {
        long G;
        long G2;
        b08 b08Var2 = b08Var;
        b08Var2.N(8);
        int e = az0.e(b08Var2.m());
        b08Var2.O(4);
        long C = b08Var2.C();
        if (e == 0) {
            G = b08Var2.C();
            G2 = b08Var2.C();
        } else {
            G = b08Var2.G();
            G2 = b08Var2.G();
        }
        long j2 = G2 + j;
        String str = xec.a;
        long b0 = xec.b0(G, 1000000L, C, RoundingMode.DOWN);
        b08Var2.O(2);
        int H = b08Var2.H();
        int[] iArr = new int[H];
        long[] jArr = new long[H];
        long[] jArr2 = new long[H];
        long[] jArr3 = new long[H];
        long j3 = j2;
        long j4 = b0;
        int i = 0;
        while (i < H) {
            int m = b08Var2.m();
            if ((Integer.MIN_VALUE & m) == 0) {
                long C2 = b08Var2.C();
                iArr[i] = m & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = j4;
                G += C2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                long b02 = xec.b0(G, 1000000L, C, RoundingMode.DOWN);
                jArr4[i] = b02 - jArr5[i];
                b08Var2.O(4);
                j3 += iArr[i];
                i++;
                H = H;
                b08Var2 = b08Var;
                j4 = b02;
                jArr2 = jArr4;
                jArr3 = jArr5;
            } else {
                throw e08.a("Unhandled indirect reference", null);
            }
        }
        return Pair.create(Long.valueOf(b0), new ai2(iArr, jArr, jArr2, jArr3));
    }

    @Override
    public final int b(defpackage.o84 r50, defpackage.w11 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.es4.b(o84, w11):int");
    }

    @Override
    public final boolean c(o84 o84Var) {
        rb9 rb9Var;
        hqa a = nkd.a(o84Var, true);
        if (a != null) {
            rb9Var = op5.u(a);
        } else {
            mp5 mp5Var = op5.b;
            rb9Var = rb9.e;
        }
        this.r = rb9Var;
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
            ((ds4) sparseArray.valueAt(i)).e();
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
    public final void f(p84 p84Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            p84Var = new si4(p84Var, this.a);
        }
        this.I = p84Var;
        h();
        o4c[] o4cVarArr = new o4c[2];
        this.J = o4cVarArr;
        int i3 = 0;
        hi8 hi8Var = this.p;
        if (hi8Var != null) {
            o4cVarArr[0] = hi8Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            o4cVarArr[i] = this.I.e0(100, 5);
            i4 = 101;
            i++;
        }
        o4c[] o4cVarArr2 = (o4c[]) xec.V(i, this.J);
        this.J = o4cVarArr2;
        for (o4c o4cVar : o4cVarArr2) {
            o4cVar.g(Q);
        }
        List list = this.c;
        this.K = new o4c[list.size()];
        while (i3 < this.K.length) {
            o4c e0 = this.I.e0(i4, 3);
            e0.g((ip4) list.get(i3));
            this.K[i3] = e0;
            i3++;
            i4++;
        }
    }

    public final void h() {
        this.s = (byte) 0;
        this.v = 0;
    }

    public final void j(k1a k1aVar, w11 w11Var) {
        this.I.m0(k1aVar);
        this.L = true;
        w11Var.a = this.O;
        h();
    }

    public final void m(long r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.es4.m(long):void");
    }

    @Override
    public final n84 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
