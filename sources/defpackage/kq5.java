package defpackage;

import java.util.Arrays;
public final class kq5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public kq5(float f, int i, String str, String str2) {
        int i2 = ape.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kq5)) {
            return false;
        }
        kq5 kq5Var = (kq5) obj;
        if (k3f.a(this.a, kq5Var.a) && Float.compare(this.b, kq5Var.b) == 0 && this.c == kq5Var.c && k3f.a(this.d, kq5Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        c0e c0eVar = new c0e(kq5.class.getSimpleName(), (byte) 0);
        du9 du9Var = new du9((byte) 27, false);
        ((du9) c0eVar.d).d = du9Var;
        c0eVar.d = du9Var;
        du9Var.c = this.a;
        du9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        du9 du9Var2 = new du9((byte) 27, false);
        ((du9) c0eVar.d).d = du9Var2;
        c0eVar.d = du9Var2;
        du9Var2.c = valueOf;
        du9Var2.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        du9 du9Var3 = new du9((byte) 27, false);
        ((du9) c0eVar.d).d = du9Var3;
        du9Var3.c = valueOf2;
        du9Var3.b = "index";
        du9 du9Var4 = new du9((byte) 27, false);
        du9Var3.d = du9Var4;
        c0eVar.d = du9Var4;
        du9Var4.c = this.d;
        du9Var4.b = "mid";
        return c0eVar.toString();
    }
}
