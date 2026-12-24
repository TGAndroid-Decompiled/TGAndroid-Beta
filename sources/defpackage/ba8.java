package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ba8 implements View.OnTouchListener {
    public final byte a;
    public final jb8 b;

    public ba8(jb8 jb8Var, byte b) {
        this.a = b;
        this.b = jb8Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        jb8 jb8Var = this.b;
        switch (b) {
            case 0:
                if (jb8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    y03 y03Var = new y03(null, false);
                    y03Var.r = new yo6(jb8Var, view, (byte) 17);
                    jb8Var.presentFragment(y03Var);
                }
                return true;
            case 1:
                if (jb8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jb8Var.getParentActivity());
                    String M0 = wi6.M0(2131747059, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    alertDialog$Builder.e(new CharSequence[]{wi6.M0(2131747101, null), wi6.M0(2131747162, null)}, new y30(jb8Var, (byte) 3));
                    alertDialog$Builder.j(wi6.M0(2131752564, null), null);
                    jb8Var.showDialog(deVar);
                }
                return true;
            case 2:
                if (jb8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    y03 y03Var2 = new y03(null, false);
                    y03Var2.r = new ca8(jb8Var, (byte) 2);
                    jb8Var.presentFragment(y03Var2);
                }
                return true;
            default:
                if (jb8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    y03 y03Var3 = new y03(null, false);
                    y03Var3.r = new ca8(jb8Var, (byte) 3);
                    jb8Var.presentFragment(y03Var3);
                }
                return true;
        }
    }
}
