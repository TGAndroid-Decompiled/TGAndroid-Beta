package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class b6a implements Runnable {
    public final byte a;
    public final e6a b;
    public final Integer c;

    public b6a(e6a e6aVar, Integer num, byte b) {
        this.a = b;
        this.b = e6aVar;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e6a e6aVar = this.b;
        switch (b) {
            case 0:
                e6aVar.d(this.c);
                return;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        e6aVar.Q.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    x4a x4aVar = (x4a) e6aVar;
                    i6a i6aVar = x4aVar.T.e;
                    List list = i6a.b2;
                    i6aVar.k();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = x4aVar.R;
                    long j = ((r5a) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    i6aVar.o(view, Long.valueOf(j), ((r5a) x4aVar.R).e.document, x4aVar.S, num);
                    if (x4aVar.S == null) {
                        nv6.d0(i6aVar.W).F1(tL_emojiStatus);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
