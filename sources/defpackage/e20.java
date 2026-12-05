package defpackage;

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class e20 implements Runnable {
    public final byte a;
    public final g30 b;
    public final TLRPC.TL_error c;

    public e20(g30 g30Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = g30Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        FrameLayout frameLayout;
        hvb hvbVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        g30 g30Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) g30Var.b;
                hvbVar = g30Var.H0;
                break;
            case 1:
                frameLayout = (FrameLayout) g30Var.b;
                hvbVar = g30Var.H0;
                break;
            case 2:
                frameLayout = (FrameLayout) g30Var.b;
                hvbVar = g30Var.H0;
                break;
            default:
                frameLayout = (FrameLayout) g30Var.b;
                hvbVar = g30Var.H0;
                break;
        }
        xq8.u(frameLayout, hvbVar, tL_error, false);
    }
}
