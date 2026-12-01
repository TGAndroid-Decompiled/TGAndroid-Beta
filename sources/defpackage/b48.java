package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class b48 implements View.OnClickListener {
    public final byte a;
    public final j58 b;

    public b48(j58 j58Var, byte b) {
        this.a = b;
        this.b = j58Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        j58 j58Var = this.b;
        switch (b) {
            case 0:
                j58Var.T0 = (byte) 2;
                j58Var.F1();
                return;
            case 1:
                j58Var.V0();
                return;
            case 2:
                j58Var.T0 = (byte) 3;
                j58Var.F1();
                return;
            case 3:
                j58Var.T0 = (byte) 1;
                j58Var.F1();
                return;
            case 4:
                j58Var.T0 = (byte) 4;
                j58Var.F1();
                return;
            case 5:
                if (j58Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    j58Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    return;
                }
                za1 za1Var = new za1(0);
                za1Var.O = new uh4(j58Var, (byte) 25);
                j58Var.presentFragment(za1Var);
                return;
            case 6:
                j58Var.f = true;
                j58Var.M.callOnClick();
                j58Var.f = false;
                return;
            case 7:
                j58Var.T0 = (byte) 0;
                j58Var.F1();
                return;
            case 8:
                j58Var.T0 = (byte) 4;
                j58Var.F1();
                return;
            case 9:
                j58Var.V0();
                return;
            case 10:
                j58Var.s1();
                return;
            case 11:
                j58Var.r1();
                return;
            case 12:
                j58Var.E1();
                return;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(j58Var.getParentActivity());
                String M0 = ve6.M0(2131743877, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ve6.M0(2131743878, null);
                alertDialog$Builder.j(ve6.M0(2131751555, null), new d48(j58Var, (byte) 5));
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                j58Var.showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    aub.X(textView, ctb.q7, null);
                    return;
                }
                return;
            case 14:
                j58Var.E1();
                return;
            case 15:
                j58Var.u1();
                return;
            default:
                j58Var.f = true;
                j58Var.M.callOnClick();
                j58Var.f = false;
                return;
        }
    }
}
