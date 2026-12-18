package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class v99 implements yvc {
    public final byte a;
    public final aa9 b;
    public final TL_stars.SavedStarGift c;

    public v99(aa9 aa9Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = aa9Var;
        this.c = savedStarGift;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        aa9 aa9Var = this.b;
        switch (b) {
            case 0:
                aa9Var.a.e.b(new v99(aa9Var, savedStarGift, (byte) 1), (String) obj);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                mxa mxaVar = aa9Var.a;
                qeb qebVar = mxaVar.e;
                int i = tL_starGiftCollection.collection_id;
                qebVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                qebVar.a(i, arrayList);
                mxaVar.f(true);
                o3d o3dVar = mxaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                o3dVar.f(i2, mxaVar.e.f(i2) + 1);
                e eVar = mxaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).C3(true);
                }
                mxaVar.r();
                d51.b0(eVar).R(savedStarGift.gift.getDocument(), cm.V2(on6.a0(null, null, 2131750320, pcb.q1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                return;
        }
    }
}
