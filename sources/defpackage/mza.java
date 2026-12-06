package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class mza implements Runnable {
    public final byte a;
    public final p4b b;
    public final TL_stars.TL_starGiftUnique c;

    public mza(p4b p4bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = p4bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                if (p4bVar instanceof gk9) {
                    ((gk9) p4bVar).q(tL_starGiftUnique);
                    return;
                }
                return;
            default:
                if (p4bVar instanceof gk9) {
                    ((gk9) p4bVar).q(tL_starGiftUnique);
                    return;
                }
                return;
        }
    }
}
