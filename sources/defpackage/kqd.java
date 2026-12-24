package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;
public class kqd extends jqd {
    public kqd(rqd rqdVar, WindowInsets windowInsets) {
        super(rqdVar, windowInsets);
    }

    @Override
    public rqd a() {
        return rqd.h(null, this.c.consumeDisplayCutout());
    }

    @Override
    public yv3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new yv3(displayCutout);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kqd)) {
            return false;
        }
        kqd kqdVar = (kqd) obj;
        if (Objects.equals(this.c, kqdVar.c) && Objects.equals(this.g, kqdVar.g) && iqd.B(this.h, kqdVar.h)) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }
}
