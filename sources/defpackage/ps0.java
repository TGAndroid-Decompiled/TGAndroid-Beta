package defpackage;

import android.content.Context;
import android.view.View;
public final class ps0 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        qs0 qs0Var = (qs0) view;
        fdc fdcVar = (fdc) sgcVar.H;
        qs0Var.a.setText(fdcVar.b);
        qs0Var.b.setText(fdcVar.c);
        if (qs0Var.c != z) {
            qs0Var.invalidate();
        }
        qs0Var.c = z;
        qs0Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new qs0(context);
    }
}
