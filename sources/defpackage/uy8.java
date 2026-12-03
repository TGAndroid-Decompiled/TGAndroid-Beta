package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class uy8 implements qic {
    public final byte a;
    public final pz8 b;

    public uy8(pz8 pz8Var, byte b) {
        this.a = b;
        this.b = pz8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        pz8 pz8Var = this.b;
        switch (b) {
            case 0:
                pz8Var.f(true);
                voc vocVar = pz8Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                vocVar.e(i, pz8Var.e.f(i) + 1);
                e eVar = pz8Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).k3(true);
                }
                pz8Var.q();
                return;
            default:
                pz8Var.e.b(new uy8(pz8Var, (byte) 0), (String) obj);
                return;
        }
    }
}
