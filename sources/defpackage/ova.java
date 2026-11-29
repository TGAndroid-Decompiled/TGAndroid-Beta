package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class ova implements fe {
    public final byte a;
    public final sxa b;
    public final TL_stars.TL_starGiftUnique c;

    public ova(sxa sxaVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = sxaVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        sxa sxaVar = this.b;
        switch (b) {
            case 0:
                l11 g = ieVar.g(-1, true, true);
                g.d();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                updatestargiftprice.stargift = sxaVar.v1();
                updatestargiftprice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(sxaVar.a).sendRequest(updatestargiftprice, new dq8(sxaVar, g, tL_starGiftUnique, (byte) 15));
                return;
            default:
                Context context = sxaVar.getContext();
                m11.w(context, "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                return;
        }
    }
}
