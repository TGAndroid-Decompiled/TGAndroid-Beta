package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class ejf extends vs4 {
    public final n7 O;
    public final fjf P;

    public ejf(fjf fjfVar, Context context, wue wueVar) {
        super(context, wueVar);
        this.P = fjfVar;
        n7 n7Var = this.r;
        this.O = n7Var;
        n7Var.setImeOptions(268435459);
        n7Var.setHint(rf6.M0(2131742747, null));
        n7Var.addTextChangedListener(new yhb(this, (byte) 6));
        n7Var.setOnEditorActionListener(new lef(this, (byte) 1));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.P.z0(motionEvent, this.O);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
