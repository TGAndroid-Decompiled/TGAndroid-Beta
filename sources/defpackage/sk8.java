package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class sk8 extends FrameLayout {
    public final byte a;
    public final vk8 b;

    public sk8(vk8 vk8Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = vk8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        bd2 bd2Var;
        switch (this.a) {
            case 0:
                vk8 vk8Var = this.b;
                if (vk8Var.E > 0.0f && vk8Var.x != null) {
                    vk8Var.y.reset();
                    float width = getWidth() / vk8Var.s.getWidth();
                    vk8Var.y.postScale(width, width);
                    vk8Var.w.setLocalMatrix(vk8Var.y);
                    vk8Var.x.setAlpha((int) (vk8Var.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), vk8Var.x);
                } else {
                    canvas2 = canvas;
                }
                if (vk8Var.P && (bd2Var = vk8Var.M) != null) {
                    bd2Var.d6 = vk8Var.Q;
                    bd2Var.invalidate();
                    vk8Var.P = false;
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
                vk8 vk8Var = this.b;
                if (view != vk8Var.L && view != vk8Var.K) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                canvas.clipRect(0.0f, hm.R1(vk8Var.N, 0.0f, vk8Var.E), getWidth(), hm.R1(vk8Var.O, getHeight(), vk8Var.E));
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
                vk8 vk8Var = this.b;
                vk8Var.e();
                for (int i3 = 0; i3 < getChildCount(); i3++) {
                    View childAt = getChildAt(i3);
                    ViewGroup viewGroup = vk8Var.U;
                    if (childAt == viewGroup) {
                        float f = vk8Var.V;
                        if (f > 0.0f) {
                            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    ViewGroup viewGroup2 = vk8Var.S;
                    if (childAt == viewGroup2) {
                        float f2 = vk8Var.T;
                        if (f2 > 0.0f) {
                            viewGroup2.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    x69 x69Var = vk8Var.R;
                    if (childAt == x69Var) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(x69Var.getTotalWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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
                vk8 vk8Var = this.b;
                ul0.c(vk8Var.G, vk8Var.c);
                vk8Var.H.d();
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }
}
