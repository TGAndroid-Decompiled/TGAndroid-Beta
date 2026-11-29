package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class iac implements RequestDelegate {
    public final byte a;
    public final rac b;

    public iac(rac racVar, byte b) {
        this.a = b;
        this.b = racVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final rac racVar = this.b;
        switch (b) {
            case 0:
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        rac racVar2 = racVar;
                        switch (b2) {
                            case 0:
                                racVar2.p0(tLObject2, tL_error2);
                                return;
                            default:
                                racVar2.q0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                hm.c3(new lac(racVar, tL_error, (byte) 0));
                return;
            case 2:
                hm.c3(new lac(racVar, tL_error, (byte) 1));
                return;
            case 3:
                hm.c3(new lac(racVar, tL_error, (byte) 2));
                return;
            default:
                racVar.getClass();
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        rac racVar2 = racVar;
                        switch (b2) {
                            case 0:
                                racVar2.p0(tLObject2, tL_error2);
                                return;
                            default:
                                racVar2.q0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
