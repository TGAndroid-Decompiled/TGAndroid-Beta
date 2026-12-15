package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ghc implements RequestDelegate {
    public final byte a;
    public final mhc b;

    public ghc(mhc mhcVar, byte b) {
        this.a = b;
        this.b = mhcVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final mhc mhcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mhc mhcVar2 = mhcVar;
                        switch (b2) {
                            case 0:
                                mhcVar2.k0(tLObject2, tL_error2);
                                return;
                            default:
                                mhcVar2.l0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                bm.f3(new ihc(mhcVar, tL_error, (byte) 1));
                return;
            case 2:
                bm.f3(new ihc(mhcVar, tL_error, (byte) 0));
                return;
            case 3:
                bm.f3(new ihc(mhcVar, tL_error, (byte) 3));
                return;
            default:
                mhcVar.getClass();
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mhc mhcVar2 = mhcVar;
                        switch (b2) {
                            case 0:
                                mhcVar2.k0(tLObject2, tL_error2);
                                return;
                            default:
                                mhcVar2.l0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
