package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class sh1 implements ngc {
    public final byte a;
    public final wh1 b;

    public sh1(wh1 wh1Var, byte b) {
        this.a = b;
        this.b = wh1Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.WallPaper wallPaper;
        byte b = this.a;
        wh1 wh1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof xub) {
                    view.setBackgroundColor(xrb.v0(xrb.i5, wh1Var.b));
                    return;
                }
                return;
            default:
                if (view instanceof xub) {
                    xub xubVar = (xub) view;
                    if (xubVar.H.a.b) {
                        wallPaper = null;
                    } else {
                        wallPaper = wh1Var.w;
                    }
                    xubVar.setFallbackWallpaper(wallPaper);
                    return;
                }
                return;
        }
    }
}
