package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class f9a implements Runnable {
    public final byte a;
    public final i9a b;
    public final Integer c;

    public f9a(i9a i9aVar, Integer num, byte b) {
        this.a = b;
        this.b = i9aVar;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i9a i9aVar = this.b;
        switch (b) {
            case 0:
                i9aVar.d(this.c);
                return;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        i9aVar.Q.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    a8a a8aVar = (a8a) i9aVar;
                    m9a m9aVar = a8aVar.T.e;
                    List list = m9a.b2;
                    m9aVar.k();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = a8aVar.R;
                    long j = ((u8a) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    m9aVar.o(view, Long.valueOf(j), ((u8a) a8aVar.R).e.document, a8aVar.S, num);
                    if (a8aVar.S == null) {
                        dy6.d0(m9aVar.W).F1(tL_emojiStatus);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
