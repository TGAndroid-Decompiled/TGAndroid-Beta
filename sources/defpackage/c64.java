package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class c64 extends FrameLayout {
    public boolean a;
    public final yi4 b;
    public boolean c;
    public float d;
    public float e;
    public boolean f;

    public c64(Context context, yi4 yi4Var) {
        super(context);
        this.b = yi4Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.a && (view instanceof ka9)) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (view instanceof dtb) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), 0);
            return;
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        j64 j64Var;
        yi4 yi4Var = this.b;
        switch (yi4Var.a) {
            case 13:
                j64Var = ((ri8) yi4Var.b).M0;
                break;
            default:
                j64Var = ((fib) yi4Var.b).D0;
                break;
        }
        if (j64Var == null) {
            return false;
        }
        if (motionEvent.getPointerCount() == 1) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.c = false;
                j64Var.n = false;
                j64Var.r = false;
                this.d = motionEvent.getX();
                this.e = motionEvent.getY();
                this.f = false;
                return true;
            }
            if (!this.f && actionMasked == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (this.c || o1f.a(x, y, this.d, this.e) > pl.e) {
                    this.c = true;
                    j64Var.n = true;
                    j64Var.e(x - this.d, y - this.e);
                    this.d = x;
                    this.e = y;
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                j64Var.n = false;
                j64Var.r = true;
                if (!this.c) {
                    switch (yi4Var.a) {
                        case 13:
                            ((ri8) yi4Var.b).v0(null, true);
                            break;
                        default:
                            fib fibVar = (fib) yi4Var.b;
                            fibVar.E0(null, true);
                            if (fibVar.G0) {
                                bjb bjbVar = fibVar.y2;
                                bjbVar.d1.f.l();
                                bjbVar.l0(-1, false, true);
                                fibVar.G0 = false;
                            }
                            fibVar.P0(false);
                            break;
                    }
                }
                invalidate();
                return false;
            }
            return true;
        }
        j64Var.n = false;
        j64Var.r = true;
        this.c = false;
        this.f = true;
        invalidate();
        return true;
    }
}
