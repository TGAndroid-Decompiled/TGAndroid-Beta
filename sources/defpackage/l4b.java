package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_updateStarGiftPrice;
public final class l4b implements vd {
    public final byte a;
    public final o6b b;
    public final TL_stars.TL_starGiftUnique c;

    public l4b(o6b o6bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = o6bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        o6b o6bVar = this.b;
        switch (b) {
            case 0:
                r11 h = deVar.h(-1, true, true);
                h.d();
                TLMethod_payments_updateStarGiftPrice tLMethod_payments_updateStarGiftPrice = new TLMethod_payments_updateStarGiftPrice();
                tLMethod_payments_updateStarGiftPrice.stargift = o6bVar.t1();
                tLMethod_payments_updateStarGiftPrice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(o6bVar.a).sendRequest(tLMethod_payments_updateStarGiftPrice, new lc8(o6bVar, h, tL_starGiftUnique, (byte) 20));
                return;
            default:
                Context context = o6bVar.getContext();
                s11.w(context, "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                return;
        }
    }
}
