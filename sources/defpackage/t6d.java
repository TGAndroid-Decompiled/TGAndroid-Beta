package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;
public class t6d extends s6d {
    public t6d(a7d a7dVar, WindowInsets windowInsets) {
        super(a7dVar, windowInsets);
    }

    @Override
    public a7d a() {
        return a7d.h(null, this.c.consumeDisplayCutout());
    }

    @Override
    public pp3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new pp3(displayCutout);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t6d)) {
            return false;
        }
        t6d t6dVar = (t6d) obj;
        if (Objects.equals(this.c, t6dVar.c) && Objects.equals(this.g, t6dVar.g) && r6d.B(this.h, t6dVar.h)) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }
}
