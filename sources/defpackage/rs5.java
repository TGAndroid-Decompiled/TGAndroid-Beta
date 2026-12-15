package defpackage;

import java.util.Arrays;
public final class rs5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public rs5(float f, int i, String str, String str2) {
        int i2 = ure.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rs5)) {
            return false;
        }
        rs5 rs5Var = (rs5) obj;
        if (h6f.a(this.a, rs5Var.a) && Float.compare(this.b, rs5Var.b) == 0 && this.c == rs5Var.c && h6f.a(this.d, rs5Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        zxd zxdVar = new zxd(rs5.class.getSimpleName(), (byte) 2);
        bn9 bn9Var = new bn9((byte) 29);
        ((bn9) zxdVar.d).d = bn9Var;
        zxdVar.d = bn9Var;
        bn9Var.c = this.a;
        bn9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        bn9 bn9Var2 = new bn9((byte) 29);
        ((bn9) zxdVar.d).d = bn9Var2;
        zxdVar.d = bn9Var2;
        bn9Var2.c = valueOf;
        bn9Var2.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        bn9 bn9Var3 = new bn9((byte) 29);
        ((bn9) zxdVar.d).d = bn9Var3;
        bn9Var3.c = valueOf2;
        bn9Var3.b = "index";
        bn9 bn9Var4 = new bn9((byte) 29);
        bn9Var3.d = bn9Var4;
        zxdVar.d = bn9Var4;
        bn9Var4.c = this.d;
        bn9Var4.b = "mid";
        return zxdVar.toString();
    }
}
