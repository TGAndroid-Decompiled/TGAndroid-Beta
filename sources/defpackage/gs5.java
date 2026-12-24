package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class gs5 extends ok9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = ayc.a;
        d = "1";
        e = "2";
    }

    public gs5() {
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
        bundle.putInt(ok9.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gs5) {
            gs5 gs5Var = (gs5) obj;
            if (this.c == gs5Var.c && this.b == gs5Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public gs5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
