package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
public final class pa8 implements RequestDelegate {
    public final byte a;
    public final m b;

    public pa8(m mVar, byte b) {
        this.a = b;
        this.b = mVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final m mVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        m mVar2 = mVar;
                        switch (b2) {
                            case 0:
                                mVar2.y0(tLObject2);
                                return;
                            default:
                                mVar2.A0(tLObject2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                nm.h3(new va8(mVar, tL_error, tLObject, (byte) 0));
                return;
            case 2:
                nm.h3(new wu7(mVar, tL_error, (byte) 25));
                return;
            default:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        m mVar2 = mVar;
                        switch (b2) {
                            case 0:
                                mVar2.y0(tLObject2);
                                return;
                            default:
                                mVar2.A0(tLObject2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
