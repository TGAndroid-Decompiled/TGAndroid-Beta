package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
public final class gw4 extends yx0 {
    public final fw4 h1;
    public ValueAnimator i1;
    public uua j1;
    public Boolean k1;
    public vhc l1;

    public gw4(Context context, atb atbVar, String str, float f) {
        super(1, atbVar, context, false);
        H(-14737633);
        fw4 fw4Var = new fw4(dgc.t0, context, new d73(), f, str);
        this.h1 = fw4Var;
        fw4Var.H.setVisibility(8);
        fw4Var.setMultipleOnClick(false);
        fw4Var.setOnBackClickListener(new dw4(this, (byte) 0));
        fw4Var.setOnSelectListener(new ew4(this, (byte) 0));
        wra wraVar = new wra(context, null);
        this.b = wraVar;
        int i = this.s0;
        wraVar.setPadding(i, 0, i, 0);
        this.b.addView(fw4Var);
    }

    @Override
    public final boolean A() {
        return !this.h1.x;
    }

    @Override
    public final void dismiss() {
        y0(false, new dw4(this, (byte) 1));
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

    public final void y0(boolean z, dw4 dw4Var) {
        float height;
        fw4 fw4Var = this.h1;
        float translationY = fw4Var.getTranslationY();
        if (z) {
            height = 0.0f;
        } else {
            height = (this.b.getHeight() - fw4Var.h()) + (gl.n * 2.5f);
        }
        this.k1 = Boolean.valueOf(z);
        if (z) {
            uua uuaVar = new uua(fw4Var, uua.p, height);
            this.j1 = uuaVar;
            uuaVar.m.a(0.75f);
            this.j1.m.b(350.0f);
            this.j1.a(new jk(this, height, dw4Var));
            this.j1.h();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
        this.i1 = ofFloat;
        ofFloat.addUpdateListener(new ch4(this, (byte) 7));
        this.i1.addListener(new v5(this, dw4Var, (byte) 25));
        this.i1.setDuration(450L);
        this.i1.setInterpolator(q53.h);
        this.i1.start();
    }

    public final void z0() {
        super.dismiss();
    }
}
