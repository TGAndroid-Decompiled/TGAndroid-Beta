package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class l96 implements View.OnClickListener {
    public final byte a;
    public final r96 b;

    public l96(r96 r96Var, byte b) {
        this.a = b;
        this.b = r96Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        int i;
        byte b = this.a;
        r96 r96Var = this.b;
        switch (b) {
            case 0:
                r96Var.r.f();
                return;
            case 1:
                n8 n8Var = r96Var.s;
                if (n8Var != null) {
                    n8Var.d(true);
                }
                r96Var.r.a();
                return;
            case 2:
                r96 r96Var2 = this.b;
                String str = r96Var2.b;
                if (str != null && str.endsWith("?direct")) {
                    z = true;
                } else {
                    z = false;
                }
                Context context = r96Var2.getContext();
                String M0 = ag6.M0(2131748916, null);
                String str2 = r96Var2.b;
                String str3 = r96Var2.K;
                if (str3 == null) {
                    if (r96Var2.I) {
                        if (z) {
                            i = 2131746181;
                        } else {
                            i = 2131746182;
                        }
                    } else {
                        i = 2131746179;
                    }
                    str3 = ag6.M0(i, null);
                }
                o96 o96Var = new o96(r96Var2, context, M0, str2, str3);
                r96Var2.F = o96Var;
                o96Var.y0();
                r96Var2.F.show();
                n8 n8Var2 = r96Var2.s;
                if (n8Var2 != null) {
                    n8Var2.d(true);
                    return;
                }
                return;
            default:
                n8 n8Var3 = r96Var.s;
                if (n8Var3 != null) {
                    n8Var3.d(true);
                }
                e eVar = r96Var.c;
                if (eVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                    String M02 = ag6.M0(2131745694, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M02;
                    qdVar.U = ag6.M0(2131745697, null);
                    alertDialog$Builder.j(ag6.M0(2131745695, null), new k96(r96Var, (byte) 1));
                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                    TextView textView = (TextView) qdVar.c(-1);
                    if (textView != null) {
                        jwb.X(textView, lvb.q7, null);
                    }
                    alertDialog$Builder.o();
                    return;
                }
                return;
        }
    }
}
