package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;
public class bpd extends apd {
    public bpd(ipd ipdVar, WindowInsets windowInsets) {
        super(ipdVar, windowInsets);
    }

    @Override
    public ipd a() {
        return ipd.h(null, this.c.consumeDisplayCutout());
    }

    @Override
    public wv3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new wv3(displayCutout);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bpd)) {
            return false;
        }
        bpd bpdVar = (bpd) obj;
        if (Objects.equals(this.c, bpdVar.c) && Objects.equals(this.g, bpdVar.g) && zod.B(this.h, bpdVar.h)) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }
}
