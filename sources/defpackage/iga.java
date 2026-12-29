package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class iga implements RequestDelegate {
    public final byte a;
    public final oha b;
    public final TLRPC.InputMedia c;
    public final aha d;

    public iga(oha ohaVar, TLRPC.InputMedia inputMedia, aha ahaVar, byte b) {
        this.a = b;
        this.b = ohaVar;
        this.c = inputMedia;
        this.d = ahaVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final oha ohaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final aha ahaVar = this.d;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.oga.run():void");
                    }
                });
                return;
            default:
                final oha ohaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final aha ahaVar2 = this.d;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.oga.run():void");
                    }
                });
                return;
        }
    }
}
