package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;
public class dbd extends cbd {
    public dbd(kbd kbdVar, WindowInsets windowInsets) {
        super(kbdVar, windowInsets);
    }

    @Override
    public kbd a() {
        return kbd.h(null, this.c.consumeDisplayCutout());
    }

    @Override
    public lr3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new lr3(displayCutout);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dbd)) {
            return false;
        }
        dbd dbdVar = (dbd) obj;
        if (Objects.equals(this.c, dbdVar.c) && Objects.equals(this.g, dbdVar.g) && bbd.B(this.h, dbdVar.h)) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }
}
