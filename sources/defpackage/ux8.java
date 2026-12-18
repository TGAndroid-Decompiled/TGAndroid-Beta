package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class ux8 extends FrameLayout {
    public final byte a;
    public final xx8 b;

    public ux8(xx8 xx8Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = xx8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        bf2 bf2Var;
        switch (this.a) {
            case 0:
                xx8 xx8Var = this.b;
                if (xx8Var.H > 0.0f && xx8Var.x != null) {
                    xx8Var.y.reset();
                    float width = getWidth() / xx8Var.s.getWidth();
                    xx8Var.y.postScale(width, width);
                    xx8Var.w.setLocalMatrix(xx8Var.y);
                    xx8Var.x.setAlpha((int) (xx8Var.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), xx8Var.x);
                } else {
                    canvas2 = canvas;
                }
                if (xx8Var.S && (bf2Var = xx8Var.P) != null) {
                    bf2Var.j6 = xx8Var.T;
                    bf2Var.invalidate();
                    xx8Var.S = false;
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
                xx8 xx8Var = this.b;
                if (view != xx8Var.O && view != xx8Var.N) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                canvas.clipRect(0.0f, cm.U1(xx8Var.Q, 0.0f, xx8Var.H), getWidth(), cm.U1(xx8Var.R, getHeight(), xx8Var.H));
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
                xx8 xx8Var = this.b;
                xx8Var.e();
                for (int i3 = 0; i3 < getChildCount(); i3++) {
                    View childAt = getChildAt(i3);
                    ViewGroup viewGroup = xx8Var.X;
                    if (childAt == viewGroup) {
                        float f = xx8Var.Y;
                        if (f > 0.0f) {
                            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    ViewGroup viewGroup2 = xx8Var.V;
                    if (childAt == viewGroup2) {
                        float f2 = xx8Var.W;
                        if (f2 > 0.0f) {
                            viewGroup2.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    hk9 hk9Var = xx8Var.U;
                    if (childAt == hk9Var) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(hk9Var.getTotalWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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
                xx8 xx8Var = this.b;
                um0.d(xx8Var.J, xx8Var.c);
                xx8Var.K.d();
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }
}
