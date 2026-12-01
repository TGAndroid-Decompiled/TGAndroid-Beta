package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class vm8 extends FrameLayout {
    public final byte a;
    public final zm8 b;

    public vm8(zm8 zm8Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = zm8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        yc2 yc2Var;
        switch (this.a) {
            case 0:
                zm8 zm8Var = this.b;
                if (zm8Var.E > 0.0f && zm8Var.x != null) {
                    zm8Var.y.reset();
                    float width = getWidth() / zm8Var.s.getWidth();
                    zm8Var.y.postScale(width, width);
                    zm8Var.w.setLocalMatrix(zm8Var.y);
                    zm8Var.x.setAlpha((int) (zm8Var.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), zm8Var.x);
                } else {
                    canvas2 = canvas;
                }
                if (zm8Var.P && (yc2Var = zm8Var.M) != null) {
                    yc2Var.d6 = zm8Var.Q;
                    yc2Var.invalidate();
                    zm8Var.P = false;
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
                zm8 zm8Var = this.b;
                if (view != zm8Var.L && view != zm8Var.K) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                canvas.clipRect(0.0f, gl.S1(zm8Var.N, 0.0f, zm8Var.E), getWidth(), gl.S1(zm8Var.O, getHeight(), zm8Var.E));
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
                zm8 zm8Var = this.b;
                zm8Var.e();
                for (int i3 = 0; i3 < getChildCount(); i3++) {
                    View childAt = getChildAt(i3);
                    ViewGroup viewGroup = zm8Var.U;
                    if (childAt == viewGroup) {
                        float f = zm8Var.V;
                        if (f > 0.0f) {
                            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    ViewGroup viewGroup2 = zm8Var.S;
                    if (childAt == viewGroup2) {
                        float f2 = zm8Var.T;
                        if (f2 > 0.0f) {
                            viewGroup2.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    y89 y89Var = zm8Var.R;
                    if (childAt == y89Var) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(y89Var.getTotalWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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
                zm8 zm8Var = this.b;
                fl0.d(zm8Var.G, zm8Var.c);
                zm8Var.H.d();
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }
}
