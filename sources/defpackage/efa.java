package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class efa implements RequestDelegate {
    public final byte a;
    public final rga b;
    public final TLRPC.InputMedia c;
    public final dga d;

    public efa(rga rgaVar, TLRPC.InputMedia inputMedia, dga dgaVar, byte b) {
        this.a = b;
        this.b = rgaVar;
        this.c = inputMedia;
        this.d = dgaVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final rga rgaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final dga dgaVar = this.d;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.sfa.run():void");
                    }
                });
                return;
            default:
                final rga rgaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final dga dgaVar2 = this.d;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.sfa.run():void");
                    }
                });
                return;
        }
    }
}
