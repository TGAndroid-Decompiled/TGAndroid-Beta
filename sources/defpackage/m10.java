package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class m10 implements Runnable {
    public final byte a;
    public final Context b;
    public final krd c;
    public final TL_stars.StarGift d;

    public m10(Context context, krd krdVar, TL_stars.StarGift starGift, byte b) {
        this.a = b;
        this.b = context;
        this.c = krdVar;
        this.d = starGift;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                t10.X0(this.c, this.b, this.d);
                return;
            default:
                t10.X0(this.c, this.b, this.d);
                return;
        }
    }
}
