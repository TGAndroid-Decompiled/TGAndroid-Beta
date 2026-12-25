package defpackage;

import android.content.res.Resources;
import j$.util.Objects;
public final class ju9 {
    public final Resources a;
    public final Resources.Theme b;

    public ju9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ju9.class == obj.getClass()) {
            ju9 ju9Var = (ju9) obj;
            if (this.a.equals(ju9Var.a) && Objects.equals(this.b, ju9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
