package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class k88 implements View.OnClickListener {
    public final byte a;
    public final u98 b;

    public k88(u98 u98Var, byte b) {
        this.a = b;
        this.b = u98Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        u98 u98Var = this.b;
        switch (b) {
            case 0:
                u98Var.T0 = (byte) 2;
                u98Var.H1();
                return;
            case 1:
                u98Var.X0();
                return;
            case 2:
                u98Var.T0 = (byte) 3;
                u98Var.H1();
                return;
            case 3:
                u98Var.T0 = (byte) 1;
                u98Var.H1();
                return;
            case 4:
                u98Var.T0 = (byte) 4;
                u98Var.H1();
                return;
            case 5:
                if (u98Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    u98Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    return;
                }
                zb1 zb1Var = new zb1(0);
                zb1Var.O = new yl4(u98Var, (byte) 23);
                u98Var.presentFragment(zb1Var);
                return;
            case 6:
                u98Var.f = true;
                u98Var.M.callOnClick();
                u98Var.f = false;
                return;
            case 7:
                u98Var.T0 = (byte) 0;
                u98Var.H1();
                return;
            case 8:
                u98Var.T0 = (byte) 4;
                u98Var.H1();
                return;
            case 9:
                u98Var.X0();
                return;
            case 10:
                u98Var.u1();
                return;
            case 11:
                u98Var.t1();
                return;
            case 12:
                u98Var.G1();
                return;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u98Var.getParentActivity());
                String M0 = ki6.M0(2131743788, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ki6.M0(2131743789, null);
                alertDialog$Builder.j(ki6.M0(2131751557, null), new m88(u98Var, (byte) 5));
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                u98Var.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    izb.X(textView, gyb.k7, null);
                    return;
                }
                return;
            case 14:
                u98Var.G1();
                return;
            case 15:
                u98Var.w1();
                return;
            default:
                u98Var.f = true;
                u98Var.M.callOnClick();
                u98Var.f = false;
                return;
        }
    }
}
