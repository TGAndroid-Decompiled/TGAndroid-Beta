package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class sq3 implements yq3, rm9 {
    public final ar3 a;

    public sq3(ar3 ar3Var) {
        this.a = ar3Var;
    }

    @Override
    public final void a(cu6 cu6Var, ArrayList arrayList) {
        ar3 ar3Var = this.a;
        int i = ar3Var.w0;
        ar3Var.x0 = arrayList;
        ar3Var.B0 = cu6Var;
        for (int i2 = 0; i2 < ar3Var.x0.size(); i2++) {
            zq3 zq3Var = (zq3) ar3Var.x0.get(i2);
            TLObject tLObject = zq3Var.a;
            if (tLObject instanceof TLRPC.User) {
                ep7.s1(i).j4((TLRPC.User) zq3Var.a, true, false);
            } else if (tLObject instanceof TLRPC.Chat) {
                ep7.s1(i).b4((TLRPC.Chat) zq3Var.a, true);
            } else if (tLObject instanceof TLRPC.EncryptedChat) {
                ep7.s1(i).g4((TLRPC.EncryptedChat) zq3Var.a, true);
            }
        }
        ar3Var.G(null);
        ar3Var.f();
    }

    @Override
    public final boolean d(int i, View view) {
        TLRPC.User X1;
        ko3 ko3Var = this.a.Y;
        if (ko3Var != null) {
            Long l = (Long) view.getTag();
            long longValue = l.longValue();
            bp3 bp3Var = ko3Var.a;
            if (bp3Var.getParentActivity() != null && (X1 = bp3Var.getMessagesController().X1(l)) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bp3Var.getParentActivity());
                String M0 = on6.M0(2131752193, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = cm.V2(on6.a0("ChatHintsDeleteAlert", null, 2131752194, gz2.m(0, X1.first_name, X1.last_name)));
                alertDialog$Builder.j(on6.M0(2131744379, null), new o22(ko3Var, longValue, (byte) 2));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                bp3Var.showDialog(eeVar);
                TextView textView = (TextView) eeVar.d(-1);
                if (textView != null) {
                    m7c.X(textView, j6c.k7, bp3Var.getResourceProvider());
                }
            }
        }
        return true;
    }
}
