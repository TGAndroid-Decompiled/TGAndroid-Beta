package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ig8 implements View.OnTouchListener {
    public final byte a;
    public final rh8 b;

    public ig8(rh8 rh8Var, byte b) {
        this.a = b;
        this.b = rh8Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        rh8 rh8Var = this.b;
        switch (b) {
            case 0:
                if (rh8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    a33 a33Var = new a33(null, false);
                    a33Var.r = new tt6(rh8Var, view, (byte) 19);
                    rh8Var.presentFragment(a33Var);
                }
                return true;
            case 1:
                if (rh8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rh8Var.getParentActivity());
                    String M0 = qo6.M0(2131747031, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    alertDialog$Builder.e(new CharSequence[]{qo6.M0(2131747073, null), qo6.M0(2131747134, null)}, new h50(rh8Var, (byte) 3));
                    alertDialog$Builder.j(qo6.M0(2131752532, null), null);
                    rh8Var.showDialog(dfVar);
                }
                return true;
            case 2:
                if (rh8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    a33 a33Var2 = new a33(null, false);
                    a33Var2.r = new kg8(rh8Var, (byte) 2);
                    rh8Var.presentFragment(a33Var2);
                }
                return true;
            default:
                if (rh8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    a33 a33Var3 = new a33(null, false);
                    a33Var3.r = new kg8(rh8Var, (byte) 3);
                    rh8Var.presentFragment(a33Var3);
                }
                return true;
        }
    }
}
