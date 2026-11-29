package defpackage;

import java.util.Arrays;
public final class co5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public co5(float f, int i, String str, String str2) {
        int i2 = eke.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof co5)) {
            return false;
        }
        co5 co5Var = (co5) obj;
        if (fye.a(this.a, co5Var.a) && Float.compare(this.b, co5Var.b) == 0 && this.c == co5Var.c && fye.a(this.d, co5Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        dvd dvdVar = new dvd(co5.class.getSimpleName(), (byte) 0);
        gq9 gq9Var = new gq9((byte) 27, false);
        ((gq9) dvdVar.d).d = gq9Var;
        dvdVar.d = gq9Var;
        gq9Var.c = this.a;
        gq9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        gq9 gq9Var2 = new gq9((byte) 27, false);
        ((gq9) dvdVar.d).d = gq9Var2;
        dvdVar.d = gq9Var2;
        gq9Var2.c = valueOf;
        gq9Var2.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        gq9 gq9Var3 = new gq9((byte) 27, false);
        ((gq9) dvdVar.d).d = gq9Var3;
        gq9Var3.c = valueOf2;
        gq9Var3.b = "index";
        gq9 gq9Var4 = new gq9((byte) 27, false);
        gq9Var3.d = gq9Var4;
        dvdVar.d = gq9Var4;
        gq9Var4.c = this.d;
        gq9Var4.b = "mid";
        return dvdVar.toString();
    }
}
