package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class qi1 implements rfc {
    public final byte a;
    public final ui1 b;

    public qi1(ui1 ui1Var, byte b) {
        this.a = b;
        this.b = ui1Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.WallPaper wallPaper;
        byte b = this.a;
        ui1 ui1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof cub) {
                    view.setBackgroundColor(brb.v0(brb.i5, ui1Var.b));
                    return;
                }
                return;
            default:
                if (view instanceof cub) {
                    cub cubVar = (cub) view;
                    if (cubVar.H.a.b) {
                        wallPaper = null;
                    } else {
                        wallPaper = ui1Var.w;
                    }
                    cubVar.setFallbackWallpaper(wallPaper);
                    return;
                }
                return;
        }
    }
}
