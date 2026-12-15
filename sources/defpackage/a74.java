package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class a74 extends FrameLayout {
    public boolean a;
    public final xl4 b;
    public boolean c;
    public float d;
    public float e;
    public boolean f;

    public a74(Context context, xl4 xl4Var) {
        super(context);
        this.b = xl4Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.a && (view instanceof xc9)) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (view instanceof awb) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), 0);
            return;
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        h74 h74Var;
        xl4 xl4Var = this.b;
        switch (xl4Var.a) {
            case 13:
                h74Var = ((bl8) xl4Var.b).t0;
                break;
            default:
                h74Var = ((dlb) xl4Var.b).k0;
                break;
        }
        if (h74Var == null) {
            return false;
        }
        if (motionEvent.getPointerCount() == 1) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.c = false;
                h74Var.n = false;
                h74Var.r = false;
                this.d = motionEvent.getX();
                this.e = motionEvent.getY();
                this.f = false;
                return true;
            }
            if (!this.f && actionMasked == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (this.c || p4f.a(x, y, this.d, this.e) > bm.e) {
                    this.c = true;
                    h74Var.n = true;
                    h74Var.e(x - this.d, y - this.e);
                    this.d = x;
                    this.e = y;
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                h74Var.n = false;
                h74Var.r = true;
                if (!this.c) {
                    switch (xl4Var.a) {
                        case 13:
                            ((bl8) xl4Var.b).n0(null, true);
                            break;
                        default:
                            dlb dlbVar = (dlb) xl4Var.b;
                            dlbVar.x0(null, true);
                            if (dlbVar.n0) {
                                zlb zlbVar = dlbVar.f2;
                                zlbVar.d1.f.l();
                                zlbVar.l0(-1, false, true);
                                dlbVar.n0 = false;
                            }
                            dlbVar.I0(false);
                            break;
                    }
                }
                invalidate();
                return false;
            }
            return true;
        }
        h74Var.n = false;
        h74Var.r = true;
        this.c = false;
        this.f = true;
        invalidate();
        return true;
    }
}
