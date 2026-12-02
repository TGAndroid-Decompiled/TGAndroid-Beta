package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ty8 implements qic {
    public final byte a;
    public final oz8 b;

    public ty8(oz8 oz8Var, byte b) {
        this.a = b;
        this.b = oz8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        oz8 oz8Var = this.b;
        switch (b) {
            case 0:
                oz8Var.f(true);
                voc vocVar = oz8Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                vocVar.e(i, oz8Var.e.f(i) + 1);
                e eVar = oz8Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).k3(true);
                }
                oz8Var.o();
                return;
            default:
                oz8Var.e.b(new ty8(oz8Var, (byte) 0), (String) obj);
                return;
        }
    }
}
