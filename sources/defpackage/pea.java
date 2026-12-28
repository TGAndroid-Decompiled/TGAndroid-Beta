package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pea implements RequestDelegate {
    public final byte a;
    public final vfa b;
    public final TLRPC.InputMedia c;
    public final hfa d;

    public pea(vfa vfaVar, TLRPC.InputMedia inputMedia, hfa hfaVar, byte b) {
        this.a = b;
        this.b = vfaVar;
        this.c = inputMedia;
        this.d = hfaVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final vfa vfaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final hfa hfaVar = this.d;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.vea.run():void");
                    }
                });
                return;
            default:
                final vfa vfaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final hfa hfaVar2 = this.d;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.vea.run():void");
                    }
                });
                return;
        }
    }
}
