package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
public final class f29 extends Drawable {
    public final byte a;
    public final ShapeDrawable b;
    public final Rect c;

    public f29(ewf ewfVar) {
        this.a = (byte) 1;
        int M = nm.M(16.0f);
        int M2 = nm.M(16.0f);
        int i = aje.X5;
        wie wieVar = (wie) ewfVar.d;
        this.b = aje.a0(M, M2, aje.s(aje.u0(i, wieVar), aje.q1(0.04f, aje.u0(aje.A6, wieVar))));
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
                rect.inset(nm.M(2.0f), nm.M(8.0f));
                shapeDrawable.setBounds(rect);
                shapeDrawable.draw(canvas);
                return;
            default:
                rect.set(getBounds());
                rect.inset(nm.M(2.0f), nm.M(8.0f));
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

    public f29(loa loaVar) {
        this.a = (byte) 0;
        this.b = aje.a0(nm.M(16.0f), nm.M(16.0f), 0);
        this.c = new Rect();
    }
}
