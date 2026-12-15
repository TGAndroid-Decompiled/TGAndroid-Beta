package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class q1b implements Runnable {
    public final byte a;
    public final w6b b;
    public final TL_stars.TL_starGiftUnique c;

    public q1b(w6b w6bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = w6bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        w6b w6bVar = this.b;
        switch (b) {
            case 0:
                if (w6bVar instanceof yl9) {
                    ((yl9) w6bVar).s(tL_starGiftUnique);
                    return;
                }
                return;
            default:
                if (w6bVar instanceof yl9) {
                    ((yl9) w6bVar).s(tL_starGiftUnique);
                    return;
                }
                return;
        }
    }
}
