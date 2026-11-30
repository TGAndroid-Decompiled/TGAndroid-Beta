package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class r3a implements Runnable {
    public final byte a;
    public final u3a b;
    public final Integer c;

    public r3a(u3a u3aVar, Integer num, byte b) {
        this.a = b;
        this.b = u3aVar;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u3a u3aVar = this.b;
        switch (b) {
            case 0:
                u3aVar.d(this.c);
                return;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        u3aVar.Q.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    n2a n2aVar = (n2a) u3aVar;
                    y3a y3aVar = n2aVar.T.e;
                    List list = y3a.b2;
                    y3aVar.k();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = n2aVar.R;
                    long j = ((h3a) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    y3aVar.o(view, Long.valueOf(j), ((h3a) n2aVar.R).e.document, n2aVar.S, num);
                    if (n2aVar.S == null) {
                        ot6.d0(y3aVar.W).F1(tL_emojiStatus);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
