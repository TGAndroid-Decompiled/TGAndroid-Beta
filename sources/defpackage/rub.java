package defpackage;

import java.util.Arrays;
public final class rub implements xo {
    public static final rub b = new rub(null);
    public final String a;

    public rub(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rub)) {
            return false;
        }
        return l6f.a(this.a, ((rub) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
