package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
public final class o35 extends h01 {
    public final n35 k1;
    public ValueAnimator l1;
    public h8b m1;
    public Boolean n1;
    public cxc o1;

    public o35(Context context, z6c z6cVar, String str, float f) {
        super(1, z6cVar, context, false);
        F(-14737633);
        n35 n35Var = new n35(yuc.w0, context, new ab3(), f, str);
        this.k1 = n35Var;
        n35Var.K.setVisibility(8);
        n35Var.setMultipleOnClick(false);
        n35Var.setOnBackClickListener(new l35(this, (byte) 0));
        n35Var.setOnSelectListener(new m35(this, (byte) 0));
        j5b j5bVar = new j5b(context, null);
        this.b = j5bVar;
        int i = this.v0;
        j5bVar.setPadding(i, 0, i, 0);
        this.b.addView(n35Var);
    }

    @Override
    public final boolean A() {
        return !this.k1.x;
    }

    public final void A0() {
        super.dismiss();
    }

    @Override
    public final void dismiss() {
        z0(false, new l35(this, (byte) 1));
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

    public final void z0(boolean z, l35 l35Var) {
        float height;
        n35 n35Var = this.k1;
        float translationY = n35Var.getTranslationY();
        if (z) {
            height = 0.0f;
        } else {
            height = (this.b.getHeight() - n35Var.h()) + (cn.n * 2.5f);
        }
        this.n1 = Boolean.valueOf(z);
        if (z) {
            h8b h8bVar = new h8b(n35Var, h8b.p, height);
            this.m1 = h8bVar;
            h8bVar.m.a(0.75f);
            this.m1.m.b(350.0f);
            this.m1.a(new fm(this, height, l35Var));
            this.m1.h();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
        this.l1 = ofFloat;
        ofFloat.addUpdateListener(new lh4(this, (byte) 12));
        this.l1.addListener(new v5(this, l35Var, (byte) 27));
        this.l1.setDuration(450L);
        this.l1.setInterpolator(k93.h);
        this.l1.start();
    }
}
