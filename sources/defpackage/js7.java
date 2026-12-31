package defpackage;
public abstract class js7 {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', ' ', '$', '%', '*', '+', '-', '.', '/', ':'};

    public static void a(jl0 jl0Var, StringBuilder sb, int i, boolean z) {
        while (i > 1) {
            if (jl0Var.a() >= 11) {
                int d = jl0Var.d(11);
                sb.append(f(d / 45));
                sb.append(f(d % 45));
                i -= 2;
            } else {
                throw rq4.a();
            }
        }
        if (i == 1) {
            if (jl0Var.a() >= 6) {
                sb.append(f(jl0Var.d(6)));
            } else {
                throw rq4.a();
            }
        }
        if (z) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i2 = length + 1;
                        if (sb.charAt(i2) == '%') {
                            sb.deleteCharAt(i2);
                        }
                    }
                    sb.setCharAt(length, (char) 29);
                }
            }
        }
    }

    public static void b(defpackage.jl0 r24, java.lang.StringBuilder r25, int r26, defpackage.gl1 r27, java.util.ArrayList r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.js7.b(jl0, java.lang.StringBuilder, int, gl1, java.util.ArrayList):void");
    }

    public static void c(jl0 jl0Var, StringBuilder sb, int i) {
        int i2;
        if (xfb.c != null) {
            if (i * 13 <= jl0Var.a()) {
                byte[] bArr = new byte[i << 1];
                int i3 = 0;
                while (i > 0) {
                    int d = jl0Var.d(13);
                    int i4 = d / 96;
                    int i5 = d % 96;
                    if (i4 <= 84 && i5 <= 93) {
                        if (i4 < 10) {
                            i2 = 161;
                        } else {
                            i2 = 166;
                        }
                        bArr[i3] = (byte) (i4 + i2);
                        bArr[i3 + 1] = (byte) (i5 + 161);
                        i3 += 2;
                        i--;
                    } else {
                        throw rq4.a();
                    }
                }
                sb.append(new String(bArr, xfb.c));
                return;
            }
            throw rq4.a();
        }
        throw rq4.a();
    }

    public static void d(jl0 jl0Var, StringBuilder sb, int i) {
        int i2;
        if (xfb.b != null) {
            if (i * 13 <= jl0Var.a()) {
                byte[] bArr = new byte[i << 1];
                int i3 = 0;
                while (i > 0) {
                    int d = jl0Var.d(13);
                    int i4 = d / 192;
                    int i5 = (d % 192) + 64;
                    if (i5 != 127 && i5 <= 252) {
                        if (i4 < 31) {
                            i2 = 129;
                        } else {
                            i2 = 193;
                        }
                        bArr[i3] = (byte) (i4 + i2);
                        bArr[i3 + 1] = (byte) i5;
                        i3 += 2;
                        i--;
                    } else {
                        throw rq4.a();
                    }
                }
                sb.append(new String(bArr, xfb.b));
                return;
            }
            throw rq4.a();
        }
        throw rq4.a();
    }

    public static void e(jl0 jl0Var, StringBuilder sb, int i) {
        while (i >= 3) {
            if (jl0Var.a() >= 10) {
                int d = jl0Var.d(10);
                if (d < 1000) {
                    sb.append(f(d / 100));
                    sb.append(f((d / 10) % 10));
                    sb.append(f(d % 10));
                    i -= 3;
                } else {
                    throw rq4.a();
                }
            } else {
                throw rq4.a();
            }
        }
        if (i == 2) {
            if (jl0Var.a() >= 7) {
                int d2 = jl0Var.d(7);
                if (d2 < 100) {
                    sb.append(f(d2 / 10));
                    sb.append(f(d2 % 10));
                    return;
                }
                throw rq4.a();
            }
            throw rq4.a();
        } else if (i == 1) {
            if (jl0Var.a() >= 4) {
                int d3 = jl0Var.d(4);
                if (d3 < 10) {
                    sb.append(f(d3));
                    return;
                }
                throw rq4.a();
            }
            throw rq4.a();
        }
    }

    public static char f(int i) {
        if (i < 45) {
            return a[i];
        }
        throw rq4.a();
    }
}
