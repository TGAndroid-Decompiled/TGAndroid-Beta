package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class c28 implements View.OnTouchListener {
    public final byte a;
    public final j38 b;

    public c28(j38 j38Var, byte b) {
        this.a = b;
        this.b = j38Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
                if (j38Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    qz2 qz2Var = new qz2(null, false);
                    qz2Var.r = new qo6(j38Var, view, (byte) 14);
                    j38Var.presentFragment(qz2Var);
                }
                return true;
            case 1:
                if (j38Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(j38Var.getParentActivity());
                    String M0 = nd6.M0(2131747161, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    alertDialog$Builder.e(new CharSequence[]{nd6.M0(2131747203, null), nd6.M0(2131747264, null)}, new r30(j38Var, (byte) 3));
                    alertDialog$Builder.j(nd6.M0(2131752538, null), null);
                    j38Var.showDialog(ieVar);
                }
                return true;
            case 2:
                if (j38Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    qz2 qz2Var2 = new qz2(null, false);
                    qz2Var2.r = new d28(j38Var, (byte) 2);
                    j38Var.presentFragment(qz2Var2);
                }
                return true;
            default:
                if (j38Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    qz2 qz2Var3 = new qz2(null, false);
                    qz2Var3.r = new d28(j38Var, (byte) 3);
                    j38Var.presentFragment(qz2Var3);
                }
                return true;
        }
    }
}
