package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class i97 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final FrameLayout c;
    public final Object d;
    public final Object e;
    public final Object f;

    public i97(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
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
                q97 q97Var = (q97) frameLayout;
                Context context = (Context) obj3;
                v97 v97Var = (v97) obj2;
                v97 v97Var2 = (v97) obj;
                w97 w97Var = q97Var.d0;
                y87 y87Var = w97Var.d;
                if (!z) {
                    new c41(w97Var, w97Var.G).Q(2131624213, 36, pl.P2(qf6.M0(2131750535, null), -1, 0, new g97(q97Var, context, (byte) 0), null)).j();
                    return;
                }
                boolean z2 = y87Var.k;
                y87Var.k = !z2;
                w97Var.y = false;
                if (z2) {
                    y87Var.l = false;
                    if (v97Var != null) {
                        v97Var.a(false, true);
                    }
                }
                v97Var2.a(y87Var.k, true);
                q97Var.i();
                q97Var.l(true);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                dy5 dy5Var = (dy5) obj;
                sla slaVar = ((lz8) frameLayout).a;
                if (!z) {
                    s2b s2bVar = slaVar.e;
                    int i = tL_starGiftCollection.collection_id;
                    s2bVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(savedStarGift);
                    s2bVar.a(i, arrayList);
                    c41.b0(slaVar.a).R(savedStarGift.gift.getDocument(), pl.U2(qf6.a0(null, null, 2131750346, q0b.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                } else {
                    slaVar.e.k(tL_starGiftCollection.collection_id, savedStarGift);
                    c41.b0(slaVar.a).R(savedStarGift.gift.getDocument(), pl.U2(qf6.a0(null, null, 2131749987, q0b.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                }
                dy5Var.v();
                slaVar.q();
                return;
        }
    }
}
