package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class deb extends FrameLayout {
    public final zab a;
    public final ceb b;
    public final ceb c;
    public final ceb d;
    public boolean e;
    public final b73 f;
    public final RectF h;

    public deb(Context context, h8c h8cVar, zab zabVar) {
        super(context);
        this.f = new b73((byte) 13);
        this.h = new RectF();
        this.a = zabVar;
        ceb cebVar = new ceb(context, h8cVar);
        this.b = cebVar;
        ceb cebVar2 = new ceb(context, h8cVar);
        this.c = cebVar2;
        ceb cebVar3 = new ceb(context, h8cVar);
        this.d = cebVar3;
        addView(cebVar, mgf.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(cebVar2, mgf.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(cebVar3, mgf.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(tdb tdbVar, float f, boolean z, tdb tdbVar2, float f2, boolean z2, tdb tdbVar3, float f3, boolean z3) {
        float f4;
        zab zabVar = this.a;
        ceb cebVar = this.b;
        if (tdbVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            cebVar.setVisibility(0);
            cebVar.e(tdbVar.a, tdbVar.b, zabVar);
            cebVar.setTranslationY(cn.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            cebVar.setVisibility(4);
        }
        ceb cebVar2 = this.c;
        if (tdbVar2 != null) {
            if (z2) {
                f4 = Math.max(0.5f, f2);
            } else {
                f4 = f2;
            }
            float f5 = (f4 - 0.5f) / 1.5f;
            cebVar2.setVisibility(0);
            cebVar2.e(tdbVar2.a, tdbVar2.b, zabVar);
            cebVar2.setTranslationY(cn.M(36.0f) * f5);
            if (z2 && f5 <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new jm(cebVar2, (byte) 2));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            cebVar2.setVisibility(4);
        }
        ceb cebVar3 = this.d;
        if (tdbVar3 != null) {
            float f6 = f3;
            if (z3) {
                f6 = Math.max(0.5f, f6);
            }
            cebVar3.setVisibility(0);
            cebVar3.e(tdbVar3.a, tdbVar3.b, zabVar);
            cebVar3.setTranslationY(cn.M(36.0f) * ((f6 - 0.5f) / 1.5f));
            return;
        }
        cebVar3.setVisibility(4);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, getWidth(), cn.M(8.0f));
        b73 b73Var = this.f;
        b73Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - cn.M(8.0f), getWidth(), getHeight());
        b73Var.l(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(37.66f), 1073741824));
    }
}
