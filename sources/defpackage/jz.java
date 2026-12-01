package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class jz implements Runnable {
    public final byte a;
    public final Context b;
    public final ysb c;
    public final TL_stars.StarGift d;

    public jz(Context context, ysb ysbVar, TL_stars.StarGift starGift, byte b) {
        this.a = b;
        this.b = context;
        this.c = ysbVar;
        this.d = starGift;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                qz.W0(this.c, this.b, this.d);
                return;
            default:
                qz.W0(this.c, this.b, this.d);
                return;
        }
    }
}
