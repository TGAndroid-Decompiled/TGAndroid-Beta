package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class jua implements Runnable {
    public final byte a;
    public final oza b;
    public final TL_stars.TL_starGiftUnique c;

    public jua(oza ozaVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = ozaVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        oza ozaVar = this.b;
        switch (b) {
            case 0:
                if (ozaVar instanceof of9) {
                    ((of9) ozaVar).q(tL_starGiftUnique);
                    return;
                }
                return;
            default:
                if (ozaVar instanceof of9) {
                    ((of9) ozaVar).q(tL_starGiftUnique);
                    return;
                }
                return;
        }
    }
}
