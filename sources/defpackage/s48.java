package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class s48 implements View.OnClickListener {
    public final byte a;
    public final b68 b;

    public s48(b68 b68Var, byte b) {
        this.a = b;
        this.b = b68Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        b68 b68Var = this.b;
        switch (b) {
            case 0:
                b68Var.T0 = (byte) 2;
                b68Var.G1();
                return;
            case 1:
                b68Var.W0();
                return;
            case 2:
                b68Var.T0 = (byte) 3;
                b68Var.G1();
                return;
            case 3:
                b68Var.T0 = (byte) 1;
                b68Var.G1();
                return;
            case 4:
                b68Var.T0 = (byte) 4;
                b68Var.G1();
                return;
            case 5:
                if (b68Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    b68Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    return;
                }
                mb1 mb1Var = new mb1(0);
                mb1Var.O = new do4(b68Var, (byte) 23);
                b68Var.presentFragment(mb1Var);
                return;
            case 6:
                b68Var.f = true;
                b68Var.M.callOnClick();
                b68Var.f = false;
                return;
            case 7:
                b68Var.T0 = (byte) 0;
                b68Var.G1();
                return;
            case 8:
                b68Var.T0 = (byte) 4;
                b68Var.G1();
                return;
            case 9:
                b68Var.W0();
                return;
            case 10:
                b68Var.t1();
                return;
            case 11:
                b68Var.s1();
                return;
            case 12:
                b68Var.F1();
                return;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b68Var.getParentActivity());
                String M0 = qf6.M0(2131743868, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.M0(2131743869, null);
                alertDialog$Builder.j(qf6.M0(2131751555, null), new u48(b68Var, (byte) 5));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                b68Var.showDialog(qdVar);
                TextView textView = (TextView) qdVar.c(-1);
                if (textView != null) {
                    uub.X(textView, wtb.q7, null);
                    return;
                }
                return;
            case 14:
                b68Var.F1();
                return;
            case 15:
                b68Var.v1();
                return;
            default:
                b68Var.f = true;
                b68Var.M.callOnClick();
                b68Var.f = false;
                return;
        }
    }
}
