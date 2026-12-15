package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class e3b implements View.OnClickListener {
    public final byte a;
    public final q3b b;

    public e3b(q3b q3bVar, byte b) {
        this.a = b;
        this.b = q3bVar;
    }

    @Override
    public final void onClick(View view) {
        o3b o3bVar;
        byte b = this.a;
        q3b q3bVar = this.b;
        switch (b) {
            case 0:
                if (q3bVar.Q.getAlpha() >= 1.0f) {
                    q3bVar.h0.run();
                    return;
                }
                return;
            case 1:
                if (q3bVar.Q.getAlpha() >= 1.0f) {
                    q3bVar.h0.run();
                    return;
                }
                return;
            case 2:
                q3bVar.c((g3b) view);
                return;
            case 3:
                q3bVar.c((g3b) view);
                return;
            default:
                o3b o3bVar2 = (o3b) view;
                if (o3bVar2.n) {
                    Runnable runnable = q3bVar.i0;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                TL_stars.StarGift starGift = o3bVar2.r;
                if (starGift == null) {
                    starGift = null;
                }
                boolean z = true;
                if (starGift != null && !o3bVar2.s) {
                    o3bVar2.a(null, true);
                    q3bVar.e(true);
                    return;
                }
                int i = 0;
                while (true) {
                    o3b[] o3bVarArr = q3bVar.n;
                    if (i < o3bVarArr.length && (o3bVar = o3bVarArr[i]) != view) {
                        if (o3bVar != null) {
                            TL_stars.StarGift starGift2 = o3bVar.r;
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
                q3bVar.g0.a(new to9(q3bVar, o3bVar2, (byte) 13), Boolean.valueOf(z));
                return;
        }
    }
}
