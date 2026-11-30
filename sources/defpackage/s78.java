package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class s78 extends rj5 {
    public final lm d;
    public final lm e;
    public final he1 f;
    public final lm h;
    public final lm n;
    public boolean r;
    public boolean s;
    public final k88 w;
    public final cfb x;
    public final m88 y;

    public s78(m88 m88Var, Context context, k88 k88Var, cfb cfbVar) {
        super(context);
        this.y = m88Var;
        this.w = k88Var;
        this.x = cfbVar;
        t43 t43Var = t43.f;
        this.d = new lm(150L, this, t43Var);
        this.e = new lm(150L, this, t43Var);
        this.f = new he1(32, 102, 240);
        lm lmVar = new lm(this);
        this.h = lmVar;
        lm lmVar2 = new lm(this);
        this.n = lmVar2;
        lmVar.g = 500L;
        lmVar2.g = 100L;
    }

    public final void b(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s78.b(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s78.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ab6 ab6Var;
        m88 m88Var = this.y;
        c30 c30Var = m88Var.w2;
        if (m88Var.u1 && !m88Var.M2 && ((ix) c30Var.e) != null && (ab6Var = (ab6) c30Var.b) != null && ab6Var.p() && ((ix) c30Var.e).dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.y.T0) {
            if (this.r) {
                w21 w21Var = w21.x;
                if (w21Var != null && view == w21Var.e) {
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
        this.y.U0.i();
        setTag(2131296353, new s10(this, (byte) 14));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m88 m88Var = this.y;
        m88Var.U0.j();
        setTag(2131296353, null);
        i88 i88Var = m88Var.A1;
        if (i88Var != null) {
            cfb cfbVar = ((teb) i88Var).d;
            cfbVar.Y0 = false;
            cfbVar.U();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.i0.getLayoutParams();
        layoutParams.rightMargin = gl.M(42.0f);
        layoutParams.topMargin = gl.M(15.0f);
        super.onMeasure(i, i2);
    }
}
