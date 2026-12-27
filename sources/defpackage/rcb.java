package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class rcb implements View.OnClickListener {
    public final byte a;
    public final fdb b;

    public rcb(fdb fdbVar, byte b) {
        this.a = b;
        this.b = fdbVar;
    }

    @Override
    public final void onClick(View view) {
        ddb ddbVar;
        byte b = this.a;
        fdb fdbVar = this.b;
        switch (b) {
            case 0:
                if (fdbVar.T.getAlpha() >= 1.0f) {
                    fdbVar.k0.run();
                    return;
                }
                return;
            case 1:
                if (fdbVar.T.getAlpha() >= 1.0f) {
                    fdbVar.k0.run();
                    return;
                }
                return;
            case 2:
                fdbVar.c((ucb) view);
                return;
            case 3:
                fdbVar.c((ucb) view);
                return;
            default:
                ddb ddbVar2 = (ddb) view;
                if (ddbVar2.n) {
                    Runnable runnable = fdbVar.l0;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                TL_stars.StarGift starGift = ddbVar2.r;
                if (starGift == null) {
                    starGift = null;
                }
                boolean z = true;
                if (starGift != null && !ddbVar2.s) {
                    ddbVar2.a(null, true);
                    fdbVar.e(true);
                    return;
                }
                int i = 0;
                while (true) {
                    ddb[] ddbVarArr = fdbVar.n;
                    if (i < ddbVarArr.length && (ddbVar = ddbVarArr[i]) != view) {
                        if (ddbVar != null) {
                            TL_stars.StarGift starGift2 = ddbVar.r;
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
                fdbVar.j0.a(new pu9(fdbVar, ddbVar2, (byte) 18), Boolean.valueOf(z));
                return;
        }
    }
}
