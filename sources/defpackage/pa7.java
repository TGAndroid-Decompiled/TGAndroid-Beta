package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class pa7 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final FrameLayout c;
    public final Object d;
    public final Object e;
    public final Object f;

    public pa7(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = z;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        boolean z = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                ya7 ya7Var = (ya7) frameLayout;
                Context context = (Context) obj3;
                db7 db7Var = (db7) obj2;
                db7 db7Var2 = (db7) obj;
                eb7 eb7Var = ya7Var.d0;
                ga7 ga7Var = eb7Var.d;
                if (!z) {
                    new m41(eb7Var, eb7Var.G).Q(2131624214, 36, am.Q2(jh6.M0(2131750537, null), -1, 0, new na7(ya7Var, context, (byte) 0), null)).j();
                    return;
                }
                boolean z2 = ga7Var.k;
                ga7Var.k = !z2;
                eb7Var.y = false;
                if (z2) {
                    ga7Var.l = false;
                    if (db7Var != null) {
                        db7Var.a(false, true);
                    }
                }
                db7Var2.a(ga7Var.k, true);
                ya7Var.i();
                ya7Var.l(true);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                uz5 uz5Var = (uz5) obj;
                aoa aoaVar = ((z19) frameLayout).a;
                if (!z) {
                    e5b e5bVar = aoaVar.e;
                    int i = tL_starGiftCollection.collection_id;
                    e5bVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(savedStarGift);
                    e5bVar.a(i, arrayList);
                    m41.b0(aoaVar.a).R(savedStarGift.gift.getDocument(), am.V2(jh6.a0(null, null, 2131750348, d3b.p1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                } else {
                    aoaVar.e.k(tL_starGiftCollection.collection_id, savedStarGift);
                    m41.b0(aoaVar.a).R(savedStarGift.gift.getDocument(), am.V2(jh6.a0(null, null, 2131749989, d3b.p1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                }
                uz5Var.v();
                aoaVar.r();
                return;
        }
    }
}
