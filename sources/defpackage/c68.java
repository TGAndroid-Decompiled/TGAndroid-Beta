package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class c68 implements View.OnClickListener {
    public final byte a;
    public final k78 b;

    public c68(k78 k78Var, byte b) {
        this.a = b;
        this.b = k78Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        k78 k78Var = this.b;
        switch (b) {
            case 0:
                k78Var.T0 = (byte) 2;
                k78Var.G1();
                return;
            case 1:
                k78Var.W0();
                return;
            case 2:
                k78Var.T0 = (byte) 3;
                k78Var.G1();
                return;
            case 3:
                k78Var.T0 = (byte) 1;
                k78Var.G1();
                return;
            case 4:
                k78Var.T0 = (byte) 4;
                k78Var.G1();
                return;
            case 5:
                if (k78Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    k78Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    return;
                }
                mb1 mb1Var = new mb1(0);
                mb1Var.O = new qj4(k78Var, (byte) 22);
                k78Var.presentFragment(mb1Var);
                return;
            case 6:
                k78Var.f = true;
                k78Var.M.callOnClick();
                k78Var.f = false;
                return;
            case 7:
                k78Var.T0 = (byte) 0;
                k78Var.G1();
                return;
            case 8:
                k78Var.T0 = (byte) 4;
                k78Var.G1();
                return;
            case 9:
                k78Var.W0();
                return;
            case 10:
                k78Var.t1();
                return;
            case 11:
                k78Var.s1();
                return;
            case 12:
                k78Var.F1();
                return;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(k78Var.getParentActivity());
                String M0 = ag6.M0(2131743826, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = ag6.M0(2131743827, null);
                alertDialog$Builder.j(ag6.M0(2131751555, null), new e68(k78Var, (byte) 5));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                k78Var.showDialog(qdVar);
                TextView textView = (TextView) qdVar.c(-1);
                if (textView != null) {
                    jwb.X(textView, lvb.q7, null);
                    return;
                }
                return;
            case 14:
                k78Var.F1();
                return;
            case 15:
                k78Var.v1();
                return;
            default:
                k78Var.f = true;
                k78Var.M.callOnClick();
                k78Var.f = false;
                return;
        }
    }
}
