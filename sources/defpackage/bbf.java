package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class bbf extends jv4 {
    public final l7 O;
    public final cbf P;

    public bbf(cbf cbfVar, Context context, ule uleVar) {
        super(context, uleVar);
        this.P = cbfVar;
        l7 l7Var = this.r;
        this.O = l7Var;
        l7Var.setImeOptions(268435459);
        l7Var.setHint(fj6.M0(2131742749, null));
        l7Var.addTextChangedListener(new w5f(this, (byte) 1));
        l7Var.setOnEditorActionListener(new g6f(this, (byte) 1));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.P.A0(motionEvent, this.O);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
