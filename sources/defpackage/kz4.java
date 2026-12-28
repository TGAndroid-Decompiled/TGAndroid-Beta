package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
public final class kz4 extends dz0 {
    public final jz4 k1;
    public ValueAnimator l1;
    public xxa m1;
    public Boolean n1;
    public d8f o1;

    public kz4(Context context, wie wieVar, String str, float f) {
        super(1, wieVar, context, false);
        E(-14737633);
        jz4 jz4Var = new jz4(b6f.w0, context, new x73(), f, str);
        this.k1 = jz4Var;
        jz4Var.K.setVisibility(8);
        jz4Var.setMultipleOnClick(false);
        jz4Var.setOnBackClickListener(new hz4(this, (byte) 0));
        jz4Var.setOnSelectListener(new iz4(this, (byte) 0));
        zua zuaVar = new zua(context, null);
        this.b = zuaVar;
        int i = this.v0;
        zuaVar.setPadding(i, 0, i, 0);
        this.b.addView(jz4Var);
    }

    public final void A0() {
        super.dismiss();
    }

    @Override
    public final void dismiss() {
        z0(false, new hz4(this, (byte) 1));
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

    public final void z0(boolean z, hz4 hz4Var) {
        float height;
        jz4 jz4Var = this.k1;
        float translationY = jz4Var.getTranslationY();
        if (z) {
            height = 0.0f;
        } else {
            height = (this.b.getHeight() - jz4Var.h()) + (nm.n * 2.5f);
        }
        this.n1 = Boolean.valueOf(z);
        if (z) {
            xxa xxaVar = new xxa(jz4Var, xxa.p, height);
            this.m1 = xxaVar;
            xxaVar.m.a(0.75f);
            this.m1.m.b(350.0f);
            this.m1.a(new ql(this, height, hz4Var));
            this.m1.h();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
        this.l1 = ofFloat;
        ofFloat.addUpdateListener(new nd4(this, (byte) 12));
        this.l1.addListener(new u5(this, hz4Var, (byte) 27));
        this.l1.setDuration(450L);
        this.l1.setInterpolator(h63.h);
        this.l1.start();
    }
}
