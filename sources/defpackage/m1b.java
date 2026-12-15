package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class m1b implements Runnable {
    public final byte a;
    public final s6b b;
    public final TL_stars.TL_starGiftUnique c;

    public m1b(s6b s6bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = s6bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        s6b s6bVar = this.b;
        switch (b) {
            case 0:
                if (s6bVar instanceof ul9) {
                    ((ul9) s6bVar).s(tL_starGiftUnique);
                    return;
                }
                return;
            default:
                if (s6bVar instanceof ul9) {
                    ((ul9) s6bVar).s(tL_starGiftUnique);
                    return;
                }
                return;
        }
    }
}
