package defpackage;

import org.telegram.messenger.MediaController;
public final class cbb implements Runnable {
    public final byte a;
    public final mbb b;

    public cbb(mbb mbbVar, byte b) {
        this.a = b;
        this.b = mbbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mbb mbbVar = this.b;
        switch (b) {
            case 0:
                jie jieVar = mbbVar.W;
                if (jieVar != null) {
                    mbbVar.W = null;
                    mbbVar.removeView(jieVar);
                    return;
                }
                return;
            default:
                kbb kbbVar = mbbVar.d0;
                if (kbbVar != null) {
                    if (kbbVar.r != null) {
                        MediaController.x().c(mbbVar.d0.r);
                        og4.I(mbbVar.a).b(mbbVar.d0.b, false);
                        mbbVar.d0.getClass();
                    }
                    mbbVar.d0.a();
                    mbbVar.d0 = null;
                }
                mbbVar.h0.a();
                mbbVar.h0 = null;
                return;
        }
    }
}
