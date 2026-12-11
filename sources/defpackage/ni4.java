package defpackage;

import android.content.Context;
public final class ni4 extends yk5 {
    public final lj r;

    public ni4(Context context, ewb ewbVar) {
        super(context);
        int i;
        lj ljVar = new lj(context, true, true, true, (byte) 1);
        this.r = ljVar;
        if (jh6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        ljVar.setGravity(i);
        hxb.U(ljVar, jwb.L6, ewbVar);
        ljVar.setTextSize(am.O(15.0f));
        addView(ljVar, b1f.d(-1, 18.0f, (jh6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        n7f.b(ljVar, 0.04f, 1.2f);
    }
}
