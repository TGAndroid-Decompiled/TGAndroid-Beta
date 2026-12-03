package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class gz8 implements qic {
    public final byte a;
    public final lz8 b;
    public final TL_stars.SavedStarGift c;

    public gz8(lz8 lz8Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = lz8Var;
        this.c = savedStarGift;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        lz8 lz8Var = this.b;
        switch (b) {
            case 0:
                lz8Var.a.e.b(new gz8(lz8Var, savedStarGift, (byte) 1), (String) obj);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                sla slaVar = lz8Var.a;
                s2b s2bVar = slaVar.e;
                int i = tL_starGiftCollection.collection_id;
                s2bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                s2bVar.a(i, arrayList);
                slaVar.f(true);
                voc vocVar = slaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                vocVar.e(i2, slaVar.e.f(i2) + 1);
                e eVar = slaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).k3(true);
                }
                slaVar.q();
                c41.b0(eVar).R(savedStarGift.gift.getDocument(), pl.U2(qf6.a0(null, null, 2131750346, q0b.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                return;
        }
    }
}
