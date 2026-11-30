package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
public final class kv4 extends nx0 {
    public final jv4 l1;
    public ValueAnimator m1;
    public pta n1;
    public Boolean o1;
    public ngc p1;

    public kv4(Context context, trb trbVar, String str, float f) {
        super(1, trbVar, context, false);
        K(-14737633);
        jv4 jv4Var = new jv4(wec.t0, context, new j63(), f, str);
        this.l1 = jv4Var;
        jv4Var.H.setVisibility(8);
        jv4Var.setMultipleOnClick(false);
        jv4Var.setOnBackClickListener(new hv4(this, (byte) 0));
        jv4Var.setOnSelectListener(new iv4(this, (byte) 0));
        rqa rqaVar = new rqa(context, null);
        this.b = rqaVar;
        int i = this.u0;
        rqaVar.setPadding(i, 0, i, 0);
        this.b.addView(jv4Var);
    }

    @Override
    public final boolean D() {
        return !this.l1.x;
    }

    public final void E0(boolean z, hv4 hv4Var) {
        float height;
        jv4 jv4Var = this.l1;
        float translationY = jv4Var.getTranslationY();
        if (z) {
            height = 0.0f;
        } else {
            height = (this.b.getHeight() - jv4Var.h()) + (hl.n * 2.5f);
        }
        this.o1 = Boolean.valueOf(z);
        if (z) {
            pta ptaVar = new pta(jv4Var, pta.p, height);
            this.n1 = ptaVar;
            ptaVar.m.a(0.75f);
            this.n1.m.b(350.0f);
            this.n1.a(new kk(this, height, hv4Var));
            this.n1.h();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
        this.m1 = ofFloat;
        ofFloat.addUpdateListener(new gi4(this, (byte) 4));
        this.m1.addListener(new v5(this, hv4Var, (byte) 25));
        this.m1.setDuration(450L);
        this.m1.setInterpolator(v43.h);
        this.m1.start();
    }

    public final void F0() {
        super.dismiss();
    }

    @Override
    public final void dismiss() {
        E0(false, new hv4(this, (byte) 1));
        super.dismiss();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < this.l1.h()) {
            dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void show() {
        super.show();
        E0(true, null);
    }
}
