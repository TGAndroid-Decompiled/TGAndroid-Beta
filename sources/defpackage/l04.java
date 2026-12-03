package defpackage;

import org.telegram.ui.ActionBar.e;
public final class l04 implements Runnable {
    public final byte a;
    public final m04 b;

    public l04(m04 m04Var, byte b) {
        this.a = b;
        this.b = m04Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m04 m04Var = this.b;
        switch (b) {
            case 0:
                m04Var.f.dismiss();
                return;
            default:
                o04 o04Var = m04Var.f;
                o04Var.dismiss();
                e eVar = o04Var.i1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    ttb.x(null, 2131754428, b41.b0(eVar), null);
                    return;
                }
                return;
        }
    }
}
