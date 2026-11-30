package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;
public class b5d extends a5d {
    public b5d(i5d i5dVar, WindowInsets windowInsets) {
        super(i5dVar, windowInsets);
    }

    @Override
    public i5d a() {
        return i5d.h(null, this.c.consumeDisplayCutout());
    }

    @Override
    public mp3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new mp3(displayCutout);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b5d)) {
            return false;
        }
        b5d b5dVar = (b5d) obj;
        if (Objects.equals(this.c, b5dVar.c) && Objects.equals(this.g, b5dVar.g) && z4d.B(this.h, b5dVar.h)) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }
}
