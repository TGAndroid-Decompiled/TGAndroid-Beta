package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class i00 implements Runnable {
    public final byte a;
    public final Context b;
    public final iwb c;
    public final TL_stars.StarGift d;

    public i00(Context context, iwb iwbVar, TL_stars.StarGift starGift, byte b) {
        this.a = b;
        this.b = context;
        this.c = iwbVar;
        this.d = starGift;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                p00.W0(this.c, this.b, this.d);
                return;
            default:
                p00.W0(this.c, this.b, this.d);
                return;
        }
    }
}
