package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class cz8 implements pic {
    public final byte a;
    public final jz8 b;
    public final TL_stars.SavedStarGift c;

    public cz8(jz8 jz8Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = jz8Var;
        this.c = savedStarGift;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        jz8 jz8Var = this.b;
        switch (b) {
            case 0:
                jz8Var.a.e.b(new cz8(jz8Var, savedStarGift, (byte) 1), (String) obj);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                qla qlaVar = jz8Var.a;
                r2b r2bVar = qlaVar.e;
                int i = tL_starGiftCollection.collection_id;
                r2bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                r2bVar.a(i, arrayList);
                qlaVar.f(true);
                uoc uocVar = qlaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                uocVar.e(i2, qlaVar.e.f(i2) + 1);
                e eVar = qlaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).k3(true);
                }
                qlaVar.o();
                b41.b0(eVar).R(savedStarGift.gift.getDocument(), ol.T2(of6.a0(null, null, 2131750346, p0b.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                return;
        }
    }
}
