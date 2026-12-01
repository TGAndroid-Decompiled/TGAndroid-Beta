package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class c48 implements View.OnTouchListener {
    public final byte a;
    public final j58 b;

    public c48(j58 j58Var, byte b) {
        this.a = b;
        this.b = j58Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        j58 j58Var = this.b;
        switch (b) {
            case 0:
                if (j58Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    oz2 oz2Var = new oz2(null, false);
                    oz2Var.r = new xp6(j58Var, view, (byte) 14);
                    j58Var.presentFragment(oz2Var);
                }
                return true;
            case 1:
                if (j58Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(j58Var.getParentActivity());
                    String M0 = ve6.M0(2131747185, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    alertDialog$Builder.e(new CharSequence[]{ve6.M0(2131747227, null), ve6.M0(2131747288, null)}, new b30(j58Var, (byte) 3));
                    alertDialog$Builder.j(ve6.M0(2131752562, null), null);
                    j58Var.showDialog(hdVar);
                }
                return true;
            case 2:
                if (j58Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    oz2 oz2Var2 = new oz2(null, false);
                    oz2Var2.r = new d48(j58Var, (byte) 2);
                    j58Var.presentFragment(oz2Var2);
                }
                return true;
            default:
                if (j58Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    oz2 oz2Var3 = new oz2(null, false);
                    oz2Var3.r = new d48(j58Var, (byte) 3);
                    j58Var.presentFragment(oz2Var3);
                }
                return true;
        }
    }
}
