package defpackage;

import java.util.Arrays;
public final class lo5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public lo5(float f, int i, String str, String str2) {
        int i2 = kle.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lo5)) {
            return false;
        }
        lo5 lo5Var = (lo5) obj;
        if (nze.a(this.a, lo5Var.a) && Float.compare(this.b, lo5Var.b) == 0 && this.c == lo5Var.c && nze.a(this.d, lo5Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        jwd jwdVar = new jwd(lo5.class.getSimpleName(), (byte) 0);
        er9 er9Var = new er9((byte) 27, false);
        ((er9) jwdVar.d).d = er9Var;
        jwdVar.d = er9Var;
        er9Var.c = this.a;
        er9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        er9 er9Var2 = new er9((byte) 27, false);
        ((er9) jwdVar.d).d = er9Var2;
        jwdVar.d = er9Var2;
        er9Var2.c = valueOf;
        er9Var2.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        er9 er9Var3 = new er9((byte) 27, false);
        ((er9) jwdVar.d).d = er9Var3;
        er9Var3.c = valueOf2;
        er9Var3.b = "index";
        er9 er9Var4 = new er9((byte) 27, false);
        er9Var3.d = er9Var4;
        jwdVar.d = er9Var4;
        er9Var4.c = this.d;
        er9Var4.b = "mid";
        return jwdVar.toString();
    }
}
