package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class aac extends ti9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = ovc.a;
        d = "1";
        e = "2";
    }

    public aac() {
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
        bundle.putInt(ti9.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof aac) {
            aac aacVar = (aac) obj;
            if (this.c == aacVar.c && this.b == aacVar.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public aac(boolean z) {
        this.b = true;
        this.c = z;
    }
}
