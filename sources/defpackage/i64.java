package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class i64 extends FrameLayout {
    public boolean a;
    public final dd3 b;
    public boolean c;
    public float d;
    public float e;
    public boolean f;

    public i64(Context context, dd3 dd3Var) {
        super(context);
        this.b = dd3Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.a && (view instanceof qb9)) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (view instanceof bub) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), 0);
            return;
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        p64 p64Var;
        dd3 dd3Var = this.b;
        switch (dd3Var.a) {
            case 17:
                p64Var = ((vj8) dd3Var.b).s0;
                break;
            default:
                p64Var = ((fjb) dd3Var.b).j0;
                break;
        }
        if (p64Var == null) {
            return false;
        }
        if (motionEvent.getPointerCount() == 1) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.c = false;
                p64Var.n = false;
                p64Var.r = false;
                this.d = motionEvent.getX();
                this.e = motionEvent.getY();
                this.f = false;
                return true;
            }
            if (!this.f && actionMasked == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (this.c || e2f.a(x, y, this.d, this.e) > am.e) {
                    this.c = true;
                    p64Var.n = true;
                    p64Var.e(x - this.d, y - this.e);
                    this.d = x;
                    this.e = y;
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                p64Var.n = false;
                p64Var.r = true;
                if (!this.c) {
                    switch (dd3Var.a) {
                        case 17:
                            ((vj8) dd3Var.b).n0(null, true);
                            break;
                        default:
                            fjb fjbVar = (fjb) dd3Var.b;
                            fjbVar.x0(null, true);
                            if (fjbVar.m0) {
                                bkb bkbVar = fjbVar.e2;
                                bkbVar.d1.f.l();
                                bkbVar.l0(-1, false, true);
                                fjbVar.m0 = false;
                            }
                            fjbVar.I0(false);
                            break;
                    }
                }
                invalidate();
                return false;
            }
            return true;
        }
        p64Var.n = false;
        p64Var.r = true;
        this.c = false;
        this.f = true;
        invalidate();
        return true;
    }
}
