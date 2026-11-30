package defpackage;

import android.view.View;
public final class i4a implements View.OnLayoutChangeListener {
    public final m4a a;

    public i4a(m4a m4aVar) {
        this.a = m4aVar;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.a.b1();
    }
}
