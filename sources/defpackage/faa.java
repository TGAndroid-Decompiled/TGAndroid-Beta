package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class faa implements Runnable {
    public final byte a;
    public final iaa b;
    public final Integer c;

    public faa(iaa iaaVar, Integer num, byte b) {
        this.a = b;
        this.b = iaaVar;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iaa iaaVar = this.b;
        switch (b) {
            case 0:
                iaaVar.d(this.c);
                return;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        iaaVar.Q.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    a9a a9aVar = (a9a) iaaVar;
                    maa maaVar = a9aVar.T.e;
                    List list = maa.b2;
                    maaVar.k();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = a9aVar.R;
                    long j = ((u9a) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    maaVar.o(view, Long.valueOf(j), ((u9a) a9aVar.R).e.document, a9aVar.S, num);
                    if (a9aVar.S == null) {
                        py6.d0(maaVar.W).F1(tL_emojiStatus);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
