package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class og8 implements View.OnTouchListener {
    public final byte a;
    public final wh8 b;

    public og8(wh8 wh8Var, byte b) {
        this.a = b;
        this.b = wh8Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        wh8 wh8Var = this.b;
        switch (b) {
            case 0:
                if (wh8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    i33 i33Var = new i33(null, false);
                    i33Var.r = new wu6(wh8Var, view, (byte) 18);
                    wh8Var.presentFragment(i33Var);
                }
                return true;
            case 1:
                if (wh8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wh8Var.getParentActivity());
                    String M0 = xo6.M0(2131747028, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    alertDialog$Builder.e(new CharSequence[]{xo6.M0(2131747070, null), xo6.M0(2131747131, null)}, new j50(wh8Var, (byte) 3));
                    alertDialog$Builder.j(xo6.M0(2131752532, null), null);
                    wh8Var.showDialog(efVar);
                }
                return true;
            case 2:
                if (wh8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    i33 i33Var2 = new i33(null, false);
                    i33Var2.r = new pg8(wh8Var, (byte) 2);
                    wh8Var.presentFragment(i33Var2);
                }
                return true;
            default:
                if (wh8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    i33 i33Var3 = new i33(null, false);
                    i33Var3.r = new pg8(wh8Var, (byte) 3);
                    wh8Var.presentFragment(i33Var3);
                }
                return true;
        }
    }
}
