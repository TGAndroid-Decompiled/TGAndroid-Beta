package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class f3b implements View.OnClickListener {
    public final byte a;
    public final r3b b;

    public f3b(r3b r3bVar, byte b) {
        this.a = b;
        this.b = r3bVar;
    }

    @Override
    public final void onClick(View view) {
        p3b p3bVar;
        byte b = this.a;
        r3b r3bVar = this.b;
        switch (b) {
            case 0:
                if (r3bVar.Q.getAlpha() >= 1.0f) {
                    r3bVar.h0.run();
                    return;
                }
                return;
            case 1:
                if (r3bVar.Q.getAlpha() >= 1.0f) {
                    r3bVar.h0.run();
                    return;
                }
                return;
            case 2:
                r3bVar.c((h3b) view);
                return;
            case 3:
                r3bVar.c((h3b) view);
                return;
            default:
                p3b p3bVar2 = (p3b) view;
                if (p3bVar2.n) {
                    Runnable runnable = r3bVar.i0;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                TL_stars.StarGift starGift = p3bVar2.r;
                if (starGift == null) {
                    starGift = null;
                }
                boolean z = true;
                if (starGift != null && !p3bVar2.s) {
                    p3bVar2.a(null, true);
                    r3bVar.e(true);
                    return;
                }
                int i = 0;
                while (true) {
                    p3b[] p3bVarArr = r3bVar.n;
                    if (i < p3bVarArr.length && (p3bVar = p3bVarArr[i]) != view) {
                        if (p3bVar != null) {
                            TL_stars.StarGift starGift2 = p3bVar.r;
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
                r3bVar.g0.a(new uo9(r3bVar, p3bVar2, (byte) 13), Boolean.valueOf(z));
                return;
        }
    }
}
