package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
public abstract class c0b extends gza {
    public TextPaint o3;
    public StaticLayout p3;
    public float q3;
    public float r3;
    public juc s3;
    public zg5 t3;
    public dh5 u3;

    public final void H1(View view) {
        if (view instanceof wg5) {
            zg5 zg5Var = this.t3;
            if (zg5Var != null && zg5Var.g()) {
                if (view.getWidth() > 0) {
                    ((wg5) view).a(this.t3.c.B / view.getWidth(), 1.0f);
                    return;
                }
                return;
            }
            ((wg5) view).a(1.0f, 1.0f);
        }
    }

    public final void I1() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            H1(getChildAt(i));
        }
    }

    @Override
    public final void P0(Canvas canvas, RectF rectF, long j) {
        zg5 zg5Var = this.t3;
        if (zg5Var != null && zg5Var.g()) {
            int itemDecorationCount = getItemDecorationCount();
            for (int i = 0; i < itemDecorationCount; i++) {
                mn9 b0 = b0(i);
                if (b0 instanceof cu5) {
                    ((cu5) b0).e(canvas, rectF);
                }
            }
            this.u3.a(canvas, rectF, j);
            return;
        }
        super.P0(canvas, rectF, j);
    }

    @Override
    public final void a(xwb xwbVar, RectF rectF) {
        zg5 zg5Var = this.t3;
        if (zg5Var != null && zg5Var.g()) {
            xwbVar.b = true;
        } else {
            super.a(xwbVar, rectF);
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        SparseArray<Float> messageAlphaEnter = getMessageAlphaEnter();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            int Q = m0b.Q(childAt);
            float f = 1.0f;
            if (Q != 0 && messageAlphaEnter != null && messageAlphaEnter.get(Q, null) != null) {
                f = messageAlphaEnter.get(Q, Float.valueOf(1.0f)).floatValue();
            }
            if (childAt instanceof p0b) {
                p0b p0bVar = (p0b) childAt;
                G1(p0bVar);
                if (p0bVar.w != f) {
                    p0bVar.w = f;
                    p0bVar.invalidate();
                }
            } else if (childAt instanceof jwa) {
                ((jwa) childAt).setEnterAnimationAlpha(f);
            } else if (childAt instanceof fwa) {
                ((fwa) childAt).setEnterAnimationAlpha(f);
            }
        }
        super.dispatchDraw(canvas);
        dh5 dh5Var = this.u3;
        if (dh5Var != null) {
            dh5Var.a(canvas, null, getDrawingTime());
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        dh5 dh5Var = this.u3;
        if (dh5Var != null && !dh5Var.d && dh5Var.b.g() && (view.getLayoutParams() instanceof on9)) {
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
        H1(view);
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        zg5 zg5Var = this.t3;
        if (zg5Var != null) {
            zg5Var.i();
        }
        I1();
    }

    public void G1(p0b p0bVar) {
    }
}
