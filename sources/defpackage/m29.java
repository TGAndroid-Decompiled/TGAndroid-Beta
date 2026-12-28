package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class m29 implements d8f {
    public final byte a;
    public final q29 b;
    public final dmc c;

    public m29(q29 q29Var, dmc dmcVar, byte b) {
        this.a = b;
        this.b = q29Var;
        this.c = dmcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        dmc dmcVar = this.c;
        q29 q29Var = this.b;
        switch (b) {
            case 0:
                q29Var.a.e.b(new m29(q29Var, dmcVar, (byte) 1), (String) obj);
                return;
            default:
                iqc iqcVar = (iqc) obj;
                loa loaVar = q29Var.a;
                e5b e5bVar = loaVar.e;
                int i = iqcVar.collection_id;
                e5bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(dmcVar);
                e5bVar.a(i, arrayList);
                loaVar.f(true);
                sff sffVar = loaVar.n;
                int i2 = iqcVar.collection_id;
                sffVar.f(i2, loaVar.e.f(i2) + 1);
                e eVar = loaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).H3(true);
                }
                loaVar.r();
                u41.b0(eVar).R(dmcVar.gift.getDocument(), nm.X2(ki6.a0(null, null, 2131750273, c3b.s1(dmcVar.gift), iqcVar.title))).j();
                return;
        }
    }
}
