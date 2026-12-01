package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class fya extends xnc {
    public final wza W;

    public fya(wza wzaVar, Context context) {
        super(context, null);
        this.W = wzaVar;
    }

    @Override
    public final void F(View view, float f) {
        View view2;
        b05 b05Var;
        b05 b05Var2;
        hya hyaVar;
        hya hyaVar2;
        hya hyaVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        wza wzaVar = this.W;
        view.setTranslationX(((-i) * 2.0f * wzaVar.s0) + f);
        float f2 = 0.0f;
        if (i <= 0.0f) {
            f2 = view.getMeasuredWidth();
        }
        view.setPivotX(f2);
        view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
        view.setScaleX(1.0f - Math.abs(0.25f * i));
        view.setRotationY(i * 10.0f);
        if (view instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) view;
            if (frameLayout.getChildCount() > 0) {
                view2 = frameLayout.getChildAt(0);
                b05Var = wzaVar.T1;
                if (b05Var != null && view2 == b05Var.P1 && (hyaVar3 = b05Var.V1) != null) {
                    hyaVar3.invalidate();
                }
                if (view2 == wzaVar.P1 && (hyaVar2 = wzaVar.V1) != null) {
                    hyaVar2.invalidate();
                }
                b05Var2 = wzaVar.U1;
                if (b05Var2 == null && view2 == b05Var2.P1 && (hyaVar = b05Var2.V1) != null) {
                    hyaVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        b05Var = wzaVar.T1;
        if (b05Var != null) {
            hyaVar3.invalidate();
        }
        if (view2 == wzaVar.P1) {
            hyaVar2.invalidate();
        }
        b05Var2 = wzaVar.U1;
        if (b05Var2 == null) {
        }
    }

    @Override
    public final void G() {
        super.G();
        int i = this.b;
        wza wzaVar = this.W;
        boolean z = false;
        if (i != wzaVar.w1(false)) {
            if (this.b > wzaVar.w1(false)) {
                z = true;
            }
            gl.d3(new a88((byte) 19, this, z));
        }
    }

    @Override
    public final boolean c(MotionEvent motionEvent) {
        yya yyaVar = this.W.S2;
        if (yyaVar != null && !yyaVar.c(0)) {
            return false;
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        wza wzaVar = this.W;
        canvas.clipRect(wzaVar.s0, -getHeight(), getWidth() - wzaVar.s0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.W.s0 << 1));
    }
}
