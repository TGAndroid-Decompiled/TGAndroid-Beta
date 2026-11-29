package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class sua implements Runnable {
    public final byte a;
    public final wza b;
    public final TL_stars.TL_starGiftUnique c;

    public sua(wza wzaVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = wzaVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                if (wzaVar instanceof yf9) {
                    ((yf9) wzaVar).q(tL_starGiftUnique);
                    return;
                }
                return;
            default:
                if (wzaVar instanceof yf9) {
                    ((yf9) wzaVar).q(tL_starGiftUnique);
                    return;
                }
                return;
        }
    }
}
