package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ab2 extends d6 {
    public final Context a;
    public final jb2 b;

    public ab2(jb2 jb2Var, Context context) {
        this.b = jb2Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        jb2 jb2Var = this.b;
        if (i == -1) {
            jb2Var.finishFragment();
        } else if (i == 1) {
            qsa qsaVar = jb2Var.r;
            if (qsaVar == null || !qsaVar.y.f) {
                String K = ne2.K(jb2Var.Y, false);
                if (jb2Var.W && !TextUtils.isEmpty(K)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jb2Var.getResourceProvider(), this.a);
                    if (jb2Var.b0) {
                        i2 = 2131748445;
                    } else {
                        i2 = 2131748443;
                    }
                    String M0 = ag6.M0(i2, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    if (jb2Var.b0) {
                        i3 = 2131748446;
                    } else {
                        i3 = 2131748444;
                    }
                    qdVar.U = pl.U2(ag6.a0(null, null, i3, wx6.p(jb2Var.getMessagesController().P2, "/", K, new StringBuilder())));
                    alertDialog$Builder.j(ag6.M0(2131751728, null), new se1(this, (byte) 22));
                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                    jb2Var.showDialog(qdVar);
                    return;
                }
                jb2Var.e0();
            }
        }
    }
}
