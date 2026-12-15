package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;
public class gdd extends fdd {
    public gdd(ndd nddVar, WindowInsets windowInsets) {
        super(nddVar, windowInsets);
    }

    @Override
    public ndd a() {
        return ndd.h(null, this.c.consumeDisplayCutout());
    }

    @Override
    public bs3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new bs3(displayCutout);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gdd)) {
            return false;
        }
        gdd gddVar = (gdd) obj;
        if (Objects.equals(this.c, gddVar.c) && Objects.equals(this.g, gddVar.g) && edd.B(this.h, gddVar.h)) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }
}
