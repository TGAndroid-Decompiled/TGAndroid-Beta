package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public abstract class vm8 extends Drawable {
    public final rq9 a;
    public int b;
    public int c = 255;

    public vm8(wue wueVar) {
        int u0 = ave.u0(ave.c6, wueVar);
        this.b = u0;
        this.a = ave.W(u0, 0, 0);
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
