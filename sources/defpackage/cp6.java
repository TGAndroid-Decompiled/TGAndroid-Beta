package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class cp6 {
    public final Uri a;
    public final String b;

    public cp6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cp6)) {
            return false;
        }
        cp6 cp6Var = (cp6) obj;
        if (Objects.equals(this.a, cp6Var.a) && Objects.equals(this.b, cp6Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public cp6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
