package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class afa implements RequestDelegate {
    public final byte a;
    public final nga b;
    public final TLRPC.InputMedia c;
    public final zfa d;

    public afa(nga ngaVar, TLRPC.InputMedia inputMedia, zfa zfaVar, byte b) {
        this.a = b;
        this.b = ngaVar;
        this.c = inputMedia;
        this.d = zfaVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final nga ngaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final zfa zfaVar = this.d;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.ofa.run():void");
                    }
                });
                return;
            default:
                final nga ngaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final zfa zfaVar2 = this.d;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.ofa.run():void");
                    }
                });
                return;
        }
    }
}
