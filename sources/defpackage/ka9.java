package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ka9 implements cxc {
    public final byte a;
    public final pa9 b;
    public final TL_stars.SavedStarGift c;

    public ka9(pa9 pa9Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = pa9Var;
        this.c = savedStarGift;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        pa9 pa9Var = this.b;
        switch (b) {
            case 0:
                pa9Var.a.e.b(new ka9(pa9Var, savedStarGift, (byte) 1), (String) obj);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                dya dyaVar = pa9Var.a;
                pfb pfbVar = dyaVar.e;
                int i = tL_starGiftCollection.collection_id;
                pfbVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                pfbVar.a(i, arrayList);
                dyaVar.f(true);
                n4d n4dVar = dyaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                n4dVar.f(i2, dyaVar.e.f(i2) + 1);
                e eVar = dyaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).H3(true);
                }
                dyaVar.r();
                b61.b0(eVar).R(savedStarGift.gift.getDocument(), cn.W2(uo6.a0(null, null, 2131750273, ndb.s1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                return;
        }
    }
}
