package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class c1c extends FrameLayout {
    public final byte a;
    public final f1c b;

    public c1c(f1c f1cVar, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = f1cVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        qd2 qd2Var;
        switch (this.a) {
            case 0:
                f1c f1cVar = this.b;
                if (f1cVar.y > 0.0f && f1cVar.w != null) {
                    f1cVar.x.reset();
                    float width = getWidth() / f1cVar.r.getWidth();
                    f1cVar.x.postScale(width, width);
                    f1cVar.s.setLocalMatrix(f1cVar.x);
                    f1cVar.w.setAlpha((int) (f1cVar.y * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), f1cVar.w);
                } else {
                    canvas2 = canvas;
                }
                if (f1cVar.O && (qd2Var = f1cVar.L) != null) {
                    qd2Var.e6 = f1cVar.P;
                    qd2Var.invalidate();
                    f1cVar.O = false;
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
                f1c f1cVar = this.b;
                if (view != f1cVar.K && view != f1cVar.J) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                canvas.clipRect(0.0f, ul.T1(f1cVar.M, 0.0f, f1cVar.y), getWidth(), ul.T1(f1cVar.N, getHeight(), f1cVar.y));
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
                f1c f1cVar = this.b;
                f1cVar.e();
                for (int i3 = 0; i3 < getChildCount(); i3++) {
                    View childAt = getChildAt(i3);
                    ViewGroup viewGroup = f1cVar.T;
                    if (childAt == viewGroup) {
                        float f = f1cVar.U;
                        if (f > 0.0f) {
                            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    ViewGroup viewGroup2 = f1cVar.R;
                    if (childAt == viewGroup2) {
                        float f2 = f1cVar.S;
                        if (f2 > 0.0f) {
                            viewGroup2.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    ib9 ib9Var = f1cVar.Q;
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
                f1c f1cVar = this.b;
                yl0.d(f1cVar.F, f1cVar.b);
                f1cVar.G.d();
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }
}
