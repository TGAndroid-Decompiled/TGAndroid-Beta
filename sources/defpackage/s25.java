package defpackage;
public final class s25 {
    public static final b53 k = new b53((byte) 21);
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

    public s25(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(s25 s25Var, s25 s25Var2) {
        int i = (s25Var.d > s25Var2.d ? 1 : (s25Var.d == s25Var2.d ? 0 : -1));
        if (i != 0) {
            if (i <= 0) {
                return 1;
            }
            return -1;
        }
        boolean z = s25Var.c;
        if (z != s25Var2.c) {
            if (z) {
                return 1;
            }
            return -1;
        }
        return Integer.compare(s25Var2.a, s25Var.a);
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

    public final boolean c(s25 s25Var) {
        if (this.a == s25Var.a && this.c == s25Var.c && this.b == s25Var.b && this.d == s25Var.d && this.f == s25Var.f && this.g == s25Var.g && this.h == s25Var.h && this.i == s25Var.i && this.j == s25Var.j) {
            String str = s25Var.e;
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

    public final boolean d(s25 s25Var) {
        if (this.a == s25Var.a && this.c == s25Var.c) {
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
