package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class h97 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final FrameLayout c;
    public final Object d;
    public final Object e;
    public final Object f;

    public h97(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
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
                p97 p97Var = (p97) frameLayout;
                Context context = (Context) obj3;
                u97 u97Var = (u97) obj2;
                u97 u97Var2 = (u97) obj;
                v97 v97Var = p97Var.d0;
                x87 x87Var = v97Var.d;
                if (!z) {
                    new b41(v97Var, v97Var.G).Q(2131624213, 36, ol.O2(pf6.M0(2131750535, null), -1, 0, new f97(p97Var, context, (byte) 0), null)).j();
                    return;
                }
                boolean z2 = x87Var.k;
                x87Var.k = !z2;
                v97Var.y = false;
                if (z2) {
                    x87Var.l = false;
                    if (u97Var != null) {
                        u97Var.a(false, true);
                    }
                }
                u97Var2.a(x87Var.k, true);
                p97Var.i();
                p97Var.l(true);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                cy5 cy5Var = (cy5) obj;
                rla rlaVar = ((kz8) frameLayout).a;
                if (!z) {
                    s2b s2bVar = rlaVar.e;
                    int i = tL_starGiftCollection.collection_id;
                    s2bVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(savedStarGift);
                    s2bVar.a(i, arrayList);
                    b41.b0(rlaVar.a).R(savedStarGift.gift.getDocument(), ol.T2(pf6.a0(null, null, 2131750346, q0b.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                } else {
                    rlaVar.e.k(tL_starGiftCollection.collection_id, savedStarGift);
                    b41.b0(rlaVar.a).R(savedStarGift.gift.getDocument(), ol.T2(pf6.a0(null, null, 2131749987, q0b.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                }
                cy5Var.v();
                rlaVar.o();
                return;
        }
    }
}
