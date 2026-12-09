package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cea implements RequestDelegate {
    public final byte a;
    public final qfa b;
    public final TLRPC.InputMedia c;
    public final cfa d;

    public cea(qfa qfaVar, TLRPC.InputMedia inputMedia, cfa cfaVar, byte b) {
        this.a = b;
        this.b = qfaVar;
        this.c = inputMedia;
        this.d = cfaVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final qfa qfaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final cfa cfaVar = this.d;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.rea.run():void");
                    }
                });
                return;
            default:
                final qfa qfaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final cfa cfaVar2 = this.d;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.rea.run():void");
                    }
                });
                return;
        }
    }
}
