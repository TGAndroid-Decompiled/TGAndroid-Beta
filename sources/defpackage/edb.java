package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class edb extends FrameLayout {
    public final aab a;
    public final ddb b;
    public final ddb c;
    public final ddb d;
    public boolean e;
    public final z63 f;
    public final RectF h;

    public edb(Context context, z6c z6cVar, aab aabVar) {
        super(context);
        this.f = new z63((byte) 13);
        this.h = new RectF();
        this.a = aabVar;
        ddb ddbVar = new ddb(context, z6cVar);
        this.b = ddbVar;
        ddb ddbVar2 = new ddb(context, z6cVar);
        this.c = ddbVar2;
        ddb ddbVar3 = new ddb(context, z6cVar);
        this.d = ddbVar3;
        addView(ddbVar, eff.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(ddbVar2, eff.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(ddbVar3, eff.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(ucb ucbVar, float f, boolean z, ucb ucbVar2, float f2, boolean z2, ucb ucbVar3, float f3, boolean z3) {
        float f4;
        aab aabVar = this.a;
        ddb ddbVar = this.b;
        if (ucbVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            ddbVar.setVisibility(0);
            ddbVar.e(ucbVar.a, ucbVar.b, aabVar);
            ddbVar.setTranslationY(cn.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            ddbVar.setVisibility(4);
        }
        ddb ddbVar2 = this.c;
        if (ucbVar2 != null) {
            if (z2) {
                f4 = Math.max(0.5f, f2);
            } else {
                f4 = f2;
            }
            float f5 = (f4 - 0.5f) / 1.5f;
            ddbVar2.setVisibility(0);
            ddbVar2.e(ucbVar2.a, ucbVar2.b, aabVar);
            ddbVar2.setTranslationY(cn.M(36.0f) * f5);
            if (z2 && f5 <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new jm(ddbVar2, (byte) 2));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            ddbVar2.setVisibility(4);
        }
        ddb ddbVar3 = this.d;
        if (ucbVar3 != null) {
            float f6 = f3;
            if (z3) {
                f6 = Math.max(0.5f, f6);
            }
            ddbVar3.setVisibility(0);
            ddbVar3.e(ucbVar3.a, ucbVar3.b, aabVar);
            ddbVar3.setTranslationY(cn.M(36.0f) * ((f6 - 0.5f) / 1.5f));
            return;
        }
        ddbVar3.setVisibility(4);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, getWidth(), cn.M(8.0f));
        z63 z63Var = this.f;
        z63Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - cn.M(8.0f), getWidth(), getHeight());
        z63Var.l(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(37.66f), 1073741824));
    }
}
