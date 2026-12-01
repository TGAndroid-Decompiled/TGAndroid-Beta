package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ei1 implements vhc {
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
                if (view instanceof ewb) {
                    view.setBackgroundColor(etb.v0(etb.i5, ii1Var.b));
                    return;
                }
                return;
            default:
                if (view instanceof ewb) {
                    ewb ewbVar = (ewb) view;
                    if (ewbVar.H.a.b) {
                        wallPaper = null;
                    } else {
                        wallPaper = ii1Var.w;
                    }
                    ewbVar.setFallbackWallpaper(wallPaper);
                    return;
                }
                return;
        }
    }
}
