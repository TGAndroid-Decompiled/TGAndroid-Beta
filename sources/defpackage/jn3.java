package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class jn3 implements pn3, cc9 {
    public final rn3 a;

    public jn3(rn3 rn3Var) {
        this.a = rn3Var;
    }

    @Override
    public final void a(bm6 bm6Var, ArrayList arrayList) {
        rn3 rn3Var = this.a;
        int i = rn3Var.t0;
        rn3Var.u0 = arrayList;
        rn3Var.y0 = bm6Var;
        for (int i2 = 0; i2 < rn3Var.u0.size(); i2++) {
            qn3 qn3Var = (qn3) rn3Var.u0.get(i2);
            TLObject tLObject = qn3Var.a;
            if (tLObject instanceof TLRPC.User) {
                ah7.s1(i).j4((TLRPC.User) qn3Var.a, true, false);
            } else if (tLObject instanceof TLRPC.Chat) {
                ah7.s1(i).b4((TLRPC.Chat) qn3Var.a, true);
            } else if (tLObject instanceof TLRPC.EncryptedChat) {
                ah7.s1(i).g4((TLRPC.EncryptedChat) qn3Var.a, true);
            }
        }
        rn3Var.G(null);
        rn3Var.f();
    }

    @Override
    public final boolean c(int i, View view) {
        TLRPC.User X1;
        bl3 bl3Var = this.a.V;
        if (bl3Var != null) {
            Long l = (Long) view.getTag();
            long longValue = l.longValue();
            sl3 sl3Var = bl3Var.a;
            if (sl3Var.getParentActivity() != null && (X1 = sl3Var.getMessagesController().X1(l)) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sl3Var.getParentActivity());
                String M0 = qf6.M0(2131752191, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = pl.U2(qf6.a0("ChatHintsDeleteAlert", null, 2131752192, jx2.m(0, X1.first_name, X1.last_name)));
                alertDialog$Builder.j(qf6.M0(2131744495, null), new i12(bl3Var, longValue, (byte) 2));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                sl3Var.showDialog(qdVar);
                TextView textView = (TextView) qdVar.c(-1);
                if (textView != null) {
                    uub.X(textView, wtb.q7, sl3Var.getResourceProvider());
                }
            }
        }
        return true;
    }
}
