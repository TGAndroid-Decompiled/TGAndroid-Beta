package defpackage;
public final class kv4 {
    public static final i13 k = new i13((byte) 21);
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

    public kv4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(kv4 kv4Var, kv4 kv4Var2) {
        int i = (kv4Var.d > kv4Var2.d ? 1 : (kv4Var.d == kv4Var2.d ? 0 : -1));
        if (i != 0) {
            if (i <= 0) {
                return 1;
            }
            return -1;
        }
        boolean z = kv4Var.c;
        if (z != kv4Var2.c) {
            if (z) {
                return 1;
            }
            return -1;
        }
        return Integer.compare(kv4Var2.a, kv4Var.a);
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

    public final boolean c(kv4 kv4Var) {
        if (this.a == kv4Var.a && this.c == kv4Var.c && this.b == kv4Var.b && this.d == kv4Var.d && this.f == kv4Var.f && this.g == kv4Var.g && this.h == kv4Var.h && this.i == kv4Var.i && this.j == kv4Var.j) {
            String str = kv4Var.e;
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
