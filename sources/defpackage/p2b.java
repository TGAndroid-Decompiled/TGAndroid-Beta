package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class p2b implements vd {
    public final byte a;
    public final v4b b;
    public final TL_stars.TL_starGiftUnique c;

    public p2b(v4b v4bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                u11 h = deVar.h(-1, true, true);
                h.d();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                updatestargiftprice.stargift = v4bVar.q1();
                updatestargiftprice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(v4bVar.a).sendRequest(updatestargiftprice, new kw8(v4bVar, h, tL_starGiftUnique, (byte) 18));
                return;
            default:
                Context context = v4bVar.getContext();
                v11.w(context, "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                return;
        }
    }
}
