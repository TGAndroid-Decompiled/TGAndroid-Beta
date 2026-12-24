package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class b5b implements View.OnClickListener {
    public final byte a;
    public final n5b b;

    public b5b(n5b n5bVar, byte b) {
        this.a = b;
        this.b = n5bVar;
    }

    @Override
    public final void onClick(View view) {
        l5b l5bVar;
        byte b = this.a;
        n5b n5bVar = this.b;
        switch (b) {
            case 0:
                if (n5bVar.Q.getAlpha() >= 1.0f) {
                    n5bVar.h0.run();
                    return;
                }
                return;
            case 1:
                if (n5bVar.Q.getAlpha() >= 1.0f) {
                    n5bVar.h0.run();
                    return;
                }
                return;
            case 2:
                n5bVar.c((d5b) view);
                return;
            case 3:
                n5bVar.c((d5b) view);
                return;
            default:
                l5b l5bVar2 = (l5b) view;
                if (l5bVar2.n) {
                    Runnable runnable = n5bVar.i0;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                TL_stars.StarGift starGift = l5bVar2.r;
                if (starGift == null) {
                    starGift = null;
                }
                boolean z = true;
                if (starGift != null && !l5bVar2.s) {
                    l5bVar2.a(null, true);
                    n5bVar.e(true);
                    return;
                }
                int i = 0;
                while (true) {
                    l5b[] l5bVarArr = n5bVar.n;
                    if (i < l5bVarArr.length && (l5bVar = l5bVarArr[i]) != view) {
                        if (l5bVar != null) {
                            TL_stars.StarGift starGift2 = l5bVar.r;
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
                n5bVar.g0.a(new co9(n5bVar, l5bVar2, (byte) 18), Boolean.valueOf(z));
                return;
        }
    }
}
