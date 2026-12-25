package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class ei7 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final FrameLayout c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ei7(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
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
                mi7 mi7Var = (mi7) frameLayout;
                Context context = (Context) obj3;
                ri7 ri7Var = (ri7) obj2;
                ri7 ri7Var2 = (ri7) obj;
                si7 si7Var = mi7Var.g0;
                uh7 uh7Var = si7Var.d;
                if (!z) {
                    new b61(si7Var, si7Var.J).Q(2131624228, 36, cn.R2(uo6.M0(2131750501, null), -1, 0, new ci7(mi7Var, context, (byte) 0), null)).j();
                    return;
                }
                boolean z2 = uh7Var.k;
                uh7Var.k = !z2;
                si7Var.y = false;
                if (z2) {
                    uh7Var.l = false;
                    if (ri7Var != null) {
                        ri7Var.a(false, true);
                    }
                }
                ri7Var2.a(uh7Var.k, true);
                mi7Var.i();
                mi7Var.l(true);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                d76 d76Var = (d76) obj;
                dya dyaVar = ((pa9) frameLayout).a;
                if (!z) {
                    pfb pfbVar = dyaVar.e;
                    int i = tL_starGiftCollection.collection_id;
                    pfbVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(savedStarGift);
                    pfbVar.a(i, arrayList);
                    b61.b0(dyaVar.a).R(savedStarGift.gift.getDocument(), cn.W2(uo6.a0(null, null, 2131750273, ndb.s1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                } else {
                    dyaVar.e.k(tL_starGiftCollection.collection_id, savedStarGift);
                    b61.b0(dyaVar.a).R(savedStarGift.gift.getDocument(), cn.W2(uo6.a0(null, null, 2131749914, ndb.s1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                }
                d76Var.v();
                dyaVar.r();
                return;
        }
    }
}
