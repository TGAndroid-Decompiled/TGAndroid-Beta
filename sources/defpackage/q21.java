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
public final class q21 {
    public static final long[] Q = {300000, 1000000, 3300000};
    public final boolean F;
    public HashMap I;
    public k21 L;
    public boolean M;
    public int N;
    public e21 O;
    public final f21 a;
    public int b;
    public long e;
    public boolean h;
    public int i;
    public long j;
    public long k;
    public e21 l;
    public e21 m;
    public e21 n;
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
    public final gc4[] z = new gc4[2];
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

    public q21(f21 f21Var, boolean z) {
        this.a = f21Var;
        this.F = z;
    }

    public static void d(e21 e21Var) {
        if (e21Var != null) {
            e21Var.cancel();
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
        this.n = this.a.j(new z11(this, (byte) 4), 100L);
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
            f((l21) obj);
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
        f21 f21Var = this.a;
        if (i > 0 && this.p >= 0) {
            j = ((f21Var.h() - this.k) + this.j) - this.p;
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
                if (f21Var.h() - this.k > 10000) {
                    if (!this.s) {
                        this.s = true;
                        f21Var.e(new w11(this, this.b, (byte) 0));
                    }
                    f = this.r;
                } else {
                    f = 1.05f;
                }
            }
        }
        if (f != this.r) {
            this.r = f;
            f21Var.a("playback rate " + f + ", latency " + j + " ms, target " + (Math.min(this.i * 1000, 1000L) + 3000) + " ms");
            f21Var.b(f);
        }
    }

    public final int a(gc4 gc4Var, long j, long j2, int i, int i2, long j3) {
        double max;
        double b = gc4Var.b();
        if (j - Math.max(j2, this.w) > Math.max(b, 500.0d)) {
            double c = c();
            double a = gc4Var.a();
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
                    if (gc4Var.a() * 0.7d > s2) {
                        this.z[this.y ? 1 : 0] = new gc4(s2);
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
            g21 g21Var = (g21) this.d.get(Long.valueOf(max));
            if (g21Var == null || !g21Var.a()) {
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
            g21 g21Var = (g21) ((Map.Entry) it.next()).getValue();
            e21 e21Var = g21Var.c;
            if (e21Var != null) {
                e21Var.cancel();
                g21Var.c = null;
                g21Var.e++;
                this.v--;
            }
            d(g21Var.d);
            g21Var.d = null;
            for (o21 o21Var : g21Var.k.values()) {
                g(o21Var);
            }
            if (z || !g21Var.a()) {
                it.remove();
            }
        }
        this.e = b();
    }

    public final void f(l21 l21Var) {
        e21 e21Var = l21Var.e;
        if (e21Var != null) {
            e21Var.cancel();
            l21Var.e = null;
            this.v--;
        }
        l21Var.g++;
        d(l21Var.f);
        l21Var.f = null;
    }

    public final void g(o21 o21Var) {
        e21 e21Var = o21Var.d;
        if (e21Var != null) {
            e21Var.cancel();
            o21Var.d = null;
            this.v--;
        }
        o21Var.f++;
        d(o21Var.e);
        o21Var.e = null;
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
            iArr2[i6] = ((n21) arrayList.get(i6)).b;
        }
        gc4 gc4Var = this.z[this.y ? 1 : 0];
        if (o(gc4Var) && size != 0) {
            Integer[] numArr = new Integer[size];
            for (int i7 = 0; i7 < size; i7++) {
                numArr[i7] = Integer.valueOf(i7);
            }
            Arrays.sort(numArr, new c21(this, (byte) 0));
            double a = gc4Var.a();
            double b = gc4Var.b() / 1000.0d;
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
                            Integer num = (Integer) hashMap.get(((n21) arrayList.get(i9)).a);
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
                            ((n21) arrayList.get(intValue)).getClass();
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
                        n21 n21Var = (n21) arrayList.get(i5);
                        n21Var.getClass();
                        iArr5[i5] = i12;
                        int i13 = i12;
                        j4 += s(i13);
                        Integer num2 = (Integer) hashMap.get(n21Var.a);
                        if (num2 != null) {
                            i2 = num2.intValue();
                        } else {
                            i2 = n21Var.b;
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
                        Integer num3 = (Integer) hashMap.get(((n21) arrayList.get(i15)).a);
                        if (num3 != null) {
                            i = num3.intValue();
                        } else {
                            i = ((n21) arrayList.get(i15)).b;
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

    public final void i(g21 g21Var, long j) {
        boolean a = g21Var.a();
        LinkedHashMap linkedHashMap = g21Var.k;
        if (!a) {
            return;
        }
        if (linkedHashMap.isEmpty() && g21Var.j == 0) {
            this.w = j;
            j();
            w();
            return;
        }
        gc4 k = k();
        long j2 = g21Var.f;
        boolean z = g21Var.g;
        for (o21 o21Var : linkedHashMap.values()) {
            long j3 = o21Var.g;
            if (j3 < j2) {
                z = o21Var.h;
                j2 = j3;
            }
        }
        double max = j - Math.max(j2, this.w);
        if (z) {
            max -= k.b();
        }
        k.c(max, g21Var.l);
        this.w = j;
        j();
        w();
    }

    public final void j() {
        int i;
        boolean z = this.F;
        f21 f21Var = this.a;
        if (z) {
            long j = this.g;
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            TreeMap treeMap = this.d;
            if (i2 >= 0) {
                long m = m(j);
                g21 g21Var = (g21) treeMap.get(Long.valueOf(m));
                if (g21Var != null && g21Var.a()) {
                    this.N = (int) (this.g - m);
                    this.f = m;
                    this.g = -1L;
                } else {
                    return;
                }
            }
            if (this.f >= 0) {
                while (true) {
                    g21 g21Var2 = (g21) treeMap.get(Long.valueOf(this.f));
                    if (g21Var2 == null) {
                        break;
                    }
                    LinkedHashMap linkedHashMap = g21Var2.k;
                    if (!g21Var2.a()) {
                        break;
                    }
                    treeMap.remove(Long.valueOf(this.f));
                    this.f += 1000;
                    if (linkedHashMap.isEmpty()) {
                        i = g21Var2.j;
                    } else {
                        i = 1000;
                    }
                    m21 m21Var = new m21(g21Var2.a, 0, g21Var2.h, g21Var2.i, i);
                    for (o21 o21Var : linkedHashMap.values()) {
                        String str = o21Var.a;
                        m21Var.f.add(new p21(str, o21Var.b, o21Var.c, o21Var.i, o21Var.j));
                        Integer num = (Integer) this.K.put(str, Integer.valueOf(o21Var.c));
                        if (num == null || num.intValue() != o21Var.c) {
                            f21Var.a("video " + str + " quality " + num + " -> " + o21Var.c + " at " + g21Var2.a);
                        }
                    }
                    f21Var.c(m21Var);
                    this.G.addLast(m21Var);
                }
                u();
            }
        } else if (this.g >= 0) {
            long b = b();
            long j2 = this.g;
            if (b - j2 >= 2000) {
                this.g = -1L;
                this.h = false;
                f21Var.a("player starts at " + j2);
                this.u = true;
                f21Var.d(j2);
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
                    f21Var.a("resume buffer loaded ahead of " + j3);
                    this.h = false;
                    this.u = true;
                }
                n();
            }
        }
    }

    public final gc4 k() {
        boolean z = this.y;
        gc4[] gc4VarArr = this.z;
        gc4 gc4Var = gc4VarArr[z ? 1 : 0];
        if (gc4Var == null) {
            gc4 gc4Var2 = new gc4(500000.0d);
            gc4VarArr[z ? 1 : 0] = gc4Var2;
            return gc4Var2;
        }
        return gc4Var;
    }

    public final n21 l(String str) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            n21 n21Var = (n21) obj;
            if (n21Var.a.equals(str)) {
                return n21Var;
            }
        }
        return null;
    }

    public final void n() {
        while (true) {
            Long valueOf = Long.valueOf(this.f);
            TreeMap treeMap = this.d;
            g21 g21Var = (g21) treeMap.get(valueOf);
            if (g21Var != null && g21Var.h != null) {
                treeMap.remove(Long.valueOf(this.f));
                this.f += 1000;
                this.a.c(new m21(g21Var.a, g21Var.b, g21Var.h, g21Var.i, g21Var.j));
            } else {
                return;
            }
        }
    }

    public final boolean o(gc4 gc4Var) {
        if (gc4Var != null) {
            if (gc4Var.c.c >= 0.001d || this.A[this.y ? 1 : 0]) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void p(g21 g21Var) {
        boolean z;
        j21 j21Var;
        g21Var.d = null;
        f21 f21Var = this.a;
        g21Var.f = f21Var.h();
        int i = this.v;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        g21Var.g = z;
        this.v = i + 1;
        int i2 = this.b;
        int i3 = g21Var.e + 1;
        g21Var.e = i3;
        long j = g21Var.a;
        if (this.F) {
            j21Var = new j21(j, 0, 0);
        } else {
            j21Var = new j21(j, 1, g21Var.b);
        }
        g21Var.c = new lo0((byte) 14);
        qi i4 = f21Var.i(j21Var, new x11(this, i2, g21Var, i3, (byte) 0));
        if (g21Var.e == i3 && g21Var.c != null) {
            g21Var.c = i4;
        }
    }

    public final void q(l21 l21Var) {
        boolean z;
        l21Var.f = null;
        f21 f21Var = this.a;
        l21Var.h = f21Var.h();
        int i = this.v;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        l21Var.i = z;
        this.v = i + 1;
        int i2 = this.b;
        int i3 = l21Var.g + 1;
        l21Var.g = i3;
        l21Var.e = new lo0((byte) 14);
        qi i4 = f21Var.i(new j21(l21Var.a.a, l21Var.c, l21Var.d), new x11(this, i2, l21Var, i3, (byte) 1));
        if (l21Var.g == i3 && l21Var.e != null) {
            l21Var.e = i4;
        }
    }

    public final void r(final g21 g21Var, final o21 o21Var) {
        boolean z;
        o21Var.e = null;
        f21 f21Var = this.a;
        o21Var.g = f21Var.h();
        int i = this.v;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        o21Var.h = z;
        this.v = i + 1;
        final int i2 = this.b;
        final int i3 = o21Var.f + 1;
        o21Var.f = i3;
        o21Var.d = new lo0((byte) 14);
        qi i4 = f21Var.i(new j21(g21Var.a, o21Var.b, o21Var.c), new i21() {
            @Override
            public final void b(h21 h21Var) {
                q21 q21Var = q21.this;
                q21Var.a.j(new b21(q21Var, i2, o21Var, i3, g21Var, h21Var), 0L);
            }
        });
        if (o21Var.f == i3 && o21Var.d != null) {
            o21Var.d = i4;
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
        k21 k21Var = this.L;
        if (k21Var != null && this.M) {
            return Math.max(0L, (Math.max(1000 - k21Var.c, 0L) + k21Var.b) - this.a.h()) + D;
        }
        return D;
    }

    public final void u() {
        long j;
        k21 k21Var;
        k21 k21Var2;
        long j2;
        int i;
        if (this.c != 4) {
            d(this.O);
            this.O = null;
            f21 f21Var = this.a;
            long h = f21Var.h();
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
                    m21 m21Var = (m21) arrayDeque.pollFirst();
                    this.L = new k21(m21Var, h, i);
                    f21Var.g(m21Var.a, i, h);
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
                this.O = f21Var.j(new z11(this, (byte) 1), j3 - j);
                return;
            }
            long max = Math.max(1000 - k21Var.c, 0L) + j3;
            if (!arrayDeque.isEmpty()) {
                long min = Math.min(this.L.b + Math.max(k21Var2.d - k21Var2.c, 0), max);
                if (min < max && (arrayDeque.size() - 1) * 1000 < 1000) {
                    min = max;
                }
                long max2 = Math.max(min, j);
                if (max2 <= max) {
                    m21 m21Var2 = (m21) arrayDeque.pollFirst();
                    this.L = new k21(m21Var2, max2, 0);
                    f21Var.g(m21Var2.a, 0, max2);
                    this.O = f21Var.j(new z11(this, (byte) 2), max2 - j);
                    return;
                }
            }
            if (j >= max) {
                this.M = false;
                this.i++;
                f21Var.a("stall after " + this.L.a + ", buffered to " + this.f);
                u();
                return;
            }
            this.O = f21Var.j(new z11(this, (byte) 3), max - j);
        }
    }

    public final void v(g21 g21Var, HashMap hashMap) {
        if (hashMap != null) {
            ArrayList arrayList = this.H;
            if (!arrayList.isEmpty()) {
                int[] h = h();
                for (int i = 0; i < arrayList.size(); i++) {
                    String str = ((n21) arrayList.get(i)).a;
                    Integer num = (Integer) hashMap.get(str);
                    LinkedHashMap linkedHashMap = g21Var.k;
                    o21 o21Var = (o21) linkedHashMap.get(str);
                    if (num == null) {
                        if (o21Var != null) {
                            g(o21Var);
                            linkedHashMap.remove(str);
                        }
                    } else if (o21Var == null) {
                        o21 o21Var2 = new o21(str, num.intValue(), h[i]);
                        linkedHashMap.put(str, o21Var2);
                        r(g21Var, o21Var2);
                    } else if (o21Var.b != num.intValue()) {
                        g(o21Var);
                        o21Var.b = num.intValue();
                        o21Var.i = null;
                        r(g21Var, o21Var);
                    }
                }
            }
        }
    }

    public final void w() {
        f21 f21Var;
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
                for (g21 g21Var : treeMap.values()) {
                    if (!g21Var.a()) {
                        i4++;
                    }
                }
                if (i4 < i3) {
                    f21 f21Var2 = this.a;
                    boolean z = this.F;
                    if (z && this.g < 0 && this.f >= 0) {
                        j3 = (this.e - this.f) + t();
                        f21Var = f21Var2;
                        j = 1000;
                    } else {
                        long j4 = this.e;
                        if (z) {
                            j2 = this.g;
                            if (j2 >= 0) {
                                f21Var = f21Var2;
                                j = 1000;
                            } else {
                                long h = f21Var2.h();
                                k21 k21Var = this.L;
                                if (k21Var != null && this.M) {
                                    j = 1000;
                                    long j5 = k21Var.b;
                                    if (j5 <= h) {
                                        long j6 = k21Var.a;
                                        f21Var = f21Var2;
                                        long j7 = k21Var.c;
                                        j2 = Math.min(h - j5, 1000 - j7) + j6 + j7;
                                    } else {
                                        f21Var = f21Var2;
                                    }
                                } else {
                                    f21Var = f21Var2;
                                    j = 1000;
                                }
                                ArrayDeque arrayDeque = this.G;
                                if (!arrayDeque.isEmpty()) {
                                    j2 = ((m21) arrayDeque.peekFirst()).a;
                                } else {
                                    j2 = Math.max(this.f, 0L);
                                }
                            }
                        } else {
                            f21Var = f21Var2;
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
                        long h2 = (f21Var.h() - this.k) + this.j;
                        long j8 = this.e;
                        long j9 = j8 + j;
                        if (j9 > h2) {
                            this.l = f21Var.j(new z11(this, (byte) 5), j9 - h2);
                            return;
                        }
                        f21 f21Var3 = f21Var;
                        g21 g21Var2 = new g21(j8);
                        treeMap.put(Long.valueOf(g21Var2.a), g21Var2);
                        this.e += j;
                        if (z) {
                            i2 = 0;
                        } else {
                            gc4 gc4Var = this.z[this.y ? 1 : 0];
                            if (!o(gc4Var)) {
                                i = this.E;
                            } else {
                                double a = gc4Var.a();
                                double b = gc4Var.b() / 1000.0d;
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
                        g21Var2.b = i2;
                        f21Var3.h();
                        p(g21Var2);
                        if (z) {
                            v(g21Var2, this.I);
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
        this.a.e(new w11(this, this.b, (byte) 1));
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
        f21 f21Var = this.a;
        this.k = f21Var.h();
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
                    f((l21) obj);
                }
                arrayList.clear();
                this.h = false;
                this.f = m;
                this.e = m;
            } else {
                this.e = b;
            }
        }
        StringBuilder o = g19.o(j, "listener resync at server time ", ", fetching from ");
        o.append(this.e);
        f21Var.a(o.toString());
        w();
    }
}
