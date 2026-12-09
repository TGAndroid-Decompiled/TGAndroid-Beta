package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class mkc extends bu4 {
    public final n7 L;
    public final nkc M;

    public mkc(nkc nkcVar, Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.M = nkcVar;
        n7 n7Var = this.r;
        this.L = n7Var;
        n7Var.setImeOptions(268435459);
        n7Var.setHint(kh6.M0(2131742924, null));
        n7Var.addTextChangedListener(new sl6(this, (byte) 24));
        n7Var.setOnEditorActionListener(new t6(this, (byte) 28));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.z0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
