package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class a39 implements xmc {
    public final byte a;
    public final f39 b;
    public final TL_stars.SavedStarGift c;

    public a39(f39 f39Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = f39Var;
        this.c = savedStarGift;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        f39 f39Var = this.b;
        switch (b) {
            case 0:
                f39Var.a.e.b(new a39(f39Var, savedStarGift, (byte) 1), (String) obj);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                lpa lpaVar = f39Var.a;
                t6b t6bVar = lpaVar.e;
                int i = tL_starGiftCollection.collection_id;
                t6bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                t6bVar.a(i, arrayList);
                lpaVar.f(true);
                ctc ctcVar = lpaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                ctcVar.f(i2, lpaVar.e.f(i2) + 1);
                e eVar = lpaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).v3(true);
                }
                lpaVar.r();
                m41.b0(eVar).R(savedStarGift.gift.getDocument(), bm.V2(hi6.a0(null, null, 2131750344, s4b.p1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                return;
        }
    }
}
