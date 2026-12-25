package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class lab implements Runnable {
    public final byte a;
    public final rfb b;
    public final TL_stars.TL_starGiftUnique c;

    public lab(rfb rfbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = rfbVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        rfb rfbVar = this.b;
        switch (b) {
            case 0:
                if (rfbVar instanceof ot9) {
                    ((ot9) rfbVar).s(tL_starGiftUnique);
                    return;
                }
                return;
            default:
                if (rfbVar instanceof ot9) {
                    ((ot9) rfbVar).s(tL_starGiftUnique);
                    return;
                }
                return;
        }
    }
}
