package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class q58 implements View.OnClickListener {
    public final byte a;
    public final x68 b;

    public q58(x68 x68Var, byte b) {
        this.a = b;
        this.b = x68Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        x68 x68Var = this.b;
        switch (b) {
            case 0:
                x68Var.f = true;
                x68Var.P.callOnClick();
                x68Var.f = false;
                return;
            case 1:
                x68Var.W0 = (byte) 2;
                x68Var.O1();
                return;
            case 2:
                x68Var.e1();
                return;
            case 3:
                x68Var.W0 = (byte) 3;
                x68Var.O1();
                return;
            case 4:
                x68Var.W0 = (byte) 1;
                x68Var.O1();
                return;
            case 5:
                x68Var.W0 = (byte) 4;
                x68Var.O1();
                return;
            case 6:
                if (x68Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    x68Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    return;
                }
                nb1 nb1Var = new nb1(0);
                nb1Var.R = new lh3(x68Var, (byte) 29);
                x68Var.presentFragment(nb1Var);
                return;
            case 7:
                x68Var.W0 = (byte) 0;
                x68Var.O1();
                return;
            case 8:
                x68Var.W0 = (byte) 4;
                x68Var.O1();
                return;
            case 9:
                x68Var.N1();
                return;
            case 10:
                x68Var.e1();
                return;
            case 11:
                x68Var.B1();
                return;
            case 12:
                x68Var.A1();
                return;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x68Var.getParentActivity());
                String M0 = rf6.M0(2131743645, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131743646, null);
                alertDialog$Builder.j(rf6.M0(2131751521, null), new u58(x68Var, (byte) 5));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                x68Var.showDialog(bfVar);
                TextView textView = (TextView) bfVar.d(-1);
                if (textView != null) {
                    bwe.X(textView, ave.k7, null);
                    return;
                }
                return;
            case 14:
                x68Var.N1();
                return;
            case 15:
                x68Var.D1();
                return;
            default:
                x68Var.f = true;
                x68Var.P.callOnClick();
                x68Var.f = false;
                return;
        }
    }
}
