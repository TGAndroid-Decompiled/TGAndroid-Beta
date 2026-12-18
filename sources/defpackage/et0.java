package defpackage;

import android.content.Context;
import android.view.View;
public final class et0 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ft0 ft0Var = (ft0) view;
        tnc tncVar = (tnc) zqcVar.H;
        ft0Var.a.setText(tncVar.b);
        ft0Var.b.setText(tncVar.c);
        if (ft0Var.c != z) {
            ft0Var.invalidate();
        }
        ft0Var.c = z;
        ft0Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new ft0(context);
    }
}
