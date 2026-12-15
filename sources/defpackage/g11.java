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
public final class g11 {
    public static final long[] Q = {300000, 1000000, 3300000};
    public final boolean F;
    public HashMap I;
    public a11 L;
    public boolean M;
    public int N;
    public u01 O;
    public final v01 a;
    public int b;
    public long e;
    public boolean h;
    public int i;
    public long j;
    public long k;
    public u01 l;
    public u01 m;
    public u01 n;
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
    public final k84[] z = new k84[2];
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

    public g11(v01 v01Var, boolean z) {
        this.a = v01Var;
        this.F = z;
    }

    public static void d(u01 u01Var) {
        if (u01Var != null) {
            u01Var.cancel();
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
        this.n = this.a.j(new p01(this, (byte) 4), 100L);
    }

    public final void C() {
        if (this.c == 4) {
            return;
        }
        this.a.a("stop");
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
            f((b11) obj);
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
        v01 v01Var = this.a;
        if (i > 0 && this.p >= 0) {
            j = ((v01Var.h() - this.k) + this.j) - this.p;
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
                if (v01Var.h() - this.k > 10000) {
                    if (!this.s) {
                        this.s = true;
                        v01Var.e(new m01(this, this.b, (byte) 0));
                    }
                    f = this.r;
                } else {
                    f = 1.05f;
                }
            }
        }
        if (f != this.r) {
            this.r = f;
            v01Var.a("playback rate " + f + ", latency " + j + " ms, target " + (Math.min(this.i * 1000, 1000L) + 3000) + " ms");
            v01Var.b(f);
        }
    }

    public final int a(k84 k84Var, long j, long j2, int i, int i2, long j3) {
        double max;
        double b = k84Var.b();
        if (j - Math.max(j2, this.w) > Math.max(b, 500.0d)) {
            double c = c();
            double a = k84Var.a();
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
                    if (k84Var.a() * 0.7d > s2) {
                        this.z[this.y ? 1 : 0] = new k84(s2);
                        this.A[this.y ? 1 : 0] = true;
                    }
                    this.a.a("abandon " + j3 + " q" + i + " -> q" + i3 + ", loading " + ((long) max) + " ms, buffer " + String.format("%.2f", Double.valueOf(c)) + " s");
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
            w01 w01Var = (w01) this.d.get(Long.valueOf(max));
            if (w01Var == null || !w01Var.a()) {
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
            w01 w01Var = (w01) ((Map.Entry) it.next()).getValue();
            u01 u01Var = w01Var.c;
            if (u01Var != null) {
                u01Var.cancel();
                w01Var.c = null;
                w01Var.e++;
                this.v--;
            }
            d(w01Var.d);
            w01Var.d = null;
            for (e11 e11Var : w01Var.k.values()) {
                g(e11Var);
            }
            if (z || !w01Var.a()) {
                it.remove();
            }
        }
        this.e = b();
    }

    public final void f(b11 b11Var) {
        u01 u01Var = b11Var.e;
        if (u01Var != null) {
            u01Var.cancel();
            b11Var.e = null;
            this.v--;
        }
        b11Var.g++;
        d(b11Var.f);
        b11Var.f = null;
    }

    public final void g(e11 e11Var) {
        u01 u01Var = e11Var.d;
        if (u01Var != null) {
            u01Var.cancel();
            e11Var.d = null;
            this.v--;
        }
        e11Var.f++;
        d(e11Var.e);
        e11Var.e = null;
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
            iArr2[i6] = ((d11) arrayList.get(i6)).b;
        }
        k84 k84Var = this.z[this.y ? 1 : 0];
        if (o(k84Var) && size != 0) {
            Integer[] numArr = new Integer[size];
            for (int i7 = 0; i7 < size; i7++) {
                numArr[i7] = Integer.valueOf(i7);
            }
            Arrays.sort(numArr, new s01(this, (byte) 0));
            double a = k84Var.a();
            double b = k84Var.b() / 1000.0d;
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
                            Integer num = (Integer) hashMap.get(((d11) arrayList.get(i9)).a);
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
                            ((d11) arrayList.get(intValue)).getClass();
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
                        d11 d11Var = (d11) arrayList.get(i5);
                        d11Var.getClass();
                        iArr5[i5] = i12;
                        int i13 = i12;
                        j4 += s(i13);
                        Integer num2 = (Integer) hashMap.get(d11Var.a);
                        if (num2 != null) {
                            i2 = num2.intValue();
                        } else {
                            i2 = d11Var.b;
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
                        Integer num3 = (Integer) hashMap.get(((d11) arrayList.get(i15)).a);
                        if (num3 != null) {
                            i = num3.intValue();
                        } else {
                            i = ((d11) arrayList.get(i15)).b;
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

    public final void i(w01 w01Var, long j) {
        boolean a = w01Var.a();
        LinkedHashMap linkedHashMap = w01Var.k;
        if (!a) {
            return;
        }
        if (linkedHashMap.isEmpty() && w01Var.j == 0) {
            this.w = j;
            j();
            w();
            return;
        }
        k84 k = k();
        long j2 = w01Var.f;
        boolean z = w01Var.g;
        for (e11 e11Var : linkedHashMap.values()) {
            long j3 = e11Var.g;
            if (j3 < j2) {
                z = e11Var.h;
                j2 = j3;
            }
        }
        double max = j - Math.max(j2, this.w);
        if (z) {
            max -= k.b();
        }
        k.c(max, w01Var.l);
        this.w = j;
        j();
        w();
    }

    public final void j() {
        int i;
        boolean z = this.F;
        v01 v01Var = this.a;
        if (z) {
            long j = this.g;
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            TreeMap treeMap = this.d;
            if (i2 >= 0) {
                long m = m(j);
                w01 w01Var = (w01) treeMap.get(Long.valueOf(m));
                if (w01Var != null && w01Var.a()) {
                    this.N = (int) (this.g - m);
                    this.f = m;
                    this.g = -1L;
                } else {
                    return;
                }
            }
            if (this.f >= 0) {
                while (true) {
                    w01 w01Var2 = (w01) treeMap.get(Long.valueOf(this.f));
                    if (w01Var2 == null) {
                        break;
                    }
                    LinkedHashMap linkedHashMap = w01Var2.k;
                    if (!w01Var2.a()) {
                        break;
                    }
                    treeMap.remove(Long.valueOf(this.f));
                    this.f += 1000;
                    if (linkedHashMap.isEmpty()) {
                        i = w01Var2.j;
                    } else {
                        i = 1000;
                    }
                    c11 c11Var = new c11(w01Var2.a, 0, w01Var2.h, w01Var2.i, i);
                    for (e11 e11Var : linkedHashMap.values()) {
                        String str = e11Var.a;
                        c11Var.f.add(new f11(str, e11Var.b, e11Var.c, e11Var.i, e11Var.j));
                        Integer num = (Integer) this.K.put(str, Integer.valueOf(e11Var.c));
                        if (num == null || num.intValue() != e11Var.c) {
                            v01Var.a("video " + str + " quality " + num + " -> " + e11Var.c + " at " + w01Var2.a);
                        }
                    }
                    v01Var.c(c11Var);
                    this.G.addLast(c11Var);
                }
                u();
            }
        } else if (this.g >= 0) {
            long b = b();
            long j2 = this.g;
            if (b - j2 >= 2000) {
                this.g = -1L;
                this.h = false;
                v01Var.a("player starts at " + j2);
                this.u = true;
                v01Var.d(j2);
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
                    v01Var.a("resume buffer loaded ahead of " + j3);
                    this.h = false;
                    this.u = true;
                }
                n();
            }
        }
    }

    public final k84 k() {
        boolean z = this.y;
        k84[] k84VarArr = this.z;
        k84 k84Var = k84VarArr[z ? 1 : 0];
        if (k84Var == null) {
            k84 k84Var2 = new k84(500000.0d);
            k84VarArr[z ? 1 : 0] = k84Var2;
            return k84Var2;
        }
        return k84Var;
    }

    public final d11 l(String str) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            d11 d11Var = (d11) obj;
            if (d11Var.a.equals(str)) {
                return d11Var;
            }
        }
        return null;
    }

    public final void n() {
        while (true) {
            Long valueOf = Long.valueOf(this.f);
            TreeMap treeMap = this.d;
            w01 w01Var = (w01) treeMap.get(valueOf);
            if (w01Var != null && w01Var.h != null) {
                treeMap.remove(Long.valueOf(this.f));
                this.f += 1000;
                this.a.c(new c11(w01Var.a, w01Var.b, w01Var.h, w01Var.i, w01Var.j));
            } else {
                return;
            }
        }
    }

    public final boolean o(k84 k84Var) {
        if (k84Var != null) {
            if (k84Var.c.c >= 0.001d || this.A[this.y ? 1 : 0]) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void p(w01 w01Var) {
        boolean z;
        z01 z01Var;
        w01Var.d = null;
        v01 v01Var = this.a;
        w01Var.f = v01Var.h();
        int i = this.v;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        w01Var.g = z;
        this.v = i + 1;
        int i2 = this.b;
        int i3 = w01Var.e + 1;
        w01Var.e = i3;
        long j = w01Var.a;
        if (this.F) {
            z01Var = new z01(j, 0, 0);
        } else {
            z01Var = new z01(j, 1, w01Var.b);
        }
        w01Var.c = new ao0((byte) 12);
        qh i4 = v01Var.i(z01Var, new n01(this, i2, w01Var, i3, (byte) 0));
        if (w01Var.e == i3 && w01Var.c != null) {
            w01Var.c = i4;
        }
    }

    public final void q(b11 b11Var) {
        boolean z;
        b11Var.f = null;
        v01 v01Var = this.a;
        b11Var.h = v01Var.h();
        int i = this.v;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        b11Var.i = z;
        this.v = i + 1;
        int i2 = this.b;
        int i3 = b11Var.g + 1;
        b11Var.g = i3;
        b11Var.e = new ao0((byte) 12);
        qh i4 = v01Var.i(new z01(b11Var.a.a, b11Var.c, b11Var.d), new n01(this, i2, b11Var, i3, (byte) 1));
        if (b11Var.g == i3 && b11Var.e != null) {
            b11Var.e = i4;
        }
    }

    public final void r(final w01 w01Var, final e11 e11Var) {
        boolean z;
        e11Var.e = null;
        v01 v01Var = this.a;
        e11Var.g = v01Var.h();
        int i = this.v;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        e11Var.h = z;
        this.v = i + 1;
        final int i2 = this.b;
        final int i3 = e11Var.f + 1;
        e11Var.f = i3;
        e11Var.d = new ao0((byte) 12);
        qh i4 = v01Var.i(new z01(w01Var.a, e11Var.b, e11Var.c), new y01() {
            @Override
            public final void b(x01 x01Var) {
                g11 g11Var = g11.this;
                g11Var.a.j(new r01(g11Var, i2, e11Var, i3, w01Var, x01Var), 0L);
            }
        });
        if (e11Var.f == i3 && e11Var.d != null) {
            e11Var.d = i4;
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
        a11 a11Var = this.L;
        if (a11Var != null && this.M) {
            return Math.max(0L, (Math.max(1000 - a11Var.c, 0L) + a11Var.b) - this.a.h()) + D;
        }
        return D;
    }

    public final void u() {
        long j;
        a11 a11Var;
        a11 a11Var2;
        long j2;
        int i;
        if (this.c != 4) {
            d(this.O);
            this.O = null;
            v01 v01Var = this.a;
            long h = v01Var.h();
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
                    c11 c11Var = (c11) arrayDeque.pollFirst();
                    this.L = new a11(c11Var, h, i);
                    v01Var.g(c11Var.a, i, h);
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
                this.O = v01Var.j(new p01(this, (byte) 1), j3 - j);
                return;
            }
            long max = Math.max(1000 - a11Var.c, 0L) + j3;
            if (!arrayDeque.isEmpty()) {
                long min = Math.min(this.L.b + Math.max(a11Var2.d - a11Var2.c, 0), max);
                if (min < max && (arrayDeque.size() - 1) * 1000 < 1000) {
                    min = max;
                }
                long max2 = Math.max(min, j);
                if (max2 <= max) {
                    c11 c11Var2 = (c11) arrayDeque.pollFirst();
                    this.L = new a11(c11Var2, max2, 0);
                    v01Var.g(c11Var2.a, 0, max2);
                    this.O = v01Var.j(new p01(this, (byte) 2), max2 - j);
                    return;
                }
            }
            if (j >= max) {
                this.M = false;
                this.i++;
                v01Var.a("stall after " + this.L.a + ", buffered to " + this.f);
                u();
                return;
            }
            this.O = v01Var.j(new p01(this, (byte) 3), max - j);
        }
    }

    public final void v(w01 w01Var, HashMap hashMap) {
        if (hashMap != null) {
            ArrayList arrayList = this.H;
            if (!arrayList.isEmpty()) {
                int[] h = h();
                for (int i = 0; i < arrayList.size(); i++) {
                    String str = ((d11) arrayList.get(i)).a;
                    Integer num = (Integer) hashMap.get(str);
                    LinkedHashMap linkedHashMap = w01Var.k;
                    e11 e11Var = (e11) linkedHashMap.get(str);
                    if (num == null) {
                        if (e11Var != null) {
                            g(e11Var);
                            linkedHashMap.remove(str);
                        }
                    } else if (e11Var == null) {
                        e11 e11Var2 = new e11(str, num.intValue(), h[i]);
                        linkedHashMap.put(str, e11Var2);
                        r(w01Var, e11Var2);
                    } else if (e11Var.b != num.intValue()) {
                        g(e11Var);
                        e11Var.b = num.intValue();
                        e11Var.i = null;
                        r(w01Var, e11Var);
                    }
                }
            }
        }
    }

    public final void w() {
        v01 v01Var;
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
                for (w01 w01Var : treeMap.values()) {
                    if (!w01Var.a()) {
                        i4++;
                    }
                }
                if (i4 < i3) {
                    v01 v01Var2 = this.a;
                    boolean z = this.F;
                    if (z && this.g < 0 && this.f >= 0) {
                        j3 = (this.e - this.f) + t();
                        v01Var = v01Var2;
                        j = 1000;
                    } else {
                        long j4 = this.e;
                        if (z) {
                            j2 = this.g;
                            if (j2 >= 0) {
                                v01Var = v01Var2;
                                j = 1000;
                            } else {
                                long h = v01Var2.h();
                                a11 a11Var = this.L;
                                if (a11Var != null && this.M) {
                                    j = 1000;
                                    long j5 = a11Var.b;
                                    if (j5 <= h) {
                                        long j6 = a11Var.a;
                                        v01Var = v01Var2;
                                        long j7 = a11Var.c;
                                        j2 = Math.min(h - j5, 1000 - j7) + j6 + j7;
                                    } else {
                                        v01Var = v01Var2;
                                    }
                                } else {
                                    v01Var = v01Var2;
                                    j = 1000;
                                }
                                ArrayDeque arrayDeque = this.G;
                                if (!arrayDeque.isEmpty()) {
                                    j2 = ((c11) arrayDeque.peekFirst()).a;
                                } else {
                                    j2 = Math.max(this.f, 0L);
                                }
                            }
                        } else {
                            v01Var = v01Var2;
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
                        long h2 = (v01Var.h() - this.k) + this.j;
                        long j8 = this.e;
                        long j9 = j8 + j;
                        if (j9 > h2) {
                            this.l = v01Var.j(new p01(this, (byte) 5), j9 - h2);
                            return;
                        }
                        v01 v01Var3 = v01Var;
                        w01 w01Var2 = new w01(j8);
                        treeMap.put(Long.valueOf(w01Var2.a), w01Var2);
                        this.e += j;
                        if (z) {
                            i2 = 0;
                        } else {
                            k84 k84Var = this.z[this.y ? 1 : 0];
                            if (!o(k84Var)) {
                                i = this.E;
                            } else {
                                double a = k84Var.a();
                                double b = k84Var.b() / 1000.0d;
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
                        w01Var2.b = i2;
                        v01Var3.h();
                        p(w01Var2);
                        if (z) {
                            v(w01Var2, this.I);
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
        this.a.e(new m01(this, this.b, (byte) 1));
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
        v01 v01Var = this.a;
        this.k = v01Var.h();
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
                    f((b11) obj);
                }
                arrayList.clear();
                this.h = false;
                this.f = m;
                this.e = m;
            } else {
                this.e = b;
            }
        }
        StringBuilder o = ft8.o(j, "listener resync at server time ", ", fetching from ");
        o.append(this.e);
        v01Var.a(o.toString());
        w();
    }
}
