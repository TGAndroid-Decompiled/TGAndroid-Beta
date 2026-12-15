package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class s1b implements Runnable {
    public final byte a;
    public final y6b b;
    public final TL_stars.TL_starGiftUnique c;

    public s1b(y6b y6bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = y6bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        y6b y6bVar = this.b;
        switch (b) {
            case 0:
                if (y6bVar instanceof am9) {
                    ((am9) y6bVar).s(tL_starGiftUnique);
                    return;
                }
                return;
            default:
                if (y6bVar instanceof am9) {
                    ((am9) y6bVar).s(tL_starGiftUnique);
                    return;
                }
                return;
        }
    }
}
