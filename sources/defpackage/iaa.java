package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class iaa implements Runnable {
    public final byte a;
    public final laa b;
    public final Integer c;

    public iaa(laa laaVar, Integer num, byte b) {
        this.a = b;
        this.b = laaVar;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        laa laaVar = this.b;
        switch (b) {
            case 0:
                laaVar.d(this.c);
                return;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        laaVar.Q.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    d9a d9aVar = (d9a) laaVar;
                    paa paaVar = d9aVar.T.e;
                    List list = paa.b2;
                    paaVar.k();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = d9aVar.R;
                    long j = ((x9a) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    paaVar.o(view, Long.valueOf(j), ((x9a) d9aVar.R).e.document, d9aVar.S, num);
                    if (d9aVar.S == null) {
                        sy6.d0(paaVar.W).F1(tL_emojiStatus);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
