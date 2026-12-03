package defpackage;

import android.content.res.Resources;
import j$.util.Objects;
public final class hj9 {
    public final Resources a;
    public final Resources.Theme b;

    public hj9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hj9.class == obj.getClass()) {
            hj9 hj9Var = (hj9) obj;
            if (this.a.equals(hj9Var.a) && Objects.equals(this.b, hj9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
