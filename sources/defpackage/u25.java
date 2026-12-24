package defpackage;
public final class u25 {
    public static final d53 k = new d53((byte) 21);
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

    public u25(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(u25 u25Var, u25 u25Var2) {
        int i = (u25Var.d > u25Var2.d ? 1 : (u25Var.d == u25Var2.d ? 0 : -1));
        if (i != 0) {
            if (i <= 0) {
                return 1;
            }
            return -1;
        }
        boolean z = u25Var.c;
        if (z != u25Var2.c) {
            if (z) {
                return 1;
            }
            return -1;
        }
        return Integer.compare(u25Var2.a, u25Var.a);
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

    public final boolean c(u25 u25Var) {
        if (this.a == u25Var.a && this.c == u25Var.c && this.b == u25Var.b && this.d == u25Var.d && this.f == u25Var.f && this.g == u25Var.g && this.h == u25Var.h && this.i == u25Var.i && this.j == u25Var.j) {
            String str = u25Var.e;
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

    public final boolean d(u25 u25Var) {
        if (this.a == u25Var.a && this.c == u25Var.c) {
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
