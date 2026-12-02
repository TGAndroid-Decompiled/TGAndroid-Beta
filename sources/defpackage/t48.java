package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class t48 implements View.OnTouchListener {
    public final byte a;
    public final b68 b;

    public t48(b68 b68Var, byte b) {
        this.a = b;
        this.b = b68Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        b68 b68Var = this.b;
        switch (b) {
            case 0:
                if (b68Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    h03 h03Var = new h03(null, false);
                    h03Var.r = new qq6(b68Var, view, (byte) 14);
                    b68Var.presentFragment(h03Var);
                }
                return true;
            case 1:
                if (b68Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b68Var.getParentActivity());
                    String M0 = pf6.M0(2131747180, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M0;
                    alertDialog$Builder.e(new CharSequence[]{pf6.M0(2131747222, null), pf6.M0(2131747283, null)}, new o30(b68Var, (byte) 3));
                    alertDialog$Builder.j(pf6.M0(2131752562, null), null);
                    b68Var.showDialog(pdVar);
                }
                return true;
            case 2:
                if (b68Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    h03 h03Var2 = new h03(null, false);
                    h03Var2.r = new u48(b68Var, (byte) 2);
                    b68Var.presentFragment(h03Var2);
                }
                return true;
            default:
                if (b68Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    h03 h03Var3 = new h03(null, false);
                    h03Var3.r = new u48(b68Var, (byte) 3);
                    b68Var.presentFragment(h03Var3);
                }
                return true;
        }
    }
}
