package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
public abstract class lla extends vka {
    public TextPaint n3;
    public StaticLayout o3;
    public float p3;
    public float q3;
    public mo6 r3;
    public bb5 s3;
    public fb5 t3;

    public final void J1(View view) {
        if (view instanceof ya5) {
            bb5 bb5Var = this.s3;
            if (bb5Var != null && bb5Var.g()) {
                if (view.getWidth() > 0) {
                    ((ya5) view).a(this.s3.c.B / view.getWidth(), 1.0f);
                    return;
                }
                return;
            }
            ((ya5) view).a(1.0f, 1.0f);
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
        bb5 bb5Var = this.s3;
        if (bb5Var != null && bb5Var.g()) {
            int itemDecorationCount = getItemDecorationCount();
            for (int i = 0; i < itemDecorationCount; i++) {
                bc9 b0 = b0(i);
                if (b0 instanceof hm5) {
                    ((hm5) b0).e(canvas, rectF);
                }
            }
            this.t3.a(canvas, rectF, j);
            return;
        }
        super.Q0(canvas, rectF, j);
    }

    @Override
    public final void a(thb thbVar, RectF rectF) {
        bb5 bb5Var = this.s3;
        if (bb5Var != null && bb5Var.g()) {
            thbVar.b = true;
        } else {
            super.a(thbVar, rectF);
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        SparseArray<Float> messageAlphaEnter = getMessageAlphaEnter();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            int S = tla.S(childAt);
            float f = 1.0f;
            if (S != 0 && messageAlphaEnter != null && messageAlphaEnter.get(S, null) != null) {
                f = messageAlphaEnter.get(S, Float.valueOf(1.0f)).floatValue();
            }
            if (childAt instanceof wla) {
                wla wlaVar = (wla) childAt;
                I1(wlaVar);
                if (wlaVar.w != f) {
                    wlaVar.w = f;
                    wlaVar.invalidate();
                }
            } else if (childAt instanceof qia) {
                ((qia) childAt).setEnterAnimationAlpha(f);
            } else if (childAt instanceof mia) {
                ((mia) childAt).setEnterAnimationAlpha(f);
            }
        }
        super.dispatchDraw(canvas);
        fb5 fb5Var = this.t3;
        if (fb5Var != null) {
            fb5Var.a(canvas, null, getDrawingTime());
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        fb5 fb5Var = this.t3;
        if (fb5Var != null && !fb5Var.d && fb5Var.b.g() && (view.getLayoutParams() instanceof dc9)) {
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
        bb5 bb5Var = this.s3;
        if (bb5Var != null) {
            bb5Var.i();
        }
        K1();
    }

    public void I1(wla wlaVar) {
    }
}
