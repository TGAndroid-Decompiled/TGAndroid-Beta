package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class koa implements RequestDelegate {
    public final byte a;
    public final wpa b;
    public final TLRPC.InputMedia c;
    public final ipa d;

    public koa(wpa wpaVar, TLRPC.InputMedia inputMedia, ipa ipaVar, byte b) {
        this.a = b;
        this.b = wpaVar;
        this.c = inputMedia;
        this.d = ipaVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final wpa wpaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final ipa ipaVar = this.d;
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.xoa.run():void");
                    }
                });
                return;
            default:
                final wpa wpaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final ipa ipaVar2 = this.d;
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.xoa.run():void");
                    }
                });
                return;
        }
    }
}
