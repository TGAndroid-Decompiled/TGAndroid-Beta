package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class ui5 extends f79 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = ghc.a;
        d = "1";
        e = "2";
    }

    public ui5() {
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
        bundle.putInt(f79.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ui5) {
            ui5 ui5Var = (ui5) obj;
            if (this.c == ui5Var.c && this.b == ui5Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public ui5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
