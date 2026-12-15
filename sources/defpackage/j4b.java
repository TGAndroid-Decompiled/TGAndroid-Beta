package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class j4b extends FrameLayout {
    public final h1b a;
    public final i4b b;
    public final i4b c;
    public final i4b d;
    public boolean e;
    public final lp3 f;
    public final RectF h;

    public j4b(Context context, ayb aybVar, h1b h1bVar) {
        super(context);
        this.f = new lp3((byte) 8);
        this.h = new RectF();
        this.a = h1bVar;
        i4b i4bVar = new i4b(context, aybVar);
        this.b = i4bVar;
        i4b i4bVar2 = new i4b(context, aybVar);
        this.c = i4bVar2;
        i4b i4bVar3 = new i4b(context, aybVar);
        this.d = i4bVar3;
        addView(i4bVar, j3f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(i4bVar2, j3f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(i4bVar3, j3f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(z3b z3bVar, float f, boolean z, z3b z3bVar2, float f2, boolean z2, z3b z3bVar3, float f3, boolean z3) {
        float f4;
        h1b h1bVar = this.a;
        i4b i4bVar = this.b;
        if (z3bVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            i4bVar.setVisibility(0);
            i4bVar.e(z3bVar.a, z3bVar.b, h1bVar);
            i4bVar.setTranslationY(bm.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            i4bVar.setVisibility(4);
        }
        i4b i4bVar2 = this.c;
        if (z3bVar2 != null) {
            if (z2) {
                f4 = Math.max(0.5f, f2);
            } else {
                f4 = f2;
            }
            float f5 = (f4 - 0.5f) / 1.5f;
            i4bVar2.setVisibility(0);
            i4bVar2.e(z3bVar2.a, z3bVar2.b, h1bVar);
            i4bVar2.setTranslationY(bm.M(36.0f) * f5);
            if (z2 && f5 <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new il(i4bVar2, (byte) 1));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            i4bVar2.setVisibility(4);
        }
        i4b i4bVar3 = this.d;
        if (z3bVar3 != null) {
            float f6 = f3;
            if (z3) {
                f6 = Math.max(0.5f, f6);
            }
            i4bVar3.setVisibility(0);
            i4bVar3.e(z3bVar3.a, z3bVar3.b, h1bVar);
            i4bVar3.setTranslationY(bm.M(36.0f) * ((f6 - 0.5f) / 1.5f));
            return;
        }
        i4bVar3.setVisibility(4);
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
