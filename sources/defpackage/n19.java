package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
public final class n19 extends Drawable {
    public final byte a;
    public final ShapeDrawable b;
    public final Rect c;

    public n19(coa coaVar) {
        this.a = (byte) 1;
        int M = am.M(16.0f);
        int M2 = am.M(16.0f);
        ewb ewbVar = coaVar.c;
        this.b = jwb.c0(M, M2, jwb.v(jwb.t0(ewbVar), jwb.r1(0.04f, jwb.w0(jwb.G6, ewbVar))));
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
                rect.inset(am.M(2.0f), am.M(8.0f));
                shapeDrawable.setBounds(rect);
                shapeDrawable.draw(canvas);
                return;
            default:
                rect.set(getBounds());
                rect.inset(am.M(2.0f), am.M(8.0f));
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

    public n19(aoa aoaVar) {
        this.a = (byte) 0;
        this.b = jwb.c0(am.M(16.0f), am.M(16.0f), 0);
        this.c = new Rect();
    }
}
