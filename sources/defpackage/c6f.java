package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class c6f implements RequestDelegate {
    public final byte a;
    public final i6f b;

    public c6f(i6f i6fVar, byte b) {
        this.a = b;
        this.b = i6fVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final i6f i6fVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        i6f i6fVar2 = i6fVar;
                        switch (b2) {
                            case 0:
                                i6fVar2.r0(tLObject2, tL_error2);
                                return;
                            default:
                                i6fVar2.s0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                nm.h3(new e6f(i6fVar, tL_error, (byte) 1));
                return;
            case 2:
                nm.h3(new e6f(i6fVar, tL_error, (byte) 0));
                return;
            case 3:
                nm.h3(new e6f(i6fVar, tL_error, (byte) 3));
                return;
            default:
                i6fVar.getClass();
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        i6f i6fVar2 = i6fVar;
                        switch (b2) {
                            case 0:
                                i6fVar2.r0(tLObject2, tL_error2);
                                return;
                            default:
                                i6fVar2.s0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
