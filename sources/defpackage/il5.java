package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class il5 extends za9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = wkc.a;
        d = "1";
        e = "2";
    }

    public il5() {
        this.b = false;
        this.c = false;
    }

    @Override
    public final boolean b() {
        return this.b;
    }

    @Override
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(za9.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof il5) {
            il5 il5Var = (il5) obj;
            if (this.c == il5Var.c && this.b == il5Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public il5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
