package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class id2 extends d6 {
    public final Context a;
    public final qd2 b;

    public id2(qd2 qd2Var, Context context) {
        this.b = qd2Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        qd2 qd2Var = this.b;
        if (i == -1) {
            qd2Var.finishFragment();
        } else if (i == 1) {
            q4b q4bVar = qd2Var.r;
            if (q4bVar == null || !q4bVar.y.f) {
                String K = yg2.K(qd2Var.b0, false);
                if (qd2Var.Z && !TextUtils.isEmpty(K)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qd2Var.getResourceProvider(), this.a);
                    if (qd2Var.e0) {
                        i2 = 2131748341;
                    } else {
                        i2 = 2131748339;
                    }
                    String M0 = qo6.M0(i2, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    if (qd2Var.e0) {
                        i3 = 2131748342;
                    } else {
                        i3 = 2131748340;
                    }
                    dfVar.X = an.X2(qo6.a0(null, null, i3, qz6.p(qd2Var.getMessagesController().S2, "/", K, new StringBuilder())));
                    alertDialog$Builder.j(qo6.M0(2131751694, null), new ue1(this, (byte) 24));
                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                    qd2Var.showDialog(dfVar);
                    return;
                }
                qd2Var.n0();
            }
        }
    }
}
