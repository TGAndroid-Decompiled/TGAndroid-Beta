package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sb implements RequestDelegate {
    public final byte a;
    public final ec b;
    public final ce c;

    public sb(ec ecVar, ce ceVar, byte b) {
        this.a = b;
        this.b = ecVar;
        this.c = ceVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final ec ecVar = this.b;
                ecVar.getClass();
                final ce ceVar = this.c;
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        ce ceVar2 = ceVar;
                        ec ecVar2 = ecVar;
                        switch (b) {
                            case 0:
                                ecVar2.G0(ceVar2, tLObject2, tL_error2);
                                return;
                            default:
                                ecVar2.J0(ceVar2, tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                final ec ecVar2 = this.b;
                final ce ceVar2 = this.c;
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        ce ceVar22 = ceVar2;
                        ec ecVar22 = ecVar2;
                        switch (b) {
                            case 0:
                                ecVar22.G0(ceVar22, tLObject2, tL_error2);
                                return;
                            default:
                                ecVar22.J0(ceVar22, tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
