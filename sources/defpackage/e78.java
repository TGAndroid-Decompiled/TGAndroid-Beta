package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class e78 implements View.OnTouchListener {
    public final byte a;
    public final m88 b;

    public e78(m88 m88Var, byte b) {
        this.a = b;
        this.b = m88Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        m88 m88Var = this.b;
        switch (b) {
            case 0:
                if (m88Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    o03 o03Var = new o03(null, false);
                    o03Var.r = new ms6(m88Var, view, (byte) 15);
                    m88Var.presentFragment(o03Var);
                }
                return true;
            case 1:
                if (m88Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(m88Var.getParentActivity());
                    String M0 = jh6.M0(2131747124, null);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.S = M0;
                    alertDialog$Builder.e(new CharSequence[]{jh6.M0(2131747166, null), jh6.M0(2131747227, null)}, new y30(m88Var, (byte) 3));
                    alertDialog$Builder.j(jh6.M0(2131752564, null), null);
                    m88Var.showDialog(ceVar);
                }
                return true;
            case 2:
                if (m88Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    o03 o03Var2 = new o03(null, false);
                    o03Var2.r = new f78(m88Var, (byte) 2);
                    m88Var.presentFragment(o03Var2);
                }
                return true;
            default:
                if (m88Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    o03 o03Var3 = new o03(null, false);
                    o03Var3.r = new f78(m88Var, (byte) 3);
                    m88Var.presentFragment(o03Var3);
                }
                return true;
        }
    }
}
