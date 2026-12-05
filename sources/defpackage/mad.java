package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;
public class mad extends lad {
    public mad(tad tadVar, WindowInsets windowInsets) {
        super(tadVar, windowInsets);
    }

    @Override
    public tad a() {
        return tad.h(null, this.c.consumeDisplayCutout());
    }

    @Override
    public er3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new er3(displayCutout);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mad)) {
            return false;
        }
        mad madVar = (mad) obj;
        if (Objects.equals(this.c, madVar.c) && Objects.equals(this.g, madVar.g) && kad.B(this.h, madVar.h)) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }
}
