package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class uac extends nj9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = swc.a;
        d = "1";
        e = "2";
    }

    public uac() {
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
        bundle.putInt(nj9.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof uac) {
            uac uacVar = (uac) obj;
            if (this.c == uacVar.c && this.b == uacVar.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public uac(boolean z) {
        this.b = true;
        this.c = z;
    }
}
