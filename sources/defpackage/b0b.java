package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class b0b implements Runnable {
    public final byte a;
    public final g5b b;
    public final TL_stars.TL_starGiftUnique c;

    public b0b(g5b g5bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = g5bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        g5b g5bVar = this.b;
        switch (b) {
            case 0:
                if (g5bVar instanceof sk9) {
                    ((sk9) g5bVar).r(tL_starGiftUnique);
                    return;
                }
                return;
            default:
                if (g5bVar instanceof sk9) {
                    ((sk9) g5bVar).r(tL_starGiftUnique);
                    return;
                }
                return;
        }
    }
}
