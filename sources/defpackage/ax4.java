package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
public final class ax4 extends ky0 {
    public final zw4 h1;
    public ValueAnimator i1;
    public mva j1;
    public Boolean k1;
    public pic l1;

    public ax4(Context context, rtb rtbVar, String str, float f) {
        super(1, rtbVar, context, false);
        H(-14737633);
        zw4 zw4Var = new zw4(xgc.t0, context, new w73(), f, str);
        this.h1 = zw4Var;
        zw4Var.H.setVisibility(8);
        zw4Var.setMultipleOnClick(false);
        zw4Var.setOnBackClickListener(new xw4(this, (byte) 0));
        zw4Var.setOnSelectListener(new yw4(this, (byte) 0));
        osa osaVar = new osa(context, null);
        this.b = osaVar;
        int i = this.s0;
        osaVar.setPadding(i, 0, i, 0);
        this.b.addView(zw4Var);
    }

    @Override
    public final void dismiss() {
        y0(false, new xw4(this, (byte) 1));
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

    public final void y0(boolean z, xw4 xw4Var) {
        float height;
        zw4 zw4Var = this.h1;
        float translationY = zw4Var.getTranslationY();
        if (z) {
            height = 0.0f;
        } else {
            height = (this.b.getHeight() - zw4Var.h()) + (ol.n * 2.5f);
        }
        this.k1 = Boolean.valueOf(z);
        if (z) {
            mva mvaVar = new mva(zw4Var, mva.p, height);
            this.j1 = mvaVar;
            mvaVar.m.a(0.75f);
            this.j1.m.b(350.0f);
            this.j1.a(new rk(this, height, xw4Var));
            this.j1.h();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
        this.i1 = ofFloat;
        ofFloat.addUpdateListener(new xh4(this, (byte) 7));
        this.i1.addListener(new v5(this, xw4Var, (byte) 25));
        this.i1.setDuration(450L);
        this.i1.setInterpolator(j63.h);
        this.i1.start();
    }

    @Override
    public final boolean z() {
        return !this.h1.x;
    }

    public final void z0() {
        super.dismiss();
    }
}
