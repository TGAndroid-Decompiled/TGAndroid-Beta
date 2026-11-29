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
public final class js4 implements h94 {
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
    public j94 I;
    public y4c[] J;
    public y4c[] K;
    public boolean L;
    public boolean M;
    public long N;
    public long O;
    public final qhb a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final n08 i;
    public final wvb j;
    public final sv4 o;
    public final qi8 p;
    public final p15 q;
    public bc9 r;
    public byte s;
    public int t;
    public long u;
    public int v;
    public n08 w;
    public long x;
    public int y;
    public long z;
    public final si2 k = new si2((byte) 27);
    public final n08 l = new n08(16);
    public final n08 e = new n08(bjd.a);
    public final n08 f = new n08(6);
    public final n08 g = new n08();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        mp4 mp4Var = new mp4();
        mp4Var.s = hi7.n("application/x-emsg");
        Q = new np4(mp4Var);
    }

    public js4(qhb qhbVar, int i, wvb wvbVar, List list, qi8 qi8Var) {
        this.a = qhbVar;
        this.b = i;
        this.j = wvbVar;
        this.c = DesugarCollections.unmodifiableList(list);
        this.p = qi8Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new n08(bArr);
        iq5 iq5Var = kq5.b;
        this.r = bc9.e;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = j94.v;
        this.J = new y4c[0];
        this.K = new y4c[0];
        this.o = new sv4(new ks3(this, (byte) 27));
        this.q = new p15((byte) 19);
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

    public static ps3 i(ArrayList arrayList) {
        UUID uuid;
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            ak7 ak7Var = (ak7) arrayList.get(i);
            if (ak7Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = ak7Var.e.a;
                h09 b = vze.b(bArr);
                if (b == null) {
                    uuid = null;
                } else {
                    uuid = (UUID) b.c;
                }
                if (uuid == null) {
                    rid.f("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new os3(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new ps3(null, false, (os3[]) arrayList2.toArray(new os3[0]));
    }

    public static void k(n08 n08Var, int i, t4c t4cVar) {
        boolean z;
        n08Var.N(i + 8);
        int m = n08Var.m();
        byte[] bArr = zz0.a;
        if ((m & 1) == 0) {
            if ((m & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            int E = n08Var.E();
            if (E == 0) {
                Arrays.fill(t4cVar.l, 0, t4cVar.e, false);
                return;
            }
            int i2 = t4cVar.e;
            n08 n08Var2 = t4cVar.n;
            if (E == i2) {
                Arrays.fill(t4cVar.l, 0, E, z);
                n08Var2.K(n08Var.a());
                t4cVar.k = true;
                t4cVar.o = true;
                n08Var.k(0, n08Var2.c, n08Var2.a);
                n08Var2.N(0);
                t4cVar.o = false;
                return;
            }
            StringBuilder m2 = mk9.m(E, "Senc sample count ", " is different from fragment sample count");
            m2.append(t4cVar.e);
            throw q08.a(m2.toString(), null);
        }
        throw q08.d("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static Pair l(long j, n08 n08Var) {
        long G;
        long G2;
        n08 n08Var2 = n08Var;
        n08Var2.N(8);
        int e = zz0.e(n08Var2.m());
        n08Var2.O(4);
        long C = n08Var2.C();
        if (e == 0) {
            G = n08Var2.C();
            G2 = n08Var2.C();
        } else {
            G = n08Var2.G();
            G2 = n08Var2.G();
        }
        long j2 = G2 + j;
        String str = ifc.a;
        long b0 = ifc.b0(G, 1000000L, C, RoundingMode.DOWN);
        n08Var2.O(2);
        int H = n08Var2.H();
        int[] iArr = new int[H];
        long[] jArr = new long[H];
        long[] jArr2 = new long[H];
        long[] jArr3 = new long[H];
        long j3 = j2;
        long j4 = b0;
        int i = 0;
        while (i < H) {
            int m = n08Var2.m();
            if ((Integer.MIN_VALUE & m) == 0) {
                long C2 = n08Var2.C();
                iArr[i] = m & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = j4;
                G += C2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                long b02 = ifc.b0(G, 1000000L, C, RoundingMode.DOWN);
                jArr4[i] = b02 - jArr5[i];
                n08Var2.O(4);
                j3 += iArr[i];
                i++;
                H = H;
                n08Var2 = n08Var;
                j4 = b02;
                jArr2 = jArr4;
                jArr3 = jArr5;
            } else {
                throw q08.a("Unhandled indirect reference", null);
            }
        }
        return Pair.create(Long.valueOf(b0), new zi2(iArr, jArr, jArr2, jArr3));
    }

    @Override
    public final int b(defpackage.i94 r50, defpackage.v21 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.js4.b(i94, v21):int");
    }

    @Override
    public final boolean c(i94 i94Var) {
        bc9 bc9Var;
        qqa a = ald.a(i94Var, true);
        if (a != null) {
            bc9Var = kq5.u(a);
        } else {
            iq5 iq5Var = kq5.b;
            bc9Var = bc9.e;
        }
        this.r = bc9Var;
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
    public final void f(j94 j94Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            j94Var = new bj4(j94Var, this.a);
        }
        this.I = j94Var;
        h();
        y4c[] y4cVarArr = new y4c[2];
        this.J = y4cVarArr;
        int i3 = 0;
        qi8 qi8Var = this.p;
        if (qi8Var != null) {
            y4cVarArr[0] = qi8Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            y4cVarArr[i] = this.I.e0(100, 5);
            i4 = 101;
            i++;
        }
        y4c[] y4cVarArr2 = (y4c[]) ifc.V(i, this.J);
        this.J = y4cVarArr2;
        for (y4c y4cVar : y4cVarArr2) {
            y4cVar.g(Q);
        }
        List list = this.c;
        this.K = new y4c[list.size()];
        while (i3 < this.K.length) {
            y4c e0 = this.I.e0(i4, 3);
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

    public final void j(s1a s1aVar, v21 v21Var) {
        this.I.m0(s1aVar);
        this.L = true;
        v21Var.a = this.O;
        h();
    }

    public final void m(long r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.js4.m(long):void");
    }

    @Override
    public final h94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
