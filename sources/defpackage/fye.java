package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class fye extends s79 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = pjf.a;
        d = "1";
        e = "2";
    }

    public fye() {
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
        bundle.putInt(s79.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fye) {
            fye fyeVar = (fye) obj;
            if (this.c == fyeVar.c && this.b == fyeVar.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public fye(boolean z) {
        this.b = true;
        this.c = z;
    }
}
