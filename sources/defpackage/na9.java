package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
public final class na9 {
    public static final lc6[] y = {new lc6(96.0d, 30.0d, 14.0d, 30.0d), new lc6(138.0d, 26.0d, -10.0d, 26.0d), new lc6(176.0d, 22.0d, 6.0d, 22.0d)};
    public double a;
    public double b;
    public double e;
    public double k;
    public double l;
    public ma9 o;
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

    public final void a(ma9 ma9Var, double d, double d2) {
        HashMap hashMap = this.v;
        double[] dArr = (double[]) hashMap.get(ma9Var);
        if (dArr == null) {
            dArr = new double[2];
            hashMap.put(ma9Var, dArr);
        }
        dArr[0] = dArr[0] + d;
        dArr[1] = dArr[1] + d2;
    }

    public final ma9 c(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.m;
            if (i < arrayList.size()) {
                if (((ma9) arrayList.get(i)).a == j) {
                    return (ma9) arrayList.get(i);
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final double d(lc6 lc6Var, double d, double d2) {
        double d3 = 1.5707963267948966d;
        double d4 = Double.MAX_VALUE;
        for (int i = 0; i <= 72; i++) {
            double d5 = (((i * 0.84d) / 72.0d) + 0.08d) * 3.141592653589793d;
            double[] dArr = this.t;
            f(lc6Var, d5, dArr);
            double hypot = Math.hypot(dArr[0] - d, dArr[1] - d2);
            if (hypot < d4) {
                d4 = hypot;
                d3 = d5;
            }
        }
        return d3;
    }

    public final void e(ma9 ma9Var, double d, double d2, double d3) {
        lc6 lc6Var = ma9Var.c;
        double d4 = ma9Var.e;
        double[] dArr = this.x;
        i(lc6Var, d4, dArr);
        double max = Math.max(Math.hypot(dArr[0], dArr[1]), 1.0d);
        double d5 = dArr[0] / max;
        double d6 = dArr[1] / max;
        double d7 = (d2 * d6) + (d * d5);
        ma9Var.f = ((d7 / max) * 0.5d * d3) + ma9Var.f;
        ma9Var.j = ((d - ((d5 * d7) * 0.5d)) * d3) + ma9Var.j;
        ma9Var.k = ((d2 - ((d6 * d7) * 0.5d)) * d3) + ma9Var.k;
    }

    public final void f(lc6 lc6Var, double d, double[] dArr) {
        double d2 = lc6Var.b * this.d;
        double cos = Math.cos(d) * d2;
        double d3 = lc6Var.c;
        double sin = Math.sin(d3) * Math.sin(d) * d2;
        double cos2 = Math.cos(d3) * Math.sin(d) * d2;
        double d4 = this.a;
        double d5 = lc6Var.d;
        dArr[0] = g19.d(d5, cos, d4) - (Math.sin(d5) * sin);
        dArr[1] = g19.d(d5, sin, (Math.sin(d5) * cos) + this.b);
        dArr[2] = cos2;
    }

    public final void h(double d, double d2, boolean z, gc9 gc9Var) {
        int i;
        double d3;
        int max;
        double max2;
        double d4;
        double d5;
        double d6;
        double d7;
        double d8;
        double d9;
        double d10;
        double d11;
        double d12;
        double d13;
        double d14;
        HashMap hashMap;
        int i2;
        double d15;
        double d16;
        ma9 ma9Var;
        double d17;
        double d18;
        double d19;
        double d20;
        boolean z2;
        HashMap hashMap2;
        int i3;
        double d21;
        double d22;
        double d23;
        double d24;
        double d25;
        double d26;
        double d27;
        double d28;
        double d29;
        double d30;
        double d31;
        double doubleValue;
        int i4;
        na9 na9Var = this;
        gc9 gc9Var2 = gc9Var;
        double d32 = 0.0d;
        double min = Math.min(Math.max(d, 0.0d), 0.03333333333333333d);
        HashMap hashMap3 = na9Var.u;
        hashMap3.clear();
        ArrayList arrayList = na9Var.w;
        arrayList.clear();
        ArrayList arrayList2 = na9Var.m;
        int size = arrayList2.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList2.get(i5);
            i5++;
            ma9 ma9Var2 = (ma9) obj;
            if (!ma9Var2.N) {
                arrayList.add(ma9Var2);
            }
        }
        int size2 = arrayList.size();
        if (size2 <= 1) {
            d3 = 0.0d;
            i = 0;
        } else {
            double d33 = 6.283185307179586d / size2;
            Collections.sort(arrayList, new sv7((byte) 14));
            double d34 = 0.0d;
            double d35 = 0.0d;
            i = 0;
            int i6 = 0;
            while (i6 < size2) {
                double d36 = d33;
                double d37 = i6 * d36;
                double cos = Math.cos(((ma9) arrayList.get(i6)).e - d37) + d34;
                d32 += Math.sin(((ma9) arrayList.get(i6)).e - d37);
                i6++;
                d33 = d36;
                d35 = d35;
                d34 = cos;
            }
            d3 = d35;
            double d38 = d33;
            double atan2 = Math.atan2(d32, d34);
            for (int i7 = 0; i7 < size2; i7++) {
                ma9 ma9Var3 = (ma9) arrayList.get(i7);
                hashMap3.put(ma9Var3, Double.valueOf(j((ma9Var3.e - atan2) - (i7 * d38)) * na9Var.i));
            }
        }
        int size3 = arrayList2.size();
        int i8 = i;
        int i9 = i8;
        while (i9 < size3) {
            Object obj2 = arrayList2.get(i9);
            i9++;
            if (!((ma9) obj2).N) {
                i8++;
            }
        }
        double d39 = na9Var.j;
        if (Math.max(i8, 1) <= 3) {
            max2 = 1.0d;
        } else {
            max2 = Math.max(0.5d, 0.92d - ((max - 4) * 0.06d));
        }
        double d40 = -min;
        double d41 = d40 / 0.4d;
        na9Var.j = ((1.0d - Math.exp(d41)) * (max2 - na9Var.j)) + d39;
        if (gc9Var2 != null) {
            d4 = gc9Var2.t;
        } else {
            d4 = d3;
        }
        if (d4 > d3) {
            ec9 ec9Var = gc9Var2.u;
            d7 = ec9Var.a;
            d6 = 1.0d;
            d8 = ec9Var.b;
            d5 = d4;
            d9 = ec9Var.c;
        } else {
            d5 = d4;
            d6 = 1.0d;
            d7 = d3;
            d8 = d7;
            d9 = d8;
        }
        double d42 = na9Var.k;
        na9Var.k = ((d6 - Math.exp(d41)) * (((((na9Var.i * na9Var.h) * d5) * 0.35d) * d9) - d42)) + d42;
        double d43 = na9Var.l;
        double d44 = d40 / 0.08d;
        na9Var.l = d43 + ((d6 - Math.exp(d44)) * ((d7 * d5) - d43));
        int i10 = i;
        while (true) {
            double d45 = 9.0d;
            d10 = 0.01d;
            if (i10 >= arrayList2.size()) {
                break;
            }
            ma9 ma9Var4 = (ma9) arrayList2.get(i10);
            if (ma9Var4 == na9Var.o) {
                z2 = 1;
            } else {
                z2 = i;
            }
            ma9Var4.F = z2;
            lc6 lc6Var = ma9Var4.c;
            if (z2 == 0) {
                if (na9Var.n != 1) {
                    Double d46 = (Double) hashMap3.get(ma9Var4);
                    if (d46 == null) {
                        doubleValue = d3;
                    } else {
                        doubleValue = d46.doubleValue();
                    }
                    hashMap2 = hashMap3;
                    i3 = i10;
                    double min2 = Math.min(Math.max(doubleValue * (-0.6d), -0.55d), 0.55d);
                    double d47 = na9Var.h;
                    double d48 = na9Var.i * d47;
                    if (d47 > d3) {
                        i4 = 1;
                    } else {
                        i4 = i;
                    }
                    double d49 = ((i4 * min2) + d6) * d48;
                    double d50 = ma9Var4.f;
                    ma9Var4.f = ((d6 - Math.exp(d40 / 0.9d)) * (d49 - d50)) + d50;
                } else {
                    hashMap2 = hashMap3;
                    i3 = i10;
                }
                double min3 = Math.min(Math.max(ma9Var4.f, -8.0d), 8.0d);
                ma9Var4.f = min3;
                ma9Var4.e = ((min3 + na9Var.k) * min) + ma9Var4.e;
            } else {
                hashMap2 = hashMap3;
                i3 = i10;
            }
            double d51 = ma9Var4.n;
            double d52 = ((ma9Var4.F ? 1.0d : 0.0d) - ma9Var4.m) * 200.0d;
            if (z) {
                d21 = b(200.0d);
            } else {
                d21 = 15.0d;
            }
            double d53 = ((d52 - (d21 * ma9Var4.n)) * min) + d51;
            ma9Var4.n = d53;
            ma9Var4.m = (d53 * min) + ma9Var4.m;
            double d54 = ma9Var4.M;
            boolean z3 = ma9Var4.N;
            double d55 = ((!z3 ? 1 : 0) - ma9Var4.L) * 160.0d;
            if (z) {
                d22 = b(160.0d);
            } else if (z3) {
                d22 = 14.0d;
            } else {
                d22 = 9.5d;
            }
            double d56 = ((d55 - (d22 * ma9Var4.M)) * min) + d54;
            ma9Var4.M = d56;
            double d57 = (d56 * min) + ma9Var4.L;
            ma9Var4.L = d57;
            if (ma9Var4.N) {
                d23 = d3;
                ma9Var4.L = Math.max(d57, d23);
            } else {
                d23 = d3;
            }
            double d58 = min;
            HashMap hashMap4 = hashMap2;
            double min4 = Math.min(Math.max(ma9Var4.m, d23), d6);
            double d59 = ma9Var4.e;
            double[] dArr = na9Var.t;
            na9Var.f(lc6Var, d59, dArr);
            double d60 = dArr[i];
            double d61 = dArr[1];
            double d62 = dArr[2];
            if (ma9Var4.F) {
                double d63 = ma9Var4.E * 0.45d;
                d24 = d60;
                double hypot = Math.hypot(na9Var.q, na9Var.r);
                if (hypot > 0.01d) {
                    d31 = (hypot - (Math.tanh(hypot / 110.0d) * 55.0d)) / hypot;
                } else {
                    d31 = 0.0d;
                }
                double g = g(((na9Var.q * d31) + d24) - (34.0d * min4), 0.0d + d63, na9Var.f - d63);
                d26 = g(((na9Var.r * d31) + d61) - (46.0d * min4), na9Var.e + d63, na9Var.g - d63) - d61;
                d27 = g - d24;
                d25 = Math.max(0.0d, 40.0d - d62);
            } else {
                d24 = d60;
                d25 = 0.0d;
                d26 = 0.0d;
                d27 = 0.0d;
            }
            boolean z4 = ma9Var4.F;
            if (z4) {
                d28 = 260.0d;
            } else {
                d28 = 90.0d;
            }
            if (z4) {
                if (z) {
                    d45 = b(260.0d);
                } else {
                    d45 = 26.0d;
                }
            } else if (z) {
                d45 = b(90.0d);
            }
            double d64 = ma9Var4.j;
            double d65 = d25;
            double d66 = ma9Var4.g;
            double d67 = ((((d27 - d66) * d28) - (d64 * d45)) * d58) + d64;
            ma9Var4.j = d67;
            double d68 = ma9Var4.k;
            double d69 = ma9Var4.h;
            double d70 = ((((d26 - d69) * d28) - (d68 * d45)) * d58) + d68;
            ma9Var4.k = d70;
            double d71 = ma9Var4.l;
            double d72 = ma9Var4.i;
            double d73 = ((((d65 - d72) * d28) - (d45 * d71)) * d58) + d71;
            ma9Var4.l = d73;
            double d74 = (d67 * d58) + d66;
            ma9Var4.g = d74;
            double d75 = (d70 * d58) + d69;
            ma9Var4.h = d75;
            double d76 = (d73 * d58) + d72;
            ma9Var4.i = d76;
            ma9Var4.A = d24 + d74;
            ma9Var4.B = d61 + d75;
            ma9Var4.C = d62 + d76;
            if (!ma9Var4.F && d5 > 0.001d) {
                d29 = gc9Var2.b(Math.hypot(d24 - na9Var.a, d61 - na9Var.b) / 650.0d);
            } else {
                d29 = 0.0d;
            }
            double d77 = 170 - (ma9Var4.d * 35);
            double d78 = d29;
            double d79 = ma9Var4.H;
            double d80 = (na9Var.l - ma9Var4.G) * d77;
            if (z) {
                d30 = b(d77);
            } else {
                d30 = 12.0d;
            }
            double d81 = ((d80 - (d30 * ma9Var4.H)) * d58) + d79;
            ma9Var4.H = d81;
            ma9Var4.G = (d81 * d58) + ma9Var4.G;
            ma9Var4.I = Math.min((na9Var.l * 0.55d) + (0.25d * d5 * d8), 1.0d);
            ma9Var4.J = Math.min((Math.abs(ma9Var4.G) * 0.5d) + (d5 * 0.4d * d8) + 1.0d, 1.5d);
            if (ma9Var4.K) {
                double d82 = ma9Var4.g;
                double d83 = ma9Var4.h;
                double d84 = (d83 * d83) + (d82 * d82);
                double d85 = ma9Var4.i;
                if (Math.sqrt((d85 * d85) + d84) < 3.0d) {
                    double d86 = ma9Var4.j;
                    double d87 = ma9Var4.k;
                    double d88 = (d87 * d87) + (d86 * d86);
                    double d89 = ma9Var4.l;
                    if (Math.sqrt((d89 * d89) + d88) < 30.0d) {
                        ma9Var4.K = i;
                    }
                }
            }
            double d90 = lc6Var.b;
            double d91 = na9Var.d;
            ma9Var4.E = ((d5 * 0.02d * d8) + (0.12d * d78) + 1.0d) * Math.max(ma9Var4.L, 0.0d) * ((min4 * 1.0d) + 1.0d) * lc6Var.e * d91 * na9Var.j * (((1.0d - min4) * (d62 / (d90 * d91)) * 0.32d) + 1.0d);
            i10 = i3 + 1;
            gc9Var2 = gc9Var;
            hashMap3 = hashMap4;
            min = d58;
            i = 0;
            d3 = 0.0d;
            d6 = 1.0d;
        }
        double d92 = min;
        for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
            ma9 ma9Var5 = (ma9) arrayList2.get(size4);
            if (ma9Var5.N && ma9Var5.L < 0.02d) {
                arrayList2.remove(size4);
            }
        }
        if (d92 <= 0.0d) {
            d11 = d40;
            d12 = d92;
        } else {
            HashMap hashMap5 = na9Var.v;
            hashMap5.clear();
            int i11 = 0;
            while (i11 < arrayList2.size()) {
                ma9 ma9Var6 = (ma9) arrayList2.get(i11);
                if (ma9Var6.K && !ma9Var6.F) {
                    int i12 = 0;
                    while (i12 < arrayList2.size()) {
                        ma9 ma9Var7 = (ma9) arrayList2.get(i12);
                        if (ma9Var7 != ma9Var6 && !ma9Var7.F) {
                            double d93 = ma9Var6.E + ma9Var7.E + 4.0d;
                            double min5 = 1.0d - Math.min(Math.abs(ma9Var6.C - ma9Var7.C) / (d93 * 1.5d), 1.0d);
                            if (min5 > 0.0d) {
                                double d94 = ma9Var7.A - ma9Var6.A;
                                double d95 = ma9Var7.B - ma9Var6.B;
                                double hypot2 = Math.hypot(d94, d95);
                                if (hypot2 < d10) {
                                    hypot2 = d10;
                                    d94 = 1.0d;
                                    d95 = 0.0d;
                                }
                                double d96 = d93 - hypot2;
                                if (d96 > 0.0d) {
                                    double d97 = d94 / hypot2;
                                    double d98 = d95 / hypot2;
                                    ma9 ma9Var8 = ma9Var6;
                                    double min6 = ((d96 * 260.0d) - (Math.min(((ma9Var7.k - ma9Var6.k) * d98) + ((ma9Var7.j - ma9Var6.j) * d97), 0.0d) * 40.0d)) * min5;
                                    double d99 = -d97;
                                    d17 = d40;
                                    double d100 = -d98;
                                    d18 = d92;
                                    e(ma9Var8, d99 * min6 * 0.5d, d100 * min6 * 0.5d, d18);
                                    e(ma9Var7, d97 * min6 * 0.5d, d98 * min6 * 0.5d, d18);
                                    double min7 = Math.min(d96 / Math.max(Math.min(ma9Var8.E, ma9Var7.E), 1.0d), 0.3d);
                                    a(ma9Var8, d97 * min7, d98 * min7);
                                    ma9Var = ma9Var8;
                                    na9Var = this;
                                    na9Var.a(ma9Var7, d99 * min7, d100 * min7);
                                    i12++;
                                    d92 = d18;
                                    ma9Var6 = ma9Var;
                                    d40 = d17;
                                }
                            }
                        }
                        ma9Var = ma9Var6;
                        d17 = d40;
                        d18 = d92;
                        i12++;
                        d92 = d18;
                        ma9Var6 = ma9Var;
                        d40 = d17;
                    }
                    ma9 ma9Var9 = ma9Var6;
                    d15 = d40;
                    d16 = d92;
                    if (Math.abs(ma9Var9.C) >= na9Var.c) {
                        hashMap = hashMap5;
                        i2 = i11;
                    } else {
                        double d101 = ma9Var9.A - na9Var.a;
                        double d102 = ma9Var9.B - na9Var.b;
                        hashMap = hashMap5;
                        i2 = i11;
                        double max3 = Math.max(Math.hypot(d101, d102), d10);
                        double d103 = ((ma9Var9.E * 0.7d) + na9Var.c) - max3;
                        if (d103 > 0.0d) {
                            double d104 = d101 / max3;
                            double d105 = d102 / max3;
                            double min8 = (d103 * 260.0d) - (Math.min((ma9Var9.k * d105) + (ma9Var9.j * d104), 0.0d) * 40.0d);
                            e(ma9Var9, d104 * min8, d105 * min8, d16);
                        }
                    }
                } else {
                    hashMap = hashMap5;
                    i2 = i11;
                    d15 = d40;
                    d16 = d92;
                }
                i11 = i2 + 1;
                na9Var = this;
                d92 = d16;
                hashMap5 = hashMap;
                d40 = d15;
                d10 = 0.01d;
            }
            HashMap hashMap6 = hashMap5;
            d11 = d40;
            d12 = d92;
            double exp = 1.0d - Math.exp(d44);
            int size5 = arrayList2.size();
            int i13 = 0;
            while (i13 < size5) {
                Object obj3 = arrayList2.get(i13);
                i13++;
                ma9 ma9Var10 = (ma9) obj3;
                double[] dArr2 = (double[]) hashMap6.get(ma9Var10);
                double d106 = ma9Var10.y;
                if (dArr2 == null) {
                    d13 = 0.0d;
                } else {
                    d13 = dArr2[0];
                }
                ma9Var10.y = ((d13 - d106) * exp) + d106;
                double d107 = ma9Var10.z;
                if (dArr2 == null) {
                    d14 = 0.0d;
                } else {
                    d14 = dArr2[1];
                }
                ma9Var10.z = ((d14 - d107) * exp) + d107;
            }
        }
        for (int i14 = 0; i14 < arrayList2.size(); i14++) {
            ma9 ma9Var11 = (ma9) arrayList2.get(i14);
            if (ma9Var11.x && d12 > 0.0d) {
                double exp2 = 1.0d - Math.exp(d11 / 0.05d);
                double d108 = ma9Var11.t;
                ma9Var11.t = ((((ma9Var11.A - ma9Var11.v) / d12) - d108) * exp2) + d108;
                double d109 = ma9Var11.u;
                ma9Var11.u = ((((ma9Var11.B - ma9Var11.w) / d12) - d109) * exp2) + d109;
            }
            ma9Var11.v = ma9Var11.A;
            ma9Var11.w = ma9Var11.B;
            ma9Var11.x = true;
            double d110 = (-ma9Var11.t) * 0.03d;
            double d111 = (-ma9Var11.u) * 0.03d;
            if (ma9Var11.F) {
                double hypot3 = Math.hypot(ma9Var11.g, ma9Var11.h);
                if (hypot3 > 1.0d) {
                    double min9 = Math.min(hypot3 / 220.0d, 1.0d) * ma9Var11.E * 0.4d;
                    d110 -= (ma9Var11.g / hypot3) * min9;
                    d111 -= (ma9Var11.h / hypot3) * min9;
                }
            }
            if (z) {
                d19 = b(170.0d);
            } else {
                d19 = 9.0d;
            }
            double d112 = ma9Var11.r;
            double d113 = d110;
            double d114 = ma9Var11.p;
            double d115 = ((((d113 - d114) * 170.0d) - (d19 * d112)) * d12) + d112;
            ma9Var11.r = d115;
            double d116 = ma9Var11.s;
            double d117 = ma9Var11.q;
            double d118 = ((((d111 - d117) * 170.0d) - (d19 * d116)) * d12) + d116;
            ma9Var11.s = d118;
            ma9Var11.p = (d115 * d12) + d114;
            ma9Var11.q = (d118 * d12) + d117;
            if (!Double.isNaN(ma9Var11.o)) {
                double d119 = d2 - ma9Var11.o;
                d20 = Math.sin(16.0d * d119) * Math.exp((-6.0d) * d119);
                if (d119 > 1.5d) {
                    ma9Var11.o = Double.NaN;
                }
            } else {
                d20 = 0.0d;
            }
            ma9Var11.D = ma9Var11.E * ((d20 * 0.1d) + 1.0d);
        }
    }

    public final void i(lc6 lc6Var, double d, double[] dArr) {
        double[] dArr2 = this.t;
        f(lc6Var, d + 0.001d, dArr2);
        double d2 = dArr2[0];
        double d3 = dArr2[1];
        f(lc6Var, d - 0.001d, dArr2);
        dArr[0] = (d2 - dArr2[0]) / 0.002d;
        dArr[1] = (d3 - dArr2[1]) / 0.002d;
    }
}
