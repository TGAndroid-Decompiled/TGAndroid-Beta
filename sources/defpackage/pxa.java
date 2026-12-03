package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class pxa implements Runnable {
    public final byte a;
    public final u2b b;
    public final TL_stars.TL_starGiftUnique c;

    public pxa(u2b u2bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = u2bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        u2b u2bVar = this.b;
        switch (b) {
            case 0:
                if (u2bVar instanceof pi9) {
                    ((pi9) u2bVar).q(tL_starGiftUnique);
                    return;
                }
                return;
            default:
                if (u2bVar instanceof pi9) {
                    ((pi9) u2bVar).q(tL_starGiftUnique);
                    return;
                }
                return;
        }
    }
}
