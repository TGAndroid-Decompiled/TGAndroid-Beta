package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class k8a implements Runnable {
    public final byte a;
    public final n8a b;
    public final Integer c;

    public k8a(n8a n8aVar, Integer num, byte b) {
        this.a = b;
        this.b = n8aVar;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n8a n8aVar = this.b;
        switch (b) {
            case 0:
                n8aVar.d(this.c);
                return;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        n8aVar.Q.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    g7a g7aVar = (g7a) n8aVar;
                    r8a r8aVar = g7aVar.T.e;
                    List list = r8a.b2;
                    r8aVar.k();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = g7aVar.R;
                    long j = ((a8a) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    r8aVar.o(view, Long.valueOf(j), ((a8a) g7aVar.R).e.document, g7aVar.S, num);
                    if (g7aVar.S == null) {
                        yw6.d0(r8aVar.W).F1(tL_emojiStatus);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
