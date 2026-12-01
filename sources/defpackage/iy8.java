package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class iy8 implements phc {
    public final byte a;
    public final py8 b;
    public final TL_stars.SavedStarGift c;

    public iy8(py8 py8Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = py8Var;
        this.c = savedStarGift;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        py8 py8Var = this.b;
        switch (b) {
            case 0:
                py8Var.a.e.b(new iy8(py8Var, savedStarGift, (byte) 1), (String) obj);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                yka ykaVar = py8Var.a;
                u1b u1bVar = ykaVar.e;
                int i = tL_starGiftCollection.collection_id;
                u1bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                u1bVar.a(i, arrayList);
                ykaVar.f(true);
                tnc tncVar = ykaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                tncVar.e(i2, ykaVar.e.f(i2) + 1);
                e eVar = ykaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).j3(true);
                }
                ykaVar.o();
                p31.b0(eVar).R(savedStarGift.gift.getDocument(), gl.T2(ue6.a0(null, null, 2131750346, tza.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                return;
        }
    }
}
