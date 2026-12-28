package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rb implements RequestDelegate {
    public final byte a;
    public final dc b;
    public final ze c;

    public rb(dc dcVar, ze zeVar, byte b) {
        this.a = b;
        this.b = dcVar;
        this.c = zeVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final dc dcVar = this.b;
                dcVar.getClass();
                final ze zeVar = this.c;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        ze zeVar2 = zeVar;
                        dc dcVar2 = dcVar;
                        switch (b) {
                            case 0:
                                dcVar2.N0(zeVar2, tLObject2, tL_error2);
                                return;
                            default:
                                dcVar2.Q0(zeVar2, tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                final dc dcVar2 = this.b;
                final ze zeVar2 = this.c;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        ze zeVar22 = zeVar2;
                        dc dcVar22 = dcVar2;
                        switch (b) {
                            case 0:
                                dcVar22.N0(zeVar22, tLObject2, tL_error2);
                                return;
                            default:
                                dcVar22.Q0(zeVar22, tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
