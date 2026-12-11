package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class i19 implements xkc {
    public final byte a;
    public final d29 b;

    public i19(d29 d29Var, byte b) {
        this.a = b;
        this.b = d29Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        d29 d29Var = this.b;
        switch (b) {
            case 0:
                d29Var.f(true);
                brc brcVar = d29Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                brcVar.f(i, d29Var.e.f(i) + 1);
                e eVar = d29Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).v3(true);
                }
                d29Var.r();
                return;
            default:
                d29Var.e.b(new i19(d29Var, (byte) 0), (String) obj);
                return;
        }
    }
}
