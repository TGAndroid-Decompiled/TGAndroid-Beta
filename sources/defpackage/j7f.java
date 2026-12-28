package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class j7f extends iv4 {
    public final l7 O;
    public final k7f P;

    public j7f(k7f k7fVar, Context context, wie wieVar) {
        super(context, wieVar);
        this.P = k7fVar;
        l7 l7Var = this.r;
        this.O = l7Var;
        l7Var.setImeOptions(268435459);
        l7Var.setHint(ki6.M0(2131742784, null));
        l7Var.addTextChangedListener(new e2f(this, (byte) 1));
        l7Var.setOnEditorActionListener(new o2f(this, (byte) 1));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.P.A0(motionEvent, this.O);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
