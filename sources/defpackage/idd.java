package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;
public class idd extends hdd {
    public idd(pdd pddVar, WindowInsets windowInsets) {
        super(pddVar, windowInsets);
    }

    @Override
    public pdd a() {
        return pdd.h(null, this.c.consumeDisplayCutout());
    }

    @Override
    public cs3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new cs3(displayCutout);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof idd)) {
            return false;
        }
        idd iddVar = (idd) obj;
        if (Objects.equals(this.c, iddVar.c) && Objects.equals(this.g, iddVar.g) && gdd.B(this.h, iddVar.h)) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }
}
