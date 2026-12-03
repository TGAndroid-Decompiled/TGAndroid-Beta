package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pba implements RequestDelegate {
    public final byte a;
    public final dda b;
    public final TLRPC.InputMedia c;
    public final pca d;

    public pba(dda ddaVar, TLRPC.InputMedia inputMedia, pca pcaVar, byte b) {
        this.a = b;
        this.b = ddaVar;
        this.c = inputMedia;
        this.d = pcaVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final dda ddaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final pca pcaVar = this.d;
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.dca.run():void");
                    }
                });
                return;
            default:
                final dda ddaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final pca pcaVar2 = this.d;
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.dca.run():void");
                    }
                });
                return;
        }
    }
}
