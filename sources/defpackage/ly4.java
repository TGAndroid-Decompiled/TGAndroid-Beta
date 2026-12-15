package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
public final class ly4 extends vy0 {
    public final ky4 h1;
    public ValueAnimator i1;
    public pza j1;
    public Boolean k1;
    public cnc l1;

    public ly4(Context context, cyb cybVar, String str, float f) {
        super(1, cybVar, context, false);
        H(-14737633);
        ky4 ky4Var = new ky4(ilc.t0, context, new s83(), f, str);
        this.h1 = ky4Var;
        ky4Var.H.setVisibility(8);
        ky4Var.setMultipleOnClick(false);
        ky4Var.setOnBackClickListener(new iy4(this, (byte) 0));
        ky4Var.setOnSelectListener(new jy4(this, (byte) 0));
        pwa pwaVar = new pwa(context, null);
        this.b = pwaVar;
        int i = this.s0;
        pwaVar.setPadding(i, 0, i, 0);
        this.b.addView(ky4Var);
    }

    @Override
    public final boolean A() {
        return !this.h1.x;
    }

    @Override
    public final void dismiss() {
        y0(false, new iy4(this, (byte) 1));
        super.dismiss();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < this.h1.h()) {
            dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void show() {
        super.show();
        y0(true, null);
    }

    public final void y0(boolean z, iy4 iy4Var) {
        float height;
        ky4 ky4Var = this.h1;
        float translationY = ky4Var.getTranslationY();
        if (z) {
            height = 0.0f;
        } else {
            height = (this.b.getHeight() - ky4Var.h()) + (bm.n * 2.5f);
        }
        this.k1 = Boolean.valueOf(z);
        if (z) {
            pza pzaVar = new pza(ky4Var, pza.p, height);
            this.j1 = pzaVar;
            pzaVar.m.a(0.75f);
            this.j1.m.b(350.0f);
            this.j1.a(new el(this, height, iy4Var));
            this.j1.h();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
        this.i1 = ofFloat;
        ofFloat.addUpdateListener(new nd4(this, (byte) 10));
        this.i1.addListener(new v5(this, iy4Var, (byte) 27));
        this.i1.setDuration(450L);
        this.i1.setInterpolator(f73.h);
        this.i1.start();
    }

    public final void z0() {
        super.dismiss();
    }
}
