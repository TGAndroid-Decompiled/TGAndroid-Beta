package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class q6a implements Runnable {
    public final byte a;
    public final t6a b;
    public final Integer c;

    public q6a(t6a t6aVar, Integer num, byte b) {
        this.a = b;
        this.b = t6aVar;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t6a t6aVar = this.b;
        switch (b) {
            case 0:
                t6aVar.d(this.c);
                return;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        t6aVar.Q.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    m5a m5aVar = (m5a) t6aVar;
                    x6a x6aVar = m5aVar.T.e;
                    List list = x6a.b2;
                    x6aVar.k();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = m5aVar.R;
                    long j = ((g6a) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    x6aVar.o(view, Long.valueOf(j), ((g6a) m5aVar.R).e.document, m5aVar.S, num);
                    if (m5aVar.S == null) {
                        gw6.d0(x6aVar.W).F1(tL_emojiStatus);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
