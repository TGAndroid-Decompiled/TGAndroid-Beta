package defpackage;

import android.content.Context;
import android.view.View;
public final class hya extends ahc {
    public final mya Q;

    public hya(mya myaVar, td9 td9Var, Context context, int i, zo8 zo8Var, hvb hvbVar) {
        super(td9Var, context, i, 0, true, zo8Var, hvbVar);
        this.Q = myaVar;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        super.t(ue9Var, i);
        View view = ue9Var.a;
        if (!(view instanceof kya)) {
            return;
        }
        kya kyaVar = (kya) view;
        iya iyaVar = kyaVar.w;
        boolean V0 = this.Q.V0(iyaVar);
        kyaVar.c.f(V0, false);
        kyaVar.r.a(V0, false);
        kyaVar.setOnClickListener(new o39(this, iyaVar, (byte) 18));
    }
}
