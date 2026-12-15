package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class r29 implements cnc {
    public final byte a;
    public final m39 b;

    public r29(m39 m39Var, byte b) {
        this.a = b;
        this.b = m39Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        m39 m39Var = this.b;
        switch (b) {
            case 0:
                m39Var.f(true);
                gtc gtcVar = m39Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                gtcVar.f(i, m39Var.e.f(i) + 1);
                e eVar = m39Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).v3(true);
                }
                m39Var.r();
                return;
            default:
                m39Var.e.b(new r29(m39Var, (byte) 0), (String) obj);
                return;
        }
    }
}
