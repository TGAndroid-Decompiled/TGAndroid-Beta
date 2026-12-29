package defpackage;

import org.telegram.ui.ActionBar.e;
public final class c24 implements Runnable {
    public final byte a;
    public final d24 b;

    public c24(d24 d24Var, byte b) {
        this.a = b;
        this.b = d24Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d24 d24Var = this.b;
        switch (b) {
            case 0:
                d24Var.f.dismiss();
                return;
            default:
                f24 f24Var = d24Var.f;
                f24Var.dismiss();
                e eVar = f24Var.l1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    mob.w(null, 2131754428, v41.b0(eVar), null);
                    return;
                }
                return;
        }
    }
}
