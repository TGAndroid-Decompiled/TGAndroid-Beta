package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class f66 implements View.OnClickListener {
    public final byte a;
    public final l66 b;

    public f66(l66 l66Var, byte b) {
        this.a = b;
        this.b = l66Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        int i;
        byte b = this.a;
        l66 l66Var = this.b;
        switch (b) {
            case 0:
                l66Var.r.f();
                return;
            case 1:
                m8 m8Var = l66Var.s;
                if (m8Var != null) {
                    m8Var.d(true);
                }
                l66Var.r.b();
                return;
            case 2:
                l66 l66Var2 = this.b;
                String str = l66Var2.b;
                if (str != null && str.endsWith("?direct")) {
                    z = true;
                } else {
                    z = false;
                }
                Context context = l66Var2.getContext();
                String M0 = sc6.M0(2131748916, null);
                String str2 = l66Var2.b;
                String str3 = l66Var2.K;
                if (str3 == null) {
                    if (l66Var2.I) {
                        if (z) {
                            i = 2131746226;
                        } else {
                            i = 2131746227;
                        }
                    } else {
                        i = 2131746224;
                    }
                    str3 = sc6.M0(i, null);
                }
                i66 i66Var = new i66(l66Var2, context, M0, str2, str3);
                l66Var2.F = i66Var;
                i66Var.E0();
                l66Var2.F.show();
                m8 m8Var2 = l66Var2.s;
                if (m8Var2 != null) {
                    m8Var2.d(true);
                    return;
                }
                return;
            default:
                m8 m8Var3 = l66Var.s;
                if (m8Var3 != null) {
                    m8Var3.d(true);
                }
                e eVar = l66Var.c;
                if (eVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                    String M02 = sc6.M0(2131745742, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M02;
                    hdVar.U = sc6.M0(2131745745, null);
                    alertDialog$Builder.j(sc6.M0(2131745743, null), new e66(l66Var, (byte) 1));
                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                    TextView textView = (TextView) hdVar.c(-1);
                    if (textView != null) {
                        nrb.X(textView, pqb.q7, null);
                    }
                    alertDialog$Builder.o();
                    return;
                }
                return;
        }
    }
}
