package defpackage;

import java.util.Arrays;
public final class rq5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public rq5(float f, int i, String str, String str2) {
        int i2 = gpe.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rq5)) {
            return false;
        }
        rq5 rq5Var = (rq5) obj;
        if (o3f.a(this.a, rq5Var.a) && Float.compare(this.b, rq5Var.b) == 0 && this.c == rq5Var.c && o3f.a(this.d, rq5Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        g0e g0eVar = new g0e(rq5.class.getSimpleName(), (byte) 0);
        ou9 ou9Var = new ou9((byte) 27, false);
        ((ou9) g0eVar.d).d = ou9Var;
        g0eVar.d = ou9Var;
        ou9Var.c = this.a;
        ou9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        ou9 ou9Var2 = new ou9((byte) 27, false);
        ((ou9) g0eVar.d).d = ou9Var2;
        g0eVar.d = ou9Var2;
        ou9Var2.c = valueOf;
        ou9Var2.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        ou9 ou9Var3 = new ou9((byte) 27, false);
        ((ou9) g0eVar.d).d = ou9Var3;
        ou9Var3.c = valueOf2;
        ou9Var3.b = "index";
        ou9 ou9Var4 = new ou9((byte) 27, false);
        ou9Var3.d = ou9Var4;
        g0eVar.d = ou9Var4;
        ou9Var4.c = this.d;
        ou9Var4.b = "mid";
        return g0eVar.toString();
    }
}
