package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ix8 implements ngc {
    public final byte a;
    public final px8 b;
    public final TL_stars.SavedStarGift c;

    public ix8(px8 px8Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = px8Var;
        this.c = savedStarGift;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        px8 px8Var = this.b;
        switch (b) {
            case 0:
                px8Var.a.e.b(new ix8(px8Var, savedStarGift, (byte) 1), (String) obj);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                wja wjaVar = px8Var.a;
                t0b t0bVar = wjaVar.e;
                int i = tL_starGiftCollection.collection_id;
                t0bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                t0bVar.a(i, arrayList);
                wjaVar.f(true);
                tmc tmcVar = wjaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                tmcVar.e(i2, wjaVar.e.f(i2) + 1);
                e eVar = wjaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).j3(true);
                }
                wjaVar.o();
                e31.b0(eVar).R(savedStarGift.gift.getDocument(), hl.T2(xd6.a0(null, null, 2131750346, sya.u1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                return;
        }
    }
}
