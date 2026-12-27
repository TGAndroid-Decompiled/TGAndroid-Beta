package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gg8 implements View.OnClickListener {
    public final byte a;
    public final rh8 b;

    public gg8(rh8 rh8Var, byte b) {
        this.a = b;
        this.b = rh8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        rh8 rh8Var = this.b;
        switch (b) {
            case 0:
                rh8Var.f = true;
                rh8Var.P.callOnClick();
                rh8Var.f = false;
                return;
            case 1:
                rh8Var.W0 = (byte) 2;
                rh8Var.O1();
                return;
            case 2:
                rh8Var.e1();
                return;
            case 3:
                rh8Var.W0 = (byte) 3;
                rh8Var.O1();
                return;
            case 4:
                rh8Var.W0 = (byte) 1;
                rh8Var.O1();
                return;
            case 5:
                rh8Var.W0 = (byte) 4;
                rh8Var.O1();
                return;
            case 6:
                if (rh8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    rh8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    return;
                }
                jd1 jd1Var = new jd1(0);
                jd1Var.R = new bl3(rh8Var, (byte) 26);
                rh8Var.presentFragment(jd1Var);
                return;
            case 7:
                rh8Var.W0 = (byte) 0;
                rh8Var.O1();
                return;
            case 8:
                rh8Var.W0 = (byte) 4;
                rh8Var.O1();
                return;
            case 9:
                rh8Var.N1();
                return;
            case 10:
                rh8Var.e1();
                return;
            case 11:
                rh8Var.B1();
                return;
            case 12:
                rh8Var.A1();
                return;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rh8Var.getParentActivity());
                String M0 = qo6.M0(2131743681, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.M0(2131743682, null);
                alertDialog$Builder.j(qo6.M0(2131751521, null), new kg8(rh8Var, (byte) 5));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                rh8Var.showDialog(dfVar);
                TextView textView = (TextView) dfVar.d(-1);
                if (textView != null) {
                    qsd.X(textView, ord.k7, null);
                    return;
                }
                return;
            case 14:
                rh8Var.N1();
                return;
            case 15:
                rh8Var.D1();
                return;
            default:
                rh8Var.f = true;
                rh8Var.P.callOnClick();
                rh8Var.f = false;
                return;
        }
    }
}
