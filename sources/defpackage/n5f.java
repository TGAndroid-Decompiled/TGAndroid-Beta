package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class n5f implements RequestDelegate {
    public final long a;
    public final int b;
    public final r5f c;

    public n5f(r5f r5fVar, long j, int i) {
        this.c = r5fVar;
        this.a = j;
        this.b = i;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        if (jxbVar == null) {
            wkd wkdVar = (wkd) tLObject;
            r5f r5fVar = this.c;
            gg7 messagesController = r5fVar.getMessagesController();
            int i = wkdVar.pts;
            int i2 = wkdVar.pts_count;
            long j = this.a;
            messagesController.a4(i, i2, j);
            int i3 = wkdVar.offset;
            if (i3 > 0) {
                r5fVar.d(this.b, i3, j);
            }
        }
    }
}
