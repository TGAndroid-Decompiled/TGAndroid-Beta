package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;
public class kdd extends jdd {
    public kdd(rdd rddVar, WindowInsets windowInsets) {
        super(rddVar, windowInsets);
    }

    @Override
    public rdd a() {
        return rdd.h(null, this.c.consumeDisplayCutout());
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
        if (!(obj instanceof kdd)) {
            return false;
        }
        kdd kddVar = (kdd) obj;
        if (Objects.equals(this.c, kddVar.c) && Objects.equals(this.g, kddVar.g) && idd.B(this.h, kddVar.h)) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }
}
