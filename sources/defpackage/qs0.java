package defpackage;

import android.content.Context;
import android.view.View;
public final class qs0 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        rs0 rs0Var = (rs0) view;
        sec secVar = (sec) zhcVar.H;
        rs0Var.a.setText(secVar.b);
        rs0Var.b.setText(secVar.c);
        if (rs0Var.c != z) {
            rs0Var.invalidate();
        }
        rs0Var.c = z;
        rs0Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new rs0(context);
    }
}
