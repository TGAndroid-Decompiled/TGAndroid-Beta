package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class r18 implements View.OnClickListener {
    public final byte a;
    public final z28 b;

    public r18(z28 z28Var, byte b) {
        this.a = b;
        this.b = z28Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        z28 z28Var = this.b;
        switch (b) {
            case 0:
                z28Var.T0 = (byte) 2;
                z28Var.F1();
                return;
            case 1:
                z28Var.V0();
                return;
            case 2:
                z28Var.T0 = (byte) 3;
                z28Var.F1();
                return;
            case 3:
                z28Var.T0 = (byte) 1;
                z28Var.F1();
                return;
            case 4:
                z28Var.T0 = (byte) 4;
                z28Var.F1();
                return;
            case 5:
                if (z28Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    z28Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    return;
                }
                na1 na1Var = new na1(0);
                na1Var.O = new hk4(z28Var, (byte) 23);
                z28Var.presentFragment(na1Var);
                return;
            case 6:
                z28Var.f = true;
                z28Var.M.callOnClick();
                z28Var.f = false;
                return;
            case 7:
                z28Var.T0 = (byte) 0;
                z28Var.F1();
                return;
            case 8:
                z28Var.T0 = (byte) 4;
                z28Var.F1();
                return;
            case 9:
                z28Var.V0();
                return;
            case 10:
                z28Var.s1();
                return;
            case 11:
                z28Var.r1();
                return;
            case 12:
                z28Var.E1();
                return;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(z28Var.getParentActivity());
                String M0 = sc6.M0(2131743877, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131743878, null);
                alertDialog$Builder.j(sc6.M0(2131751555, null), new t18(z28Var, (byte) 5));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                z28Var.showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    nrb.X(textView, pqb.q7, null);
                    return;
                }
                return;
            case 14:
                z28Var.E1();
                return;
            case 15:
                z28Var.u1();
                return;
            default:
                z28Var.f = true;
                z28Var.M.callOnClick();
                z28Var.f = false;
                return;
        }
    }
}
