package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class p1b implements Runnable {
    public final byte a;
    public final v6b b;
    public final TL_stars.TL_starGiftUnique c;

    public p1b(v6b v6bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = v6bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        v6b v6bVar = this.b;
        switch (b) {
            case 0:
                if (v6bVar instanceof xl9) {
                    ((xl9) v6bVar).s(tL_starGiftUnique);
                    return;
                }
                return;
            default:
                if (v6bVar instanceof xl9) {
                    ((xl9) v6bVar).s(tL_starGiftUnique);
                    return;
                }
                return;
        }
    }
}
