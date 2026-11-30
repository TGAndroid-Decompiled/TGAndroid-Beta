package defpackage;

import java.util.Arrays;
public final class c6c {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final r5c b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = egc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public c6c(r5c r5cVar, boolean z, int[] iArr, boolean[] zArr) {
        boolean z2;
        int i2 = r5cVar.a;
        this.a = i2;
        boolean z3 = false;
        if (i2 == iArr.length && i2 == zArr.length) {
            z2 = true;
        } else {
            z2 = false;
        }
        u0f.f(z2);
        this.b = r5cVar;
        if (z && i2 > 1) {
            z3 = true;
        }
        this.c = z3;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && c6c.class == obj.getClass()) {
                c6c c6cVar = (c6c) obj;
                if (this.c == c6cVar.c && this.b.equals(c6cVar.b) && Arrays.equals(this.d, c6cVar.d) && Arrays.equals(this.e, c6cVar.e)) {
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
