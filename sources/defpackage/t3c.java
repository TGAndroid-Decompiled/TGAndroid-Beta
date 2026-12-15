package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class t3c extends FrameLayout {
    public final byte a;
    public final w3c b;

    public t3c(w3c w3cVar, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = w3cVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        yd2 yd2Var;
        switch (this.a) {
            case 0:
                w3c w3cVar = this.b;
                if (w3cVar.y > 0.0f && w3cVar.w != null) {
                    w3cVar.x.reset();
                    float width = getWidth() / w3cVar.r.getWidth();
                    w3cVar.x.postScale(width, width);
                    w3cVar.s.setLocalMatrix(w3cVar.x);
                    w3cVar.w.setAlpha((int) (w3cVar.y * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), w3cVar.w);
                } else {
                    canvas2 = canvas;
                }
                if (w3cVar.O && (yd2Var = w3cVar.L) != null) {
                    yd2Var.f6 = w3cVar.P;
                    yd2Var.invalidate();
                    w3cVar.O = false;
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
                w3c w3cVar = this.b;
                if (view != w3cVar.K && view != w3cVar.J) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                canvas.clipRect(0.0f, bm.U1(w3cVar.M, 0.0f, w3cVar.y), getWidth(), bm.U1(w3cVar.N, getHeight(), w3cVar.y));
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
                w3c w3cVar = this.b;
                w3cVar.e();
                for (int i3 = 0; i3 < getChildCount(); i3++) {
                    View childAt = getChildAt(i3);
                    ViewGroup viewGroup = w3cVar.T;
                    if (childAt == viewGroup) {
                        float f = w3cVar.U;
                        if (f > 0.0f) {
                            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    ViewGroup viewGroup2 = w3cVar.R;
                    if (childAt == viewGroup2) {
                        float f2 = w3cVar.S;
                        if (f2 > 0.0f) {
                            viewGroup2.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    md9 md9Var = w3cVar.Q;
                    if (childAt == md9Var) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(md9Var.getTotalWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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
                w3c w3cVar = this.b;
                em0.d(w3cVar.F, w3cVar.b);
                w3cVar.G.d();
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }
}
