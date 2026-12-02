package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class pm3 implements vm3, kb9 {
    public final xm3 a;

    public pm3(xm3 xm3Var) {
        this.a = xm3Var;
    }

    @Override
    public final void a(fl6 fl6Var, ArrayList arrayList) {
        xm3 xm3Var = this.a;
        int i = xm3Var.t0;
        xm3Var.u0 = arrayList;
        xm3Var.y0 = fl6Var;
        for (int i2 = 0; i2 < xm3Var.u0.size(); i2++) {
            wm3 wm3Var = (wm3) xm3Var.u0.get(i2);
            TLObject tLObject = wm3Var.a;
            if (tLObject instanceof TLRPC.User) {
                fg7.s1(i).i4((TLRPC.User) wm3Var.a, true, false);
            } else if (tLObject instanceof TLRPC.Chat) {
                fg7.s1(i).a4((TLRPC.Chat) wm3Var.a, true);
            } else if (tLObject instanceof TLRPC.EncryptedChat) {
                fg7.s1(i).f4((TLRPC.EncryptedChat) wm3Var.a, true);
            }
        }
        xm3Var.G(null);
        xm3Var.f();
    }

    @Override
    public final boolean c(int i, View view) {
        TLRPC.User X1;
        hk3 hk3Var = this.a.V;
        if (hk3Var != null) {
            Long l = (Long) view.getTag();
            long longValue = l.longValue();
            yk3 yk3Var = hk3Var.a;
            if (yk3Var.getParentActivity() != null && (X1 = yk3Var.getMessagesController().X1(l)) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yk3Var.getParentActivity());
                String M0 = ue6.M0(2131752191, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = gl.T2(ue6.a0("ChatHintsDeleteAlert", null, 2131752192, pw2.m(0, X1.first_name, X1.last_name)));
                alertDialog$Builder.j(ue6.M0(2131744499, null), new u02(hk3Var, longValue, (byte) 2));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                yk3Var.showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    cub.X(textView, etb.q7, yk3Var.getResourceProvider());
                }
            }
        }
        return true;
    }
}
