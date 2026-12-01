package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class o87 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final FrameLayout c;
    public final Object d;
    public final Object e;
    public final Object f;

    public o87(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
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
                w87 w87Var = (w87) frameLayout;
                Context context = (Context) obj3;
                b97 b97Var = (b97) obj2;
                b97 b97Var2 = (b97) obj;
                c97 c97Var = w87Var.d0;
                e87 e87Var = c97Var.d;
                if (!z) {
                    new p31(c97Var, c97Var.G).Q(2131624213, 36, gl.O2(ve6.M0(2131750535, null), -1, 0, new m87(w87Var, context, (byte) 0), null)).j();
                    return;
                }
                boolean z2 = e87Var.k;
                e87Var.k = !z2;
                c97Var.y = false;
                if (z2) {
                    e87Var.l = false;
                    if (b97Var != null) {
                        b97Var.a(false, true);
                    }
                }
                b97Var2.a(e87Var.k, true);
                w87Var.i();
                w87Var.l(true);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                ix5 ix5Var = (ix5) obj;
                bla blaVar = ((sy8) frameLayout).a;
                if (!z) {
                    x1b x1bVar = blaVar.e;
                    int i = tL_starGiftCollection.collection_id;
                    x1bVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(savedStarGift);
                    x1bVar.a(i, arrayList);
                    p31.b0(blaVar.a).R(savedStarGift.gift.getDocument(), gl.T2(ve6.a0(null, null, 2131750346, wza.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                } else {
                    blaVar.e.k(tL_starGiftCollection.collection_id, savedStarGift);
                    p31.b0(blaVar.a).R(savedStarGift.gift.getDocument(), gl.T2(ve6.a0(null, null, 2131749987, wza.o1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                }
                ix5Var.v();
                blaVar.o();
                return;
        }
    }
}
