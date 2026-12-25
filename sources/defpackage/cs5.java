package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class cs5 extends nj9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = swc.a;
        d = "1";
        e = "2";
    }

    public cs5() {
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
        bundle.putInt(nj9.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cs5) {
            cs5 cs5Var = (cs5) obj;
            if (this.c == cs5Var.c && this.b == cs5Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public cs5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
