package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class h00 implements Runnable {
    public final byte a;
    public final Context b;
    public final ewb c;
    public final TL_stars.StarGift d;

    public h00(Context context, ewb ewbVar, TL_stars.StarGift starGift, byte b) {
        this.a = b;
        this.b = context;
        this.c = ewbVar;
        this.d = starGift;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                o00.W0(this.c, this.b, this.d);
                return;
            default:
                o00.W0(this.c, this.b, this.d);
                return;
        }
    }
}
