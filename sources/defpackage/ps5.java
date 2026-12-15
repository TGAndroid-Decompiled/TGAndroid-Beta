package defpackage;

import java.util.Arrays;
public final class ps5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public ps5(float f, int i, String str, String str2) {
        int i2 = kre.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ps5)) {
            return false;
        }
        ps5 ps5Var = (ps5) obj;
        if (x5f.a(this.a, ps5Var.a) && Float.compare(this.b, ps5Var.b) == 0 && this.c == ps5Var.c && x5f.a(this.d, ps5Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        pxd pxdVar = new pxd(ps5.class.getSimpleName(), (byte) 2);
        ym9 ym9Var = new ym9((byte) 29);
        ((ym9) pxdVar.d).d = ym9Var;
        pxdVar.d = ym9Var;
        ym9Var.c = this.a;
        ym9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        ym9 ym9Var2 = new ym9((byte) 29);
        ((ym9) pxdVar.d).d = ym9Var2;
        pxdVar.d = ym9Var2;
        ym9Var2.c = valueOf;
        ym9Var2.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        ym9 ym9Var3 = new ym9((byte) 29);
        ((ym9) pxdVar.d).d = ym9Var3;
        ym9Var3.c = valueOf2;
        ym9Var3.b = "index";
        ym9 ym9Var4 = new ym9((byte) 29);
        ym9Var3.d = ym9Var4;
        pxdVar.d = ym9Var4;
        ym9Var4.c = this.d;
        ym9Var4.b = "mid";
        return pxdVar.toString();
    }
}
