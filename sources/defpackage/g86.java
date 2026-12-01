package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class g86 implements View.OnClickListener {
    public final byte a;
    public final m86 b;

    public g86(m86 m86Var, byte b) {
        this.a = b;
        this.b = m86Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        int i;
        byte b = this.a;
        m86 m86Var = this.b;
        switch (b) {
            case 0:
                m86Var.r.f();
                return;
            case 1:
                m8 m8Var = m86Var.s;
                if (m8Var != null) {
                    m8Var.d(true);
                }
                m86Var.r.b();
                return;
            case 2:
                m86 m86Var2 = this.b;
                String str = m86Var2.b;
                if (str != null && str.endsWith("?direct")) {
                    z = true;
                } else {
                    z = false;
                }
                Context context = m86Var2.getContext();
                String M0 = ve6.M0(2131748916, null);
                String str2 = m86Var2.b;
                String str3 = m86Var2.K;
                if (str3 == null) {
                    if (m86Var2.I) {
                        if (z) {
                            i = 2131746226;
                        } else {
                            i = 2131746227;
                        }
                    } else {
                        i = 2131746224;
                    }
                    str3 = ve6.M0(i, null);
                }
                j86 j86Var = new j86(m86Var2, context, M0, str2, str3);
                m86Var2.F = j86Var;
                j86Var.y0();
                m86Var2.F.show();
                m8 m8Var2 = m86Var2.s;
                if (m8Var2 != null) {
                    m8Var2.d(true);
                    return;
                }
                return;
            default:
                m8 m8Var3 = m86Var.s;
                if (m8Var3 != null) {
                    m8Var3.d(true);
                }
                e eVar = m86Var.c;
                if (eVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                    String M02 = ve6.M0(2131745742, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M02;
                    hdVar.U = ve6.M0(2131745745, null);
                    alertDialog$Builder.j(ve6.M0(2131745743, null), new f86(m86Var, (byte) 1));
                    alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                    TextView textView = (TextView) hdVar.c(-1);
                    if (textView != null) {
                        aub.X(textView, ctb.q7, null);
                    }
                    alertDialog$Builder.o();
                    return;
                }
                return;
        }
    }
}
