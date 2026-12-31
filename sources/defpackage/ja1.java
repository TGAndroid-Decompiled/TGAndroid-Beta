package defpackage;

import android.content.Context;
import android.view.View;
public final class ja1 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        String lowerCase;
        ka1 ka1Var = (ka1) view;
        iqb iqbVar = (iqb) affVar.H;
        View.OnClickListener onClickListener = affVar.E;
        ka1Var.c = iqbVar;
        w09 w09Var = ka1Var.b;
        w09Var.setTag(Long.valueOf(iqbVar.id));
        if (gd2.T(iqbVar) && !iqbVar.megagroup) {
            if (!gd2.t0(iqbVar)) {
                lowerCase = rf6.M0(2131752258, null).toLowerCase();
            } else {
                lowerCase = rf6.M0(2131752247, null).toLowerCase();
            }
        } else if (iqbVar.has_geo) {
            lowerCase = rf6.M0(2131748248, null);
        } else if (!gd2.t0(iqbVar)) {
            lowerCase = rf6.M0(2131748247, null).toLowerCase();
        } else {
            lowerCase = rf6.M0(2131748244, null).toLowerCase();
        }
        ka1Var.a.v(iqbVar, null, null, lowerCase, false, false);
        w09Var.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new ka1(context);
    }
}
