package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sna implements RequestDelegate {
    public final byte a;
    public final epa b;
    public final TLRPC.InputMedia c;
    public final qoa d;

    public sna(epa epaVar, TLRPC.InputMedia inputMedia, qoa qoaVar, byte b) {
        this.a = b;
        this.b = epaVar;
        this.c = inputMedia;
        this.d = qoaVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final epa epaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final qoa qoaVar = this.d;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.foa.run():void");
                    }
                });
                return;
            default:
                final epa epaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final qoa qoaVar2 = this.d;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.foa.run():void");
                    }
                });
                return;
        }
    }
}
