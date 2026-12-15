package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class imc extends pu4 {
    public final n7 L;
    public final jmc M;

    public imc(jmc jmcVar, Context context, cyb cybVar) {
        super(context, cybVar);
        this.M = jmcVar;
        n7 n7Var = this.r;
        this.L = n7Var;
        n7Var.setImeOptions(268435459);
        n7Var.setHint(ki6.M0(2131742893, null));
        n7Var.addTextChangedListener(new sm6(this, (byte) 24));
        n7Var.setOnEditorActionListener(new hmc(this, (byte) 0));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.z0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
