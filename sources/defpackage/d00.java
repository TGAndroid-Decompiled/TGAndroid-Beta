package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class d00 extends d6 {
    public final TL_stars.StarGift a;
    public final Context b;
    public final hvb c;

    public d00(hvb hvbVar, Context context, TL_stars.StarGift starGift) {
        this.a = starGift;
        this.b = context;
        this.c = hvbVar;
    }

    @Override
    public final void b(int i) {
        Context context = this.b;
        TL_stars.StarGift starGift = this.a;
        if (i != 3 && i != 2) {
            if (i == 4) {
                e00.W0(this.c, context, starGift);
                return;
            }
            return;
        }
        String str = kh7.s1(nic.t0).P2 + "/auction/" + starGift.auction_slug;
        if (i == 3) {
            pl.g(str);
        } else {
            fla.B0(context, null, str, false, str).show();
        }
    }
}
