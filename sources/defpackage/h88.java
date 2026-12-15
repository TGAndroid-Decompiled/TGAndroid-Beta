package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class h88 implements View.OnClickListener {
    public final byte a;
    public final r98 b;

    public h88(r98 r98Var, byte b) {
        this.a = b;
        this.b = r98Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        r98 r98Var = this.b;
        switch (b) {
            case 0:
                r98Var.T0 = (byte) 2;
                r98Var.H1();
                return;
            case 1:
                r98Var.X0();
                return;
            case 2:
                r98Var.T0 = (byte) 3;
                r98Var.H1();
                return;
            case 3:
                r98Var.T0 = (byte) 1;
                r98Var.H1();
                return;
            case 4:
                r98Var.T0 = (byte) 4;
                r98Var.H1();
                return;
            case 5:
                if (r98Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    r98Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    return;
                }
                zb1 zb1Var = new zb1(0);
                zb1Var.O = new xl4(r98Var, (byte) 23);
                r98Var.presentFragment(zb1Var);
                return;
            case 6:
                r98Var.f = true;
                r98Var.M.callOnClick();
                r98Var.f = false;
                return;
            case 7:
                r98Var.T0 = (byte) 0;
                r98Var.H1();
                return;
            case 8:
                r98Var.T0 = (byte) 4;
                r98Var.H1();
                return;
            case 9:
                r98Var.X0();
                return;
            case 10:
                r98Var.u1();
                return;
            case 11:
                r98Var.t1();
                return;
            case 12:
                r98Var.G1();
                return;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(r98Var.getParentActivity());
                String M0 = hi6.M0(2131743788, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = hi6.M0(2131743789, null);
                alertDialog$Builder.j(hi6.M0(2131751557, null), new j88(r98Var, (byte) 5));
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                r98Var.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    ezb.X(textView, cyb.k7, null);
                    return;
                }
                return;
            case 14:
                r98Var.G1();
                return;
            case 15:
                r98Var.w1();
                return;
            default:
                r98Var.f = true;
                r98Var.M.callOnClick();
                r98Var.f = false;
                return;
        }
    }
}
