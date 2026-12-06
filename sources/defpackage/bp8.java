package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class bp8 extends FrameLayout {
    public final byte a;
    public final fp8 b;

    public bp8(fp8 fp8Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = fp8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        qd2 qd2Var;
        switch (this.a) {
            case 0:
                fp8 fp8Var = this.b;
                if (fp8Var.E > 0.0f && fp8Var.x != null) {
                    fp8Var.y.reset();
                    float width = getWidth() / fp8Var.s.getWidth();
                    fp8Var.y.postScale(width, width);
                    fp8Var.w.setLocalMatrix(fp8Var.y);
                    fp8Var.x.setAlpha((int) (fp8Var.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), fp8Var.x);
                } else {
                    canvas2 = canvas;
                }
                if (fp8Var.P && (qd2Var = fp8Var.M) != null) {
                    qd2Var.f6 = fp8Var.Q;
                    qd2Var.invalidate();
                    fp8Var.P = false;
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
                fp8 fp8Var = this.b;
                if (view != fp8Var.L && view != fp8Var.K) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                canvas.clipRect(0.0f, ul.T1(fp8Var.N, 0.0f, fp8Var.E), getWidth(), ul.T1(fp8Var.O, getHeight(), fp8Var.E));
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
                fp8 fp8Var = this.b;
                fp8Var.e();
                for (int i3 = 0; i3 < getChildCount(); i3++) {
                    View childAt = getChildAt(i3);
                    ViewGroup viewGroup = fp8Var.U;
                    if (childAt == viewGroup) {
                        float f = fp8Var.V;
                        if (f > 0.0f) {
                            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    ViewGroup viewGroup2 = fp8Var.S;
                    if (childAt == viewGroup2) {
                        float f2 = fp8Var.T;
                        if (f2 > 0.0f) {
                            viewGroup2.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    ib9 ib9Var = fp8Var.R;
                    if (childAt == ib9Var) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(ib9Var.getTotalWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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
                fp8 fp8Var = this.b;
                yl0.d(fp8Var.G, fp8Var.c);
                fp8Var.H.d();
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }
}
