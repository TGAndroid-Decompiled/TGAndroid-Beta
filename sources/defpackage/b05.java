package defpackage;

import android.app.Activity;
import org.telegram.tgnet.tl.TL_fragment;
public final class b05 implements Runnable {
    public final byte a;
    public final Activity b;
    public final TL_fragment.TL_collectibleInfo c;

    public b05(Activity activity, TL_fragment.TL_collectibleInfo tL_collectibleInfo, byte b) {
        this.a = b;
        this.b = activity;
        this.c = tL_collectibleInfo;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                m31.u(this.b, this.c.url);
                return;
            default:
                m31.u(this.b, this.c.url);
                return;
        }
    }
}
