package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class s97 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final FrameLayout c;
    public final Object d;
    public final Object e;
    public final Object f;

    public s97(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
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
                aa7 aa7Var = (aa7) frameLayout;
                Context context = (Context) obj3;
                fa7 fa7Var = (fa7) obj2;
                fa7 fa7Var2 = (fa7) obj;
                ga7 ga7Var = aa7Var.d0;
                i97 i97Var = ga7Var.d;
                if (!z) {
                    new c41(ga7Var, ga7Var.G).Q(2131624213, 36, pl.P2(ag6.M0(2131750535, null), -1, 0, new q97(aa7Var, context, (byte) 0), null)).j();
                    return;
                }
                boolean z2 = i97Var.k;
                i97Var.k = !z2;
                ga7Var.y = false;
                if (z2) {
                    i97Var.l = false;
                    if (fa7Var != null) {
                        fa7Var.a(false, true);
                    }
                }
                fa7Var2.a(i97Var.k, true);
                aa7Var.i();
                aa7Var.l(true);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                ny5 ny5Var = (ny5) obj;
                ana anaVar = ((s09) frameLayout).a;
                if (!z) {
                    e4b e4bVar = anaVar.e;
                    int i = tL_starGiftCollection.collection_id;
                    e4bVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(savedStarGift);
                    e4bVar.a(i, arrayList);
                    c41.b0(anaVar.a).R(savedStarGift.gift.getDocument(), pl.U2(ag6.a0(null, null, 2131750346, d2b.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                } else {
                    anaVar.e.k(tL_starGiftCollection.collection_id, savedStarGift);
                    c41.b0(anaVar.a).R(savedStarGift.gift.getDocument(), pl.U2(ag6.a0(null, null, 2131749987, d2b.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                }
                ny5Var.v();
                anaVar.q();
                return;
        }
    }
}
