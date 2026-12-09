package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class k64 extends FrameLayout {
    public boolean a;
    public final wr3 b;
    public boolean c;
    public float d;
    public float e;
    public boolean f;

    public k64(Context context, wr3 wr3Var) {
        super(context);
        this.b = wr3Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.a && (view instanceof zb9)) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (view instanceof gub) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), 0);
            return;
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        r64 r64Var;
        wr3 wr3Var = this.b;
        switch (wr3Var.a) {
            case 14:
                r64Var = ((ek8) wr3Var.b).s0;
                break;
            default:
                r64Var = ((kjb) wr3Var.b).j0;
                break;
        }
        if (r64Var == null) {
            return false;
        }
        if (motionEvent.getPointerCount() == 1) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.c = false;
                r64Var.n = false;
                r64Var.r = false;
                this.d = motionEvent.getX();
                this.e = motionEvent.getY();
                this.f = false;
                return true;
            }
            if (!this.f && actionMasked == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (this.c || n2f.a(x, y, this.d, this.e) > bm.e) {
                    this.c = true;
                    r64Var.n = true;
                    r64Var.e(x - this.d, y - this.e);
                    this.d = x;
                    this.e = y;
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                r64Var.n = false;
                r64Var.r = true;
                if (!this.c) {
                    switch (wr3Var.a) {
                        case 14:
                            ((ek8) wr3Var.b).n0(null, true);
                            break;
                        default:
                            kjb kjbVar = (kjb) wr3Var.b;
                            kjbVar.x0(null, true);
                            if (kjbVar.m0) {
                                gkb gkbVar = kjbVar.e2;
                                gkbVar.d1.f.l();
                                gkbVar.l0(-1, false, true);
                                kjbVar.m0 = false;
                            }
                            kjbVar.I0(false);
                            break;
                    }
                }
                invalidate();
                return false;
            }
            return true;
        }
        r64Var.n = false;
        r64Var.r = true;
        this.c = false;
        this.f = true;
        invalidate();
        return true;
    }
}
