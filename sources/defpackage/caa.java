package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class caa implements Runnable {
    public final byte a;
    public final faa b;
    public final Integer c;

    public caa(faa faaVar, Integer num, byte b) {
        this.a = b;
        this.b = faaVar;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        faa faaVar = this.b;
        switch (b) {
            case 0:
                faaVar.d(this.c);
                return;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        faaVar.Q.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    x8a x8aVar = (x8a) faaVar;
                    jaa jaaVar = x8aVar.T.e;
                    List list = jaa.b2;
                    jaaVar.k();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = x8aVar.R;
                    long j = ((r9a) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    jaaVar.o(view, Long.valueOf(j), ((r9a) x8aVar.R).e.document, x8aVar.S, num);
                    if (x8aVar.S == null) {
                        my6.d0(jaaVar.W).F1(tL_emojiStatus);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
