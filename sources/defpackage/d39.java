package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class d39 implements cnc {
    public final byte a;
    public final i39 b;
    public final TL_stars.SavedStarGift c;

    public d39(i39 i39Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = i39Var;
        this.c = savedStarGift;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        i39 i39Var = this.b;
        switch (b) {
            case 0:
                i39Var.a.e.b(new d39(i39Var, savedStarGift, (byte) 1), (String) obj);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                opa opaVar = i39Var.a;
                w6b w6bVar = opaVar.e;
                int i = tL_starGiftCollection.collection_id;
                w6bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                w6bVar.a(i, arrayList);
                opaVar.f(true);
                gtc gtcVar = opaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                gtcVar.f(i2, opaVar.e.f(i2) + 1);
                e eVar = opaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).v3(true);
                }
                opaVar.r();
                m41.b0(eVar).R(savedStarGift.gift.getDocument(), bm.V2(ki6.a0(null, null, 2131750344, v4b.p1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                return;
        }
    }
}
