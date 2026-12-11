package defpackage;

import android.content.res.Resources;
import j$.util.Objects;
public final class ll9 {
    public final Resources a;
    public final Resources.Theme b;

    public ll9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ll9.class == obj.getClass()) {
            ll9 ll9Var = (ll9) obj;
            if (this.a.equals(ll9Var.a) && Objects.equals(this.b, ll9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
