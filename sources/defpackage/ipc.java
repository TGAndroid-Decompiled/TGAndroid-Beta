package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class ipc extends ou4 {
    public final n7 L;
    public final jpc M;

    public ipc(jpc jpcVar, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.M = jpcVar;
        n7 n7Var = this.r;
        this.L = n7Var;
        n7Var.setImeOptions(268435459);
        n7Var.setHint(wi6.M0(2131742812, null));
        n7Var.addTextChangedListener(new fn6(this, (byte) 24));
        n7Var.setOnEditorActionListener(new hpc(this, (byte) 0));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.A0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
