package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class aa8 implements View.OnClickListener {
    public final byte a;
    public final jb8 b;

    public aa8(jb8 jb8Var, byte b) {
        this.a = b;
        this.b = jb8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        jb8 jb8Var = this.b;
        switch (b) {
            case 0:
                jb8Var.T0 = (byte) 2;
                jb8Var.H1();
                return;
            case 1:
                jb8Var.X0();
                return;
            case 2:
                jb8Var.T0 = (byte) 3;
                jb8Var.H1();
                return;
            case 3:
                jb8Var.T0 = (byte) 1;
                jb8Var.H1();
                return;
            case 4:
                jb8Var.T0 = (byte) 4;
                jb8Var.H1();
                return;
            case 5:
                if (jb8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    jb8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    return;
                }
                wb1 wb1Var = new wb1(0);
                wb1Var.O = new gm3(jb8Var, (byte) 26);
                jb8Var.presentFragment(wb1Var);
                return;
            case 6:
                jb8Var.f = true;
                jb8Var.M.callOnClick();
                jb8Var.f = false;
                return;
            case 7:
                jb8Var.T0 = (byte) 0;
                jb8Var.H1();
                return;
            case 8:
                jb8Var.T0 = (byte) 4;
                jb8Var.H1();
                return;
            case 9:
                jb8Var.X0();
                return;
            case 10:
                jb8Var.u1();
                return;
            case 11:
                jb8Var.t1();
                return;
            case 12:
                jb8Var.G1();
                return;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jb8Var.getParentActivity());
                String M0 = wi6.M0(2131743709, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131743710, null);
                alertDialog$Builder.j(wi6.M0(2131751554, null), new ca8(jb8Var, (byte) 5));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                jb8Var.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    r1c.X(textView, p0c.k7, null);
                    return;
                }
                return;
            case 14:
                jb8Var.G1();
                return;
            case 15:
                jb8Var.w1();
                return;
            default:
                jb8Var.f = true;
                jb8Var.M.callOnClick();
                jb8Var.f = false;
                return;
        }
    }
}
