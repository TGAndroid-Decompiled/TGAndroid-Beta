package defpackage;

import org.telegram.utils.twidget.z;
public final class lnd implements Runnable {
    public final byte a;
    public final mnd b;

    public lnd(mnd mndVar, byte b) {
        this.a = b;
        this.b = mndVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mnd mndVar = this.b;
        switch (b) {
            case 0:
                z zVar = mndVar.e;
                if (zVar != null) {
                    zVar.f(mndVar.w);
                    return;
                }
                return;
            default:
                z zVar2 = mndVar.e;
                if (zVar2 != null) {
                    zVar2.f(mndVar.w);
                    return;
                }
                return;
        }
    }
}
