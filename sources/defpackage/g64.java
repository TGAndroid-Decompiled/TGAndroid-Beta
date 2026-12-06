package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class g64 extends FrameLayout {
    public boolean a;
    public final kt4 b;
    public boolean c;
    public float d;
    public float e;
    public boolean f;

    public g64(Context context, kt4 kt4Var) {
        super(context);
        this.b = kt4Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.a && (view instanceof ta9)) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (view instanceof ktb) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), 0);
            return;
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        n64 n64Var;
        kt4 kt4Var = this.b;
        switch (kt4Var.a) {
            case 9:
                n64Var = ((zi8) kt4Var.b).s0;
                break;
            default:
                n64Var = ((oib) kt4Var.b).j0;
                break;
        }
        if (n64Var == null) {
            return false;
        }
        if (motionEvent.getPointerCount() == 1) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.c = false;
                n64Var.n = false;
                n64Var.r = false;
                this.d = motionEvent.getX();
                this.e = motionEvent.getY();
                this.f = false;
                return true;
            }
            if (!this.f && actionMasked == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (this.c || s1f.a(x, y, this.d, this.e) > ul.e) {
                    this.c = true;
                    n64Var.n = true;
                    n64Var.e(x - this.d, y - this.e);
                    this.d = x;
                    this.e = y;
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                n64Var.n = false;
                n64Var.r = true;
                if (!this.c) {
                    switch (kt4Var.a) {
                        case 9:
                            ((zi8) kt4Var.b).n0(null, true);
                            break;
                        default:
                            oib oibVar = (oib) kt4Var.b;
                            oibVar.x0(null, true);
                            if (oibVar.m0) {
                                kjb kjbVar = oibVar.e2;
                                kjbVar.d1.f.l();
                                kjbVar.l0(-1, false, true);
                                oibVar.m0 = false;
                            }
                            oibVar.I0(false);
                            break;
                    }
                }
                invalidate();
                return false;
            }
            return true;
        }
        n64Var.n = false;
        n64Var.r = true;
        this.c = false;
        this.f = true;
        invalidate();
        return true;
    }
}
