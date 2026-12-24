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
public final class oca extends Drawable {
    public final byte a;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public oca(View view, View view2, ora oraVar, int i) {
        this.a = (byte) 1;
        this.d = view;
        this.e = view2;
        this.f = oraVar;
        this.b = i;
        this.c = new RectF();
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                lj6 lj6Var = (lj6) obj4;
                if (this.b > 0) {
                    RectF rectF = cn.P;
                    rectF.set(getBounds());
                    float f = rectF.left;
                    CornerPathEffect cornerPathEffect = lj6.w;
                    rectF.left = f - (cn.M(5.0f) / 2.0f);
                    canvas.save();
                    canvas.saveLayerAlpha(rectF, this.b, 31);
                    int[] iArr = (int[]) obj3;
                    canvas.translate(iArr[0], iArr[1]);
                    canvas.drawPath(lj6Var, (Paint) obj2);
                    canvas.clipPath(lj6Var);
                    ((StaticLayout) obj).draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                Rect bounds = getBounds();
                RectF rectF2 = (RectF) obj4;
                rectF2.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
                ora oraVar = (ora) obj;
                l8c.H1((View) obj3, (View) obj2, oraVar);
                float f2 = this.b;
                canvas.drawRoundRect(rectF2, f2, f2, oraVar.b(1.0f, 1));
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

    public oca(lj6 lj6Var, int[] iArr, Paint paint, StaticLayout staticLayout) {
        this.a = (byte) 0;
        this.c = lj6Var;
        this.d = iArr;
        this.e = paint;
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
