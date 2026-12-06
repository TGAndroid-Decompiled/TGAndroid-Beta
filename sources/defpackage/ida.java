package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ida implements RequestDelegate {
    public final byte a;
    public final vea b;
    public final TLRPC.InputMedia c;
    public final hea d;

    public ida(vea veaVar, TLRPC.InputMedia inputMedia, hea heaVar, byte b) {
        this.a = b;
        this.b = veaVar;
        this.c = inputMedia;
        this.d = heaVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final vea veaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final hea heaVar = this.d;
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.wda.run():void");
                    }
                });
                return;
            default:
                final vea veaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final hea heaVar2 = this.d;
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.wda.run():void");
                    }
                });
                return;
        }
    }
}
