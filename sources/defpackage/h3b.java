package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class h3b implements View.OnClickListener {
    public final byte a;
    public final t3b b;

    public h3b(t3b t3bVar, byte b) {
        this.a = b;
        this.b = t3bVar;
    }

    @Override
    public final void onClick(View view) {
        r3b r3bVar;
        byte b = this.a;
        t3b t3bVar = this.b;
        switch (b) {
            case 0:
                if (t3bVar.Q.getAlpha() >= 1.0f) {
                    t3bVar.h0.run();
                    return;
                }
                return;
            case 1:
                if (t3bVar.Q.getAlpha() >= 1.0f) {
                    t3bVar.h0.run();
                    return;
                }
                return;
            case 2:
                t3bVar.c((j3b) view);
                return;
            case 3:
                t3bVar.c((j3b) view);
                return;
            default:
                r3b r3bVar2 = (r3b) view;
                if (r3bVar2.n) {
                    Runnable runnable = t3bVar.i0;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                TL_stars.StarGift starGift = r3bVar2.r;
                if (starGift == null) {
                    starGift = null;
                }
                boolean z = true;
                if (starGift != null && !r3bVar2.s) {
                    r3bVar2.a(null, true);
                    t3bVar.e(true);
                    return;
                }
                int i = 0;
                while (true) {
                    r3b[] r3bVarArr = t3bVar.n;
                    if (i < r3bVarArr.length && (r3bVar = r3bVarArr[i]) != view) {
                        if (r3bVar != null) {
                            TL_stars.StarGift starGift2 = r3bVar.r;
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
                t3bVar.g0.a(new wo9(t3bVar, r3bVar2, (byte) 13), Boolean.valueOf(z));
                return;
        }
    }
}
