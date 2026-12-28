package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class d10 extends c6 {
    public final TL_stars.StarGift a;
    public final Context b;
    public final wie c;

    public d10(wie wieVar, Context context, TL_stars.StarGift starGift) {
        this.a = starGift;
        this.b = context;
        this.c = wieVar;
    }

    @Override
    public final void b(int i) {
        Context context = this.b;
        TL_stars.StarGift starGift = this.a;
        if (i != 3 && i != 2) {
            if (i == 4) {
                e10.X0(this.c, context, starGift);
                return;
            }
            return;
        }
        String str = gj7.w1(b6f.w0).S2 + "/auction/" + starGift.auction_slug;
        if (i == 3) {
            nm.g(str);
        } else {
            rma.C0(context, null, str, false, str).show();
        }
    }
}
