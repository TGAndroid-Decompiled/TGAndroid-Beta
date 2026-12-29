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
public final class p11 {
    public static final long[] Q = {300000, 1000000, 3300000};
    public final boolean F;
    public HashMap I;
    public j11 L;
    public boolean M;
    public int N;
    public d11 O;
    public final e11 a;
    public int b;
    public long e;
    public boolean h;
    public int i;
    public long j;
    public long k;
    public d11 l;
    public d11 m;
    public d11 n;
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
    public final s84[] z = new s84[2];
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

    public p11(e11 e11Var, boolean z) {
        this.a = e11Var;
        this.F = z;
    }

    public static void d(d11 d11Var) {
        if (d11Var != null) {
            d11Var.cancel();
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
        this.n = this.a.j(new y01(this, (byte) 4), 100L);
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
            f((k11) obj);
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
        e11 e11Var = this.a;
        if (i > 0 && this.p >= 0) {
            j = ((e11Var.h() - this.k) + this.j) - this.p;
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
                if (e11Var.h() - this.k > 10000) {
                    if (!this.s) {
                        this.s = true;
                        e11Var.e(new v01(this, this.b, (byte) 0));
                    }
                    f = this.r;
                } else {
                    f = 1.05f;
                }
            }
        }
        if (f != this.r) {
            this.r = f;
            e11Var.a("playback rate " + f + ", latency " + j + " ms, target " + (Math.min(this.i * 1000, 1000L) + 3000) + " ms");
            e11Var.b(f);
        }
    }

    public final int a(s84 s84Var, long j, long j2, int i, int i2, long j3) {
        double max;
        double b = s84Var.b();
        if (j - Math.max(j2, this.w) > Math.max(b, 500.0d)) {
            double c = c();
            double a = s84Var.a();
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
                    if (s84Var.a() * 0.7d > s2) {
                        this.z[this.y ? 1 : 0] = new s84(s2);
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
            f11 f11Var = (f11) this.d.get(Long.valueOf(max));
            if (f11Var == null || !f11Var.a()) {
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
            f11 f11Var = (f11) ((Map.Entry) it.next()).getValue();
            d11 d11Var = f11Var.c;
            if (d11Var != null) {
                d11Var.cancel();
                f11Var.c = null;
                f11Var.e++;
                this.v--;
            }
            d(f11Var.d);
            f11Var.d = null;
            for (n11 n11Var : f11Var.k.values()) {
                g(n11Var);
            }
            if (z || !f11Var.a()) {
                it.remove();
            }
        }
        this.e = b();
    }

    public final void f(k11 k11Var) {
        d11 d11Var = k11Var.e;
        if (d11Var != null) {
            d11Var.cancel();
            k11Var.e = null;
            this.v--;
        }
        k11Var.g++;
        d(k11Var.f);
        k11Var.f = null;
    }

    public final void g(n11 n11Var) {
        d11 d11Var = n11Var.d;
        if (d11Var != null) {
            d11Var.cancel();
            n11Var.d = null;
            this.v--;
        }
        n11Var.f++;
        d(n11Var.e);
        n11Var.e = null;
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
            iArr2[i6] = ((m11) arrayList.get(i6)).b;
        }
        s84 s84Var = this.z[this.y ? 1 : 0];
        if (o(s84Var) && size != 0) {
            Integer[] numArr = new Integer[size];
            for (int i7 = 0; i7 < size; i7++) {
                numArr[i7] = Integer.valueOf(i7);
            }
            Arrays.sort(numArr, new b11(this, (byte) 0));
            double a = s84Var.a();
            double b = s84Var.b() / 1000.0d;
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
                            Integer num = (Integer) hashMap.get(((m11) arrayList.get(i9)).a);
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
                            ((m11) arrayList.get(intValue)).getClass();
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
                        m11 m11Var = (m11) arrayList.get(i5);
                        m11Var.getClass();
                        iArr5[i5] = i12;
                        int i13 = i12;
                        j4 += s(i13);
                        Integer num2 = (Integer) hashMap.get(m11Var.a);
                        if (num2 != null) {
                            i2 = num2.intValue();
                        } else {
                            i2 = m11Var.b;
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
                        Integer num3 = (Integer) hashMap.get(((m11) arrayList.get(i15)).a);
                        if (num3 != null) {
                            i = num3.intValue();
                        } else {
                            i = ((m11) arrayList.get(i15)).b;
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

    public final void i(f11 f11Var, long j) {
        boolean a = f11Var.a();
        LinkedHashMap linkedHashMap = f11Var.k;
        if (!a) {
            return;
        }
        if (linkedHashMap.isEmpty() && f11Var.j == 0) {
            this.w = j;
            j();
            w();
            return;
        }
        s84 k = k();
        long j2 = f11Var.f;
        boolean z = f11Var.g;
        for (n11 n11Var : linkedHashMap.values()) {
            long j3 = n11Var.g;
            if (j3 < j2) {
                z = n11Var.h;
                j2 = j3;
            }
        }
        double max = j - Math.max(j2, this.w);
        if (z) {
            max -= k.b();
        }
        k.c(max, f11Var.l);
        this.w = j;
        j();
        w();
    }

    public final void j() {
        int i;
        boolean z = this.F;
        e11 e11Var = this.a;
        if (z) {
            long j = this.g;
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            TreeMap treeMap = this.d;
            if (i2 >= 0) {
                long m = m(j);
                f11 f11Var = (f11) treeMap.get(Long.valueOf(m));
                if (f11Var != null && f11Var.a()) {
                    this.N = (int) (this.g - m);
                    this.f = m;
                    this.g = -1L;
                } else {
                    return;
                }
            }
            if (this.f >= 0) {
                while (true) {
                    f11 f11Var2 = (f11) treeMap.get(Long.valueOf(this.f));
                    if (f11Var2 == null) {
                        break;
                    }
                    LinkedHashMap linkedHashMap = f11Var2.k;
                    if (!f11Var2.a()) {
                        break;
                    }
                    treeMap.remove(Long.valueOf(this.f));
                    this.f += 1000;
                    if (linkedHashMap.isEmpty()) {
                        i = f11Var2.j;
                    } else {
                        i = 1000;
                    }
                    l11 l11Var = new l11(f11Var2.a, 0, f11Var2.h, f11Var2.i, i);
                    for (n11 n11Var : linkedHashMap.values()) {
                        String str = n11Var.a;
                        l11Var.f.add(new o11(str, n11Var.b, n11Var.c, n11Var.i, n11Var.j));
                        Integer num = (Integer) this.K.put(str, Integer.valueOf(n11Var.c));
                        if (num == null || num.intValue() != n11Var.c) {
                            e11Var.a("video " + str + " quality " + num + " -> " + n11Var.c + " at " + f11Var2.a);
                        }
                    }
                    e11Var.c(l11Var);
                    this.G.addLast(l11Var);
                }
                u();
            }
        } else if (this.g >= 0) {
            long b = b();
            long j2 = this.g;
            if (b - j2 >= 2000) {
                this.g = -1L;
                this.h = false;
                e11Var.a("player starts at " + j2);
                this.u = true;
                e11Var.d(j2);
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
                    e11Var.a("resume buffer loaded ahead of " + j3);
                    this.h = false;
                    this.u = true;
                }
                n();
            }
        }
    }

    public final s84 k() {
        boolean z = this.y;
        s84[] s84VarArr = this.z;
        s84 s84Var = s84VarArr[z ? 1 : 0];
        if (s84Var == null) {
            s84 s84Var2 = new s84(500000.0d);
            s84VarArr[z ? 1 : 0] = s84Var2;
            return s84Var2;
        }
        return s84Var;
    }

    public final m11 l(String str) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m11 m11Var = (m11) obj;
            if (m11Var.a.equals(str)) {
                return m11Var;
            }
        }
        return null;
    }

    public final void n() {
        while (true) {
            Long valueOf = Long.valueOf(this.f);
            TreeMap treeMap = this.d;
            f11 f11Var = (f11) treeMap.get(valueOf);
            if (f11Var != null && f11Var.h != null) {
                treeMap.remove(Long.valueOf(this.f));
                this.f += 1000;
                this.a.c(new l11(f11Var.a, f11Var.b, f11Var.h, f11Var.i, f11Var.j));
            } else {
                return;
            }
        }
    }

    public final boolean o(s84 s84Var) {
        if (s84Var != null) {
            if (s84Var.c.c >= 0.001d || this.A[this.y ? 1 : 0]) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void p(f11 f11Var) {
        boolean z;
        i11 i11Var;
        f11Var.d = null;
        e11 e11Var = this.a;
        f11Var.f = e11Var.h();
        int i = this.v;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        f11Var.g = z;
        this.v = i + 1;
        int i2 = this.b;
        int i3 = f11Var.e + 1;
        f11Var.e = i3;
        long j = f11Var.a;
        if (this.F) {
            i11Var = new i11(j, 0, 0);
        } else {
            i11Var = new i11(j, 1, f11Var.b);
        }
        f11Var.c = new pn0((byte) 14);
        oi i4 = e11Var.i(i11Var, new w01(this, i2, f11Var, i3, (byte) 0));
        if (f11Var.e == i3 && f11Var.c != null) {
            f11Var.c = i4;
        }
    }

    public final void q(k11 k11Var) {
        boolean z;
        k11Var.f = null;
        e11 e11Var = this.a;
        k11Var.h = e11Var.h();
        int i = this.v;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        k11Var.i = z;
        this.v = i + 1;
        int i2 = this.b;
        int i3 = k11Var.g + 1;
        k11Var.g = i3;
        k11Var.e = new pn0((byte) 14);
        oi i4 = e11Var.i(new i11(k11Var.a.a, k11Var.c, k11Var.d), new w01(this, i2, k11Var, i3, (byte) 1));
        if (k11Var.g == i3 && k11Var.e != null) {
            k11Var.e = i4;
        }
    }

    public final void r(final f11 f11Var, final n11 n11Var) {
        boolean z;
        n11Var.e = null;
        e11 e11Var = this.a;
        n11Var.g = e11Var.h();
        int i = this.v;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        n11Var.h = z;
        this.v = i + 1;
        final int i2 = this.b;
        final int i3 = n11Var.f + 1;
        n11Var.f = i3;
        n11Var.d = new pn0((byte) 14);
        oi i4 = e11Var.i(new i11(f11Var.a, n11Var.b, n11Var.c), new h11() {
            @Override
            public final void b(g11 g11Var) {
                p11 p11Var = p11.this;
                p11Var.a.j(new a11(p11Var, i2, n11Var, i3, f11Var, g11Var), 0L);
            }
        });
        if (n11Var.f == i3 && n11Var.d != null) {
            n11Var.d = i4;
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
        j11 j11Var = this.L;
        if (j11Var != null && this.M) {
            return Math.max(0L, (Math.max(1000 - j11Var.c, 0L) + j11Var.b) - this.a.h()) + D;
        }
        return D;
    }

    public final void u() {
        long j;
        j11 j11Var;
        j11 j11Var2;
        long j2;
        int i;
        if (this.c != 4) {
            d(this.O);
            this.O = null;
            e11 e11Var = this.a;
            long h = e11Var.h();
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
                    l11 l11Var = (l11) arrayDeque.pollFirst();
                    this.L = new j11(l11Var, h, i);
                    e11Var.g(l11Var.a, i, h);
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
                this.O = e11Var.j(new y01(this, (byte) 1), j3 - j);
                return;
            }
            long max = Math.max(1000 - j11Var.c, 0L) + j3;
            if (!arrayDeque.isEmpty()) {
                long min = Math.min(this.L.b + Math.max(j11Var2.d - j11Var2.c, 0), max);
                if (min < max && (arrayDeque.size() - 1) * 1000 < 1000) {
                    min = max;
                }
                long max2 = Math.max(min, j);
                if (max2 <= max) {
                    l11 l11Var2 = (l11) arrayDeque.pollFirst();
                    this.L = new j11(l11Var2, max2, 0);
                    e11Var.g(l11Var2.a, 0, max2);
                    this.O = e11Var.j(new y01(this, (byte) 2), max2 - j);
                    return;
                }
            }
            if (j >= max) {
                this.M = false;
                this.i++;
                e11Var.a("stall after " + this.L.a + ", buffered to " + this.f);
                u();
                return;
            }
            this.O = e11Var.j(new y01(this, (byte) 3), max - j);
        }
    }

    public final void v(f11 f11Var, HashMap hashMap) {
        if (hashMap != null) {
            ArrayList arrayList = this.H;
            if (!arrayList.isEmpty()) {
                int[] h = h();
                for (int i = 0; i < arrayList.size(); i++) {
                    String str = ((m11) arrayList.get(i)).a;
                    Integer num = (Integer) hashMap.get(str);
                    LinkedHashMap linkedHashMap = f11Var.k;
                    n11 n11Var = (n11) linkedHashMap.get(str);
                    if (num == null) {
                        if (n11Var != null) {
                            g(n11Var);
                            linkedHashMap.remove(str);
                        }
                    } else if (n11Var == null) {
                        n11 n11Var2 = new n11(str, num.intValue(), h[i]);
                        linkedHashMap.put(str, n11Var2);
                        r(f11Var, n11Var2);
                    } else if (n11Var.b != num.intValue()) {
                        g(n11Var);
                        n11Var.b = num.intValue();
                        n11Var.i = null;
                        r(f11Var, n11Var);
                    }
                }
            }
        }
    }

    public final void w() {
        e11 e11Var;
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
                for (f11 f11Var : treeMap.values()) {
                    if (!f11Var.a()) {
                        i4++;
                    }
                }
                if (i4 < i3) {
                    e11 e11Var2 = this.a;
                    boolean z = this.F;
                    if (z && this.g < 0 && this.f >= 0) {
                        j3 = (this.e - this.f) + t();
                        e11Var = e11Var2;
                        j = 1000;
                    } else {
                        long j4 = this.e;
                        if (z) {
                            j2 = this.g;
                            if (j2 >= 0) {
                                e11Var = e11Var2;
                                j = 1000;
                            } else {
                                long h = e11Var2.h();
                                j11 j11Var = this.L;
                                if (j11Var != null && this.M) {
                                    j = 1000;
                                    long j5 = j11Var.b;
                                    if (j5 <= h) {
                                        long j6 = j11Var.a;
                                        e11Var = e11Var2;
                                        long j7 = j11Var.c;
                                        j2 = Math.min(h - j5, 1000 - j7) + j6 + j7;
                                    } else {
                                        e11Var = e11Var2;
                                    }
                                } else {
                                    e11Var = e11Var2;
                                    j = 1000;
                                }
                                ArrayDeque arrayDeque = this.G;
                                if (!arrayDeque.isEmpty()) {
                                    j2 = ((l11) arrayDeque.peekFirst()).a;
                                } else {
                                    j2 = Math.max(this.f, 0L);
                                }
                            }
                        } else {
                            e11Var = e11Var2;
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
                        long h2 = (e11Var.h() - this.k) + this.j;
                        long j8 = this.e;
                        long j9 = j8 + j;
                        if (j9 > h2) {
                            this.l = e11Var.j(new y01(this, (byte) 5), j9 - h2);
                            return;
                        }
                        e11 e11Var3 = e11Var;
                        f11 f11Var2 = new f11(j8);
                        treeMap.put(Long.valueOf(f11Var2.a), f11Var2);
                        this.e += j;
                        if (z) {
                            i2 = 0;
                        } else {
                            s84 s84Var = this.z[this.y ? 1 : 0];
                            if (!o(s84Var)) {
                                i = this.E;
                            } else {
                                double a = s84Var.a();
                                double b = s84Var.b() / 1000.0d;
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
                        f11Var2.b = i2;
                        e11Var3.h();
                        p(f11Var2);
                        if (z) {
                            v(f11Var2, this.I);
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
        this.a.e(new v01(this, this.b, (byte) 1));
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
        e11 e11Var = this.a;
        this.k = e11Var.h();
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
                    f((k11) obj);
                }
                arrayList.clear();
                this.h = false;
                this.f = m;
                this.e = m;
            } else {
                this.e = b;
            }
        }
        StringBuilder o = nu8.o(j, "listener resync at server time ", ", fetching from ");
        o.append(this.e);
        e11Var.a(o.toString());
        w();
    }
}
