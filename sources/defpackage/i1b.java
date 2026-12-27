package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
public abstract class i1b extends n0b {
    public TextPaint n3;
    public StaticLayout o3;
    public float p3;
    public float q3;
    public wfe r3;
    public xh5 s3;
    public bi5 t3;

    public final void J1(View view) {
        if (view instanceof uh5) {
            xh5 xh5Var = this.s3;
            if (xh5Var != null && xh5Var.g()) {
                if (view.getWidth() > 0) {
                    ((uh5) view).a(this.s3.c.B / view.getWidth(), 1.0f);
                    return;
                }
                return;
            }
            ((uh5) view).a(1.0f, 1.0f);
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
        xh5 xh5Var = this.s3;
        if (xh5Var != null && xh5Var.g()) {
            int itemDecorationCount = getItemDecorationCount();
            for (int i = 0; i < itemDecorationCount; i++) {
                zo9 b0 = b0(i);
                if (b0 instanceof av5) {
                    ((av5) b0).e(canvas, rectF);
                }
            }
            this.t3.a(canvas, rectF, j);
            return;
        }
        super.Q0(canvas, rectF, j);
    }

    @Override
    public final void a(tyb tybVar, RectF rectF) {
        xh5 xh5Var = this.s3;
        if (xh5Var != null && xh5Var.g()) {
            tybVar.b = true;
        } else {
            super.a(tybVar, rectF);
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        SparseArray<Float> messageAlphaEnter = getMessageAlphaEnter();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            int R = s1b.R(childAt);
            float f = 1.0f;
            if (R != 0 && messageAlphaEnter != null && messageAlphaEnter.get(R, null) != null) {
                f = messageAlphaEnter.get(R, Float.valueOf(1.0f)).floatValue();
            }
            if (childAt instanceof v1b) {
                v1b v1bVar = (v1b) childAt;
                I1(v1bVar);
                if (v1bVar.w != f) {
                    v1bVar.w = f;
                    v1bVar.invalidate();
                }
            } else if (childAt instanceof rxa) {
                ((rxa) childAt).setEnterAnimationAlpha(f);
            } else if (childAt instanceof nxa) {
                ((nxa) childAt).setEnterAnimationAlpha(f);
            }
        }
        super.dispatchDraw(canvas);
        bi5 bi5Var = this.t3;
        if (bi5Var != null) {
            bi5Var.a(canvas, null, getDrawingTime());
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        bi5 bi5Var = this.t3;
        if (bi5Var != null && !bi5Var.d && bi5Var.b.g() && (view.getLayoutParams() instanceof bp9)) {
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
        xh5 xh5Var = this.s3;
        if (xh5Var != null) {
            xh5Var.i();
        }
        K1();
    }

    public void I1(v1b v1bVar) {
    }
}
