package defpackage;

import org.telegram.ui.ActionBar.e;
public final class l54 implements Runnable {
    public final byte a;
    public final m54 b;

    public l54(m54 m54Var, byte b) {
        this.a = b;
        this.b = m54Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m54 m54Var = this.b;
        switch (b) {
            case 0:
                m54Var.f.dismiss();
                return;
            default:
                o54 o54Var = m54Var.f;
                o54Var.dismiss();
                e eVar = o54Var.l1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    xyb.v(null, 2131754428, d61.b0(eVar), null);
                    return;
                }
                return;
        }
    }
}
