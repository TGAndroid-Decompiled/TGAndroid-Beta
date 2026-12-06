package defpackage;

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class j20 implements Runnable {
    public final byte a;
    public final l30 b;
    public final TLRPC.TL_error c;

    public j20(l30 l30Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = l30Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        FrameLayout frameLayout;
        nvb nvbVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        l30 l30Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) l30Var.b;
                nvbVar = l30Var.H0;
                break;
            case 1:
                frameLayout = (FrameLayout) l30Var.b;
                nvbVar = l30Var.H0;
                break;
            case 2:
                frameLayout = (FrameLayout) l30Var.b;
                nvbVar = l30Var.H0;
                break;
            default:
                frameLayout = (FrameLayout) l30Var.b;
                nvbVar = l30Var.H0;
                break;
        }
        er8.u(frameLayout, nvbVar, tL_error, false);
    }
}
