package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class aba implements RequestDelegate {
    public final byte a;
    public final oca b;
    public final TLRPC.InputMedia c;
    public final aca d;

    public aba(oca ocaVar, TLRPC.InputMedia inputMedia, aca acaVar, byte b) {
        this.a = b;
        this.b = ocaVar;
        this.c = inputMedia;
        this.d = acaVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final oca ocaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final aca acaVar = this.d;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.oba.run():void");
                    }
                });
                return;
            default:
                final oca ocaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final aca acaVar2 = this.d;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.oba.run():void");
                    }
                });
                return;
        }
    }
}
