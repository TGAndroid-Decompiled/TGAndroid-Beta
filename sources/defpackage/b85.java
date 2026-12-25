package defpackage;

import android.content.Context;
import android.view.View;
public final class b85 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        int i;
        qka qkaVar = (qka) view;
        qr2 qr2Var = yrcVar.l;
        CharSequence charSequence = yrcVar.m;
        CharSequence charSequence2 = yrcVar.n;
        qkaVar.x.setVisibility(8);
        qkaVar.L = null;
        qkaVar.M = null;
        yg0 yg0Var = qkaVar.c;
        yg0Var.setRoundRadius(cn.M(20.0f));
        yg0Var.setImageDrawable(qr2Var);
        ai0 ai0Var = qkaVar.d;
        ai0Var.k(charSequence);
        boolean[] zArr = qkaVar.s;
        zArr[0] = false;
        qkaVar.setSubtitle(charSequence2);
        q4b q4bVar = qkaVar.e;
        if (zArr[0]) {
            i = d7c.h5;
        } else {
            i = d7c.l5;
        }
        f8c.W(q4bVar, i, qkaVar.a);
        dl2 dl2Var = qkaVar.w;
        if (dl2Var != null) {
            dl2Var.setAlpha(1.0f);
        }
        ai0Var.i(null);
        qkaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        qka qkaVar = new qka(context, false, false, z6cVar, false);
        qkaVar.setCellBackgroundVisible(false);
        return qkaVar;
    }
}
