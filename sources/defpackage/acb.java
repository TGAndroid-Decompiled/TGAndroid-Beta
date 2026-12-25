package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class acb implements View.OnClickListener {
    public final byte a;
    public final mcb b;

    public acb(mcb mcbVar, byte b) {
        this.a = b;
        this.b = mcbVar;
    }

    @Override
    public final void onClick(View view) {
        kcb kcbVar;
        byte b = this.a;
        mcb mcbVar = this.b;
        switch (b) {
            case 0:
                if (mcbVar.T.getAlpha() >= 1.0f) {
                    mcbVar.k0.run();
                    return;
                }
                return;
            case 1:
                if (mcbVar.T.getAlpha() >= 1.0f) {
                    mcbVar.k0.run();
                    return;
                }
                return;
            case 2:
                mcbVar.c((ccb) view);
                return;
            case 3:
                mcbVar.c((ccb) view);
                return;
            default:
                kcb kcbVar2 = (kcb) view;
                if (kcbVar2.n) {
                    Runnable runnable = mcbVar.l0;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                TL_stars.StarGift starGift = kcbVar2.r;
                if (starGift == null) {
                    starGift = null;
                }
                boolean z = true;
                if (starGift != null && !kcbVar2.s) {
                    kcbVar2.a(null, true);
                    mcbVar.e(true);
                    return;
                }
                int i = 0;
                while (true) {
                    kcb[] kcbVarArr = mcbVar.n;
                    if (i < kcbVarArr.length && (kcbVar = kcbVarArr[i]) != view) {
                        if (kcbVar != null) {
                            TL_stars.StarGift starGift2 = kcbVar.r;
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
                mcbVar.j0.a(new ut9(mcbVar, kcbVar2, (byte) 18), Boolean.valueOf(z));
                return;
        }
    }
}
