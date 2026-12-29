package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;
public final class r2b implements re {
    public final byte a;
    public final v4b b;
    public final TL_stars.TL_starGiftUnique c;

    public r2b(v4b v4bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                e21 h = zeVar.h(-1, true, true);
                h.d();
                ?? tLMethod = new TLMethod();
                tLMethod.stargift = v4bVar.t1();
                tLMethod.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(v4bVar.a).sendRequest(tLMethod, new pc8(v4bVar, h, tL_starGiftUnique, (byte) 19));
                return;
            default:
                Context context = v4bVar.getContext();
                f21.w(context, "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                return;
        }
    }
}
