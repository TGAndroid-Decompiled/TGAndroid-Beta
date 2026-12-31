package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class eb8 extends dm5 {
    public final un d;
    public final un e;
    public final gf1 f;
    public final un h;
    public final un n;
    public boolean r;
    public boolean s;
    public final vb8 w;
    public final efb x;
    public final xb8 y;

    public eb8(xb8 xb8Var, Context context, vb8 vb8Var, efb efbVar) {
        super(context);
        this.y = xb8Var;
        this.w = vb8Var;
        this.x = efbVar;
        t43 t43Var = t43.f;
        this.d = new un(150L, this, t43Var);
        this.e = new un(150L, this, t43Var);
        this.f = new gf1(32, 102, 240);
        un unVar = new un(this);
        this.h = unVar;
        un unVar2 = new un(this);
        this.n = unVar2;
        unVar.g = 500L;
        unVar2.g = 100L;
    }

    public final void b(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb8.b(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        id6 id6Var;
        xb8 xb8Var = this.y;
        y40 y40Var = xb8Var.q2;
        if (xb8Var.o1 && !xb8Var.G2 && ((ny) y40Var.e) != null && (id6Var = (id6) y40Var.b) != null && id6Var.p() && ((ny) y40Var.e).dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.y.N0) {
            if (this.r) {
                c41 c41Var = c41.x;
                if (c41Var != null && view == c41Var.e) {
                    if (this.s) {
                        return super.drawChild(canvas, view, j);
                    }
                    return true;
                }
                return super.drawChild(canvas, view, j);
            }
            return super.drawChild(canvas, view, j);
        }
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y.O0.i();
        setTag(2131296353, new pz(this, (byte) 16));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xb8 xb8Var = this.y;
        xb8Var.O0.j();
        setTag(2131296353, null);
        tb8 tb8Var = xb8Var.u1;
        if (tb8Var != null) {
            efb efbVar = ((web) tb8Var).d;
            efbVar.b1 = false;
            efbVar.U();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.c0.getLayoutParams();
        layoutParams.rightMargin = pm.M(42.0f);
        layoutParams.topMargin = pm.M(15.0f);
        super.onMeasure(i, i2);
    }
}
