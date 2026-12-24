package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class o10 implements Runnable {
    public final byte a;
    public final Context b;
    public final h8c c;
    public final TL_stars.StarGift d;

    public o10(Context context, h8c h8cVar, TL_stars.StarGift starGift, byte b) {
        this.a = b;
        this.b = context;
        this.c = h8cVar;
        this.d = starGift;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                v10.X0(this.c, this.b, this.d);
                return;
            default:
                v10.X0(this.c, this.b, this.d);
                return;
        }
    }
}
