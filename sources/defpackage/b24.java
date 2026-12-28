package defpackage;

import org.telegram.ui.ActionBar.e;
public final class b24 implements Runnable {
    public final byte a;
    public final c24 b;

    public b24(c24 c24Var, byte b) {
        this.a = b;
        this.b = c24Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c24 c24Var = this.b;
        switch (b) {
            case 0:
                c24Var.f.dismiss();
                return;
            default:
                e24 e24Var = c24Var.f;
                e24Var.dismiss();
                e eVar = e24Var.l1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    emb.w(null, 2131754428, u41.b0(eVar), null);
                    return;
                }
                return;
        }
    }
}
