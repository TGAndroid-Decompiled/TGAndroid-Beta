package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;
public class sad extends rad {
    public sad(zad zadVar, WindowInsets windowInsets) {
        super(zadVar, windowInsets);
    }

    @Override
    public zad a() {
        return zad.h(null, this.c.consumeDisplayCutout());
    }

    @Override
    public jr3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new jr3(displayCutout);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sad)) {
            return false;
        }
        sad sadVar = (sad) obj;
        if (Objects.equals(this.c, sadVar.c) && Objects.equals(this.g, sadVar.g) && qad.B(this.h, sadVar.h)) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }
}
