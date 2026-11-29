package defpackage;

import java.util.Arrays;
public final class f5c {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final u4c b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = ifc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public f5c(u4c u4cVar, boolean z, int[] iArr, boolean[] zArr) {
        boolean z2;
        int i2 = u4cVar.a;
        this.a = i2;
        boolean z3 = false;
        if (i2 == iArr.length && i2 == zArr.length) {
            z2 = true;
        } else {
            z2 = false;
        }
        kze.f(z2);
        this.b = u4cVar;
        if (z && i2 > 1) {
            z3 = true;
        }
        this.c = z3;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && f5c.class == obj.getClass()) {
                f5c f5cVar = (f5c) obj;
                if (this.c == f5cVar.c && this.b.equals(f5cVar.b) && Arrays.equals(this.d, f5cVar.d) && Arrays.equals(this.e, f5cVar.e)) {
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
