package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class gj5 extends s79 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = pjf.a;
        d = "1";
        e = "2";
    }

    public gj5() {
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
        bundle.putInt(s79.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gj5) {
            gj5 gj5Var = (gj5) obj;
            if (this.c == gj5Var.c && this.b == gj5Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public gj5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
