package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class erc implements RequestDelegate {
    public final byte a;
    public final lrc b;

    public erc(lrc lrcVar, byte b) {
        this.a = b;
        this.b = lrcVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final lrc lrcVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        lrc lrcVar2 = lrcVar;
                        switch (b2) {
                            case 0:
                                lrcVar2.q0(tLObject2, tL_error2);
                                return;
                            default:
                                lrcVar2.r0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                cn.g3(new grc(lrcVar, tL_error, (byte) 1));
                return;
            case 2:
                cn.g3(new grc(lrcVar, tL_error, (byte) 0));
                return;
            case 3:
                cn.g3(new grc(lrcVar, tL_error, (byte) 3));
                return;
            default:
                lrcVar.getClass();
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        lrc lrcVar2 = lrcVar;
                        switch (b2) {
                            case 0:
                                lrcVar2.q0(tLObject2, tL_error2);
                                return;
                            default:
                                lrcVar2.r0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
