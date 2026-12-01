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
public final class ft4 implements k94 {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final jq4 Q;
    public long A;
    public long B;
    public et4 C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public m94 I;
    public c7c[] J;
    public c7c[] K;
    public boolean L;
    public boolean M;
    public long N;
    public long O;
    public final tjb a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final n28 i;
    public final zxb j;
    public final ow4 o;
    public final vk8 p;
    public final sed q;
    public de9 r;
    public byte s;
    public int t;
    public long u;
    public int v;
    public n28 w;
    public long x;
    public int y;
    public long z;
    public final ni2 k = new ni2((byte) 27);
    public final n28 l = new n28(16);
    public final n28 e = new n28(lld.a);
    public final n28 f = new n28(6);
    public final n28 g = new n28();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        iq4 iq4Var = new iq4();
        iq4Var.s = pj7.n("application/x-emsg");
        Q = new jq4(iq4Var);
    }

    public ft4(tjb tjbVar, int i, zxb zxbVar, List list, vk8 vk8Var) {
        this.a = tjbVar;
        this.b = i;
        this.j = zxbVar;
        this.c = DesugarCollections.unmodifiableList(list);
        this.p = vk8Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new n28(bArr);
        mr5 mr5Var = or5.b;
        this.r = de9.e;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = m94.v;
        this.J = new c7c[0];
        this.K = new c7c[0];
        this.o = new ow4(new ov3(this, (byte) 24));
        this.q = new sed((byte) 22);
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

    public static os3 i(ArrayList arrayList) {
        UUID uuid;
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            il7 il7Var = (il7) arrayList.get(i);
            if (il7Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = il7Var.e.a;
                m29 b = s2f.b(bArr);
                if (b == null) {
                    uuid = null;
                } else {
                    uuid = (UUID) b.c;
                }
                if (uuid == null) {
                    bld.f("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new ns3(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new os3(null, false, (ns3[]) arrayList2.toArray(new ns3[0]));
    }

    public static void k(n28 n28Var, int i, x6c x6cVar) {
        boolean z;
        n28Var.N(i + 8);
        int m = n28Var.m();
        byte[] bArr = lz0.a;
        if ((m & 1) == 0) {
            if ((m & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            int E = n28Var.E();
            if (E == 0) {
                Arrays.fill(x6cVar.l, 0, x6cVar.e, false);
                return;
            }
            int i2 = x6cVar.e;
            n28 n28Var2 = x6cVar.n;
            if (E == i2) {
                Arrays.fill(x6cVar.l, 0, E, z);
                n28Var2.K(n28Var.a());
                x6cVar.k = true;
                x6cVar.o = true;
                n28Var.k(0, n28Var2.c, n28Var2.a);
                n28Var2.N(0);
                x6cVar.o = false;
                return;
            }
            StringBuilder l = nm9.l(E, "Senc sample count ", " is different from fragment sample count");
            l.append(x6cVar.e);
            throw q28.a(l.toString(), null);
        }
        throw q28.d("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static Pair l(long j, n28 n28Var) {
        long G;
        long G2;
        n28 n28Var2 = n28Var;
        n28Var2.N(8);
        int e = lz0.e(n28Var2.m());
        n28Var2.O(4);
        long C = n28Var2.C();
        if (e == 0) {
            G = n28Var2.C();
            G2 = n28Var2.C();
        } else {
            G = n28Var2.G();
            G2 = n28Var2.G();
        }
        long j2 = G2 + j;
        String str = mhc.a;
        long b0 = mhc.b0(G, 1000000L, C, RoundingMode.DOWN);
        n28Var2.O(2);
        int H = n28Var2.H();
        int[] iArr = new int[H];
        long[] jArr = new long[H];
        long[] jArr2 = new long[H];
        long[] jArr3 = new long[H];
        long j3 = j2;
        long j4 = b0;
        int i = 0;
        while (i < H) {
            int m = n28Var2.m();
            if ((Integer.MIN_VALUE & m) == 0) {
                long C2 = n28Var2.C();
                iArr[i] = m & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = j4;
                G += C2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                long b02 = mhc.b0(G, 1000000L, C, RoundingMode.DOWN);
                jArr4[i] = b02 - jArr5[i];
                n28Var2.O(4);
                j3 += iArr[i];
                i++;
                H = H;
                n28Var2 = n28Var;
                j4 = b02;
                jArr2 = jArr4;
                jArr3 = jArr5;
            } else {
                throw q28.a("Unhandled indirect reference", null);
            }
        }
        return Pair.create(Long.valueOf(b0), new ui2(iArr, jArr, jArr2, jArr3));
    }

    @Override
    public final int b(defpackage.l94 r50, defpackage.h21 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ft4.b(l94, h21):int");
    }

    @Override
    public final boolean c(l94 l94Var) {
        de9 de9Var;
        usa a = mnd.a(l94Var, true);
        if (a != null) {
            de9Var = or5.u(a);
        } else {
            mr5 mr5Var = or5.b;
            de9Var = de9.e;
        }
        this.r = de9Var;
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
            ((et4) sparseArray.valueAt(i)).e();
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
    public final void f(m94 m94Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            m94Var = new wj4(m94Var, this.a);
        }
        this.I = m94Var;
        h();
        c7c[] c7cVarArr = new c7c[2];
        this.J = c7cVarArr;
        int i3 = 0;
        vk8 vk8Var = this.p;
        if (vk8Var != null) {
            c7cVarArr[0] = vk8Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            c7cVarArr[i] = this.I.c0(100, 5);
            i4 = 101;
            i++;
        }
        c7c[] c7cVarArr2 = (c7c[]) mhc.V(i, this.J);
        this.J = c7cVarArr2;
        for (c7c c7cVar : c7cVarArr2) {
            c7cVar.g(Q);
        }
        List list = this.c;
        this.K = new c7c[list.size()];
        while (i3 < this.K.length) {
            c7c c0 = this.I.c0(i4, 3);
            c0.g((jq4) list.get(i3));
            this.K[i3] = c0;
            i3++;
            i4++;
        }
    }

    public final void h() {
        this.s = (byte) 0;
        this.v = 0;
    }

    public final void j(u3a u3aVar, h21 h21Var) {
        this.I.f0(u3aVar);
        this.L = true;
        h21Var.a = this.O;
        h();
    }

    public final void m(long r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ft4.m(long):void");
    }

    @Override
    public final k94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
