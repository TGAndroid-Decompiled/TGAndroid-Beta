package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class h0b extends FrameLayout {
    public final gxa a;
    public final g0b b;
    public final g0b c;
    public final g0b d;
    public boolean e;
    public final oo3 f;
    public final RectF h;

    public h0b(Context context, stb stbVar, gxa gxaVar) {
        super(context);
        this.f = new oo3((byte) 8);
        this.h = new RectF();
        this.a = gxaVar;
        g0b g0bVar = new g0b(context, stbVar);
        this.b = g0bVar;
        g0b g0bVar2 = new g0b(context, stbVar);
        this.c = g0bVar2;
        g0b g0bVar3 = new g0b(context, stbVar);
        this.d = g0bVar3;
        addView(g0bVar, sye.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(g0bVar2, sye.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(g0bVar3, sye.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(xza xzaVar, float f, boolean z, xza xzaVar2, float f2, boolean z2, xza xzaVar3, float f3, boolean z3) {
        float f4;
        gxa gxaVar = this.a;
        g0b g0bVar = this.b;
        if (xzaVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            g0bVar.setVisibility(0);
            g0bVar.e(xzaVar.a, xzaVar.b, gxaVar);
            g0bVar.setTranslationY(pl.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            g0bVar.setVisibility(4);
        }
        g0b g0bVar2 = this.c;
        if (xzaVar2 != null) {
            if (z2) {
                f4 = Math.max(0.5f, f2);
            } else {
                f4 = f2;
            }
            float f5 = (f4 - 0.5f) / 1.5f;
            g0bVar2.setVisibility(0);
            g0bVar2.e(xzaVar2.a, xzaVar2.b, gxaVar);
            g0bVar2.setTranslationY(pl.M(36.0f) * f5);
            if (z2 && f5 <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new wk(g0bVar2, (byte) 1));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            g0bVar2.setVisibility(4);
        }
        g0b g0bVar3 = this.d;
        if (xzaVar3 != null) {
            float f6 = f3;
            if (z3) {
                f6 = Math.max(0.5f, f6);
            }
            g0bVar3.setVisibility(0);
            g0bVar3.e(xzaVar3.a, xzaVar3.b, gxaVar);
            g0bVar3.setTranslationY(pl.M(36.0f) * ((f6 - 0.5f) / 1.5f));
            return;
        }
        g0bVar3.setVisibility(4);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, getWidth(), pl.M(8.0f));
        oo3 oo3Var = this.f;
        oo3Var.r(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - pl.M(8.0f), getWidth(), getHeight());
        oo3Var.r(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(37.66f), 1073741824));
    }
}
