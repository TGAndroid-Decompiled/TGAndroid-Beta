package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class ks8 extends FrameLayout {
    public final byte a;
    public final ns8 b;

    public ks8(ns8 ns8Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = ns8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        pd2 pd2Var;
        switch (this.a) {
            case 0:
                ns8 ns8Var = this.b;
                if (ns8Var.H > 0.0f && ns8Var.x != null) {
                    ns8Var.y.reset();
                    float width = getWidth() / ns8Var.s.getWidth();
                    ns8Var.y.postScale(width, width);
                    ns8Var.w.setLocalMatrix(ns8Var.y);
                    ns8Var.x.setAlpha((int) (ns8Var.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ns8Var.x);
                } else {
                    canvas2 = canvas;
                }
                if (ns8Var.S && (pd2Var = ns8Var.P) != null) {
                    pd2Var.j6 = ns8Var.T;
                    pd2Var.invalidate();
                    ns8Var.S = false;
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
                ns8 ns8Var = this.b;
                if (view != ns8Var.O && view != ns8Var.N) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                canvas.clipRect(0.0f, nm.V1(ns8Var.Q, 0.0f, ns8Var.H), getWidth(), nm.V1(ns8Var.R, getHeight(), ns8Var.H));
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
                ns8 ns8Var = this.b;
                ns8Var.e();
                for (int i3 = 0; i3 < getChildCount(); i3++) {
                    View childAt = getChildAt(i3);
                    ViewGroup viewGroup = ns8Var.X;
                    if (childAt == viewGroup) {
                        float f = ns8Var.Y;
                        if (f > 0.0f) {
                            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    ViewGroup viewGroup2 = ns8Var.V;
                    if (childAt == viewGroup2) {
                        float f2 = ns8Var.W;
                        if (f2 > 0.0f) {
                            viewGroup2.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    ne9 ne9Var = ns8Var.U;
                    if (childAt == ne9Var) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(ne9Var.getTotalWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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
                ns8 ns8Var = this.b;
                vm0.d(ns8Var.J, ns8Var.c);
                ns8Var.K.d();
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }
}
