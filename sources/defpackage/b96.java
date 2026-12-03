package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class b96 implements View.OnClickListener {
    public final byte a;
    public final h96 b;

    public b96(h96 h96Var, byte b) {
        this.a = b;
        this.b = h96Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        int i;
        byte b = this.a;
        h96 h96Var = this.b;
        switch (b) {
            case 0:
                h96Var.r.h();
                return;
            case 1:
                m8 m8Var = h96Var.s;
                if (m8Var != null) {
                    m8Var.d(true);
                }
                h96Var.r.b();
                return;
            case 2:
                h96 h96Var2 = this.b;
                String str = h96Var2.b;
                if (str != null && str.endsWith("?direct")) {
                    z = true;
                } else {
                    z = false;
                }
                Context context = h96Var2.getContext();
                String M0 = qf6.M0(2131748916, null);
                String str2 = h96Var2.b;
                String str3 = h96Var2.K;
                if (str3 == null) {
                    if (h96Var2.I) {
                        if (z) {
                            i = 2131746221;
                        } else {
                            i = 2131746222;
                        }
                    } else {
                        i = 2131746219;
                    }
                    str3 = qf6.M0(i, null);
                }
                e96 e96Var = new e96(h96Var2, context, M0, str2, str3);
                h96Var2.F = e96Var;
                e96Var.y0();
                h96Var2.F.show();
                m8 m8Var2 = h96Var2.s;
                if (m8Var2 != null) {
                    m8Var2.d(true);
                    return;
                }
                return;
            default:
                m8 m8Var3 = h96Var.s;
                if (m8Var3 != null) {
                    m8Var3.d(true);
                }
                e eVar = h96Var.c;
                if (eVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                    String M02 = qf6.M0(2131745735, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M02;
                    qdVar.U = qf6.M0(2131745738, null);
                    alertDialog$Builder.j(qf6.M0(2131745736, null), new a96(h96Var, (byte) 1));
                    alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                    TextView textView = (TextView) qdVar.c(-1);
                    if (textView != null) {
                        uub.X(textView, wtb.q7, null);
                    }
                    alertDialog$Builder.o();
                    return;
                }
                return;
        }
    }
}
