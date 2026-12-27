package defpackage;

import java.util.Arrays;
public final class ny5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public ny5(float f, int i, String str, String str2) {
        int i2 = yng.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ny5)) {
            return false;
        }
        ny5 ny5Var = (ny5) obj;
        if (a3h.a(this.a, ny5Var.a) && Float.compare(this.b, ny5Var.b) == 0 && this.c == ny5Var.c && a3h.a(this.d, ny5Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        nof nofVar = new nof(ny5.class.getSimpleName(), (byte) 6);
        nof nofVar2 = new nof((byte) 3);
        ((nof) nofVar.d).d = nofVar2;
        nofVar.d = nofVar2;
        nofVar2.c = this.a;
        nofVar2.b = "text";
        String valueOf = String.valueOf(this.b);
        nof nofVar3 = new nof((byte) 3);
        ((nof) nofVar.d).d = nofVar3;
        nofVar.d = nofVar3;
        nofVar3.c = valueOf;
        nofVar3.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        nof nofVar4 = new nof((byte) 3);
        ((nof) nofVar.d).d = nofVar4;
        nofVar4.c = valueOf2;
        nofVar4.b = "index";
        nof nofVar5 = new nof((byte) 3);
        nofVar4.d = nofVar5;
        nofVar.d = nofVar5;
        nofVar5.c = this.d;
        nofVar5.b = "mid";
        return nofVar.toString();
    }
}
