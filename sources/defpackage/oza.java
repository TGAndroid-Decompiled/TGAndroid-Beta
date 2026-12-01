package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class oza extends FrameLayout {
    public final nwa a;
    public final nza b;
    public final nza c;
    public final nza d;
    public boolean e;
    public final un3 f;
    public final RectF h;

    public oza(Context context, atb atbVar, nwa nwaVar) {
        super(context);
        this.f = new un3((byte) 8);
        this.h = new RectF();
        this.a = nwaVar;
        nza nzaVar = new nza(context, atbVar);
        this.b = nzaVar;
        nza nzaVar2 = new nza(context, atbVar);
        this.c = nzaVar2;
        nza nzaVar3 = new nza(context, atbVar);
        this.d = nzaVar3;
        addView(nzaVar, vxe.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(nzaVar2, vxe.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(nzaVar3, vxe.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(eza ezaVar, float f, boolean z, eza ezaVar2, float f2, boolean z2, eza ezaVar3, float f3, boolean z3) {
        float f4;
        nwa nwaVar = this.a;
        nza nzaVar = this.b;
        if (ezaVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            nzaVar.setVisibility(0);
            nzaVar.e(ezaVar.a, ezaVar.b, nwaVar);
            nzaVar.setTranslationY(gl.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            nzaVar.setVisibility(4);
        }
        nza nzaVar2 = this.c;
        if (ezaVar2 != null) {
            if (z2) {
                f4 = Math.max(0.5f, f2);
            } else {
                f4 = f2;
            }
            float f5 = (f4 - 0.5f) / 1.5f;
            nzaVar2.setVisibility(0);
            nzaVar2.e(ezaVar2.a, ezaVar2.b, nwaVar);
            nzaVar2.setTranslationY(gl.M(36.0f) * f5);
            if (z2 && f5 <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new nk(nzaVar2, (byte) 1));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            nzaVar2.setVisibility(4);
        }
        nza nzaVar3 = this.d;
        if (ezaVar3 != null) {
            float f6 = f3;
            if (z3) {
                f6 = Math.max(0.5f, f6);
            }
            nzaVar3.setVisibility(0);
            nzaVar3.e(ezaVar3.a, ezaVar3.b, nwaVar);
            nzaVar3.setTranslationY(gl.M(36.0f) * ((f6 - 0.5f) / 1.5f));
            return;
        }
        nzaVar3.setVisibility(4);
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
