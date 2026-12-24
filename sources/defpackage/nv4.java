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
public final class nv4 implements za4 {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final is4 Q;
    public long A;
    public long B;
    public mv4 C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public bb4 I;
    public wec[] J;
    public wec[] K;
    public boolean L;
    public boolean M;
    public long N;
    public long O;
    public final drb a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final m88 i;
    public final w5c j;
    public final xy4 o;
    public final sq8 p;
    public final d65 q;
    public gk9 r;
    public byte s;
    public int t;
    public long u;
    public int v;
    public m88 w;
    public long x;
    public int y;
    public long z;
    public final vj2 k = new vj2((byte) 27);
    public final m88 l = new m88(16);
    public final m88 e = new m88(eud.a);
    public final m88 f = new m88(6);
    public final m88 g = new m88();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        hs4 hs4Var = new hs4();
        hs4Var.s = yn7.n("application/x-emsg");
        Q = new is4(hs4Var);
    }

    public nv4(drb drbVar, int i, w5c w5cVar, List list, sq8 sq8Var) {
        this.a = drbVar;
        this.b = i;
        this.j = w5cVar;
        this.c = DesugarCollections.unmodifiableList(list);
        this.p = sq8Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new m88(bArr);
        jv5 jv5Var = lv5.b;
        this.r = gk9.e;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = bb4.v;
        this.J = new wec[0];
        this.K = new wec[0];
        this.o = new xy4(new dx3(this, (byte) 25));
        this.q = new d65((byte) 18);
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

    public static iu3 i(ArrayList arrayList) {
        UUID uuid;
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            np7 np7Var = (np7) arrayList.get(i);
            if (np7Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = np7Var.e.a;
                u89 b = obf.b(bArr);
                if (b == null) {
                    uuid = null;
                } else {
                    uuid = (UUID) b.c;
                }
                if (uuid == null) {
                    rtd.f("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new hu3(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new iu3(null, false, (hu3[]) arrayList2.toArray(new hu3[0]));
    }

    public static void k(m88 m88Var, int i, rec recVar) {
        boolean z;
        m88Var.N(i + 8);
        int m = m88Var.m();
        byte[] bArr = f01.a;
        if ((m & 1) == 0) {
            if ((m & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            int E = m88Var.E();
            if (E == 0) {
                Arrays.fill(recVar.l, 0, recVar.e, false);
                return;
            }
            int i2 = recVar.e;
            m88 m88Var2 = recVar.n;
            if (E == i2) {
                Arrays.fill(recVar.l, 0, E, z);
                m88Var2.K(m88Var.a());
                recVar.k = true;
                recVar.o = true;
                m88Var.k(0, m88Var2.c, m88Var2.a);
                m88Var2.N(0);
                recVar.o = false;
                return;
            }
            StringBuilder m2 = nu9.m(E, "Senc sample count ", " is different from fragment sample count");
            m2.append(recVar.e);
            throw p88.a(m2.toString(), null);
        }
        throw p88.d("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static Pair l(long j, m88 m88Var) {
        long G;
        long G2;
        m88 m88Var2 = m88Var;
        m88Var2.N(8);
        int e = f01.e(m88Var2.m());
        m88Var2.O(4);
        long C = m88Var2.C();
        if (e == 0) {
            G = m88Var2.C();
            G2 = m88Var2.C();
        } else {
            G = m88Var2.G();
            G2 = m88Var2.G();
        }
        long j2 = G2 + j;
        String str = spc.a;
        long b0 = spc.b0(G, 1000000L, C, RoundingMode.DOWN);
        m88Var2.O(2);
        int H = m88Var2.H();
        int[] iArr = new int[H];
        long[] jArr = new long[H];
        long[] jArr2 = new long[H];
        long[] jArr3 = new long[H];
        long j3 = j2;
        long j4 = b0;
        int i = 0;
        while (i < H) {
            int m = m88Var2.m();
            if ((Integer.MIN_VALUE & m) == 0) {
                long C2 = m88Var2.C();
                iArr[i] = m & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = j4;
                G += C2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                long b02 = spc.b0(G, 1000000L, C, RoundingMode.DOWN);
                jArr4[i] = b02 - jArr5[i];
                m88Var2.O(4);
                j3 += iArr[i];
                i++;
                H = H;
                m88Var2 = m88Var;
                j4 = b02;
                jArr2 = jArr4;
                jArr3 = jArr5;
            } else {
                throw p88.a("Unhandled indirect reference", null);
            }
        }
        return Pair.create(Long.valueOf(b0), new ck2(iArr, jArr, jArr2, jArr3));
    }

    @Override
    public final int b(defpackage.ab4 r50, defpackage.b31 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nv4.b(ab4, b31):int");
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        gk9 gk9Var;
        lza a = fwd.a(ab4Var, true);
        if (a != null) {
            gk9Var = lv5.u(a);
        } else {
            jv5 jv5Var = lv5.b;
            gk9Var = gk9.e;
        }
        this.r = gk9Var;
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
            ((mv4) sparseArray.valueAt(i)).e();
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
    public final void f(bb4 bb4Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            bb4Var = new sl4(bb4Var, this.a);
        }
        this.I = bb4Var;
        h();
        wec[] wecVarArr = new wec[2];
        this.J = wecVarArr;
        int i3 = 0;
        sq8 sq8Var = this.p;
        if (sq8Var != null) {
            wecVarArr[0] = sq8Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            wecVarArr[i] = this.I.r0(100, 5);
            i4 = 101;
            i++;
        }
        wec[] wecVarArr2 = (wec[]) spc.V(i, this.J);
        this.J = wecVarArr2;
        for (wec wecVar : wecVarArr2) {
            wecVar.g(Q);
        }
        List list = this.c;
        this.K = new wec[list.size()];
        while (i3 < this.K.length) {
            wec r0 = this.I.r0(i4, 3);
            r0.g((is4) list.get(i3));
            this.K[i3] = r0;
            i3++;
            i4++;
        }
    }

    public final void h() {
        this.s = (byte) 0;
        this.v = 0;
    }

    public final void j(v9a v9aVar, b31 b31Var) {
        this.I.u0(v9aVar);
        this.L = true;
        b31Var.a = this.O;
        h();
    }

    public final void m(long r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nv4.m(long):void");
    }

    @Override
    public final za4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
