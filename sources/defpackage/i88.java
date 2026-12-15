package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class i88 implements View.OnTouchListener {
    public final byte a;
    public final r98 b;

    public i88(r98 r98Var, byte b) {
        this.a = b;
        this.b = r98Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        r98 r98Var = this.b;
        switch (b) {
            case 0:
                if (r98Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    b13 b13Var = new b13(null, false);
                    b13Var.r = new gt6(r98Var, view, (byte) 16);
                    r98Var.presentFragment(b13Var);
                }
                return true;
            case 1:
                if (r98Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(r98Var.getParentActivity());
                    String M0 = hi6.M0(2131747108, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    alertDialog$Builder.e(new CharSequence[]{hi6.M0(2131747150, null), hi6.M0(2131747211, null)}, new y30(r98Var, (byte) 3));
                    alertDialog$Builder.j(hi6.M0(2131752564, null), null);
                    r98Var.showDialog(deVar);
                }
                return true;
            case 2:
                if (r98Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    b13 b13Var2 = new b13(null, false);
                    b13Var2.r = new j88(r98Var, (byte) 2);
                    r98Var.presentFragment(b13Var2);
                }
                return true;
            default:
                if (r98Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    b13 b13Var3 = new b13(null, false);
                    b13Var3.r = new j88(r98Var, (byte) 3);
                    r98Var.presentFragment(b13Var3);
                }
                return true;
        }
    }
}
