package defpackage;
public abstract class rw7 {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', ' ', '$', '%', '*', '+', '-', '.', '/', ':'};

    public static void a(pl0 pl0Var, StringBuilder sb, int i, boolean z) {
        while (i > 1) {
            if (pl0Var.a() >= 11) {
                int d = pl0Var.d(11);
                sb.append(f(d / 45));
                sb.append(f(d % 45));
                i -= 2;
            } else {
                throw ft4.a();
            }
        }
        if (i == 1) {
            if (pl0Var.a() >= 6) {
                sb.append(f(pl0Var.d(6)));
            } else {
                throw ft4.a();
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

    public static void b(defpackage.pl0 r24, java.lang.StringBuilder r25, int r26, defpackage.zl1 r27, java.util.ArrayList r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rw7.b(pl0, java.lang.StringBuilder, int, zl1, java.util.ArrayList):void");
    }

    public static void c(pl0 pl0Var, StringBuilder sb, int i) {
        int i2;
        if (gnb.c != null) {
            if (i * 13 <= pl0Var.a()) {
                byte[] bArr = new byte[i << 1];
                int i3 = 0;
                while (i > 0) {
                    int d = pl0Var.d(13);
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
                        throw ft4.a();
                    }
                }
                sb.append(new String(bArr, gnb.c));
                return;
            }
            throw ft4.a();
        }
        throw ft4.a();
    }

    public static void d(pl0 pl0Var, StringBuilder sb, int i) {
        int i2;
        if (gnb.b != null) {
            if (i * 13 <= pl0Var.a()) {
                byte[] bArr = new byte[i << 1];
                int i3 = 0;
                while (i > 0) {
                    int d = pl0Var.d(13);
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
                        throw ft4.a();
                    }
                }
                sb.append(new String(bArr, gnb.b));
                return;
            }
            throw ft4.a();
        }
        throw ft4.a();
    }

    public static void e(pl0 pl0Var, StringBuilder sb, int i) {
        while (i >= 3) {
            if (pl0Var.a() >= 10) {
                int d = pl0Var.d(10);
                if (d < 1000) {
                    sb.append(f(d / 100));
                    sb.append(f((d / 10) % 10));
                    sb.append(f(d % 10));
                    i -= 3;
                } else {
                    throw ft4.a();
                }
            } else {
                throw ft4.a();
            }
        }
        if (i == 2) {
            if (pl0Var.a() >= 7) {
                int d2 = pl0Var.d(7);
                if (d2 < 100) {
                    sb.append(f(d2 / 10));
                    sb.append(f(d2 % 10));
                    return;
                }
                throw ft4.a();
            }
            throw ft4.a();
        } else if (i == 1) {
            if (pl0Var.a() >= 4) {
                int d3 = pl0Var.d(4);
                if (d3 < 10) {
                    sb.append(f(d3));
                    return;
                }
                throw ft4.a();
            }
            throw ft4.a();
        }
    }

    public static char f(int i) {
        if (i < 45) {
            return a[i];
        }
        throw ft4.a();
    }
}
