package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class oxa implements Runnable {
    public final byte a;
    public final t2b b;
    public final TL_stars.TL_starGiftUnique c;

    public oxa(t2b t2bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = t2bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        t2b t2bVar = this.b;
        switch (b) {
            case 0:
                if (t2bVar instanceof oi9) {
                    ((oi9) t2bVar).q(tL_starGiftUnique);
                    return;
                }
                return;
            default:
                if (t2bVar instanceof oi9) {
                    ((oi9) t2bVar).q(tL_starGiftUnique);
                    return;
                }
                return;
        }
    }
}
