package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class n77 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final FrameLayout c;
    public final Object d;
    public final Object e;
    public final Object f;

    public n77(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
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
                v77 v77Var = (v77) frameLayout;
                Context context = (Context) obj3;
                a87 a87Var = (a87) obj2;
                a87 a87Var2 = (a87) obj;
                b87 b87Var = v77Var.d0;
                e77 e77Var = b87Var.d;
                if (!z) {
                    new e31(b87Var, b87Var.G).Q(2131624213, 36, hl.O2(xd6.M0(2131750535, null), -1, 0, new l77(v77Var, context, (byte) 0), null)).j();
                    return;
                }
                boolean z2 = e77Var.k;
                e77Var.k = !z2;
                b87Var.y = false;
                if (z2) {
                    e77Var.l = false;
                    if (a87Var != null) {
                        a87Var.a(false, true);
                    }
                }
                a87Var2.a(e77Var.k, true);
                v77Var.i();
                v77Var.l(true);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                jw5 jw5Var = (jw5) obj;
                wja wjaVar = ((px8) frameLayout).a;
                if (!z) {
                    t0b t0bVar = wjaVar.e;
                    int i = tL_starGiftCollection.collection_id;
                    t0bVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(savedStarGift);
                    t0bVar.a(i, arrayList);
                    e31.b0(wjaVar.a).R(savedStarGift.gift.getDocument(), hl.T2(xd6.a0(null, null, 2131750346, sya.u1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                } else {
                    wjaVar.e.k(tL_starGiftCollection.collection_id, savedStarGift);
                    e31.b0(wjaVar.a).R(savedStarGift.gift.getDocument(), hl.T2(xd6.a0(null, null, 2131749987, sya.u1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                }
                jw5Var.v();
                wjaVar.o();
                return;
        }
    }
}
