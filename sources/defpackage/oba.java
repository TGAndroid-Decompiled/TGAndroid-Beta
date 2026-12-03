package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class oba implements RequestDelegate {
    public final byte a;
    public final cda b;
    public final TLRPC.InputMedia c;
    public final oca d;

    public oba(cda cdaVar, TLRPC.InputMedia inputMedia, oca ocaVar, byte b) {
        this.a = b;
        this.b = cdaVar;
        this.c = inputMedia;
        this.d = ocaVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final cda cdaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final oca ocaVar = this.d;
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.cca.run():void");
                    }
                });
                return;
            default:
                final cda cdaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final oca ocaVar2 = this.d;
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.cca.run():void");
                    }
                });
                return;
        }
    }
}
