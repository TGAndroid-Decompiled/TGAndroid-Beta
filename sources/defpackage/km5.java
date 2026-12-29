package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class km5 extends ad9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = lbf.a;
        d = "1";
        e = "2";
    }

    public km5() {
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
        bundle.putInt(ad9.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof km5) {
            km5 km5Var = (km5) obj;
            if (this.c == km5Var.c && this.b == km5Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public km5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
