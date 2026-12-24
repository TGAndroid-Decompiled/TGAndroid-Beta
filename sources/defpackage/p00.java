package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class p00 extends d6 {
    public final TL_stars.StarGift a;
    public final Context b;
    public final k0c c;

    public p00(k0c k0cVar, Context context, TL_stars.StarGift starGift) {
        this.a = starGift;
        this.b = context;
        this.c = k0cVar;
    }

    @Override
    public final void b(int i) {
        Context context = this.b;
        TL_stars.StarGift starGift = this.a;
        if (i != 3 && i != 2) {
            if (i == 4) {
                q00.X0(this.c, context, starGift);
                return;
            }
            return;
        }
        String str = pk7.u1(znc.t0).P2 + "/auction/" + starGift.auction_slug;
        if (i == 3) {
            bm.g(str);
        } else {
            tpa.C0(context, null, str, false, str).show();
        }
    }
}
