package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class nya implements md {
    public final byte a;
    public final q0b b;
    public final TL_stars.TL_starGiftUnique c;

    public nya(q0b q0bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = q0bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                j11 g = pdVar.g(-1, true, true);
                g.d();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                updatestargiftprice.stargift = q0bVar.p1();
                updatestargiftprice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(q0bVar.a).sendRequest(updatestargiftprice, new ts8(q0bVar, g, tL_starGiftUnique, (byte) 16));
                return;
            default:
                Context context = q0bVar.getContext();
                k11.w(context, "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                return;
        }
    }
}
