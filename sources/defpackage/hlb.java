package defpackage;

import android.content.Context;
import android.view.View;
public final class hlb extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void a(bn9 bn9Var, View view, zqc zqcVar) {
        boolean z;
        ilb ilbVar = (ilb) view;
        boolean z2 = false;
        if (zqcVar != null && zqcVar.e) {
            z = true;
        } else {
            z = false;
        }
        ilbVar.b(z, true);
        if ((bn9Var instanceof qsc) && ((qsc) bn9Var).o3) {
            z2 = true;
        }
        ilbVar.c(z2);
    }

    @Override
    public final void b(android.view.View r4, defpackage.zqc r5, boolean r6, defpackage.ksc r7, defpackage.qsc r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hlb.b(android.view.View, zqc, boolean, ksc, qsc):void");
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        ilb ilbVar = new ilb(context, 1);
        if (bn9Var instanceof qsc) {
            ilbVar.setOnReorderButtonTouchListener(new h8((qsc) bn9Var, ilbVar, (byte) 7));
        }
        return ilbVar;
    }
}
