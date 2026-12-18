package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
public final class m25 extends jz0 {
    public final l25 k1;
    public ValueAnimator l1;
    public j7b m1;
    public Boolean n1;
    public yvc o1;

    public m25(Context context, f6c f6cVar, String str, float f) {
        super(1, f6cVar, context, false);
        E(-14737633);
        l25 l25Var = new l25(ztc.w0, context, new y93(), f, str);
        this.k1 = l25Var;
        l25Var.K.setVisibility(8);
        l25Var.setMultipleOnClick(false);
        l25Var.setOnBackClickListener(new j25(this, (byte) 0));
        l25Var.setOnSelectListener(new k25(this, (byte) 0));
        l4b l4bVar = new l4b(context, null);
        this.b = l4bVar;
        int i = this.v0;
        l4bVar.setPadding(i, 0, i, 0);
        this.b.addView(l25Var);
    }

    @Override
    public final void dismiss() {
        x0(false, new j25(this, (byte) 1));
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
        x0(true, null);
    }

    public final void x0(boolean z, j25 j25Var) {
        float height;
        l25 l25Var = this.k1;
        float translationY = l25Var.getTranslationY();
        if (z) {
            height = 0.0f;
        } else {
            height = (this.b.getHeight() - l25Var.h()) + (cm.n * 2.5f);
        }
        this.n1 = Boolean.valueOf(z);
        if (z) {
            j7b j7bVar = new j7b(l25Var, j7b.p, height);
            this.m1 = j7bVar;
            j7bVar.m.a(0.75f);
            this.m1.m.b(350.0f);
            this.m1.a(new fl(this, height, j25Var));
            this.m1.h();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
        this.l1 = ofFloat;
        ofFloat.addUpdateListener(new kg4(this, (byte) 11));
        this.l1.addListener(new v5(this, j25Var, (byte) 27));
        this.l1.setDuration(450L);
        this.l1.setInterpolator(i83.h);
        this.l1.start();
    }

    public final void y0() {
        super.dismiss();
    }

    @Override
    public final boolean z() {
        return !this.k1.x;
    }
}
