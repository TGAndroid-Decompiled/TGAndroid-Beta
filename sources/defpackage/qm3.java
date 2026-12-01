package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class qm3 implements wm3, jb9 {
    public final ym3 a;

    public qm3(ym3 ym3Var) {
        this.a = ym3Var;
    }

    @Override
    public final void a(gl6 gl6Var, ArrayList arrayList) {
        ym3 ym3Var = this.a;
        int i = ym3Var.t0;
        ym3Var.u0 = arrayList;
        ym3Var.y0 = gl6Var;
        for (int i2 = 0; i2 < ym3Var.u0.size(); i2++) {
            xm3 xm3Var = (xm3) ym3Var.u0.get(i2);
            TLObject tLObject = xm3Var.a;
            if (tLObject instanceof TLRPC.User) {
                fg7.s1(i).i4((TLRPC.User) xm3Var.a, true, false);
            } else if (tLObject instanceof TLRPC.Chat) {
                fg7.s1(i).a4((TLRPC.Chat) xm3Var.a, true);
            } else if (tLObject instanceof TLRPC.EncryptedChat) {
                fg7.s1(i).f4((TLRPC.EncryptedChat) xm3Var.a, true);
            }
        }
        ym3Var.G(null);
        ym3Var.f();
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
                String M0 = ve6.M0(2131752191, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = gl.T2(ve6.a0("ChatHintsDeleteAlert", null, 2131752192, pw2.m(0, X1.first_name, X1.last_name)));
                alertDialog$Builder.j(ve6.M0(2131744504, null), new u02(hk3Var, longValue, (byte) 2));
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                yk3Var.showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    aub.X(textView, ctb.q7, yk3Var.getResourceProvider());
                }
            }
        }
        return true;
    }
}
