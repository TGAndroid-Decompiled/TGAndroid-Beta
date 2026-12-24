package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class hz8 extends FrameLayout {
    public final byte a;
    public final kz8 b;

    public hz8(kz8 kz8Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = kz8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        eg2 eg2Var;
        switch (this.a) {
            case 0:
                kz8 kz8Var = this.b;
                if (kz8Var.H > 0.0f && kz8Var.x != null) {
                    kz8Var.y.reset();
                    float width = getWidth() / kz8Var.s.getWidth();
                    kz8Var.y.postScale(width, width);
                    kz8Var.w.setLocalMatrix(kz8Var.y);
                    kz8Var.x.setAlpha((int) (kz8Var.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), kz8Var.x);
                } else {
                    canvas2 = canvas;
                }
                if (kz8Var.S && (eg2Var = kz8Var.P) != null) {
                    eg2Var.j6 = kz8Var.T;
                    eg2Var.invalidate();
                    kz8Var.S = false;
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
                kz8 kz8Var = this.b;
                if (view != kz8Var.O && view != kz8Var.N) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                canvas.clipRect(0.0f, cn.V1(kz8Var.Q, 0.0f, kz8Var.H), getWidth(), cn.V1(kz8Var.R, getHeight(), kz8Var.H));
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
                kz8 kz8Var = this.b;
                kz8Var.e();
                for (int i3 = 0; i3 < getChildCount(); i3++) {
                    View childAt = getChildAt(i3);
                    ViewGroup viewGroup = kz8Var.X;
                    if (childAt == viewGroup) {
                        float f = kz8Var.Y;
                        if (f > 0.0f) {
                            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    ViewGroup viewGroup2 = kz8Var.V;
                    if (childAt == viewGroup2) {
                        float f2 = kz8Var.W;
                        if (f2 > 0.0f) {
                            viewGroup2.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    bm9 bm9Var = kz8Var.U;
                    if (childAt == bm9Var) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(bm9Var.getTotalWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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
                kz8 kz8Var = this.b;
                vn0.d(kz8Var.J, kz8Var.c);
                kz8Var.K.d();
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }
}
