package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class da8 implements View.OnClickListener {
    public final byte a;
    public final mb8 b;

    public da8(mb8 mb8Var, byte b) {
        this.a = b;
        this.b = mb8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        mb8 mb8Var = this.b;
        switch (b) {
            case 0:
                mb8Var.f = true;
                mb8Var.P.callOnClick();
                mb8Var.f = false;
                return;
            case 1:
                mb8Var.W0 = (byte) 2;
                mb8Var.O1();
                return;
            case 2:
                mb8Var.e1();
                return;
            case 3:
                mb8Var.W0 = (byte) 3;
                mb8Var.O1();
                return;
            case 4:
                mb8Var.W0 = (byte) 1;
                mb8Var.O1();
                return;
            case 5:
                mb8Var.W0 = (byte) 4;
                mb8Var.O1();
                return;
            case 6:
                if (mb8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    mb8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    return;
                }
                cc1 cc1Var = new cc1(0);
                cc1Var.R = new v87(mb8Var, (byte) 5);
                mb8Var.presentFragment(cc1Var);
                return;
            case 7:
                mb8Var.W0 = (byte) 0;
                mb8Var.O1();
                return;
            case 8:
                mb8Var.W0 = (byte) 4;
                mb8Var.O1();
                return;
            case 9:
                mb8Var.N1();
                return;
            case 10:
                mb8Var.e1();
                return;
            case 11:
                mb8Var.B1();
                return;
            case 12:
                mb8Var.A1();
                return;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mb8Var.getParentActivity());
                String M0 = fj6.M0(2131743647, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131743648, null);
                alertDialog$Builder.j(fj6.M0(2131751521, null), new ha8(mb8Var, (byte) 5));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                mb8Var.showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    ane.X(textView, yle.k7, null);
                    return;
                }
                return;
            case 14:
                mb8Var.N1();
                return;
            case 15:
                mb8Var.D1();
                return;
            default:
                mb8Var.f = true;
                mb8Var.P.callOnClick();
                mb8Var.f = false;
                return;
        }
    }
}
