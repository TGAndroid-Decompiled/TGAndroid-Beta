package defpackage;
public final class ew4 {
    public static final b23 k = new b23((byte) 21);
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

    public ew4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(ew4 ew4Var, ew4 ew4Var2) {
        int i = (ew4Var.d > ew4Var2.d ? 1 : (ew4Var.d == ew4Var2.d ? 0 : -1));
        if (i != 0) {
            if (i <= 0) {
                return 1;
            }
            return -1;
        }
        boolean z = ew4Var.c;
        if (z != ew4Var2.c) {
            if (z) {
                return 1;
            }
            return -1;
        }
        return Integer.compare(ew4Var2.a, ew4Var.a);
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

    public final boolean c(ew4 ew4Var) {
        if (this.a == ew4Var.a && this.c == ew4Var.c && this.b == ew4Var.b && this.d == ew4Var.d && this.f == ew4Var.f && this.g == ew4Var.g && this.h == ew4Var.h && this.i == ew4Var.i && this.j == ew4Var.j) {
            String str = ew4Var.e;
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
