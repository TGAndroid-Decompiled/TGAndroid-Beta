package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class sk1 implements cxc {
    public final byte a;
    public final wk1 b;

    public sk1(wk1 wk1Var, byte b) {
        this.a = b;
        this.b = wk1Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.WallPaper wallPaper;
        byte b = this.a;
        wk1 wk1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof jac) {
                    view.setBackgroundColor(d7c.u0(d7c.c5, wk1Var.b));
                    return;
                }
                return;
            default:
                if (view instanceof jac) {
                    jac jacVar = (jac) view;
                    if (jacVar.K.a.b) {
                        wallPaper = null;
                    } else {
                        wallPaper = wk1Var.w;
                    }
                    jacVar.setFallbackWallpaper(wallPaper);
                    return;
                }
                return;
        }
    }
}
