package defpackage;

import java.util.Arrays;
public final class us5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public us5(float f, int i, String str, String str2) {
        int i2 = yre.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof us5)) {
            return false;
        }
        us5 us5Var = (us5) obj;
        if (l6f.a(this.a, us5Var.a) && Float.compare(this.b, us5Var.b) == 0 && this.c == us5Var.c && l6f.a(this.d, us5Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        dyd dydVar = new dyd(us5.class.getSimpleName(), (byte) 2);
        en9 en9Var = new en9((byte) 29);
        ((en9) dydVar.d).d = en9Var;
        dydVar.d = en9Var;
        en9Var.c = this.a;
        en9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        en9 en9Var2 = new en9((byte) 29);
        ((en9) dydVar.d).d = en9Var2;
        dydVar.d = en9Var2;
        en9Var2.c = valueOf;
        en9Var2.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        en9 en9Var3 = new en9((byte) 29);
        ((en9) dydVar.d).d = en9Var3;
        en9Var3.c = valueOf2;
        en9Var3.b = "index";
        en9 en9Var4 = new en9((byte) 29);
        en9Var3.d = en9Var4;
        dydVar.d = en9Var4;
        en9Var4.c = this.d;
        en9Var4.b = "mid";
        return dydVar.toString();
    }
}
