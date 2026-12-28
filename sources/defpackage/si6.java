package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class si6 {
    public final Uri a;
    public final String b;

    public si6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof si6)) {
            return false;
        }
        si6 si6Var = (si6) obj;
        if (Objects.equals(this.a, si6Var.a) && Objects.equals(this.b, si6Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public si6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
