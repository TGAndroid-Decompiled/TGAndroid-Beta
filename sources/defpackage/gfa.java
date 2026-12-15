package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gfa implements RequestDelegate {
    public final byte a;
    public final tga b;
    public final TLRPC.InputMedia c;
    public final fga d;

    public gfa(tga tgaVar, TLRPC.InputMedia inputMedia, fga fgaVar, byte b) {
        this.a = b;
        this.b = tgaVar;
        this.c = inputMedia;
        this.d = fgaVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final tga tgaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final fga fgaVar = this.d;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.ufa.run():void");
                    }
                });
                return;
            default:
                final tga tgaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final fga fgaVar2 = this.d;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.ufa.run():void");
                    }
                });
                return;
        }
    }
}
