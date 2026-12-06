package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class j68 implements View.OnClickListener {
    public final byte a;
    public final r78 b;

    public j68(r78 r78Var, byte b) {
        this.a = b;
        this.b = r78Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        r78 r78Var = this.b;
        switch (b) {
            case 0:
                r78Var.T0 = (byte) 2;
                r78Var.G1();
                return;
            case 1:
                r78Var.W0();
                return;
            case 2:
                r78Var.T0 = (byte) 3;
                r78Var.G1();
                return;
            case 3:
                r78Var.T0 = (byte) 1;
                r78Var.G1();
                return;
            case 4:
                r78Var.T0 = (byte) 4;
                r78Var.G1();
                return;
            case 5:
                if (r78Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    r78Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    return;
                }
                rb1 rb1Var = new rb1(0);
                rb1Var.O = new xu4(r78Var, (byte) 19);
                r78Var.presentFragment(rb1Var);
                return;
            case 6:
                r78Var.f = true;
                r78Var.M.callOnClick();
                r78Var.f = false;
                return;
            case 7:
                r78Var.T0 = (byte) 0;
                r78Var.G1();
                return;
            case 8:
                r78Var.T0 = (byte) 4;
                r78Var.G1();
                return;
            case 9:
                r78Var.W0();
                return;
            case 10:
                r78Var.t1();
                return;
            case 11:
                r78Var.s1();
                return;
            case 12:
                r78Var.F1();
                return;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(r78Var.getParentActivity());
                String M0 = fg6.M0(2131743827, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.M0(2131743828, null);
                alertDialog$Builder.j(fg6.M0(2131751556, null), new l68(r78Var, (byte) 5));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                r78Var.showDialog(wdVar);
                TextView textView = (TextView) wdVar.f(-1);
                if (textView != null) {
                    qwb.X(textView, svb.q7, null);
                    return;
                }
                return;
            case 14:
                r78Var.F1();
                return;
            case 15:
                r78Var.v1();
                return;
            default:
                r78Var.f = true;
                r78Var.M.callOnClick();
                r78Var.f = false;
                return;
        }
    }
}
