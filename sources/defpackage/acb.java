package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;
public final class acb implements ve {
    public final byte a;
    public final geb b;
    public final TL_stars.TL_starGiftUnique c;

    public acb(geb gebVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = gebVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        geb gebVar = this.b;
        switch (b) {
            case 0:
                f31 h = dfVar.h(-1, true, true);
                h.d();
                ?? tLMethod = new TLMethod();
                tLMethod.stargift = gebVar.t1();
                tLMethod.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(gebVar.a).sendRequest(tLMethod, new ui8(gebVar, h, tL_starGiftUnique, (byte) 19));
                return;
            default:
                Context context = gebVar.getContext();
                g31.w(context, "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                return;
        }
    }
}
