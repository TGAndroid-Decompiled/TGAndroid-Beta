package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class o00 implements Runnable {
    public final byte a;
    public final Context b;
    public final f6c c;
    public final TL_stars.StarGift d;

    public o00(Context context, f6c f6cVar, TL_stars.StarGift starGift, byte b) {
        this.a = b;
        this.b = context;
        this.c = f6cVar;
        this.d = starGift;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                v00.W0(this.c, this.b, this.d);
                return;
            default:
                v00.W0(this.c, this.b, this.d);
                return;
        }
    }
}
