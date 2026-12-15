package defpackage;

import java.util.Arrays;
public final class mcc {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final bcc b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = pmc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public mcc(bcc bccVar, boolean z, int[] iArr, boolean[] zArr) {
        boolean z2;
        int i2 = bccVar.a;
        this.a = i2;
        boolean z3 = false;
        if (i2 == iArr.length && i2 == zArr.length) {
            z2 = true;
        } else {
            z2 = false;
        }
        m7f.f(z2);
        this.b = bccVar;
        if (z && i2 > 1) {
            z3 = true;
        }
        this.c = z3;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && mcc.class == obj.getClass()) {
                mcc mccVar = (mcc) obj;
                if (this.c == mccVar.c && this.b.equals(mccVar.b) && Arrays.equals(this.d, mccVar.d) && Arrays.equals(this.e, mccVar.e)) {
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
