package defpackage;

import android.text.TextUtils;
public final class bb3 extends na {
    public final int c;
    public final int d;
    public final int e;
    public final CharSequence f;
    public final String g;
    public final int h;

    public bb3(int i, int i2, int i3, int i4, CharSequence charSequence, String str) {
        super(2, false);
        this.h = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = charSequence;
        this.g = str;
    }

    public static bb3 b(CharSequence charSequence, String str) {
        return new bb3(-1, 0, 0, 0, charSequence, str);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bb3)) {
            return false;
        }
        bb3 bb3Var = (bb3) obj;
        CharSequence charSequence = bb3Var.f;
        int i = bb3Var.a;
        int i2 = this.a;
        if (i != i2) {
            return false;
        }
        CharSequence charSequence2 = this.f;
        if (i2 != 1 && i2 != 4 && i2 != 3 && i2 != 5) {
            if (i2 != 2) {
                return true;
            }
            if (bb3Var.h != this.h || !TextUtils.equals(charSequence2, charSequence) || bb3Var.d != this.d || bb3Var.e != this.e || bb3Var.c != this.c) {
                return false;
            }
            return true;
        }
        return TextUtils.equals(charSequence2, charSequence);
    }

    public bb3(int i, String str) {
        super(i, false);
        this.f = str;
    }
}
