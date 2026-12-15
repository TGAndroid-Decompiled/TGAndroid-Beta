package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class hm5 extends xb9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = smc.a;
        d = "1";
        e = "2";
    }

    public hm5() {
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
        bundle.putInt(xb9.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hm5) {
            hm5 hm5Var = (hm5) obj;
            if (this.c == hm5Var.c && this.b == hm5Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public hm5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
