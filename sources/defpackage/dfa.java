package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dfa implements RequestDelegate {
    public final byte a;
    public final qga b;
    public final TLRPC.InputMedia c;
    public final cga d;

    public dfa(qga qgaVar, TLRPC.InputMedia inputMedia, cga cgaVar, byte b) {
        this.a = b;
        this.b = qgaVar;
        this.c = inputMedia;
        this.d = cgaVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final qga qgaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final cga cgaVar = this.d;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.rfa.run():void");
                    }
                });
                return;
            default:
                final qga qgaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final cga cgaVar2 = this.d;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.rfa.run():void");
                    }
                });
                return;
        }
    }
}
