package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class jya extends FrameLayout {
    public final iva a;
    public final iya b;
    public final iya c;
    public final iya d;
    public boolean e;
    public final cn3 f;
    public final RectF h;

    public jya(Context context, trb trbVar, iva ivaVar) {
        super(context);
        this.f = new cn3((byte) 8);
        this.h = new RectF();
        this.a = ivaVar;
        iya iyaVar = new iya(context, trbVar);
        this.b = iyaVar;
        iya iyaVar2 = new iya(context, trbVar);
        this.c = iyaVar2;
        iya iyaVar3 = new iya(context, trbVar);
        this.d = iyaVar3;
        addView(iyaVar, rwe.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(iyaVar2, rwe.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(iyaVar3, rwe.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(zxa zxaVar, float f, boolean z, zxa zxaVar2, float f2, boolean z2, zxa zxaVar3, float f3, boolean z3) {
        float f4;
        iva ivaVar = this.a;
        iya iyaVar = this.b;
        if (zxaVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            iyaVar.setVisibility(0);
            iyaVar.e(zxaVar.a, zxaVar.b, ivaVar);
            iyaVar.setTranslationY(hl.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            iyaVar.setVisibility(4);
        }
        iya iyaVar2 = this.c;
        if (zxaVar2 != null) {
            if (z2) {
                f4 = Math.max(0.5f, f2);
            } else {
                f4 = f2;
            }
            float f5 = (f4 - 0.5f) / 1.5f;
            iyaVar2.setVisibility(0);
            iyaVar2.e(zxaVar2.a, zxaVar2.b, ivaVar);
            iyaVar2.setTranslationY(hl.M(36.0f) * f5);
            if (z2 && f5 <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ok(iyaVar2, (byte) 1));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            iyaVar2.setVisibility(4);
        }
        iya iyaVar3 = this.d;
        if (zxaVar3 != null) {
            float f6 = f3;
            if (z3) {
                f6 = Math.max(0.5f, f6);
            }
            iyaVar3.setVisibility(0);
            iyaVar3.e(zxaVar3.a, zxaVar3.b, ivaVar);
            iyaVar3.setTranslationY(hl.M(36.0f) * ((f6 - 0.5f) / 1.5f));
            return;
        }
        iyaVar3.setVisibility(4);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, getWidth(), hl.M(8.0f));
        cn3 cn3Var = this.f;
        cn3Var.r(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - hl.M(8.0f), getWidth(), getHeight());
        cn3Var.r(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(37.66f), 1073741824));
    }
}
