package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class m4b extends FrameLayout {
    public final n1b a;
    public final l4b b;
    public final l4b c;
    public final l4b d;
    public boolean e;
    public final cl2 f;
    public final RectF h;

    public m4b(Context context, ule uleVar, n1b n1bVar) {
        super(context);
        this.f = new cl2((byte) 17);
        this.h = new RectF();
        this.a = n1bVar;
        l4b l4bVar = new l4b(context, uleVar);
        this.b = l4bVar;
        l4b l4bVar2 = new l4b(context, uleVar);
        this.c = l4bVar2;
        l4b l4bVar3 = new l4b(context, uleVar);
        this.d = l4bVar3;
        addView(l4bVar, euh.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(l4bVar2, euh.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(l4bVar3, euh.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(c4b c4bVar, float f, boolean z, c4b c4bVar2, float f2, boolean z2, c4b c4bVar3, float f3, boolean z3) {
        float f4;
        n1b n1bVar = this.a;
        l4b l4bVar = this.b;
        if (c4bVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            l4bVar.setVisibility(0);
            l4bVar.f(c4bVar.a, c4bVar.b, n1bVar);
            l4bVar.setTranslationY(nm.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            l4bVar.setVisibility(4);
        }
        l4b l4bVar2 = this.c;
        if (c4bVar2 != null) {
            if (z2) {
                f4 = Math.max(0.5f, f2);
            } else {
                f4 = f2;
            }
            float f5 = (f4 - 0.5f) / 1.5f;
            l4bVar2.setVisibility(0);
            l4bVar2.f(c4bVar2.a, c4bVar2.b, n1bVar);
            l4bVar2.setTranslationY(nm.M(36.0f) * f5);
            if (z2 && f5 <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ul(l4bVar2, (byte) 2));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            l4bVar2.setVisibility(4);
        }
        l4b l4bVar3 = this.d;
        if (c4bVar3 != null) {
            float f6 = f3;
            if (z3) {
                f6 = Math.max(0.5f, f6);
            }
            l4bVar3.setVisibility(0);
            l4bVar3.f(c4bVar3.a, c4bVar3.b, n1bVar);
            l4bVar3.setTranslationY(nm.M(36.0f) * ((f6 - 0.5f) / 1.5f));
            return;
        }
        l4bVar3.setVisibility(4);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, getWidth(), nm.M(8.0f));
        cl2 cl2Var = this.f;
        cl2Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - nm.M(8.0f), getWidth(), getHeight());
        cl2Var.l(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(37.66f), 1073741824));
    }
}
