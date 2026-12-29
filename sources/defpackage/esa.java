package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
public abstract class esa extends kra {
    public TextPaint n3;
    public StaticLayout o3;
    public float p3;
    public float q3;
    public fs6 r3;
    public vd5 s3;
    public zd5 t3;

    public final void J1(View view) {
        if (view instanceof sd5) {
            vd5 vd5Var = this.s3;
            if (vd5Var != null && vd5Var.g()) {
                if (view.getWidth() > 0) {
                    ((sd5) view).a(this.s3.c.B / view.getWidth(), 1.0f);
                    return;
                }
                return;
            }
            ((sd5) view).a(1.0f, 1.0f);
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
        vd5 vd5Var = this.s3;
        if (vd5Var != null && vd5Var.g()) {
            int itemDecorationCount = getItemDecorationCount();
            for (int i = 0; i < itemDecorationCount; i++) {
                mh9 b0 = b0(i);
                if (b0 instanceof np5) {
                    ((np5) b0).e(canvas, rectF);
                }
            }
            this.t3.a(canvas, rectF, j);
            return;
        }
        super.Q0(canvas, rectF, j);
    }

    @Override
    public final void a(epb epbVar, RectF rectF) {
        vd5 vd5Var = this.s3;
        if (vd5Var != null && vd5Var.g()) {
            epbVar.b = true;
        } else {
            super.a(epbVar, rectF);
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        SparseArray<Float> messageAlphaEnter = getMessageAlphaEnter();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            int S = nsa.S(childAt);
            float f = 1.0f;
            if (S != 0 && messageAlphaEnter != null && messageAlphaEnter.get(S, null) != null) {
                f = messageAlphaEnter.get(S, Float.valueOf(1.0f)).floatValue();
            }
            if (childAt instanceof qsa) {
                qsa qsaVar = (qsa) childAt;
                I1(qsaVar);
                if (qsaVar.w != f) {
                    qsaVar.w = f;
                    qsaVar.invalidate();
                }
            } else if (childAt instanceof cpa) {
                ((cpa) childAt).setEnterAnimationAlpha(f);
            } else if (childAt instanceof yoa) {
                ((yoa) childAt).setEnterAnimationAlpha(f);
            }
        }
        super.dispatchDraw(canvas);
        zd5 zd5Var = this.t3;
        if (zd5Var != null) {
            zd5Var.a(canvas, null, getDrawingTime());
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zd5 zd5Var = this.t3;
        if (zd5Var != null && !zd5Var.d && zd5Var.b.g() && (view.getLayoutParams() instanceof oh9)) {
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
        vd5 vd5Var = this.s3;
        if (vd5Var != null) {
            vd5Var.i();
        }
        K1();
    }

    public void I1(qsa qsaVar) {
    }
}
