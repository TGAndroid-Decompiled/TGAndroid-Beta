package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ok1 implements qhe {
    public final byte a;
    public final sk1 b;

    public ok1(sk1 sk1Var, byte b) {
        this.a = b;
        this.b = sk1Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.WallPaper wallPaper;
        byte b = this.a;
        sk1 sk1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof wud) {
                    view.setBackgroundColor(ord.u0(ord.c5, sk1Var.b));
                    return;
                }
                return;
            default:
                if (view instanceof wud) {
                    wud wudVar = (wud) view;
                    if (wudVar.K.a.b) {
                        wallPaper = null;
                    } else {
                        wallPaper = sk1Var.w;
                    }
                    wudVar.setFallbackWallpaper(wallPaper);
                    return;
                }
                return;
        }
    }
}
