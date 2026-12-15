package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class e88 implements View.OnClickListener {
    public final byte a;
    public final o98 b;

    public e88(o98 o98Var, byte b) {
        this.a = b;
        this.b = o98Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        o98 o98Var = this.b;
        switch (b) {
            case 0:
                o98Var.T0 = (byte) 2;
                o98Var.H1();
                return;
            case 1:
                o98Var.X0();
                return;
            case 2:
                o98Var.T0 = (byte) 3;
                o98Var.H1();
                return;
            case 3:
                o98Var.T0 = (byte) 1;
                o98Var.H1();
                return;
            case 4:
                o98Var.T0 = (byte) 4;
                o98Var.H1();
                return;
            case 5:
                if (o98Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    o98Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    return;
                }
                zb1 zb1Var = new zb1(0);
                zb1Var.O = new vl4(o98Var, (byte) 23);
                o98Var.presentFragment(zb1Var);
                return;
            case 6:
                o98Var.f = true;
                o98Var.M.callOnClick();
                o98Var.f = false;
                return;
            case 7:
                o98Var.T0 = (byte) 0;
                o98Var.H1();
                return;
            case 8:
                o98Var.T0 = (byte) 4;
                o98Var.H1();
                return;
            case 9:
                o98Var.X0();
                return;
            case 10:
                o98Var.u1();
                return;
            case 11:
                o98Var.t1();
                return;
            case 12:
                o98Var.G1();
                return;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(o98Var.getParentActivity());
                String M0 = fi6.M0(2131743788, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = fi6.M0(2131743789, null);
                alertDialog$Builder.j(fi6.M0(2131751557, null), new g88(o98Var, (byte) 5));
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                o98Var.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    xyb.X(textView, vxb.k7, null);
                    return;
                }
                return;
            case 14:
                o98Var.G1();
                return;
            case 15:
                o98Var.w1();
                return;
            default:
                o98Var.f = true;
                o98Var.M.callOnClick();
                o98Var.f = false;
                return;
        }
    }
}
