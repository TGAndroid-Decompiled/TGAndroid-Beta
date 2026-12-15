package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class t1c extends vb9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = pmc.a;
        d = "1";
        e = "2";
    }

    public t1c() {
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
        bundle.putInt(vb9.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t1c) {
            t1c t1cVar = (t1c) obj;
            if (this.c == t1cVar.c && this.b == t1cVar.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public t1c(boolean z) {
        this.b = true;
        this.c = z;
    }
}
