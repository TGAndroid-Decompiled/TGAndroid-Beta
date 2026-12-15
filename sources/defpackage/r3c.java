package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class r3c extends FrameLayout {
    public final byte a;
    public final u3c b;

    public r3c(u3c u3cVar, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = u3cVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        yd2 yd2Var;
        switch (this.a) {
            case 0:
                u3c u3cVar = this.b;
                if (u3cVar.y > 0.0f && u3cVar.w != null) {
                    u3cVar.x.reset();
                    float width = getWidth() / u3cVar.r.getWidth();
                    u3cVar.x.postScale(width, width);
                    u3cVar.s.setLocalMatrix(u3cVar.x);
                    u3cVar.w.setAlpha((int) (u3cVar.y * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), u3cVar.w);
                } else {
                    canvas2 = canvas;
                }
                if (u3cVar.O && (yd2Var = u3cVar.L) != null) {
                    yd2Var.f6 = u3cVar.P;
                    yd2Var.invalidate();
                    u3cVar.O = false;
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
                u3c u3cVar = this.b;
                if (view != u3cVar.K && view != u3cVar.J) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                canvas.clipRect(0.0f, bm.U1(u3cVar.M, 0.0f, u3cVar.y), getWidth(), bm.U1(u3cVar.N, getHeight(), u3cVar.y));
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
                u3c u3cVar = this.b;
                u3cVar.e();
                for (int i3 = 0; i3 < getChildCount(); i3++) {
                    View childAt = getChildAt(i3);
                    ViewGroup viewGroup = u3cVar.T;
                    if (childAt == viewGroup) {
                        float f = u3cVar.U;
                        if (f > 0.0f) {
                            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    ViewGroup viewGroup2 = u3cVar.R;
                    if (childAt == viewGroup2) {
                        float f2 = u3cVar.S;
                        if (f2 > 0.0f) {
                            viewGroup2.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    kd9 kd9Var = u3cVar.Q;
                    if (childAt == kd9Var) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(kd9Var.getTotalWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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
                u3c u3cVar = this.b;
                em0.d(u3cVar.F, u3cVar.b);
                u3cVar.G.d();
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }
}
