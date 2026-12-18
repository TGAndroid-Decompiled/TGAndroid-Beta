package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class evc extends ky4 {
    public final n7 O;
    public final fvc P;

    public evc(fvc fvcVar, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.P = fvcVar;
        n7 n7Var = this.r;
        this.O = n7Var;
        n7Var.setImeOptions(268435459);
        n7Var.setHint(on6.M0(2131742857, null));
        n7Var.addTextChangedListener(new xr6(this, (byte) 24));
        n7Var.setOnEditorActionListener(new dvc(this, (byte) 0));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.P.y0(motionEvent, this.O);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
