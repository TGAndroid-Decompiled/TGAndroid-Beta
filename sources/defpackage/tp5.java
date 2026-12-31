package defpackage;

import java.util.Arrays;
public final class tp5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public tp5(float f, int i, String str, String str2) {
        int i2 = nph.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof tp5)) {
            return false;
        }
        tp5 tp5Var = (tp5) obj;
        if (t5i.a(this.a, tp5Var.a) && Float.compare(this.b, tp5Var.b) == 0 && this.c == tp5Var.c && t5i.a(this.d, tp5Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        qqf qqfVar = new qqf(tp5.class.getSimpleName(), (byte) 16);
        qqf qqfVar2 = new qqf((byte) 13);
        ((qqf) qqfVar.d).d = qqfVar2;
        qqfVar.d = qqfVar2;
        qqfVar2.c = this.a;
        qqfVar2.b = "text";
        String valueOf = String.valueOf(this.b);
        qqf qqfVar3 = new qqf((byte) 13);
        ((qqf) qqfVar.d).d = qqfVar3;
        qqfVar.d = qqfVar3;
        qqfVar3.c = valueOf;
        qqfVar3.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        qqf qqfVar4 = new qqf((byte) 13);
        ((qqf) qqfVar.d).d = qqfVar4;
        qqfVar4.c = valueOf2;
        qqfVar4.b = "index";
        qqf qqfVar5 = new qqf((byte) 13);
        qqfVar4.d = qqfVar5;
        qqfVar.d = qqfVar5;
        qqfVar5.c = this.d;
        qqfVar5.b = "mid";
        return qqfVar.toString();
    }
}
