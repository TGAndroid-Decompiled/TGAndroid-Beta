package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class l4b extends FrameLayout {
    public final j1b a;
    public final k4b b;
    public final k4b c;
    public final k4b d;
    public boolean e;
    public final lp3 f;
    public final RectF h;

    public l4b(Context context, cyb cybVar, j1b j1bVar) {
        super(context);
        this.f = new lp3((byte) 8);
        this.h = new RectF();
        this.a = j1bVar;
        k4b k4bVar = new k4b(context, cybVar);
        this.b = k4bVar;
        k4b k4bVar2 = new k4b(context, cybVar);
        this.c = k4bVar2;
        k4b k4bVar3 = new k4b(context, cybVar);
        this.d = k4bVar3;
        addView(k4bVar, l3f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(k4bVar2, l3f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(k4bVar3, l3f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(b4b b4bVar, float f, boolean z, b4b b4bVar2, float f2, boolean z2, b4b b4bVar3, float f3, boolean z3) {
        float f4;
        j1b j1bVar = this.a;
        k4b k4bVar = this.b;
        if (b4bVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            k4bVar.setVisibility(0);
            k4bVar.e(b4bVar.a, b4bVar.b, j1bVar);
            k4bVar.setTranslationY(bm.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            k4bVar.setVisibility(4);
        }
        k4b k4bVar2 = this.c;
        if (b4bVar2 != null) {
            if (z2) {
                f4 = Math.max(0.5f, f2);
            } else {
                f4 = f2;
            }
            float f5 = (f4 - 0.5f) / 1.5f;
            k4bVar2.setVisibility(0);
            k4bVar2.e(b4bVar2.a, b4bVar2.b, j1bVar);
            k4bVar2.setTranslationY(bm.M(36.0f) * f5);
            if (z2 && f5 <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new il(k4bVar2, (byte) 1));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            k4bVar2.setVisibility(4);
        }
        k4b k4bVar3 = this.d;
        if (b4bVar3 != null) {
            float f6 = f3;
            if (z3) {
                f6 = Math.max(0.5f, f6);
            }
            k4bVar3.setVisibility(0);
            k4bVar3.e(b4bVar3.a, b4bVar3.b, j1bVar);
            k4bVar3.setTranslationY(bm.M(36.0f) * ((f6 - 0.5f) / 1.5f));
            return;
        }
        k4bVar3.setVisibility(4);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, getWidth(), bm.M(8.0f));
        lp3 lp3Var = this.f;
        lp3Var.q(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - bm.M(8.0f), getWidth(), getHeight());
        lp3Var.q(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(37.66f), 1073741824));
    }
}
