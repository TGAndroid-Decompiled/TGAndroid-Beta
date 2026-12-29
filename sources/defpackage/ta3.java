package defpackage;

import android.text.TextUtils;
public final class ta3 extends la {
    public final int c;
    public final int d;
    public final int e;
    public final CharSequence f;
    public final String g;
    public final int h;

    public ta3(int i, int i2, int i3, int i4, CharSequence charSequence, String str) {
        super(2, false);
        this.h = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = charSequence;
        this.g = str;
    }

    public static ta3 b(CharSequence charSequence, String str) {
        return new ta3(-1, 0, 0, 0, charSequence, str);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ta3)) {
            return false;
        }
        ta3 ta3Var = (ta3) obj;
        CharSequence charSequence = ta3Var.f;
        int i = ta3Var.a;
        int i2 = this.a;
        if (i != i2) {
            return false;
        }
        CharSequence charSequence2 = this.f;
        if (i2 != 1 && i2 != 4 && i2 != 3 && i2 != 5) {
            if (i2 != 2) {
                return true;
            }
            if (ta3Var.h != this.h || !TextUtils.equals(charSequence2, charSequence) || ta3Var.d != this.d || ta3Var.e != this.e || ta3Var.c != this.c) {
                return false;
            }
            return true;
        }
        return TextUtils.equals(charSequence2, charSequence);
    }

    public ta3(int i, String str) {
        super(i, false);
        this.f = str;
    }
}
