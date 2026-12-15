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
public final class i3a extends Drawable {
    public final byte a;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public i3a(View view, View view2, yha yhaVar, int i) {
        this.a = (byte) 1;
        this.d = view;
        this.e = view2;
        this.f = yhaVar;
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
                wc6 wc6Var = (wc6) obj4;
                if (this.b > 0) {
                    RectF rectF = bm.P;
                    rectF.set(getBounds());
                    float f = rectF.left;
                    CornerPathEffect cornerPathEffect = wc6.w;
                    rectF.left = f - (bm.M(5.0f) / 2.0f);
                    canvas.save();
                    canvas.saveLayerAlpha(rectF, this.b, 31);
                    int[] iArr = (int[]) obj3;
                    canvas.translate(iArr[0], iArr[1]);
                    canvas.drawPath(wc6Var, (Paint) obj2);
                    canvas.clipPath(wc6Var);
                    ((StaticLayout) obj).draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                Rect bounds = getBounds();
                RectF rectF2 = (RectF) obj4;
                rectF2.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
                yha yhaVar = (yha) obj;
                eyb.G1((View) obj3, (View) obj2, yhaVar);
                float f2 = this.b;
                canvas.drawRoundRect(rectF2, f2, f2, yhaVar.b(1.0f, 1));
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

    public i3a(wc6 wc6Var, int[] iArr, Paint paint, StaticLayout staticLayout) {
        this.a = (byte) 0;
        this.c = wc6Var;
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
