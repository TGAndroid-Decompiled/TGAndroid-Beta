package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class q96 implements View.OnClickListener {
    public final byte a;
    public final w96 b;

    public q96(w96 w96Var, byte b) {
        this.a = b;
        this.b = w96Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        int i;
        byte b = this.a;
        w96 w96Var = this.b;
        switch (b) {
            case 0:
                w96Var.r.g();
                return;
            case 1:
                o8 o8Var = w96Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                w96Var.r.a();
                return;
            case 2:
                w96 w96Var2 = this.b;
                String str = w96Var2.b;
                if (str != null && str.endsWith("?direct")) {
                    z = true;
                } else {
                    z = false;
                }
                Context context = w96Var2.getContext();
                String M0 = fg6.M0(2131748917, null);
                String str2 = w96Var2.b;
                String str3 = w96Var2.K;
                if (str3 == null) {
                    if (w96Var2.I) {
                        if (z) {
                            i = 2131746182;
                        } else {
                            i = 2131746183;
                        }
                    } else {
                        i = 2131746180;
                    }
                    str3 = fg6.M0(i, null);
                }
                t96 t96Var = new t96(w96Var2, context, M0, str2, str3);
                w96Var2.F = t96Var;
                t96Var.y0();
                w96Var2.F.show();
                o8 o8Var2 = w96Var2.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                    return;
                }
                return;
            default:
                o8 o8Var3 = w96Var.s;
                if (o8Var3 != null) {
                    o8Var3.d(true);
                }
                e eVar = w96Var.c;
                if (eVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                    String M02 = fg6.M0(2131745695, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = M02;
                    wdVar.U = fg6.M0(2131745698, null);
                    alertDialog$Builder.j(fg6.M0(2131745696, null), new p96(w96Var, (byte) 1));
                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                    TextView textView = (TextView) wdVar.f(-1);
                    if (textView != null) {
                        qwb.X(textView, svb.q7, null);
                    }
                    alertDialog$Builder.o();
                    return;
                }
                return;
        }
    }
}
