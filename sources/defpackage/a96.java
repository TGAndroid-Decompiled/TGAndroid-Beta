package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class a96 implements View.OnClickListener {
    public final byte a;
    public final g96 b;

    public a96(g96 g96Var, byte b) {
        this.a = b;
        this.b = g96Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        int i;
        byte b = this.a;
        g96 g96Var = this.b;
        switch (b) {
            case 0:
                g96Var.r.h();
                return;
            case 1:
                m8 m8Var = g96Var.s;
                if (m8Var != null) {
                    m8Var.d(true);
                }
                g96Var.r.b();
                return;
            case 2:
                g96 g96Var2 = this.b;
                String str = g96Var2.b;
                if (str != null && str.endsWith("?direct")) {
                    z = true;
                } else {
                    z = false;
                }
                Context context = g96Var2.getContext();
                String M0 = pf6.M0(2131748916, null);
                String str2 = g96Var2.b;
                String str3 = g96Var2.K;
                if (str3 == null) {
                    if (g96Var2.I) {
                        if (z) {
                            i = 2131746221;
                        } else {
                            i = 2131746222;
                        }
                    } else {
                        i = 2131746219;
                    }
                    str3 = pf6.M0(i, null);
                }
                d96 d96Var = new d96(g96Var2, context, M0, str2, str3);
                g96Var2.F = d96Var;
                d96Var.y0();
                g96Var2.F.show();
                m8 m8Var2 = g96Var2.s;
                if (m8Var2 != null) {
                    m8Var2.d(true);
                    return;
                }
                return;
            default:
                m8 m8Var3 = g96Var.s;
                if (m8Var3 != null) {
                    m8Var3.d(true);
                }
                e eVar = g96Var.c;
                if (eVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                    String M02 = pf6.M0(2131745737, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M02;
                    pdVar.U = pf6.M0(2131745740, null);
                    alertDialog$Builder.j(pf6.M0(2131745738, null), new z86(g96Var, (byte) 1));
                    alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                    TextView textView = (TextView) pdVar.c(-1);
                    if (textView != null) {
                        vub.X(textView, xtb.q7, null);
                    }
                    alertDialog$Builder.o();
                    return;
                }
                return;
        }
    }
}
