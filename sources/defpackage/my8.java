package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class my8 implements vhc {
    public final byte a;
    public final ty8 b;
    public final TL_stars.SavedStarGift c;

    public my8(ty8 ty8Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = ty8Var;
        this.c = savedStarGift;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        ty8 ty8Var = this.b;
        switch (b) {
            case 0:
                ty8Var.a.e.b(new my8(ty8Var, savedStarGift, (byte) 1), (String) obj);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                cla claVar = ty8Var.a;
                z1b z1bVar = claVar.e;
                int i = tL_starGiftCollection.collection_id;
                z1bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                z1bVar.a(i, arrayList);
                claVar.f(true);
                aoc aocVar = claVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                aocVar.e(i2, claVar.e.f(i2) + 1);
                e eVar = claVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).k3(true);
                }
                claVar.o();
                p31.b0(eVar).R(savedStarGift.gift.getDocument(), gl.T2(ue6.a0(null, null, 2131750346, xza.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                return;
        }
    }
}
