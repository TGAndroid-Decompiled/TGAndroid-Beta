package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ny8 implements yjf {
    public final byte a;
    public final fz8 b;

    public ny8(fz8 fz8Var, byte b) {
        this.a = b;
        this.b = fz8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        fz8 fz8Var = this.b;
        switch (b) {
            case 0:
                fz8Var.f(true);
                trf trfVar = fz8Var.n;
                int i = ((kxc) obj).collection_id;
                trfVar.f(i, fz8Var.e.f(i) + 1);
                e eVar = fz8Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).H3(true);
                }
                fz8Var.r();
                return;
            default:
                fz8Var.e.b(new ny8(fz8Var, (byte) 0), (String) obj);
                return;
        }
    }
}
