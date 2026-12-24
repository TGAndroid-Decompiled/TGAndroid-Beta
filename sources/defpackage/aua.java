package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
public abstract class aua extends fta {
    public TextPaint k3;
    public StaticLayout l3;
    public float m3;
    public float n3;
    public joc o3;
    public pc5 p3;
    public tc5 q3;

    public final void I1(View view) {
        if (view instanceof mc5) {
            pc5 pc5Var = this.p3;
            if (pc5Var != null && pc5Var.g()) {
                if (view.getWidth() > 0) {
                    ((mc5) view).a(this.p3.c.B / view.getWidth(), 1.0f);
                    return;
                }
                return;
            }
            ((mc5) view).a(1.0f, 1.0f);
        }
    }

    public final void J1() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            I1(getChildAt(i));
        }
    }

    @Override
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        pc5 pc5Var = this.p3;
        if (pc5Var != null && pc5Var.g()) {
            int itemDecorationCount = getItemDecorationCount();
            for (int i = 0; i < itemDecorationCount; i++) {
                mi9 b0 = b0(i);
                if (b0 instanceof vp5) {
                    ((vp5) b0).e(canvas, rectF);
                }
            }
            this.q3.a(canvas, rectF, j);
            return;
        }
        super.Q0(canvas, rectF, j);
    }

    @Override
    public final void a(erb erbVar, RectF rectF) {
        pc5 pc5Var = this.p3;
        if (pc5Var != null && pc5Var.g()) {
            erbVar.b = true;
        } else {
            super.a(erbVar, rectF);
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        SparseArray<Float> messageAlphaEnter = getMessageAlphaEnter();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            int R = kua.R(childAt);
            float f = 1.0f;
            if (R != 0 && messageAlphaEnter != null && messageAlphaEnter.get(R, null) != null) {
                f = messageAlphaEnter.get(R, Float.valueOf(1.0f)).floatValue();
            }
            if (childAt instanceof nua) {
                nua nuaVar = (nua) childAt;
                H1(nuaVar);
                if (nuaVar.w != f) {
                    nuaVar.w = f;
                    nuaVar.invalidate();
                }
            } else if (childAt instanceof jqa) {
                ((jqa) childAt).setEnterAnimationAlpha(f);
            } else if (childAt instanceof fqa) {
                ((fqa) childAt).setEnterAnimationAlpha(f);
            }
        }
        super.dispatchDraw(canvas);
        tc5 tc5Var = this.q3;
        if (tc5Var != null) {
            tc5Var.a(canvas, null, getDrawingTime());
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        tc5 tc5Var = this.q3;
        if (tc5Var != null && !tc5Var.d && tc5Var.b.g() && (view.getLayoutParams() instanceof oi9)) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    public SparseArray<Float> getMessageAlphaEnter() {
        return null;
    }

    @Override
    public final void k0(View view) {
        super.k0(view);
        I1(view);
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        pc5 pc5Var = this.p3;
        if (pc5Var != null) {
            pc5Var.i();
        }
        J1();
    }

    public void H1(nua nuaVar) {
    }
}
