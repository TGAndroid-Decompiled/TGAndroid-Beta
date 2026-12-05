package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class d68 implements View.OnTouchListener {
    public final byte a;
    public final k78 b;

    public d68(k78 k78Var, byte b) {
        this.a = b;
        this.b = k78Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        k78 k78Var = this.b;
        switch (b) {
            case 0:
                if (k78Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    h03 h03Var = new h03(null, false);
                    h03Var.r = new cr6(k78Var, view, (byte) 14);
                    k78Var.presentFragment(h03Var);
                }
                return true;
            case 1:
                if (k78Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(k78Var.getParentActivity());
                    String M0 = ag6.M0(2131747140, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    alertDialog$Builder.e(new CharSequence[]{ag6.M0(2131747182, null), ag6.M0(2131747243, null)}, new p30(k78Var, (byte) 3));
                    alertDialog$Builder.j(ag6.M0(2131752562, null), null);
                    k78Var.showDialog(qdVar);
                }
                return true;
            case 2:
                if (k78Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    h03 h03Var2 = new h03(null, false);
                    h03Var2.r = new e68(k78Var, (byte) 2);
                    k78Var.presentFragment(h03Var2);
                }
                return true;
            default:
                if (k78Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    h03 h03Var3 = new h03(null, false);
                    h03Var3.r = new e68(k78Var, (byte) 3);
                    k78Var.presentFragment(h03Var3);
                }
                return true;
        }
    }
}
