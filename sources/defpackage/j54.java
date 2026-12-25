package defpackage;

import org.telegram.ui.ActionBar.e;
public final class j54 implements Runnable {
    public final byte a;
    public final k54 b;

    public j54(k54 k54Var, byte b) {
        this.a = b;
        this.b = k54Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k54 k54Var = this.b;
        switch (b) {
            case 0:
                k54Var.f.dismiss();
                return;
            default:
                m54 m54Var = k54Var.f;
                m54Var.dismiss();
                e eVar = m54Var.l1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    bxb.v(null, 2131754428, b61.b0(eVar), null);
                    return;
                }
                return;
        }
    }
}
