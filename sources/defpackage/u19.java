package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class u19 implements xkc {
    public final byte a;
    public final z19 b;
    public final TL_stars.SavedStarGift c;

    public u19(z19 z19Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = z19Var;
        this.c = savedStarGift;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        z19 z19Var = this.b;
        switch (b) {
            case 0:
                z19Var.a.e.b(new u19(z19Var, savedStarGift, (byte) 1), (String) obj);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                aoa aoaVar = z19Var.a;
                e5b e5bVar = aoaVar.e;
                int i = tL_starGiftCollection.collection_id;
                e5bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                e5bVar.a(i, arrayList);
                aoaVar.f(true);
                brc brcVar = aoaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                brcVar.f(i2, aoaVar.e.f(i2) + 1);
                e eVar = aoaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).v3(true);
                }
                aoaVar.r();
                m41.b0(eVar).R(savedStarGift.gift.getDocument(), am.V2(jh6.a0(null, null, 2131750348, d3b.p1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                return;
        }
    }
}
