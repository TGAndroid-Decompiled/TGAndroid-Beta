package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;
public class jbg extends ibg {
    public jbg(qbg qbgVar, WindowInsets windowInsets) {
        super(qbgVar, windowInsets);
    }

    @Override
    public qbg a() {
        return qbg.h(null, this.c.consumeDisplayCutout());
    }

    @Override
    public cr3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new cr3(displayCutout);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jbg)) {
            return false;
        }
        jbg jbgVar = (jbg) obj;
        if (Objects.equals(this.c, jbgVar.c) && Objects.equals(this.g, jbgVar.g) && hbg.B(this.h, jbgVar.h)) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }
}
