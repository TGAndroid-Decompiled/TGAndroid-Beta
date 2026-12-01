package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;
public class u7d extends t7d {
    public u7d(b8d b8dVar, WindowInsets windowInsets) {
        super(b8dVar, windowInsets);
    }

    @Override
    public b8d a() {
        return b8d.h(null, this.c.consumeDisplayCutout());
    }

    @Override
    public iq3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new iq3(displayCutout);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u7d)) {
            return false;
        }
        u7d u7dVar = (u7d) obj;
        if (Objects.equals(this.c, u7dVar.c) && Objects.equals(this.g, u7dVar.g) && s7d.B(this.h, u7dVar.h)) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }
}
