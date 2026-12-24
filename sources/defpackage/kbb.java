package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class kbb implements Runnable {
    public final byte a;
    public final qgb b;
    public final TL_stars.TL_starGiftUnique c;

    public kbb(qgb qgbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = qgbVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        qgb qgbVar = this.b;
        switch (b) {
            case 0:
                if (qgbVar instanceof pu9) {
                    ((pu9) qgbVar).s(tL_starGiftUnique);
                    return;
                }
                return;
            default:
                if (qgbVar instanceof pu9) {
                    ((pu9) qgbVar).s(tL_starGiftUnique);
                    return;
                }
                return;
        }
    }
}
