package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class nj6 {
    public final Uri a;
    public final String b;

    public nj6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nj6)) {
            return false;
        }
        nj6 nj6Var = (nj6) obj;
        if (Objects.equals(this.a, nj6Var.a) && Objects.equals(this.b, nj6Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public nj6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
