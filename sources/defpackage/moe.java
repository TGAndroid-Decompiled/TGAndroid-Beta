package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class moe extends FrameLayout {
    public final byte a;
    public final ooe b;

    public moe(ooe ooeVar, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = ooeVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        od2 od2Var;
        switch (this.a) {
            case 0:
                ooe ooeVar = this.b;
                if (ooeVar.y > 0.0f && ooeVar.w != null) {
                    ooeVar.x.reset();
                    float width = getWidth() / ooeVar.r.getWidth();
                    ooeVar.x.postScale(width, width);
                    ooeVar.s.setLocalMatrix(ooeVar.x);
                    ooeVar.w.setAlpha((int) (ooeVar.y * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ooeVar.w);
                } else {
                    canvas2 = canvas;
                }
                if (ooeVar.R && (od2Var = ooeVar.O) != null) {
                    od2Var.i6 = ooeVar.S;
                    od2Var.invalidate();
                    ooeVar.R = false;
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
                ooe ooeVar = this.b;
                if (view != ooeVar.N && view != ooeVar.M) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                canvas.clipRect(0.0f, nm.V1(ooeVar.P, 0.0f, ooeVar.y), getWidth(), nm.V1(ooeVar.Q, getHeight(), ooeVar.y));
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
                ooe ooeVar = this.b;
                ooeVar.e();
                for (int i3 = 0; i3 < getChildCount(); i3++) {
                    View childAt = getChildAt(i3);
                    ViewGroup viewGroup = ooeVar.W;
                    if (childAt == viewGroup) {
                        float f = ooeVar.X;
                        if (f > 0.0f) {
                            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    ViewGroup viewGroup2 = ooeVar.U;
                    if (childAt == viewGroup2) {
                        float f2 = ooeVar.V;
                        if (f2 > 0.0f) {
                            viewGroup2.measure(View.MeasureSpec.makeMeasureSpec(Math.min(size, (int) f2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                        }
                    }
                    vc9 vc9Var = ooeVar.T;
                    if (childAt == vc9Var) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(vc9Var.getTotalWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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
                ooe ooeVar = this.b;
                vm0.d(ooeVar.I, ooeVar.b);
                ooeVar.J.d();
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }
}
