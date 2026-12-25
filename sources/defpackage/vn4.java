package defpackage;

import android.content.Context;
public final class vn4 extends tr5 {
    public final nk r;

    public vn4(Context context, z6c z6cVar) {
        super(context);
        int i;
        nk nkVar = new nk(context, true, true, true, (byte) 1);
        this.r = nkVar;
        if (uo6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        nkVar.setGravity(i);
        f8c.U(nkVar, d7c.F6, z6cVar);
        nkVar.setTextSize(cn.O(15.0f));
        addView(nkVar, eff.d(-1, 18.0f, (uo6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        slf.b(nkVar, 0.04f, 1.2f);
    }
}
