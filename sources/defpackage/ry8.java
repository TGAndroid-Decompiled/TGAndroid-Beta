package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
public final class ry8 extends Drawable {
    public final byte a;
    public final ShapeDrawable b;
    public final Rect c;

    public ry8(sca scaVar) {
        this.a = (byte) 1;
        int M = pm.M(16.0f);
        int M2 = pm.M(16.0f);
        int i = ave.X5;
        wue wueVar = (wue) scaVar.d;
        this.b = ave.a0(M, M2, ave.s(ave.u0(i, wueVar), ave.q1(0.04f, ave.u0(ave.A6, wueVar))));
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
                rect.inset(pm.M(2.0f), pm.M(8.0f));
                shapeDrawable.setBounds(rect);
                shapeDrawable.draw(canvas);
                return;
            default:
                rect.set(getBounds());
                rect.inset(pm.M(2.0f), pm.M(8.0f));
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

    public ry8(sja sjaVar) {
        this.a = (byte) 0;
        this.b = ave.a0(pm.M(16.0f), pm.M(16.0f), 0);
        this.c = new Rect();
    }
}
