package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ana implements RequestDelegate {
    public final byte a;
    public final noa b;
    public final TLRPC.InputMedia c;
    public final zna d;

    public ana(noa noaVar, TLRPC.InputMedia inputMedia, zna znaVar, byte b) {
        this.a = b;
        this.b = noaVar;
        this.c = inputMedia;
        this.d = znaVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final noa noaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final zna znaVar = this.d;
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.ona.run():void");
                    }
                });
                return;
            default:
                final noa noaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final zna znaVar2 = this.d;
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.ona.run():void");
                    }
                });
                return;
        }
    }
}
