package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
public abstract class q0b extends vza {
    public TextPaint n3;
    public StaticLayout o3;
    public float p3;
    public float q3;
    public ivc r3;
    public ci5 s3;
    public gi5 t3;

    public final void J1(View view) {
        if (view instanceof zh5) {
            ci5 ci5Var = this.s3;
            if (ci5Var != null && ci5Var.g()) {
                if (view.getWidth() > 0) {
                    ((zh5) view).a(this.s3.c.B / view.getWidth(), 1.0f);
                    return;
                }
                return;
            }
            ((zh5) view).a(1.0f, 1.0f);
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
        ci5 ci5Var = this.s3;
        if (ci5Var != null && ci5Var.g()) {
            int itemDecorationCount = getItemDecorationCount();
            for (int i = 0; i < itemDecorationCount; i++) {
                fo9 b0 = b0(i);
                if (b0 instanceof fv5) {
                    ((fv5) b0).e(canvas, rectF);
                }
            }
            this.t3.a(canvas, rectF, j);
            return;
        }
        super.Q0(canvas, rectF, j);
    }

    @Override
    public final void a(txb txbVar, RectF rectF) {
        ci5 ci5Var = this.s3;
        if (ci5Var != null && ci5Var.g()) {
            txbVar.b = true;
        } else {
            super.a(txbVar, rectF);
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        SparseArray<Float> messageAlphaEnter = getMessageAlphaEnter();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            int R = a1b.R(childAt);
            float f = 1.0f;
            if (R != 0 && messageAlphaEnter != null && messageAlphaEnter.get(R, null) != null) {
                f = messageAlphaEnter.get(R, Float.valueOf(1.0f)).floatValue();
            }
            if (childAt instanceof d1b) {
                d1b d1bVar = (d1b) childAt;
                I1(d1bVar);
                if (d1bVar.w != f) {
                    d1bVar.w = f;
                    d1bVar.invalidate();
                }
            } else if (childAt instanceof zwa) {
                ((zwa) childAt).setEnterAnimationAlpha(f);
            } else if (childAt instanceof vwa) {
                ((vwa) childAt).setEnterAnimationAlpha(f);
            }
        }
        super.dispatchDraw(canvas);
        gi5 gi5Var = this.t3;
        if (gi5Var != null) {
            gi5Var.a(canvas, null, getDrawingTime());
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        gi5 gi5Var = this.t3;
        if (gi5Var != null && !gi5Var.d && gi5Var.b.g() && (view.getLayoutParams() instanceof ho9)) {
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
        ci5 ci5Var = this.s3;
        if (ci5Var != null) {
            ci5Var.i();
        }
        K1();
    }

    public void I1(d1b d1bVar) {
    }
}
