package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
public final class lz4 extends dz0 {
    public final kz4 k1;
    public ValueAnimator l1;
    public sza m1;
    public Boolean n1;
    public ubf o1;

    public lz4(Context context, ule uleVar, String str, float f) {
        super(1, uleVar, context, false);
        E(-14737633);
        kz4 kz4Var = new kz4(t9f.w0, context, new y73(), f, str);
        this.k1 = kz4Var;
        kz4Var.K.setVisibility(8);
        kz4Var.setMultipleOnClick(false);
        kz4Var.setOnBackClickListener(new iz4(this, (byte) 0));
        kz4Var.setOnSelectListener(new jz4(this, (byte) 0));
        uwa uwaVar = new uwa(context, null);
        this.b = uwaVar;
        int i = this.v0;
        uwaVar.setPadding(i, 0, i, 0);
        this.b.addView(kz4Var);
    }

    public final void A0() {
        super.dismiss();
    }

    @Override
    public final void dismiss() {
        z0(false, new iz4(this, (byte) 1));
        super.dismiss();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < this.k1.h()) {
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

    @Override
    public final boolean z() {
        return !this.k1.x;
    }

    public final void z0(boolean z, iz4 iz4Var) {
        float height;
        kz4 kz4Var = this.k1;
        float translationY = kz4Var.getTranslationY();
        if (z) {
            height = 0.0f;
        } else {
            height = (this.b.getHeight() - kz4Var.h()) + (nm.n * 2.5f);
        }
        this.n1 = Boolean.valueOf(z);
        if (z) {
            sza szaVar = new sza(kz4Var, sza.p, height);
            this.m1 = szaVar;
            szaVar.m.a(0.75f);
            this.m1.m.b(350.0f);
            this.m1.a(new ql(this, height, iz4Var));
            this.m1.h();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
        this.l1 = ofFloat;
        ofFloat.addUpdateListener(new od4(this, (byte) 12));
        this.l1.addListener(new u5(this, iz4Var, (byte) 27));
        this.l1.setDuration(450L);
        this.l1.setInterpolator(i63.h);
        this.l1.start();
    }
}
