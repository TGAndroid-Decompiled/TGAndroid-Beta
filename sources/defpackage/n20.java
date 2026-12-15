package defpackage;

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class n20 implements Runnable {
    public final byte a;
    public final p30 b;
    public final TLRPC.TL_error c;

    public n20(p30 p30Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = p30Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        FrameLayout frameLayout;
        ayb aybVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) p30Var.b;
                aybVar = p30Var.H0;
                break;
            case 1:
                frameLayout = (FrameLayout) p30Var.b;
                aybVar = p30Var.H0;
                break;
            case 2:
                frameLayout = (FrameLayout) p30Var.b;
                aybVar = p30Var.H0;
                break;
            default:
                frameLayout = (FrameLayout) p30Var.b;
                aybVar = p30Var.H0;
                break;
        }
        dt8.v(frameLayout, aybVar, tL_error, false);
    }
}
