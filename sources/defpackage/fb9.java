package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class fb9 implements qhe {
    public final byte a;
    public final kb9 b;
    public final TL_stars.SavedStarGift c;

    public fb9(kb9 kb9Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = kb9Var;
        this.c = savedStarGift;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        kb9 kb9Var = this.b;
        switch (b) {
            case 0:
                kb9Var.a.e.b(new fb9(kb9Var, savedStarGift, (byte) 1), (String) obj);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                uya uyaVar = kb9Var.a;
                igb igbVar = uyaVar.e;
                int i = tL_starGiftCollection.collection_id;
                igbVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                igbVar.a(i, arrayList);
                uyaVar.f(true);
                epe epeVar = uyaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                epeVar.f(i2, uyaVar.e.f(i2) + 1);
                e eVar = uyaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).H3(true);
                }
                uyaVar.r();
                x51.b0(eVar).R(savedStarGift.gift.getDocument(), an.X2(qo6.a0(null, null, 2131750273, geb.s1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                return;
        }
    }
}
