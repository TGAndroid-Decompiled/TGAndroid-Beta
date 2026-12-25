package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ur3 implements as3, kn9 {
    public final cs3 a;

    public ur3(cs3 cs3Var) {
        this.a = cs3Var;
    }

    @Override
    public final void a(jv6 jv6Var, ArrayList arrayList) {
        cs3 cs3Var = this.a;
        int i = cs3Var.w0;
        cs3Var.x0 = arrayList;
        cs3Var.B0 = jv6Var;
        for (int i2 = 0; i2 < cs3Var.x0.size(); i2++) {
            bs3 bs3Var = (bs3) cs3Var.x0.get(i2);
            TLObject tLObject = bs3Var.a;
            if (tLObject instanceof TLRPC.User) {
                cq7.w1(i).o4((TLRPC.User) bs3Var.a, true, false);
            } else if (tLObject instanceof TLRPC.Chat) {
                cq7.w1(i).g4((TLRPC.Chat) bs3Var.a, true);
            } else if (tLObject instanceof TLRPC.EncryptedChat) {
                cq7.w1(i).l4((TLRPC.EncryptedChat) bs3Var.a, true);
            }
        }
        cs3Var.G(null);
        cs3Var.f();
    }

    @Override
    public final boolean d(int i, View view) {
        TLRPC.User b2;
        np3 np3Var = this.a.Y;
        if (np3Var != null) {
            Long l = (Long) view.getTag();
            long longValue = l.longValue();
            eq3 eq3Var = np3Var.a;
            if (eq3Var.getParentActivity() != null && (b2 = eq3Var.getMessagesController().b2(l)) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eq3Var.getParentActivity());
                String M0 = uo6.M0(2131752158, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = cn.W2(uo6.a0("ChatHintsDeleteAlert", null, 2131752159, h03.m(0, b2.first_name, b2.last_name)));
                alertDialog$Builder.j(uo6.M0(2131744308, null), new j32(np3Var, longValue, (byte) 2));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                eq3Var.showDialog(efVar);
                TextView textView = (TextView) efVar.d(-1);
                if (textView != null) {
                    f8c.X(textView, d7c.k7, eq3Var.getResourceProvider());
                }
            }
        }
        return true;
    }
}
