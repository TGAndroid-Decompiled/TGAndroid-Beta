package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class gya extends boc {
    public final xza W;

    public gya(xza xzaVar, Context context) {
        super(context, null);
        this.W = xzaVar;
    }

    @Override
    public final void F(View view, float f) {
        View view2;
        a05 a05Var;
        a05 a05Var2;
        iya iyaVar;
        iya iyaVar2;
        iya iyaVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        xza xzaVar = this.W;
        view.setTranslationX(((-i) * 2.0f * xzaVar.s0) + f);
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
                a05Var = xzaVar.T1;
                if (a05Var != null && view2 == a05Var.P1 && (iyaVar3 = a05Var.V1) != null) {
                    iyaVar3.invalidate();
                }
                if (view2 == xzaVar.P1 && (iyaVar2 = xzaVar.V1) != null) {
                    iyaVar2.invalidate();
                }
                a05Var2 = xzaVar.U1;
                if (a05Var2 == null && view2 == a05Var2.P1 && (iyaVar = a05Var2.V1) != null) {
                    iyaVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        a05Var = xzaVar.T1;
        if (a05Var != null) {
            iyaVar3.invalidate();
        }
        if (view2 == xzaVar.P1) {
            iyaVar2.invalidate();
        }
        a05Var2 = xzaVar.U1;
        if (a05Var2 == null) {
        }
    }

    @Override
    public final void G() {
        super.G();
        int i = this.b;
        xza xzaVar = this.W;
        boolean z = false;
        if (i != xzaVar.w1(false)) {
            if (this.b > xzaVar.w1(false)) {
                z = true;
            }
            gl.d3(new b88((byte) 19, this, z));
        }
    }

    @Override
    public final boolean c(MotionEvent motionEvent) {
        zya zyaVar = this.W.S2;
        if (zyaVar != null && !zyaVar.c(0)) {
            return false;
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        xza xzaVar = this.W;
        canvas.clipRect(xzaVar.s0, -getHeight(), getWidth() - xzaVar.s0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.W.s0 << 1));
    }
}
