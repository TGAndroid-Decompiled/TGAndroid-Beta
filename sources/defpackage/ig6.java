package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class ig6 {
    public final Uri a;
    public final String b;

    public ig6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ig6)) {
            return false;
        }
        ig6 ig6Var = (ig6) obj;
        if (Objects.equals(this.a, ig6Var.a) && Objects.equals(this.b, ig6Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public ig6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
