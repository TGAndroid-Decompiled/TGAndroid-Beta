package defpackage;

import java.util.Arrays;
public final class hp5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public hp5(float f, int i, String str, String str2) {
        int i2 = nme.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hp5)) {
            return false;
        }
        hp5 hp5Var = (hp5) obj;
        if (s0f.a(this.a, hp5Var.a) && Float.compare(this.b, hp5Var.b) == 0 && this.c == hp5Var.c && s0f.a(this.d, hp5Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        nxd nxdVar = new nxd(hp5.class.getSimpleName(), (byte) 0);
        is9 is9Var = new is9((byte) 27, false);
        ((is9) nxdVar.d).d = is9Var;
        nxdVar.d = is9Var;
        is9Var.c = this.a;
        is9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        is9 is9Var2 = new is9((byte) 27, false);
        ((is9) nxdVar.d).d = is9Var2;
        nxdVar.d = is9Var2;
        is9Var2.c = valueOf;
        is9Var2.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        is9 is9Var3 = new is9((byte) 27, false);
        ((is9) nxdVar.d).d = is9Var3;
        is9Var3.c = valueOf2;
        is9Var3.b = "index";
        is9 is9Var4 = new is9((byte) 27, false);
        is9Var3.d = is9Var4;
        nxdVar.d = is9Var4;
        is9Var4.c = this.d;
        is9Var4.b = "mid";
        return nxdVar.toString();
    }
}
