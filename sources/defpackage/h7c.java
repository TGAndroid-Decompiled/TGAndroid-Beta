package defpackage;

import java.util.Arrays;
public final class h7c {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final w6c b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = jhc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public h7c(w6c w6cVar, boolean z, int[] iArr, boolean[] zArr) {
        boolean z2;
        int i2 = w6cVar.a;
        this.a = i2;
        boolean z3 = false;
        if (i2 == iArr.length && i2 == zArr.length) {
            z2 = true;
        } else {
            z2 = false;
        }
        x1f.f(z2);
        this.b = w6cVar;
        if (z && i2 > 1) {
            z3 = true;
        }
        this.c = z3;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && h7c.class == obj.getClass()) {
                h7c h7cVar = (h7c) obj;
                if (this.c == h7cVar.c && this.b.equals(h7cVar.b) && Arrays.equals(this.d, h7cVar.d) && Arrays.equals(this.e, h7cVar.e)) {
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
