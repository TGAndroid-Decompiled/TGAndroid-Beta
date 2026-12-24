package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class f6b extends FrameLayout {
    public final e3b a;
    public final e6b b;
    public final e6b c;
    public final e6b d;
    public boolean e;
    public final ue3 f;
    public final RectF h;

    public f6b(Context context, k0c k0cVar, e3b e3bVar) {
        super(context);
        this.f = new ue3((byte) 9);
        this.h = new RectF();
        this.a = e3bVar;
        e6b e6bVar = new e6b(context, k0cVar);
        this.b = e6bVar;
        e6b e6bVar2 = new e6b(context, k0cVar);
        this.c = e6bVar2;
        e6b e6bVar3 = new e6b(context, k0cVar);
        this.d = e6bVar3;
        addView(e6bVar, o6f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(e6bVar2, o6f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(e6bVar3, o6f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(v5b v5bVar, float f, boolean z, v5b v5bVar2, float f2, boolean z2, v5b v5bVar3, float f3, boolean z3) {
        float f4;
        e3b e3bVar = this.a;
        e6b e6bVar = this.b;
        if (v5bVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            e6bVar.setVisibility(0);
            e6bVar.e(v5bVar.a, v5bVar.b, e3bVar);
            e6bVar.setTranslationY(bm.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            e6bVar.setVisibility(4);
        }
        e6b e6bVar2 = this.c;
        if (v5bVar2 != null) {
            if (z2) {
                f4 = Math.max(0.5f, f2);
            } else {
                f4 = f2;
            }
            float f5 = (f4 - 0.5f) / 1.5f;
            e6bVar2.setVisibility(0);
            e6bVar2.e(v5bVar2.a, v5bVar2.b, e3bVar);
            e6bVar2.setTranslationY(bm.M(36.0f) * f5);
            if (z2 && f5 <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new il(e6bVar2, (byte) 1));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            e6bVar2.setVisibility(4);
        }
        e6b e6bVar3 = this.d;
        if (v5bVar3 != null) {
            float f6 = f3;
            if (z3) {
                f6 = Math.max(0.5f, f6);
            }
            e6bVar3.setVisibility(0);
            e6bVar3.e(v5bVar3.a, v5bVar3.b, e3bVar);
            e6bVar3.setTranslationY(bm.M(36.0f) * ((f6 - 0.5f) / 1.5f));
            return;
        }
        e6bVar3.setVisibility(4);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, getWidth(), bm.M(8.0f));
        ue3 ue3Var = this.f;
        ue3Var.q(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - bm.M(8.0f), getWidth(), getHeight());
        ue3Var.q(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(37.66f), 1073741824));
    }
}
