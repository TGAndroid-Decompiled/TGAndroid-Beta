package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class n09 implements fkc {
    public final byte a;
    public final s09 b;
    public final TL_stars.SavedStarGift c;

    public n09(s09 s09Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = s09Var;
        this.c = savedStarGift;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        s09 s09Var = this.b;
        switch (b) {
            case 0:
                s09Var.a.e.b(new n09(s09Var, savedStarGift, (byte) 1), (String) obj);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                ana anaVar = s09Var.a;
                e4b e4bVar = anaVar.e;
                int i = tL_starGiftCollection.collection_id;
                e4bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                e4bVar.a(i, arrayList);
                anaVar.f(true);
                lqc lqcVar = anaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                lqcVar.e(i2, anaVar.e.f(i2) + 1);
                e eVar = anaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).k3(true);
                }
                anaVar.q();
                c41.b0(eVar).R(savedStarGift.gift.getDocument(), pl.U2(ag6.a0(null, null, 2131750346, d2b.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                return;
        }
    }
}
