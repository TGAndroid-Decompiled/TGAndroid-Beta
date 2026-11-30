package defpackage;

import android.view.DisplayCutout;
public final class mp3 {
    public final DisplayCutout a;

    public mp3(DisplayCutout displayCutout) {
        this.a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && mp3.class == obj.getClass()) {
            return this.a.equals(((mp3) obj).a);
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
