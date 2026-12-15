package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class dmc extends ou4 {
    public final n7 L;
    public final emc M;

    public dmc(emc emcVar, Context context, yxb yxbVar) {
        super(context, yxbVar);
        this.M = emcVar;
        n7 n7Var = this.r;
        this.L = n7Var;
        n7Var.setImeOptions(268435459);
        n7Var.setHint(hi6.M0(2131742893, null));
        n7Var.addTextChangedListener(new pm6(this, (byte) 24));
        n7Var.setOnEditorActionListener(new cmc(this, (byte) 0));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.z0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
