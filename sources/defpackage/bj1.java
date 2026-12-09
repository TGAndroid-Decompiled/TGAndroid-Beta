package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class bj1 implements glc {
    public final byte a;
    public final fj1 b;

    public bj1(fj1 fj1Var, byte b) {
        this.a = b;
        this.b = fj1Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.WallPaper wallPaper;
        byte b = this.a;
        fj1 fj1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof ozb) {
                    view.setBackgroundColor(nwb.w0(nwb.i5, fj1Var.b));
                    return;
                }
                return;
            default:
                if (view instanceof ozb) {
                    ozb ozbVar = (ozb) view;
                    if (ozbVar.H.a.b) {
                        wallPaper = null;
                    } else {
                        wallPaper = fj1Var.w;
                    }
                    ozbVar.setFallbackWallpaper(wallPaper);
                    return;
                }
                return;
        }
    }
}
