package defpackage;

import android.view.DisplayCutout;
public final class pp3 {
    public final DisplayCutout a;

    public pp3(DisplayCutout displayCutout) {
        this.a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pp3.class == obj.getClass()) {
            return this.a.equals(((pp3) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.a + "}";
    }
}
