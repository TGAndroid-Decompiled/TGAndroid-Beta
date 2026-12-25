package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class u10 extends d6 {
    public final TL_stars.StarGift a;
    public final Context b;
    public final z6c c;

    public u10(z6c z6cVar, Context context, TL_stars.StarGift starGift) {
        this.a = starGift;
        this.b = context;
        this.c = z6cVar;
    }

    @Override
    public final void b(int i) {
        Context context = this.b;
        TL_stars.StarGift starGift = this.a;
        if (i != 3 && i != 2) {
            if (i == 4) {
                v10.X0(this.c, context, starGift);
                return;
            }
            return;
        }
        String str = cq7.w1(yuc.w0).S2 + "/auction/" + starGift.auction_slug;
        if (i == 3) {
            cn.g(str);
        } else {
            jwa.C0(context, null, str, false, str).show();
        }
    }
}
