package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class b39 implements zmc {
    public final byte a;
    public final g39 b;
    public final TL_stars.SavedStarGift c;

    public b39(g39 g39Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = g39Var;
        this.c = savedStarGift;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        g39 g39Var = this.b;
        switch (b) {
            case 0:
                g39Var.a.e.b(new b39(g39Var, savedStarGift, (byte) 1), (String) obj);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                mpa mpaVar = g39Var.a;
                u6b u6bVar = mpaVar.e;
                int i = tL_starGiftCollection.collection_id;
                u6bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                u6bVar.a(i, arrayList);
                mpaVar.f(true);
                etc etcVar = mpaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                etcVar.f(i2, mpaVar.e.f(i2) + 1);
                e eVar = mpaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).v3(true);
                }
                mpaVar.r();
                m41.b0(eVar).R(savedStarGift.gift.getDocument(), bm.V2(ii6.a0(null, null, 2131750344, t4b.p1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                return;
        }
    }
}
