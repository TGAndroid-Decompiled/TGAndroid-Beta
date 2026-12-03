package defpackage;

import java.util.Arrays;
public final class dq5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public dq5(float f, int i, String str, String str2) {
        int i2 = lne.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof dq5)) {
            return false;
        }
        dq5 dq5Var = (dq5) obj;
        if (p1f.a(this.a, dq5Var.a) && Float.compare(this.b, dq5Var.b) == 0 && this.c == dq5Var.c && p1f.a(this.d, dq5Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        myd mydVar = new myd(dq5.class.getSimpleName(), (byte) 0);
        ys9 ys9Var = new ys9((byte) 27, false);
        ((ys9) mydVar.d).d = ys9Var;
        mydVar.d = ys9Var;
        ys9Var.c = this.a;
        ys9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        ys9 ys9Var2 = new ys9((byte) 27, false);
        ((ys9) mydVar.d).d = ys9Var2;
        mydVar.d = ys9Var2;
        ys9Var2.c = valueOf;
        ys9Var2.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        ys9 ys9Var3 = new ys9((byte) 27, false);
        ((ys9) mydVar.d).d = ys9Var3;
        ys9Var3.c = valueOf2;
        ys9Var3.b = "index";
        ys9 ys9Var4 = new ys9((byte) 27, false);
        ys9Var3.d = ys9Var4;
        mydVar.d = ys9Var4;
        ys9Var4.c = this.d;
        ys9Var4.b = "mid";
        return mydVar.toString();
    }
}
