package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_updateStarGiftPrice;
public final class hcb implements we {
    public final byte a;
    public final meb b;
    public final TL_stars.TL_starGiftUnique c;

    public hcb(meb mebVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = mebVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                l31 h = efVar.h(-1, true, true);
                h.d();
                TLMethod_payments_updateStarGiftPrice tLMethod_payments_updateStarGiftPrice = new TLMethod_payments_updateStarGiftPrice();
                tLMethod_payments_updateStarGiftPrice.stargift = mebVar.t1();
                tLMethod_payments_updateStarGiftPrice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(mebVar.a).sendRequest(tLMethod_payments_updateStarGiftPrice, new zi8(mebVar, h, tL_starGiftUnique, (byte) 20));
                return;
            default:
                Context context = mebVar.getContext();
                m31.w(context, "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                return;
        }
    }
}
