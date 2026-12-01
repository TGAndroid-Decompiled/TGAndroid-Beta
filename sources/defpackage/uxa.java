package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class uxa implements ed {
    public final byte a;
    public final xza b;
    public final TL_stars.TL_starGiftUnique c;

    public uxa(xza xzaVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = xzaVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        xza xzaVar = this.b;
        switch (b) {
            case 0:
                x01 g = hdVar.g(-1, true, true);
                g.d();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                updatestargiftprice.stargift = xzaVar.p1();
                updatestargiftprice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(xzaVar.a).sendRequest(updatestargiftprice, new es8(xzaVar, g, tL_starGiftUnique, (byte) 16));
                return;
            default:
                Context context = xzaVar.getContext();
                y01.w(context, "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                return;
        }
    }
}
