package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class b09 implements fkc {
    public final byte a;
    public final w09 b;

    public b09(w09 w09Var, byte b) {
        this.a = b;
        this.b = w09Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        w09 w09Var = this.b;
        switch (b) {
            case 0:
                w09Var.f(true);
                lqc lqcVar = w09Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                lqcVar.e(i, w09Var.e.f(i) + 1);
                e eVar = w09Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).k3(true);
                }
                w09Var.q();
                return;
            default:
                w09Var.e.b(new b09(w09Var, (byte) 0), (String) obj);
                return;
        }
    }
}
