package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class o78 implements View.OnClickListener {
    public final byte a;
    public final w88 b;

    public o78(w88 w88Var, byte b) {
        this.a = b;
        this.b = w88Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        w88 w88Var = this.b;
        switch (b) {
            case 0:
                w88Var.T0 = (byte) 2;
                w88Var.G1();
                return;
            case 1:
                w88Var.W0();
                return;
            case 2:
                w88Var.T0 = (byte) 3;
                w88Var.G1();
                return;
            case 3:
                w88Var.T0 = (byte) 1;
                w88Var.G1();
                return;
            case 4:
                w88Var.T0 = (byte) 4;
                w88Var.G1();
                return;
            case 5:
                if (w88Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    w88Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    return;
                }
                wb1 wb1Var = new wb1(0);
                wb1Var.O = new so4(w88Var, (byte) 22);
                w88Var.presentFragment(wb1Var);
                return;
            case 6:
                w88Var.f = true;
                w88Var.M.callOnClick();
                w88Var.f = false;
                return;
            case 7:
                w88Var.T0 = (byte) 0;
                w88Var.G1();
                return;
            case 8:
                w88Var.T0 = (byte) 4;
                w88Var.G1();
                return;
            case 9:
                w88Var.W0();
                return;
            case 10:
                w88Var.t1();
                return;
            case 11:
                w88Var.s1();
                return;
            case 12:
                w88Var.F1();
                return;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(w88Var.getParentActivity());
                String M0 = kh6.M0(2131743818, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(2131743819, null);
                alertDialog$Builder.j(kh6.M0(2131751556, null), new q78(w88Var, (byte) 5));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                w88Var.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    lxb.X(textView, nwb.q7, null);
                    return;
                }
                return;
            case 14:
                w88Var.F1();
                return;
            case 15:
                w88Var.v1();
                return;
            default:
                w88Var.f = true;
                w88Var.M.callOnClick();
                w88Var.f = false;
                return;
        }
    }
}
