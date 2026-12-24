package defpackage;

import android.content.res.Resources;
import j$.util.Objects;
public final class jv9 {
    public final Resources a;
    public final Resources.Theme b;

    public jv9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jv9.class == obj.getClass()) {
            jv9 jv9Var = (jv9) obj;
            if (this.a.equals(jv9Var.a) && Objects.equals(this.b, jv9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
