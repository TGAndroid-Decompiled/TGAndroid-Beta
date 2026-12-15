package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class n2b implements vd {
    public final byte a;
    public final t4b b;
    public final TL_stars.TL_starGiftUnique c;

    public n2b(t4b t4bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = t4bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                u11 h = deVar.h(-1, true, true);
                h.d();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                updatestargiftprice.stargift = t4bVar.q1();
                updatestargiftprice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(t4bVar.a).sendRequest(updatestargiftprice, new iw8(t4bVar, h, tL_starGiftUnique, (byte) 18));
                return;
            default:
                Context context = t4bVar.getContext();
                v11.w(context, "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                return;
        }
    }
}
