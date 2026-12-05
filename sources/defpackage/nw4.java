package defpackage;
public final class nw4 {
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

    public nw4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(nw4 nw4Var, nw4 nw4Var2) {
        int i = (nw4Var.d > nw4Var2.d ? 1 : (nw4Var.d == nw4Var2.d ? 0 : -1));
        if (i != 0) {
            if (i <= 0) {
                return 1;
            }
            return -1;
        }
        boolean z = nw4Var.c;
        if (z != nw4Var2.c) {
            if (z) {
                return 1;
            }
            return -1;
        }
        return Integer.compare(nw4Var2.a, nw4Var.a);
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

    public final boolean c(nw4 nw4Var) {
        if (this.a == nw4Var.a && this.c == nw4Var.c && this.b == nw4Var.b && this.d == nw4Var.d && this.f == nw4Var.f && this.g == nw4Var.g && this.h == nw4Var.h && this.i == nw4Var.i && this.j == nw4Var.j) {
            String str = nw4Var.e;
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
