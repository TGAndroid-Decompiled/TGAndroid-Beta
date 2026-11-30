package defpackage;

import android.content.res.Resources;
import j$.util.Objects;
public final class hg9 {
    public final Resources a;
    public final Resources.Theme b;

    public hg9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hg9.class == obj.getClass()) {
            hg9 hg9Var = (hg9) obj;
            if (this.a.equals(hg9Var.a) && Objects.equals(this.b, hg9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
