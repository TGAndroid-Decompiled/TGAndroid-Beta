package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class a0b implements nd {
    public final byte a;
    public final d2b b;
    public final TL_stars.TL_starGiftUnique c;

    public a0b(d2b d2bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = d2bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        d2b d2bVar = this.b;
        switch (b) {
            case 0:
                k11 g = qdVar.g(-1, true, true);
                g.d();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                updatestargiftprice.stargift = d2bVar.p1();
                updatestargiftprice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(d2bVar.a).sendRequest(updatestargiftprice, new du8(d2bVar, g, tL_starGiftUnique, (byte) 17));
                return;
            default:
                Context context = d2bVar.getContext();
                l11.w(context, "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                return;
        }
    }
}
