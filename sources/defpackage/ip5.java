package defpackage;

import java.util.Arrays;
public final class ip5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public ip5(float f, int i, String str, String str2) {
        int i2 = mme.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ip5)) {
            return false;
        }
        ip5 ip5Var = (ip5) obj;
        if (r0f.a(this.a, ip5Var.a) && Float.compare(this.b, ip5Var.b) == 0 && this.c == ip5Var.c && r0f.a(this.d, ip5Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        mxd mxdVar = new mxd(ip5.class.getSimpleName(), (byte) 0);
        gs9 gs9Var = new gs9((byte) 27, false);
        ((gs9) mxdVar.d).d = gs9Var;
        mxdVar.d = gs9Var;
        gs9Var.c = this.a;
        gs9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        gs9 gs9Var2 = new gs9((byte) 27, false);
        ((gs9) mxdVar.d).d = gs9Var2;
        mxdVar.d = gs9Var2;
        gs9Var2.c = valueOf;
        gs9Var2.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        gs9 gs9Var3 = new gs9((byte) 27, false);
        ((gs9) mxdVar.d).d = gs9Var3;
        gs9Var3.c = valueOf2;
        gs9Var3.b = "index";
        gs9 gs9Var4 = new gs9((byte) 27, false);
        gs9Var3.d = gs9Var4;
        mxdVar.d = gs9Var4;
        gs9Var4.c = this.d;
        gs9Var4.b = "mid";
        return mxdVar.toString();
    }
}
