package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class j76 implements View.OnClickListener {
    public final byte a;
    public final p76 b;

    public j76(p76 p76Var, byte b) {
        this.a = b;
        this.b = p76Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        int i;
        byte b = this.a;
        p76 p76Var = this.b;
        switch (b) {
            case 0:
                p76Var.r.h();
                return;
            case 1:
                m8 m8Var = p76Var.s;
                if (m8Var != null) {
                    m8Var.d(true);
                }
                p76Var.r.b();
                return;
            case 2:
                p76 p76Var2 = this.b;
                String str = p76Var2.b;
                if (str != null && str.endsWith("?direct")) {
                    z = true;
                } else {
                    z = false;
                }
                Context context = p76Var2.getContext();
                String M0 = xd6.M0(2131748916, null);
                String str2 = p76Var2.b;
                String str3 = p76Var2.K;
                if (str3 == null) {
                    if (p76Var2.I) {
                        if (z) {
                            i = 2131746226;
                        } else {
                            i = 2131746227;
                        }
                    } else {
                        i = 2131746224;
                    }
                    str3 = xd6.M0(i, null);
                }
                m76 m76Var = new m76(p76Var2, context, M0, str2, str3);
                p76Var2.F = m76Var;
                m76Var.E0();
                p76Var2.F.show();
                m8 m8Var2 = p76Var2.s;
                if (m8Var2 != null) {
                    m8Var2.d(true);
                    return;
                }
                return;
            default:
                m8 m8Var3 = p76Var.s;
                if (m8Var3 != null) {
                    m8Var3.d(true);
                }
                e eVar = p76Var.c;
                if (eVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                    String M02 = xd6.M0(2131745742, null);
                    id idVar = alertDialog$Builder.a;
                    idVar.S = M02;
                    idVar.U = xd6.M0(2131745745, null);
                    alertDialog$Builder.j(xd6.M0(2131745743, null), new i76(p76Var, (byte) 1));
                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                    TextView textView = (TextView) idVar.c(-1);
                    if (textView != null) {
                        vsb.X(textView, xrb.q7, null);
                    }
                    alertDialog$Builder.o();
                    return;
                }
                return;
        }
    }
}
