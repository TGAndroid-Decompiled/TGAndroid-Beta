package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class hh7 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final FrameLayout c;
    public final Object d;
    public final Object e;
    public final Object f;

    public hh7(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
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
                ph7 ph7Var = (ph7) frameLayout;
                Context context = (Context) obj3;
                uh7 uh7Var = (uh7) obj2;
                uh7 uh7Var2 = (uh7) obj;
                vh7 vh7Var = ph7Var.g0;
                yg7 yg7Var = vh7Var.d;
                if (!z) {
                    new d51(vh7Var, vh7Var.J).Q(2131624227, 36, cm.Q2(on6.M0(2131750537, null), -1, 0, new fh7(ph7Var, context, (byte) 0), null)).j();
                    return;
                }
                boolean z2 = yg7Var.k;
                yg7Var.k = !z2;
                vh7Var.y = false;
                if (z2) {
                    yg7Var.l = false;
                    if (uh7Var != null) {
                        uh7Var.a(false, true);
                    }
                }
                uh7Var2.a(yg7Var.k, true);
                ph7Var.i();
                ph7Var.l(true);
                return;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                y56 y56Var = (y56) obj;
                mxa mxaVar = ((aa9) frameLayout).a;
                if (!z) {
                    qeb qebVar = mxaVar.e;
                    int i = tL_starGiftCollection.collection_id;
                    qebVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(savedStarGift);
                    qebVar.a(i, arrayList);
                    d51.b0(mxaVar.a).R(savedStarGift.gift.getDocument(), cm.V2(on6.a0(null, null, 2131750320, pcb.q1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                } else {
                    mxaVar.e.k(tL_starGiftCollection.collection_id, savedStarGift);
                    d51.b0(mxaVar.a).R(savedStarGift.gift.getDocument(), cm.V2(on6.a0(null, null, 2131749961, pcb.q1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                }
                y56Var.v();
                mxaVar.r();
                return;
        }
    }
}
