package defpackage;

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class q10 implements Runnable {
    public final byte a;
    public final s20 b;
    public final TLRPC.TL_error c;

    public q10(s20 s20Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = s20Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        FrameLayout frameLayout;
        vsb vsbVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        s20 s20Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) s20Var.b;
                vsbVar = s20Var.H0;
                break;
            case 1:
                frameLayout = (FrameLayout) s20Var.b;
                vsbVar = s20Var.H0;
                break;
            case 2:
                frameLayout = (FrameLayout) s20Var.b;
                vsbVar = s20Var.H0;
                break;
            default:
                frameLayout = (FrameLayout) s20Var.b;
                vsbVar = s20Var.H0;
                break;
        }
        vo8.u(frameLayout, vsbVar, tL_error, false);
    }
}
