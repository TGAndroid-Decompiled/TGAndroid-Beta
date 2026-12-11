package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class qn3 implements wn3, oe9 {
    public final yn3 a;

    public qn3(yn3 yn3Var) {
        this.a = yn3Var;
    }

    @Override
    public final void a(vn6 vn6Var, ArrayList arrayList) {
        yn3 yn3Var = this.a;
        int i = yn3Var.t0;
        yn3Var.u0 = arrayList;
        yn3Var.y0 = vn6Var;
        for (int i2 = 0; i2 < yn3Var.u0.size(); i2++) {
            xn3 xn3Var = (xn3) yn3Var.u0.get(i2);
            TLObject tLObject = xn3Var.a;
            if (tLObject instanceof TLRPC.User) {
                li7.s1(i).j4((TLRPC.User) xn3Var.a, true, false);
            } else if (tLObject instanceof TLRPC.Chat) {
                li7.s1(i).b4((TLRPC.Chat) xn3Var.a, true);
            } else if (tLObject instanceof TLRPC.EncryptedChat) {
                li7.s1(i).g4((TLRPC.EncryptedChat) xn3Var.a, true);
            }
        }
        yn3Var.G(null);
        yn3Var.f();
    }

    @Override
    public final boolean d(int i, View view) {
        TLRPC.User X1;
        jl3 jl3Var = this.a.V;
        if (jl3Var != null) {
            Long l = (Long) view.getTag();
            long longValue = l.longValue();
            am3 am3Var = jl3Var.a;
            if (am3Var.getParentActivity() != null && (X1 = am3Var.getMessagesController().X1(l)) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(am3Var.getParentActivity());
                String M0 = jh6.M0(2131752193, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = am.V2(jh6.a0("ChatHintsDeleteAlert", null, 2131752194, px2.m(0, X1.first_name, X1.last_name)));
                alertDialog$Builder.j(jh6.M0(2131744431, null), new m12(jl3Var, longValue, (byte) 2));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                am3Var.showDialog(ceVar);
                TextView textView = (TextView) ceVar.d(-1);
                if (textView != null) {
                    hxb.X(textView, jwb.q7, am3Var.getResourceProvider());
                }
            }
        }
        return true;
    }
}
