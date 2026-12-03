package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class mya implements md {
    public final byte a;
    public final p0b b;
    public final TL_stars.TL_starGiftUnique c;

    public mya(p0b p0bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = p0bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        p0b p0bVar = this.b;
        switch (b) {
            case 0:
                j11 g = pdVar.g(-1, true, true);
                g.d();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                updatestargiftprice.stargift = p0bVar.p1();
                updatestargiftprice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(p0bVar.a).sendRequest(updatestargiftprice, new ss8(p0bVar, g, tL_starGiftUnique, (byte) 16));
                return;
            default:
                Context context = p0bVar.getContext();
                k11.w(context, "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                return;
        }
    }
}
