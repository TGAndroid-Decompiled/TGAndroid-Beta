package defpackage;
public final class ou4 {
    public static final k13 k = new k13((byte) 21);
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

    public ou4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(ou4 ou4Var, ou4 ou4Var2) {
        int i = (ou4Var.d > ou4Var2.d ? 1 : (ou4Var.d == ou4Var2.d ? 0 : -1));
        if (i != 0) {
            if (i <= 0) {
                return 1;
            }
            return -1;
        }
        boolean z = ou4Var.c;
        if (z != ou4Var2.c) {
            if (z) {
                return 1;
            }
            return -1;
        }
        return Integer.compare(ou4Var2.a, ou4Var.a);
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

    public final boolean c(ou4 ou4Var) {
        if (this.a == ou4Var.a && this.c == ou4Var.c && this.b == ou4Var.b && this.d == ou4Var.d && this.f == ou4Var.f && this.g == ou4Var.g && this.h == ou4Var.h && this.i == ou4Var.i && this.j == ou4Var.j) {
            String str = ou4Var.e;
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
