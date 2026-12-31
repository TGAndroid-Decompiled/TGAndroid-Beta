package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.m;
public final class s78 implements RequestDelegate {
    public final byte a;
    public final m b;

    public s78(m mVar, byte b) {
        this.a = b;
        this.b = mVar;
    }

    @Override
    public final void run(final TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        final m mVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new x78(mVar, jxbVar, tLObject, (byte) 0));
                return;
            case 1:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        m mVar2 = mVar;
                        switch (b2) {
                            case 0:
                                mVar2.x0(tLObject2);
                                return;
                            default:
                                mVar2.z0(tLObject2);
                                return;
                        }
                    }
                });
                return;
            case 2:
                pm.h3(new y78(mVar, jxbVar, (byte) 0));
                return;
            default:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        m mVar2 = mVar;
                        switch (b2) {
                            case 0:
                                mVar2.x0(tLObject2);
                                return;
                            default:
                                mVar2.z0(tLObject2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
