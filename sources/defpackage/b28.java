package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class b28 implements View.OnClickListener {
    public final byte a;
    public final j38 b;

    public b28(j38 j38Var, byte b) {
        this.a = b;
        this.b = j38Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
                j38Var.T0 = (byte) 2;
                j38Var.G1();
                return;
            case 1:
                j38Var.W0();
                return;
            case 2:
                j38Var.T0 = (byte) 3;
                j38Var.G1();
                return;
            case 3:
                j38Var.T0 = (byte) 1;
                j38Var.G1();
                return;
            case 4:
                j38Var.T0 = (byte) 4;
                j38Var.G1();
                return;
            case 5:
                if (j38Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    j38Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    return;
                }
                nb1 nb1Var = new nb1(0);
                nb1Var.O = new dj4(j38Var, (byte) 23);
                j38Var.presentFragment(nb1Var);
                return;
            case 6:
                j38Var.f = true;
                j38Var.M.callOnClick();
                j38Var.f = false;
                return;
            case 7:
                j38Var.T0 = (byte) 0;
                j38Var.G1();
                return;
            case 8:
                j38Var.T0 = (byte) 4;
                j38Var.G1();
                return;
            case 9:
                j38Var.W0();
                return;
            case 10:
                j38Var.t1();
                return;
            case 11:
                j38Var.s1();
                return;
            case 12:
                j38Var.F1();
                return;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(j38Var.getParentActivity());
                String M0 = nd6.M0(2131743853, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(2131743854, null);
                alertDialog$Builder.j(nd6.M0(2131751531, null), new d28(j38Var, (byte) 5));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                j38Var.showDialog(ieVar);
                TextView textView = (TextView) ieVar.c(-1);
                if (textView != null) {
                    asb.X(textView, brb.q7, null);
                    return;
                }
                return;
            case 14:
                j38Var.F1();
                return;
            case 15:
                j38Var.v1();
                return;
            default:
                j38Var.f = true;
                j38Var.M.callOnClick();
                j38Var.f = false;
                return;
        }
    }
}
