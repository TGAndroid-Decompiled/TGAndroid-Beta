package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
public final class p09 extends Drawable {
    public final byte a;
    public final ShapeDrawable b;
    public final Rect c;

    public p09(ona onaVar) {
        this.a = (byte) 1;
        int M = ul.M(16.0f);
        int M2 = ul.M(16.0f);
        nvb nvbVar = onaVar.c;
        this.b = svb.c0(M, M2, svb.v(svb.t0(nvbVar), svb.r1(0.04f, svb.w0(svb.G6, nvbVar))));
        this.c = new Rect();
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.a;
        ShapeDrawable shapeDrawable = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                rect.set(getBounds());
                rect.inset(ul.M(2.0f), ul.M(8.0f));
                shapeDrawable.setBounds(rect);
                shapeDrawable.draw(canvas);
                return;
            default:
                rect.set(getBounds());
                rect.inset(ul.M(2.0f), ul.M(8.0f));
                shapeDrawable.setBounds(rect);
                shapeDrawable.draw(canvas);
                return;
        }
    }

    @Override
    public final int getOpacity() {
        byte b = this.a;
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        switch (this.a) {
            case 0:
                this.b.setAlpha(i);
                return;
            default:
                this.b.setAlpha(i);
                return;
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        byte b = this.a;
    }

    private final void a(ColorFilter colorFilter) {
    }

    private final void b(ColorFilter colorFilter) {
    }

    public p09(mna mnaVar) {
        this.a = (byte) 0;
        this.b = svb.c0(ul.M(16.0f), ul.M(16.0f), 0);
        this.c = new Rect();
    }
}
