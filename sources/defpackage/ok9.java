package defpackage;

import android.content.res.Resources;
import j$.util.Objects;
public final class ok9 {
    public final Resources a;
    public final Resources.Theme b;

    public ok9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ok9.class == obj.getClass()) {
            ok9 ok9Var = (ok9) obj;
            if (this.a.equals(ok9Var.a) && Objects.equals(this.b, ok9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
