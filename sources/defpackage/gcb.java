package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class gcb extends FrameLayout {
    public final b9b a;
    public final fcb b;
    public final fcb c;
    public final fcb d;
    public boolean e;
    public final re3 f;
    public final RectF h;

    public gcb(Context context, f6c f6cVar, b9b b9bVar) {
        super(context);
        this.f = new re3((byte) 12);
        this.h = new RectF();
        this.a = b9bVar;
        fcb fcbVar = new fcb(context, f6cVar);
        this.b = fcbVar;
        fcb fcbVar2 = new fcb(context, f6cVar);
        this.c = fcbVar2;
        fcb fcbVar3 = new fcb(context, f6cVar);
        this.d = fcbVar3;
        addView(fcbVar, zdf.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(fcbVar2, zdf.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(fcbVar3, zdf.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(wbb wbbVar, float f, boolean z, wbb wbbVar2, float f2, boolean z2, wbb wbbVar3, float f3, boolean z3) {
        float f4;
        b9b b9bVar = this.a;
        fcb fcbVar = this.b;
        if (wbbVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            fcbVar.setVisibility(0);
            fcbVar.e(wbbVar.a, wbbVar.b, b9bVar);
            fcbVar.setTranslationY(cm.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            fcbVar.setVisibility(4);
        }
        fcb fcbVar2 = this.c;
        if (wbbVar2 != null) {
            if (z2) {
                f4 = Math.max(0.5f, f2);
            } else {
                f4 = f2;
            }
            float f5 = (f4 - 0.5f) / 1.5f;
            fcbVar2.setVisibility(0);
            fcbVar2.e(wbbVar2.a, wbbVar2.b, b9bVar);
            fcbVar2.setTranslationY(cm.M(36.0f) * f5);
            if (z2 && f5 <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new jl(fcbVar2, (byte) 2));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            fcbVar2.setVisibility(4);
        }
        fcb fcbVar3 = this.d;
        if (wbbVar3 != null) {
            float f6 = f3;
            if (z3) {
                f6 = Math.max(0.5f, f6);
            }
            fcbVar3.setVisibility(0);
            fcbVar3.e(wbbVar3.a, wbbVar3.b, b9bVar);
            fcbVar3.setTranslationY(cm.M(36.0f) * ((f6 - 0.5f) / 1.5f));
            return;
        }
        fcbVar3.setVisibility(4);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, getWidth(), cm.M(8.0f));
        re3 re3Var = this.f;
        re3Var.n(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - cm.M(8.0f), getWidth(), getHeight());
        re3Var.n(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(37.66f), 1073741824));
    }
}
