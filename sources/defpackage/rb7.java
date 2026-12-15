package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class rb7 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final FrameLayout c;
    public final Object d;
    public final Object e;
    public final Object f;

    public rb7(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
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
                zb7 zb7Var = (zb7) frameLayout;
                Context context = (Context) obj3;
                ec7 ec7Var = (ec7) obj2;
                ec7 ec7Var2 = (ec7) obj;
                fc7 fc7Var = zb7Var.d0;
                hb7 hb7Var = fc7Var.d;
                if (!z) {
                    new m41(fc7Var, fc7Var.G).Q(2131624214, 36, bm.Q2(ki6.M0(2131750537, null), -1, 0, new pb7(zb7Var, context, (byte) 0), null)).j();
                    return;
                }
                boolean z2 = hb7Var.k;
                hb7Var.k = !z2;
                fc7Var.y = false;
                if (z2) {
                    hb7Var.l = false;
                    if (ec7Var != null) {
                        ec7Var.a(false, true);
                    }
                }
                ec7Var2.a(hb7Var.k, true);
                zb7Var.i();
                zb7Var.l(true);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                v06 v06Var = (v06) obj;
                opa opaVar = ((i39) frameLayout).a;
                if (!z) {
                    w6b w6bVar = opaVar.e;
                    int i = tL_starGiftCollection.collection_id;
                    w6bVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(savedStarGift);
                    w6bVar.a(i, arrayList);
                    m41.b0(opaVar.a).R(savedStarGift.gift.getDocument(), bm.V2(ki6.a0(null, null, 2131750344, v4b.p1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                } else {
                    opaVar.e.k(tL_starGiftCollection.collection_id, savedStarGift);
                    m41.b0(opaVar.a).R(savedStarGift.gift.getDocument(), bm.V2(ki6.a0(null, null, 2131749985, v4b.p1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                }
                v06Var.v();
                opaVar.r();
                return;
        }
    }
}
