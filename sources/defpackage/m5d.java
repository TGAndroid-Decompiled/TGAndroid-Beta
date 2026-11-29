package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;
public class m5d extends l5d {
    public m5d(t5d t5dVar, WindowInsets windowInsets) {
        super(t5dVar, windowInsets);
    }

    @Override
    public t5d a() {
        return t5d.h(null, this.c.consumeDisplayCutout());
    }

    @Override
    public jq3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new jq3(displayCutout);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m5d)) {
            return false;
        }
        m5d m5dVar = (m5d) obj;
        if (Objects.equals(this.c, m5dVar.c) && Objects.equals(this.g, m5dVar.g) && k5d.B(this.h, m5dVar.h)) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }
}
