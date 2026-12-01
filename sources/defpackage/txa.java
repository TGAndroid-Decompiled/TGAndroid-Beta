package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class txa implements ed {
    public final byte a;
    public final wza b;
    public final TL_stars.TL_starGiftUnique c;

    public txa(wza wzaVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = wzaVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                x01 g = hdVar.g(-1, true, true);
                g.d();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                updatestargiftprice.stargift = wzaVar.p1();
                updatestargiftprice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(wzaVar.a).sendRequest(updatestargiftprice, new cs8(wzaVar, g, tL_starGiftUnique, (byte) 16));
                return;
            default:
                Context context = wzaVar.getContext();
                y01.w(context, "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                return;
        }
    }
}
