package defpackage;

import java.util.Arrays;
public final class rq2 {
    public static final rq2 h = new rq2(1, 2, 3, null, -1, -1);
    public static final rq2 i = new rq2(1, 1, 2, null, -1, -1);
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public final int a;
    public final int b;
    public final int c;
    public final byte[] d;
    public final int e;
    public final int f;
    public int g;

    static {
        String str = swc.a;
        j = "0";
        k = "1";
        l = "2";
        m = "3";
        n = "4";
        o = "5";
    }

    public rq2(int i2, int i3, int i4, byte[] bArr, int i5, int i6) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = bArr;
        this.e = i5;
        this.f = i6;
    }

    public static String b(int i2) {
        if (i2 != -1) {
            if (i2 != 1) {
                if (i2 != 2) {
                    return bxb.i(i2, "Undefined color range ");
                }
                return "Limited range";
            }
            return "Full range";
        }
        return "Unset color range";
    }

    public static String c(int i2) {
        if (i2 != -1) {
            if (i2 != 6) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        return bxb.i(i2, "Undefined color space ");
                    }
                    return "BT601";
                }
                return "BT709";
            }
            return "BT2020";
        }
        return "Unset color space";
    }

    public static int d(int i2) {
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 6) {
                    if (i2 != 7) {
                        if (i2 != 10) {
                            return 1;
                        }
                        return 4;
                    }
                    return 18;
                }
                return 16;
            }
            return 13;
        }
        return 8;
    }

    public static String e(int i2) {
        if (i2 != -1) {
            if (i2 != 10) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 != 6) {
                                if (i2 != 7) {
                                    return bxb.i(i2, "Undefined color transfer ");
                                }
                                return "HLG";
                            }
                            return "ST2084 PQ";
                        }
                        return "SDR SMPTE 170M";
                    }
                    return "sRGB";
                }
                return "Linear";
            }
            return "Gamma 2.2";
        }
        return "Unset color transfer";
    }

    public static boolean g(rq2 rq2Var) {
        if (rq2Var == null) {
            return true;
        }
        int i2 = rq2Var.a;
        if (i2 == -1 || i2 == 1 || i2 == 2) {
            int i3 = rq2Var.b;
            if (i3 == -1 || i3 == 2) {
                int i4 = rq2Var.c;
                if ((i4 == -1 || i4 == 3) && rq2Var.d == null) {
                    int i5 = rq2Var.f;
                    if (i5 == -1 || i5 == 8) {
                        int i6 = rq2Var.e;
                        if (i6 == -1 || i6 == 8) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean h(rq2 rq2Var) {
        if (rq2Var != null) {
            int i2 = rq2Var.c;
            if (i2 == 7 || i2 == 6) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static int i(int i2) {
        if (i2 == 1) {
            return 1;
        }
        if (i2 == 9) {
            return 6;
        }
        if (i2 != 4 && i2 != 5 && i2 != 6 && i2 != 7) {
            return -1;
        }
        return 2;
    }

    public static int j(int i2) {
        if (i2 != 1) {
            if (i2 != 4) {
                if (i2 != 13) {
                    if (i2 == 16) {
                        return 6;
                    }
                    if (i2 == 18) {
                        return 7;
                    }
                    if (i2 != 6 && i2 != 7) {
                        return -1;
                    }
                    return 3;
                }
                return 2;
            }
            return 10;
        }
        return 3;
    }

    public final qq2 a() {
        ?? obj = new Object();
        obj.a = this.a;
        obj.b = this.b;
        obj.c = this.c;
        obj.e = this.d;
        obj.d = this.e;
        obj.f = this.f;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rq2.class == obj.getClass()) {
            rq2 rq2Var = (rq2) obj;
            if (this.a == rq2Var.a && this.b == rq2Var.b && this.c == rq2Var.c && Arrays.equals(this.d, rq2Var.d) && this.e == rq2Var.e && this.f == rq2Var.f) {
                return true;
            }
        }
        return false;
    }

    public final boolean f() {
        if (this.a != -1 && this.b != -1 && this.c != -1) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.g;
        if (i2 == 0) {
            int hashCode = ((((Arrays.hashCode(this.d) + ((((((527 + this.a) * 31) + this.b) * 31) + this.c) * 31)) * 31) + this.e) * 31) + this.f;
            this.g = hashCode;
            return hashCode;
        }
        return i2;
    }

    public final String toString() {
        boolean z;
        String str;
        StringBuilder sb = new StringBuilder("ColorInfo(");
        sb.append(c(this.a));
        sb.append(", ");
        sb.append(b(this.b));
        sb.append(", ");
        sb.append(e(this.c));
        sb.append(", ");
        if (this.d != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", ");
        String str2 = "NA";
        int i2 = this.e;
        if (i2 == -1) {
            str = "NA";
        } else {
            str = bs1.o(i2, "bit Luma");
        }
        sb.append(str);
        sb.append(", ");
        int i3 = this.f;
        if (i3 != -1) {
            str2 = bs1.o(i3, "bit Chroma");
        }
        return y50.k(sb, str2, ")");
    }
}
