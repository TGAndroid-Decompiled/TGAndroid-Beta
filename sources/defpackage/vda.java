package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vda implements RequestDelegate {
    public final byte a;
    public final ifa b;
    public final TLRPC.InputMedia c;
    public final uea d;

    public vda(ifa ifaVar, TLRPC.InputMedia inputMedia, uea ueaVar, byte b) {
        this.a = b;
        this.b = ifaVar;
        this.c = inputMedia;
        this.d = ueaVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final ifa ifaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final uea ueaVar = this.d;
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.jea.run():void");
                    }
                });
                return;
            default:
                final ifa ifaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final uea ueaVar2 = this.d;
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.jea.run():void");
                    }
                });
                return;
        }
    }
}
