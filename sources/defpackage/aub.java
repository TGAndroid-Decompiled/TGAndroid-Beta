package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class aub extends a59 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = xec.a;
        d = "1";
        e = "2";
    }

    public aub() {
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
        bundle.putInt(a59.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof aub) {
            aub aubVar = (aub) obj;
            if (this.c == aubVar.c && this.b == aubVar.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public aub(boolean z) {
        this.b = true;
        this.c = z;
    }
}
