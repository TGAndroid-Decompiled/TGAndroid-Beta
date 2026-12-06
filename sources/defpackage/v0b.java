package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class v0b extends tqc {
    public final m2b W;

    public v0b(m2b m2bVar, Context context) {
        super(context, null);
        this.W = m2bVar;
    }

    @Override
    public final void F(View view, float f) {
        View view2;
        k15 k15Var;
        k15 k15Var2;
        x0b x0bVar;
        x0b x0bVar2;
        x0b x0bVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        m2b m2bVar = this.W;
        view.setTranslationX(((-i) * 2.0f * m2bVar.s0) + f);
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
                k15Var = m2bVar.T1;
                if (k15Var != null && view2 == k15Var.P1 && (x0bVar3 = k15Var.V1) != null) {
                    x0bVar3.invalidate();
                }
                if (view2 == m2bVar.P1 && (x0bVar2 = m2bVar.V1) != null) {
                    x0bVar2.invalidate();
                }
                k15Var2 = m2bVar.U1;
                if (k15Var2 == null && view2 == k15Var2.P1 && (x0bVar = k15Var2.V1) != null) {
                    x0bVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        k15Var = m2bVar.T1;
        if (k15Var != null) {
            x0bVar3.invalidate();
        }
        if (view2 == m2bVar.P1) {
            x0bVar2.invalidate();
        }
        k15Var2 = m2bVar.U1;
        if (k15Var2 == null) {
        }
    }

    @Override
    public final void G() {
        super.G();
        int i = this.b;
        m2b m2bVar = this.W;
        boolean z = false;
        if (i != m2bVar.w1(false)) {
            if (this.b > m2bVar.w1(false)) {
                z = true;
            }
            ul.e3(new ga8((byte) 16, this, z));
        }
    }

    @Override
    public final boolean c(MotionEvent motionEvent) {
        o1b o1bVar = this.W.S2;
        if (o1bVar != null && !o1bVar.c(0)) {
            return false;
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        m2b m2bVar = this.W;
        canvas.clipRect(m2bVar.s0, -getHeight(), getWidth() - m2bVar.s0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.W.s0 << 1));
    }
}
