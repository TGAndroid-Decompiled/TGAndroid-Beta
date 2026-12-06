package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sb implements RequestDelegate {
    public final byte a;
    public final ec b;
    public final wd c;

    public sb(ec ecVar, wd wdVar, byte b) {
        this.a = b;
        this.b = ecVar;
        this.c = wdVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final ec ecVar = this.b;
                ecVar.getClass();
                final wd wdVar = this.c;
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        wd wdVar2 = wdVar;
                        ec ecVar2 = ecVar;
                        switch (b) {
                            case 0:
                                ecVar2.F0(wdVar2, tLObject2, tL_error2);
                                return;
                            default:
                                ecVar2.I0(wdVar2, tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                final ec ecVar2 = this.b;
                final wd wdVar2 = this.c;
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        wd wdVar22 = wdVar2;
                        ec ecVar22 = ecVar2;
                        switch (b) {
                            case 0:
                                ecVar22.F0(wdVar22, tLObject2, tL_error2);
                                return;
                            default:
                                ecVar22.I0(wdVar22, tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
