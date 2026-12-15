package defpackage;

import android.content.res.Resources;
import j$.util.Objects;
public final class rm9 {
    public final Resources a;
    public final Resources.Theme b;

    public rm9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rm9.class == obj.getClass()) {
            rm9 rm9Var = (rm9) obj;
            if (this.a.equals(rm9Var.a) && Objects.equals(this.b, rm9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
