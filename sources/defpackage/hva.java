package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class hva implements ed {
    public final byte a;
    public final kxa b;
    public final TL_stars.TL_starGiftUnique c;

    public hva(kxa kxaVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = kxaVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        kxa kxaVar = this.b;
        switch (b) {
            case 0:
                m01 g = hdVar.g(-1, true, true);
                g.d();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                updatestargiftprice.stargift = kxaVar.v1();
                updatestargiftprice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(kxaVar.a).sendRequest(updatestargiftprice, new qp8(kxaVar, g, tL_starGiftUnique, (byte) 16));
                return;
            default:
                Context context = kxaVar.getContext();
                n01.w(context, "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                return;
        }
    }
}
