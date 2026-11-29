package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class jxa extends FrameLayout {
    public final jua a;
    public final ixa b;
    public final ixa c;
    public final ixa d;
    public boolean e;
    public final wn3 f;
    public final RectF h;

    public jxa(Context context, wqb wqbVar, jua juaVar) {
        super(context);
        this.f = new wn3((byte) 8);
        this.h = new RectF();
        this.a = juaVar;
        ixa ixaVar = new ixa(context, wqbVar);
        this.b = ixaVar;
        ixa ixaVar2 = new ixa(context, wqbVar);
        this.c = ixaVar2;
        ixa ixaVar3 = new ixa(context, wqbVar);
        this.d = ixaVar3;
        addView(ixaVar, dve.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(ixaVar2, dve.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(ixaVar3, dve.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(zwa zwaVar, float f, boolean z, zwa zwaVar2, float f2, boolean z2, zwa zwaVar3, float f3, boolean z3) {
        float f4;
        jua juaVar = this.a;
        ixa ixaVar = this.b;
        if (zwaVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            ixaVar.setVisibility(0);
            ixaVar.e(zwaVar.a, zwaVar.b, juaVar);
            ixaVar.setTranslationY(hm.L(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            ixaVar.setVisibility(4);
        }
        ixa ixaVar2 = this.c;
        if (zwaVar2 != null) {
            if (z2) {
                f4 = Math.max(0.5f, f2);
            } else {
                f4 = f2;
            }
            float f5 = (f4 - 0.5f) / 1.5f;
            ixaVar2.setVisibility(0);
            ixaVar2.e(zwaVar2.a, zwaVar2.b, juaVar);
            ixaVar2.setTranslationY(hm.L(36.0f) * f5);
            if (z2 && f5 <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ol(ixaVar2, (byte) 1));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            ixaVar2.setVisibility(4);
        }
        ixa ixaVar3 = this.d;
        if (zwaVar3 != null) {
            float f6 = f3;
            if (z3) {
                f6 = Math.max(0.5f, f6);
            }
            ixaVar3.setVisibility(0);
            ixaVar3.e(zwaVar3.a, zwaVar3.b, juaVar);
            ixaVar3.setTranslationY(hm.L(36.0f) * ((f6 - 0.5f) / 1.5f));
            return;
        }
        ixaVar3.setVisibility(4);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, getWidth(), hm.L(8.0f));
        wn3 wn3Var = this.f;
        wn3Var.r(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - hm.L(8.0f), getWidth(), getHeight());
        wn3Var.r(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(37.66f), 1073741824));
    }
}
