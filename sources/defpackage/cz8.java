package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class cz8 extends FrameLayout {
    public final byte a;
    public final fz8 b;

    public cz8(fz8 fz8Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = fz8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        wf2 wf2Var;
        switch (this.a) {
            case 0:
                fz8 fz8Var = this.b;
                if (fz8Var.H > 0.0f && fz8Var.x != null) {
                    fz8Var.y.reset();
                    float width = getWidth() / fz8Var.s.getWidth();
                    fz8Var.y.postScale(width, width);
                    fz8Var.w.setLocalMatrix(fz8Var.y);
                    fz8Var.x.setAlpha((int) (fz8Var.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), fz8Var.x);
                } else {
                    canvas2 = canvas;
                }
                if (fz8Var.S && (wf2Var = fz8Var.P) != null) {
                    wf2Var.j6 = fz8Var.T;
                    wf2Var.invalidate();
                    fz8Var.S = false;
                }
                super.dispatchDraw(canvas2);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        switch (this.a) {
            case 0:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    this.b.b(true);
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 1:
                fz8 fz8Var = this.b;
                if (view != fz8Var.O && view != fz8Var.N) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                canvas.clipRect(0.0f, an.V1(fz8Var.Q, 0.0f, fz8Var.H), getWidth(), an.V1(fz8Var.R, getHeight(), fz8Var.H));
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                this.b.d();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 2:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                fz8 fz8Var = this.b;
                fz8Var.e();
                for (int i3 = 0; i3 < getChildCount(); i3++) {
                    View childAt = getChildAt(i3);
                    ViewGroup viewGroup = fz8Var.X;
                    if (childAt == viewGroup) {
                        float f = fz8Var.Y;
                        if (f > 0.0f) {
                            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    ViewGroup viewGroup2 = fz8Var.V;
                    if (childAt == viewGroup2) {
                        float f2 = fz8Var.W;
                        if (f2 > 0.0f) {
                            viewGroup2.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    vl9 vl9Var = fz8Var.U;
                    if (childAt == vl9Var) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(vl9Var.getTotalWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                    }
                }
                setMeasuredDimension(size, size2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                super.onSizeChanged(i, i2, i3, i4);
                fz8 fz8Var = this.b;
                rn0.d(fz8Var.J, fz8Var.c);
                fz8Var.K.d();
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }
}
