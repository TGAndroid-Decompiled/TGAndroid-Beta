package defpackage;

import android.content.Context;
public final class lmb extends vj5 {
    public final ao r;

    public lmb(Context context, nvb nvbVar) {
        super(context, nvbVar);
        int i;
        ao aoVar = new ao(context, true, true, true);
        this.r = aoVar;
        aoVar.b(0.45f, 240L, n63.h);
        if (fg6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        aoVar.setGravity(i);
        aoVar.setTextSize(ul.M(15.0f));
        aoVar.setTypeface(ul.o());
        qwb.U(aoVar, svb.L6, nvbVar);
        addView(aoVar, n0f.d(-2, 24.0f, (fg6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        qwb.h(svb.h5, nvbVar, this);
    }
}
