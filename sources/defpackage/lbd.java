package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;
public class lbd extends kbd {
    public lbd(sbd sbdVar, WindowInsets windowInsets) {
        super(sbdVar, windowInsets);
    }

    @Override
    public sbd a() {
        return sbd.h(null, this.c.consumeDisplayCutout());
    }

    @Override
    public mr3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new mr3(displayCutout);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lbd)) {
            return false;
        }
        lbd lbdVar = (lbd) obj;
        if (Objects.equals(this.c, lbdVar.c) && Objects.equals(this.g, lbdVar.g) && jbd.B(this.h, lbdVar.h)) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }
}
