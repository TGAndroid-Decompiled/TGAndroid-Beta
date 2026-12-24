package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class fp6 {
    public final Uri a;
    public final String b;

    public fp6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fp6)) {
            return false;
        }
        fp6 fp6Var = (fp6) obj;
        if (Objects.equals(this.a, fp6Var.a) && Objects.equals(this.b, fp6Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public fp6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
