package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class fe6 {
    public final Uri a;
    public final String b;

    public fe6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fe6)) {
            return false;
        }
        fe6 fe6Var = (fe6) obj;
        if (Objects.equals(this.a, fe6Var.a) && Objects.equals(this.b, fe6Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public fe6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
