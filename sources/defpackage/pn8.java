package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class pn8 extends FrameLayout {
    public final byte a;
    public final sn8 b;

    public pn8(sn8 sn8Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = sn8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        hc2 hc2Var;
        switch (this.a) {
            case 0:
                sn8 sn8Var = this.b;
                if (sn8Var.H > 0.0f && sn8Var.x != null) {
                    sn8Var.y.reset();
                    float width = getWidth() / sn8Var.s.getWidth();
                    sn8Var.y.postScale(width, width);
                    sn8Var.w.setLocalMatrix(sn8Var.y);
                    sn8Var.x.setAlpha((int) (sn8Var.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), sn8Var.x);
                } else {
                    canvas2 = canvas;
                }
                if (sn8Var.S && (hc2Var = sn8Var.P) != null) {
                    hc2Var.j6 = sn8Var.T;
                    hc2Var.invalidate();
                    sn8Var.S = false;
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
                sn8 sn8Var = this.b;
                if (view != sn8Var.O && view != sn8Var.N) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                canvas.clipRect(0.0f, pm.V1(sn8Var.Q, 0.0f, sn8Var.H), getWidth(), pm.V1(sn8Var.R, getHeight(), sn8Var.H));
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
                sn8 sn8Var = this.b;
                sn8Var.e();
                for (int i3 = 0; i3 < getChildCount(); i3++) {
                    View childAt = getChildAt(i3);
                    ViewGroup viewGroup = sn8Var.X;
                    if (childAt == viewGroup) {
                        float f = sn8Var.Y;
                        if (f > 0.0f) {
                            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    ViewGroup viewGroup2 = sn8Var.V;
                    if (childAt == viewGroup2) {
                        float f2 = sn8Var.W;
                        if (f2 > 0.0f) {
                            viewGroup2.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    c99 c99Var = sn8Var.U;
                    if (childAt == c99Var) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(c99Var.getTotalWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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
                sn8 sn8Var = this.b;
                pm0.d(sn8Var.J, sn8Var.c);
                sn8Var.K.d();
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }
}
