package defpackage;

import java.util.Arrays;
public final class ft5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public ft5(float f, int i, String str, String str2) {
        int i2 = gve.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ft5)) {
            return false;
        }
        ft5 ft5Var = (ft5) obj;
        if (o9f.a(this.a, ft5Var.a) && Float.compare(this.b, ft5Var.b) == 0 && this.c == ft5Var.c && o9f.a(this.d, ft5Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        b0e b0eVar = new b0e(ft5.class.getSimpleName(), (byte) 3);
        b0e b0eVar2 = new b0e((byte) 0);
        ((b0e) b0eVar.c).d = b0eVar2;
        b0eVar.c = b0eVar2;
        b0eVar2.c = this.a;
        b0eVar2.b = "text";
        String valueOf = String.valueOf(this.b);
        b0e b0eVar3 = new b0e((byte) 0);
        ((b0e) b0eVar.c).d = b0eVar3;
        b0eVar.c = b0eVar3;
        b0eVar3.c = valueOf;
        b0eVar3.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        b0e b0eVar4 = new b0e((byte) 0);
        ((b0e) b0eVar.c).d = b0eVar4;
        b0eVar4.c = valueOf2;
        b0eVar4.b = "index";
        b0e b0eVar5 = new b0e((byte) 0);
        b0eVar4.d = b0eVar5;
        b0eVar.c = b0eVar5;
        b0eVar5.c = this.d;
        b0eVar5.b = "mid";
        return b0eVar.toString();
    }
}
