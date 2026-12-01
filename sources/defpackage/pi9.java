package defpackage;

import android.content.res.Resources;
import j$.util.Objects;
public final class pi9 {
    public final Resources a;
    public final Resources.Theme b;

    public pi9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pi9.class == obj.getClass()) {
            pi9 pi9Var = (pi9) obj;
            if (this.a.equals(pi9Var.a) && Objects.equals(this.b, pi9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
