package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
public final class ux4 extends vy0 {
    public final tx4 h1;
    public ValueAnimator i1;
    public fya j1;
    public Boolean k1;
    public glc l1;

    public ux4(Context context, iwb iwbVar, String str, float f) {
        super(1, iwbVar, context, false);
        H(-14737633);
        tx4 tx4Var = new tx4(njc.t0, context, new g83(), f, str);
        this.h1 = tx4Var;
        tx4Var.H.setVisibility(8);
        tx4Var.setMultipleOnClick(false);
        tx4Var.setOnBackClickListener(new rx4(this, (byte) 0));
        tx4Var.setOnSelectListener(new sx4(this, (byte) 0));
        hva hvaVar = new hva(context, null);
        this.b = hvaVar;
        int i = this.s0;
        hvaVar.setPadding(i, 0, i, 0);
        this.b.addView(tx4Var);
    }

    @Override
    public final boolean A() {
        return !this.h1.x;
    }

    @Override
    public final void dismiss() {
        y0(false, new rx4(this, (byte) 1));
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

    public final void y0(boolean z, rx4 rx4Var) {
        float height;
        tx4 tx4Var = this.h1;
        float translationY = tx4Var.getTranslationY();
        if (z) {
            height = 0.0f;
        } else {
            height = (this.b.getHeight() - tx4Var.h()) + (bm.n * 2.5f);
        }
        this.k1 = Boolean.valueOf(z);
        if (z) {
            fya fyaVar = new fya(tx4Var, fya.p, height);
            this.j1 = fyaVar;
            fyaVar.m.a(0.75f);
            this.j1.m.b(350.0f);
            this.j1.a(new el(this, height, rx4Var));
            this.j1.h();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
        this.i1 = ofFloat;
        ofFloat.addUpdateListener(new gc4(this, (byte) 12));
        this.i1.addListener(new v5(this, rx4Var, (byte) 26));
        this.i1.setDuration(450L);
        this.i1.setInterpolator(t63.h);
        this.i1.start();
    }

    public final void z0() {
        super.dismiss();
    }
}
