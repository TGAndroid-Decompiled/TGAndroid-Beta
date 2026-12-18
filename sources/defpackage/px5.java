package defpackage;

import java.util.Arrays;
public final class px5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public px5(float f, int i, String str, String str2) {
        int i2 = e2f.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof px5)) {
            return false;
        }
        px5 px5Var = (px5) obj;
        if (ghf.a(this.a, px5Var.a) && Float.compare(this.b, px5Var.b) == 0 && this.c == px5Var.c && ghf.a(this.d, px5Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        r2e r2eVar = new r2e(px5.class.getSimpleName(), (byte) 6);
        r2e r2eVar2 = new r2e((byte) 3);
        ((r2e) r2eVar.d).d = r2eVar2;
        r2eVar.d = r2eVar2;
        r2eVar2.c = this.a;
        r2eVar2.b = "text";
        String valueOf = String.valueOf(this.b);
        r2e r2eVar3 = new r2e((byte) 3);
        ((r2e) r2eVar.d).d = r2eVar3;
        r2eVar.d = r2eVar3;
        r2eVar3.c = valueOf;
        r2eVar3.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        r2e r2eVar4 = new r2e((byte) 3);
        ((r2e) r2eVar.d).d = r2eVar4;
        r2eVar4.c = valueOf2;
        r2eVar4.b = "index";
        r2e r2eVar5 = new r2e((byte) 3);
        r2eVar4.d = r2eVar5;
        r2eVar.d = r2eVar5;
        r2eVar5.c = this.d;
        r2eVar5.b = "mid";
        return r2eVar.toString();
    }
}
