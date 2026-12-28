package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class im5 extends hb9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = t7f.a;
        d = "1";
        e = "2";
    }

    public im5() {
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
        bundle.putInt(hb9.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof im5) {
            im5 im5Var = (im5) obj;
            if (this.c == im5Var.c && this.b == im5Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public im5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
