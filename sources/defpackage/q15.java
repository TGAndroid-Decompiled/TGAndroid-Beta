package defpackage;
public final class q15 {
    public static final a43 k = new a43((byte) 21);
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

    public q15(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(q15 q15Var, q15 q15Var2) {
        int i = (q15Var.d > q15Var2.d ? 1 : (q15Var.d == q15Var2.d ? 0 : -1));
        if (i != 0) {
            if (i <= 0) {
                return 1;
            }
            return -1;
        }
        boolean z = q15Var.c;
        if (z != q15Var2.c) {
            if (z) {
                return 1;
            }
            return -1;
        }
        return Integer.compare(q15Var2.a, q15Var.a);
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

    public final boolean c(q15 q15Var) {
        if (this.a == q15Var.a && this.c == q15Var.c && this.b == q15Var.b && this.d == q15Var.d && this.f == q15Var.f && this.g == q15Var.g && this.h == q15Var.h && this.i == q15Var.i && this.j == q15Var.j) {
            String str = q15Var.e;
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

    public final boolean d(q15 q15Var) {
        if (this.a == q15Var.a && this.c == q15Var.c) {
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
