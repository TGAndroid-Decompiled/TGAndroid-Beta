package defpackage;

import java.util.Locale;
public final class od0 {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    public od0(int i, int i2, int i3, int i4, String str) {
        this.a = i;
        this.e = str;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static String a(int i, int i2, int i3, boolean z) {
        String str;
        StringBuilder l = ayb.l(i, "av01.", ".");
        Object[] objArr = {Integer.valueOf(i2)};
        String str2 = ghe.a;
        Locale locale = Locale.US;
        l.append(String.format(locale, "%02d", objArr));
        if (z) {
            str = "H";
        } else {
            str = "M";
        }
        l.append(str);
        l.append(".");
        l.append(String.format(locale, "%02d", Integer.valueOf(i3)));
        return l.toString();
    }

    public static od0 b(byte[] bArr) {
        int i;
        int f;
        int f2;
        int i2;
        int i3;
        try {
            xg1 xg1Var = new xg1(bArr.length, bArr);
            xg1Var.m();
            int f3 = xg1Var.f(7);
            if (f3 != 1) {
                rmf.g("Av1Config", "Unsupported av1C version: " + f3);
                return null;
            }
            int f4 = xg1Var.f(3);
            int f5 = xg1Var.f(5);
            boolean e = xg1Var.e();
            boolean e2 = xg1Var.e();
            boolean e3 = xg1Var.e();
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
            xg1Var.n(13);
            String a = a(f4, f5, i, e);
            if (xg1Var.b() <= 0) {
                return new od0(i, a);
            }
            xg1Var.m();
            int f6 = xg1Var.f(4);
            if (f6 != 1) {
                rmf.f("Av1Config", "Unsupported obu_type: " + f6);
                return new od0(i, a);
            } else if (xg1Var.e()) {
                rmf.f("Av1Config", "Unsupported obu_extension_flag");
                return new od0(i, a);
            } else {
                boolean e4 = xg1Var.e();
                xg1Var.m();
                if (e4 && xg1Var.f(8) > 127) {
                    rmf.f("Av1Config", "Excessive obu_size");
                    return new od0(i, a);
                }
                int f7 = xg1Var.f(3);
                xg1Var.m();
                if (xg1Var.e()) {
                    rmf.f("Av1Config", "Unsupported reduced_still_picture_header");
                    return new od0(i, a);
                } else if (xg1Var.e()) {
                    rmf.f("Av1Config", "Unsupported timing_info_present_flag");
                    return new od0(i, a);
                } else if (xg1Var.e()) {
                    rmf.f("Av1Config", "Unsupported initial_display_delay_present_flag");
                    return new od0(i, a);
                } else {
                    int f8 = xg1Var.f(5);
                    boolean z = false;
                    for (int i4 = 0; i4 <= f8; i4++) {
                        xg1Var.n(12);
                        if (xg1Var.f(5) > 7) {
                            xg1Var.m();
                        }
                    }
                    int f9 = xg1Var.f(4);
                    int f10 = xg1Var.f(4);
                    xg1Var.n(f9 + 1);
                    xg1Var.n(f10 + 1);
                    if (xg1Var.e()) {
                        xg1Var.n(7);
                    }
                    xg1Var.n(7);
                    boolean e5 = xg1Var.e();
                    if (e5) {
                        xg1Var.n(2);
                    }
                    if (xg1Var.e()) {
                        f = 2;
                    } else {
                        f = xg1Var.f(1);
                    }
                    if (f > 0 && !xg1Var.e()) {
                        xg1Var.n(1);
                    }
                    if (e5) {
                        xg1Var.n(3);
                    }
                    xg1Var.n(3);
                    boolean e6 = xg1Var.e();
                    if (f7 == 2 && e6) {
                        xg1Var.m();
                    }
                    if (f7 != 1 && xg1Var.e()) {
                        z = true;
                    }
                    if (!xg1Var.e()) {
                        return new od0(i, a);
                    }
                    int f11 = xg1Var.f(8);
                    int f12 = xg1Var.f(8);
                    int f13 = xg1Var.f(8);
                    if (!z && f11 == 1 && f12 == 13 && f13 == 0) {
                        f2 = 1;
                    } else {
                        f2 = xg1Var.f(1);
                    }
                    int i5 = lq2.i(f11);
                    if (f2 == 1) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    return new od0(i, i5, i2, lq2.j(f12), a);
                }
            }
        } catch (RuntimeException e7) {
            throw we8.a("Error parsing AV1 config", e7);
        }
    }

    public od0(int i, String str) {
        this(i, -1, -1, -1, str);
    }
}
