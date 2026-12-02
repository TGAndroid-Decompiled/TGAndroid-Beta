package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class f86 implements View.OnClickListener {
    public final byte a;
    public final l86 b;

    public f86(l86 l86Var, byte b) {
        this.a = b;
        this.b = l86Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        int i;
        byte b = this.a;
        l86 l86Var = this.b;
        switch (b) {
            case 0:
                l86Var.r.h();
                return;
            case 1:
                m8 m8Var = l86Var.s;
                if (m8Var != null) {
                    m8Var.d(true);
                }
                l86Var.r.b();
                return;
            case 2:
                l86 l86Var2 = this.b;
                String str = l86Var2.b;
                if (str != null && str.endsWith("?direct")) {
                    z = true;
                } else {
                    z = false;
                }
                Context context = l86Var2.getContext();
                String M0 = ue6.M0(2131748916, null);
                String str2 = l86Var2.b;
                String str3 = l86Var2.K;
                if (str3 == null) {
                    if (l86Var2.I) {
                        if (z) {
                            i = 2131746221;
                        } else {
                            i = 2131746222;
                        }
                    } else {
                        i = 2131746219;
                    }
                    str3 = ue6.M0(i, null);
                }
                i86 i86Var = new i86(l86Var2, context, M0, str2, str3);
                l86Var2.F = i86Var;
                i86Var.y0();
                l86Var2.F.show();
                m8 m8Var2 = l86Var2.s;
                if (m8Var2 != null) {
                    m8Var2.d(true);
                    return;
                }
                return;
            default:
                m8 m8Var3 = l86Var.s;
                if (m8Var3 != null) {
                    m8Var3.d(true);
                }
                e eVar = l86Var.c;
                if (eVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                    String M02 = ue6.M0(2131745737, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M02;
                    hdVar.U = ue6.M0(2131745740, null);
                    alertDialog$Builder.j(ue6.M0(2131745738, null), new e86(l86Var, (byte) 1));
                    alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                    TextView textView = (TextView) hdVar.c(-1);
                    if (textView != null) {
                        cub.X(textView, etb.q7, null);
                    }
                    alertDialog$Builder.o();
                    return;
                }
                return;
        }
    }
}
