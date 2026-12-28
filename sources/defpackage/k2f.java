package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class k2f implements RequestDelegate {
    public final byte a;
    public final q2f b;

    public k2f(q2f q2fVar, byte b) {
        this.a = b;
        this.b = q2fVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final q2f q2fVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        q2f q2fVar2 = q2fVar;
                        switch (b2) {
                            case 0:
                                q2fVar2.r0(tLObject2, tL_error2);
                                return;
                            default:
                                q2fVar2.s0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                nm.h3(new m2f(q2fVar, tL_error, (byte) 1));
                return;
            case 2:
                nm.h3(new m2f(q2fVar, tL_error, (byte) 0));
                return;
            case 3:
                nm.h3(new m2f(q2fVar, tL_error, (byte) 3));
                return;
            default:
                q2fVar.getClass();
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        q2f q2fVar2 = q2fVar;
                        switch (b2) {
                            case 0:
                                q2fVar2.r0(tLObject2, tL_error2);
                                return;
                            default:
                                q2fVar2.s0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
