package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class vl3 implements bm3, b99 {
    public final dm3 a;

    public vl3(dm3 dm3Var) {
        this.a = dm3Var;
    }

    @Override
    public final void a(ej6 ej6Var, ArrayList arrayList) {
        dm3 dm3Var = this.a;
        int i = dm3Var.t0;
        dm3Var.u0 = arrayList;
        dm3Var.y0 = ej6Var;
        for (int i2 = 0; i2 < dm3Var.u0.size(); i2++) {
            cm3 cm3Var = (cm3) dm3Var.u0.get(i2);
            TLObject tLObject = cm3Var.a;
            if (tLObject instanceof TLRPC.User) {
                ce7.s1(i).i4((TLRPC.User) cm3Var.a, true, false);
            } else if (tLObject instanceof TLRPC.Chat) {
                ce7.s1(i).a4((TLRPC.Chat) cm3Var.a, true);
            } else if (tLObject instanceof TLRPC.EncryptedChat) {
                ce7.s1(i).f4((TLRPC.EncryptedChat) cm3Var.a, true);
            }
        }
        dm3Var.G(null);
        dm3Var.f();
    }

    @Override
    public final boolean e(int i, View view) {
        TLRPC.User X1;
        mj3 mj3Var = this.a.V;
        if (mj3Var != null) {
            Long l = (Long) view.getTag();
            long longValue = l.longValue();
            dk3 dk3Var = mj3Var.a;
            if (dk3Var.getParentActivity() != null && (X1 = dk3Var.getMessagesController().X1(l)) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dk3Var.getParentActivity());
                String M0 = sc6.M0(2131752191, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = gl.T2(sc6.a0("ChatHintsDeleteAlert", null, 2131752192, uv2.m(0, X1.first_name, X1.last_name)));
                alertDialog$Builder.j(sc6.M0(2131744504, null), new l02(mj3Var, longValue, (byte) 2));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                dk3Var.showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    nrb.X(textView, pqb.q7, dk3Var.getResourceProvider());
                }
            }
        }
        return true;
    }
}
