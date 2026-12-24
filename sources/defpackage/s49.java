package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class s49 implements cqc {
    public final byte a;
    public final x49 b;
    public final TL_stars.SavedStarGift c;

    public s49(x49 x49Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = x49Var;
        this.c = savedStarGift;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        x49 x49Var = this.b;
        switch (b) {
            case 0:
                x49Var.a.e.b(new s49(x49Var, savedStarGift, (byte) 1), (String) obj);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                mra mraVar = x49Var.a;
                q8b q8bVar = mraVar.e;
                int i = tL_starGiftCollection.collection_id;
                q8bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                q8bVar.a(i, arrayList);
                mraVar.f(true);
                nwc nwcVar = mraVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                nwcVar.f(i2, mraVar.e.f(i2) + 1);
                e eVar = mraVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).x3(true);
                }
                mraVar.r();
                j41.b0(eVar).R(savedStarGift.gift.getDocument(), bm.W2(wi6.a0(null, null, 2131750307, o6b.s1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                return;
        }
    }
}
