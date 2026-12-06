package defpackage;

import org.telegram.ui.ActionBar.e;
public final class q04 implements Runnable {
    public final byte a;
    public final r04 b;

    public q04(r04 r04Var, byte b) {
        this.a = b;
        this.b = r04Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r04 r04Var = this.b;
        switch (b) {
            case 0:
                r04Var.f.dismiss();
                return;
            default:
                t04 t04Var = r04Var.f;
                t04Var.dismiss();
                e eVar = t04Var.i1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    pvb.x(null, 2131754428, h41.b0(eVar), null);
                    return;
                }
                return;
        }
    }
}
