package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class cf6 {
    public final Uri a;
    public final String b;

    public cf6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cf6)) {
            return false;
        }
        cf6 cf6Var = (cf6) obj;
        if (Objects.equals(this.a, cf6Var.a) && Objects.equals(this.b, cf6Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public cf6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
