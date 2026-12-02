package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class chc extends ps4 {
    public final l7 L;
    public final dhc M;

    public chc(dhc dhcVar, Context context, atb atbVar) {
        super(context, atbVar);
        this.M = dhcVar;
        l7 l7Var = this.r;
        this.L = l7Var;
        l7Var.setImeOptions(268435459);
        l7Var.setHint(ue6.M0(2131742978, null));
        l7Var.addTextChangedListener(new uk6(this, (byte) 22));
        l7Var.setOnEditorActionListener(new j(this, (byte) 28));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.z0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
