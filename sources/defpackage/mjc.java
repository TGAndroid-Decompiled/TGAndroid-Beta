package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class mjc extends st4 {
    public final m7 L;
    public final njc M;

    public mjc(njc njcVar, Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.M = njcVar;
        m7 m7Var = this.r;
        this.L = m7Var;
        m7Var.setImeOptions(268435459);
        m7Var.setHint(ag6.M0(2131742932, null));
        m7Var.addTextChangedListener(new am6(this, (byte) 22));
        m7Var.setOnEditorActionListener(new s6(this, (byte) 27));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.z0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
