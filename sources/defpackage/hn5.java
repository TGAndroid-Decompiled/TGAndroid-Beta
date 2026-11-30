package defpackage;

import java.util.Arrays;
public final class hn5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public hn5(float f, int i, String str, String str2) {
        int i2 = rje.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hn5)) {
            return false;
        }
        hn5 hn5Var = (hn5) obj;
        if (txe.a(this.a, hn5Var.a) && Float.compare(this.b, hn5Var.b) == 0 && this.c == hn5Var.c && txe.a(this.d, hn5Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        uq9 uq9Var = new uq9(hn5.class.getSimpleName(), (byte) 29);
        uq9 uq9Var2 = new uq9((byte) 26, false);
        ((uq9) uq9Var.d).d = uq9Var2;
        uq9Var.d = uq9Var2;
        uq9Var2.c = this.a;
        uq9Var2.b = "text";
        String valueOf = String.valueOf(this.b);
        uq9 uq9Var3 = new uq9((byte) 26, false);
        ((uq9) uq9Var.d).d = uq9Var3;
        uq9Var.d = uq9Var3;
        uq9Var3.c = valueOf;
        uq9Var3.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        uq9 uq9Var4 = new uq9((byte) 26, false);
        ((uq9) uq9Var.d).d = uq9Var4;
        uq9Var4.c = valueOf2;
        uq9Var4.b = "index";
        uq9 uq9Var5 = new uq9((byte) 26, false);
        uq9Var4.d = uq9Var5;
        uq9Var.d = uq9Var5;
        uq9Var5.c = this.d;
        uq9Var5.b = "mid";
        return uq9Var.toString();
    }
}
