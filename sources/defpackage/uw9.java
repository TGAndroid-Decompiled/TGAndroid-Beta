package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.view.View;
public final class uw9 extends Drawable {
    public final byte a;
    public int b;
    public final Paint c;
    public final Object d;
    public final Object e;
    public final Object f;

    public uw9(View view, View view2, int i, Paint paint) {
        this.a = (byte) 1;
        this.e = view;
        this.f = view2;
        this.b = i;
        this.c = paint;
        this.d = new RectF();
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.a;
        Paint paint = this.c;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                i76 i76Var = (i76) obj3;
                if (this.b > 0) {
                    RectF rectF = gl.P;
                    rectF.set(getBounds());
                    float f = rectF.left;
                    CornerPathEffect cornerPathEffect = i76.w;
                    rectF.left = f - (gl.M(5.0f) / 2.0f);
                    canvas.save();
                    canvas.saveLayerAlpha(rectF, this.b, 31);
                    int[] iArr = (int[]) obj2;
                    canvas.translate(iArr[0], iArr[1]);
                    canvas.drawPath(i76Var, paint);
                    canvas.clipPath(i76Var);
                    ((StaticLayout) obj).draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                Rect bounds = getBounds();
                RectF rectF2 = (RectF) obj3;
                rectF2.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
                pqb.s((View) obj2, (View) obj, null);
                float f2 = this.b;
                if (paint == null) {
                    paint = pqb.T0("paintChatActionBackground");
                }
                canvas.drawRoundRect(rectF2, f2, f2, paint);
                if (pqb.b1()) {
                    canvas.drawRoundRect(rectF2, f2, f2, pqb.T0("paintChatActionBackgroundDarken"));
                    return;
                }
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
                this.b = i;
                return;
            default:
                return;
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        byte b = this.a;
    }

    public uw9(i76 i76Var, int[] iArr, Paint paint, StaticLayout staticLayout) {
        this.a = (byte) 0;
        this.d = i76Var;
        this.e = iArr;
        this.c = paint;
        this.f = staticLayout;
        this.b = 255;
    }

    private final void a(int i) {
    }

    private final void b(ColorFilter colorFilter) {
    }

    private final void c(ColorFilter colorFilter) {
    }
}
