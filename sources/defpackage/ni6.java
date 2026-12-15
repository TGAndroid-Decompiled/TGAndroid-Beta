package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class ni6 {
    public final Uri a;
    public final String b;

    public ni6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ni6)) {
            return false;
        }
        ni6 ni6Var = (ni6) obj;
        if (Objects.equals(this.a, ni6Var.a) && Objects.equals(this.b, ni6Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public ni6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
