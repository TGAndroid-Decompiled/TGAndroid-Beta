package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class of8 implements View.OnTouchListener {
    public final byte a;
    public final wg8 b;

    public of8(wg8 wg8Var, byte b) {
        this.a = b;
        this.b = wg8Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        wg8 wg8Var = this.b;
        switch (b) {
            case 0:
                if (wg8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    g33 g33Var = new g33(null, false);
                    g33Var.r = new tu6(wg8Var, view, (byte) 18);
                    wg8Var.presentFragment(g33Var);
                }
                return true;
            case 1:
                if (wg8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wg8Var.getParentActivity());
                    String M0 = uo6.M0(2131747031, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    alertDialog$Builder.e(new CharSequence[]{uo6.M0(2131747073, null), uo6.M0(2131747134, null)}, new j50(wg8Var, (byte) 3));
                    alertDialog$Builder.j(uo6.M0(2131752532, null), null);
                    wg8Var.showDialog(efVar);
                }
                return true;
            case 2:
                if (wg8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    g33 g33Var2 = new g33(null, false);
                    g33Var2.r = new pf8(wg8Var, (byte) 2);
                    wg8Var.presentFragment(g33Var2);
                }
                return true;
            default:
                if (wg8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    g33 g33Var3 = new g33(null, false);
                    g33Var3.r = new pf8(wg8Var, (byte) 3);
                    wg8Var.presentFragment(g33Var3);
                }
                return true;
        }
    }
}
