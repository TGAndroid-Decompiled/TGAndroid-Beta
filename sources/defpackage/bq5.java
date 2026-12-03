package defpackage;

import java.util.Arrays;
public final class bq5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public bq5(float f, int i, String str, String str2) {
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
        if (!(obj instanceof bq5)) {
            return false;
        }
        bq5 bq5Var = (bq5) obj;
        if (p1f.a(this.a, bq5Var.a) && Float.compare(this.b, bq5Var.b) == 0 && this.c == bq5Var.c && p1f.a(this.d, bq5Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        myd mydVar = new myd(bq5.class.getSimpleName(), (byte) 0);
        xs9 xs9Var = new xs9((byte) 27, false);
        ((xs9) mydVar.d).d = xs9Var;
        mydVar.d = xs9Var;
        xs9Var.c = this.a;
        xs9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        xs9 xs9Var2 = new xs9((byte) 27, false);
        ((xs9) mydVar.d).d = xs9Var2;
        mydVar.d = xs9Var2;
        xs9Var2.c = valueOf;
        xs9Var2.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        xs9 xs9Var3 = new xs9((byte) 27, false);
        ((xs9) mydVar.d).d = xs9Var3;
        xs9Var3.c = valueOf2;
        xs9Var3.b = "index";
        xs9 xs9Var4 = new xs9((byte) 27, false);
        xs9Var3.d = xs9Var4;
        mydVar.d = xs9Var4;
        xs9Var4.c = this.d;
        xs9Var4.b = "mid";
        return mydVar.toString();
    }
}
