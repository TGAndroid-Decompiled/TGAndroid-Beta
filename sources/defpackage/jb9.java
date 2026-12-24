package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class jb9 implements kyc {
    public final byte a;
    public final ob9 b;
    public final TL_stars.SavedStarGift c;

    public jb9(ob9 ob9Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = ob9Var;
        this.c = savedStarGift;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        ob9 ob9Var = this.b;
        switch (b) {
            case 0:
                ob9Var.a.e.b(new jb9(ob9Var, savedStarGift, (byte) 1), (String) obj);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                dza dzaVar = ob9Var.a;
                ogb ogbVar = dzaVar.e;
                int i = tL_starGiftCollection.collection_id;
                ogbVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                ogbVar.a(i, arrayList);
                dzaVar.f(true);
                y5d y5dVar = dzaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                y5dVar.f(i2, dzaVar.e.f(i2) + 1);
                e eVar = dzaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).H3(true);
                }
                dzaVar.r();
                d61.b0(eVar).R(savedStarGift.gift.getDocument(), cn.W2(xo6.a0(null, null, 2131750274, meb.s1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                return;
        }
    }
}
