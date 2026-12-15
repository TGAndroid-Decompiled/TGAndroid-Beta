package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class p29 implements zmc {
    public final byte a;
    public final k39 b;

    public p29(k39 k39Var, byte b) {
        this.a = b;
        this.b = k39Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        k39 k39Var = this.b;
        switch (b) {
            case 0:
                k39Var.f(true);
                etc etcVar = k39Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                etcVar.f(i, k39Var.e.f(i) + 1);
                e eVar = k39Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).v3(true);
                }
                k39Var.r();
                return;
            default:
                k39Var.e.b(new p29(k39Var, (byte) 0), (String) obj);
                return;
        }
    }
}
