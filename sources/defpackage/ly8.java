package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ly8 implements shc {
    public final byte a;
    public final sy8 b;
    public final TL_stars.SavedStarGift c;

    public ly8(sy8 sy8Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = sy8Var;
        this.c = savedStarGift;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        sy8 sy8Var = this.b;
        switch (b) {
            case 0:
                sy8Var.a.e.b(new ly8(sy8Var, savedStarGift, (byte) 1), (String) obj);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                bla blaVar = sy8Var.a;
                x1b x1bVar = blaVar.e;
                int i = tL_starGiftCollection.collection_id;
                x1bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                x1bVar.a(i, arrayList);
                blaVar.f(true);
                wnc wncVar = blaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                wncVar.e(i2, blaVar.e.f(i2) + 1);
                e eVar = blaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).j3(true);
                }
                blaVar.o();
                p31.b0(eVar).R(savedStarGift.gift.getDocument(), gl.T2(ve6.a0(null, null, 2131750346, wza.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                return;
        }
    }
}
