package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class o00 extends d6 {
    public final TL_stars.StarGift a;
    public final Context b;
    public final ayb c;

    public o00(ayb aybVar, Context context, TL_stars.StarGift starGift) {
        this.a = starGift;
        this.b = context;
        this.c = aybVar;
    }

    @Override
    public final void b(int i) {
        Context context = this.b;
        TL_stars.StarGift starGift = this.a;
        if (i != 3 && i != 2) {
            if (i == 4) {
                p00.W0(this.c, context, starGift);
                return;
            }
            return;
        }
        String str = mj7.s1(glc.t0).P2 + "/auction/" + starGift.auction_slug;
        if (i == 3) {
            bm.g(str);
        } else {
            una.B0(context, null, str, false, str).show();
        }
    }
}
