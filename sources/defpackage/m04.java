package defpackage;

import org.telegram.ui.ActionBar.e;
public final class m04 implements Runnable {
    public final byte a;
    public final n04 b;

    public m04(n04 n04Var, byte b) {
        this.a = b;
        this.b = n04Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n04 n04Var = this.b;
        switch (b) {
            case 0:
                n04Var.f.dismiss();
                return;
            default:
                p04 p04Var = n04Var.f;
                p04Var.dismiss();
                e eVar = p04Var.i1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    zzb.x(null, 2131754428, c41.b0(eVar), null);
                    return;
                }
                return;
        }
    }
}
