package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class oj5 extends b89 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = gic.a;
        d = "1";
        e = "2";
    }

    public oj5() {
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
        bundle.putInt(b89.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oj5) {
            oj5 oj5Var = (oj5) obj;
            if (this.c == oj5Var.c && this.b == oj5Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public oj5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
