package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class i3b implements View.OnClickListener {
    public final byte a;
    public final u3b b;

    public i3b(u3b u3bVar, byte b) {
        this.a = b;
        this.b = u3bVar;
    }

    @Override
    public final void onClick(View view) {
        s3b s3bVar;
        byte b = this.a;
        u3b u3bVar = this.b;
        switch (b) {
            case 0:
                if (u3bVar.T.getAlpha() >= 1.0f) {
                    u3bVar.k0.run();
                    return;
                }
                return;
            case 1:
                if (u3bVar.T.getAlpha() >= 1.0f) {
                    u3bVar.k0.run();
                    return;
                }
                return;
            case 2:
                u3bVar.c((k3b) view);
                return;
            case 3:
                u3bVar.c((k3b) view);
                return;
            default:
                s3b s3bVar2 = (s3b) view;
                if (s3bVar2.n) {
                    Runnable runnable = u3bVar.l0;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                TL_stars.StarGift starGift = s3bVar2.r;
                if (starGift == null) {
                    starGift = null;
                }
                boolean z = true;
                if (starGift != null && !s3bVar2.s) {
                    s3bVar2.a(null, true);
                    u3bVar.e(true);
                    return;
                }
                int i = 0;
                while (true) {
                    s3b[] s3bVarArr = u3bVar.n;
                    if (i < s3bVarArr.length && (s3bVar = s3bVarArr[i]) != view) {
                        if (s3bVar != null) {
                            TL_stars.StarGift starGift2 = s3bVar.r;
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
                u3bVar.j0.a(new yn9(u3bVar, s3bVar2, (byte) 17), Boolean.valueOf(z));
                return;
        }
    }
}
