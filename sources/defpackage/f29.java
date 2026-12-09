package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class f29 implements glc {
    public final byte a;
    public final k29 b;
    public final TL_stars.SavedStarGift c;

    public f29(k29 k29Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = k29Var;
        this.c = savedStarGift;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        k29 k29Var = this.b;
        switch (b) {
            case 0:
                k29Var.a.e.b(new f29(k29Var, savedStarGift, (byte) 1), (String) obj);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                goa goaVar = k29Var.a;
                i5b i5bVar = goaVar.e;
                int i = tL_starGiftCollection.collection_id;
                i5bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                i5bVar.a(i, arrayList);
                goaVar.f(true);
                lrc lrcVar = goaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                lrcVar.e(i2, goaVar.e.f(i2) + 1);
                e eVar = goaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).u3(true);
                }
                goaVar.r();
                m41.b0(eVar).R(savedStarGift.gift.getDocument(), bm.V2(kh6.a0(null, null, 2131750347, h3b.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                return;
        }
    }
}
