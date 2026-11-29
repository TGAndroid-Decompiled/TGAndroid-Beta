package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class vd6 {
    public final Uri a;
    public final String b;

    public vd6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vd6)) {
            return false;
        }
        vd6 vd6Var = (vd6) obj;
        if (Objects.equals(this.a, vd6Var.a) && Objects.equals(this.b, vd6Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public vd6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
