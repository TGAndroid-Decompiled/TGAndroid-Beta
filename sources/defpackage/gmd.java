package defpackage;

import org.telegram.utils.twidget.z;
public final class gmd implements Runnable {
    public final byte a;
    public final hmd b;

    public gmd(hmd hmdVar, byte b) {
        this.a = b;
        this.b = hmdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hmd hmdVar = this.b;
        switch (b) {
            case 0:
                z zVar = hmdVar.e;
                if (zVar != null) {
                    zVar.f(hmdVar.w);
                    return;
                }
                return;
            default:
                z zVar2 = hmdVar.e;
                if (zVar2 != null) {
                    zVar2.f(hmdVar.w);
                    return;
                }
                return;
        }
    }
}
