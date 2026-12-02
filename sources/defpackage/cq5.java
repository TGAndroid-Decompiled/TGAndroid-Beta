package defpackage;

import java.util.Arrays;
public final class cq5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public cq5(float f, int i, String str, String str2) {
        int i2 = mne.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cq5)) {
            return false;
        }
        cq5 cq5Var = (cq5) obj;
        if (q1f.a(this.a, cq5Var.a) && Float.compare(this.b, cq5Var.b) == 0 && this.c == cq5Var.c && q1f.a(this.d, cq5Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        nyd nydVar = new nyd(cq5.class.getSimpleName(), (byte) 0);
        ys9 ys9Var = new ys9((byte) 27, false);
        ((ys9) nydVar.d).d = ys9Var;
        nydVar.d = ys9Var;
        ys9Var.c = this.a;
        ys9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        ys9 ys9Var2 = new ys9((byte) 27, false);
        ((ys9) nydVar.d).d = ys9Var2;
        nydVar.d = ys9Var2;
        ys9Var2.c = valueOf;
        ys9Var2.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        ys9 ys9Var3 = new ys9((byte) 27, false);
        ((ys9) nydVar.d).d = ys9Var3;
        ys9Var3.c = valueOf2;
        ys9Var3.b = "index";
        ys9 ys9Var4 = new ys9((byte) 27, false);
        ys9Var3.d = ys9Var4;
        nydVar.d = ys9Var4;
        ys9Var4.c = this.d;
        ys9Var4.b = "mid";
        return nydVar.toString();
    }
}
