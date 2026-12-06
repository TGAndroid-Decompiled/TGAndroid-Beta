package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class tjc extends wt4 {
    public final n7 L;
    public final ujc M;

    public tjc(ujc ujcVar, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.M = ujcVar;
        n7 n7Var = this.r;
        this.L = n7Var;
        n7Var.setImeOptions(268435459);
        n7Var.setHint(fg6.M0(2131742933, null));
        n7Var.addTextChangedListener(new fm6(this, (byte) 22));
        n7Var.setOnEditorActionListener(new t6(this, (byte) 27));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.z0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
