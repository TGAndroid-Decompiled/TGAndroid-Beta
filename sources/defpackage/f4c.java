package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class f4c extends td9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = spc.a;
        d = "1";
        e = "2";
    }

    public f4c() {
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
        bundle.putInt(td9.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f4c) {
            f4c f4cVar = (f4c) obj;
            if (this.c == f4cVar.c && this.b == f4cVar.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public f4c(boolean z) {
        this.b = true;
        this.c = z;
    }
}
