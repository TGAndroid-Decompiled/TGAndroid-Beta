package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class j00 implements Runnable {
    public final byte a;
    public final Context b;
    public final k0c c;
    public final TL_stars.StarGift d;

    public j00(Context context, k0c k0cVar, TL_stars.StarGift starGift, byte b) {
        this.a = b;
        this.b = context;
        this.c = k0cVar;
        this.d = starGift;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                q00.X0(this.c, this.b, this.d);
                return;
            default:
                q00.X0(this.c, this.b, this.d);
                return;
        }
    }
}
