package defpackage;

import android.content.Context;
import android.view.View;
public final class es0 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        fs0 fs0Var = (fs0) view;
        rac racVar = (rac) becVar.H;
        fs0Var.a.setText(racVar.b);
        fs0Var.b.setText(racVar.c);
        if (fs0Var.c != z) {
            fs0Var.invalidate();
        }
        fs0Var.c = z;
        fs0Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new fs0(context);
    }
}
