package defpackage;

import java.util.Arrays;
public final class j7c {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final y6c b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = mhc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public j7c(y6c y6cVar, boolean z, int[] iArr, boolean[] zArr) {
        boolean z2;
        int i2 = y6cVar.a;
        this.a = i2;
        boolean z3 = false;
        if (i2 == iArr.length && i2 == zArr.length) {
            z2 = true;
        } else {
            z2 = false;
        }
        y1f.f(z2);
        this.b = y6cVar;
        if (z && i2 > 1) {
            z3 = true;
        }
        this.c = z3;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && j7c.class == obj.getClass()) {
                j7c j7cVar = (j7c) obj;
                if (this.c == j7cVar.c && this.b.equals(j7cVar.b) && Arrays.equals(this.d, j7cVar.d) && Arrays.equals(this.e, j7cVar.e)) {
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
