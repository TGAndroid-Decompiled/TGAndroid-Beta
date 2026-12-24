package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
public final class py4 extends ry0 {
    public final oy4 h1;
    public ValueAnimator i1;
    public l1b j1;
    public Boolean k1;
    public cqc l1;

    public py4(Context context, k0c k0cVar, String str, float f) {
        super(1, k0cVar, context, false);
        G(-14737633);
        oy4 oy4Var = new oy4(znc.t0, context, new n83(), f, str);
        this.h1 = oy4Var;
        oy4Var.H.setVisibility(8);
        oy4Var.setMultipleOnClick(false);
        oy4Var.setOnBackClickListener(new my4(this, (byte) 0));
        oy4Var.setOnSelectListener(new ny4(this, (byte) 0));
        oya oyaVar = new oya(context, null);
        this.b = oyaVar;
        int i = this.s0;
        oyaVar.setPadding(i, 0, i, 0);
        this.b.addView(oy4Var);
    }

    @Override
    public final boolean A() {
        return !this.h1.x;
    }

    public final void A0() {
        super.dismiss();
    }

    @Override
    public final void dismiss() {
        z0(false, new my4(this, (byte) 1));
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
        z0(true, null);
    }

    public final void z0(boolean z, my4 my4Var) {
        float height;
        oy4 oy4Var = this.h1;
        float translationY = oy4Var.getTranslationY();
        if (z) {
            height = 0.0f;
        } else {
            height = (this.b.getHeight() - oy4Var.h()) + (bm.n * 2.5f);
        }
        this.k1 = Boolean.valueOf(z);
        if (z) {
            l1b l1bVar = new l1b(oy4Var, l1b.p, height);
            this.j1 = l1bVar;
            l1bVar.m.a(0.75f);
            this.j1.m.b(350.0f);
            this.j1.a(new el(this, height, my4Var));
            this.j1.h();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
        this.i1 = ofFloat;
        ofFloat.addUpdateListener(new kd4(this, (byte) 10));
        this.i1.addListener(new v5(this, my4Var, (byte) 27));
        this.i1.setDuration(450L);
        this.i1.setInterpolator(a73.h);
        this.i1.start();
    }
}
