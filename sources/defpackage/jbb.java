package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_updateStarGiftPrice;
public final class jbb implements we {
    public final byte a;
    public final ndb b;
    public final TL_stars.TL_starGiftUnique c;

    public jbb(ndb ndbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = ndbVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        ndb ndbVar = this.b;
        switch (b) {
            case 0:
                j31 h = efVar.h(-1, true, true);
                h.d();
                TLMethod_payments_updateStarGiftPrice tLMethod_payments_updateStarGiftPrice = new TLMethod_payments_updateStarGiftPrice();
                tLMethod_payments_updateStarGiftPrice.stargift = ndbVar.t1();
                tLMethod_payments_updateStarGiftPrice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(ndbVar.a).sendRequest(tLMethod_payments_updateStarGiftPrice, new q39(ndbVar, h, tL_starGiftUnique, (byte) 17));
                return;
            default:
                Context context = ndbVar.getContext();
                k31.w(context, "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                return;
        }
    }
}
