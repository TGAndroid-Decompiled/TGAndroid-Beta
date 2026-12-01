package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class da8 extends sl5 {
    public final lm d;
    public final lm e;
    public final te1 f;
    public final lm h;
    public final lm n;
    public boolean r;
    public boolean s;
    public final wa8 w;
    public final ohb x;
    public final ya8 y;

    public da8(ya8 ya8Var, Context context, wa8 wa8Var, ohb ohbVar) {
        super(context);
        this.y = ya8Var;
        this.w = wa8Var;
        this.x = ohbVar;
        q53 q53Var = q53.f;
        this.d = new lm(150L, this, q53Var);
        this.e = new lm(150L, this, q53Var);
        this.f = new te1(32, 102, 240);
        lm lmVar = new lm(this);
        this.h = lmVar;
        lm lmVar2 = new lm(this);
        this.n = lmVar2;
        lmVar.g = 500L;
        lmVar2.g = 100L;
    }

    public final void b(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da8.b(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        cd6 cd6Var;
        ya8 ya8Var = this.y;
        m30 m30Var = ya8Var.C2;
        if (ya8Var.A1 && !ya8Var.S2 && ((hx) m30Var.e) != null && (cd6Var = (cd6) m30Var.b) != null && cd6Var.p() && ((hx) m30Var.e).dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.y.Z0) {
            if (this.r) {
                h31 h31Var = h31.x;
                if (h31Var != null && view == h31Var.e) {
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
        this.y.a1.i();
        setTag(2131296353, new fy(this, (byte) 14));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ya8 ya8Var = this.y;
        ya8Var.a1.j();
        setTag(2131296353, null);
        ta8 ta8Var = ya8Var.G1;
        if (ta8Var != null) {
            ohb ohbVar = ((fhb) ta8Var).d;
            ohbVar.Y0 = false;
            ohbVar.U();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.o0.getLayoutParams();
        layoutParams.rightMargin = gl.M(42.0f);
        layoutParams.topMargin = gl.M(15.0f);
        super.onMeasure(i, i2);
    }
}
