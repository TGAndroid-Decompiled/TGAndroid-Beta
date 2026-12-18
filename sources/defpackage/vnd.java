package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;
public class vnd extends und {
    public vnd(cod codVar, WindowInsets windowInsets) {
        super(codVar, windowInsets);
    }

    @Override
    public cod a() {
        return cod.h(null, this.c.consumeDisplayCutout());
    }

    @Override
    public ru3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new ru3(displayCutout);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vnd)) {
            return false;
        }
        vnd vndVar = (vnd) obj;
        if (Objects.equals(this.c, vndVar.c) && Objects.equals(this.g, vndVar.g) && tnd.B(this.h, vndVar.h)) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }
}
