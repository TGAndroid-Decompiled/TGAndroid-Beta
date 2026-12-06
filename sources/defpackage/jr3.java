package defpackage;

import android.view.DisplayCutout;
public final class jr3 {
    public final DisplayCutout a;

    public jr3(DisplayCutout displayCutout) {
        this.a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jr3.class == obj.getClass()) {
            return this.a.equals(((jr3) obj).a);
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
