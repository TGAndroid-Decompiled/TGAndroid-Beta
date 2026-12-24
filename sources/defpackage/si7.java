package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class si7 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final FrameLayout c;
    public final Object d;
    public final Object e;
    public final Object f;

    public si7(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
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
                aj7 aj7Var = (aj7) frameLayout;
                Context context = (Context) obj3;
                fj7 fj7Var = (fj7) obj2;
                fj7 fj7Var2 = (fj7) obj;
                gj7 gj7Var = aj7Var.g0;
                ji7 ji7Var = gj7Var.d;
                if (!z) {
                    new d61(gj7Var, gj7Var.J).Q(2131624228, 36, cn.R2(xo6.M0(2131750501, null), -1, 0, new qi7(aj7Var, context, (byte) 0), null)).j();
                    return;
                }
                boolean z2 = ji7Var.k;
                ji7Var.k = !z2;
                gj7Var.y = false;
                if (z2) {
                    ji7Var.l = false;
                    if (fj7Var != null) {
                        fj7Var.a(false, true);
                    }
                }
                fj7Var2.a(ji7Var.k, true);
                aj7Var.i();
                aj7Var.l(true);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                g76 g76Var = (g76) obj;
                dza dzaVar = ((ob9) frameLayout).a;
                if (!z) {
                    ogb ogbVar = dzaVar.e;
                    int i = tL_starGiftCollection.collection_id;
                    ogbVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(savedStarGift);
                    ogbVar.a(i, arrayList);
                    d61.b0(dzaVar.a).R(savedStarGift.gift.getDocument(), cn.W2(xo6.a0(null, null, 2131750274, meb.s1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                } else {
                    dzaVar.e.k(tL_starGiftCollection.collection_id, savedStarGift);
                    d61.b0(dzaVar.a).R(savedStarGift.gift.getDocument(), cn.W2(xo6.a0(null, null, 2131749915, meb.s1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                }
                g76Var.v();
                dzaVar.r();
                return;
        }
    }
}
