package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class rl8 extends FrameLayout {
    public final byte a;
    public final ul8 b;

    public rl8(ul8 ul8Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = ul8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        fc2 fc2Var;
        switch (this.a) {
            case 0:
                ul8 ul8Var = this.b;
                if (ul8Var.E > 0.0f && ul8Var.x != null) {
                    ul8Var.y.reset();
                    float width = getWidth() / ul8Var.s.getWidth();
                    ul8Var.y.postScale(width, width);
                    ul8Var.w.setLocalMatrix(ul8Var.y);
                    ul8Var.x.setAlpha((int) (ul8Var.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ul8Var.x);
                } else {
                    canvas2 = canvas;
                }
                if (ul8Var.P && (fc2Var = ul8Var.M) != null) {
                    fc2Var.d6 = ul8Var.Q;
                    fc2Var.invalidate();
                    ul8Var.P = false;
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
                ul8 ul8Var = this.b;
                if (view != ul8Var.L && view != ul8Var.K) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                canvas.clipRect(0.0f, hl.S1(ul8Var.N, 0.0f, ul8Var.E), getWidth(), hl.S1(ul8Var.O, getHeight(), ul8Var.E));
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
                ul8 ul8Var = this.b;
                ul8Var.e();
                for (int i3 = 0; i3 < getChildCount(); i3++) {
                    View childAt = getChildAt(i3);
                    ViewGroup viewGroup = ul8Var.U;
                    if (childAt == viewGroup) {
                        float f = ul8Var.V;
                        if (f > 0.0f) {
                            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    ViewGroup viewGroup2 = ul8Var.S;
                    if (childAt == viewGroup2) {
                        float f2 = ul8Var.T;
                        if (f2 > 0.0f) {
                            viewGroup2.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    w79 w79Var = ul8Var.R;
                    if (childAt == w79Var) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(w79Var.getTotalWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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
                ul8 ul8Var = this.b;
                uk0.c(ul8Var.G, ul8Var.c);
                ul8Var.H.d();
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }
}
