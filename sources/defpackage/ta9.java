package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ta9 implements qhe {
    public final byte a;
    public final ob9 b;

    public ta9(ob9 ob9Var, byte b) {
        this.a = b;
        this.b = ob9Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ob9 ob9Var = this.b;
        switch (b) {
            case 0:
                ob9Var.f(true);
                epe epeVar = ob9Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                epeVar.f(i, ob9Var.e.f(i) + 1);
                e eVar = ob9Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).H3(true);
                }
                ob9Var.r();
                return;
            default:
                ob9Var.e.b(new ta9(ob9Var, (byte) 0), (String) obj);
                return;
        }
    }
}
