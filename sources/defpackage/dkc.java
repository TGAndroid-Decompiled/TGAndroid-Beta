package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class dkc extends zt4 {
    public final n7 L;
    public final ekc M;

    public dkc(ekc ekcVar, Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.M = ekcVar;
        n7 n7Var = this.r;
        this.L = n7Var;
        n7Var.setImeOptions(268435459);
        n7Var.setHint(jh6.M0(2131742910, null));
        n7Var.addTextChangedListener(new rl6(this, (byte) 24));
        n7Var.setOnEditorActionListener(new ckc(this, (byte) 0));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.z0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
