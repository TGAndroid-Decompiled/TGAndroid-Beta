package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class pwa implements fd {
    public final byte a;
    public final sya b;
    public final TL_stars.TL_starGiftUnique c;

    public pwa(sya syaVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = syaVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                m01 g = idVar.g(-1, true, true);
                g.d();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                updatestargiftprice.stargift = syaVar.v1();
                updatestargiftprice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(syaVar.a).sendRequest(updatestargiftprice, new yq8(syaVar, g, tL_starGiftUnique, (byte) 16));
                return;
            default:
                Context context = syaVar.getContext();
                n01.w(context, "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                return;
        }
    }
}
