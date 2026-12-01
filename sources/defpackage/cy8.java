package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
public final class cy8 extends Drawable {
    public final byte a;
    public final ShapeDrawable b;
    public final Rect c;

    public cy8(bla blaVar) {
        this.a = (byte) 1;
        int M = gl.M(16.0f);
        int M2 = gl.M(16.0f);
        int i = zsb.d6;
        vsb vsbVar = blaVar.c;
        this.b = zsb.c0(M, M2, zsb.v(zsb.v0(i, vsbVar), zsb.p1(0.04f, zsb.v0(zsb.G6, vsbVar))));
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
                rect.inset(gl.M(2.0f), gl.M(8.0f));
                shapeDrawable.setBounds(rect);
                shapeDrawable.draw(canvas);
                return;
            default:
                rect.set(getBounds());
                rect.inset(gl.M(2.0f), gl.M(8.0f));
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

    public cy8(yka ykaVar) {
        this.a = (byte) 0;
        this.b = zsb.c0(gl.M(16.0f), gl.M(16.0f), 0);
        this.c = new Rect();
    }
}
