package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class hvb extends g69 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = egc.a;
        d = "1";
        e = "2";
    }

    public hvb() {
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
        bundle.putInt(g69.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hvb) {
            hvb hvbVar = (hvb) obj;
            if (this.c == hvbVar.c && this.b == hvbVar.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public hvb(boolean z) {
        this.b = true;
        this.c = z;
    }
}
