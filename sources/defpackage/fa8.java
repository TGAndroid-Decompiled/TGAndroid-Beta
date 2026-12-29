package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class fa8 implements View.OnTouchListener {
    public final byte a;
    public final mb8 b;

    public fa8(mb8 mb8Var, byte b) {
        this.a = b;
        this.b = mb8Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        mb8 mb8Var = this.b;
        switch (b) {
            case 0:
                if (mb8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    h03 h03Var = new h03(null, false);
                    h03Var.r = new ao6(mb8Var, view, (byte) 20);
                    mb8Var.presentFragment(h03Var);
                }
                return true;
            case 1:
                if (mb8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mb8Var.getParentActivity());
                    String M0 = fj6.M0(2131746998, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    alertDialog$Builder.e(new CharSequence[]{fj6.M0(2131747040, null), fj6.M0(2131747101, null)}, new s40(mb8Var, (byte) 3));
                    alertDialog$Builder.j(fj6.M0(2131752532, null), null);
                    mb8Var.showDialog(zeVar);
                }
                return true;
            case 2:
                if (mb8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    h03 h03Var2 = new h03(null, false);
                    h03Var2.r = new ha8(mb8Var, (byte) 2);
                    mb8Var.presentFragment(h03Var2);
                }
                return true;
            default:
                if (mb8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    h03 h03Var3 = new h03(null, false);
                    h03Var3.r = new ha8(mb8Var, (byte) 3);
                    mb8Var.presentFragment(h03Var3);
                }
                return true;
        }
    }
}
