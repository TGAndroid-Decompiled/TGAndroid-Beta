package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class d78 implements View.OnClickListener {
    public final byte a;
    public final m88 b;

    public d78(m88 m88Var, byte b) {
        this.a = b;
        this.b = m88Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        m88 m88Var = this.b;
        switch (b) {
            case 0:
                m88Var.T0 = (byte) 2;
                m88Var.H1();
                return;
            case 1:
                m88Var.X0();
                return;
            case 2:
                m88Var.T0 = (byte) 3;
                m88Var.H1();
                return;
            case 3:
                m88Var.T0 = (byte) 1;
                m88Var.H1();
                return;
            case 4:
                m88Var.T0 = (byte) 4;
                m88Var.H1();
                return;
            case 5:
                if (m88Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    m88Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    return;
                }
                wb1 wb1Var = new wb1(0);
                wb1Var.O = new fj4(m88Var, (byte) 24);
                m88Var.presentFragment(wb1Var);
                return;
            case 6:
                m88Var.f = true;
                m88Var.M.callOnClick();
                m88Var.f = false;
                return;
            case 7:
                m88Var.T0 = (byte) 0;
                m88Var.H1();
                return;
            case 8:
                m88Var.T0 = (byte) 4;
                m88Var.H1();
                return;
            case 9:
                m88Var.X0();
                return;
            case 10:
                m88Var.u1();
                return;
            case 11:
                m88Var.t1();
                return;
            case 12:
                m88Var.G1();
                return;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(m88Var.getParentActivity());
                String M0 = jh6.M0(2131743804, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.M0(2131743805, null);
                alertDialog$Builder.j(jh6.M0(2131751557, null), new f78(m88Var, (byte) 5));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                m88Var.showDialog(ceVar);
                TextView textView = (TextView) ceVar.d(-1);
                if (textView != null) {
                    hxb.X(textView, jwb.q7, null);
                    return;
                }
                return;
            case 14:
                m88Var.G1();
                return;
            case 15:
                m88Var.w1();
                return;
            default:
                m88Var.f = true;
                m88Var.M.callOnClick();
                m88Var.f = false;
                return;
        }
    }
}
