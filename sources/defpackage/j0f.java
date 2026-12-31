package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class j0f extends FrameLayout {
    public final byte a;
    public final l0f b;

    public j0f(l0f l0fVar, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = l0fVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        hc2 hc2Var;
        switch (this.a) {
            case 0:
                l0f l0fVar = this.b;
                if (l0fVar.y > 0.0f && l0fVar.w != null) {
                    l0fVar.x.reset();
                    float width = getWidth() / l0fVar.r.getWidth();
                    l0fVar.x.postScale(width, width);
                    l0fVar.s.setLocalMatrix(l0fVar.x);
                    l0fVar.w.setAlpha((int) (l0fVar.y * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), l0fVar.w);
                } else {
                    canvas2 = canvas;
                }
                if (l0fVar.R && (hc2Var = l0fVar.O) != null) {
                    hc2Var.i6 = l0fVar.S;
                    hc2Var.invalidate();
                    l0fVar.R = false;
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
                l0f l0fVar = this.b;
                if (view != l0fVar.N && view != l0fVar.M) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                canvas.clipRect(0.0f, pm.V1(l0fVar.P, 0.0f, l0fVar.y), getWidth(), pm.V1(l0fVar.Q, getHeight(), l0fVar.y));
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
                l0f l0fVar = this.b;
                l0fVar.e();
                for (int i3 = 0; i3 < getChildCount(); i3++) {
                    View childAt = getChildAt(i3);
                    ViewGroup viewGroup = l0fVar.W;
                    if (childAt == viewGroup) {
                        float f = l0fVar.X;
                        if (f > 0.0f) {
                            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    ViewGroup viewGroup2 = l0fVar.U;
                    if (childAt == viewGroup2) {
                        float f2 = l0fVar.V;
                        if (f2 > 0.0f) {
                            viewGroup2.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    c99 c99Var = l0fVar.T;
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
                l0f l0fVar = this.b;
                pm0.d(l0fVar.I, l0fVar.b);
                l0fVar.J.d();
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }
}
