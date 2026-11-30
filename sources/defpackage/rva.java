package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class rva implements Runnable {
    public final byte a;
    public final w0b b;
    public final TL_stars.TL_starGiftUnique c;

    public rva(w0b w0bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = w0bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        w0b w0bVar = this.b;
        switch (b) {
            case 0:
                if (w0bVar instanceof vg9) {
                    ((vg9) w0bVar).q(tL_starGiftUnique);
                    return;
                }
                return;
            default:
                if (w0bVar instanceof vg9) {
                    ((vg9) w0bVar).q(tL_starGiftUnique);
                    return;
                }
                return;
        }
    }
}
