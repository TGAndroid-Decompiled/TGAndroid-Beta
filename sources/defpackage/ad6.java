package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class ad6 {
    public final Uri a;
    public final String b;

    public ad6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ad6)) {
            return false;
        }
        ad6 ad6Var = (ad6) obj;
        if (Objects.equals(this.a, ad6Var.a) && Objects.equals(this.b, ad6Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public ad6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
