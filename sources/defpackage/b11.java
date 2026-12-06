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
public final class b11 {
    public static final long[] Q = {300000, 1000000, 3300000};
    public final boolean F;
    public HashMap I;
    public v01 L;
    public boolean M;
    public int N;
    public p01 O;
    public final q01 a;
    public int b;
    public long e;
    public boolean h;
    public int i;
    public long j;
    public long k;
    public p01 l;
    public p01 m;
    public p01 n;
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
    public final q74[] z = new q74[2];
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

    public b11(q01 q01Var, boolean z) {
        this.a = q01Var;
        this.F = z;
    }

    public static void d(p01 p01Var) {
        if (p01Var != null) {
            p01Var.cancel();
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
        this.n = this.a.j(new k01(this, (byte) 4), 100L);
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
            f((w01) obj);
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
        q01 q01Var = this.a;
        if (i > 0 && this.p >= 0) {
            j = ((q01Var.h() - this.k) + this.j) - this.p;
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
                if (q01Var.h() - this.k > 10000) {
                    if (!this.s) {
                        this.s = true;
                        q01Var.e(new h01(this, this.b, (byte) 0));
                    }
                    f = this.r;
                } else {
                    f = 1.05f;
                }
            }
        }
        if (f != this.r) {
            this.r = f;
            q01Var.a("playback rate " + f + ", latency " + j + " ms, target " + (Math.min(this.i * 1000, 1000L) + 3000) + " ms");
            q01Var.b(f);
        }
    }

    public final int a(q74 q74Var, long j, long j2, int i, int i2, long j3) {
        double max;
        double b = q74Var.b();
        if (j - Math.max(j2, this.w) > Math.max(b, 500.0d)) {
            double c = c();
            double a = q74Var.a();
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
                    if (q74Var.a() * 0.7d > s2) {
                        this.z[this.y ? 1 : 0] = new q74(s2);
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
            r01 r01Var = (r01) this.d.get(Long.valueOf(max));
            if (r01Var == null || !r01Var.a()) {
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
            r01 r01Var = (r01) ((Map.Entry) it.next()).getValue();
            p01 p01Var = r01Var.c;
            if (p01Var != null) {
                p01Var.cancel();
                r01Var.c = null;
                r01Var.e++;
                this.v--;
            }
            d(r01Var.d);
            r01Var.d = null;
            for (z01 z01Var : r01Var.k.values()) {
                g(z01Var);
            }
            if (z || !r01Var.a()) {
                it.remove();
            }
        }
        this.e = b();
    }

    public final void f(w01 w01Var) {
        p01 p01Var = w01Var.e;
        if (p01Var != null) {
            p01Var.cancel();
            w01Var.e = null;
            this.v--;
        }
        w01Var.g++;
        d(w01Var.f);
        w01Var.f = null;
    }

    public final void g(z01 z01Var) {
        p01 p01Var = z01Var.d;
        if (p01Var != null) {
            p01Var.cancel();
            z01Var.d = null;
            this.v--;
        }
        z01Var.f++;
        d(z01Var.e);
        z01Var.e = null;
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
            iArr2[i6] = ((y01) arrayList.get(i6)).b;
        }
        q74 q74Var = this.z[this.y ? 1 : 0];
        if (o(q74Var) && size != 0) {
            Integer[] numArr = new Integer[size];
            for (int i7 = 0; i7 < size; i7++) {
                numArr[i7] = Integer.valueOf(i7);
            }
            Arrays.sort(numArr, new n01(this, (byte) 0));
            double a = q74Var.a();
            double b = q74Var.b() / 1000.0d;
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
                            Integer num = (Integer) hashMap.get(((y01) arrayList.get(i9)).a);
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
                            ((y01) arrayList.get(intValue)).getClass();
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
                        y01 y01Var = (y01) arrayList.get(i5);
                        y01Var.getClass();
                        iArr5[i5] = i12;
                        int i13 = i12;
                        j4 += s(i13);
                        Integer num2 = (Integer) hashMap.get(y01Var.a);
                        if (num2 != null) {
                            i2 = num2.intValue();
                        } else {
                            i2 = y01Var.b;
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
                        Integer num3 = (Integer) hashMap.get(((y01) arrayList.get(i15)).a);
                        if (num3 != null) {
                            i = num3.intValue();
                        } else {
                            i = ((y01) arrayList.get(i15)).b;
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

    public final void i(r01 r01Var, long j) {
        boolean a = r01Var.a();
        LinkedHashMap linkedHashMap = r01Var.k;
        if (!a) {
            return;
        }
        if (linkedHashMap.isEmpty() && r01Var.j == 0) {
            this.w = j;
            j();
            w();
            return;
        }
        q74 k = k();
        long j2 = r01Var.f;
        boolean z = r01Var.g;
        for (z01 z01Var : linkedHashMap.values()) {
            long j3 = z01Var.g;
            if (j3 < j2) {
                z = z01Var.h;
                j2 = j3;
            }
        }
        double max = j - Math.max(j2, this.w);
        if (z) {
            max -= k.b();
        }
        k.c(max, r01Var.l);
        this.w = j;
        j();
        w();
    }

    public final void j() {
        int i;
        boolean z = this.F;
        q01 q01Var = this.a;
        if (z) {
            long j = this.g;
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            TreeMap treeMap = this.d;
            if (i2 >= 0) {
                long m = m(j);
                r01 r01Var = (r01) treeMap.get(Long.valueOf(m));
                if (r01Var != null && r01Var.a()) {
                    this.N = (int) (this.g - m);
                    this.f = m;
                    this.g = -1L;
                } else {
                    return;
                }
            }
            if (this.f >= 0) {
                while (true) {
                    r01 r01Var2 = (r01) treeMap.get(Long.valueOf(this.f));
                    if (r01Var2 == null) {
                        break;
                    }
                    LinkedHashMap linkedHashMap = r01Var2.k;
                    if (!r01Var2.a()) {
                        break;
                    }
                    treeMap.remove(Long.valueOf(this.f));
                    this.f += 1000;
                    if (linkedHashMap.isEmpty()) {
                        i = r01Var2.j;
                    } else {
                        i = 1000;
                    }
                    x01 x01Var = new x01(r01Var2.a, 0, r01Var2.h, r01Var2.i, i);
                    for (z01 z01Var : linkedHashMap.values()) {
                        String str = z01Var.a;
                        x01Var.f.add(new a11(str, z01Var.b, z01Var.c, z01Var.i, z01Var.j));
                        Integer num = (Integer) this.K.put(str, Integer.valueOf(z01Var.c));
                        if (num == null || num.intValue() != z01Var.c) {
                            q01Var.a("video " + str + " quality " + num + " -> " + z01Var.c + " at " + r01Var2.a);
                        }
                    }
                    q01Var.c(x01Var);
                    this.G.addLast(x01Var);
                }
                u();
            }
        } else if (this.g >= 0) {
            long b = b();
            long j2 = this.g;
            if (b - j2 >= 2000) {
                this.g = -1L;
                this.h = false;
                q01Var.a("player starts at " + j2);
                this.u = true;
                q01Var.d(j2);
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
                    q01Var.a("resume buffer loaded ahead of " + j3);
                    this.h = false;
                    this.u = true;
                }
                n();
            }
        }
    }

    public final q74 k() {
        boolean z = this.y;
        q74[] q74VarArr = this.z;
        q74 q74Var = q74VarArr[z ? 1 : 0];
        if (q74Var == null) {
            q74 q74Var2 = new q74(500000.0d);
            q74VarArr[z ? 1 : 0] = q74Var2;
            return q74Var2;
        }
        return q74Var;
    }

    public final y01 l(String str) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            y01 y01Var = (y01) obj;
            if (y01Var.a.equals(str)) {
                return y01Var;
            }
        }
        return null;
    }

    public final void n() {
        while (true) {
            Long valueOf = Long.valueOf(this.f);
            TreeMap treeMap = this.d;
            r01 r01Var = (r01) treeMap.get(valueOf);
            if (r01Var != null && r01Var.h != null) {
                treeMap.remove(Long.valueOf(this.f));
                this.f += 1000;
                this.a.c(new x01(r01Var.a, r01Var.b, r01Var.h, r01Var.i, r01Var.j));
            } else {
                return;
            }
        }
    }

    public final boolean o(q74 q74Var) {
        if (q74Var != null) {
            if (q74Var.c.c >= 0.001d || this.A[this.y ? 1 : 0]) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void p(r01 r01Var) {
        boolean z;
        u01 u01Var;
        r01Var.d = null;
        q01 q01Var = this.a;
        r01Var.f = q01Var.h();
        int i = this.v;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        r01Var.g = z;
        this.v = i + 1;
        int i2 = this.b;
        int i3 = r01Var.e + 1;
        r01Var.e = i3;
        long j = r01Var.a;
        if (this.F) {
            u01Var = new u01(j, 0, 0);
        } else {
            u01Var = new u01(j, 1, r01Var.b);
        }
        r01Var.c = new un0((byte) 12);
        kh i4 = q01Var.i(u01Var, new i01(this, i2, r01Var, i3, (byte) 0));
        if (r01Var.e == i3 && r01Var.c != null) {
            r01Var.c = i4;
        }
    }

    public final void q(w01 w01Var) {
        boolean z;
        w01Var.f = null;
        q01 q01Var = this.a;
        w01Var.h = q01Var.h();
        int i = this.v;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        w01Var.i = z;
        this.v = i + 1;
        int i2 = this.b;
        int i3 = w01Var.g + 1;
        w01Var.g = i3;
        w01Var.e = new un0((byte) 12);
        kh i4 = q01Var.i(new u01(w01Var.a.a, w01Var.c, w01Var.d), new i01(this, i2, w01Var, i3, (byte) 1));
        if (w01Var.g == i3 && w01Var.e != null) {
            w01Var.e = i4;
        }
    }

    public final void r(final r01 r01Var, final z01 z01Var) {
        boolean z;
        z01Var.e = null;
        q01 q01Var = this.a;
        z01Var.g = q01Var.h();
        int i = this.v;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        z01Var.h = z;
        this.v = i + 1;
        final int i2 = this.b;
        final int i3 = z01Var.f + 1;
        z01Var.f = i3;
        z01Var.d = new un0((byte) 12);
        kh i4 = q01Var.i(new u01(r01Var.a, z01Var.b, z01Var.c), new t01() {
            @Override
            public final void b(s01 s01Var) {
                b11 b11Var = b11.this;
                b11Var.a.j(new m01(b11Var, i2, z01Var, i3, r01Var, s01Var), 0L);
            }
        });
        if (z01Var.f == i3 && z01Var.d != null) {
            z01Var.d = i4;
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
        v01 v01Var = this.L;
        if (v01Var != null && this.M) {
            return Math.max(0L, (Math.max(1000 - v01Var.c, 0L) + v01Var.b) - this.a.h()) + D;
        }
        return D;
    }

    public final void u() {
        long j;
        v01 v01Var;
        v01 v01Var2;
        long j2;
        int i;
        if (this.c != 4) {
            d(this.O);
            this.O = null;
            q01 q01Var = this.a;
            long h = q01Var.h();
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
                    x01 x01Var = (x01) arrayDeque.pollFirst();
                    this.L = new v01(x01Var, h, i);
                    q01Var.g(x01Var.a, i, h);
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
                this.O = q01Var.j(new k01(this, (byte) 1), j3 - j);
                return;
            }
            long max = Math.max(1000 - v01Var.c, 0L) + j3;
            if (!arrayDeque.isEmpty()) {
                long min = Math.min(this.L.b + Math.max(v01Var2.d - v01Var2.c, 0), max);
                if (min < max && (arrayDeque.size() - 1) * 1000 < 1000) {
                    min = max;
                }
                long max2 = Math.max(min, j);
                if (max2 <= max) {
                    x01 x01Var2 = (x01) arrayDeque.pollFirst();
                    this.L = new v01(x01Var2, max2, 0);
                    q01Var.g(x01Var2.a, 0, max2);
                    this.O = q01Var.j(new k01(this, (byte) 2), max2 - j);
                    return;
                }
            }
            if (j >= max) {
                this.M = false;
                this.i++;
                q01Var.a("stall after " + this.L.a + ", buffered to " + this.f);
                u();
                return;
            }
            this.O = q01Var.j(new k01(this, (byte) 3), max - j);
        }
    }

    public final void v(r01 r01Var, HashMap hashMap) {
        if (hashMap != null) {
            ArrayList arrayList = this.H;
            if (!arrayList.isEmpty()) {
                int[] h = h();
                for (int i = 0; i < arrayList.size(); i++) {
                    String str = ((y01) arrayList.get(i)).a;
                    Integer num = (Integer) hashMap.get(str);
                    LinkedHashMap linkedHashMap = r01Var.k;
                    z01 z01Var = (z01) linkedHashMap.get(str);
                    if (num == null) {
                        if (z01Var != null) {
                            g(z01Var);
                            linkedHashMap.remove(str);
                        }
                    } else if (z01Var == null) {
                        z01 z01Var2 = new z01(str, num.intValue(), h[i]);
                        linkedHashMap.put(str, z01Var2);
                        r(r01Var, z01Var2);
                    } else if (z01Var.b != num.intValue()) {
                        g(z01Var);
                        z01Var.b = num.intValue();
                        z01Var.i = null;
                        r(r01Var, z01Var);
                    }
                }
            }
        }
    }

    public final void w() {
        q01 q01Var;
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
                for (r01 r01Var : treeMap.values()) {
                    if (!r01Var.a()) {
                        i4++;
                    }
                }
                if (i4 < i3) {
                    q01 q01Var2 = this.a;
                    boolean z = this.F;
                    if (z && this.g < 0 && this.f >= 0) {
                        j3 = (this.e - this.f) + t();
                        q01Var = q01Var2;
                        j = 1000;
                    } else {
                        long j4 = this.e;
                        if (z) {
                            j2 = this.g;
                            if (j2 >= 0) {
                                q01Var = q01Var2;
                                j = 1000;
                            } else {
                                long h = q01Var2.h();
                                v01 v01Var = this.L;
                                if (v01Var != null && this.M) {
                                    j = 1000;
                                    long j5 = v01Var.b;
                                    if (j5 <= h) {
                                        long j6 = v01Var.a;
                                        q01Var = q01Var2;
                                        long j7 = v01Var.c;
                                        j2 = Math.min(h - j5, 1000 - j7) + j6 + j7;
                                    } else {
                                        q01Var = q01Var2;
                                    }
                                } else {
                                    q01Var = q01Var2;
                                    j = 1000;
                                }
                                ArrayDeque arrayDeque = this.G;
                                if (!arrayDeque.isEmpty()) {
                                    j2 = ((x01) arrayDeque.peekFirst()).a;
                                } else {
                                    j2 = Math.max(this.f, 0L);
                                }
                            }
                        } else {
                            q01Var = q01Var2;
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
                        long h2 = (q01Var.h() - this.k) + this.j;
                        long j8 = this.e;
                        long j9 = j8 + j;
                        if (j9 > h2) {
                            this.l = q01Var.j(new k01(this, (byte) 5), j9 - h2);
                            return;
                        }
                        q01 q01Var3 = q01Var;
                        r01 r01Var2 = new r01(j8);
                        treeMap.put(Long.valueOf(r01Var2.a), r01Var2);
                        this.e += j;
                        if (z) {
                            i2 = 0;
                        } else {
                            q74 q74Var = this.z[this.y ? 1 : 0];
                            if (!o(q74Var)) {
                                i = this.E;
                            } else {
                                double a = q74Var.a();
                                double b = q74Var.b() / 1000.0d;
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
                        r01Var2.b = i2;
                        q01Var3.h();
                        p(r01Var2);
                        if (z) {
                            v(r01Var2, this.I);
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
        this.a.e(new h01(this, this.b, (byte) 1));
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
        q01 q01Var = this.a;
        this.k = q01Var.h();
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
                    f((w01) obj);
                }
                arrayList.clear();
                this.h = false;
                this.f = m;
                this.e = m;
            } else {
                this.e = b;
            }
        }
        StringBuilder o = er8.o(j, "listener resync at server time ", ", fetching from ");
        o.append(this.e);
        q01Var.a(o.toString());
        w();
    }
}
