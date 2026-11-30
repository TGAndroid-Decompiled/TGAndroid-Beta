package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class bxa extends FrameLayout {
    public final aua a;
    public final axa b;
    public final axa c;
    public final axa d;
    public boolean e;
    public final zm3 f;
    public final RectF h;

    public bxa(Context context, kqb kqbVar, aua auaVar) {
        super(context);
        this.f = new zm3((byte) 7);
        this.h = new RectF();
        this.a = auaVar;
        axa axaVar = new axa(context, kqbVar);
        this.b = axaVar;
        axa axaVar2 = new axa(context, kqbVar);
        this.c = axaVar2;
        axa axaVar3 = new axa(context, kqbVar);
        this.d = axaVar3;
        addView(axaVar, que.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(axaVar2, que.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(axaVar3, que.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(rwa rwaVar, float f, boolean z, rwa rwaVar2, float f2, boolean z2, rwa rwaVar3, float f3, boolean z3) {
        float f4;
        aua auaVar = this.a;
        axa axaVar = this.b;
        if (rwaVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            axaVar.setVisibility(0);
            axaVar.e(rwaVar.a, rwaVar.b, auaVar);
            axaVar.setTranslationY(gl.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            axaVar.setVisibility(4);
        }
        axa axaVar2 = this.c;
        if (rwaVar2 != null) {
            if (z2) {
                f4 = Math.max(0.5f, f2);
            } else {
                f4 = f2;
            }
            float f5 = (f4 - 0.5f) / 1.5f;
            axaVar2.setVisibility(0);
            axaVar2.e(rwaVar2.a, rwaVar2.b, auaVar);
            axaVar2.setTranslationY(gl.M(36.0f) * f5);
            if (z2 && f5 <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new nk(axaVar2, (byte) 1));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            axaVar2.setVisibility(4);
        }
        axa axaVar3 = this.d;
        if (rwaVar3 != null) {
            float f6 = f3;
            if (z3) {
                f6 = Math.max(0.5f, f6);
            }
            axaVar3.setVisibility(0);
            axaVar3.e(rwaVar3.a, rwaVar3.b, auaVar);
            axaVar3.setTranslationY(gl.M(36.0f) * ((f6 - 0.5f) / 1.5f));
            return;
        }
        axaVar3.setVisibility(4);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, getWidth(), gl.M(8.0f));
        zm3 zm3Var = this.f;
        zm3Var.r(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - gl.M(8.0f), getWidth(), getHeight());
        zm3Var.r(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(37.66f), 1073741824));
    }
}
