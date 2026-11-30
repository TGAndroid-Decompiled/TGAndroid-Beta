package defpackage;

import android.view.View;
public final class cb8 extends View {
    public int a;

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(tn8.E(2.0f, this.a, 1073741824), tn8.E(2.0f, this.a, 1073741824));
    }

    public void setItemSize(int i) {
        this.a = i;
    }
}
