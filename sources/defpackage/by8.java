package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class by8 implements shc {
    public final byte a;
    public final wy8 b;

    public by8(wy8 wy8Var, byte b) {
        this.a = b;
        this.b = wy8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        wy8 wy8Var = this.b;
        switch (b) {
            case 0:
                wy8Var.f(true);
                wnc wncVar = wy8Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                wncVar.e(i, wy8Var.e.f(i) + 1);
                e eVar = wy8Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).j3(true);
                }
                wy8Var.o();
                return;
            default:
                wy8Var.e.b(new by8(wy8Var, (byte) 0), (String) obj);
                return;
        }
    }
}
