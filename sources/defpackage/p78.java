package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class p78 implements View.OnTouchListener {
    public final byte a;
    public final w88 b;

    public p78(w88 w88Var, byte b) {
        this.a = b;
        this.b = w88Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        w88 w88Var = this.b;
        switch (b) {
            case 0:
                if (w88Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    r03 r03Var = new r03(null, false);
                    r03Var.r = new ns6(w88Var, view, (byte) 14);
                    w88Var.presentFragment(r03Var);
                }
                return true;
            case 1:
                if (w88Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(w88Var.getParentActivity());
                    String M0 = kh6.M0(2131747132, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    alertDialog$Builder.e(new CharSequence[]{kh6.M0(2131747174, null), kh6.M0(2131747235, null)}, new z30(w88Var, (byte) 3));
                    alertDialog$Builder.j(kh6.M0(2131752563, null), null);
                    w88Var.showDialog(deVar);
                }
                return true;
            case 2:
                if (w88Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    r03 r03Var2 = new r03(null, false);
                    r03Var2.r = new q78(w88Var, (byte) 2);
                    w88Var.presentFragment(r03Var2);
                }
                return true;
            default:
                if (w88Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    r03 r03Var3 = new r03(null, false);
                    r03Var3.r = new q78(w88Var, (byte) 3);
                    w88Var.presentFragment(r03Var3);
                }
                return true;
        }
    }
}
