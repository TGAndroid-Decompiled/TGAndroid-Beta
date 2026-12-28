package defpackage;

import java.util.Arrays;
public final class hxe {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final wwe b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = t7f.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public hxe(wwe wweVar, boolean z, int[] iArr, boolean[] zArr) {
        boolean z2;
        int i2 = wweVar.a;
        this.a = i2;
        boolean z3 = false;
        if (i2 == iArr.length && i2 == zArr.length) {
            z2 = true;
        } else {
            z2 = false;
        }
        evh.f(z2);
        this.b = wweVar;
        if (z && i2 > 1) {
            z3 = true;
        }
        this.c = z3;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && hxe.class == obj.getClass()) {
                hxe hxeVar = (hxe) obj;
                if (this.c == hxeVar.c && this.b.equals(hxeVar.b) && Arrays.equals(this.d, hxeVar.d) && Arrays.equals(this.e, hxeVar.e)) {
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
