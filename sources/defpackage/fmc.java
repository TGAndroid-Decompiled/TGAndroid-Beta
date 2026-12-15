package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class fmc extends pu4 {
    public final n7 L;
    public final gmc M;

    public fmc(gmc gmcVar, Context context, ayb aybVar) {
        super(context, aybVar);
        this.M = gmcVar;
        n7 n7Var = this.r;
        this.L = n7Var;
        n7Var.setImeOptions(268435459);
        n7Var.setHint(ii6.M0(2131742893, null));
        n7Var.addTextChangedListener(new qm6(this, (byte) 24));
        n7Var.setOnEditorActionListener(new emc(this, (byte) 0));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.z0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
