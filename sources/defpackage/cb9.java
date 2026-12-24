package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
public final class cb9 extends Drawable {
    public final byte a;
    public final ShapeDrawable b;
    public final Rect c;

    public cb9(fza fzaVar) {
        this.a = (byte) 1;
        int M = cn.M(16.0f);
        int M2 = cn.M(16.0f);
        int i = l8c.X5;
        h8c h8cVar = fzaVar.c;
        this.b = l8c.a0(M, M2, l8c.s(l8c.u0(i, h8cVar), l8c.q1(0.04f, l8c.u0(l8c.A6, h8cVar))));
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

    public cb9(dza dzaVar) {
        this.a = (byte) 0;
        this.b = l8c.a0(cn.M(16.0f), cn.M(16.0f), 0);
        this.c = new Rect();
    }
}
