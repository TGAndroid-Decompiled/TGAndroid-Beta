package defpackage;

import java.util.Arrays;
public final class v4c {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final k4c b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = xec.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public v4c(k4c k4cVar, boolean z, int[] iArr, boolean[] zArr) {
        boolean z2;
        int i2 = k4cVar.a;
        this.a = i2;
        boolean z3 = false;
        if (i2 == iArr.length && i2 == zArr.length) {
            z2 = true;
        } else {
            z2 = false;
        }
        yye.f(z2);
        this.b = k4cVar;
        if (z && i2 > 1) {
            z3 = true;
        }
        this.c = z3;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && v4c.class == obj.getClass()) {
                v4c v4cVar = (v4c) obj;
                if (this.c == v4cVar.c && this.b.equals(v4cVar.b) && Arrays.equals(this.d, v4cVar.d) && Arrays.equals(this.e, v4cVar.e)) {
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
