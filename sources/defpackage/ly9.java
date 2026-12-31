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
public final class ly9 extends Drawable {
    public final byte a;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ly9(View view, View view2, qca qcaVar, int i) {
        this.a = (byte) 1;
        this.d = view;
        this.e = view2;
        this.f = qcaVar;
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
                q96 q96Var = (q96) obj4;
                if (this.b > 0) {
                    RectF rectF = pm.P;
                    rectF.set(getBounds());
                    float f = rectF.left;
                    CornerPathEffect cornerPathEffect = q96.w;
                    rectF.left = f - (pm.M(5.0f) / 2.0f);
                    canvas.save();
                    canvas.saveLayerAlpha(rectF, this.b, 31);
                    int[] iArr = (int[]) obj3;
                    canvas.translate(iArr[0], iArr[1]);
                    canvas.drawPath(q96Var, (Paint) obj2);
                    canvas.clipPath(q96Var);
                    ((StaticLayout) obj).draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                Rect bounds = getBounds();
                RectF rectF2 = (RectF) obj4;
                rectF2.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
                qca qcaVar = (qca) obj;
                ave.H1((View) obj3, (View) obj2, qcaVar);
                float f2 = this.b;
                canvas.drawRoundRect(rectF2, f2, f2, qcaVar.b(1.0f, 1));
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

    public ly9(q96 q96Var, int[] iArr, Paint paint, StaticLayout staticLayout) {
        this.a = (byte) 0;
        this.c = q96Var;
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
