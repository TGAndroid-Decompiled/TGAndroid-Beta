package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class vi5 extends i79 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = jhc.a;
        d = "1";
        e = "2";
    }

    public vi5() {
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
        bundle.putInt(i79.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vi5) {
            vi5 vi5Var = (vi5) obj;
            if (this.c == vi5Var.c && this.b == vi5Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public vi5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
