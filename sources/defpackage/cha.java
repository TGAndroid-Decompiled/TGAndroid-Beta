package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cha implements RequestDelegate {
    public final byte a;
    public final pia b;
    public final TLRPC.InputMedia c;
    public final bia d;

    public cha(pia piaVar, TLRPC.InputMedia inputMedia, bia biaVar, byte b) {
        this.a = b;
        this.b = piaVar;
        this.c = inputMedia;
        this.d = biaVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final pia piaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final bia biaVar = this.d;
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.qha.run():void");
                    }
                });
                return;
            default:
                final pia piaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final bia biaVar2 = this.d;
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.qha.run():void");
                    }
                });
                return;
        }
    }
}
