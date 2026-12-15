package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class pb7 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final FrameLayout c;
    public final Object d;
    public final Object e;
    public final Object f;

    public pb7(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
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
                xb7 xb7Var = (xb7) frameLayout;
                Context context = (Context) obj3;
                cc7 cc7Var = (cc7) obj2;
                cc7 cc7Var2 = (cc7) obj;
                dc7 dc7Var = xb7Var.d0;
                fb7 fb7Var = dc7Var.d;
                if (!z) {
                    new m41(dc7Var, dc7Var.G).Q(2131624214, 36, bm.Q2(ii6.M0(2131750537, null), -1, 0, new nb7(xb7Var, context, (byte) 0), null)).j();
                    return;
                }
                boolean z2 = fb7Var.k;
                fb7Var.k = !z2;
                dc7Var.y = false;
                if (z2) {
                    fb7Var.l = false;
                    if (cc7Var != null) {
                        cc7Var.a(false, true);
                    }
                }
                cc7Var2.a(fb7Var.k, true);
                xb7Var.i();
                xb7Var.l(true);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                t06 t06Var = (t06) obj;
                mpa mpaVar = ((g39) frameLayout).a;
                if (!z) {
                    u6b u6bVar = mpaVar.e;
                    int i = tL_starGiftCollection.collection_id;
                    u6bVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(savedStarGift);
                    u6bVar.a(i, arrayList);
                    m41.b0(mpaVar.a).R(savedStarGift.gift.getDocument(), bm.V2(ii6.a0(null, null, 2131750344, t4b.p1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                } else {
                    mpaVar.e.k(tL_starGiftCollection.collection_id, savedStarGift);
                    m41.b0(mpaVar.a).R(savedStarGift.gift.getDocument(), bm.V2(ii6.a0(null, null, 2131749985, t4b.p1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                }
                t06Var.v();
                mpaVar.r();
                return;
        }
    }
}
