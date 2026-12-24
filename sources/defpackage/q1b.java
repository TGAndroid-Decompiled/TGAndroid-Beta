package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
public abstract class q1b extends v0b {
    public TextPaint n3;
    public StaticLayout o3;
    public float p3;
    public float q3;
    public rwc r3;
    public gi5 s3;
    public ki5 t3;

    public final void I1(View view) {
        if (view instanceof di5) {
            gi5 gi5Var = this.s3;
            if (gi5Var != null && gi5Var.g()) {
                if (view.getWidth() > 0) {
                    ((di5) view).a(this.s3.c.B / view.getWidth(), 1.0f);
                    return;
                }
                return;
            }
            ((di5) view).a(1.0f, 1.0f);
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
        gi5 gi5Var = this.s3;
        if (gi5Var != null && gi5Var.g()) {
            int itemDecorationCount = getItemDecorationCount();
            for (int i = 0; i < itemDecorationCount; i++) {
                fp9 b0 = b0(i);
                if (b0 instanceof jv5) {
                    ((jv5) b0).e(canvas, rectF);
                }
            }
            this.t3.a(canvas, rectF, j);
            return;
        }
        super.Q0(canvas, rectF, j);
    }

    @Override
    public final void a(zyb zybVar, RectF rectF) {
        gi5 gi5Var = this.s3;
        if (gi5Var != null && gi5Var.g()) {
            zybVar.b = true;
        } else {
            super.a(zybVar, rectF);
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        SparseArray<Float> messageAlphaEnter = getMessageAlphaEnter();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            int R = a2b.R(childAt);
            float f = 1.0f;
            if (R != 0 && messageAlphaEnter != null && messageAlphaEnter.get(R, null) != null) {
                f = messageAlphaEnter.get(R, Float.valueOf(1.0f)).floatValue();
            }
            if (childAt instanceof d2b) {
                d2b d2bVar = (d2b) childAt;
                H1(d2bVar);
                if (d2bVar.w != f) {
                    d2bVar.w = f;
                    d2bVar.invalidate();
                }
            } else if (childAt instanceof aya) {
                ((aya) childAt).setEnterAnimationAlpha(f);
            } else if (childAt instanceof wxa) {
                ((wxa) childAt).setEnterAnimationAlpha(f);
            }
        }
        super.dispatchDraw(canvas);
        ki5 ki5Var = this.t3;
        if (ki5Var != null) {
            ki5Var.a(canvas, null, getDrawingTime());
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ki5 ki5Var = this.t3;
        if (ki5Var != null && !ki5Var.d && ki5Var.b.g() && (view.getLayoutParams() instanceof hp9)) {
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
        gi5 gi5Var = this.s3;
        if (gi5Var != null) {
            gi5Var.i();
        }
        J1();
    }

    public void H1(d2b d2bVar) {
    }
}
