package defpackage;

import java.util.Locale;
public final class qd0 {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    public qd0(int i, int i2, int i3, int i4, String str) {
        this.a = i;
        this.e = str;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static String a(int i, int i2, int i3, boolean z) {
        String str;
        StringBuilder k = xyb.k(i, "av01.", ".");
        Object[] objArr = {Integer.valueOf(i2)};
        String str2 = ayc.a;
        Locale locale = Locale.US;
        k.append(String.format(locale, "%02d", objArr));
        if (z) {
            str = "H";
        } else {
            str = "M";
        }
        k.append(str);
        k.append(".");
        k.append(String.format(locale, "%02d", Integer.valueOf(i3)));
        return k.toString();
    }

    public static qd0 b(byte[] bArr) {
        int i;
        int f;
        int f2;
        int i2;
        int i3;
        try {
            dh1 dh1Var = new dh1(bArr.length, bArr);
            dh1Var.m();
            int f3 = dh1Var.f(7);
            if (f3 != 1) {
                j3e.g("Av1Config", "Unsupported av1C version: " + f3);
                return null;
            }
            int f4 = dh1Var.f(3);
            int f5 = dh1Var.f(5);
            boolean e = dh1Var.e();
            boolean e2 = dh1Var.e();
            boolean e3 = dh1Var.e();
            if (e2) {
                if (e3) {
                    i3 = 12;
                } else {
                    i3 = 10;
                }
                i = i3;
            } else {
                i = 8;
            }
            dh1Var.n(13);
            String a = a(f4, f5, i, e);
            if (dh1Var.b() <= 0) {
                return new qd0(i, a);
            }
            dh1Var.m();
            int f6 = dh1Var.f(4);
            if (f6 != 1) {
                j3e.f("Av1Config", "Unsupported obu_type: " + f6);
                return new qd0(i, a);
            } else if (dh1Var.e()) {
                j3e.f("Av1Config", "Unsupported obu_extension_flag");
                return new qd0(i, a);
            } else {
                boolean e4 = dh1Var.e();
                dh1Var.m();
                if (e4 && dh1Var.f(8) > 127) {
                    j3e.f("Av1Config", "Excessive obu_size");
                    return new qd0(i, a);
                }
                int f7 = dh1Var.f(3);
                dh1Var.m();
                if (dh1Var.e()) {
                    j3e.f("Av1Config", "Unsupported reduced_still_picture_header");
                    return new qd0(i, a);
                } else if (dh1Var.e()) {
                    j3e.f("Av1Config", "Unsupported timing_info_present_flag");
                    return new qd0(i, a);
                } else if (dh1Var.e()) {
                    j3e.f("Av1Config", "Unsupported initial_display_delay_present_flag");
                    return new qd0(i, a);
                } else {
                    int f8 = dh1Var.f(5);
                    boolean z = false;
                    for (int i4 = 0; i4 <= f8; i4++) {
                        dh1Var.n(12);
                        if (dh1Var.f(5) > 7) {
                            dh1Var.m();
                        }
                    }
                    int f9 = dh1Var.f(4);
                    int f10 = dh1Var.f(4);
                    dh1Var.n(f9 + 1);
                    dh1Var.n(f10 + 1);
                    if (dh1Var.e()) {
                        dh1Var.n(7);
                    }
                    dh1Var.n(7);
                    boolean e5 = dh1Var.e();
                    if (e5) {
                        dh1Var.n(2);
                    }
                    if (dh1Var.e()) {
                        f = 2;
                    } else {
                        f = dh1Var.f(1);
                    }
                    if (f > 0 && !dh1Var.e()) {
                        dh1Var.n(1);
                    }
                    if (e5) {
                        dh1Var.n(3);
                    }
                    dh1Var.n(3);
                    boolean e6 = dh1Var.e();
                    if (f7 == 2 && e6) {
                        dh1Var.m();
                    }
                    if (f7 != 1 && dh1Var.e()) {
                        z = true;
                    }
                    if (!dh1Var.e()) {
                        return new qd0(i, a);
                    }
                    int f11 = dh1Var.f(8);
                    int f12 = dh1Var.f(8);
                    int f13 = dh1Var.f(8);
                    if (!z && f11 == 1 && f12 == 13 && f13 == 0) {
                        f2 = 1;
                    } else {
                        f2 = dh1Var.f(1);
                    }
                    int i5 = tq2.i(f11);
                    if (f2 == 1) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    return new qd0(i, i5, i2, tq2.j(f12), a);
                }
            }
        } catch (RuntimeException e7) {
            throw bf8.a("Error parsing AV1 config", e7);
        }
    }

    public qd0(int i, String str) {
        this(i, -1, -1, -1, str);
    }
}
