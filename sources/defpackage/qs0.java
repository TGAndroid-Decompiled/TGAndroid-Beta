package defpackage;

import android.content.Context;
import android.view.View;
public final class qs0 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        rs0 rs0Var = (rs0) view;
        bfc bfcVar = (bfc) iicVar.H;
        rs0Var.a.setText(bfcVar.b);
        rs0Var.b.setText(bfcVar.c);
        if (rs0Var.c != z) {
            rs0Var.invalidate();
        }
        rs0Var.c = z;
        rs0Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new rs0(context);
    }
}
