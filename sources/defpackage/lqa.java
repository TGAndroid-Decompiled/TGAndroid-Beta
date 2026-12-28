package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
public abstract class lqa extends rpa {
    public TextPaint n3;
    public StaticLayout o3;
    public float p3;
    public float q3;
    public gxe r3;
    public td5 s3;
    public xd5 t3;

    public final void J1(View view) {
        if (view instanceof qd5) {
            td5 td5Var = this.s3;
            if (td5Var != null && td5Var.g()) {
                if (view.getWidth() > 0) {
                    ((qd5) view).a(this.s3.c.B / view.getWidth(), 1.0f);
                    return;
                }
                return;
            }
            ((qd5) view).a(1.0f, 1.0f);
        }
    }

    public final void K1() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            J1(getChildAt(i));
        }
    }

    @Override
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        td5 td5Var = this.s3;
        if (td5Var != null && td5Var.g()) {
            int itemDecorationCount = getItemDecorationCount();
            for (int i = 0; i < itemDecorationCount; i++) {
                uf9 b0 = b0(i);
                if (b0 instanceof lp5) {
                    ((lp5) b0).e(canvas, rectF);
                }
            }
            this.t3.a(canvas, rectF, j);
            return;
        }
        super.Q0(canvas, rectF, j);
    }

    @Override
    public final void a(wmb wmbVar, RectF rectF) {
        td5 td5Var = this.s3;
        if (td5Var != null && td5Var.g()) {
            wmbVar.b = true;
        } else {
            super.a(wmbVar, rectF);
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        SparseArray<Float> messageAlphaEnter = getMessageAlphaEnter();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            int S = uqa.S(childAt);
            float f = 1.0f;
            if (S != 0 && messageAlphaEnter != null && messageAlphaEnter.get(S, null) != null) {
                f = messageAlphaEnter.get(S, Float.valueOf(1.0f)).floatValue();
            }
            if (childAt instanceof xqa) {
                xqa xqaVar = (xqa) childAt;
                I1(xqaVar);
                if (xqaVar.w != f) {
                    xqaVar.w = f;
                    xqaVar.invalidate();
                }
            } else if (childAt instanceof hna) {
                ((hna) childAt).setEnterAnimationAlpha(f);
            } else if (childAt instanceof dna) {
                ((dna) childAt).setEnterAnimationAlpha(f);
            }
        }
        super.dispatchDraw(canvas);
        xd5 xd5Var = this.t3;
        if (xd5Var != null) {
            xd5Var.a(canvas, null, getDrawingTime());
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        xd5 xd5Var = this.t3;
        if (xd5Var != null && !xd5Var.d && xd5Var.b.g() && (view.getLayoutParams() instanceof wf9)) {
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
        J1(view);
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        td5 td5Var = this.s3;
        if (td5Var != null) {
            td5Var.i();
        }
        K1();
    }

    public void I1(xqa xqaVar) {
    }
}
