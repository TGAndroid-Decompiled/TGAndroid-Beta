package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
public final class hw4 extends yx0 {
    public final gw4 h1;
    public ValueAnimator i1;
    public tua j1;
    public Boolean k1;
    public shc l1;

    public hw4(Context context, ysb ysbVar, String str, float f) {
        super(1, ysbVar, context, false);
        H(-14737633);
        gw4 gw4Var = new gw4(bgc.t0, context, new d73(), f, str);
        this.h1 = gw4Var;
        gw4Var.H.setVisibility(8);
        gw4Var.setMultipleOnClick(false);
        gw4Var.setOnBackClickListener(new ew4(this, (byte) 0));
        gw4Var.setOnSelectListener(new fw4(this, (byte) 0));
        vra vraVar = new vra(context, null);
        this.b = vraVar;
        int i = this.s0;
        vraVar.setPadding(i, 0, i, 0);
        this.b.addView(gw4Var);
    }

    @Override
    public final boolean A() {
        return !this.h1.x;
    }

    @Override
    public final void dismiss() {
        y0(false, new ew4(this, (byte) 1));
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

    public final void y0(boolean z, ew4 ew4Var) {
        float height;
        gw4 gw4Var = this.h1;
        float translationY = gw4Var.getTranslationY();
        if (z) {
            height = 0.0f;
        } else {
            height = (this.b.getHeight() - gw4Var.h()) + (gl.n * 2.5f);
        }
        this.k1 = Boolean.valueOf(z);
        if (z) {
            tua tuaVar = new tua(gw4Var, tua.p, height);
            this.j1 = tuaVar;
            tuaVar.m.a(0.75f);
            this.j1.m.b(350.0f);
            this.j1.a(new jk(this, height, ew4Var));
            this.j1.h();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
        this.i1 = ofFloat;
        ofFloat.addUpdateListener(new dh4(this, (byte) 7));
        this.i1.addListener(new v5(this, ew4Var, (byte) 25));
        this.i1.setDuration(450L);
        this.i1.setInterpolator(q53.h);
        this.i1.start();
    }

    public final void z0() {
        super.dismiss();
    }
}
