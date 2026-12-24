package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class uk1 implements kyc {
    public final byte a;
    public final yk1 b;

    public uk1(yk1 yk1Var, byte b) {
        this.a = b;
        this.b = yk1Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.WallPaper wallPaper;
        byte b = this.a;
        yk1 yk1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof sbc) {
                    view.setBackgroundColor(l8c.u0(l8c.c5, yk1Var.b));
                    return;
                }
                return;
            default:
                if (view instanceof sbc) {
                    sbc sbcVar = (sbc) view;
                    if (sbcVar.K.a.b) {
                        wallPaper = null;
                    } else {
                        wallPaper = yk1Var.w;
                    }
                    sbcVar.setFallbackWallpaper(wallPaper);
                    return;
                }
                return;
        }
    }
}
