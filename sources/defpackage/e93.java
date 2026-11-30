package defpackage;

import android.text.TextUtils;
public final class e93 extends ka {
    public final int c;
    public final int d;
    public final int e;
    public final CharSequence f;
    public final String g;
    public final int h;

    public e93(int i, int i2, int i3, int i4, CharSequence charSequence, String str) {
        super(2, false);
        this.h = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = charSequence;
        this.g = str;
    }

    public static e93 b(CharSequence charSequence, String str) {
        return new e93(-1, 0, 0, 0, charSequence, str);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e93)) {
            return false;
        }
        e93 e93Var = (e93) obj;
        CharSequence charSequence = e93Var.f;
        int i = e93Var.a;
        int i2 = this.a;
        if (i != i2) {
            return false;
        }
        CharSequence charSequence2 = this.f;
        if (i2 != 1 && i2 != 4 && i2 != 3 && i2 != 5) {
            if (i2 != 2) {
                return true;
            }
            if (e93Var.h != this.h || !TextUtils.equals(charSequence2, charSequence) || e93Var.d != this.d || e93Var.e != this.e || e93Var.c != this.c) {
                return false;
            }
            return true;
        }
        return TextUtils.equals(charSequence2, charSequence);
    }

    public e93(int i, String str) {
        super(i, false);
        this.f = str;
    }
}
