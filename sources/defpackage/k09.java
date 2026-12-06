package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class k09 implements mkc {
    public final byte a;
    public final f19 b;

    public k09(f19 f19Var, byte b) {
        this.a = b;
        this.b = f19Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        f19 f19Var = this.b;
        switch (b) {
            case 0:
                f19Var.f(true);
                sqc sqcVar = f19Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                sqcVar.e(i, f19Var.e.f(i) + 1);
                e eVar = f19Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).u3(true);
                }
                f19Var.r();
                return;
            default:
                f19Var.e.b(new k09(f19Var, (byte) 0), (String) obj);
                return;
        }
    }
}
