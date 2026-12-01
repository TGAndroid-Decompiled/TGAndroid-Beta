package defpackage;

import java.lang.reflect.Array;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
public final class j01 {
    public static final long[] Q = {300000, 1000000, 3300000};
    public final boolean F;
    public HashMap I;
    public d01 L;
    public boolean M;
    public int N;
    public xz0 O;
    public final yz0 a;
    public int b;
    public long e;
    public boolean h;
    public int i;
    public long j;
    public long k;
    public xz0 l;
    public xz0 m;
    public xz0 n;
    public long o;
    public boolean q;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public long w;
    public byte c = 0;
    public final TreeMap d = new TreeMap();
    public long f = -1;
    public long g = -1;
    public long p = -1;
    public float r = 1.0f;
    public int x = -1;
    public boolean y = false;
    public final s64[] z = new s64[2];
    public final boolean[] A = new boolean[2];
    public final long[][] B = (long[][]) Array.newInstance(Long.TYPE, 3, 10);
    public final int[] C = new int[3];
    public final int[] D = new int[3];
    public byte E = 2;
    public final ArrayDeque G = new ArrayDeque();
    public final ArrayList H = new ArrayList();
    public final HashMap J = new HashMap();
    public final HashMap K = new HashMap();
    public final ArrayList P = new ArrayList();

    public j01(yz0 yz0Var, boolean z) {
        this.a = yz0Var;
        this.F = z;
    }

    public static void d(xz0 xz0Var) {
        if (xz0Var != null) {
            xz0Var.cancel();
        }
    }

    public static long m(long j) {
        long j2 = j / 1000;
        if (j - (1000 * j2) != 0 && (((j ^ 1000) >> 63) | 1) < 0) {
            j2--;
        }
        return j2 * 1000;
    }

    public final void A(long j, long j2, boolean z) {
        if (z && this.v == 0) {
            double d = j2 - j;
            k().d.b(Math.exp((-Math.pow(d / 1000.0d, 2.0d)) / 2.0d) * 1.4142135623730951d, Math.max(d, 5.0d));
        }
    }

    public final void B() {
        d(this.n);
        this.n = this.a.j(new sz0(this, (byte) 4), 100L);
    }

    public final void C() {
        if (this.c == 4) {
            return;
        }
        this.a.c("stop");
        this.c = (byte) 4;
        this.b++;
        e(true);
        d(this.l);
        d(this.m);
        d(this.n);
        d(this.O);
        this.O = null;
        this.n = null;
        this.m = null;
        this.l = null;
        this.G.clear();
        this.L = null;
        int i = 0;
        this.M = false;
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            f((e01) obj);
        }
        arrayList.clear();
    }

    public final long D() {
        int i;
        ArrayDeque arrayDeque = this.G;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        if (this.L == null) {
            i = this.N;
        } else {
            i = 0;
        }
        return (arrayDeque.size() * 1000) - i;
    }

    public final void E() {
        long j;
        long j2;
        int i = (this.k > 0L ? 1 : (this.k == 0L ? 0 : -1));
        yz0 yz0Var = this.a;
        if (i > 0 && this.p >= 0) {
            j = ((yz0Var.h() - this.k) + this.j) - this.p;
        } else {
            j = -1;
        }
        float f = 1.0f;
        if (!this.F && this.c == 2 && this.q && !this.h && this.g < 0 && j >= 0 && this.f - this.p > 1000) {
            long min = j - (Math.min(this.i * 1000, 1000L) + 3000);
            if (this.r > 1.0f) {
                j2 = 100;
            } else {
                j2 = 500;
            }
            if (min > j2) {
                if (yz0Var.h() - this.k > 10000) {
                    if (!this.s) {
                        this.s = true;
                        yz0Var.e(new pz0(this, this.b, (byte) 0));
                    }
                    f = this.r;
                } else {
                    f = 1.05f;
                }
            }
        }
        if (f != this.r) {
            this.r = f;
            yz0Var.c("playback rate " + f + ", latency " + j + " ms, target " + (Math.min(this.i * 1000, 1000L) + 3000) + " ms");
            yz0Var.a(f);
        }
    }

    public final int a(s64 s64Var, long j, long j2, int i, int i2, long j3) {
        double max;
        double b = s64Var.b();
        if (j - Math.max(j2, this.w) > Math.max(b, 500.0d)) {
            double c = c();
            double a = s64Var.a();
            double d = b / 1000.0d;
            double s = ((s(i) * 1.0d) / a) + d;
            if (s > c) {
                int i3 = i - 1;
                double d2 = Double.POSITIVE_INFINITY;
                int i4 = i;
                while (true) {
                    if (i3 >= i2) {
                        double d3 = d;
                        d2 = ((s(i3) * 1.0d) / a) + d3;
                        if (d2 < Math.min(c, d3 + 1.0d)) {
                            break;
                        }
                        i4 = i3;
                        i3--;
                        d = d3;
                    } else {
                        i3 = i4;
                        break;
                    }
                }
                if (i3 != i && d2 < s && d2 <= 10.0d) {
                    double s2 = s(i3);
                    if (s64Var.a() * 0.7d > s2) {
                        this.z[this.y ? 1 : 0] = new s64(s2);
                        this.A[this.y ? 1 : 0] = true;
                    }
                    this.a.c("abandon " + j3 + " q" + i + " -> q" + i3 + ", loading " + ((long) max) + " ms, buffer " + String.format("%.2f", Double.valueOf(c)) + " s");
                    return i3;
                }
                return -1;
            }
            return -1;
        }
        return -1;
    }

    public final long b() {
        long max;
        long j = this.g;
        if (j >= 0) {
            max = m(j);
        } else {
            max = Math.max(this.f, 0L);
        }
        while (true) {
            zz0 zz0Var = (zz0) this.d.get(Long.valueOf(max));
            if (zz0Var == null || !zz0Var.a()) {
                break;
            }
            max += 1000;
        }
        if (this.g < 0 && this.f < 0) {
            return 0L;
        }
        return max;
    }

    public final double c() {
        long max;
        if (this.g < 0) {
            long j = this.f;
            if (j >= 0) {
                if (this.F) {
                    max = t();
                } else {
                    long j2 = this.p;
                    if (j2 >= 0) {
                        j = j2;
                    }
                    max = Math.max(0L, b() - j);
                }
                return max / 1000.0d;
            }
            return 0.0d;
        }
        return 0.0d;
    }

    public final void e(boolean z) {
        Iterator it = this.d.entrySet().iterator();
        while (it.hasNext()) {
            zz0 zz0Var = (zz0) ((Map.Entry) it.next()).getValue();
            xz0 xz0Var = zz0Var.c;
            if (xz0Var != null) {
                xz0Var.cancel();
                zz0Var.c = null;
                zz0Var.e++;
                this.v--;
            }
            d(zz0Var.d);
            zz0Var.d = null;
            for (h01 h01Var : zz0Var.k.values()) {
                g(h01Var);
            }
            if (z || !zz0Var.a()) {
                it.remove();
            }
        }
        this.e = b();
    }

    public final void f(e01 e01Var) {
        xz0 xz0Var = e01Var.e;
        if (xz0Var != null) {
            xz0Var.cancel();
            e01Var.e = null;
            this.v--;
        }
        e01Var.g++;
        d(e01Var.f);
        e01Var.f = null;
    }

    public final void g(h01 h01Var) {
        xz0 xz0Var = h01Var.d;
        if (xz0Var != null) {
            xz0Var.cancel();
            h01Var.d = null;
            this.v--;
        }
        h01Var.f++;
        d(h01Var.e);
        h01Var.e = null;
    }

    public final int[] h() {
        long j;
        int i;
        int i2;
        double d;
        int[] iArr;
        int i3;
        int i4;
        double d2;
        int intValue;
        long j2;
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            iArr2[i6] = ((g01) arrayList.get(i6)).b;
        }
        s64 s64Var = this.z[this.y ? 1 : 0];
        if (o(s64Var) && size != 0) {
            Integer[] numArr = new Integer[size];
            for (int i7 = 0; i7 < size; i7++) {
                numArr[i7] = Integer.valueOf(i7);
            }
            Arrays.sort(numArr, new vz0(this, (byte) 0));
            double a = s64Var.a();
            double b = s64Var.b() / 1000.0d;
            if (this.g < 0 && this.f >= 0) {
                j = t();
            } else {
                j = 0;
            }
            double d3 = j / 1000.0d;
            int i8 = 0;
            while (true) {
                HashMap hashMap = this.J;
                if (i8 < 2) {
                    if (i8 == 0) {
                        d = d3;
                    } else {
                        d = d3 + 1.0d;
                    }
                    int[] iArr3 = (int[]) iArr2.clone();
                    while (true) {
                        iArr = iArr2;
                        int i9 = i5;
                        i3 = i9;
                        i4 = i8;
                        long j3 = 100000;
                        while (i9 < iArr3.length) {
                            long s = s(iArr3[i9]) + j3;
                            Integer num = (Integer) hashMap.get(((g01) arrayList.get(i9)).a);
                            if (num != null) {
                                j2 = s;
                                if (iArr3[i9] > num.intValue()) {
                                    i3 = 1;
                                }
                            } else {
                                j2 = s;
                            }
                            i9++;
                            j3 = j2;
                        }
                        if (i3 != 0) {
                            d2 = 0.7d;
                        } else {
                            d2 = 0.95d;
                        }
                        double d4 = j3;
                        if (d4 <= d2 * a && ((d4 * 1.0d) / a) + b <= d) {
                            return iArr3;
                        }
                        for (int i10 = i3; i10 < size; i10++) {
                            intValue = numArr[i10].intValue();
                            int i11 = iArr3[intValue];
                            ((g01) arrayList.get(intValue)).getClass();
                            if (i11 > 0) {
                                break;
                            }
                        }
                        iArr3[intValue] = iArr3[intValue] - 1;
                        i5 = i3;
                        i8 = i4;
                        iArr2 = iArr;
                    }
                } else {
                    int[] iArr4 = iArr2;
                    int i12 = i5;
                    int[] iArr5 = new int[size];
                    long j4 = 0;
                    long j5 = 0;
                    while (i5 < size) {
                        g01 g01Var = (g01) arrayList.get(i5);
                        g01Var.getClass();
                        iArr5[i5] = i12;
                        int i13 = i12;
                        j4 += s(i13);
                        Integer num2 = (Integer) hashMap.get(g01Var.a);
                        if (num2 != null) {
                            i2 = num2.intValue();
                        } else {
                            i2 = g01Var.b;
                        }
                        j5 = s(i2) + j5;
                        i5++;
                        i12 = i13;
                    }
                    int i14 = i12;
                    if (j4 < j5) {
                        return iArr5;
                    }
                    for (int i15 = i14; i15 < size; i15++) {
                        Integer num3 = (Integer) hashMap.get(((g01) arrayList.get(i15)).a);
                        if (num3 != null) {
                            i = num3.intValue();
                        } else {
                            i = ((g01) arrayList.get(i15)).b;
                        }
                        iArr4[i15] = i;
                    }
                    return iArr4;
                }
                i8 = i4 + 1;
                i5 = i3;
                iArr2 = iArr;
            }
        } else {
            return iArr2;
        }
    }

    public final void i(zz0 zz0Var, long j) {
        boolean a = zz0Var.a();
        LinkedHashMap linkedHashMap = zz0Var.k;
        if (!a) {
            return;
        }
        if (linkedHashMap.isEmpty() && zz0Var.j == 0) {
            this.w = j;
            j();
            w();
            return;
        }
        s64 k = k();
        long j2 = zz0Var.f;
        boolean z = zz0Var.g;
        for (h01 h01Var : linkedHashMap.values()) {
            long j3 = h01Var.g;
            if (j3 < j2) {
                z = h01Var.h;
                j2 = j3;
            }
        }
        double max = j - Math.max(j2, this.w);
        if (z) {
            max -= k.b();
        }
        k.c(max, zz0Var.l);
        this.w = j;
        j();
        w();
    }

    public final void j() {
        int i;
        boolean z = this.F;
        yz0 yz0Var = this.a;
        if (z) {
            long j = this.g;
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            TreeMap treeMap = this.d;
            if (i2 >= 0) {
                long m = m(j);
                zz0 zz0Var = (zz0) treeMap.get(Long.valueOf(m));
                if (zz0Var != null && zz0Var.a()) {
                    this.N = (int) (this.g - m);
                    this.f = m;
                    this.g = -1L;
                } else {
                    return;
                }
            }
            if (this.f >= 0) {
                while (true) {
                    zz0 zz0Var2 = (zz0) treeMap.get(Long.valueOf(this.f));
                    if (zz0Var2 == null) {
                        break;
                    }
                    LinkedHashMap linkedHashMap = zz0Var2.k;
                    if (!zz0Var2.a()) {
                        break;
                    }
                    treeMap.remove(Long.valueOf(this.f));
                    this.f += 1000;
                    if (linkedHashMap.isEmpty()) {
                        i = zz0Var2.j;
                    } else {
                        i = 1000;
                    }
                    f01 f01Var = new f01(zz0Var2.a, 0, zz0Var2.h, zz0Var2.i, i);
                    for (h01 h01Var : linkedHashMap.values()) {
                        String str = h01Var.a;
                        f01Var.f.add(new i01(str, h01Var.b, h01Var.c, h01Var.i, h01Var.j));
                        Integer num = (Integer) this.K.put(str, Integer.valueOf(h01Var.c));
                        if (num == null || num.intValue() != h01Var.c) {
                            yz0Var.c("video " + str + " quality " + num + " -> " + h01Var.c + " at " + zz0Var2.a);
                        }
                    }
                    yz0Var.b(f01Var);
                    this.G.addLast(f01Var);
                }
                u();
            }
        } else if (this.g >= 0) {
            long b = b();
            long j2 = this.g;
            if (b - j2 >= 2000) {
                this.g = -1L;
                this.h = false;
                yz0Var.c("player starts at " + j2);
                this.u = true;
                yz0Var.d(j2);
                this.f = m(j2);
                n();
            }
        } else {
            long j3 = this.f;
            if (j3 >= 0) {
                if (this.h) {
                    long j4 = this.p;
                    if (j4 >= 0) {
                        j3 = j4;
                    }
                    if (b() - j3 < 2000) {
                        return;
                    }
                    yz0Var.c("resume buffer loaded ahead of " + j3);
                    this.h = false;
                    this.u = true;
                }
                n();
            }
        }
    }

    public final s64 k() {
        boolean z = this.y;
        s64[] s64VarArr = this.z;
        s64 s64Var = s64VarArr[z ? 1 : 0];
        if (s64Var == null) {
            s64 s64Var2 = new s64(500000.0d);
            s64VarArr[z ? 1 : 0] = s64Var2;
            return s64Var2;
        }
        return s64Var;
    }

    public final g01 l(String str) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            g01 g01Var = (g01) obj;
            if (g01Var.a.equals(str)) {
                return g01Var;
            }
        }
        return null;
    }

    public final void n() {
        while (true) {
            Long valueOf = Long.valueOf(this.f);
            TreeMap treeMap = this.d;
            zz0 zz0Var = (zz0) treeMap.get(valueOf);
            if (zz0Var != null && zz0Var.h != null) {
                treeMap.remove(Long.valueOf(this.f));
                this.f += 1000;
                this.a.b(new f01(zz0Var.a, zz0Var.b, zz0Var.h, zz0Var.i, zz0Var.j));
            } else {
                return;
            }
        }
    }

    public final boolean o(s64 s64Var) {
        if (s64Var != null) {
            if (s64Var.c.c >= 0.001d || this.A[this.y ? 1 : 0]) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void p(zz0 zz0Var) {
        boolean z;
        c01 c01Var;
        zz0Var.d = null;
        yz0 yz0Var = this.a;
        zz0Var.f = yz0Var.h();
        int i = this.v;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        zz0Var.g = z;
        this.v = i + 1;
        int i2 = this.b;
        int i3 = zz0Var.e + 1;
        zz0Var.e = i3;
        long j = zz0Var.a;
        if (this.F) {
            c01Var = new c01(j, 0, 0);
        } else {
            c01Var = new c01(j, 1, zz0Var.b);
        }
        zz0Var.c = new cn0((byte) 12);
        vg i4 = yz0Var.i(c01Var, new qz0(this, i2, zz0Var, i3, (byte) 0));
        if (zz0Var.e == i3 && zz0Var.c != null) {
            zz0Var.c = i4;
        }
    }

    public final void q(e01 e01Var) {
        boolean z;
        e01Var.f = null;
        yz0 yz0Var = this.a;
        e01Var.h = yz0Var.h();
        int i = this.v;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        e01Var.i = z;
        this.v = i + 1;
        int i2 = this.b;
        int i3 = e01Var.g + 1;
        e01Var.g = i3;
        e01Var.e = new cn0((byte) 12);
        vg i4 = yz0Var.i(new c01(e01Var.a.a, e01Var.c, e01Var.d), new qz0(this, i2, e01Var, i3, (byte) 1));
        if (e01Var.g == i3 && e01Var.e != null) {
            e01Var.e = i4;
        }
    }

    public final void r(final zz0 zz0Var, final h01 h01Var) {
        boolean z;
        h01Var.e = null;
        yz0 yz0Var = this.a;
        h01Var.g = yz0Var.h();
        int i = this.v;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        h01Var.h = z;
        this.v = i + 1;
        final int i2 = this.b;
        final int i3 = h01Var.f + 1;
        h01Var.f = i3;
        h01Var.d = new cn0((byte) 12);
        vg i4 = yz0Var.i(new c01(zz0Var.a, h01Var.b, h01Var.c), new b01() {
            @Override
            public final void b(a01 a01Var) {
                j01 j01Var = j01.this;
                j01Var.a.j(new uz0(j01Var, i2, h01Var, i3, zz0Var, a01Var), 0L);
            }
        });
        if (h01Var.f == i3 && h01Var.d != null) {
            h01Var.d = i4;
        }
    }

    public final long s(int i) {
        int i2 = this.C[i];
        if (i2 == 0) {
            return Q[i];
        }
        long j = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j += this.B[i][i3];
        }
        return j / i2;
    }

    public final long t() {
        long D = D();
        d01 d01Var = this.L;
        if (d01Var != null && this.M) {
            return Math.max(0L, (Math.max(1000 - d01Var.c, 0L) + d01Var.b) - this.a.h()) + D;
        }
        return D;
    }

    public final void u() {
        long j;
        d01 d01Var;
        d01 d01Var2;
        long j2;
        int i;
        if (this.c != 4) {
            d(this.O);
            this.O = null;
            yz0 yz0Var = this.a;
            long h = yz0Var.h();
            boolean z = this.M;
            ArrayDeque arrayDeque = this.G;
            if (!z) {
                if (this.L == null) {
                    j2 = 1000;
                } else {
                    j2 = 2000;
                }
                if (!arrayDeque.isEmpty() && D() >= j2) {
                    if (this.L == null) {
                        i = this.N;
                    } else {
                        i = 0;
                    }
                    f01 f01Var = (f01) arrayDeque.pollFirst();
                    this.L = new d01(f01Var, h, i);
                    yz0Var.g(f01Var.a, i, h);
                    j = h;
                    this.M = true;
                    if (!this.t) {
                        this.t = true;
                        B();
                    }
                } else {
                    return;
                }
            } else {
                j = h;
            }
            long j3 = this.L.b;
            if (j3 > j) {
                this.O = yz0Var.j(new sz0(this, (byte) 1), j3 - j);
                return;
            }
            long max = Math.max(1000 - d01Var.c, 0L) + j3;
            if (!arrayDeque.isEmpty()) {
                long min = Math.min(this.L.b + Math.max(d01Var2.d - d01Var2.c, 0), max);
                if (min < max && (arrayDeque.size() - 1) * 1000 < 1000) {
                    min = max;
                }
                long max2 = Math.max(min, j);
                if (max2 <= max) {
                    f01 f01Var2 = (f01) arrayDeque.pollFirst();
                    this.L = new d01(f01Var2, max2, 0);
                    yz0Var.g(f01Var2.a, 0, max2);
                    this.O = yz0Var.j(new sz0(this, (byte) 2), max2 - j);
                    return;
                }
            }
            if (j >= max) {
                this.M = false;
                this.i++;
                yz0Var.c("stall after " + this.L.a + ", buffered to " + this.f);
                u();
                return;
            }
            this.O = yz0Var.j(new sz0(this, (byte) 3), max - j);
        }
    }

    public final void v(zz0 zz0Var, HashMap hashMap) {
        if (hashMap != null) {
            ArrayList arrayList = this.H;
            if (!arrayList.isEmpty()) {
                int[] h = h();
                for (int i = 0; i < arrayList.size(); i++) {
                    String str = ((g01) arrayList.get(i)).a;
                    Integer num = (Integer) hashMap.get(str);
                    LinkedHashMap linkedHashMap = zz0Var.k;
                    h01 h01Var = (h01) linkedHashMap.get(str);
                    if (num == null) {
                        if (h01Var != null) {
                            g(h01Var);
                            linkedHashMap.remove(str);
                        }
                    } else if (h01Var == null) {
                        h01 h01Var2 = new h01(str, num.intValue(), h[i]);
                        linkedHashMap.put(str, h01Var2);
                        r(zz0Var, h01Var2);
                    } else if (h01Var.b != num.intValue()) {
                        g(h01Var);
                        h01Var.b = num.intValue();
                        h01Var.i = null;
                        r(zz0Var, h01Var);
                    }
                }
            }
        }
    }

    public final void w() {
        yz0 yz0Var;
        long j;
        long j2;
        long j3;
        int i;
        double d;
        double d2;
        int i2;
        int i3 = 2;
        if (this.c == 2) {
            d(this.l);
            this.l = null;
            while (true) {
                TreeMap treeMap = this.d;
                int i4 = 0;
                for (zz0 zz0Var : treeMap.values()) {
                    if (!zz0Var.a()) {
                        i4++;
                    }
                }
                if (i4 < i3) {
                    yz0 yz0Var2 = this.a;
                    boolean z = this.F;
                    if (z && this.g < 0 && this.f >= 0) {
                        j3 = (this.e - this.f) + t();
                        yz0Var = yz0Var2;
                        j = 1000;
                    } else {
                        long j4 = this.e;
                        if (z) {
                            j2 = this.g;
                            if (j2 >= 0) {
                                yz0Var = yz0Var2;
                                j = 1000;
                            } else {
                                long h = yz0Var2.h();
                                d01 d01Var = this.L;
                                if (d01Var != null && this.M) {
                                    j = 1000;
                                    long j5 = d01Var.b;
                                    if (j5 <= h) {
                                        long j6 = d01Var.a;
                                        yz0Var = yz0Var2;
                                        long j7 = d01Var.c;
                                        j2 = Math.min(h - j5, 1000 - j7) + j6 + j7;
                                    } else {
                                        yz0Var = yz0Var2;
                                    }
                                } else {
                                    yz0Var = yz0Var2;
                                    j = 1000;
                                }
                                ArrayDeque arrayDeque = this.G;
                                if (!arrayDeque.isEmpty()) {
                                    j2 = ((f01) arrayDeque.peekFirst()).a;
                                } else {
                                    j2 = Math.max(this.f, 0L);
                                }
                            }
                        } else {
                            yz0Var = yz0Var2;
                            j = 1000;
                            j2 = this.g;
                            if (j2 < 0) {
                                j2 = this.p;
                                if (j2 < 0) {
                                    j2 = Math.max(this.f, 0L);
                                }
                            }
                        }
                        j3 = j4 - j2;
                    }
                    if (j3 < 30000) {
                        long h2 = (yz0Var.h() - this.k) + this.j;
                        long j8 = this.e;
                        long j9 = j8 + j;
                        if (j9 > h2) {
                            this.l = yz0Var.j(new sz0(this, (byte) 5), j9 - h2);
                            return;
                        }
                        yz0 yz0Var3 = yz0Var;
                        zz0 zz0Var2 = new zz0(j8);
                        treeMap.put(Long.valueOf(zz0Var2.a), zz0Var2);
                        this.e += j;
                        if (z) {
                            i2 = 0;
                        } else {
                            s64 s64Var = this.z[this.y ? 1 : 0];
                            if (!o(s64Var)) {
                                i = this.E;
                            } else {
                                double a = s64Var.a();
                                double b = s64Var.b() / 1000.0d;
                                double c = c();
                                int i5 = 0;
                                while (true) {
                                    i = 1;
                                    if (i5 < 2) {
                                        double d3 = 1.0d;
                                        if (i5 == 0) {
                                            d = c;
                                        } else {
                                            d = c + 1.0d;
                                        }
                                        int i6 = this.E;
                                        while (i6 >= 1) {
                                            double d4 = d3;
                                            long s = s(i6);
                                            int i7 = this.x;
                                            if (i7 >= 0 && i6 > i7) {
                                                d2 = 0.7d;
                                            } else {
                                                d2 = 0.95d;
                                            }
                                            double d5 = s;
                                            if (d5 <= d2 * a && ((d5 * d4) / a) + b <= d) {
                                                i = i6;
                                                break;
                                            } else {
                                                i6--;
                                                d3 = d4;
                                            }
                                        }
                                        i5++;
                                    } else {
                                        int i8 = this.x;
                                        int i9 = this.E;
                                        if (i8 >= 0) {
                                            i9 = Math.min(i8, i9);
                                        }
                                        if (s(1) >= s(i9)) {
                                            i = i9;
                                        }
                                    }
                                }
                            }
                            i2 = i;
                        }
                        zz0Var2.b = i2;
                        yz0Var3.h();
                        p(zz0Var2);
                        if (z) {
                            v(zz0Var2, this.I);
                        }
                        i3 = 2;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final void x(int i, int i2) {
        long[] jArr = this.B[i];
        int[] iArr = this.D;
        int i3 = iArr[i];
        jArr[i3] = ((i2 << 3) * 1000) / 1000;
        iArr[i] = (i3 + 1) % 10;
        int[] iArr2 = this.C;
        iArr2[i] = Math.min(iArr2[i] + 1, 10);
    }

    public final void y() {
        this.c = (byte) 1;
        this.a.e(new pz0(this, this.b, (byte) 1));
    }

    public final void z(long j) {
        e(false);
        d(this.l);
        this.l = null;
        if (j <= 0) {
            y();
            return;
        }
        this.j = j;
        yz0 yz0Var = this.a;
        this.k = yz0Var.h();
        long min = Math.min(Math.max(j - 30000, j - (Math.min(this.i * 1000, 1000L) + 3000)), j - 1000);
        if (this.f < 0) {
            this.g = min;
            this.e = m(min);
        } else {
            long m = m(min);
            long b = b();
            if (m > b) {
                e(true);
                ArrayList arrayList = this.P;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    f((e01) obj);
                }
                arrayList.clear();
                this.h = false;
                this.f = m;
                this.e = m;
            } else {
                this.e = b;
            }
        }
        StringBuilder o = yo8.o(j, "listener resync at server time ", ", fetching from ");
        o.append(this.e);
        yz0Var.c(o.toString());
        w();
    }
}
