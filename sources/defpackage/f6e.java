package defpackage;

import java.util.Arrays;
public final class f6e {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final v5e b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = ghe.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public f6e(v5e v5eVar, boolean z, int[] iArr, boolean[] zArr) {
        boolean z2;
        int i2 = v5eVar.a;
        this.a = i2;
        boolean z3 = false;
        if (i2 == iArr.length && i2 == zArr.length) {
            z2 = true;
        } else {
            z2 = false;
        }
        i4h.f(z2);
        this.b = v5eVar;
        if (z && i2 > 1) {
            z3 = true;
        }
        this.c = z3;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && f6e.class == obj.getClass()) {
                f6e f6eVar = (f6e) obj;
                if (this.c == f6eVar.c && this.b.equals(f6eVar.b) && Arrays.equals(this.d, f6eVar.d) && Arrays.equals(this.e, f6eVar.e)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = Arrays.hashCode(this.d);
        return Arrays.hashCode(this.e) + ((hashCode + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
