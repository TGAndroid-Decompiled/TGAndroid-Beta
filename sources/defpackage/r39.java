package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class r39 implements ubf {
    public final byte a;
    public final l49 b;

    public r39(l49 l49Var, byte b) {
        this.a = b;
        this.b = l49Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        l49 l49Var = this.b;
        switch (b) {
            case 0:
                l49Var.f(true);
                pjf pjfVar = l49Var.n;
                int i = ((atc) obj).collection_id;
                pjfVar.f(i, l49Var.e.f(i) + 1);
                e eVar = l49Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).H3(true);
                }
                l49Var.r();
                return;
            default:
                l49Var.e.b(new r39(l49Var, (byte) 0), (String) obj);
                return;
        }
    }
}
