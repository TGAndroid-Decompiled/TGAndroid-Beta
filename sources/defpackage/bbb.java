package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class bbb implements Runnable {
    public final byte a;
    public final kgb b;
    public final TL_stars.TL_starGiftUnique c;

    public bbb(kgb kgbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = kgbVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        kgb kgbVar = this.b;
        switch (b) {
            case 0:
                if (kgbVar instanceof ju9) {
                    ((ju9) kgbVar).s(tL_starGiftUnique);
                    return;
                }
                return;
            default:
                if (kgbVar instanceof ju9) {
                    ((ju9) kgbVar).s(tL_starGiftUnique);
                    return;
                }
                return;
        }
    }
}
