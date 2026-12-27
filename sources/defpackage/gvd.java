package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class gvd extends ik9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = ghe.a;
        d = "1";
        e = "2";
    }

    public gvd() {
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
        bundle.putInt(ik9.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gvd) {
            gvd gvdVar = (gvd) obj;
            if (this.c == gvdVar.c && this.b == gvdVar.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public gvd(boolean z) {
        this.b = true;
        this.c = z;
    }
}
