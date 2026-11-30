package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class l67 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final FrameLayout c;
    public final Object d;
    public final Object e;
    public final Object f;

    public l67(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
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
                t67 t67Var = (t67) frameLayout;
                Context context = (Context) obj3;
                y67 y67Var = (y67) obj2;
                y67 y67Var2 = (y67) obj;
                z67 z67Var = t67Var.d0;
                c67 c67Var = z67Var.d;
                if (!z) {
                    new e31(z67Var, z67Var.G).Q(2131624213, 36, gl.O2(sc6.M0(2131750535, null), -1, 0, new j67(t67Var, context, (byte) 0), null)).j();
                    return;
                }
                boolean z2 = c67Var.k;
                c67Var.k = !z2;
                z67Var.y = false;
                if (z2) {
                    c67Var.l = false;
                    if (y67Var != null) {
                        y67Var.a(false, true);
                    }
                }
                y67Var2.a(c67Var.k, true);
                t67Var.i();
                t67Var.l(true);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                gv5 gv5Var = (gv5) obj;
                pia piaVar = ((gw8) frameLayout).a;
                if (!z) {
                    mza mzaVar = piaVar.e;
                    int i = tL_starGiftCollection.collection_id;
                    mzaVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(savedStarGift);
                    mzaVar.a(i, arrayList);
                    e31.b0(piaVar.a).R(savedStarGift.gift.getDocument(), gl.T2(sc6.a0(null, null, 2131750346, kxa.u1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                } else {
                    piaVar.e.k(tL_starGiftCollection.collection_id, savedStarGift);
                    e31.b0(piaVar.a).R(savedStarGift.gift.getDocument(), gl.T2(sc6.a0(null, null, 2131749987, kxa.u1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                }
                gv5Var.v();
                piaVar.o();
                return;
        }
    }
}
