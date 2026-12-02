package defpackage;

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class d20 implements Runnable {
    public final byte a;
    public final f30 b;
    public final TLRPC.TL_error c;

    public d20(f30 f30Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = f30Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        FrameLayout frameLayout;
        stb stbVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        f30 f30Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) f30Var.b;
                stbVar = f30Var.H0;
                break;
            case 1:
                frameLayout = (FrameLayout) f30Var.b;
                stbVar = f30Var.H0;
                break;
            case 2:
                frameLayout = (FrameLayout) f30Var.b;
                stbVar = f30Var.H0;
                break;
            default:
                frameLayout = (FrameLayout) f30Var.b;
                stbVar = f30Var.H0;
                break;
        }
        op8.u(frameLayout, stbVar, tL_error, false);
    }
}
