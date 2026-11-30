package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class p8a implements RequestDelegate {
    public final byte a;
    public final eaa b;
    public final TLRPC.InputMedia c;
    public final p9a d;

    public p8a(eaa eaaVar, TLRPC.InputMedia inputMedia, p9a p9aVar, byte b) {
        this.a = b;
        this.b = eaaVar;
        this.c = inputMedia;
        this.d = p9aVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final eaa eaaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final p9a p9aVar = this.d;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.e9a.run():void");
                    }
                });
                return;
            default:
                final eaa eaaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final p9a p9aVar2 = this.d;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.e9a.run():void");
                    }
                });
                return;
        }
    }
}
