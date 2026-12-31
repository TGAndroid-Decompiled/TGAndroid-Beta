package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class hef implements RequestDelegate {
    public final byte a;
    public final nef b;

    public hef(nef nefVar, byte b) {
        this.a = b;
        this.b = nefVar;
    }

    @Override
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        final nef nefVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        nef nefVar2 = nefVar;
                        switch (b2) {
                            case 0:
                                nefVar2.q0(jxbVar2, tLObject2);
                                return;
                            default:
                                nefVar2.r0(jxbVar2, tLObject2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                pm.h3(new jef(nefVar, jxbVar, (byte) 0));
                return;
            case 2:
                pm.h3(new jef(nefVar, jxbVar, (byte) 1));
                return;
            case 3:
                pm.h3(new jef(nefVar, jxbVar, (byte) 3));
                return;
            default:
                nefVar.getClass();
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        nef nefVar2 = nefVar;
                        switch (b2) {
                            case 0:
                                nefVar2.q0(jxbVar2, tLObject2);
                                return;
                            default:
                                nefVar2.r0(jxbVar2, tLObject2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
