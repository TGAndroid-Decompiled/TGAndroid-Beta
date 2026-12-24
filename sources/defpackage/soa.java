package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class soa implements RequestDelegate {
    public final byte a;
    public final eqa b;
    public final TLRPC.InputMedia c;
    public final qpa d;

    public soa(eqa eqaVar, TLRPC.InputMedia inputMedia, qpa qpaVar, byte b) {
        this.a = b;
        this.b = eqaVar;
        this.c = inputMedia;
        this.d = qpaVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final eqa eqaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final qpa qpaVar = this.d;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.fpa.run():void");
                    }
                });
                return;
            default:
                final eqa eqaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final qpa qpaVar2 = this.d;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.fpa.run():void");
                    }
                });
                return;
        }
    }
}
