package defpackage;

import java.util.Arrays;
public final class ur5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public ur5(float f, int i, String str, String str2) {
        int i2 = rpe.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ur5)) {
            return false;
        }
        ur5 ur5Var = (ur5) obj;
        if (d4f.a(this.a, ur5Var.a) && Float.compare(this.b, ur5Var.b) == 0 && this.c == ur5Var.c && d4f.a(this.d, ur5Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        r0e r0eVar = new r0e(ur5.class.getSimpleName(), (byte) 1);
        op9 op9Var = new op9((byte) 28, false);
        ((op9) r0eVar.d).d = op9Var;
        r0eVar.d = op9Var;
        op9Var.c = this.a;
        op9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        op9 op9Var2 = new op9((byte) 28, false);
        ((op9) r0eVar.d).d = op9Var2;
        r0eVar.d = op9Var2;
        op9Var2.c = valueOf;
        op9Var2.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        op9 op9Var3 = new op9((byte) 28, false);
        ((op9) r0eVar.d).d = op9Var3;
        op9Var3.c = valueOf2;
        op9Var3.b = "index";
        op9 op9Var4 = new op9((byte) 28, false);
        op9Var3.d = op9Var4;
        r0eVar.d = op9Var4;
        op9Var4.c = this.d;
        op9Var4.b = "mid";
        return r0eVar.toString();
    }
}
