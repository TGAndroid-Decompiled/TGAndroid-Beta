package defpackage;

import java.util.Arrays;
public final class q9c {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final f9c b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = wjc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public q9c(f9c f9cVar, boolean z, int[] iArr, boolean[] zArr) {
        boolean z2;
        int i2 = f9cVar.a;
        this.a = i2;
        boolean z3 = false;
        if (i2 == iArr.length && i2 == zArr.length) {
            z2 = true;
        } else {
            z2 = false;
        }
        q4f.f(z2);
        this.b = f9cVar;
        if (z && i2 > 1) {
            z3 = true;
        }
        this.c = z3;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && q9c.class == obj.getClass()) {
                q9c q9cVar = (q9c) obj;
                if (this.c == q9cVar.c && this.b.equals(q9cVar.b) && Arrays.equals(this.d, q9cVar.d) && Arrays.equals(this.e, q9cVar.e)) {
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
