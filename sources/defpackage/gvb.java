package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gvb implements RequestDelegate {
    public final byte a;
    public final mwb b;

    public gvb(mwb mwbVar, byte b) {
        this.a = b;
        this.b = mwbVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final mwb mwbVar = this.b;
        switch (b) {
            case 0:
                mwbVar.getClass();
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        mwb mwbVar2 = mwbVar;
                        switch (b2) {
                            case 0:
                                mwbVar2.a1(tLObject2);
                                return;
                            default:
                                mwbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        mwbVar2.Y0 = tL_wallPaper;
                                        mwbVar2.g1(false);
                                        mwbVar2.o1();
                                        mwbVar2.W0.add(0, mwbVar2.Y0);
                                        kwb kwbVar = mwbVar2.S0;
                                        if (kwbVar != null) {
                                            kwbVar.f();
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        mwb mwbVar2 = mwbVar;
                        switch (b2) {
                            case 0:
                                mwbVar2.a1(tLObject2);
                                return;
                            default:
                                mwbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        mwbVar2.Y0 = tL_wallPaper;
                                        mwbVar2.g1(false);
                                        mwbVar2.o1();
                                        mwbVar2.W0.add(0, mwbVar2.Y0);
                                        kwb kwbVar = mwbVar2.S0;
                                        if (kwbVar != null) {
                                            kwbVar.f();
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
        }
    }
}
