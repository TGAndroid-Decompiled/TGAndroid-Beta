package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class af8 implements View.OnTouchListener {
    public final byte a;
    public final lg8 b;

    public af8(lg8 lg8Var, byte b) {
        this.a = b;
        this.b = lg8Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        lg8 lg8Var = this.b;
        switch (b) {
            case 0:
                if (lg8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    g23 g23Var = new g23(null, false);
                    g23Var.r = new mt6(lg8Var, view, (byte) 17);
                    lg8Var.presentFragment(g23Var);
                }
                return true;
            case 1:
                if (lg8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lg8Var.getParentActivity());
                    String M0 = on6.M0(2131747072, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M0;
                    alertDialog$Builder.e(new CharSequence[]{on6.M0(2131747114, null), on6.M0(2131747175, null)}, new i40(lg8Var, (byte) 3));
                    alertDialog$Builder.j(on6.M0(2131752564, null), null);
                    lg8Var.showDialog(eeVar);
                }
                return true;
            case 2:
                if (lg8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    g23 g23Var2 = new g23(null, false);
                    g23Var2.r = new bf8(lg8Var, (byte) 2);
                    lg8Var.presentFragment(g23Var2);
                }
                return true;
            default:
                if (lg8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    g23 g23Var3 = new g23(null, false);
                    g23Var3.r = new bf8(lg8Var, (byte) 3);
                    lg8Var.presentFragment(g23Var3);
                }
                return true;
        }
    }
}
