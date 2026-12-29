package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class kba implements Runnable {
    public final byte a;
    public final mba b;
    public final Integer c;

    public kba(mba mbaVar, Integer num, byte b) {
        this.a = b;
        this.b = mbaVar;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mba mbaVar = this.b;
        switch (b) {
            case 0:
                mbaVar.d(this.c);
                return;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        mbaVar.T.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    gaa gaaVar = (gaa) mbaVar;
                    qba qbaVar = gaaVar.W.e;
                    List list = qba.e2;
                    qbaVar.j();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = gaaVar.U;
                    long j = ((aba) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    qbaVar.n(view, Long.valueOf(j), ((aba) gaaVar.U).e.document, gaaVar.V, num);
                    if (gaaVar.V == null) {
                        zz6.e0(qbaVar.c0).G1(tL_emojiStatus);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
