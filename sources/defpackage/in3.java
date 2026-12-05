package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class in3 implements on3, jd9 {
    public final qn3 a;

    public in3(qn3 qn3Var) {
        this.a = qn3Var;
    }

    @Override
    public final void a(lm6 lm6Var, ArrayList arrayList) {
        qn3 qn3Var = this.a;
        int i = qn3Var.t0;
        qn3Var.u0 = arrayList;
        qn3Var.y0 = lm6Var;
        for (int i2 = 0; i2 < qn3Var.u0.size(); i2++) {
            pn3 pn3Var = (pn3) qn3Var.u0.get(i2);
            TLObject tLObject = pn3Var.a;
            if (tLObject instanceof TLRPC.User) {
                kh7.s1(i).j4((TLRPC.User) pn3Var.a, true, false);
            } else if (tLObject instanceof TLRPC.Chat) {
                kh7.s1(i).b4((TLRPC.Chat) pn3Var.a, true);
            } else if (tLObject instanceof TLRPC.EncryptedChat) {
                kh7.s1(i).g4((TLRPC.EncryptedChat) pn3Var.a, true);
            }
        }
        qn3Var.G(null);
        qn3Var.f();
    }

    @Override
    public final boolean c(int i, View view) {
        TLRPC.User X1;
        al3 al3Var = this.a.V;
        if (al3Var != null) {
            Long l = (Long) view.getTag();
            long longValue = l.longValue();
            rl3 rl3Var = al3Var.a;
            if (rl3Var.getParentActivity() != null && (X1 = rl3Var.getMessagesController().X1(l)) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rl3Var.getParentActivity());
                String M0 = ag6.M0(2131752191, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = pl.U2(ag6.a0("ChatHintsDeleteAlert", null, 2131752192, ix2.m(0, X1.first_name, X1.last_name)));
                alertDialog$Builder.j(ag6.M0(2131744453, null), new h12(al3Var, longValue, (byte) 2));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                rl3Var.showDialog(qdVar);
                TextView textView = (TextView) qdVar.c(-1);
                if (textView != null) {
                    jwb.X(textView, lvb.q7, rl3Var.getResourceProvider());
                }
            }
        }
        return true;
    }
}
