package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class qi6 {
    public final Uri a;
    public final String b;

    public qi6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qi6)) {
            return false;
        }
        qi6 qi6Var = (qi6) obj;
        if (Objects.equals(this.a, qi6Var.a) && Objects.equals(this.b, qi6Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public qi6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
