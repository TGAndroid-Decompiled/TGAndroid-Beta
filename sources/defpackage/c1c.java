package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class c1c implements RequestDelegate {
    public final long a;
    public final int b;
    public final h1c c;

    public c1c(h1c h1cVar, long j, int i) {
        this.c = h1cVar;
        this.a = j;
        this.b = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
            h1c h1cVar = this.c;
            ce7 messagesController = h1cVar.getMessagesController();
            int i = tL_messages_affectedHistory.pts;
            int i2 = tL_messages_affectedHistory.pts_count;
            long j = this.a;
            messagesController.V3(i, i2, j);
            int i3 = tL_messages_affectedHistory.offset;
            if (i3 > 0) {
                h1cVar.c(this.b, i3, j);
            }
        }
    }
}
