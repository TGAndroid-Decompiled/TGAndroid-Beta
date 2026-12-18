package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class j99 implements yvc {
    public final byte a;
    public final ea9 b;

    public j99(ea9 ea9Var, byte b) {
        this.a = b;
        this.b = ea9Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ea9 ea9Var = this.b;
        switch (b) {
            case 0:
                ea9Var.f(true);
                o3d o3dVar = ea9Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                o3dVar.f(i, ea9Var.e.f(i) + 1);
                e eVar = ea9Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).C3(true);
                }
                ea9Var.r();
                return;
            default:
                ea9Var.e.b(new j99(ea9Var, (byte) 0), (String) obj);
                return;
        }
    }
}
