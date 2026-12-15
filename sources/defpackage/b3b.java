package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class b3b implements View.OnClickListener {
    public final byte a;
    public final n3b b;

    public b3b(n3b n3bVar, byte b) {
        this.a = b;
        this.b = n3bVar;
    }

    @Override
    public final void onClick(View view) {
        l3b l3bVar;
        byte b = this.a;
        n3b n3bVar = this.b;
        switch (b) {
            case 0:
                if (n3bVar.Q.getAlpha() >= 1.0f) {
                    n3bVar.h0.run();
                    return;
                }
                return;
            case 1:
                if (n3bVar.Q.getAlpha() >= 1.0f) {
                    n3bVar.h0.run();
                    return;
                }
                return;
            case 2:
                n3bVar.c((d3b) view);
                return;
            case 3:
                n3bVar.c((d3b) view);
                return;
            default:
                l3b l3bVar2 = (l3b) view;
                if (l3bVar2.n) {
                    Runnable runnable = n3bVar.i0;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                TL_stars.StarGift starGift = l3bVar2.r;
                if (starGift == null) {
                    starGift = null;
                }
                boolean z = true;
                if (starGift != null && !l3bVar2.s) {
                    l3bVar2.a(null, true);
                    n3bVar.e(true);
                    return;
                }
                int i = 0;
                while (true) {
                    l3b[] l3bVarArr = n3bVar.n;
                    if (i < l3bVarArr.length && (l3bVar = l3bVarArr[i]) != view) {
                        if (l3bVar != null) {
                            TL_stars.StarGift starGift2 = l3bVar.r;
                            if (starGift2 == null) {
                                starGift2 = null;
                            }
                            if (starGift2 != null) {
                                z = false;
                            }
                        }
                        i++;
                    }
                }
                n3bVar.g0.a(new qo9(n3bVar, l3bVar2, (byte) 13), Boolean.valueOf(z));
                return;
        }
    }
}
