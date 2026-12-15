package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class l88 implements View.OnTouchListener {
    public final byte a;
    public final u98 b;

    public l88(u98 u98Var, byte b) {
        this.a = b;
        this.b = u98Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        u98 u98Var = this.b;
        switch (b) {
            case 0:
                if (u98Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    b13 b13Var = new b13(null, false);
                    b13Var.r = new jt6(u98Var, view, (byte) 16);
                    u98Var.presentFragment(b13Var);
                }
                return true;
            case 1:
                if (u98Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u98Var.getParentActivity());
                    String M0 = ki6.M0(2131747108, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    alertDialog$Builder.e(new CharSequence[]{ki6.M0(2131747150, null), ki6.M0(2131747211, null)}, new y30(u98Var, (byte) 3));
                    alertDialog$Builder.j(ki6.M0(2131752564, null), null);
                    u98Var.showDialog(deVar);
                }
                return true;
            case 2:
                if (u98Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    b13 b13Var2 = new b13(null, false);
                    b13Var2.r = new m88(u98Var, (byte) 2);
                    u98Var.presentFragment(b13Var2);
                }
                return true;
            default:
                if (u98Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    b13 b13Var3 = new b13(null, false);
                    b13Var3.r = new m88(u98Var, (byte) 3);
                    u98Var.presentFragment(b13Var3);
                }
                return true;
        }
    }
}
