package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class kc8 extends bn5 {
    public final zm d;
    public final zm e;
    public final mf1 f;
    public final zm h;
    public final zm n;
    public boolean r;
    public boolean s;
    public final bd8 w;
    public final dkb x;
    public final dd8 y;

    public kc8(dd8 dd8Var, Context context, bd8 bd8Var, dkb dkbVar) {
        super(context);
        this.y = dd8Var;
        this.w = bd8Var;
        this.x = dkbVar;
        n63 n63Var = n63.f;
        this.d = new zm(150L, this, n63Var);
        this.e = new zm(150L, this, n63Var);
        this.f = new mf1(32, 102, 240);
        zm zmVar = new zm(this);
        this.h = zmVar;
        zm zmVar2 = new zm(this);
        this.n = zmVar2;
        zmVar.g = 500L;
        zmVar2.g = 100L;
    }

    public final void b(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kc8.b(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kc8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ne6 ne6Var;
        dd8 dd8Var = this.y;
        f40 f40Var = dd8Var.m2;
        if (dd8Var.k1 && !dd8Var.C2 && ((ay) f40Var.e) != null && (ne6Var = (ne6) f40Var.b) != null && ne6Var.p() && ((ay) f40Var.e).dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.y.J0) {
            if (this.r) {
                z31 z31Var = z31.x;
                if (z31Var != null && view == z31Var.e) {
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
        this.y.K0.i();
        setTag(2131296353, new yy(this, (byte) 14));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dd8 dd8Var = this.y;
        dd8Var.K0.j();
        setTag(2131296353, null);
        zc8 zc8Var = dd8Var.q1;
        if (zc8Var != null) {
            dkb dkbVar = ((ujb) zc8Var).d;
            dkbVar.Y0 = false;
            dkbVar.U();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.V.getLayoutParams();
        layoutParams.rightMargin = ul.M(42.0f);
        layoutParams.topMargin = ul.M(15.0f);
        super.onMeasure(i, i2);
    }
}
