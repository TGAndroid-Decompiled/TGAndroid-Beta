package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class on3 implements un3, sd9 {
    public final wn3 a;

    public on3(wn3 wn3Var) {
        this.a = wn3Var;
    }

    @Override
    public final void a(qm6 qm6Var, ArrayList arrayList) {
        wn3 wn3Var = this.a;
        int i = wn3Var.t0;
        wn3Var.u0 = arrayList;
        wn3Var.y0 = qm6Var;
        for (int i2 = 0; i2 < wn3Var.u0.size(); i2++) {
            vn3 vn3Var = (vn3) wn3Var.u0.get(i2);
            TLObject tLObject = vn3Var.a;
            if (tLObject instanceof TLRPC.User) {
                qh7.s1(i).j4((TLRPC.User) vn3Var.a, true, false);
            } else if (tLObject instanceof TLRPC.Chat) {
                qh7.s1(i).b4((TLRPC.Chat) vn3Var.a, true);
            } else if (tLObject instanceof TLRPC.EncryptedChat) {
                qh7.s1(i).g4((TLRPC.EncryptedChat) vn3Var.a, true);
            }
        }
        wn3Var.G(null);
        wn3Var.f();
    }

    @Override
    public final boolean d(int i, View view) {
        TLRPC.User X1;
        gl3 gl3Var = this.a.V;
        if (gl3Var != null) {
            Long l = (Long) view.getTag();
            long longValue = l.longValue();
            xl3 xl3Var = gl3Var.a;
            if (xl3Var.getParentActivity() != null && (X1 = xl3Var.getMessagesController().X1(l)) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xl3Var.getParentActivity());
                String M0 = fg6.M0(2131752192, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = ul.U2(fg6.a0("ChatHintsDeleteAlert", null, 2131752193, nx2.m(0, X1.first_name, X1.last_name)));
                alertDialog$Builder.j(fg6.M0(2131744454, null), new m12(gl3Var, longValue, (byte) 2));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                xl3Var.showDialog(wdVar);
                TextView textView = (TextView) wdVar.f(-1);
                if (textView != null) {
                    qwb.X(textView, svb.q7, xl3Var.getResourceProvider());
                }
            }
        }
        return true;
    }
}
