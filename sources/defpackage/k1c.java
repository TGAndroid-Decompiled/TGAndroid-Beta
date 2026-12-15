package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class k1c extends rb9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = gmc.a;
        d = "1";
        e = "2";
    }

    public k1c() {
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
        bundle.putInt(rb9.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k1c) {
            k1c k1cVar = (k1c) obj;
            if (this.c == k1cVar.c && this.b == k1cVar.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public k1c(boolean z) {
        this.b = true;
        this.c = z;
    }
}
