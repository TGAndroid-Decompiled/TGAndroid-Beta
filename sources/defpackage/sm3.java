package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class sm3 implements ym3, k99 {
    public final an3 a;

    public sm3(an3 an3Var) {
        this.a = an3Var;
    }

    @Override
    public final void a(zj6 zj6Var, ArrayList arrayList) {
        an3 an3Var = this.a;
        int i = an3Var.t0;
        an3Var.u0 = arrayList;
        an3Var.y0 = zj6Var;
        for (int i2 = 0; i2 < an3Var.u0.size(); i2++) {
            zm3 zm3Var = (zm3) an3Var.u0.get(i2);
            TLObject tLObject = zm3Var.a;
            if (tLObject instanceof TLRPC.User) {
                ye7.t1(i).j4((TLRPC.User) zm3Var.a, true, false);
            } else if (tLObject instanceof TLRPC.Chat) {
                ye7.t1(i).b4((TLRPC.Chat) zm3Var.a, true);
            } else if (tLObject instanceof TLRPC.EncryptedChat) {
                ye7.t1(i).g4((TLRPC.EncryptedChat) zm3Var.a, true);
            }
        }
        an3Var.G(null);
        an3Var.f();
    }

    @Override
    public final boolean d(int i, View view) {
        TLRPC.User Y1;
        jk3 jk3Var = this.a.V;
        if (jk3Var != null) {
            Long l = (Long) view.getTag();
            long longValue = l.longValue();
            bl3 bl3Var = jk3Var.a;
            if (bl3Var.getParentActivity() != null && (Y1 = bl3Var.getMessagesController().Y1(l)) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bl3Var.getParentActivity());
                String M0 = nd6.M0(2131752167, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = hm.S2(nd6.a0("ChatHintsDeleteAlert", null, 2131752168, rw2.m(0, Y1.first_name, Y1.last_name)));
                alertDialog$Builder.j(nd6.M0(2131744480, null), new h12(jk3Var, longValue, (byte) 2));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                bl3Var.showDialog(ieVar);
                TextView textView = (TextView) ieVar.c(-1);
                if (textView != null) {
                    asb.X(textView, brb.q7, bl3Var.getResourceProvider());
                }
            }
        }
        return true;
    }
}
