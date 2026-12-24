package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
public final class l49 extends Drawable {
    public final byte a;
    public final ShapeDrawable b;
    public final Rect c;

    public l49(ora oraVar) {
        this.a = (byte) 1;
        int M = bm.M(16.0f);
        int M2 = bm.M(16.0f);
        int i = p0c.X5;
        k0c k0cVar = oraVar.c;
        this.b = p0c.a0(M, M2, p0c.s(p0c.u0(i, k0cVar), p0c.p1(0.04f, p0c.u0(p0c.A6, k0cVar))));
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
                rect.inset(bm.M(2.0f), bm.M(8.0f));
                shapeDrawable.setBounds(rect);
                shapeDrawable.draw(canvas);
                return;
            default:
                rect.set(getBounds());
                rect.inset(bm.M(2.0f), bm.M(8.0f));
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

    public l49(mra mraVar) {
        this.a = (byte) 0;
        this.b = p0c.a0(bm.M(16.0f), bm.M(16.0f), 0);
        this.c = new Rect();
    }
}
