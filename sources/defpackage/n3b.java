package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class n3b implements Runnable {
    public final byte a;
    public final s8b b;
    public final TL_stars.TL_starGiftUnique c;

    public n3b(s8b s8bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = s8bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        s8b s8bVar = this.b;
        switch (b) {
            case 0:
                if (s8bVar instanceof wn9) {
                    ((wn9) s8bVar).s(tL_starGiftUnique);
                    return;
                }
                return;
            default:
                if (s8bVar instanceof wn9) {
                    ((wn9) s8bVar).s(tL_starGiftUnique);
                    return;
                }
                return;
        }
    }
}
