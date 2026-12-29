package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rwe implements RequestDelegate {
    public final long a;
    public final int b;
    public final wwe c;

    public rwe(wwe wweVar, long j, int i) {
        this.c = wweVar;
        this.a = j;
        this.b = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            qcd qcdVar = (qcd) tLObject;
            wwe wweVar = this.c;
            mk7 messagesController = wweVar.getMessagesController();
            int i = qcdVar.pts;
            int i2 = qcdVar.pts_count;
            long j = this.a;
            messagesController.a4(i, i2, j);
            int i3 = qcdVar.offset;
            if (i3 > 0) {
                wweVar.d(this.b, i3, j);
            }
        }
    }
}
