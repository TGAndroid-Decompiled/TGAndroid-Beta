package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class c00 extends d6 {
    public final TL_stars.StarGift a;
    public final Context b;
    public final rtb c;

    public c00(rtb rtbVar, Context context, TL_stars.StarGift starGift) {
        this.a = starGift;
        this.b = context;
        this.c = rtbVar;
    }

    @Override
    public final void b(int i) {
        Context context = this.b;
        TL_stars.StarGift starGift = this.a;
        if (i != 3 && i != 2) {
            if (i == 4) {
                d00.W0(this.c, context, starGift);
                return;
            }
            return;
        }
        String str = yg7.s1(xgc.t0).N2 + "/auction/" + starGift.auction_slug;
        if (i == 3) {
            ol.g(str);
        } else {
            yja.B0(context, null, str, false, str).show();
        }
    }
}
