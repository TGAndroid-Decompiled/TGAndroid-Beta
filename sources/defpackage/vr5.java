package defpackage;

import java.util.Arrays;
public final class vr5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public vr5(float f, int i, String str, String str2) {
        int i2 = zpe.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vr5)) {
            return false;
        }
        vr5 vr5Var = (vr5) obj;
        if (m4f.a(this.a, vr5Var.a) && Float.compare(this.b, vr5Var.b) == 0 && this.c == vr5Var.c && m4f.a(this.d, vr5Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        z0e z0eVar = new z0e(vr5.class.getSimpleName(), (byte) 0);
        kv9 kv9Var = new kv9((byte) 27, false);
        ((kv9) z0eVar.d).d = kv9Var;
        z0eVar.d = kv9Var;
        kv9Var.c = this.a;
        kv9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        kv9 kv9Var2 = new kv9((byte) 27, false);
        ((kv9) z0eVar.d).d = kv9Var2;
        z0eVar.d = kv9Var2;
        kv9Var2.c = valueOf;
        kv9Var2.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        kv9 kv9Var3 = new kv9((byte) 27, false);
        ((kv9) z0eVar.d).d = kv9Var3;
        kv9Var3.c = valueOf2;
        kv9Var3.b = "index";
        kv9 kv9Var4 = new kv9((byte) 27, false);
        kv9Var3.d = kv9Var4;
        z0eVar.d = kv9Var4;
        kv9Var4.c = this.d;
        kv9Var4.b = "mid";
        return z0eVar.toString();
    }
}
