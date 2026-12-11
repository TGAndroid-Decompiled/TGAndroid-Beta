package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
public final class sx4 extends vy0 {
    public final rx4 h1;
    public ValueAnimator i1;
    public zxa j1;
    public Boolean k1;
    public xkc l1;

    public sx4(Context context, ewb ewbVar, String str, float f) {
        super(1, ewbVar, context, false);
        G(-14737633);
        rx4 rx4Var = new rx4(djc.t0, context, new e83(), f, str);
        this.h1 = rx4Var;
        rx4Var.H.setVisibility(8);
        rx4Var.setMultipleOnClick(false);
        rx4Var.setOnBackClickListener(new px4(this, (byte) 0));
        rx4Var.setOnSelectListener(new qx4(this, (byte) 0));
        bva bvaVar = new bva(context, null);
        this.b = bvaVar;
        int i = this.s0;
        bvaVar.setPadding(i, 0, i, 0);
        this.b.addView(rx4Var);
    }

    @Override
    public final boolean A() {
        return !this.h1.x;
    }

    @Override
    public final void dismiss() {
        y0(false, new px4(this, (byte) 1));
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

    public final void y0(boolean z, px4 px4Var) {
        float height;
        rx4 rx4Var = this.h1;
        float translationY = rx4Var.getTranslationY();
        if (z) {
            height = 0.0f;
        } else {
            height = (this.b.getHeight() - rx4Var.h()) + (am.n * 2.5f);
        }
        this.k1 = Boolean.valueOf(z);
        if (z) {
            zxa zxaVar = new zxa(rx4Var, zxa.p, height);
            this.j1 = zxaVar;
            zxaVar.m.a(0.75f);
            this.j1.m.b(350.0f);
            this.j1.a(new dl(this, height, px4Var));
            this.j1.h();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
        this.i1 = ofFloat;
        ofFloat.addUpdateListener(new wc4(this, (byte) 10));
        this.i1.addListener(new v5(this, px4Var, (byte) 26));
        this.i1.setDuration(450L);
        this.i1.setInterpolator(r63.h);
        this.i1.start();
    }

    public final void z0() {
        super.dismiss();
    }
}
