package defpackage;

import java.util.Arrays;
public final class at5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public at5(float f, int i, String str, String str2) {
        int i2 = zhh.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof at5)) {
            return false;
        }
        at5 at5Var = (at5) obj;
        if (kxh.a(this.a, at5Var.a) && Float.compare(this.b, at5Var.b) == 0 && this.c == at5Var.c && kxh.a(this.d, at5Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        sbg sbgVar = new sbg(at5.class.getSimpleName(), (byte) 11);
        sbg sbgVar2 = new sbg((byte) 8);
        ((sbg) sbgVar.d).d = sbgVar2;
        sbgVar.d = sbgVar2;
        sbgVar2.b = this.a;
        sbgVar2.c = "text";
        String valueOf = String.valueOf(this.b);
        sbg sbgVar3 = new sbg((byte) 8);
        ((sbg) sbgVar.d).d = sbgVar3;
        sbgVar.d = sbgVar3;
        sbgVar3.b = valueOf;
        sbgVar3.c = "confidence";
        String valueOf2 = String.valueOf(this.c);
        sbg sbgVar4 = new sbg((byte) 8);
        ((sbg) sbgVar.d).d = sbgVar4;
        sbgVar4.b = valueOf2;
        sbgVar4.c = "index";
        sbg sbgVar5 = new sbg((byte) 8);
        sbgVar4.d = sbgVar5;
        sbgVar.d = sbgVar5;
        sbgVar5.b = this.d;
        sbgVar5.c = "mid";
        return sbgVar.toString();
    }
}
