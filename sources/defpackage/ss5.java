package defpackage;

import java.util.Arrays;
public final class ss5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public ss5(float f, int i, String str, String str2) {
        int i2 = wre.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ss5)) {
            return false;
        }
        ss5 ss5Var = (ss5) obj;
        if (j6f.a(this.a, ss5Var.a) && Float.compare(this.b, ss5Var.b) == 0 && this.c == ss5Var.c && j6f.a(this.d, ss5Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        byd bydVar = new byd(ss5.class.getSimpleName(), (byte) 2);
        cn9 cn9Var = new cn9((byte) 29);
        ((cn9) bydVar.d).d = cn9Var;
        bydVar.d = cn9Var;
        cn9Var.c = this.a;
        cn9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        cn9 cn9Var2 = new cn9((byte) 29);
        ((cn9) bydVar.d).d = cn9Var2;
        bydVar.d = cn9Var2;
        cn9Var2.c = valueOf;
        cn9Var2.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        cn9 cn9Var3 = new cn9((byte) 29);
        ((cn9) bydVar.d).d = cn9Var3;
        cn9Var3.c = valueOf2;
        cn9Var3.b = "index";
        cn9 cn9Var4 = new cn9((byte) 29);
        cn9Var3.d = cn9Var4;
        bydVar.d = cn9Var4;
        cn9Var4.c = this.d;
        cn9Var4.b = "mid";
        return bydVar.toString();
    }
}
