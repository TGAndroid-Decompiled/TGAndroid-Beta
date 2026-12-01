package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ei1 implements phc {
    public final byte a;
    public final ii1 b;

    public ei1(ii1 ii1Var, byte b) {
        this.a = b;
        this.b = ii1Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.WallPaper wallPaper;
        byte b = this.a;
        ii1 ii1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof zvb) {
                    view.setBackgroundColor(zsb.v0(zsb.i5, ii1Var.b));
                    return;
                }
                return;
            default:
                if (view instanceof zvb) {
                    zvb zvbVar = (zvb) view;
                    if (zvbVar.H.a.b) {
                        wallPaper = null;
                    } else {
                        wallPaper = ii1Var.w;
                    }
                    zvbVar.setFallbackWallpaper(wallPaper);
                    return;
                }
                return;
        }
    }
}
