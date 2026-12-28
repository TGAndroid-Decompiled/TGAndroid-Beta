package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class t2b extends FrameLayout {
    public final tza a;
    public final s2b b;
    public final s2b c;
    public final s2b d;
    public boolean e;
    public final bl2 f;
    public final RectF h;

    public t2b(Context context, wie wieVar, tza tzaVar) {
        super(context);
        this.f = new bl2((byte) 17);
        this.h = new RectF();
        this.a = tzaVar;
        s2b s2bVar = new s2b(context, wieVar);
        this.b = s2bVar;
        s2b s2bVar2 = new s2b(context, wieVar);
        this.c = s2bVar2;
        s2b s2bVar3 = new s2b(context, wieVar);
        this.d = s2bVar3;
        addView(s2bVar, nqh.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(s2bVar2, nqh.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(s2bVar3, nqh.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(j2b j2bVar, float f, boolean z, j2b j2bVar2, float f2, boolean z2, j2b j2bVar3, float f3, boolean z3) {
        float f4;
        tza tzaVar = this.a;
        s2b s2bVar = this.b;
        if (j2bVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            s2bVar.setVisibility(0);
            s2bVar.f(j2bVar.a, j2bVar.b, tzaVar);
            s2bVar.setTranslationY(nm.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            s2bVar.setVisibility(4);
        }
        s2b s2bVar2 = this.c;
        if (j2bVar2 != null) {
            if (z2) {
                f4 = Math.max(0.5f, f2);
            } else {
                f4 = f2;
            }
            float f5 = (f4 - 0.5f) / 1.5f;
            s2bVar2.setVisibility(0);
            s2bVar2.f(j2bVar2.a, j2bVar2.b, tzaVar);
            s2bVar2.setTranslationY(nm.M(36.0f) * f5);
            if (z2 && f5 <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ul(s2bVar2, (byte) 2));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            s2bVar2.setVisibility(4);
        }
        s2b s2bVar3 = this.d;
        if (j2bVar3 != null) {
            float f6 = f3;
            if (z3) {
                f6 = Math.max(0.5f, f6);
            }
            s2bVar3.setVisibility(0);
            s2bVar3.f(j2bVar3.a, j2bVar3.b, tzaVar);
            s2bVar3.setTranslationY(nm.M(36.0f) * ((f6 - 0.5f) / 1.5f));
            return;
        }
        s2bVar3.setVisibility(4);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, getWidth(), nm.M(8.0f));
        bl2 bl2Var = this.f;
        bl2Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - nm.M(8.0f), getWidth(), getHeight());
        bl2Var.l(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(37.66f), 1073741824));
    }
}
