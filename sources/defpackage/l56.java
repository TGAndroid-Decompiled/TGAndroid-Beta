package defpackage;

import android.view.View;
public final class l56 implements View.OnLayoutChangeListener {
    public boolean a;

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        if (i4 - i2 > i3 - i) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.a) {
            pm.h3(new hp3(this));
            this.a = z;
        }
    }
}
