package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class e1b implements vd {
    public final byte a;
    public final h3b b;
    public final TL_stars.TL_starGiftUnique c;

    public e1b(h3b h3bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = h3bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        h3b h3bVar = this.b;
        switch (b) {
            case 0:
                u11 h = deVar.h(-1, true, true);
                h.d();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                updatestargiftprice.stargift = h3bVar.p1();
                updatestargiftprice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(h3bVar.a).sendRequest(updatestargiftprice, new ov8(h3bVar, h, tL_starGiftUnique, (byte) 18));
                return;
            default:
                Context context = h3bVar.getContext();
                v11.w(context, "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                return;
        }
    }
}
