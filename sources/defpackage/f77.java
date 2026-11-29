package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class f77 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final FrameLayout c;
    public final Object d;
    public final Object e;
    public final Object f;

    public f77(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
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
                n77 n77Var = (n77) frameLayout;
                Context context = (Context) obj3;
                s77 s77Var = (s77) obj2;
                s77 s77Var2 = (s77) obj;
                t77 t77Var = n77Var.d0;
                w67 w67Var = t77Var.d;
                if (!z) {
                    new d41(t77Var, t77Var.G).Q(2131624211, 36, hm.N2(nd6.M0(2131750511, null), -1, 0, new d77(n77Var, context, (byte) 0), null)).j();
                    return;
                }
                boolean z2 = w67Var.k;
                w67Var.k = !z2;
                t77Var.y = false;
                if (z2) {
                    w67Var.l = false;
                    if (s77Var != null) {
                        s77Var.a(false, true);
                    }
                }
                s77Var2.a(w67Var.k, true);
                n77Var.i();
                n77Var.l(true);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                bw5 bw5Var = (bw5) obj;
                xia xiaVar = ((qw8) frameLayout).a;
                if (!z) {
                    uza uzaVar = xiaVar.e;
                    int i = tL_starGiftCollection.collection_id;
                    uzaVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(savedStarGift);
                    uzaVar.a(i, arrayList);
                    d41.b0(xiaVar.a).R(savedStarGift.gift.getDocument(), hm.S2(nd6.a0(null, null, 2131750322, sxa.u1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                } else {
                    xiaVar.e.k(tL_starGiftCollection.collection_id, savedStarGift);
                    d41.b0(xiaVar.a).R(savedStarGift.gift.getDocument(), hm.S2(nd6.a0(null, null, 2131749963, sxa.u1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                }
                bw5Var.u();
                xiaVar.o();
                return;
        }
    }
}
