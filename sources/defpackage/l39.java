package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
public final class l39 {
    public static final q66[] y = {new q66(96.0d, 30.0d, 14.0d, 30.0d), new q66(138.0d, 26.0d, -10.0d, 26.0d), new q66(176.0d, 22.0d, 6.0d, 22.0d)};
    public double a;
    public double b;
    public double e;
    public double k;
    public double l;
    public k39 o;
    public double p;
    public double q;
    public double r;
    public double s;
    public double c = 60.0d;
    public double d = 1.0d;
    public double f = 400.0d;
    public double g = 400.0d;
    public double h = 0.35d;
    public double i = 1.0d;
    public double j = 1.0d;
    public final ArrayList m = new ArrayList();
    public byte n = 0;
    public final double[] t = new double[3];
    public final HashMap u = new HashMap();
    public final HashMap v = new HashMap();
    public final ArrayList w = new ArrayList();
    public final double[] x = new double[2];

    public static double b(double d) {
        return Math.sqrt(d) * 2.2d;
    }

    public static double g(double d, double d2, double d3) {
        if (d < d2) {
            return d2 - (Math.tanh((d2 - d) / 16.0d) * 16.0d);
        }
        if (d > d3) {
            return (Math.tanh((d - d3) / 16.0d) * 16.0d) + d3;
        }
        return d;
    }

    public static double j(double d) {
        double d2 = d % 6.283185307179586d;
        if (d2 > 3.141592653589793d) {
            d2 -= 6.283185307179586d;
        }
        if (d2 <= -3.141592653589793d) {
            return d2 + 6.283185307179586d;
        }
        return d2;
    }

    public final void a(k39 k39Var, double d, double d2) {
        HashMap hashMap = this.v;
        double[] dArr = (double[]) hashMap.get(k39Var);
        if (dArr == null) {
            dArr = new double[2];
            hashMap.put(k39Var, dArr);
        }
        dArr[0] = dArr[0] + d;
        dArr[1] = dArr[1] + d2;
    }

    public final k39 c(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.m;
            if (i < arrayList.size()) {
                if (((k39) arrayList.get(i)).a == j) {
                    return (k39) arrayList.get(i);
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final double d(q66 q66Var, double d, double d2) {
        double d3 = 1.5707963267948966d;
        double d4 = Double.MAX_VALUE;
        for (int i = 0; i <= 72; i++) {
            double d5 = (((i * 0.84d) / 72.0d) + 0.08d) * 3.141592653589793d;
            double[] dArr = this.t;
            f(q66Var, d5, dArr);
            double hypot = Math.hypot(dArr[0] - d, dArr[1] - d2);
            if (hypot < d4) {
                d4 = hypot;
                d3 = d5;
            }
        }
        return d3;
    }

    public final void e(k39 k39Var, double d, double d2, double d3) {
        q66 q66Var = k39Var.c;
        double d4 = k39Var.e;
        double[] dArr = this.x;
        i(q66Var, d4, dArr);
        double max = Math.max(Math.hypot(dArr[0], dArr[1]), 1.0d);
        double d5 = dArr[0] / max;
        double d6 = dArr[1] / max;
        double d7 = (d2 * d6) + (d * d5);
        k39Var.f = ((d7 / max) * 0.5d * d3) + k39Var.f;
        k39Var.j = ((d - ((d5 * d7) * 0.5d)) * d3) + k39Var.j;
        k39Var.k = ((d2 - ((d6 * d7) * 0.5d)) * d3) + k39Var.k;
    }

    public final void f(q66 q66Var, double d, double[] dArr) {
        double d2 = q66Var.b * this.d;
        double cos = Math.cos(d) * d2;
        double d3 = q66Var.c;
        double sin = Math.sin(d3) * Math.sin(d) * d2;
        double cos2 = Math.cos(d3) * Math.sin(d) * d2;
        double d4 = this.a;
        double d5 = q66Var.d;
        dArr[0] = nu8.d(d5, cos, d4) - (Math.sin(d5) * sin);
        dArr[1] = nu8.d(d5, sin, (Math.sin(d5) * cos) + this.b);
        dArr[2] = cos2;
    }

    public final void h(double d, double d2, boolean z, d59 d59Var) {
        int i;
        double d3;
        int max;
        double d4;
        double d5;
        double d6;
        double d7;
        double d8;
        double d9;
        double d10;
        double d11;
        HashMap hashMap;
        int i2;
        double d12;
        double d13;
        k39 k39Var;
        double d14;
        double d15;
        double d16;
        HashMap hashMap2;
        int i3;
        double d17;
        double d18;
        double d19;
        double d20;
        double d21;
        l39 l39Var = this;
        d59 d59Var2 = d59Var;
        double d22 = 0.0d;
        double min = Math.min(Math.max(d, 0.0d), 0.03333333333333333d);
        HashMap hashMap3 = l39Var.u;
        hashMap3.clear();
        ArrayList arrayList = l39Var.w;
        arrayList.clear();
        ArrayList arrayList2 = l39Var.m;
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            k39 k39Var2 = (k39) obj;
            if (!k39Var2.N) {
                arrayList.add(k39Var2);
            }
        }
        int size2 = arrayList.size();
        if (size2 <= 1) {
            d3 = 0.0d;
            i = 0;
        } else {
            double d23 = 6.283185307179586d / size2;
            Collections.sort(arrayList, new il7((byte) 18));
            double d24 = 0.0d;
            double d25 = 0.0d;
            i = 0;
            int i5 = 0;
            while (i5 < size2) {
                double d26 = d23;
                double d27 = i5 * d26;
                double cos = Math.cos(((k39) arrayList.get(i5)).e - d27) + d24;
                d22 += Math.sin(((k39) arrayList.get(i5)).e - d27);
                i5++;
                d23 = d26;
                d25 = d25;
                d24 = cos;
            }
            d3 = d25;
            double d28 = d23;
            double atan2 = Math.atan2(d22, d24);
            for (int i6 = 0; i6 < size2; i6++) {
                k39 k39Var3 = (k39) arrayList.get(i6);
                hashMap3.put(k39Var3, Double.valueOf(j((k39Var3.e - atan2) - (i6 * d28)) * l39Var.i));
            }
        }
        int size3 = arrayList2.size();
        int i7 = i;
        int i8 = i7;
        while (i8 < size3) {
            Object obj2 = arrayList2.get(i8);
            i8++;
            if (!((k39) obj2).N) {
                i7++;
            }
        }
        double d29 = -min;
        double d30 = d29 / 0.4d;
        l39Var.j = ((1.0d - Math.exp(d30)) * ((Math.max(i7, 1) <= 3 ? 1.0d : Math.max(0.5d, 0.92d - ((max - 4) * 0.06d))) - l39Var.j)) + l39Var.j;
        double d31 = d59Var2 != null ? d59Var2.t : d3;
        if (d31 > d3) {
            b59 b59Var = d59Var2.u;
            d6 = b59Var.a;
            d5 = 1.0d;
            d7 = b59Var.b;
            d4 = d31;
            d8 = b59Var.c;
        } else {
            d4 = d31;
            d5 = 1.0d;
            d6 = d3;
            d7 = d6;
            d8 = d7;
        }
        double d32 = l39Var.k;
        l39Var.k = ((d5 - Math.exp(d30)) * (((((l39Var.i * l39Var.h) * d4) * 0.35d) * d8) - d32)) + d32;
        double d33 = l39Var.l;
        double d34 = d29 / 0.08d;
        l39Var.l = d33 + ((d5 - Math.exp(d34)) * ((d6 * d4) - d33));
        int i9 = i;
        while (true) {
            double d35 = 9.0d;
            d9 = 0.01d;
            if (i9 >= arrayList2.size()) {
                break;
            }
            k39 k39Var4 = (k39) arrayList2.get(i9);
            boolean z2 = k39Var4 == l39Var.o ? 1 : i;
            k39Var4.F = z2;
            q66 q66Var = k39Var4.c;
            if (z2 == 0) {
                if (l39Var.n != 1) {
                    Double d36 = (Double) hashMap3.get(k39Var4);
                    double doubleValue = d36 == null ? d3 : d36.doubleValue();
                    hashMap2 = hashMap3;
                    i3 = i9;
                    double min2 = Math.min(Math.max(doubleValue * (-0.6d), -0.55d), 0.55d);
                    double d37 = l39Var.h;
                    double d38 = (((d37 > d3 ? 1 : i) * min2) + d5) * l39Var.i * d37;
                    double d39 = k39Var4.f;
                    k39Var4.f = ((d5 - Math.exp(d29 / 0.9d)) * (d38 - d39)) + d39;
                } else {
                    hashMap2 = hashMap3;
                    i3 = i9;
                }
                double min3 = Math.min(Math.max(k39Var4.f, -8.0d), 8.0d);
                k39Var4.f = min3;
                k39Var4.e = ((min3 + l39Var.k) * min) + k39Var4.e;
            } else {
                hashMap2 = hashMap3;
                i3 = i9;
            }
            double b = (((((k39Var4.F ? 1.0d : 0.0d) - k39Var4.m) * 200.0d) - ((z ? b(200.0d) : 15.0d) * k39Var4.n)) * min) + k39Var4.n;
            k39Var4.n = b;
            k39Var4.m = (b * min) + k39Var4.m;
            double d40 = k39Var4.M;
            boolean z3 = k39Var4.N;
            double b2 = (((((!z3 ? 1 : 0) - k39Var4.L) * 160.0d) - ((z ? b(160.0d) : z3 ? 14.0d : 9.5d) * k39Var4.M)) * min) + d40;
            k39Var4.M = b2;
            double d41 = (b2 * min) + k39Var4.L;
            k39Var4.L = d41;
            if (k39Var4.N) {
                d17 = d3;
                k39Var4.L = Math.max(d41, d17);
            } else {
                d17 = d3;
            }
            double d42 = min;
            HashMap hashMap4 = hashMap2;
            double min4 = Math.min(Math.max(k39Var4.m, d17), d5);
            double d43 = k39Var4.e;
            double[] dArr = l39Var.t;
            l39Var.f(q66Var, d43, dArr);
            double d44 = dArr[i];
            double d45 = dArr[1];
            double d46 = dArr[2];
            if (k39Var4.F) {
                double d47 = k39Var4.E * 0.45d;
                d18 = d44;
                double hypot = Math.hypot(l39Var.q, l39Var.r);
                double tanh = hypot > 0.01d ? (hypot - (Math.tanh(hypot / 110.0d) * 55.0d)) / hypot : 0.0d;
                double g = g(((l39Var.q * tanh) + d18) - (34.0d * min4), 0.0d + d47, l39Var.f - d47);
                d20 = g(((l39Var.r * tanh) + d45) - (46.0d * min4), l39Var.e + d47, l39Var.g - d47) - d45;
                d21 = g - d18;
                d19 = Math.max(0.0d, 40.0d - d46);
            } else {
                d18 = d44;
                d19 = 0.0d;
                d20 = 0.0d;
                d21 = 0.0d;
            }
            boolean z4 = k39Var4.F;
            double d48 = z4 ? 260.0d : 90.0d;
            if (z4) {
                d35 = z ? b(260.0d) : 26.0d;
            } else if (z) {
                d35 = b(90.0d);
            }
            double d49 = k39Var4.j;
            double d50 = d19;
            double d51 = k39Var4.g;
            double d52 = ((((d21 - d51) * d48) - (d49 * d35)) * d42) + d49;
            k39Var4.j = d52;
            double d53 = k39Var4.k;
            double d54 = k39Var4.h;
            double d55 = ((((d20 - d54) * d48) - (d53 * d35)) * d42) + d53;
            k39Var4.k = d55;
            double d56 = k39Var4.l;
            double d57 = k39Var4.i;
            double d58 = ((((d50 - d57) * d48) - (d35 * d56)) * d42) + d56;
            k39Var4.l = d58;
            double d59 = (d52 * d42) + d51;
            k39Var4.g = d59;
            double d60 = (d55 * d42) + d54;
            k39Var4.h = d60;
            double d61 = (d58 * d42) + d57;
            k39Var4.i = d61;
            k39Var4.A = d18 + d59;
            k39Var4.B = d45 + d60;
            k39Var4.C = d46 + d61;
            double b3 = (k39Var4.F || d4 <= 0.001d) ? 0.0d : d59Var2.b(Math.hypot(d18 - l39Var.a, d45 - l39Var.b) / 650.0d);
            double d62 = 170 - (k39Var4.d * 35);
            double d63 = b3;
            double b4 = ((((l39Var.l - k39Var4.G) * d62) - ((z ? b(d62) : 12.0d) * k39Var4.H)) * d42) + k39Var4.H;
            k39Var4.H = b4;
            k39Var4.G = (b4 * d42) + k39Var4.G;
            k39Var4.I = Math.min((l39Var.l * 0.55d) + (0.25d * d4 * d7), 1.0d);
            k39Var4.J = Math.min((Math.abs(k39Var4.G) * 0.5d) + (d4 * 0.4d * d7) + 1.0d, 1.5d);
            if (k39Var4.K) {
                double d64 = k39Var4.g;
                double d65 = k39Var4.h;
                double d66 = (d65 * d65) + (d64 * d64);
                double d67 = k39Var4.i;
                if (Math.sqrt((d67 * d67) + d66) < 3.0d) {
                    double d68 = k39Var4.j;
                    double d69 = k39Var4.k;
                    double d70 = (d69 * d69) + (d68 * d68);
                    double d71 = k39Var4.l;
                    if (Math.sqrt((d71 * d71) + d70) < 30.0d) {
                        k39Var4.K = i;
                    }
                }
            }
            double d72 = q66Var.b;
            double d73 = l39Var.d;
            k39Var4.E = ((d4 * 0.02d * d7) + (0.12d * d63) + 1.0d) * Math.max(k39Var4.L, 0.0d) * ((min4 * 1.0d) + 1.0d) * q66Var.e * d73 * l39Var.j * (((1.0d - min4) * (d46 / (d72 * d73)) * 0.32d) + 1.0d);
            i9 = i3 + 1;
            d59Var2 = d59Var;
            hashMap3 = hashMap4;
            min = d42;
            i = 0;
            d3 = 0.0d;
            d5 = 1.0d;
        }
        double d74 = min;
        for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
            k39 k39Var5 = (k39) arrayList2.get(size4);
            if (k39Var5.N && k39Var5.L < 0.02d) {
                arrayList2.remove(size4);
            }
        }
        if (d74 <= 0.0d) {
            d10 = d29;
            d11 = d74;
        } else {
            HashMap hashMap5 = l39Var.v;
            hashMap5.clear();
            int i10 = 0;
            while (i10 < arrayList2.size()) {
                k39 k39Var6 = (k39) arrayList2.get(i10);
                if (!k39Var6.K || k39Var6.F) {
                    hashMap = hashMap5;
                    i2 = i10;
                    d12 = d29;
                    d13 = d74;
                } else {
                    int i11 = 0;
                    while (i11 < arrayList2.size()) {
                        k39 k39Var7 = (k39) arrayList2.get(i11);
                        if (k39Var7 != k39Var6 && !k39Var7.F) {
                            double d75 = k39Var6.E + k39Var7.E + 4.0d;
                            double min5 = 1.0d - Math.min(Math.abs(k39Var6.C - k39Var7.C) / (d75 * 1.5d), 1.0d);
                            if (min5 > 0.0d) {
                                double d76 = k39Var7.A - k39Var6.A;
                                double d77 = k39Var7.B - k39Var6.B;
                                double hypot2 = Math.hypot(d76, d77);
                                if (hypot2 < d9) {
                                    hypot2 = d9;
                                    d76 = 1.0d;
                                    d77 = 0.0d;
                                }
                                double d78 = d75 - hypot2;
                                if (d78 > 0.0d) {
                                    double d79 = d76 / hypot2;
                                    double d80 = d77 / hypot2;
                                    k39 k39Var8 = k39Var6;
                                    double min6 = ((d78 * 260.0d) - (Math.min(((k39Var7.k - k39Var6.k) * d80) + ((k39Var7.j - k39Var6.j) * d79), 0.0d) * 40.0d)) * min5;
                                    double d81 = -d79;
                                    d14 = d29;
                                    double d82 = -d80;
                                    d15 = d74;
                                    e(k39Var8, d81 * min6 * 0.5d, d82 * min6 * 0.5d, d15);
                                    e(k39Var7, d79 * min6 * 0.5d, d80 * min6 * 0.5d, d15);
                                    double min7 = Math.min(d78 / Math.max(Math.min(k39Var8.E, k39Var7.E), 1.0d), 0.3d);
                                    a(k39Var8, d79 * min7, d80 * min7);
                                    k39Var = k39Var8;
                                    l39Var = this;
                                    l39Var.a(k39Var7, d81 * min7, d82 * min7);
                                    i11++;
                                    d74 = d15;
                                    k39Var6 = k39Var;
                                    d29 = d14;
                                }
                            }
                        }
                        k39Var = k39Var6;
                        d14 = d29;
                        d15 = d74;
                        i11++;
                        d74 = d15;
                        k39Var6 = k39Var;
                        d29 = d14;
                    }
                    k39 k39Var9 = k39Var6;
                    d12 = d29;
                    d13 = d74;
                    if (Math.abs(k39Var9.C) >= l39Var.c) {
                        hashMap = hashMap5;
                        i2 = i10;
                    } else {
                        double d83 = k39Var9.A - l39Var.a;
                        double d84 = k39Var9.B - l39Var.b;
                        hashMap = hashMap5;
                        i2 = i10;
                        double max2 = Math.max(Math.hypot(d83, d84), d9);
                        double d85 = ((k39Var9.E * 0.7d) + l39Var.c) - max2;
                        if (d85 > 0.0d) {
                            double d86 = d83 / max2;
                            double d87 = d84 / max2;
                            double min8 = (d85 * 260.0d) - (Math.min((k39Var9.k * d87) + (k39Var9.j * d86), 0.0d) * 40.0d);
                            e(k39Var9, d86 * min8, d87 * min8, d13);
                        }
                    }
                }
                i10 = i2 + 1;
                l39Var = this;
                d74 = d13;
                hashMap5 = hashMap;
                d29 = d12;
                d9 = 0.01d;
            }
            HashMap hashMap6 = hashMap5;
            d10 = d29;
            d11 = d74;
            double exp = 1.0d - Math.exp(d34);
            int size5 = arrayList2.size();
            int i12 = 0;
            while (i12 < size5) {
                Object obj3 = arrayList2.get(i12);
                i12++;
                k39 k39Var10 = (k39) obj3;
                double[] dArr2 = (double[]) hashMap6.get(k39Var10);
                double d88 = k39Var10.y;
                k39Var10.y = (((dArr2 == null ? 0.0d : dArr2[0]) - d88) * exp) + d88;
                double d89 = k39Var10.z;
                k39Var10.z = (((dArr2 == null ? 0.0d : dArr2[1]) - d89) * exp) + d89;
            }
        }
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            k39 k39Var11 = (k39) arrayList2.get(i13);
            if (k39Var11.x && d11 > 0.0d) {
                double exp2 = 1.0d - Math.exp(d10 / 0.05d);
                double d90 = k39Var11.t;
                k39Var11.t = ((((k39Var11.A - k39Var11.v) / d11) - d90) * exp2) + d90;
                double d91 = k39Var11.u;
                k39Var11.u = ((((k39Var11.B - k39Var11.w) / d11) - d91) * exp2) + d91;
            }
            k39Var11.v = k39Var11.A;
            k39Var11.w = k39Var11.B;
            k39Var11.x = true;
            double d92 = (-k39Var11.t) * 0.03d;
            double d93 = (-k39Var11.u) * 0.03d;
            if (k39Var11.F) {
                double hypot3 = Math.hypot(k39Var11.g, k39Var11.h);
                if (hypot3 > 1.0d) {
                    double min9 = Math.min(hypot3 / 220.0d, 1.0d) * k39Var11.E * 0.4d;
                    d92 -= (k39Var11.g / hypot3) * min9;
                    d93 -= (k39Var11.h / hypot3) * min9;
                }
            }
            double b5 = z ? b(170.0d) : 9.0d;
            double d94 = k39Var11.r;
            double d95 = d92;
            double d96 = k39Var11.p;
            double d97 = ((((d95 - d96) * 170.0d) - (b5 * d94)) * d11) + d94;
            k39Var11.r = d97;
            double d98 = k39Var11.s;
            double d99 = k39Var11.q;
            double d100 = ((((d93 - d99) * 170.0d) - (b5 * d98)) * d11) + d98;
            k39Var11.s = d100;
            k39Var11.p = (d97 * d11) + d96;
            k39Var11.q = (d100 * d11) + d99;
            if (Double.isNaN(k39Var11.o)) {
                d16 = 0.0d;
            } else {
                double d101 = d2 - k39Var11.o;
                d16 = Math.sin(16.0d * d101) * Math.exp((-6.0d) * d101);
                if (d101 > 1.5d) {
                    k39Var11.o = Double.NaN;
                }
            }
            k39Var11.D = k39Var11.E * ((d16 * 0.1d) + 1.0d);
        }
    }

    public final void i(q66 q66Var, double d, double[] dArr) {
        double[] dArr2 = this.t;
        f(q66Var, d + 0.001d, dArr2);
        double d2 = dArr2[0];
        double d3 = dArr2[1];
        f(q66Var, d - 0.001d, dArr2);
        dArr[0] = (d2 - dArr2[0]) / 0.002d;
        dArr[1] = (d3 - dArr2[1]) / 0.002d;
    }
}
