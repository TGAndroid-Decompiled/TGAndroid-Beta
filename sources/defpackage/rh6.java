package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class rh6 {
    public final Uri a;
    public final String b;

    public rh6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rh6)) {
            return false;
        }
        rh6 rh6Var = (rh6) obj;
        if (Objects.equals(this.a, rh6Var.a) && Objects.equals(this.b, rh6Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public rh6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
