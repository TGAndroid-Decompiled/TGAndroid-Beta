package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class bxa extends umc {
    public final sya W;

    public bxa(sya syaVar, Context context) {
        super(context, null);
        this.W = syaVar;
    }

    @Override
    public final void G(View view, float f) {
        View view2;
        ez4 ez4Var;
        ez4 ez4Var2;
        dxa dxaVar;
        dxa dxaVar2;
        dxa dxaVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        sya syaVar = this.W;
        view.setTranslationX(((-i) * 2.0f * syaVar.u0) + f);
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
                ez4Var = syaVar.X1;
                if (ez4Var != null && view2 == ez4Var.T1 && (dxaVar3 = ez4Var.Z1) != null) {
                    dxaVar3.invalidate();
                }
                if (view2 == syaVar.T1 && (dxaVar2 = syaVar.Z1) != null) {
                    dxaVar2.invalidate();
                }
                ez4Var2 = syaVar.Y1;
                if (ez4Var2 == null && view2 == ez4Var2.T1 && (dxaVar = ez4Var2.Z1) != null) {
                    dxaVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        ez4Var = syaVar.X1;
        if (ez4Var != null) {
            dxaVar3.invalidate();
        }
        if (view2 == syaVar.T1) {
            dxaVar2.invalidate();
        }
        ez4Var2 = syaVar.Y1;
        if (ez4Var2 == null) {
        }
    }

    @Override
    public final void H() {
        super.H();
        int i = this.b;
        sya syaVar = this.W;
        boolean z = false;
        if (i != syaVar.C1(false)) {
            if (this.b > syaVar.C1(false)) {
                z = true;
            }
            hl.d3(new x68((byte) 19, this, z));
        }
    }

    @Override
    public final boolean c(MotionEvent motionEvent) {
        uxa uxaVar = this.W.W2;
        if (uxaVar != null && !uxaVar.c(0)) {
            return false;
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        sya syaVar = this.W;
        canvas.clipRect(syaVar.u0, -getHeight(), getWidth() - syaVar.u0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.W.u0 << 1));
    }
}
