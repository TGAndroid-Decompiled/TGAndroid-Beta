package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class r1c extends ub9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = nmc.a;
        d = "1";
        e = "2";
    }

    public r1c() {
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
        bundle.putInt(ub9.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r1c) {
            r1c r1cVar = (r1c) obj;
            if (this.c == r1cVar.c && this.b == r1cVar.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public r1c(boolean z) {
        this.b = true;
        this.c = z;
    }
}
