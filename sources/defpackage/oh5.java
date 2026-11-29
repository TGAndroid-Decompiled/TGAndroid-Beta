package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class oh5 extends h59 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = ifc.a;
        d = "1";
        e = "2";
    }

    public oh5() {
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
        bundle.putInt(h59.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oh5) {
            oh5 oh5Var = (oh5) obj;
            if (this.c == oh5Var.c && this.b == oh5Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public oh5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
