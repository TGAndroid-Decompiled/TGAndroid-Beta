package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class sy8 implements pic {
    public final byte a;
    public final nz8 b;

    public sy8(nz8 nz8Var, byte b) {
        this.a = b;
        this.b = nz8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        nz8 nz8Var = this.b;
        switch (b) {
            case 0:
                nz8Var.f(true);
                uoc uocVar = nz8Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                uocVar.e(i, nz8Var.e.f(i) + 1);
                e eVar = nz8Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).k3(true);
                }
                nz8Var.o();
                return;
            default:
                nz8Var.e.b(new sy8(nz8Var, (byte) 0), (String) obj);
                return;
        }
    }
}
