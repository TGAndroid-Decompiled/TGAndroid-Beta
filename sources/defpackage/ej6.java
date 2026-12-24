package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class ej6 {
    public final Uri a;
    public final String b;

    public ej6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ej6)) {
            return false;
        }
        ej6 ej6Var = (ej6) obj;
        if (Objects.equals(this.a, ej6Var.a) && Objects.equals(this.b, ej6Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public ej6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
