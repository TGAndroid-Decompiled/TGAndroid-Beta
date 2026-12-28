package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class po3 implements vo3, af9 {
    public final xo3 a;

    public po3(xo3 xo3Var) {
        this.a = xo3Var;
    }

    @Override
    public final void a(xo6 xo6Var, ArrayList arrayList) {
        xo3 xo3Var = this.a;
        int i = xo3Var.w0;
        xo3Var.x0 = arrayList;
        xo3Var.B0 = xo6Var;
        for (int i2 = 0; i2 < xo3Var.x0.size(); i2++) {
            wo3 wo3Var = (wo3) xo3Var.x0.get(i2);
            TLObject tLObject = wo3Var.a;
            if (tLObject instanceof qzc) {
                gj7.w1(i).p4((qzc) wo3Var.a, true, false);
            } else if (tLObject instanceof tub) {
                gj7.w1(i).h4((tub) wo3Var.a, true);
            } else if (tLObject instanceof TLRPC.EncryptedChat) {
                gj7.w1(i).m4((TLRPC.EncryptedChat) wo3Var.a, true);
            }
        }
        xo3Var.G(null);
        xo3Var.f();
    }

    @Override
    public final boolean f(int i, View view) {
        qzc b2;
        dl3 dl3Var = this.a.Y;
        if (dl3Var != null) {
            Long l = (Long) view.getTag();
            long longValue = l.longValue();
            zm3 zm3Var = dl3Var.a;
            if (zm3Var.getParentActivity() != null && (b2 = zm3Var.getMessagesController().b2(l)) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zm3Var.getParentActivity());
                String M0 = ki6.M0(2131752158, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = nm.X2(ki6.a0("ChatHintsDeleteAlert", null, 2131752159, hx2.m(0, b2.first_name, b2.last_name)));
                alertDialog$Builder.j(ki6.M0(2131744308, null), new j12(dl3Var, longValue, (byte) 2));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                zm3Var.showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    cke.X(textView, aje.k7, zm3Var.getResourceProvider());
                }
            }
        }
        return true;
    }
}
