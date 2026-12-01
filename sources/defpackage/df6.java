package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class df6 {
    public final Uri a;
    public final String b;

    public df6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof df6)) {
            return false;
        }
        df6 df6Var = (df6) obj;
        if (Objects.equals(this.a, df6Var.a) && Objects.equals(this.b, df6Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public df6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
