package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class swa implements Runnable {
    public final byte a;
    public final x1b b;
    public final TL_stars.TL_starGiftUnique c;

    public swa(x1b x1bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = x1bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        x1b x1bVar = this.b;
        switch (b) {
            case 0:
                if (x1bVar instanceof wh9) {
                    ((wh9) x1bVar).q(tL_starGiftUnique);
                    return;
                }
                return;
            default:
                if (x1bVar instanceof wh9) {
                    ((wh9) x1bVar).q(tL_starGiftUnique);
                    return;
                }
                return;
        }
    }
}
