package defpackage;

import android.view.View;
public final class rf8 extends View {
    public int a;

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(js8.B(2.0f, this.a, 1073741824), js8.B(2.0f, this.a, 1073741824));
    }

    public void setItemSize(int i) {
        this.a = i;
    }
}
