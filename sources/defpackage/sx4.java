package defpackage;
public final class sx4 {
    public static final t23 k = new t23((byte) 21);
    public final int a;
    public final int b;
    public final boolean c;
    public final long d;
    public final String e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final long j;

    public sx4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = j;
        this.e = str;
        this.f = i3;
        this.g = i4;
        this.h = i5;
        this.i = i6;
        this.j = j2;
    }

    public static int a(sx4 sx4Var, sx4 sx4Var2) {
        int i = (sx4Var.d > sx4Var2.d ? 1 : (sx4Var.d == sx4Var2.d ? 0 : -1));
        if (i != 0) {
            if (i <= 0) {
                return 1;
            }
            return -1;
        }
        boolean z = sx4Var.c;
        if (z != sx4Var2.c) {
            if (z) {
                return 1;
            }
            return -1;
        }
        return Integer.compare(sx4Var2.a, sx4Var.a);
    }

    public final long b() {
        long j;
        if (this.c) {
            j = 4294967296L;
        } else {
            j = 0;
        }
        return j | (this.a & 4294967295L);
    }

    public final boolean c(sx4 sx4Var) {
        if (this.a == sx4Var.a && this.c == sx4Var.c && this.b == sx4Var.b && this.d == sx4Var.d && this.f == sx4Var.f && this.g == sx4Var.g && this.h == sx4Var.h && this.i == sx4Var.i && this.j == sx4Var.j) {
            String str = sx4Var.e;
            String str2 = this.e;
            if (str2 == null) {
                if (str == null) {
                    return true;
                }
                return false;
            } else if (str2.equals(str)) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public final boolean d(sx4 sx4Var) {
        if (this.a == sx4Var.a && this.c == sx4Var.c) {
            return true;
        }
        return false;
    }

    public final String toString() {
        String str;
        if (this.c) {
            str = "v";
        } else {
            str = "p";
        }
        return str + this.a + "@" + this.d;
    }
}
