package defpackage;

import java.util.Arrays;
public final class b8c {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final q7c b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = gic.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public b8c(q7c q7cVar, boolean z, int[] iArr, boolean[] zArr) {
        boolean z2;
        int i2 = q7cVar.a;
        this.a = i2;
        boolean z3 = false;
        if (i2 == iArr.length && i2 == zArr.length) {
            z2 = true;
        } else {
            z2 = false;
        }
        v2f.f(z2);
        this.b = q7cVar;
        if (z && i2 > 1) {
            z3 = true;
        }
        this.c = z3;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && b8c.class == obj.getClass()) {
                b8c b8cVar = (b8c) obj;
                if (this.c == b8cVar.c && this.b.equals(b8cVar.b) && Arrays.equals(this.d, b8cVar.d) && Arrays.equals(this.e, b8cVar.e)) {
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
