package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
public final class da9 extends Drawable {
    public final byte a;
    public final ShapeDrawable b;
    public final Rect c;

    public da9(fya fyaVar) {
        this.a = (byte) 1;
        int M = cn.M(16.0f);
        int M2 = cn.M(16.0f);
        int i = d7c.X5;
        z6c z6cVar = fyaVar.c;
        this.b = d7c.a0(M, M2, d7c.s(d7c.u0(i, z6cVar), d7c.q1(0.04f, d7c.u0(d7c.A6, z6cVar))));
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
                rect.inset(cn.M(2.0f), cn.M(8.0f));
                shapeDrawable.setBounds(rect);
                shapeDrawable.draw(canvas);
                return;
            default:
                rect.set(getBounds());
                rect.inset(cn.M(2.0f), cn.M(8.0f));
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

    public da9(dya dyaVar) {
        this.a = (byte) 0;
        this.b = d7c.a0(cn.M(16.0f), cn.M(16.0f), 0);
        this.c = new Rect();
    }
}
