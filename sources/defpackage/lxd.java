package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class lxd extends FrameLayout {
    public final byte a;
    public final nxd b;

    public lxd(nxd nxdVar, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = nxdVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        wf2 wf2Var;
        switch (this.a) {
            case 0:
                nxd nxdVar = this.b;
                if (nxdVar.y > 0.0f && nxdVar.w != null) {
                    nxdVar.x.reset();
                    float width = getWidth() / nxdVar.r.getWidth();
                    nxdVar.x.postScale(width, width);
                    nxdVar.s.setLocalMatrix(nxdVar.x);
                    nxdVar.w.setAlpha((int) (nxdVar.y * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), nxdVar.w);
                } else {
                    canvas2 = canvas;
                }
                if (nxdVar.R && (wf2Var = nxdVar.O) != null) {
                    wf2Var.i6 = nxdVar.S;
                    wf2Var.invalidate();
                    nxdVar.R = false;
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
                nxd nxdVar = this.b;
                if (view != nxdVar.N && view != nxdVar.M) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                canvas.clipRect(0.0f, an.V1(nxdVar.P, 0.0f, nxdVar.y), getWidth(), an.V1(nxdVar.Q, getHeight(), nxdVar.y));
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
                nxd nxdVar = this.b;
                nxdVar.e();
                for (int i3 = 0; i3 < getChildCount(); i3++) {
                    View childAt = getChildAt(i3);
                    ViewGroup viewGroup = nxdVar.W;
                    if (childAt == viewGroup) {
                        float f = nxdVar.X;
                        if (f > 0.0f) {
                            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    ViewGroup viewGroup2 = nxdVar.U;
                    if (childAt == viewGroup2) {
                        float f2 = nxdVar.V;
                        if (f2 > 0.0f) {
                            viewGroup2.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    vl9 vl9Var = nxdVar.T;
                    if (childAt == vl9Var) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(vl9Var.getTotalWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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
                nxd nxdVar = this.b;
                rn0.d(nxdVar.I, nxdVar.b);
                nxdVar.J.d();
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }
}
