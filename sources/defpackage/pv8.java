package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class pv8 implements gfc {
    public final byte a;
    public final kw8 b;

    public pv8(kw8 kw8Var, byte b) {
        this.a = b;
        this.b = kw8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        kw8 kw8Var = this.b;
        switch (b) {
            case 0:
                kw8Var.f(true);
                llc llcVar = kw8Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                llcVar.e(i, kw8Var.e.f(i) + 1);
                e eVar = kw8Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).j3(true);
                }
                kw8Var.o();
                return;
            default:
                kw8Var.e.b(new pv8(kw8Var, (byte) 0), (String) obj);
                return;
        }
    }
}
