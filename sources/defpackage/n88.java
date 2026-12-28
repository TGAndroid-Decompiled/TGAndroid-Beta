package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class n88 implements View.OnTouchListener {
    public final byte a;
    public final u98 b;

    public n88(u98 u98Var, byte b) {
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
                    f03 f03Var = new f03(null, false);
                    f03Var.r = new ln6(u98Var, view, (byte) 19);
                    u98Var.presentFragment(f03Var);
                }
                return true;
            case 1:
                if (u98Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u98Var.getParentActivity());
                    String M0 = ki6.M0(2131747031, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    alertDialog$Builder.e(new CharSequence[]{ki6.M0(2131747073, null), ki6.M0(2131747134, null)}, new s40(u98Var, (byte) 3));
                    alertDialog$Builder.j(ki6.M0(2131752532, null), null);
                    u98Var.showDialog(zeVar);
                }
                return true;
            case 2:
                if (u98Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    f03 f03Var2 = new f03(null, false);
                    f03Var2.r = new p88(u98Var, (byte) 2);
                    u98Var.presentFragment(f03Var2);
                }
                return true;
            default:
                if (u98Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    f03 f03Var3 = new f03(null, false);
                    f03Var3.r = new p88(u98Var, (byte) 3);
                    u98Var.presentFragment(f03Var3);
                }
                return true;
        }
    }
}
