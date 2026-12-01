package defpackage;

import java.util.Arrays;
public final class e7c {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final t6c b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = ghc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public e7c(t6c t6cVar, boolean z, int[] iArr, boolean[] zArr) {
        boolean z2;
        int i2 = t6cVar.a;
        this.a = i2;
        boolean z3 = false;
        if (i2 == iArr.length && i2 == zArr.length) {
            z2 = true;
        } else {
            z2 = false;
        }
        u1f.f(z2);
        this.b = t6cVar;
        if (z && i2 > 1) {
            z3 = true;
        }
        this.c = z3;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && e7c.class == obj.getClass()) {
                e7c e7cVar = (e7c) obj;
                if (this.c == e7cVar.c && this.b.equals(e7cVar.b) && Arrays.equals(this.d, e7cVar.d) && Arrays.equals(this.e, e7cVar.e)) {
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
