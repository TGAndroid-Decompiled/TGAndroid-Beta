package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ote implements RequestDelegate {
    public final long a;
    public final int b;
    public final tte c;

    public ote(tte tteVar, long j, int i) {
        this.c = tteVar;
        this.a = j;
        this.b = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            w9d w9dVar = (w9d) tLObject;
            tte tteVar = this.c;
            gj7 messagesController = tteVar.getMessagesController();
            int i = w9dVar.pts;
            int i2 = w9dVar.pts_count;
            long j = this.a;
            messagesController.c4(i, i2, j);
            int i3 = w9dVar.offset;
            if (i3 > 0) {
                tteVar.d(this.b, i3, j);
            }
        }
    }
}
