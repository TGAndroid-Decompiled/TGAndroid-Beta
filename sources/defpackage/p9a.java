package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class p9a implements Runnable {
    public final byte a;
    public final r9a b;
    public final Integer c;

    public p9a(r9a r9aVar, Integer num, byte b) {
        this.a = b;
        this.b = r9aVar;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r9a r9aVar = this.b;
        switch (b) {
            case 0:
                r9aVar.d(this.c);
                return;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        r9aVar.T.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    l8a l8aVar = (l8a) r9aVar;
                    v9a v9aVar = l8aVar.W.e;
                    List list = v9a.e2;
                    v9aVar.j();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = l8aVar.U;
                    long j = ((f9a) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    v9aVar.n(view, Long.valueOf(j), ((f9a) l8aVar.U).e.document, l8aVar.V, num);
                    if (l8aVar.V == null) {
                        sy6.e0(v9aVar.c0).G1(tL_emojiStatus);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
