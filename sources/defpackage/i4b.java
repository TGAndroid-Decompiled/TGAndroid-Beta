package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class i4b extends FrameLayout {
    public final g1b a;
    public final h4b b;
    public final h4b c;
    public final h4b d;
    public boolean e;
    public final lp3 f;
    public final RectF h;

    public i4b(Context context, yxb yxbVar, g1b g1bVar) {
        super(context);
        this.f = new lp3((byte) 8);
        this.h = new RectF();
        this.a = g1bVar;
        h4b h4bVar = new h4b(context, yxbVar);
        this.b = h4bVar;
        h4b h4bVar2 = new h4b(context, yxbVar);
        this.c = h4bVar2;
        h4b h4bVar3 = new h4b(context, yxbVar);
        this.d = h4bVar3;
        addView(h4bVar, h3f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(h4bVar2, h3f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(h4bVar3, h3f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(y3b y3bVar, float f, boolean z, y3b y3bVar2, float f2, boolean z2, y3b y3bVar3, float f3, boolean z3) {
        float f4;
        g1b g1bVar = this.a;
        h4b h4bVar = this.b;
        if (y3bVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            h4bVar.setVisibility(0);
            h4bVar.e(y3bVar.a, y3bVar.b, g1bVar);
            h4bVar.setTranslationY(bm.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            h4bVar.setVisibility(4);
        }
        h4b h4bVar2 = this.c;
        if (y3bVar2 != null) {
            if (z2) {
                f4 = Math.max(0.5f, f2);
            } else {
                f4 = f2;
            }
            float f5 = (f4 - 0.5f) / 1.5f;
            h4bVar2.setVisibility(0);
            h4bVar2.e(y3bVar2.a, y3bVar2.b, g1bVar);
            h4bVar2.setTranslationY(bm.M(36.0f) * f5);
            if (z2 && f5 <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new il(h4bVar2, (byte) 1));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            h4bVar2.setVisibility(4);
        }
        h4b h4bVar3 = this.d;
        if (y3bVar3 != null) {
            float f6 = f3;
            if (z3) {
                f6 = Math.max(0.5f, f6);
            }
            h4bVar3.setVisibility(0);
            h4bVar3.e(y3bVar3.a, y3bVar3.b, g1bVar);
            h4bVar3.setTranslationY(bm.M(36.0f) * ((f6 - 0.5f) / 1.5f));
            return;
        }
        h4bVar3.setVisibility(4);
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
