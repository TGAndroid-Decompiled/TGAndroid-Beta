package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class kza extends FrameLayout {
    public final jwa a;
    public final jza b;
    public final jza c;
    public final jza d;
    public boolean e;
    public final un3 f;
    public final RectF h;

    public kza(Context context, vsb vsbVar, jwa jwaVar) {
        super(context);
        this.f = new un3((byte) 8);
        this.h = new RectF();
        this.a = jwaVar;
        jza jzaVar = new jza(context, vsbVar);
        this.b = jzaVar;
        jza jzaVar2 = new jza(context, vsbVar);
        this.c = jzaVar2;
        jza jzaVar3 = new jza(context, vsbVar);
        this.d = jzaVar3;
        addView(jzaVar, rxe.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(jzaVar2, rxe.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(jzaVar3, rxe.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(aza azaVar, float f, boolean z, aza azaVar2, float f2, boolean z2, aza azaVar3, float f3, boolean z3) {
        float f4;
        jwa jwaVar = this.a;
        jza jzaVar = this.b;
        if (azaVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            jzaVar.setVisibility(0);
            jzaVar.e(azaVar.a, azaVar.b, jwaVar);
            jzaVar.setTranslationY(gl.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            jzaVar.setVisibility(4);
        }
        jza jzaVar2 = this.c;
        if (azaVar2 != null) {
            if (z2) {
                f4 = Math.max(0.5f, f2);
            } else {
                f4 = f2;
            }
            float f5 = (f4 - 0.5f) / 1.5f;
            jzaVar2.setVisibility(0);
            jzaVar2.e(azaVar2.a, azaVar2.b, jwaVar);
            jzaVar2.setTranslationY(gl.M(36.0f) * f5);
            if (z2 && f5 <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new nk(jzaVar2, (byte) 1));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            jzaVar2.setVisibility(4);
        }
        jza jzaVar3 = this.d;
        if (azaVar3 != null) {
            float f6 = f3;
            if (z3) {
                f6 = Math.max(0.5f, f6);
            }
            jzaVar3.setVisibility(0);
            jzaVar3.e(azaVar3.a, azaVar3.b, jwaVar);
            jzaVar3.setTranslationY(gl.M(36.0f) * ((f6 - 0.5f) / 1.5f));
            return;
        }
        jzaVar3.setVisibility(4);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, getWidth(), gl.M(8.0f));
        un3 un3Var = this.f;
        un3Var.s(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - gl.M(8.0f), getWidth(), getHeight());
        un3Var.s(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(37.66f), 1073741824));
    }
}
