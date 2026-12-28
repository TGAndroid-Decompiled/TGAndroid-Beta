package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class a29 implements d8f {
    public final byte a;
    public final t29 b;

    public a29(t29 t29Var, byte b) {
        this.a = b;
        this.b = t29Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        t29 t29Var = this.b;
        switch (b) {
            case 0:
                t29Var.f(true);
                sff sffVar = t29Var.n;
                int i = ((iqc) obj).collection_id;
                sffVar.f(i, t29Var.e.f(i) + 1);
                e eVar = t29Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).H3(true);
                }
                t29Var.r();
                return;
            default:
                t29Var.e.b(new a29(t29Var, (byte) 0), (String) obj);
                return;
        }
    }
}
