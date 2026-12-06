package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class k68 implements View.OnTouchListener {
    public final byte a;
    public final r78 b;

    public k68(r78 r78Var, byte b) {
        this.a = b;
        this.b = r78Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        r78 r78Var = this.b;
        switch (b) {
            case 0:
                if (r78Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    m03 m03Var = new m03(null, false);
                    m03Var.r = new ir6(r78Var, view, (byte) 14);
                    r78Var.presentFragment(m03Var);
                }
                return true;
            case 1:
                if (r78Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(r78Var.getParentActivity());
                    String M0 = fg6.M0(2131747141, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = M0;
                    alertDialog$Builder.e(new CharSequence[]{fg6.M0(2131747183, null), fg6.M0(2131747244, null)}, new u30(r78Var, (byte) 3));
                    alertDialog$Builder.j(fg6.M0(2131752563, null), null);
                    r78Var.showDialog(wdVar);
                }
                return true;
            case 2:
                if (r78Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    m03 m03Var2 = new m03(null, false);
                    m03Var2.r = new l68(r78Var, (byte) 2);
                    r78Var.presentFragment(m03Var2);
                }
                return true;
            default:
                if (r78Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    m03 m03Var3 = new m03(null, false);
                    m03Var3.r = new l68(r78Var, (byte) 3);
                    r78Var.presentFragment(m03Var3);
                }
                return true;
        }
    }
}
