package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class cya extends unc {
    public final tza W;

    public cya(tza tzaVar, Context context) {
        super(context, null);
        this.W = tzaVar;
    }

    @Override
    public final void F(View view, float f) {
        View view2;
        a05 a05Var;
        a05 a05Var2;
        eya eyaVar;
        eya eyaVar2;
        eya eyaVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        tza tzaVar = this.W;
        view.setTranslationX(((-i) * 2.0f * tzaVar.s0) + f);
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
                a05Var = tzaVar.T1;
                if (a05Var != null && view2 == a05Var.P1 && (eyaVar3 = a05Var.V1) != null) {
                    eyaVar3.invalidate();
                }
                if (view2 == tzaVar.P1 && (eyaVar2 = tzaVar.V1) != null) {
                    eyaVar2.invalidate();
                }
                a05Var2 = tzaVar.U1;
                if (a05Var2 == null && view2 == a05Var2.P1 && (eyaVar = a05Var2.V1) != null) {
                    eyaVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        a05Var = tzaVar.T1;
        if (a05Var != null) {
            eyaVar3.invalidate();
        }
        if (view2 == tzaVar.P1) {
            eyaVar2.invalidate();
        }
        a05Var2 = tzaVar.U1;
        if (a05Var2 == null) {
        }
    }

    @Override
    public final void G() {
        super.G();
        int i = this.b;
        tza tzaVar = this.W;
        boolean z = false;
        if (i != tzaVar.w1(false)) {
            if (this.b > tzaVar.w1(false)) {
                z = true;
            }
            gl.d3(new x78((byte) 19, this, z));
        }
    }

    @Override
    public final boolean c(MotionEvent motionEvent) {
        vya vyaVar = this.W.S2;
        if (vyaVar != null && !vyaVar.c(0)) {
            return false;
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        tza tzaVar = this.W;
        canvas.clipRect(tzaVar.s0, -getHeight(), getWidth() - tzaVar.s0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.W.s0 << 1));
    }
}
