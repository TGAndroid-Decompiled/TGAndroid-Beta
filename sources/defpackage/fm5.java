package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class fm5 extends vb9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = pmc.a;
        d = "1";
        e = "2";
    }

    public fm5() {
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
        bundle.putInt(vb9.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fm5) {
            fm5 fm5Var = (fm5) obj;
            if (this.c == fm5Var.c && this.b == fm5Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public fm5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
