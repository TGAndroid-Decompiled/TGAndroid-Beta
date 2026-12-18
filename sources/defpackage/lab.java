package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class lab implements wd {
    public final byte a;
    public final pcb b;
    public final TL_stars.TL_starGiftUnique c;

    public lab(pcb pcbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = pcbVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                k21 h = eeVar.h(-1, true, true);
                h.d();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                updatestargiftprice.stargift = pcbVar.r1();
                updatestargiftprice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(pcbVar.a).sendRequest(updatestargiftprice, new nh8(pcbVar, h, tL_starGiftUnique, (byte) 21));
                return;
            default:
                Context context = pcbVar.getContext();
                l21.w(context, "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                return;
        }
    }
}
