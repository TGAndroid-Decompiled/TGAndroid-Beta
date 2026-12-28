package defpackage;

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class h30 implements Runnable {
    public final byte a;
    public final j40 b;
    public final TLRPC.TL_error c;

    public h30(j40 j40Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = j40Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        FrameLayout frameLayout;
        wie wieVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        j40 j40Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) j40Var.b;
                wieVar = j40Var.K0;
                break;
            case 1:
                frameLayout = (FrameLayout) j40Var.b;
                wieVar = j40Var.K0;
                break;
            case 2:
                frameLayout = (FrameLayout) j40Var.b;
                wieVar = j40Var.K0;
                break;
            default:
                frameLayout = (FrameLayout) j40Var.b;
                wieVar = j40Var.K0;
                break;
        }
        vs8.v(frameLayout, wieVar, tL_error, false);
    }
}
