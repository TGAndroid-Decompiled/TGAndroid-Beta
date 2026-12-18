package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class k9b implements Runnable {
    public final byte a;
    public final seb b;
    public final TL_stars.TL_starGiftUnique c;

    public k9b(seb sebVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = sebVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                if (sebVar instanceof ys9) {
                    ((ys9) sebVar).s(tL_starGiftUnique);
                    return;
                }
                return;
            default:
                if (sebVar instanceof ys9) {
                    ((ys9) sebVar).s(tL_starGiftUnique);
                    return;
                }
                return;
        }
    }
}
