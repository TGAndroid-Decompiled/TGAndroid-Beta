package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class i88 implements View.OnClickListener {
    public final byte a;
    public final s98 b;

    public i88(s98 s98Var, byte b) {
        this.a = b;
        this.b = s98Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        s98 s98Var = this.b;
        switch (b) {
            case 0:
                s98Var.T0 = (byte) 2;
                s98Var.H1();
                return;
            case 1:
                s98Var.X0();
                return;
            case 2:
                s98Var.T0 = (byte) 3;
                s98Var.H1();
                return;
            case 3:
                s98Var.T0 = (byte) 1;
                s98Var.H1();
                return;
            case 4:
                s98Var.T0 = (byte) 4;
                s98Var.H1();
                return;
            case 5:
                if (s98Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    s98Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    return;
                }
                zb1 zb1Var = new zb1(0);
                zb1Var.O = new yl4(s98Var, (byte) 23);
                s98Var.presentFragment(zb1Var);
                return;
            case 6:
                s98Var.f = true;
                s98Var.M.callOnClick();
                s98Var.f = false;
                return;
            case 7:
                s98Var.T0 = (byte) 0;
                s98Var.H1();
                return;
            case 8:
                s98Var.T0 = (byte) 4;
                s98Var.H1();
                return;
            case 9:
                s98Var.X0();
                return;
            case 10:
                s98Var.u1();
                return;
            case 11:
                s98Var.t1();
                return;
            case 12:
                s98Var.G1();
                return;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(s98Var.getParentActivity());
                String M0 = ii6.M0(2131743788, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ii6.M0(2131743789, null);
                alertDialog$Builder.j(ii6.M0(2131751557, null), new k88(s98Var, (byte) 5));
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                s98Var.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    gzb.X(textView, eyb.k7, null);
                    return;
                }
                return;
            case 14:
                s98Var.G1();
                return;
            case 15:
                s98Var.w1();
                return;
            default:
                s98Var.f = true;
                s98Var.M.callOnClick();
                s98Var.f = false;
                return;
        }
    }
}
