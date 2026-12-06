package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class j0b implements td {
    public final byte a;
    public final m2b b;
    public final TL_stars.TL_starGiftUnique c;

    public j0b(m2b m2bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = m2bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        m2b m2bVar = this.b;
        switch (b) {
            case 0:
                p11 j = wdVar.j(-1, true, true);
                j.d();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                updatestargiftprice.stargift = m2bVar.p1();
                updatestargiftprice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(m2bVar.a).sendRequest(updatestargiftprice, new ju8(m2bVar, j, tL_starGiftUnique, (byte) 17));
                return;
            default:
                Context context = m2bVar.getContext();
                q11.w(context, "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                return;
        }
    }
}
