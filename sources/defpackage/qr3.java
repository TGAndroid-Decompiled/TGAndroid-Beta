package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class qr3 implements wr3, eo9 {
    public final yr3 a;

    public qr3(yr3 yr3Var) {
        this.a = yr3Var;
    }

    @Override
    public final void a(fv6 fv6Var, ArrayList arrayList) {
        yr3 yr3Var = this.a;
        int i = yr3Var.w0;
        yr3Var.x0 = arrayList;
        yr3Var.B0 = fv6Var;
        for (int i2 = 0; i2 < yr3Var.x0.size(); i2++) {
            xr3 xr3Var = (xr3) yr3Var.x0.get(i2);
            TLObject tLObject = xr3Var.a;
            if (tLObject instanceof TLRPC.User) {
                kq7.w1(i).p4((TLRPC.User) xr3Var.a, true, false);
            } else if (tLObject instanceof TLRPC.Chat) {
                kq7.w1(i).h4((TLRPC.Chat) xr3Var.a, true);
            } else if (tLObject instanceof TLRPC.EncryptedChat) {
                kq7.w1(i).m4((TLRPC.EncryptedChat) xr3Var.a, true);
            }
        }
        yr3Var.G(null);
        yr3Var.f();
    }

    @Override
    public final boolean e(int i, View view) {
        TLRPC.User b2;
        ip3 ip3Var = this.a.Y;
        if (ip3Var != null) {
            Long l = (Long) view.getTag();
            long longValue = l.longValue();
            zp3 zp3Var = ip3Var.a;
            if (zp3Var.getParentActivity() != null && (b2 = zp3Var.getMessagesController().b2(l)) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zp3Var.getParentActivity());
                String M0 = qo6.M0(2131752158, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = an.X2(qo6.a0("ChatHintsDeleteAlert", null, 2131752159, b03.m(0, b2.first_name, b2.last_name)));
                alertDialog$Builder.j(qo6.M0(2131744308, null), new e32(ip3Var, longValue, (byte) 2));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                zp3Var.showDialog(dfVar);
                TextView textView = (TextView) dfVar.d(-1);
                if (textView != null) {
                    qsd.X(textView, ord.k7, zp3Var.getResourceProvider());
                }
            }
        }
        return true;
    }
}
