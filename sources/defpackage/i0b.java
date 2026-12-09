package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class i0b implements Runnable {
    public final byte a;
    public final k5b b;
    public final TL_stars.TL_starGiftUnique c;

    public i0b(k5b k5bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = k5bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        k5b k5bVar = this.b;
        switch (b) {
            case 0:
                if (k5bVar instanceof al9) {
                    ((al9) k5bVar).t(tL_starGiftUnique);
                    return;
                }
                return;
            default:
                if (k5bVar instanceof al9) {
                    ((al9) k5bVar).t(tL_starGiftUnique);
                    return;
                }
                return;
        }
    }
}
