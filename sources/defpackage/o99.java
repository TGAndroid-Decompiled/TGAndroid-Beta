package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
public final class o99 extends Drawable {
    public final byte a;
    public final ShapeDrawable b;
    public final Rect c;

    public o99(oxa oxaVar) {
        this.a = (byte) 1;
        int M = cm.M(16.0f);
        int M2 = cm.M(16.0f);
        f6c f6cVar = oxaVar.c;
        this.b = j6c.Z(M, M2, j6c.s(j6c.r0(f6cVar), j6c.p1(0.04f, j6c.u0(j6c.A6, f6cVar))));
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
                rect.inset(cm.M(2.0f), cm.M(8.0f));
                shapeDrawable.setBounds(rect);
                shapeDrawable.draw(canvas);
                return;
            default:
                rect.set(getBounds());
                rect.inset(cm.M(2.0f), cm.M(8.0f));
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

    public o99(mxa mxaVar) {
        this.a = (byte) 0;
        this.b = j6c.Z(cm.M(16.0f), cm.M(16.0f), 0);
        this.c = new Rect();
    }

    private final void a(ColorFilter colorFilter) {
    }

    private final void b(ColorFilter colorFilter) {
    }
}
