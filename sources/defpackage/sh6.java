package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class sh6 {
    public final Uri a;
    public final String b;

    public sh6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sh6)) {
            return false;
        }
        sh6 sh6Var = (sh6) obj;
        if (Objects.equals(this.a, sh6Var.a) && Objects.equals(this.b, sh6Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public sh6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
