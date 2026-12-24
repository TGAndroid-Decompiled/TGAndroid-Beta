package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class sm5 extends td9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = spc.a;
        d = "1";
        e = "2";
    }

    public sm5() {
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
        bundle.putInt(td9.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sm5) {
            sm5 sm5Var = (sm5) obj;
            if (this.c == sm5Var.c && this.b == sm5Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public sm5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
