package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class bbb implements View.OnClickListener {
    public final byte a;
    public final obb b;

    public bbb(obb obbVar, byte b) {
        this.a = b;
        this.b = obbVar;
    }

    @Override
    public final void onClick(View view) {
        mbb mbbVar;
        byte b = this.a;
        obb obbVar = this.b;
        switch (b) {
            case 0:
                if (obbVar.T.getAlpha() >= 1.0f) {
                    obbVar.k0.run();
                    return;
                }
                return;
            case 1:
                if (obbVar.T.getAlpha() >= 1.0f) {
                    obbVar.k0.run();
                    return;
                }
                return;
            case 2:
                obbVar.c((dbb) view);
                return;
            case 3:
                obbVar.c((dbb) view);
                return;
            default:
                mbb mbbVar2 = (mbb) view;
                if (mbbVar2.n) {
                    Runnable runnable = obbVar.l0;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                TL_stars.StarGift starGift = mbbVar2.r;
                if (starGift == null) {
                    starGift = null;
                }
                boolean z = true;
                if (starGift != null && !mbbVar2.s) {
                    mbbVar2.a(null, true);
                    obbVar.e(true);
                    return;
                }
                int i = 0;
                while (true) {
                    mbb[] mbbVarArr = obbVar.n;
                    if (i < mbbVarArr.length && (mbbVar = mbbVarArr[i]) != view) {
                        if (mbbVar != null) {
                            TL_stars.StarGift starGift2 = mbbVar.r;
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
                obbVar.j0.a(new tv9(obbVar, mbbVar2, (byte) 13), Boolean.valueOf(z));
                return;
        }
    }
}
