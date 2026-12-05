package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class dza implements Runnable {
    public final byte a;
    public final g4b b;
    public final TL_stars.TL_starGiftUnique c;

    public dza(g4b g4bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = g4bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        g4b g4bVar = this.b;
        switch (b) {
            case 0:
                if (g4bVar instanceof vj9) {
                    ((vj9) g4bVar).q(tL_starGiftUnique);
                    return;
                }
                return;
            default:
                if (g4bVar instanceof vj9) {
                    ((vj9) g4bVar).q(tL_starGiftUnique);
                    return;
                }
                return;
        }
    }
}
