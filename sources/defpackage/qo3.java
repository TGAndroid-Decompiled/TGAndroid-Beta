package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class qo3 implements wo3, sg9 {
    public final yo3 a;

    public qo3(yo3 yo3Var) {
        this.a = yo3Var;
    }

    @Override
    public final void a(sp6 sp6Var, ArrayList arrayList) {
        yo3 yo3Var = this.a;
        int i = yo3Var.w0;
        yo3Var.x0 = arrayList;
        yo3Var.B0 = sp6Var;
        for (int i2 = 0; i2 < yo3Var.x0.size(); i2++) {
            xo3 xo3Var = (xo3) yo3Var.x0.get(i2);
            TLObject tLObject = xo3Var.a;
            if (tLObject instanceof k2d) {
                mk7.w1(i).n4((k2d) xo3Var.a, true, false);
            } else if (tLObject instanceof bxb) {
                mk7.w1(i).f4((bxb) xo3Var.a, true);
            } else if (tLObject instanceof TLRPC.EncryptedChat) {
                mk7.w1(i).k4((TLRPC.EncryptedChat) xo3Var.a, true);
            }
        }
        yo3Var.G(null);
        yo3Var.f();
    }

    @Override
    public final boolean f(int i, View view) {
        k2d b2;
        el3 el3Var = this.a.Y;
        if (el3Var != null) {
            Long l = (Long) view.getTag();
            long longValue = l.longValue();
            an3 an3Var = el3Var.a;
            if (an3Var.getParentActivity() != null && (b2 = an3Var.getMessagesController().b2(l)) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(an3Var.getParentActivity());
                String M0 = fj6.M0(2131752158, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = nm.X2(fj6.a0("ChatHintsDeleteAlert", null, 2131752159, jx2.m(0, b2.first_name, b2.last_name)));
                alertDialog$Builder.j(fj6.M0(2131744275, null), new k12(el3Var, longValue, (byte) 2));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                an3Var.showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    ane.X(textView, yle.k7, an3Var.getResourceProvider());
                }
            }
        }
        return true;
    }
}
