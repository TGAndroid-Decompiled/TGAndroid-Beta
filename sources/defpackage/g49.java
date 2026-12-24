package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class g49 implements cqc {
    public final byte a;
    public final b59 b;

    public g49(b59 b59Var, byte b) {
        this.a = b;
        this.b = b59Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        b59 b59Var = this.b;
        switch (b) {
            case 0:
                b59Var.f(true);
                nwc nwcVar = b59Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                nwcVar.f(i, b59Var.e.f(i) + 1);
                e eVar = b59Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).x3(true);
                }
                b59Var.r();
                return;
            default:
                b59Var.e.b(new g49(b59Var, (byte) 0), (String) obj);
                return;
        }
    }
}
