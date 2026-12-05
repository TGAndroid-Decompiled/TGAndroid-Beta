package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ri1 implements fkc {
    public final byte a;
    public final vi1 b;

    public ri1(vi1 vi1Var, byte b) {
        this.a = b;
        this.b = vi1Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.WallPaper wallPaper;
        byte b = this.a;
        vi1 vi1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof nyb) {
                    view.setBackgroundColor(lvb.v0(lvb.i5, vi1Var.b));
                    return;
                }
                return;
            default:
                if (view instanceof nyb) {
                    nyb nybVar = (nyb) view;
                    if (nybVar.H.a.b) {
                        wallPaper = null;
                    } else {
                        wallPaper = vi1Var.w;
                    }
                    nybVar.setFallbackWallpaper(wallPaper);
                    return;
                }
                return;
        }
    }
}
