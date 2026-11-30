package defpackage;

import android.content.res.Resources;
import j$.util.Objects;
public final class oh9 {
    public final Resources a;
    public final Resources.Theme b;

    public oh9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && oh9.class == obj.getClass()) {
            oh9 oh9Var = (oh9) obj;
            if (this.a.equals(oh9Var.a) && Objects.equals(this.b, oh9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
