package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ng8 implements View.OnClickListener {
    public final byte a;
    public final wh8 b;

    public ng8(wh8 wh8Var, byte b) {
        this.a = b;
        this.b = wh8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        wh8 wh8Var = this.b;
        switch (b) {
            case 0:
                wh8Var.W0 = (byte) 2;
                wh8Var.O1();
                return;
            case 1:
                wh8Var.e1();
                return;
            case 2:
                wh8Var.W0 = (byte) 3;
                wh8Var.O1();
                return;
            case 3:
                wh8Var.W0 = (byte) 1;
                wh8Var.O1();
                return;
            case 4:
                wh8Var.W0 = (byte) 4;
                wh8Var.O1();
                return;
            case 5:
                if (wh8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    wh8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    return;
                }
                pd1 pd1Var = new pd1(0);
                pd1Var.R = new ei3(wh8Var);
                wh8Var.presentFragment(pd1Var);
                return;
            case 6:
                wh8Var.f = true;
                wh8Var.P.callOnClick();
                wh8Var.f = false;
                return;
            case 7:
                wh8Var.W0 = (byte) 0;
                wh8Var.O1();
                return;
            case 8:
                wh8Var.W0 = (byte) 4;
                wh8Var.O1();
                return;
            case 9:
                wh8Var.e1();
                return;
            case 10:
                wh8Var.B1();
                return;
            case 11:
                wh8Var.A1();
                return;
            case 12:
                wh8Var.N1();
                return;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wh8Var.getParentActivity());
                String M0 = xo6.M0(2131743678, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.M0(2131743679, null);
                alertDialog$Builder.j(xo6.M0(2131751521, null), new pg8(wh8Var, (byte) 5));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                wh8Var.showDialog(efVar);
                TextView textView = (TextView) efVar.d(-1);
                if (textView != null) {
                    n9c.X(textView, l8c.k7, null);
                    return;
                }
                return;
            case 14:
                wh8Var.N1();
                return;
            case 15:
                wh8Var.D1();
                return;
            default:
                wh8Var.f = true;
                wh8Var.P.callOnClick();
                wh8Var.f = false;
                return;
        }
    }
}
