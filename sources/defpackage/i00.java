package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class i00 extends d6 {
    public final TL_stars.StarGift a;
    public final Context b;
    public final nvb c;

    public i00(nvb nvbVar, Context context, TL_stars.StarGift starGift) {
        this.a = starGift;
        this.b = context;
        this.c = nvbVar;
    }

    @Override
    public final void b(int i) {
        Context context = this.b;
        TL_stars.StarGift starGift = this.a;
        if (i != 3 && i != 2) {
            if (i == 4) {
                j00.W0(this.c, context, starGift);
                return;
            }
            return;
        }
        String str = qh7.s1(uic.t0).P2 + "/auction/" + starGift.auction_slug;
        if (i == 3) {
            ul.g(str);
        } else {
            qla.B0(context, null, str, false, str).show();
        }
    }
}
