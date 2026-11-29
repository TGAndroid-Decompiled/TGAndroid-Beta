package defpackage;

import android.content.res.Resources;
import j$.util.Objects;
public final class rg9 {
    public final Resources a;
    public final Resources.Theme b;

    public rg9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rg9.class == obj.getClass()) {
            rg9 rg9Var = (rg9) obj;
            if (this.a.equals(rg9Var.a) && Objects.equals(this.b, rg9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
