package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
public final class jy4 extends vy0 {
    public final iy4 h1;
    public ValueAnimator i1;
    public nza j1;
    public Boolean k1;
    public zmc l1;

    public jy4(Context context, ayb aybVar, String str, float f) {
        super(1, aybVar, context, false);
        H(-14737633);
        iy4 iy4Var = new iy4(glc.t0, context, new s83(), f, str);
        this.h1 = iy4Var;
        iy4Var.H.setVisibility(8);
        iy4Var.setMultipleOnClick(false);
        iy4Var.setOnBackClickListener(new gy4(this, (byte) 0));
        iy4Var.setOnSelectListener(new hy4(this, (byte) 0));
        nwa nwaVar = new nwa(context, null);
        this.b = nwaVar;
        int i = this.s0;
        nwaVar.setPadding(i, 0, i, 0);
        this.b.addView(iy4Var);
    }

    @Override
    public final boolean A() {
        return !this.h1.x;
    }

    @Override
    public final void dismiss() {
        y0(false, new gy4(this, (byte) 1));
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

    public final void y0(boolean z, gy4 gy4Var) {
        float height;
        iy4 iy4Var = this.h1;
        float translationY = iy4Var.getTranslationY();
        if (z) {
            height = 0.0f;
        } else {
            height = (this.b.getHeight() - iy4Var.h()) + (bm.n * 2.5f);
        }
        this.k1 = Boolean.valueOf(z);
        if (z) {
            nza nzaVar = new nza(iy4Var, nza.p, height);
            this.j1 = nzaVar;
            nzaVar.m.a(0.75f);
            this.j1.m.b(350.0f);
            this.j1.a(new el(this, height, gy4Var));
            this.j1.h();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
        this.i1 = ofFloat;
        ofFloat.addUpdateListener(new nd4(this, (byte) 10));
        this.i1.addListener(new v5(this, gy4Var, (byte) 27));
        this.i1.setDuration(450L);
        this.i1.setInterpolator(f73.h);
        this.i1.start();
    }

    public final void z0() {
        super.dismiss();
    }
}
