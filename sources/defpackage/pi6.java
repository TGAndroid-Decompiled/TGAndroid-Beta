package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class pi6 {
    public final Uri a;
    public final String b;

    public pi6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pi6)) {
            return false;
        }
        pi6 pi6Var = (pi6) obj;
        if (Objects.equals(this.a, pi6Var.a) && Objects.equals(this.b, pi6Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public pi6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
