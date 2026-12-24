package defpackage;

import android.content.Context;
import android.view.View;
public final class fnb extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void a(uo9 uo9Var, View view, htc htcVar) {
        boolean z;
        gnb gnbVar = (gnb) view;
        boolean z2 = false;
        if (htcVar != null && htcVar.e) {
            z = true;
        } else {
            z = false;
        }
        gnbVar.b(z, true);
        if ((uo9Var instanceof yuc) && ((yuc) uo9Var).n3) {
            z2 = true;
        }
        gnbVar.c(z2);
    }

    @Override
    public final void b(android.view.View r4, defpackage.htc r5, boolean r6, defpackage.suc r7, defpackage.yuc r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fnb.b(android.view.View, htc, boolean, suc, yuc):void");
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        gnb gnbVar = new gnb(context, 1);
        if (uo9Var instanceof yuc) {
            gnbVar.setOnReorderButtonTouchListener(new h8((yuc) uo9Var, gnbVar, (byte) 7));
        }
        return gnbVar;
    }
}
