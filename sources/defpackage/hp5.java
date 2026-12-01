package defpackage;

import java.util.Arrays;
public final class hp5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public hp5(float f, int i, String str, String str2) {
        int i2 = jme.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hp5)) {
            return false;
        }
        hp5 hp5Var = (hp5) obj;
        if (o0f.a(this.a, hp5Var.a) && Float.compare(this.b, hp5Var.b) == 0 && this.c == hp5Var.c && o0f.a(this.d, hp5Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        jxd jxdVar = new jxd(hp5.class.getSimpleName(), (byte) 0);
        ds9 ds9Var = new ds9((byte) 27, false);
        ((ds9) jxdVar.d).d = ds9Var;
        jxdVar.d = ds9Var;
        ds9Var.c = this.a;
        ds9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        ds9 ds9Var2 = new ds9((byte) 27, false);
        ((ds9) jxdVar.d).d = ds9Var2;
        jxdVar.d = ds9Var2;
        ds9Var2.c = valueOf;
        ds9Var2.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        ds9 ds9Var3 = new ds9((byte) 27, false);
        ((ds9) jxdVar.d).d = ds9Var3;
        ds9Var3.c = valueOf2;
        ds9Var3.b = "index";
        ds9 ds9Var4 = new ds9((byte) 27, false);
        ds9Var3.d = ds9Var4;
        jxdVar.d = ds9Var4;
        ds9Var4.c = this.d;
        ds9Var4.b = "mid";
        return jxdVar.toString();
    }
}
