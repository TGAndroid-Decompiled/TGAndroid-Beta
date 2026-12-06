package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class ng6 {
    public final Uri a;
    public final String b;

    public ng6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ng6)) {
            return false;
        }
        ng6 ng6Var = (ng6) obj;
        if (Objects.equals(this.a, ng6Var.a) && Objects.equals(this.b, ng6Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public ng6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
