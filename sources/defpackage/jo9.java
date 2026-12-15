package defpackage;

import android.content.Context;
import android.view.View;
public final class jo9 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        ((ko9) view).c = (wl0) zhcVar.H;
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new ko9(context, rxbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
