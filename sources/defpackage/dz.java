package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class dz extends d6 {
    public final TL_stars.StarGift a;
    public final Context b;
    public final trb c;

    public dz(trb trbVar, Context context, TL_stars.StarGift starGift) {
        this.a = starGift;
        this.b = context;
        this.c = trbVar;
    }

    @Override
    public final void b(int i) {
        Context context = this.b;
        TL_stars.StarGift starGift = this.a;
        if (i != 3 && i != 2) {
            if (i == 4) {
                ez.c1(this.c, context, starGift);
                return;
            }
            return;
        }
        String str = ef7.s1(wec.t0).N2 + "/auction/" + starGift.auction_slug;
        if (i == 3) {
            hl.g(str);
        } else {
            dia.H0(context, null, str, false, str).show();
        }
    }
}
