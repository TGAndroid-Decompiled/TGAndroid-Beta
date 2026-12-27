package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
public final class l35 extends d01 {
    public final k35 k1;
    public ValueAnimator l1;
    public z8b m1;
    public Boolean n1;
    public qhe o1;

    public l35(Context context, krd krdVar, String str, float f) {
        super(1, krdVar, context, false);
        E(-14737633);
        k35 k35Var = new k35(mfe.w0, context, new ua3(), f, str);
        this.k1 = k35Var;
        k35Var.K.setVisibility(8);
        k35Var.setMultipleOnClick(false);
        k35Var.setOnBackClickListener(new i35(this, (byte) 0));
        k35Var.setOnSelectListener(new j35(this, (byte) 0));
        b6b b6bVar = new b6b(context, null);
        this.b = b6bVar;
        int i = this.v0;
        b6bVar.setPadding(i, 0, i, 0);
        this.b.addView(k35Var);
    }

    public final void A0() {
        super.dismiss();
    }

    @Override
    public final void dismiss() {
        z0(false, new i35(this, (byte) 1));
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

    public final void z0(boolean z, i35 i35Var) {
        float height;
        k35 k35Var = this.k1;
        float translationY = k35Var.getTranslationY();
        if (z) {
            height = 0.0f;
        } else {
            height = (this.b.getHeight() - k35Var.h()) + (an.n * 2.5f);
        }
        this.n1 = Boolean.valueOf(z);
        if (z) {
            z8b z8bVar = new z8b(k35Var, z8b.p, height);
            this.m1 = z8bVar;
            z8bVar.m.a(0.75f);
            this.m1.m.b(350.0f);
            this.m1.a(new dm(this, height, i35Var));
            this.m1.h();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
        this.l1 = ofFloat;
        ofFloat.addUpdateListener(new gh4(this, (byte) 12));
        this.l1.addListener(new v5(this, i35Var, (byte) 27));
        this.l1.setDuration(450L);
        this.l1.setInterpolator(d93.h);
        this.l1.start();
    }
}
