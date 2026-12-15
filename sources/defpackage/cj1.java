package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class cj1 implements qmc {
    public final byte a;
    public final gj1 b;

    public cj1(gj1 gj1Var, byte b) {
        this.a = b;
        this.b = gj1Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.WallPaper wallPaper;
        byte b = this.a;
        gj1 gj1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof a1c) {
                    view.setBackgroundColor(vxb.u0(vxb.c5, gj1Var.b));
                    return;
                }
                return;
            default:
                if (view instanceof a1c) {
                    a1c a1cVar = (a1c) view;
                    if (a1cVar.H.a.b) {
                        wallPaper = null;
                    } else {
                        wallPaper = gj1Var.w;
                    }
                    a1cVar.setFallbackWallpaper(wallPaper);
                    return;
                }
                return;
        }
    }
}
