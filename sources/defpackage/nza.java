package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class nza extends FrameLayout {
    public final mwa a;
    public final mza b;
    public final mza c;
    public final mza d;
    public boolean e;
    public final vn3 f;
    public final RectF h;

    public nza(Context context, ysb ysbVar, mwa mwaVar) {
        super(context);
        this.f = new vn3((byte) 8);
        this.h = new RectF();
        this.a = mwaVar;
        mza mzaVar = new mza(context, ysbVar);
        this.b = mzaVar;
        mza mzaVar2 = new mza(context, ysbVar);
        this.c = mzaVar2;
        mza mzaVar3 = new mza(context, ysbVar);
        this.d = mzaVar3;
        addView(mzaVar, uxe.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(mzaVar2, uxe.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(mzaVar3, uxe.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(dza dzaVar, float f, boolean z, dza dzaVar2, float f2, boolean z2, dza dzaVar3, float f3, boolean z3) {
        float f4;
        mwa mwaVar = this.a;
        mza mzaVar = this.b;
        if (dzaVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            mzaVar.setVisibility(0);
            mzaVar.e(dzaVar.a, dzaVar.b, mwaVar);
            mzaVar.setTranslationY(gl.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            mzaVar.setVisibility(4);
        }
        mza mzaVar2 = this.c;
        if (dzaVar2 != null) {
            if (z2) {
                f4 = Math.max(0.5f, f2);
            } else {
                f4 = f2;
            }
            float f5 = (f4 - 0.5f) / 1.5f;
            mzaVar2.setVisibility(0);
            mzaVar2.e(dzaVar2.a, dzaVar2.b, mwaVar);
            mzaVar2.setTranslationY(gl.M(36.0f) * f5);
            if (z2 && f5 <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new nk(mzaVar2, (byte) 1));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            mzaVar2.setVisibility(4);
        }
        mza mzaVar3 = this.d;
        if (dzaVar3 != null) {
            float f6 = f3;
            if (z3) {
                f6 = Math.max(0.5f, f6);
            }
            mzaVar3.setVisibility(0);
            mzaVar3.e(dzaVar3.a, dzaVar3.b, mwaVar);
            mzaVar3.setTranslationY(gl.M(36.0f) * ((f6 - 0.5f) / 1.5f));
            return;
        }
        mzaVar3.setVisibility(4);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, getWidth(), gl.M(8.0f));
        vn3 vn3Var = this.f;
        vn3Var.s(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - gl.M(8.0f), getWidth(), getHeight());
        vn3Var.s(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(37.66f), 1073741824));
    }
}
