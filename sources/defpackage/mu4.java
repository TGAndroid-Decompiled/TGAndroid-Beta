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
public final class mu4 implements ia4 {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final or4 Q;
    public long A;
    public long B;
    public lu4 C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public ka4 I;
    public p9c[] J;
    public p9c[] K;
    public boolean L;
    public boolean M;
    public long N;
    public long O;
    public final hmb a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final r48 i;
    public final o0c j;
    public final yx4 o;
    public final zm8 p;
    public final in6 q;
    public ig9 r;
    public byte s;
    public int t;
    public long u;
    public int v;
    public r48 w;
    public long x;
    public int y;
    public long z;
    public final fj2 k = new fj2((byte) 26);
    public final r48 l = new r48(16);
    public final r48 e = new r48(fod.a);
    public final r48 f = new r48(6);
    public final r48 g = new r48();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        nr4 nr4Var = new nr4();
        nr4Var.s = al7.n("application/x-emsg");
        Q = new or4(nr4Var);
    }

    public mu4(hmb hmbVar, int i, o0c o0cVar, List list, zm8 zm8Var) {
        this.a = hmbVar;
        this.b = i;
        this.j = o0cVar;
        this.c = DesugarCollections.unmodifiableList(list);
        this.p = zm8Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new r48(bArr);
        ws5 ws5Var = ys5.b;
        this.r = ig9.e;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = ka4.v;
        this.J = new p9c[0];
        this.K = new p9c[0];
        this.o = new yx4(new ow3(this, (byte) 24));
        this.q = new in6((byte) 19);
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

    public static ot3 i(ArrayList arrayList) {
        UUID uuid;
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            pm7 pm7Var = (pm7) arrayList.get(i);
            if (pm7Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = pm7Var.e.a;
                u49 b = n5f.b(bArr);
                if (b == null) {
                    uuid = null;
                } else {
                    uuid = (UUID) b.c;
                }
                if (uuid == null) {
                    vnd.f("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new nt3(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new ot3(null, false, (nt3[]) arrayList2.toArray(new nt3[0]));
    }

    public static void k(r48 r48Var, int i, k9c k9cVar) {
        boolean z;
        r48Var.N(i + 8);
        int m = r48Var.m();
        byte[] bArr = d01.a;
        if ((m & 1) == 0) {
            if ((m & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            int E = r48Var.E();
            if (E == 0) {
                Arrays.fill(k9cVar.l, 0, k9cVar.e, false);
                return;
            }
            int i2 = k9cVar.e;
            r48 r48Var2 = k9cVar.n;
            if (E == i2) {
                Arrays.fill(k9cVar.l, 0, E, z);
                r48Var2.K(r48Var.a());
                k9cVar.k = true;
                k9cVar.o = true;
                r48Var.k(0, r48Var2.c, r48Var2.a);
                r48Var2.N(0);
                k9cVar.o = false;
                return;
            }
            StringBuilder m2 = to9.m(E, "Senc sample count ", " is different from fragment sample count");
            m2.append(k9cVar.e);
            throw u48.a(m2.toString(), null);
        }
        throw u48.d("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static Pair l(long j, r48 r48Var) {
        long G;
        long G2;
        r48 r48Var2 = r48Var;
        r48Var2.N(8);
        int e = d01.e(r48Var2.m());
        r48Var2.O(4);
        long C = r48Var2.C();
        if (e == 0) {
            G = r48Var2.C();
            G2 = r48Var2.C();
        } else {
            G = r48Var2.G();
            G2 = r48Var2.G();
        }
        long j2 = G2 + j;
        String str = dkc.a;
        long b0 = dkc.b0(G, 1000000L, C, RoundingMode.DOWN);
        r48Var2.O(2);
        int H = r48Var2.H();
        int[] iArr = new int[H];
        long[] jArr = new long[H];
        long[] jArr2 = new long[H];
        long[] jArr3 = new long[H];
        long j3 = j2;
        long j4 = b0;
        int i = 0;
        while (i < H) {
            int m = r48Var2.m();
            if ((Integer.MIN_VALUE & m) == 0) {
                long C2 = r48Var2.C();
                iArr[i] = m & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = j4;
                G += C2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                long b02 = dkc.b0(G, 1000000L, C, RoundingMode.DOWN);
                jArr4[i] = b02 - jArr5[i];
                r48Var2.O(4);
                j3 += iArr[i];
                i++;
                H = H;
                r48Var2 = r48Var;
                j4 = b02;
                jArr2 = jArr4;
                jArr3 = jArr5;
            } else {
                throw u48.a("Unhandled indirect reference", null);
            }
        }
        return Pair.create(Long.valueOf(b0), new mj2(iArr, jArr, jArr2, jArr3));
    }

    @Override
    public final int b(defpackage.ja4 r50, defpackage.z21 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mu4.b(ja4, z21):int");
    }

    @Override
    public final boolean c(ja4 ja4Var) {
        ig9 ig9Var;
        iva a = fqd.a(ja4Var, true);
        if (a != null) {
            ig9Var = ys5.u(a);
        } else {
            ws5 ws5Var = ys5.b;
            ig9Var = ig9.e;
        }
        this.r = ig9Var;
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
            ((lu4) sparseArray.valueAt(i)).e();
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
    public final void f(ka4 ka4Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            ka4Var = new dl4(ka4Var, this.a);
        }
        this.I = ka4Var;
        h();
        p9c[] p9cVarArr = new p9c[2];
        this.J = p9cVarArr;
        int i3 = 0;
        zm8 zm8Var = this.p;
        if (zm8Var != null) {
            p9cVarArr[0] = zm8Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            p9cVarArr[i] = this.I.a0(100, 5);
            i4 = 101;
            i++;
        }
        p9c[] p9cVarArr2 = (p9c[]) dkc.V(i, this.J);
        this.J = p9cVarArr2;
        for (p9c p9cVar : p9cVarArr2) {
            p9cVar.g(Q);
        }
        List list = this.c;
        this.K = new p9c[list.size()];
        while (i3 < this.K.length) {
            p9c a0 = this.I.a0(i4, 3);
            a0.g((or4) list.get(i3));
            this.K[i3] = a0;
            i3++;
            i4++;
        }
    }

    public final void h() {
        this.s = (byte) 0;
        this.v = 0;
    }

    public final void j(c6a c6aVar, z21 z21Var) {
        this.I.l0(c6aVar);
        this.L = true;
        z21Var.a = this.O;
        h();
    }

    public final void m(long r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mu4.m(long):void");
    }

    @Override
    public final ia4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
