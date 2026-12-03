package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class s48 implements View.OnTouchListener {
    public final byte a;
    public final a68 b;

    public s48(a68 a68Var, byte b) {
        this.a = b;
        this.b = a68Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        a68 a68Var = this.b;
        switch (b) {
            case 0:
                if (a68Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    h03 h03Var = new h03(null, false);
                    h03Var.r = new pq6(a68Var, view, (byte) 14);
                    a68Var.presentFragment(h03Var);
                }
                return true;
            case 1:
                if (a68Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(a68Var.getParentActivity());
                    String M0 = of6.M0(2131747180, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M0;
                    alertDialog$Builder.e(new CharSequence[]{of6.M0(2131747222, null), of6.M0(2131747283, null)}, new o30(a68Var, (byte) 3));
                    alertDialog$Builder.j(of6.M0(2131752562, null), null);
                    a68Var.showDialog(pdVar);
                }
                return true;
            case 2:
                if (a68Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    h03 h03Var2 = new h03(null, false);
                    h03Var2.r = new t48(a68Var, (byte) 2);
                    a68Var.presentFragment(h03Var2);
                }
                return true;
            default:
                if (a68Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    h03 h03Var3 = new h03(null, false);
                    h03Var3.r = new t48(a68Var, (byte) 3);
                    a68Var.presentFragment(h03Var3);
                }
                return true;
        }
    }
}
