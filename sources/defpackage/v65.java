package defpackage;

import android.content.Context;
import android.view.View;
public final class v65 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        int i;
        yja yjaVar = (yja) view;
        pq2 pq2Var = zqcVar.l;
        CharSequence charSequence = zqcVar.m;
        CharSequence charSequence2 = zqcVar.n;
        yjaVar.x.setVisibility(8);
        yjaVar.L = null;
        yjaVar.M = null;
        xf0 xf0Var = yjaVar.c;
        xf0Var.setRoundRadius(cm.M(20.0f));
        xf0Var.setImageDrawable(pq2Var);
        zg0 zg0Var = yjaVar.d;
        zg0Var.k(charSequence);
        boolean[] zArr = yjaVar.s;
        zArr[0] = false;
        yjaVar.setSubtitle(charSequence2);
        t3b t3bVar = yjaVar.e;
        if (zArr[0]) {
            i = j6c.h5;
        } else {
            i = j6c.l5;
        }
        m7c.W(t3bVar, i, yjaVar.a);
        ck2 ck2Var = yjaVar.w;
        if (ck2Var != null) {
            ck2Var.setAlpha(1.0f);
        }
        zg0Var.i(null);
        yjaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        yja yjaVar = new yja(context, false, false, f6cVar, false);
        yjaVar.setCellBackgroundVisible(false);
        return yjaVar;
    }
}
