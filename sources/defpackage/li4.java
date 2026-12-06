package defpackage;

import android.content.Context;
public final class li4 extends vj5 {
    public final gj r;

    public li4(Context context, nvb nvbVar) {
        super(context);
        int i;
        gj gjVar = new gj(context, true, true, true, (byte) 1);
        this.r = gjVar;
        if (fg6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        gjVar.setGravity(i);
        qwb.U(gjVar, svb.L6, nvbVar);
        gjVar.setTextSize(ul.O(15.0f));
        addView(gjVar, n0f.d(-1, 18.0f, (fg6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        b7f.b(gjVar, 0.04f, 1.2f);
    }
}
