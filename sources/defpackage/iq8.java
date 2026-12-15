package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public abstract class iq8 extends Drawable {
    public final zv9 a;
    public int b;
    public int c = 255;

    public iq8(cyb cybVar) {
        int u0 = gyb.u0(gyb.c6, cybVar);
        this.b = u0;
        this.a = gyb.V(u0, 0, 0);
    }

    public abstract void a(int i);

    @Override
    public final int getAlpha() {
        return this.c;
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    @Override
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.a.setBounds(rect);
    }

    @Override
    public final void setAlpha(int i) {
        if (this.c != i) {
            this.c = i;
            a(i);
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
