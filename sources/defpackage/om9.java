package defpackage;

import android.content.res.Resources;
import j$.util.Objects;
public final class om9 {
    public final Resources a;
    public final Resources.Theme b;

    public om9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && om9.class == obj.getClass()) {
            om9 om9Var = (om9) obj;
            if (this.a.equals(om9Var.a) && Objects.equals(this.b, om9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
