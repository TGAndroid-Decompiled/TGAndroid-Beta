package defpackage;

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class o20 implements Runnable {
    public final byte a;
    public final q30 b;
    public final TLRPC.TL_error c;

    public o20(q30 q30Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = q30Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        FrameLayout frameLayout;
        iwb iwbVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        q30 q30Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) q30Var.b;
                iwbVar = q30Var.H0;
                break;
            case 1:
                frameLayout = (FrameLayout) q30Var.b;
                iwbVar = q30Var.H0;
                break;
            case 2:
                frameLayout = (FrameLayout) q30Var.b;
                iwbVar = q30Var.H0;
                break;
            default:
                frameLayout = (FrameLayout) q30Var.b;
                iwbVar = q30Var.H0;
                break;
        }
        js8.u(frameLayout, iwbVar, tL_error, false);
    }
}
