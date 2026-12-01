package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class pz extends d6 {
    public final TL_stars.StarGift a;
    public final Context b;
    public final vsb c;

    public pz(vsb vsbVar, Context context, TL_stars.StarGift starGift) {
        this.a = starGift;
        this.b = context;
        this.c = vsbVar;
    }

    @Override
    public final void b(int i) {
        Context context = this.b;
        TL_stars.StarGift starGift = this.a;
        if (i != 3 && i != 2) {
            if (i == 4) {
                qz.W0(this.c, context, starGift);
                return;
            }
            return;
        }
        String str = fg7.s1(yfc.t0).N2 + "/auction/" + starGift.auction_slug;
        if (i == 3) {
            gl.g(str);
        } else {
            fja.B0(context, null, str, false, str).show();
        }
    }
}
