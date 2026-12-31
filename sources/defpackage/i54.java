package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class i54 extends FrameLayout {
    public boolean a;
    public final bn3 b;
    public boolean c;
    public float d;
    public float e;
    public boolean f;

    public i54(Context context, bn3 bn3Var) {
        super(context);
        this.b = bn3Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.a && (view instanceof o89)) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (view instanceof rse) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), 0);
            return;
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        p54 p54Var;
        bn3 bn3Var = this.b;
        switch (bn3Var.a) {
            case 15:
                p54Var = ((oh8) bn3Var.b).w0;
                break;
            default:
                p54Var = ((sdb) bn3Var.b).n0;
                break;
        }
        if (p54Var == null) {
            return false;
        }
        if (motionEvent.getPointerCount() == 1) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.c = false;
                p54Var.n = false;
                p54Var.r = false;
                this.d = motionEvent.getX();
                this.e = motionEvent.getY();
                this.f = false;
                return true;
            }
            if (!this.f && actionMasked == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (this.c || n3i.a(x, y, this.d, this.e) > pm.e) {
                    this.c = true;
                    p54Var.n = true;
                    p54Var.e(x - this.d, y - this.e);
                    this.d = x;
                    this.e = y;
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                p54Var.n = false;
                p54Var.r = true;
                if (!this.c) {
                    switch (bn3Var.a) {
                        case 15:
                            ((oh8) bn3Var.b).n0(null, true);
                            break;
                        default:
                            sdb sdbVar = (sdb) bn3Var.b;
                            sdbVar.x0(null, true);
                            if (sdbVar.q0) {
                                neb nebVar = sdbVar.k2;
                                nebVar.g1.f.l();
                                nebVar.l0(-1, false, true);
                                sdbVar.q0 = false;
                            }
                            sdbVar.I0(false);
                            break;
                    }
                }
                invalidate();
                return false;
            }
            return true;
        }
        p54Var.n = false;
        p54Var.r = true;
        this.c = false;
        this.f = true;
        invalidate();
        return true;
    }
}
