package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class dz8 implements qic {
    public final byte a;
    public final kz8 b;
    public final TL_stars.SavedStarGift c;

    public dz8(kz8 kz8Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = kz8Var;
        this.c = savedStarGift;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        kz8 kz8Var = this.b;
        switch (b) {
            case 0:
                kz8Var.a.e.b(new dz8(kz8Var, savedStarGift, (byte) 1), (String) obj);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                rla rlaVar = kz8Var.a;
                s2b s2bVar = rlaVar.e;
                int i = tL_starGiftCollection.collection_id;
                s2bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                s2bVar.a(i, arrayList);
                rlaVar.f(true);
                voc vocVar = rlaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                vocVar.e(i2, rlaVar.e.f(i2) + 1);
                e eVar = rlaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).k3(true);
                }
                rlaVar.o();
                b41.b0(eVar).R(savedStarGift.gift.getDocument(), ol.T2(pf6.a0(null, null, 2131750346, q0b.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                return;
        }
    }
}
