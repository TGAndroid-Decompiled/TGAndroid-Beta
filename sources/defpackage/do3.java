package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class do3 implements jo3, wf9 {
    public final lo3 a;

    public do3(lo3 lo3Var) {
        this.a = lo3Var;
    }

    @Override
    public final void a(wo6 wo6Var, ArrayList arrayList) {
        lo3 lo3Var = this.a;
        int i = lo3Var.t0;
        lo3Var.u0 = arrayList;
        lo3Var.y0 = wo6Var;
        for (int i2 = 0; i2 < lo3Var.u0.size(); i2++) {
            ko3 ko3Var = (ko3) lo3Var.u0.get(i2);
            TLObject tLObject = ko3Var.a;
            if (tLObject instanceof TLRPC.User) {
                oj7.s1(i).j4((TLRPC.User) ko3Var.a, true, false);
            } else if (tLObject instanceof TLRPC.Chat) {
                oj7.s1(i).b4((TLRPC.Chat) ko3Var.a, true);
            } else if (tLObject instanceof TLRPC.EncryptedChat) {
                oj7.s1(i).g4((TLRPC.EncryptedChat) ko3Var.a, true);
            }
        }
        lo3Var.G(null);
        lo3Var.f();
    }

    @Override
    public final boolean c(int i, View view) {
        TLRPC.User X1;
        xl3 xl3Var = this.a.V;
        if (xl3Var != null) {
            Long l = (Long) view.getTag();
            long longValue = l.longValue();
            om3 om3Var = xl3Var.a;
            if (om3Var.getParentActivity() != null && (X1 = om3Var.getMessagesController().X1(l)) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(om3Var.getParentActivity());
                String M0 = ki6.M0(2131752193, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = bm.V2(ki6.a0("ChatHintsDeleteAlert", null, 2131752194, by2.m(0, X1.first_name, X1.last_name)));
                alertDialog$Builder.j(ki6.M0(2131744415, null), new m12(xl3Var, longValue, (byte) 2));
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                om3Var.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    izb.X(textView, gyb.k7, om3Var.getResourceProvider());
                }
            }
        }
        return true;
    }
}
