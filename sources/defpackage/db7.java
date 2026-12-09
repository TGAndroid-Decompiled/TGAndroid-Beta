package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class db7 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final FrameLayout c;
    public final Object d;
    public final Object e;
    public final Object f;

    public db7(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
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
                lb7 lb7Var = (lb7) frameLayout;
                Context context = (Context) obj3;
                qb7 qb7Var = (qb7) obj2;
                qb7 qb7Var2 = (qb7) obj;
                rb7 rb7Var = lb7Var.d0;
                ta7 ta7Var = rb7Var.d;
                if (!z) {
                    new m41(rb7Var, rb7Var.G).Q(2131624214, 36, bm.Q2(kh6.M0(2131750536, null), -1, 0, new bb7(lb7Var, context, (byte) 0), null)).j();
                    return;
                }
                boolean z2 = ta7Var.k;
                ta7Var.k = !z2;
                rb7Var.y = false;
                if (z2) {
                    ta7Var.l = false;
                    if (qb7Var != null) {
                        qb7Var.a(false, true);
                    }
                }
                qb7Var2.a(ta7Var.k, true);
                lb7Var.i();
                lb7Var.l(true);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                wz5 wz5Var = (wz5) obj;
                goa goaVar = ((k29) frameLayout).a;
                if (!z) {
                    i5b i5bVar = goaVar.e;
                    int i = tL_starGiftCollection.collection_id;
                    i5bVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(savedStarGift);
                    i5bVar.a(i, arrayList);
                    m41.b0(goaVar.a).R(savedStarGift.gift.getDocument(), bm.V2(kh6.a0(null, null, 2131750347, h3b.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                } else {
                    goaVar.e.k(tL_starGiftCollection.collection_id, savedStarGift);
                    m41.b0(goaVar.a).R(savedStarGift.gift.getDocument(), bm.V2(kh6.a0(null, null, 2131749988, h3b.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                }
                wz5Var.v();
                goaVar.r();
                return;
        }
    }
}
